// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class vv6 implements v68, ps, vj6, hd1, vfa, ne7, en9, i2b, m36, to9, iie, mp4, SuccessContinuation, bv4, i68, v0b, u9 {
    public static vv6 c;
    public Object a;
    public static final Object b = new Object();
    public static final vxg d = new vxg(1);

    public vv6(byte b2) {
        j4h j4hVar;
        switch (b2) {
            case 2:
                if (Build.VERSION.SDK_INT < 26) {
                    this.a = new w4(this);
                    break;
                } else {
                    this.a = new x4(this);
                    break;
                }
            case 26:
                this.a = new dv6();
                break;
            default:
                try {
                    j4hVar = (j4h) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    j4hVar = d;
                }
                j4h[] j4hVarArr = {vxg.b, j4hVar};
                a3h a3hVar = new a3h();
                a3hVar.a = j4hVarArr;
                Charset charset = lyg.a;
                this.a = a3hVar;
                break;
        }
    }

    public static vv6 G() {
        vv6 vv6Var;
        synchronized (b) {
            vv6Var = c;
            if (vv6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                Looper looper = handlerThread.getLooper();
                vv6 vv6Var2 = new vv6();
                mp9 mp9Var = new mp9(looper);
                Looper.getMainLooper();
                vv6Var2.a = mp9Var;
                c = vv6Var2;
                vv6Var = vv6Var2;
            }
        }
        return vv6Var;
    }

    public static Task K(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        vsf.a(1, new y15((Object) callable, (Object) taskCompletionSource, (byte) 21));
        return taskCompletionSource.getTask();
    }

    @Override // vj6
    public final void A() {
        ((df0) this.a).a.invalidate();
    }

    @Override // to9
    public final boolean B(int i) {
        f17 N = ((ChatAttachAlertPhotoLayout) this.a).V.N(i);
        return N != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(N.C));
    }

    @Override // hd1
    public final boolean C(String str, ad1 ad1Var) {
        return false;
    }

    @Override // ne7
    public final void C0(int i, int i2, CharSequence charSequence, boolean z) {
        ge1 ge1Var = ((me1) this.a).f;
        if (ge1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ge1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                o24.l(spannableStringBuilder, ge1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            ge1Var.setText(spannableStringBuilder);
            ge1Var.setSelection(i + charSequence.length());
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        boolean z;
        int b2;
        int c2;
        boolean z2;
        int d2 = h8fVar.d();
        ar arVar = (ar) this.a;
        Context context = arVar.e;
        int d3 = h8fVar.d();
        ActionBarContextView actionBarContextView = arVar.H;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) arVar.H.getLayoutParams();
            if (arVar.H.isShown()) {
                if (arVar.p0 == null) {
                    arVar.p0 = new Rect();
                    arVar.q0 = new Rect();
                }
                Rect rect = arVar.p0;
                Rect rect2 = arVar.q0;
                rect.set(h8fVar.b(), h8fVar.d(), h8fVar.c(), h8fVar.a());
                ViewGroup viewGroup = arVar.N;
                Method method = aoe.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                    }
                }
                int i = rect.top;
                int i2 = rect.left;
                int i3 = rect.right;
                ViewGroup viewGroup2 = arVar.N;
                WeakHashMap weakHashMap = dme.a;
                h8f a = wle.a(viewGroup2);
                if (a == null) {
                    c2 = 0;
                    b2 = 0;
                } else {
                    b2 = a.b();
                    c2 = a.c();
                }
                if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i;
                    marginLayoutParams.leftMargin = i2;
                    marginLayoutParams.rightMargin = i3;
                    z2 = true;
                }
                if (i <= 0 || arVar.P != null) {
                    View view2 = arVar.P;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != b2 || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = b2;
                            marginLayoutParams2.rightMargin = c2;
                            arVar.P.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    arVar.P = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b2;
                    layoutParams.rightMargin = c2;
                    arVar.N.addView(arVar.P, -1, layoutParams);
                }
                View view4 = arVar.P;
                r7 = view4 != null;
                if (r7 && view4.getVisibility() != 0) {
                    View view5 = arVar.P;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & TLObject.FLAG_13) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                }
                if (!arVar.U && r7) {
                    d3 = 0;
                }
                z = r7;
                r7 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                r7 = false;
            }
            if (r7) {
                arVar.H.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = arVar.P;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        return dme.i(view, d2 != d3 ? h8fVar.f(h8fVar.b(), d3, h8fVar.c(), h8fVar.a()) : h8fVar);
    }

    public v4 D(int i) {
        return null;
    }

    public v4 E(int i) {
        return null;
    }

    public final SparseIntArray F(long j) {
        return (SparseIntArray) ((dv6) this.a).f(j);
    }

    public final StringBuilder H() {
        x1 x1Var = (x1) this.a;
        if (!(x1Var instanceof qd8)) {
            return null;
        }
        StringBuilder sb = ((qd8) x1Var).b.b;
        if (sb.length() != 0) {
            return sb;
        }
        return null;
    }

    public boolean I(int i, int i2, Bundle bundle) {
        return false;
    }

    public final JSONObject J() {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.a;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(sr2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e) {
                        e = e;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        sr2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    sr2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            sr2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            sr2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override // i68
    public final void U0(Object obj) {
        dg6 dg6Var = (dg6) obj;
        zl3 zl3Var = (zl3) this.a;
        if (dg6Var == null || !zl3Var.v0) {
            return;
        }
        zq4.e(zl3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
    }

    @Override // ne7
    public final Paint.FontMetricsInt W() {
        return ((me1) this.a).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // hd1
    public final String X() {
        return ((hy0) this.a).m0;
    }

    @Override // mp4
    public final boolean b(fp4 fp4Var) {
        return false;
    }

    @Override // i2b
    public final float b0() {
        return w50.d(9.66f, wi0.h(((im1) this.a).X0), 0);
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        hh7 messageObject;
        ti1 ti1Var = (ti1) this.a;
        HashSet hashSet = ti1Var.u0;
        if ((view instanceof yn1) && (messageObject = ((yn1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                ti1Var.i1(true);
                ti1Var.W0();
                ti1Var.I.f();
                return;
            }
        }
        ti1Var.U0(view, f, f2);
    }

    @Override // to9
    public final void e(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        chatAttachAlertPhotoLayout.d0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.T.j1(true);
    }

    @Override // bv4
    public final Object f(cv4 cv4Var, o13 o13Var) {
        Object f = ((si4) this.a).f(new vc3(cv4Var, (byte) 0), o13Var);
        return f == k23.a ? f : fce.a;
    }

    @Override // i2b
    public final int f0() {
        im1 im1Var = (im1) this.a;
        return im1Var.Y0 + im1Var.Z0;
    }

    @Override // vfa
    public final int g0() {
        return 0;
    }

    @Override // vfa
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // vj6
    public final boolean h() {
        return false;
    }

    @Override // vj6
    public final boolean i(float f) {
        return false;
    }

    @Override // iie
    public final void invalidate() {
        ((vf2) ((mf2) this.a).b).invalidate();
    }

    @Override // u9
    public final void j(Object obj) {
        Map map = (Map) obj;
        az4 az4Var = (az4) this.a;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        wy4 wy4Var = (wy4) az4Var.F.pollFirst();
        if (wy4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = wy4Var.a;
            if (az4Var.c.q(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // to9
    public final boolean m(int i) {
        return ((ChatAttachAlertPhotoLayout) this.a).V.d(i) == 0;
    }

    @Override // vfa
    public final void o(boolean z, float f) {
        sqd sqdVar = (sqd) ((u11) this.a);
        int i = (int) (fqd.q * 100.0f);
        int i2 = (int) (f * 100.0f);
        fqd.q = f;
        if (i != i2) {
            ThemeActivity themeActivity = sqdVar.f.e;
            zm9 zm9Var = (zm9) themeActivity.b.N(themeActivity.j0);
            if (zm9Var != null) {
                ((ond) zm9Var.a).setText(oo6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (fqd.q * 100.0f))));
            }
            fqd.B(true);
        }
    }

    @Override // hd1
    public final void onDismiss() {
        hy0 hy0Var = (hy0) this.a;
        hy0Var.v("scan_qr_popup_closed", null);
        hy0Var.l0 = false;
    }

    @Override // mp4
    public final void p(hh7 hh7Var) {
        ht2 ht2Var = (ht2) this.a;
        ht2Var.s1.presentFragment(lea.M(ht2Var.a, hh7Var));
        ht2Var.dismiss();
    }

    @Override // i2b
    public final void r(boolean z) {
        Runnable runnable = ((im1) this.a).V0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // hd1
    public final void t(String str) {
        hy0 hy0Var = (hy0) this.a;
        try {
            hy0Var.T = System.currentTimeMillis();
            hy0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e) {
            lk4.g(e, true);
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        xsa xsaVar = (xsa) obj;
        m33 m33Var = ((k33) this.a).e;
        if (xsaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        h33 h33Var = m33.r;
        return Tasks.whenAll((Task<?>[]) new Task[]{m33Var.h(), m33Var.m.h((x43) m33Var.e.b, null)});
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    @Override // to9
    public final void v(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.a).c0 && (view instanceof un8)) {
            un8 un8Var = (un8) view;
            un8Var.y.c(un8Var);
        }
    }

    @Override // mp4
    public final boolean z() {
        return false;
    }

    @Override // vj6
    public final void a() {
    }

    @Override // mp4
    public final void c() {
    }

    @Override // vj6
    public final void k() {
    }

    @Override // vfa
    public final void x() {
    }

    @Override // hd1
    public final void B0(jv7 jv7Var) {
    }

    @Override // ne7
    public final void L0(String str) {
    }

    @Override // vj6
    public final void g(boolean z) {
    }

    public void s(int i) {
    }

    public void y(int i) {
    }

    @Override // ne7
    public final void j0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // mp4
    public final void l(hh7 hh7Var, View view, int i) {
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }

    @Override // ne7
    public final void w(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public /* synthetic */ vv6(Object obj) {
        this.a = obj;
    }
}
