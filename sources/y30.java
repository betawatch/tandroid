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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                f0a f0aVar = (f0a) obj;
                ewd.a.b(i == 0 ? m40.a : m40.b);
                ((z30) f0aVar.c).g(1);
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
                                    ii3 n3 = om3.n3(om3Var.f0[i2]);
                                    km3 km3Var = om3Var.f0[i2].a;
                                    int i4 = km3.C3;
                                    km3Var.K1(true, n3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    en7 messagesStorage = om3Var.getMessagesStorage();
                    messagesStorage.a.b(new wk7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                bp6 bp6Var = (bp6) obj;
                if (i != 0) {
                    ProfileActivity.z3(bp6Var.j0.getParentActivity(), false);
                    break;
                } else {
                    l21.a = !l21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", l21.a).commit();
                    j41.b0(bp6Var.j0).Q(R.raw.chats_infotip, 36, l21.a ? "Logs enabled." : "Logs disabled.").j();
                    if (l21.a) {
                        vu8.r(a.s, new StringBuilder("app start time = "));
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
                jb8 jb8Var = (jb8) obj;
                if (i != 0) {
                    if (i == 1) {
                        jb8Var.x = "female";
                        jb8Var.Z[4].setText(wi6.M0(2131747162, null));
                        break;
                    }
                } else {
                    jb8Var.x = "male";
                    jb8Var.Z[4].setText(wi6.M0(2131747101, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                ko2 ko2Var = (ko2) obj;
                cad cadVar = (cad) ko2Var.e;
                Activity activity = (Activity) ko2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    cadVar.b(null, null, false);
                                    break;
                                }
                            } else {
                                cadVar.a();
                                break;
                            }
                        } else {
                            ko2Var.B();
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
                                ko2Var.b = r0.getAbsolutePath();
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
