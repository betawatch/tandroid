// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf implements ed, mg7, rd3, lm3, od7, z7c {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zf(l7b l7bVar, zec zecVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = l7bVar;
        this.e = zecVar;
        this.c = context;
        this.b = z;
    }

    @Override // od7
    public final boolean b(TLRPC.TL_error tL_error) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.d;
        e eVar = (e) this.e;
        RectF rectF = ProfileActivity.Z6;
        return profileActivity.D2(zArr, this.b, eVar, tL_error);
    }

    @Override // lm3
    public final void c(TLRPC.TL_error tL_error, String str) {
        ln3 ln3Var = (ln3) this.c;
        mm3 mm3Var = (mm3) this.d;
        mm3 mm3Var2 = (mm3) this.e;
        if (ln3Var.r != 4) {
            return;
        }
        if (str != null) {
            gl.e3(new lv2(ln3Var, str, mm3Var2, (byte) 12), Math.max(0L, (ln3Var.W + 1200) - SystemClock.uptimeMillis()));
            return;
        }
        ln3Var.J(3);
        ln3Var.K = mm3Var;
        ln3Var.F.f(false);
        ln3Var.l(0L, 240L);
        if (!this.b) {
            ln3Var.J = null;
        }
        ln3Var.w.e(mm3Var.a(), false);
        ln3Var.w.setRevert(ln3Var.J != null);
        ln3Var.G(false);
        ln3.K(tL_error);
    }

    @Override // z7c
    public final void e(Exception exc) {
        be9 be9Var = (be9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        d80 d80Var = (d80) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new v19(be9Var, countDownLatch, (byte) 18)).start();
            ExecutorService executorService = lfc.a;
            boolean z2 = false;
            try {
                long j = 2000000000;
                long nanoTime = System.nanoTime() + 2000000000;
                while (true) {
                    try {
                        try {
                            countDownLatch.await(j, TimeUnit.NANOSECONDS);
                            break;
                        } catch (InterruptedException unused) {
                            j = nanoTime - System.nanoTime();
                            z2 = true;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                }
            } catch (Throwable th2) {
                th = th2;
                z = z2;
            }
        }
        taskCompletionSource.trySetResult(d80Var);
    }

    @Override // rd3
    public final rb9 f(int i, k4c k4cVar, int[] iArr) {
        ud3 ud3Var = (ud3) this.c;
        pd3 pd3Var = (pd3) this.d;
        int[] iArr2 = (int[]) this.e;
        ud3Var.getClass();
        kd3 kd3Var = new kd3(ud3Var, pd3Var);
        int i2 = iArr2[i];
        lp5 p = op5.p();
        for (int i3 = 0; i3 < k4cVar.a; i3++) {
            p.c(new ld3(i, k4cVar, i3, pd3Var, iArr[i3], this.b, kd3Var, i2));
        }
        return p.f();
    }

    @Override // mg7
    public final void run(long j) {
        zn2 zn2Var = (zn2) this.c;
        hd hdVar = (hd) this.d;
        String str = (String) this.e;
        hdVar.dismiss();
        if (j == 0) {
            return;
        }
        zn2Var.b = -j;
        zn2Var.c = zn2Var.getMessagesController().M0(Long.valueOf(j));
        zn2Var.X(str, this.b);
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                yt2 yt2Var = (yt2) this.e;
                if (!z) {
                    atomicBoolean.set(true);
                    yt2Var.accept(Boolean.TRUE);
                    break;
                } else {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        break;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        return;
                    }
                }
            case 1:
                cv1 cv1Var = (cv1) this.c;
                ce7 ce7Var = (ce7) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                boolean z2 = this.b;
                cv1Var.getClass();
                ce7Var.z2 = 1;
                ce7.e1().edit().putInt("secretWebpage2", cv1Var.getMessagesController().z2).commit();
                cv1Var.Z5 = null;
                cv1Var.tb(charSequence, z2);
                break;
            case 7:
                boolean z3 = this.b;
                tc7 tc7Var = (tc7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                uk9 uk9Var = (uk9) this.e;
                int i2 = uk9Var.b;
                if (!z3) {
                    tc7Var.run();
                    break;
                } else {
                    String trim = editTextBoldCursor.getText().toString().trim();
                    if (!TextUtils.isEmpty(trim)) {
                        TL_iv.pageBlockButtonRow d = uk9Var.d();
                        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
                        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
                        if ((inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id : 0L) > 0) {
                            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                            TL_iv.pageBlockButtonRow d2 = uk9Var.d();
                            TL_keyboard.PageButton pageButton2 = (d2 == null || i2 < 0 || i2 >= d2.buttons.size()) ? null : d2.buttons.get(i2);
                            TL_keyboard.InlineButtonType inlineButtonType2 = pageButton2 != null ? pageButton2.type : null;
                            tL_inlineButtonTypeUserProfile.user_id = inlineButtonType2 instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType2).user_id : 0L;
                            uk9Var.a(trim, tL_inlineButtonTypeUserProfile);
                            break;
                        }
                    }
                }
                break;
            default:
                l7b l7bVar = (l7b) this.d;
                zec zecVar = (zec) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = l7bVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(gl.J3(trim2.toString()))) {
                    gl.u1(l7bVar);
                    hd hdVar2 = new hd(3, z4 ? null : new g63(), context2);
                    hdVar2.q(250L);
                    zecVar.a(trim2, new uu7((Object) hdVar2, (Object) hdVar, (Object) l7bVar, (byte) 11));
                    break;
                } else {
                    l7bVar.setErrorText(".");
                    gl.B3(-6.0f, l7bVar, null);
                    yw0.E.a();
                    gl.F3(l7bVar);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zf(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ zf(e eVar, ap7 ap7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = ap7Var;
        this.e = charSequence;
        this.b = z;
    }

    public /* synthetic */ zf(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
