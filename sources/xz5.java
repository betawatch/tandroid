// default package

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
import org.telegram.ui.g0;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xz5 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xz5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        e eVar;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                c06 c06Var = (c06) obj3;
                Runnable runnable = (Runnable) obj;
                int intValue = ((Integer) ((ArrayList) obj2).get(i)).intValue();
                if (intValue == 0) {
                    c06Var.l();
                    break;
                } else if (intValue == 1) {
                    c06Var.m();
                    break;
                } else if (intValue == 2) {
                    c06Var.q();
                    break;
                } else if (intValue == 3) {
                    runnable.run();
                    break;
                } else if (intValue == 4 && (eVar = c06Var.a) != null && eVar.getParentActivity() != null) {
                    try {
                        if (c06Var.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                            Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                            File t0 = an.t0(false);
                            if (t0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    Activity parentActivity = c06Var.a.getParentActivity();
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", t0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(t0));
                                }
                                intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
                                intent.putExtra("android.intent.extras.LENS_FACING_FRONT", 1);
                                intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
                                intent.putExtra("android.intent.extra.durationLimit", 10);
                                c06Var.f = t0.getAbsolutePath();
                            }
                            c06Var.a.startActivityForResult(intent, 15);
                            break;
                        } else {
                            c06Var.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                            break;
                        }
                    } catch (Exception e) {
                        lk4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                f0 f0Var = (f0) obj3;
                dqd dqdVar = (dqd) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3 && themeActivity.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                                    String M0 = oo6.M0(2131751407, "DeleteThemeTitle");
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M0;
                                    dfVar.X = oo6.M0(2131751408, "DeleteThemeAlert");
                                    alertDialog$Builder.j(oo6.M0(2131751521, "Delete"), new ek8((Object) f0Var, (Object) g0Var, (Object) dqdVar, (byte) 17));
                                    alertDialog$Builder.g(oo6.M0(2131752532, "Cancel"), null);
                                    themeActivity.showDialog(dfVar);
                                    TextView textView = (TextView) dfVar.d(-1);
                                    if (textView != null) {
                                        hrd.X(textView, fqd.k7, null);
                                        break;
                                    }
                                }
                            } else {
                                themeActivity.presentFragment(new jtd(dqdVar.b, dqdVar, false));
                                break;
                            }
                        } else if (dqdVar.r != null) {
                            String str = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + dqdVar.r.slug;
                            themeActivity.showDialog(new bwa(themeActivity.getParentActivity(), null, str, false, str, false, null));
                            break;
                        } else {
                            themeActivity.getMessagesController().Q4(dqdVar.b, dqdVar);
                            q28.e().k(q28.B4, dqdVar.b, dqdVar);
                            break;
                        }
                    } else {
                        dl.T(themeActivity, i == 1 ? 2 : 1, dqdVar.b, dqdVar);
                        break;
                    }
                }
                break;
        }
    }
}
