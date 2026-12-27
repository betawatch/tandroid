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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz5 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zz5(Object obj, Object obj2, Object obj3, byte b) {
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
                e06 e06Var = (e06) obj3;
                Runnable runnable = (Runnable) obj;
                int intValue = ((Integer) ((ArrayList) obj2).get(i)).intValue();
                if (intValue == 0) {
                    e06Var.l();
                    break;
                } else if (intValue == 1) {
                    e06Var.m();
                    break;
                } else if (intValue == 2) {
                    e06Var.q();
                    break;
                } else if (intValue == 3) {
                    runnable.run();
                    break;
                } else if (intValue == 4 && (eVar = e06Var.a) != null && eVar.getParentActivity() != null) {
                    try {
                        if (e06Var.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                            Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                            File t0 = an.t0(false);
                            if (t0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    Activity parentActivity = e06Var.a.getParentActivity();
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
                                e06Var.f = t0.getAbsolutePath();
                            }
                            e06Var.a.startActivityForResult(intent, 15);
                            break;
                        } else {
                            e06Var.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                            break;
                        }
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                f0 f0Var = (f0) obj3;
                mrd mrdVar = (mrd) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3 && themeActivity.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                                    String M0 = qo6.M0(2131751407, "DeleteThemeTitle");
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M0;
                                    dfVar.X = qo6.M0(2131751408, "DeleteThemeAlert");
                                    alertDialog$Builder.j(qo6.M0(2131751521, "Delete"), new fl8((Object) f0Var, (Object) g0Var, (Object) mrdVar, (byte) 17));
                                    alertDialog$Builder.g(qo6.M0(2131752532, "Cancel"), null);
                                    themeActivity.showDialog(dfVar);
                                    TextView textView = (TextView) dfVar.d(-1);
                                    if (textView != null) {
                                        qsd.X(textView, ord.k7, null);
                                        break;
                                    }
                                }
                            } else {
                                themeActivity.presentFragment(new tud(mrdVar.b, mrdVar, false));
                                break;
                            }
                        } else if (mrdVar.r != null) {
                            String str = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + mrdVar.r.slug;
                            themeActivity.showDialog(new bxa(themeActivity.getParentActivity(), null, str, false, str, false, null));
                            break;
                        } else {
                            themeActivity.getMessagesController().Q4(mrdVar.b, mrdVar);
                            e38.e().k(e38.B4, mrdVar.b, mrdVar);
                            break;
                        }
                    } else {
                        dl.T(themeActivity, i == 1 ? 2 : 1, mrdVar.b, mrdVar);
                        break;
                    }
                }
                break;
        }
    }
}
