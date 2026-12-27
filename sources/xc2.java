// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0141  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        Bitmap bitmap2 = null;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                cd2 cd2Var = ((yc2) obj).a;
                cd2Var.e.setImageDrawable(cd2Var.r);
                cd2Var.g0.o(R.drawable.msg_addphoto, qo6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = cd2Var.H0;
                if (user != null) {
                    user.photo = null;
                    cd2Var.getMessagesController().p4(cd2Var.H0, true, false);
                }
                cd2Var.T0 = true;
                if (cd2Var.W0 == null) {
                    cd2Var.W0 = new qj9(R.raw.camera_outline, an.M(50.0f), an.M(50.0f), false, null);
                }
                cd2Var.g0.e.setTranslationX(-an.M(8.0f));
                cd2Var.g0.e.setAnimation(cd2Var.W0);
                break;
            case 1:
                pf2 pf2Var = ((eg2) obj).e;
                if (pf2Var != null) {
                    pf2Var.j();
                    break;
                }
                break;
            case 2:
                ((og2) obj).p();
                break;
            case 3:
                ((kh2) obj).setVisibility(8);
                break;
            case 4:
                ai2 ai2Var = (ai2) ((mgf) obj).b;
                zh2 zh2Var = ai2Var.b;
                if (zh2Var != null) {
                    zh2Var.a(true);
                }
                ai2Var.a.S5(true);
                break;
            case 5:
                ((gg) obj).a(0);
                break;
            case 6:
                lk2 lk2Var = (lk2) obj;
                wde wdeVar = lk2Var.Y1;
                if (wdeVar != null) {
                    wdeVar.O(true);
                }
                lk2Var.U0(true);
                break;
            case 7:
                uk2 uk2Var = (uk2) ((g4a) obj).b;
                uk2Var.c.j3.O(true);
                uk2Var.o0();
                break;
            case 8:
                ((ll2) obj).invalidateSelf();
                break;
            case 9:
                ((hn2) obj).dismiss();
                break;
            case 10:
                ((sp2) obj).g = -1L;
                break;
            case 11:
                ((up2) obj).a();
                break;
            case 12:
                ((cu2) obj).a();
                break;
            case 13:
                ((av2) obj).invalidateOptionsMenu();
                break;
            case 14:
                yu2 yu2Var = (yu2) obj;
                Runnable runnable = yu2Var.b;
                if (runnable != null) {
                    runnable.run();
                    yu2Var.b = null;
                    break;
                }
                break;
            case 15:
                cv2.b((cv2) obj);
                break;
            case 16:
                jv2 jv2Var = (jv2) obj;
                ArrayList arrayList = jv2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                jv2Var.invalidateSelf();
                break;
            case 17:
                ((yv2) obj).invalidateSelf();
                break;
            case 18:
                zv2 zv2Var = (zv2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                zv2Var.getClass();
                sb.append(zv2Var.a);
                sb.append("_");
                String j = ayb.j(sb, zv2Var.b ? 1 : 0, ".png");
                HashMap hashMap = p24.a;
                try {
                    int i2 = an.p > 1.0f ? 1 : 2;
                    try {
                        InputStream open = a.b.getAssets().open(j);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = false;
                        options.inSampleSize = i2;
                        bitmap = BitmapFactory.decodeStream(open, null, options);
                        try {
                            open.close();
                        } catch (Throwable th) {
                            th = th;
                            mk4.g(th, true);
                            bitmap2 = bitmap;
                            if (bitmap2 != null) {
                            }
                            zv2.f.remove(Integer.valueOf(zv2Var.c));
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = null;
                    }
                    bitmap2 = bitmap;
                } catch (Throwable th3) {
                    if (a41.a) {
                        mk4.e("Error loading emoji", th3);
                    }
                }
                if (bitmap2 != null) {
                    zv2.e.put(zv2Var.c, bitmap2);
                    xt3 xt3Var = p24.l;
                    an.r(xt3Var);
                    an.h3(xt3Var);
                }
                zv2.f.remove(Integer.valueOf(zv2Var.c));
            case 19:
                ((s50) obj).o(true);
                break;
            case 20:
                ((d13) obj).a.d();
                break;
            case 21:
                r23 r23Var = (r23) obj;
                long j2 = r23Var.b;
                if (j2 > 0) {
                    long j3 = j2 - 1;
                    r23Var.b = j3;
                    r23Var.a.m(j3);
                }
                if (r23Var.b <= 0) {
                    r23Var.c = false;
                }
                if (r23Var.c) {
                    an.i3(r23Var.d, 1000L);
                    break;
                }
                break;
            case 22:
                ((h33) obj).X1.O(true);
                break;
            case 23:
                z53 z53Var = ((y53) obj).c;
                TLRPC.Peer peer = z53Var.X1;
                e eVar = z53Var.Z1;
                q63 q63Var = new q63(eVar, peer, z53Var.a2, z53Var.S1.size() > 1, z53Var.R1);
                if (eVar.getParentActivity() == null) {
                    q63Var.show();
                    break;
                } else {
                    eVar.showDialog(q63Var);
                    break;
                }
            case 24:
                ((h73) obj).e().v(new q45("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 25:
                j83 j83Var = (j83) obj;
                cb4 cb4Var = j83Var.b.M;
                if (cb4Var != null) {
                    cb4Var.b();
                }
                j83Var.b.k();
                break;
            case 26:
                ((ValueAnimator) obj).start();
                break;
            case 27:
                e eVar2 = ((t93) obj).k2.s;
                if (!(eVar2 instanceof rx1)) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new w19(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new w19(eVar2, 11, false));
                    break;
                }
                break;
            case 28:
                ff3 ff3Var = (ff3) obj;
                nl Q = ff3Var.Q();
                ff3Var.V(Q, 1028, new bf3(Q));
                ff3Var.f.d();
                break;
            default:
                of3 of3Var = (of3) obj;
                if (of3Var.d0 >= 300000) {
                    of3Var.n.D();
                    of3Var.d0 = 0L;
                    break;
                }
                break;
        }
    }
}
