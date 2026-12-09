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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z30 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z30(Object obj, byte b) {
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
                ix9 ix9Var = (ix9) obj;
                ix9Var.getClass();
                xqd.b.b(i == 0 ? m40.a : m40.b);
                ((a40) ix9Var.c).g(2);
                break;
            case 1:
                bm3 bm3Var = (bm3) obj;
                if (i != 0) {
                    if (i == 1 && bm3Var.f0 != null) {
                        while (true) {
                            am3[] am3VarArr = bm3Var.f0;
                            if (i2 >= am3VarArr.length) {
                                break;
                            } else {
                                am3 am3Var = am3VarArr[i2];
                                if (am3Var.s == 0 && am3Var.getVisibility() == 0) {
                                    yh3 m3 = bm3.m3(bm3Var.f0[i2]);
                                    xl3 xl3Var = bm3Var.f0[i2].a;
                                    int i4 = xl3.D3;
                                    xl3Var.J1(true, m3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    ml7 messagesStorage = bm3Var.getMessagesStorage();
                    messagesStorage.a.b(new cj7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                mn6 mn6Var = (mn6) obj;
                if (i != 0) {
                    ProfileActivity.w3(mn6Var.h0.getParentActivity(), false);
                    break;
                } else {
                    o21.a = !o21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", o21.a).commit();
                    m41.b0(mn6Var.h0).Q(R.raw.chats_infotip, 36, o21.a ? "Logs enabled." : "Logs disabled.").j();
                    if (o21.a) {
                        js8.q(a.s, new StringBuilder("app start time = "));
                        try {
                            mf4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            mf4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                w88 w88Var = (w88) obj;
                if (i != 0) {
                    if (i == 1) {
                        w88Var.x = "female";
                        w88Var.Z[4].setText(kh6.M0(2131747235, null));
                        break;
                    }
                } else {
                    w88Var.x = "male";
                    w88Var.Z[4].setText(kh6.M0(2131747174, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                ao2 ao2Var = (ao2) obj;
                y4d y4dVar = (y4d) ao2Var.e;
                Activity activity = (Activity) ao2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    y4dVar.b(null, null, false);
                                    break;
                                }
                            } else {
                                y4dVar.a();
                                break;
                            }
                        } else {
                            ao2Var.C();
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
                                ao2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            break;
                        } catch (Exception e2) {
                            mf4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    mf4.g(e3, true);
                }
                break;
        }
    }
}
