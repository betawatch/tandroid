// default package

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y30 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        byte b2 = 3;
        int i2 = 0;
        int i3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                fy9 fy9Var = (fy9) obj;
                isd.a.b(i == 0 ? m40.a : m40.b);
                ((z30) fy9Var.c).g(1);
                break;
            case 1:
                nm3 nm3Var = (nm3) obj;
                if (i != 0) {
                    if (i == 1 && nm3Var.f0 != null) {
                        while (true) {
                            mm3[] mm3VarArr = nm3Var.f0;
                            if (i2 >= mm3VarArr.length) {
                                break;
                            } else {
                                mm3 mm3Var = mm3VarArr[i2];
                                if (mm3Var.s == 0 && mm3Var.getVisibility() == 0) {
                                    ji3 n3 = nm3.n3(nm3Var.f0[i2]);
                                    jm3 jm3Var = nm3Var.f0[i2].a;
                                    int i4 = jm3.D3;
                                    jm3Var.J1(true, n3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    wl7 messagesStorage = nm3Var.getMessagesStorage();
                    messagesStorage.a.b(new nj7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                ho6 ho6Var = (ho6) obj;
                if (i != 0) {
                    ProfileActivity.x3(ho6Var.h0.getParentActivity(), false);
                    break;
                } else {
                    o21.a = !o21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", o21.a).commit();
                    m41.b0(ho6Var.h0).Q(R.raw.chats_infotip, 36, o21.a ? "Logs enabled." : "Logs disabled.").j();
                    if (o21.a) {
                        zs8.r(a.s, new StringBuilder("app start time = "));
                        try {
                            zf4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                o98 o98Var = (o98) obj;
                if (i != 0) {
                    if (i == 1) {
                        o98Var.x = "female";
                        o98Var.Z[4].setText(fi6.M0(2131747211, null));
                        break;
                    }
                } else {
                    o98Var.x = "male";
                    o98Var.Z[4].setText(fi6.M0(2131747150, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                mo2 mo2Var = (mo2) obj;
                h6d h6dVar = (h6d) mo2Var.e;
                Activity activity = (Activity) mo2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    h6dVar.b(null, null, false);
                                    break;
                                }
                            } else {
                                h6dVar.a();
                                break;
                            }
                        } else {
                            mo2Var.C();
                            break;
                        }
                    } else {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = bm.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                mo2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            break;
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
                break;
        }
    }
}
