// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zc extends LinearLayout {
    public final yc a;
    public final a89 b;
    public final xc c;
    public final View d;
    public final View e;
    public final LinearLayout f;
    public final xo h;
    public final uc n;
    public int r;
    public cd s;
    public final /* synthetic */ dd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(dd ddVar, Context context) {
        super(context);
        this.w = ddVar;
        this.r = -1;
        byte b = 1;
        setOrientation(1);
        int i = eve.y8;
        ave aveVar = ddVar.d;
        int u0 = eve.u0(i, aveVar);
        int q1 = eve.q1(0.5f, u0);
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView m = vd4.m(context, R.drawable.smiles_inputsearch);
        m.setScaleType(ImageView.ScaleType.CENTER);
        m.setColorFilter(new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(m, f2i.d(24, 24.0f, (md6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
        byte b2 = 0;
        yc ycVar = new yc(context, (byte) 0);
        this.a = ycVar;
        ycVar.setTextSize(1, 16.0f);
        ycVar.setTextColor(u0);
        ycVar.setHintTextColor(q1);
        ycVar.setCursorColor(eve.u0(eve.xi, aveVar));
        ycVar.setCursorSize(pm.M(18.0f));
        ycVar.setCursorWidth(1.5f);
        ycVar.setBackground(null);
        ycVar.setPadding(0, 0, 0, 0);
        ycVar.setSingleLine();
        ycVar.setInputType(524289);
        ycVar.setImeOptions(268435459);
        ycVar.setHint(md6.M0(2131754272, null));
        ycVar.setGravity((md6.a0 ? 5 : 3) | 16);
        ycVar.setOnEditorActionListener(new u6(this, b));
        ycVar.addTextChangedListener(new u(this, r12));
        frameLayout.addView(ycVar, f2i.d(-1, -1.0f, jq7.D1, 52.0f, 0.0f, 16.0f, 0.0f));
        addView(frameLayout, f2i.o(-1, 48));
        View view = new View(context);
        this.d = view;
        view.setBackgroundColor(eve.q1(0.1f, u0));
        addView(view, new LinearLayout.LayoutParams(-1, Math.max(1, pm.M(0.5f))));
        a89 a89Var = new a89(context, aveVar);
        this.b = a89Var;
        a89Var.setLayoutManager(new h66());
        xc xcVar = new xc(ddVar, b2);
        this.c = xcVar;
        a89Var.setAdapter(xcVar);
        a89Var.setVerticalScrollBarEnabled(false);
        a89Var.setOverScrollMode(2);
        a89Var.setItemAnimator(null);
        a89Var.setClipToPadding(false);
        a89Var.setPadding(0, pm.M(2.0f), 0, pm.M(2.0f));
        a89Var.setSelectorDrawableColor(eve.q1(0.06f, u0));
        a89Var.setOnItemClickListener(new t(this, r12));
        a89Var.l(new x(this, (byte) 2));
        addView(a89Var, f2i.o(-1, 0));
        View view2 = new View(context);
        this.e = view2;
        view2.setBackgroundColor(aveVar != null ? aveVar.a() : eve.I.o() ? 1023410176 : 251658240);
        addView(view2, f2i.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 8));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pm.M(16.0f), pm.M(12.0f), pm.M(16.0f), pm.M(14.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(u0);
        textView.setText(md6.M0(2131754280, null));
        frameLayout2.addView(textView, f2i.e(-2, -2, (md6.a0 ? 5 : 3) | 16));
        xo xoVar = new xo(context, false, true, true);
        this.h = xoVar;
        xoVar.setTextSize(pm.M(15.0f));
        xoVar.setTextColor(u0);
        xoVar.setGravity(md6.a0 ? 3 : 5);
        xoVar.b(0.6f, 240L, q33.h);
        frameLayout2.addView(xoVar, f2i.e(jq7.E1, 20, (md6.a0 ? (byte) 3 : (byte) 5) | 16));
        linearLayout.addView(frameLayout2, f2i.o(-1, 20));
        uc ucVar = new uc(context, aveVar);
        this.n = ucVar;
        ucVar.setListener(new l0(this, (byte) 9));
        linearLayout.addView(ucVar, f2i.k(-14.0f, -4.0f, -14.0f, -14.0f, -1, 56));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        addView(linearLayout, f2i.o(-1, 84));
    }

    public final void a() {
        h66 h66Var;
        dd ddVar = this.w;
        if (ddVar.N || ddVar.M || (h66Var = (h66) this.b.getLayoutManager()) == null || h66Var.M0() < this.c.b() - 4) {
            return;
        }
        ddVar.o(false);
    }

    public final void b(int i, boolean z) {
        String M0;
        int i2 = this.r;
        if (i2 == i) {
            return;
        }
        boolean z2 = false;
        boolean z3 = i > i2;
        this.r = i;
        String str = oc.i[i];
        str.getClass();
        switch (str) {
            case "expert":
                M0 = md6.M0(2131754279, null);
                break;
            case "fast":
                M0 = md6.M0(2131754278, null);
                break;
            case "ultra":
                M0 = md6.M0(2131754275, null);
                break;
            default:
                M0 = md6.M0(2131754277, null);
                break;
        }
        if (z && isAttachedToWindow()) {
            z2 = true;
        }
        this.h.c(M0, z2, !z3);
    }

    public final void c() {
        dd ddVar = this.w;
        ArrayList arrayList = ddVar.T;
        ArrayList arrayList2 = ddVar.V;
        arrayList2.clear();
        boolean z = TextUtils.isEmpty(ddVar.K) && !arrayList.isEmpty();
        if (z) {
            arrayList2.add(new ad(3, null, md6.M0(2131754269, null)));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                wfd wfdVar = (wfd) obj;
                wfd e = dd.e(wfdVar.id, ddVar.Q);
                if (e != null) {
                    wfdVar = e;
                }
                arrayList2.add(new ad(0, wfdVar, null));
            }
            arrayList2.add(new ad(3, null, md6.M0(2131754271, null)));
        }
        ArrayList arrayList3 = ddVar.J;
        int size2 = arrayList3.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList3.get(i3);
            i3++;
            wfd wfdVar2 = (wfd) obj2;
            if (!z || dd.e(wfdVar2.id, arrayList) == null) {
                arrayList2.add(new ad(0, wfdVar2, null));
                i2++;
            }
        }
        if (ddVar.N || !ddVar.M) {
            arrayList2.add(new ad(1, null, null));
        } else if (i2 == 0 && !z) {
            arrayList2.add(new ad(2, null, null));
        }
        this.c.f();
        requestLayout();
    }

    public final void d(boolean z) {
        dd ddVar = this.w;
        dgd dgdVar = (dgd) ddVar.y.h;
        int i = (dgdVar == null || !dgdVar.effort_supported) ? 8 : 0;
        LinearLayout linearLayout = this.f;
        if (linearLayout.getVisibility() != i) {
            this.e.setVisibility(i);
            linearLayout.setVisibility(i);
            requestLayout();
        }
        String b = ddVar.y.b();
        int i2 = 0;
        while (true) {
            if (i2 >= 4) {
                i2 = 1;
                break;
            } else if (TextUtils.equals(oc.i[i2], b)) {
                break;
            } else {
                i2++;
            }
        }
        b(i2, z);
        uc ucVar = this.n;
        if (ucVar.H || ucVar.I) {
            return;
        }
        ValueAnimator valueAnimator = ucVar.s;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            float f = i2;
            if (Math.abs(ucVar.e - f) >= 0.001f) {
                if (z) {
                    ucVar.a(i2);
                    return;
                }
                ucVar.e = f;
                boolean z2 = f > ((float) ucVar.b) - 1.5f;
                ucVar.r = z2;
                ucVar.n = z2 ? 1.0f : 0.0f;
                ucVar.invalidate();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        float f2;
        int M;
        float f3 = 48.0f;
        int max = Math.max(1, pm.M(0.5f)) + pm.M(48.0f);
        dd ddVar = this.w;
        dgd dgdVar = (dgd) ddVar.y.h;
        if (dgdVar != null && dgdVar.effort_supported) {
            max += pm.M(96.0f);
        }
        int size = View.MeasureSpec.getMode(i2) == 0 ? ConnectionsManager.DEFAULT_DATACENTER_ID : View.MeasureSpec.getSize(i2);
        int M2 = pm.M(4.0f);
        ArrayList arrayList = ddVar.V;
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                f = 55.0f;
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            ad adVar = (ad) obj;
            wfd wfdVar = adVar.b;
            if (wfdVar != null) {
                int size3 = View.MeasureSpec.getSize(i);
                cd cdVar = this.s;
                if (cdVar == null) {
                    f2 = f3;
                    cdVar = new cd(ddVar, getContext());
                    this.s = cdVar;
                } else {
                    f2 = f3;
                }
                String str = ddVar.P;
                if (str == null) {
                    dgd dgdVar2 = (dgd) ddVar.y.h;
                    str = dgdVar2 != null ? dgdVar2.model : null;
                }
                f = 55.0f;
                cdVar.a(wfdVar, TextUtils.equals(wfdVar.id, str));
                this.s.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), 0);
                M = this.s.getMeasuredHeight();
            } else {
                f2 = f3;
                f = 55.0f;
                byte b = adVar.a;
                M = b != 2 ? b != 3 ? pm.M(55.0f) : pm.M(26.0f) : pm.M(f2);
            }
            M2 += M;
            if (M2 > pm.M(305.0f)) {
                break;
            } else {
                f3 = f2;
            }
        }
        if (!ddVar.M || ddVar.N) {
            M2 = pm.M(305.0f);
        }
        int max2 = Math.max(pm.M(f), Math.min(Math.min(M2, pm.M(305.0f)), size - max));
        this.b.getLayoutParams().height = max2;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(max + max2, TLObject.FLAG_30));
    }
}
