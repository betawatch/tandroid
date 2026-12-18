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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class vg implements wd, mr7, ci3, ir3, qo7, joc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vg(omb ombVar, rvc rvcVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = ombVar;
        this.e = rvcVar;
        this.c = context;
        this.b = z;
    }

    @Override // qo7
    public final boolean b(TLRPC.TL_error tL_error) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.d;
        e eVar = (e) this.e;
        RectF rectF = ProfileActivity.v7;
        return profileActivity.W2(zArr, this.b, eVar, tL_error);
    }

    @Override // joc
    public final void c(Exception exc) {
        sr9 sr9Var = (sr9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        x90 x90Var = (x90) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new of9(sr9Var, countDownLatch, (byte) 17)).start();
            ExecutorService executorService = dwc.a;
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
        taskCompletionSource.trySetResult(x90Var);
    }

    @Override // ir3
    public final void d(TLRPC.TL_error tL_error, String str) {
        ns3 ns3Var = (ns3) this.c;
        jr3 jr3Var = (jr3) this.d;
        jr3 jr3Var2 = (jr3) this.e;
        if (ns3Var.r != 4) {
            return;
        }
        if (str != null) {
            cm.g3(new l43(ns3Var, str, jr3Var2, (byte) 9), Math.max(0L, (ns3Var.Z + 1200) - SystemClock.uptimeMillis()));
            return;
        }
        ns3Var.J(3);
        ns3Var.N = jr3Var;
        ns3Var.I.f(false);
        ns3Var.j(0L, 240L);
        if (!this.b) {
            ns3Var.M = null;
        }
        ns3Var.w.e(jr3Var.a(), false);
        ns3Var.w.setRevert(ns3Var.M != null);
        ns3Var.G(false);
        ns3.K(tL_error);
    }

    @Override // ci3
    public final hp9 e(int i, nkc nkcVar, int[] iArr) {
        fi3 fi3Var = (fi3) this.c;
        ai3 ai3Var = (ai3) this.d;
        int[] iArr2 = (int[]) this.e;
        fi3Var.getClass();
        uh3 uh3Var = new uh3(fi3Var, ai3Var);
        int i2 = iArr2[i];
        sz5 p = uz5.p();
        for (int i3 = 0; i3 < nkcVar.a; i3++) {
            p.c(new wh3(i, nkcVar, i3, ai3Var, iArr[i3], this.b, uh3Var, i2));
        }
        return p.g();
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                lx2 lx2Var = (lx2) this.e;
                if (!z) {
                    atomicBoolean.set(true);
                    lx2Var.accept(Boolean.TRUE);
                    break;
                } else {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        break;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
            case 1:
                zw1 zw1Var = (zw1) this.c;
                ep7 ep7Var = (ep7) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                boolean z2 = this.b;
                zw1Var.getClass();
                ep7Var.E2 = 1;
                ep7.e1().edit().putInt("secretWebpage2", zw1Var.getMessagesController().E2).commit();
                zw1Var.c6 = null;
                zw1Var.yb(charSequence, z2);
                break;
            case 7:
                boolean z3 = this.b;
                ho7 ho7Var = (ho7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                hy9 hy9Var = (hy9) this.e;
                int i2 = hy9Var.b;
                if (!z3) {
                    ho7Var.run();
                    break;
                } else {
                    String trim = editTextBoldCursor.getText().toString().trim();
                    if (!TextUtils.isEmpty(trim)) {
                        TL_iv.pageBlockButtonRow d = hy9Var.d();
                        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
                        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
                        if ((inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id : 0L) > 0) {
                            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                            TL_iv.pageBlockButtonRow d2 = hy9Var.d();
                            TL_keyboard.PageButton pageButton2 = (d2 == null || i2 < 0 || i2 >= d2.buttons.size()) ? null : d2.buttons.get(i2);
                            TL_keyboard.InlineButtonType inlineButtonType2 = pageButton2 != null ? pageButton2.type : null;
                            tL_inlineButtonTypeUserProfile.user_id = inlineButtonType2 instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType2).user_id : 0L;
                            hy9Var.a(trim, tL_inlineButtonTypeUserProfile);
                            break;
                        }
                    }
                }
                break;
            default:
                omb ombVar = (omb) this.d;
                rvc rvcVar = (rvc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = ombVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(cm.L3(trim2.toString()))) {
                    cm.w1(ombVar);
                    ee eeVar2 = new ee(3, z4 ? null : new y93(), context2);
                    eeVar2.r(250L);
                    rvcVar.a(trim2, new a08((Object) eeVar2, (Object) eeVar, (Object) ombVar, (byte) 12));
                    break;
                } else {
                    ombVar.setErrorText(".");
                    cm.D3(-6.0f, ombVar, null);
                    uy0.H.a();
                    cm.H3(ombVar);
                    break;
                }
                break;
        }
    }

    @Override // mr7
    public final void run(long j) {
        gr2 gr2Var = (gr2) this.c;
        ee eeVar = (ee) this.d;
        String str = (String) this.e;
        eeVar.dismiss();
        if (j == 0) {
            return;
        }
        gr2Var.b = -j;
        gr2Var.c = gr2Var.getMessagesController().M0(Long.valueOf(j));
        gr2Var.g0(str, this.b);
    }

    public /* synthetic */ vg(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ vg(e eVar, r18 r18Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = r18Var;
        this.e = charSequence;
        this.b = z;
    }

    public /* synthetic */ vg(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
