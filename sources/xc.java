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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xc extends LinearLayout {
    public final wc a;
    public final ch9 b;
    public final vc c;
    public final View d;
    public final View e;
    public final LinearLayout f;
    public final vo h;
    public final sc n;
    public int r;
    public ad s;
    public final /* synthetic */ bd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc(bd bdVar, Context context) {
        super(context);
        this.w = bdVar;
        this.r = -1;
        byte b = 1;
        setOrientation(1);
        int i = yle.y8;
        ule uleVar = bdVar.d;
        int u0 = yle.u0(i, uleVar);
        int q1 = yle.q1(0.5f, u0);
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView l = sh4.l(context, R.drawable.smiles_inputsearch);
        l.setScaleType(ImageView.ScaleType.CENTER);
        l.setColorFilter(new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(l, euh.d(24, 24.0f, (fj6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
        byte b2 = 0;
        wc wcVar = new wc(context, b2);
        this.a = wcVar;
        wcVar.setTextSize(1, 16.0f);
        wcVar.setTextColor(u0);
        wcVar.setHintTextColor(q1);
        wcVar.setCursorColor(yle.u0(yle.xi, uleVar));
        wcVar.setCursorSize(nm.M(18.0f));
        wcVar.setCursorWidth(1.5f);
        wcVar.setBackground(null);
        wcVar.setPadding(0, 0, 0, 0);
        wcVar.setSingleLine();
        wcVar.setInputType(524289);
        wcVar.setImeOptions(268435459);
        wcVar.setHint(fj6.M0(2131754272, null));
        wcVar.setGravity((fj6.a0 ? 5 : 3) | 16);
        wcVar.setOnEditorActionListener(new s6(this, b));
        wcVar.addTextChangedListener(new u(this, r12));
        frameLayout.addView(wcVar, euh.d(-1, -1.0f, ex7.D1, 52.0f, 0.0f, 16.0f, 0.0f));
        addView(frameLayout, euh.o(-1, 48));
        View view = new View(context);
        this.d = view;
        view.setBackgroundColor(yle.q1(0.1f, u0));
        addView(view, new LinearLayout.LayoutParams(-1, Math.max(1, nm.M(0.5f))));
        ch9 ch9Var = new ch9(context, uleVar);
        this.b = ch9Var;
        ch9Var.setLayoutManager(new xb6());
        vc vcVar = new vc(bdVar, b2);
        this.c = vcVar;
        ch9Var.setAdapter(vcVar);
        ch9Var.setVerticalScrollBarEnabled(false);
        ch9Var.setOverScrollMode(2);
        ch9Var.setItemAnimator(null);
        ch9Var.setClipToPadding(false);
        ch9Var.setPadding(0, nm.M(2.0f), 0, nm.M(2.0f));
        ch9Var.setSelectorDrawableColor(yle.q1(0.06f, u0));
        ch9Var.setOnItemClickListener(new t(this, r12));
        ch9Var.l(new x(this, (byte) 2));
        addView(ch9Var, euh.o(-1, 0));
        View view2 = new View(context);
        this.e = view2;
        view2.setBackgroundColor(uleVar != null ? uleVar.a() : yle.I.o() ? 1023410176 : 251658240);
        addView(view2, euh.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 8));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(nm.M(16.0f), nm.M(12.0f), nm.M(16.0f), nm.M(14.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(u0);
        textView.setText(fj6.M0(2131754280, null));
        frameLayout2.addView(textView, euh.e(-2, -2, (fj6.a0 ? 5 : 3) | 16));
        vo voVar = new vo(context, false, true, true);
        this.h = voVar;
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTextColor(u0);
        voVar.setGravity(fj6.a0 ? 3 : 5);
        voVar.b(0.6f, 240L, i63.h);
        frameLayout2.addView(voVar, euh.e(ex7.E1, 20, (fj6.a0 ? (byte) 3 : (byte) 5) | 16));
        linearLayout.addView(frameLayout2, euh.o(-1, 20));
        sc scVar = new sc(context, uleVar);
        this.n = scVar;
        scVar.setListener(new l0(this, (byte) 9));
        linearLayout.addView(scVar, euh.k(-14.0f, -4.0f, -14.0f, -14.0f, -1, 56));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        addView(linearLayout, euh.o(-1, 84));
    }

    public final void a() {
        xb6 xb6Var;
        bd bdVar = this.w;
        if (bdVar.N || bdVar.M || (xb6Var = (xb6) this.b.getLayoutManager()) == null || xb6Var.M0() < this.c.b() - 4) {
            return;
        }
        bdVar.o(false);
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
        String str = nc.i[i];
        str.getClass();
        switch (str) {
            case "expert":
                M0 = fj6.M0(2131754279, null);
                break;
            case "fast":
                M0 = fj6.M0(2131754278, null);
                break;
            case "ultra":
                M0 = fj6.M0(2131754275, null);
                break;
            default:
                M0 = fj6.M0(2131754277, null);
                break;
        }
        if (z && isAttachedToWindow()) {
            z2 = true;
        }
        this.h.c(M0, z2, !z3);
    }

    public final void c() {
        bd bdVar = this.w;
        ArrayList arrayList = bdVar.T;
        ArrayList arrayList2 = bdVar.V;
        arrayList2.clear();
        boolean z = TextUtils.isEmpty(bdVar.K) && !arrayList.isEmpty();
        if (z) {
            arrayList2.add(new yc(3, null, fj6.M0(2131754269, null)));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                r7d r7dVar = (r7d) obj;
                r7d e = bd.e(r7dVar.id, bdVar.Q);
                if (e != null) {
                    r7dVar = e;
                }
                arrayList2.add(new yc(0, r7dVar, null));
            }
            arrayList2.add(new yc(3, null, fj6.M0(2131754271, null)));
        }
        ArrayList arrayList3 = bdVar.J;
        int size2 = arrayList3.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList3.get(i3);
            i3++;
            r7d r7dVar2 = (r7d) obj2;
            if (!z || bd.e(r7dVar2.id, arrayList) == null) {
                arrayList2.add(new yc(0, r7dVar2, null));
                i2++;
            }
        }
        if (bdVar.N || !bdVar.M) {
            arrayList2.add(new yc(1, null, null));
        } else if (i2 == 0 && !z) {
            arrayList2.add(new yc(2, null, null));
        }
        this.c.f();
        requestLayout();
    }

    public final void d(boolean z) {
        bd bdVar = this.w;
        y7d y7dVar = bdVar.y.d;
        int i = (y7dVar == null || !y7dVar.effort_supported) ? 8 : 0;
        LinearLayout linearLayout = this.f;
        if (linearLayout.getVisibility() != i) {
            this.e.setVisibility(i);
            linearLayout.setVisibility(i);
            requestLayout();
        }
        String b = bdVar.y.b();
        int i2 = 0;
        while (true) {
            if (i2 >= 4) {
                i2 = 1;
                break;
            } else if (TextUtils.equals(nc.i[i2], b)) {
                break;
            } else {
                i2++;
            }
        }
        b(i2, z);
        sc scVar = this.n;
        if (scVar.H || scVar.I) {
            return;
        }
        ValueAnimator valueAnimator = scVar.s;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            float f = i2;
            if (Math.abs(scVar.e - f) >= 0.001f) {
                if (z) {
                    scVar.a(i2);
                    return;
                }
                scVar.e = f;
                boolean z2 = f > ((float) scVar.b) - 1.5f;
                scVar.r = z2;
                scVar.n = z2 ? 1.0f : 0.0f;
                scVar.invalidate();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        float f2;
        int M;
        float f3 = 48.0f;
        int max = Math.max(1, nm.M(0.5f)) + nm.M(48.0f);
        bd bdVar = this.w;
        y7d y7dVar = bdVar.y.d;
        if (y7dVar != null && y7dVar.effort_supported) {
            max += nm.M(96.0f);
        }
        int size = View.MeasureSpec.getMode(i2) == 0 ? ConnectionsManager.DEFAULT_DATACENTER_ID : View.MeasureSpec.getSize(i2);
        int M2 = nm.M(4.0f);
        ArrayList arrayList = bdVar.V;
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                f = 55.0f;
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            yc ycVar = (yc) obj;
            r7d r7dVar = ycVar.b;
            if (r7dVar != null) {
                int size3 = View.MeasureSpec.getSize(i);
                ad adVar = this.s;
                if (adVar == null) {
                    f2 = f3;
                    adVar = new ad(bdVar, getContext());
                    this.s = adVar;
                } else {
                    f2 = f3;
                }
                String str = bdVar.P;
                if (str == null) {
                    y7d y7dVar2 = bdVar.y.d;
                    str = y7dVar2 != null ? y7dVar2.model : null;
                }
                f = 55.0f;
                adVar.a(r7dVar, TextUtils.equals(r7dVar.id, str));
                this.s.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), 0);
                M = this.s.getMeasuredHeight();
            } else {
                f2 = f3;
                f = 55.0f;
                byte b = ycVar.a;
                M = b != 2 ? b != 3 ? nm.M(55.0f) : nm.M(26.0f) : nm.M(f2);
            }
            M2 += M;
            if (M2 > nm.M(305.0f)) {
                break;
            } else {
                f3 = f2;
            }
        }
        if (!bdVar.M || bdVar.N) {
            M2 = nm.M(305.0f);
        }
        int max2 = Math.max(nm.M(f), Math.min(Math.min(M2, nm.M(305.0f)), size - max));
        this.b.getLayoutParams().height = max2;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(max + max2, TLObject.FLAG_30));
    }
}
