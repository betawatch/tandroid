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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wc2(Object obj, byte b) {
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
                bd2 bd2Var = ((xc2) obj).a;
                bd2Var.e.setImageDrawable(bd2Var.r);
                bd2Var.g0.o(R.drawable.msg_addphoto, oo6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = bd2Var.H0;
                if (user != null) {
                    user.photo = null;
                    bd2Var.getMessagesController().p4(bd2Var.H0, true, false);
                }
                bd2Var.T0 = true;
                if (bd2Var.W0 == null) {
                    bd2Var.W0 = new qi9(R.raw.camera_outline, an.M(50.0f), an.M(50.0f), false, null);
                }
                bd2Var.g0.e.setTranslationX(-an.M(8.0f));
                bd2Var.g0.e.setAnimation(bd2Var.W0);
                break;
            case 1:
                of2 of2Var = ((dg2) obj).e;
                if (of2Var != null) {
                    of2Var.j();
                    break;
                }
                break;
            case 2:
                ((ng2) obj).p();
                break;
            case 3:
                ((jh2) obj).setVisibility(8);
                break;
            case 4:
                zh2 zh2Var = (zh2) ((xef) obj).b;
                yh2 yh2Var = zh2Var.b;
                if (yh2Var != null) {
                    yh2Var.a(true);
                }
                zh2Var.a.S5(true);
                break;
            case 5:
                ((gg) obj).a(0);
                break;
            case 6:
                kk2 kk2Var = (kk2) obj;
                kce kceVar = kk2Var.Y1;
                if (kceVar != null) {
                    kceVar.O(true);
                }
                kk2Var.U0(true);
                break;
            case 7:
                tk2 tk2Var = (tk2) ((h3a) obj).b;
                tk2Var.c.j3.O(true);
                tk2Var.o0();
                break;
            case 8:
                ((kl2) obj).invalidateSelf();
                break;
            case 9:
                ((gn2) obj).dismiss();
                break;
            case 10:
                ((rp2) obj).g = -1L;
                break;
            case 11:
                ((tp2) obj).a();
                break;
            case 12:
                ((bu2) obj).a();
                break;
            case 13:
                ((zu2) obj).invalidateOptionsMenu();
                break;
            case 14:
                xu2 xu2Var = (xu2) obj;
                Runnable runnable = xu2Var.b;
                if (runnable != null) {
                    runnable.run();
                    xu2Var.b = null;
                    break;
                }
                break;
            case 15:
                bv2.b((bv2) obj);
                break;
            case 16:
                iv2 iv2Var = (iv2) obj;
                ArrayList arrayList = iv2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                iv2Var.invalidateSelf();
                break;
            case 17:
                ((xv2) obj).invalidateSelf();
                break;
            case 18:
                yv2 yv2Var = (yv2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                yv2Var.getClass();
                sb.append(yv2Var.a);
                sb.append("_");
                String j = uwb.j(sb, yv2Var.b ? 1 : 0, ".png");
                HashMap hashMap = o24.a;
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
                            lk4.g(th, true);
                            bitmap2 = bitmap;
                            if (bitmap2 != null) {
                            }
                            yv2.f.remove(Integer.valueOf(yv2Var.c));
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = null;
                    }
                    bitmap2 = bitmap;
                } catch (Throwable th3) {
                    if (z31.a) {
                        lk4.e("Error loading emoji", th3);
                    }
                }
                if (bitmap2 != null) {
                    yv2.e.put(yv2Var.c, bitmap2);
                    wt3 wt3Var = o24.l;
                    an.r(wt3Var);
                    an.h3(wt3Var);
                }
                yv2.f.remove(Integer.valueOf(yv2Var.c));
            case 19:
                ((s50) obj).o(true);
                break;
            case 20:
                ((c13) obj).a.d();
                break;
            case 21:
                q23 q23Var = (q23) obj;
                long j2 = q23Var.b;
                if (j2 > 0) {
                    long j3 = j2 - 1;
                    q23Var.b = j3;
                    q23Var.a.l(j3);
                }
                if (q23Var.b <= 0) {
                    q23Var.c = false;
                }
                if (q23Var.c) {
                    an.i3(q23Var.d, 1000L);
                    break;
                }
                break;
            case 22:
                ((g33) obj).X1.O(true);
                break;
            case 23:
                y53 y53Var = ((x53) obj).c;
                TLRPC.Peer peer = y53Var.X1;
                e eVar = y53Var.Z1;
                p63 p63Var = new p63(eVar, peer, y53Var.a2, y53Var.S1.size() > 1, y53Var.R1);
                if (eVar.getParentActivity() == null) {
                    p63Var.show();
                    break;
                } else {
                    eVar.showDialog(p63Var);
                    break;
                }
            case 24:
                ((g73) obj).e().v(new p45("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 25:
                i83 i83Var = (i83) obj;
                bb4 bb4Var = i83Var.b.M;
                if (bb4Var != null) {
                    bb4Var.b();
                }
                i83Var.b.k();
                break;
            case 26:
                ((ValueAnimator) obj).start();
                break;
            case 27:
                e eVar2 = ((s93) obj).k2.s;
                if (!(eVar2 instanceof qx1)) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new w09(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new w09(eVar2, 11, false));
                    break;
                }
                break;
            case 28:
                ef3 ef3Var = (ef3) obj;
                nl Q = ef3Var.Q();
                ef3Var.V(Q, 1028, new af3(Q));
                ef3Var.f.d();
                break;
            default:
                nf3 nf3Var = (nf3) obj;
                if (nf3Var.d0 >= 300000) {
                    nf3Var.n.D();
                    nf3Var.d0 = 0L;
                    break;
                }
                break;
        }
    }
}
