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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        byte b2 = 2;
        int i2 = 0;
        int i3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ly9 ly9Var = (ly9) obj;
                wsd.a.b(i == 0 ? m40.a : m40.b);
                ((z30) ly9Var.c).g(1);
                break;
            case 1:
                om3 om3Var = (om3) obj;
                if (i != 0) {
                    if (i == 1 && om3Var.f0 != null) {
                        while (true) {
                            nm3[] nm3VarArr = om3Var.f0;
                            if (i2 >= nm3VarArr.length) {
                                break;
                            } else {
                                nm3 nm3Var = nm3VarArr[i2];
                                if (nm3Var.s == 0 && nm3Var.getVisibility() == 0) {
                                    ki3 n3 = om3.n3(om3Var.f0[i2]);
                                    km3 km3Var = om3Var.f0[i2].a;
                                    int i4 = km3.D3;
                                    km3Var.J1(true, n3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    cm7 messagesStorage = om3Var.getMessagesStorage();
                    messagesStorage.a.b(new vj7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                mo6 mo6Var = (mo6) obj;
                if (i != 0) {
                    ProfileActivity.x3(mo6Var.h0.getParentActivity(), false);
                    break;
                } else {
                    o21.a = !o21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", o21.a).commit();
                    m41.b0(mo6Var.h0).Q(R.raw.chats_infotip, 36, o21.a ? "Logs enabled." : "Logs disabled.").j();
                    if (o21.a) {
                        ft8.r(a.s, new StringBuilder("app start time = "));
                        try {
                            cg4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            cg4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                u98 u98Var = (u98) obj;
                if (i != 0) {
                    if (i == 1) {
                        u98Var.x = "female";
                        u98Var.Z[4].setText(ki6.M0(2131747211, null));
                        break;
                    }
                } else {
                    u98Var.x = "male";
                    u98Var.Z[4].setText(ki6.M0(2131747150, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                mo2 mo2Var = (mo2) obj;
                v6d v6dVar = (v6d) mo2Var.e;
                Activity activity = (Activity) mo2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    v6dVar.b(null, null, false);
                                    break;
                                }
                            } else {
                                v6dVar.a();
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
                            cg4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    cg4.g(e3, true);
                }
                break;
        }
    }
}
