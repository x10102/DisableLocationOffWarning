package bro.cracktek.fucklocationwarning

import android.content.Intent
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.IXposedHookZygoteInit
import de.robv.android.xposed.XC_MethodReplacement
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.XposedBridge;

class HookLocWarnIntent : IXposedHookLoadPackage {

    val CLASS_NAME = "com.google.android.gms.location.settings.LocationOffWarningIntentOperation";
    val PKG_NAME = "com.google.android.gms";
    val METHOD_NAME = "onHandleIntent";

    override fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam?) {
        if(lpparam?.packageName != PKG_NAME) return;
        try {
            XposedHelpers.findAndHookMethod(
                CLASS_NAME,
                lpparam.classLoader,
                METHOD_NAME,
                Intent::class.java,
                object : XC_MethodReplacement() {
                    override fun replaceHookedMethod(param: MethodHookParam?): Any? {
                        val intent = param?.args[0] as Intent;
                        XposedBridge.log("onHandleIntent() skipped, action=${intent.action}");
                        return null;
                    }
                }
            );
        } catch (e: Throwable) {
            XposedBridge.log("Failed to initialize hook: $e");
            return;
        }
        XposedBridge.log("Hook OK");
    }

}