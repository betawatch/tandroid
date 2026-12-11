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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                zw9 zw9Var = (zw9) obj;
                qqd.a.b(i == 0 ? m40.a : m40.b);
                ((z30) zw9Var.c).g(1);
                break;
            case 1:
                am3 am3Var = (am3) obj;
                if (i != 0) {
                    if (i == 1 && am3Var.f0 != null) {
                        while (true) {
                            zl3[] zl3VarArr = am3Var.f0;
                            if (i2 >= zl3VarArr.length) {
                                break;
                            } else {
                                zl3 zl3Var = zl3VarArr[i2];
                                if (zl3Var.s == 0 && zl3Var.getVisibility() == 0) {
                                    xh3 n3 = am3.n3(am3Var.f0[i2]);
                                    wl3 wl3Var = am3Var.f0[i2].a;
                                    int i4 = wl3.D3;
                                    wl3Var.J1(true, n3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    zk7 messagesStorage = am3Var.getMessagesStorage();
                    messagesStorage.a.b(new qi7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                mn6 mn6Var = (mn6) obj;
                if (i != 0) {
                    ProfileActivity.x3(mn6Var.h0.getParentActivity(), false);
                    break;
                } else {
                    o21.a = !o21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", o21.a).commit();
                    m41.b0(mn6Var.h0).Q(R.raw.chats_infotip, 36, o21.a ? "Logs enabled." : "Logs disabled.").j();
                    if (o21.a) {
                        zr8.q(a.s, new StringBuilder("app start time = "));
                        try {
                            lf4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            lf4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                m88 m88Var = (m88) obj;
                if (i != 0) {
                    if (i == 1) {
                        m88Var.x = "female";
                        m88Var.Z[4].setText(jh6.M0(2131747227, null));
                        break;
                    }
                } else {
                    m88Var.x = "male";
                    m88Var.Z[4].setText(jh6.M0(2131747166, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                ao2 ao2Var = (ao2) obj;
                o4d o4dVar = (o4d) ao2Var.e;
                Activity activity = (Activity) ao2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    o4dVar.b(null, null, false);
                                    break;
                                }
                            } else {
                                o4dVar.a();
                                break;
                            }
                        } else {
                            ao2Var.C();
                            break;
                        }
                    } else {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = am.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                ao2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            break;
                        } catch (Exception e2) {
                            lf4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    lf4.g(e3, true);
                }
                break;
        }
    }
}
