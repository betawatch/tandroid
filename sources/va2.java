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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class va2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ va2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0143  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bitmap bitmap;
        InputStream open;
        byte b = this.a;
        Bitmap bitmap2 = null;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ab2 ab2Var = ((wa2) obj).a;
                ab2Var.e.setImageDrawable(ab2Var.r);
                ab2Var.g0.o(R.drawable.msg_addphoto, ki6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                qzc qzcVar = ab2Var.H0;
                if (qzcVar != null) {
                    qzcVar.photo = null;
                    ab2Var.getMessagesController().p4(ab2Var.H0, true, false);
                }
                ab2Var.T0 = true;
                if (ab2Var.W0 == null) {
                    ab2Var.W0 = new pa9(R.raw.camera_outline, nm.M(50.0f), nm.M(50.0f), false, null);
                }
                ab2Var.g0.e.setTranslationX(-nm.M(8.0f));
                ab2Var.g0.e.setAnimation(ab2Var.W0);
                break;
            case 1:
                hd2 hd2Var = ((wd2) obj).e;
                if (hd2Var != null) {
                    hd2Var.n();
                    break;
                }
                break;
            case 2:
                ((ge2) obj).p();
                break;
            case 3:
                ((bf2) obj).setVisibility(8);
                break;
            case 4:
                rf2 rf2Var = (rf2) ((yu9) obj).b;
                qf2 qf2Var = rf2Var.b;
                if (qf2Var != null) {
                    qf2Var.a(true);
                }
                rf2Var.a.S5(true);
                break;
            case 5:
                ((uf) obj).a(0);
                break;
            case 6:
                yh2 yh2Var = (yh2) obj;
                o4f o4fVar = yh2Var.Y1;
                if (o4fVar != null) {
                    o4fVar.O(true);
                }
                yh2Var.U0(true);
                break;
            case 7:
                hi2 hi2Var = (hi2) ((u6g) obj).a;
                hi2Var.c.j3.O(true);
                hi2Var.o0();
                break;
            case 8:
                ((yi2) obj).invalidateSelf();
                break;
            case 9:
                ((rk2) obj).dismiss();
                break;
            case 10:
                ((dn2) obj).g = -1L;
                break;
            case 11:
                ((fn2) obj).a();
                break;
            case 12:
                ((nr2) obj).a();
                break;
            case 13:
                ((ls2) obj).invalidateOptionsMenu();
                break;
            case 14:
                js2 js2Var = (js2) obj;
                Runnable runnable = js2Var.b;
                if (runnable != null) {
                    runnable.run();
                    js2Var.b = null;
                    break;
                }
                break;
            case 15:
                ns2.b((ns2) obj);
                break;
            case 16:
                us2 us2Var = (us2) obj;
                ArrayList arrayList = us2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                us2Var.invalidateSelf();
                break;
            case 17:
                ((jt2) obj).invalidateSelf();
                break;
            case 18:
                kt2 kt2Var = (kt2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                kt2Var.getClass();
                sb.append(kt2Var.a);
                sb.append("_");
                String k = emb.k(sb, kt2Var.b ? 1 : 0, ".png");
                HashMap hashMap = nz3.a;
                try {
                    int i2 = nm.p > 1.0f ? 1 : 2;
                    try {
                        open = a.b.getAssets().open(k);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = false;
                        options.inSampleSize = i2;
                        bitmap = BitmapFactory.decodeStream(open, null, options);
                    } catch (Throwable th) {
                        th = th;
                        bitmap = null;
                    }
                } catch (Throwable th2) {
                    if (y21.a) {
                        tg4.e("Error loading emoji", th2);
                    }
                }
                try {
                    open.close();
                } catch (Throwable th3) {
                    th = th3;
                    tg4.g(th, true);
                    bitmap2 = bitmap;
                    if (bitmap2 != null) {
                    }
                    kt2.f.remove(Integer.valueOf(kt2Var.c));
                    return;
                }
                bitmap2 = bitmap;
                if (bitmap2 != null) {
                    kt2.e.put(kt2Var.c, bitmap2);
                    wq3 wq3Var = nz3.l;
                    nm.r(wq3Var);
                    nm.h3(wq3Var);
                }
                kt2.f.remove(Integer.valueOf(kt2Var.c));
            case 19:
                ((d50) obj).o(true);
                break;
            case 20:
                ((jy2) obj).a.d();
                break;
            case 21:
                wz2 wz2Var = (wz2) obj;
                long j = wz2Var.b;
                if (j > 0) {
                    long j2 = j - 1;
                    wz2Var.b = j2;
                    wz2Var.a.l(j2);
                }
                if (wz2Var.b <= 0) {
                    wz2Var.c = false;
                }
                if (wz2Var.c) {
                    nm.i3(wz2Var.d, 1000L);
                    break;
                }
                break;
            case 22:
                ((m03) obj).X1.O(true);
                break;
            case 23:
                c33 c33Var = (c33) ((vc) obj).d;
                cic cicVar = c33Var.X1;
                e eVar = c33Var.Z1;
                t33 t33Var = new t33(eVar, cicVar, c33Var.a2, c33Var.S1.size() > 1, c33Var.R1);
                if (eVar.getParentActivity() == null) {
                    t33Var.show();
                    break;
                } else {
                    eVar.showDialog(t33Var);
                    break;
                }
            case 24:
                ((k43) obj).e().r(new p05("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 25:
                n53 n53Var = (n53) obj;
                m74 m74Var = n53Var.b.M;
                if (m74Var != null) {
                    m74Var.b();
                }
                n53Var.b.k();
                break;
            case 26:
                ((ValueAnimator) obj).start();
                break;
            case 27:
                e eVar2 = ((x63) obj).k2.s;
                if (!(eVar2 instanceof yv1)) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new lt8(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new lt8(eVar2, 11, false));
                    break;
                }
                break;
            case 28:
                ic3 ic3Var = (ic3) obj;
                al Q = ic3Var.Q();
                ic3Var.V(Q, 1028, new ec3(Q));
                ic3Var.f.d();
                break;
            default:
                rc3 rc3Var = (rc3) obj;
                if (rc3Var.d0 >= 300000) {
                    rc3Var.n.t();
                    rc3Var.d0 = 0L;
                    break;
                }
                break;
        }
    }
}
