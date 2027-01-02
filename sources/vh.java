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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh implements te, bg7, jd3, im3, dd7, qcf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vh(yc ycVar, qjf qjfVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = ycVar;
        this.e = qjfVar;
        this.c = context;
        this.b = z;
    }

    @Override // qcf
    public final void b(Exception exc) {
        mc9 mc9Var = (mc9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        z90 z90Var = (z90) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new u09(mc9Var, countDownLatch, (byte) 23)).start();
            ExecutorService executorService = ckf.a;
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
        taskCompletionSource.trySetResult(z90Var);
    }

    @Override // dd7
    public final boolean c(bvb bvbVar) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.d;
        e eVar = (e) this.e;
        RectF rectF = ProfileActivity.o7;
        return profileActivity.a3(zArr, this.b, eVar, bvbVar);
    }

    @Override // jd3
    public final da9 e(int i, l8f l8fVar, int[] iArr) {
        md3 md3Var = (md3) this.c;
        hd3 hd3Var = (hd3) this.d;
        int[] iArr2 = (int[]) this.e;
        md3Var.getClass();
        bd3 bd3Var = new bd3(md3Var, hd3Var);
        int i2 = iArr2[i];
        vp5 p = xp5.p();
        for (int i3 = 0; i3 < l8fVar.a; i3++) {
            p.c(new dd3(i, l8fVar, i3, hd3Var, iArr[i3], this.b, bd3Var, i2));
        }
        return p.g();
    }

    @Override // im3
    public final void f(bvb bvbVar, String str) {
        on3 on3Var = (on3) this.c;
        jm3 jm3Var = (jm3) this.d;
        jm3 jm3Var2 = (jm3) this.e;
        if (on3Var.r != 4) {
            return;
        }
        if (str != null) {
            pm.i3(new qu2(on3Var, str, jm3Var2, (byte) 11), Math.max(0L, (on3Var.Z + 1200) - SystemClock.uptimeMillis()));
            return;
        }
        on3Var.K(3);
        on3Var.N = jm3Var;
        on3Var.I.f(false);
        on3Var.i(0L, 240L);
        if (!this.b) {
            on3Var.M = null;
        }
        on3Var.w.e(jm3Var.a(), false);
        on3Var.w.setRevert(on3Var.M != null);
        on3Var.H(false);
        on3.L(bvbVar);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                dt2 dt2Var = (dt2) this.e;
                if (!z) {
                    atomicBoolean.set(true);
                    dt2Var.accept(Boolean.TRUE);
                    break;
                } else {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        break;
                    } catch (Exception e) {
                        xc4.g(e, true);
                        return;
                    }
                }
            case 1:
                ku1 ku1Var = (ku1) this.c;
                rd7 rd7Var = (rd7) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                boolean z2 = this.b;
                ku1Var.getClass();
                rd7Var.E2 = 1;
                rd7.g1().edit().putInt("secretWebpage2", ku1Var.getMessagesController().E2).commit();
                ku1Var.e6 = null;
                ku1Var.Fb(charSequence, z2);
                break;
            case 7:
                boolean z3 = this.b;
                uc7 uc7Var = (uc7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                yq yqVar = (yq) this.e;
                int i2 = yqVar.b;
                if (!z3) {
                    uc7Var.run();
                    break;
                } else {
                    String trim = editTextBoldCursor.getText().toString().trim();
                    if (!TextUtils.isEmpty(trim)) {
                        zic w = yqVar.w();
                        qkc qkcVar = (w == null || i2 < 0 || i2 >= w.buttons.size()) ? null : w.buttons.get(i2);
                        bxb bxbVar = qkcVar == null ? null : qkcVar.type;
                        if ((bxbVar instanceof kxb ? ((kxb) bxbVar).user_id : 0L) > 0) {
                            kxb kxbVar = new kxb();
                            zic w2 = yqVar.w();
                            qkc qkcVar2 = (w2 == null || i2 < 0 || i2 >= w2.buttons.size()) ? null : w2.buttons.get(i2);
                            bxb bxbVar2 = qkcVar2 != null ? qkcVar2.type : null;
                            kxbVar.user_id = bxbVar2 instanceof kxb ? ((kxb) bxbVar2).user_id : 0L;
                            yqVar.e(trim, kxbVar);
                            break;
                        }
                    }
                }
                break;
            default:
                yc ycVar = (yc) this.d;
                qjf qjfVar = (qjf) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = ycVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(pm.N3(trim2.toString()))) {
                    pm.x1(ycVar);
                    bf bfVar2 = new bf(3, z4 ? null : new e53(), context2);
                    bfVar2.r(250L);
                    qjfVar.a(trim2, new rq6((Object) bfVar2, (Object) bfVar, (Object) ycVar, (byte) 18));
                    break;
                } else {
                    ycVar.setErrorText(".");
                    pm.F3(-6.0f, ycVar, null);
                    yx0.H.a();
                    pm.J3(ycVar);
                    break;
                }
                break;
        }
    }

    @Override // bg7
    public final void run(long j) {
        dn2 dn2Var = (dn2) this.c;
        bf bfVar = (bf) this.d;
        String str = (String) this.e;
        bfVar.dismiss();
        if (j == 0) {
            return;
        }
        dn2Var.b = -j;
        dn2Var.c = dn2Var.getMessagesController().O0(Long.valueOf(j));
        dn2Var.e0(str, this.b);
    }

    public /* synthetic */ vh(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ vh(e eVar, fq7 fq7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = fq7Var;
        this.e = charSequence;
        this.b = z;
    }

    public /* synthetic */ vh(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
