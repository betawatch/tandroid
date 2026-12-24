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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh implements we, ys7, hj3, ms3, bq7, pqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vh(lob lobVar, dyc dycVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = lobVar;
        this.e = dycVar;
        this.c = context;
        this.b = z;
    }

    @Override // bq7
    public final boolean b(TLRPC.TL_error tL_error) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.d;
        e eVar = (e) this.e;
        RectF rectF = ProfileActivity.o7;
        return profileActivity.a3(zArr, this.b, eVar, tL_error);
    }

    @Override // pqc
    public final void c(Exception exc) {
        kt9 kt9Var = (kt9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        xa0 xa0Var = (xa0) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new bh9(kt9Var, countDownLatch, (byte) 21)).start();
            ExecutorService executorService = pyc.a;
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
        taskCompletionSource.trySetResult(xa0Var);
    }

    @Override // ms3
    public final void d(TLRPC.TL_error tL_error, String str) {
        ut3 ut3Var = (ut3) this.c;
        ns3 ns3Var = (ns3) this.d;
        ns3 ns3Var2 = (ns3) this.e;
        if (ut3Var.r != 4) {
            return;
        }
        if (str != null) {
            cn.h3(new x33(ut3Var, str, ns3Var2, (byte) 10), Math.max(0L, (ut3Var.Z + 1200) - SystemClock.uptimeMillis()));
            return;
        }
        ut3Var.J(3);
        ut3Var.N = ns3Var;
        ut3Var.I.f(false);
        ut3Var.j(0L, 240L);
        if (!this.b) {
            ut3Var.M = null;
        }
        ut3Var.w.e(ns3Var.a(), false);
        ut3Var.w.setRevert(ut3Var.M != null);
        ut3Var.G(false);
        ut3.K(tL_error);
    }

    @Override // hj3
    public final zq9 e(int i, rmc rmcVar, int[] iArr) {
        kj3 kj3Var = (kj3) this.c;
        fj3 fj3Var = (fj3) this.d;
        int[] iArr2 = (int[]) this.e;
        kj3Var.getClass();
        zi3 zi3Var = new zi3(kj3Var, fj3Var);
        int i2 = iArr2[i];
        z06 p = b16.p();
        for (int i3 = 0; i3 < rmcVar.a; i3++) {
            p.c(new bj3(i, rmcVar, i3, fj3Var, iArr[i3], this.b, zi3Var, i2));
        }
        return p.g();
    }

    @Override // ys7
    public final void run(long j) {
        js2 js2Var = (js2) this.c;
        ef efVar = (ef) this.d;
        String str = (String) this.e;
        efVar.dismiss();
        if (j == 0) {
            return;
        }
        js2Var.b = -j;
        js2Var.c = js2Var.getMessagesController().N0(Long.valueOf(j));
        js2Var.g0(str, this.b);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                oy2 oy2Var = (oy2) this.e;
                if (!z) {
                    atomicBoolean.set(true);
                    oy2Var.accept(Boolean.TRUE);
                    break;
                } else {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        break;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
            case 1:
                yx1 yx1Var = (yx1) this.c;
                pq7 pq7Var = (pq7) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                boolean z2 = this.b;
                yx1Var.getClass();
                pq7Var.E2 = 1;
                pq7.f1().edit().putInt("secretWebpage2", yx1Var.getMessagesController().E2).commit();
                yx1Var.d6 = null;
                yx1Var.Bb(charSequence, z2);
                break;
            case 7:
                boolean z3 = this.b;
                sp7 sp7Var = (sp7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                yz9 yz9Var = (yz9) this.e;
                int i2 = yz9Var.b;
                if (!z3) {
                    sp7Var.run();
                    break;
                } else {
                    String trim = editTextBoldCursor.getText().toString().trim();
                    if (!TextUtils.isEmpty(trim)) {
                        TL_iv.pageBlockButtonRow d = yz9Var.d();
                        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
                        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
                        if ((inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id : 0L) > 0) {
                            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                            TL_iv.pageBlockButtonRow d2 = yz9Var.d();
                            TL_keyboard.PageButton pageButton2 = (d2 == null || i2 < 0 || i2 >= d2.buttons.size()) ? null : d2.buttons.get(i2);
                            TL_keyboard.InlineButtonType inlineButtonType2 = pageButton2 != null ? pageButton2.type : null;
                            tL_inlineButtonTypeUserProfile.user_id = inlineButtonType2 instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType2).user_id : 0L;
                            yz9Var.a(trim, tL_inlineButtonTypeUserProfile);
                            break;
                        }
                    }
                }
                break;
            default:
                lob lobVar = (lob) this.d;
                dyc dycVar = (dyc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = lobVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(cn.M3(trim2.toString()))) {
                    cn.x1(lobVar);
                    ef efVar2 = new ef(3, z4 ? null : new cb3(), context2);
                    efVar2.r(250L);
                    dycVar.a(trim2, new n18((Object) efVar2, (Object) efVar, (Object) lobVar, (byte) 15));
                    break;
                } else {
                    lobVar.setErrorText(".");
                    cn.E3(-6.0f, lobVar, null);
                    tz0.H.a();
                    cn.I3(lobVar);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vh(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ vh(e eVar, f38 f38Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = f38Var;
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
