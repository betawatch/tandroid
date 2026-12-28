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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xc extends LinearLayout {
    public final wc a;
    public final kf9 b;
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
        int i = aje.y8;
        wie wieVar = bdVar.d;
        int u0 = aje.u0(i, wieVar);
        int q1 = aje.q1(0.5f, u0);
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView l = rh4.l(context, R.drawable.smiles_inputsearch);
        l.setScaleType(ImageView.ScaleType.CENTER);
        l.setColorFilter(new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(l, nqh.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
        byte b2 = 0;
        wc wcVar = new wc(context, b2);
        this.a = wcVar;
        wcVar.setTextSize(1, 16.0f);
        wcVar.setTextColor(u0);
        wcVar.setHintTextColor(q1);
        wcVar.setCursorColor(aje.u0(aje.xi, wieVar));
        wcVar.setCursorSize(nm.M(18.0f));
        wcVar.setCursorWidth(1.5f);
        wcVar.setBackground(null);
        wcVar.setPadding(0, 0, 0, 0);
        wcVar.setSingleLine();
        wcVar.setInputType(524289);
        wcVar.setImeOptions(268435459);
        wcVar.setHint(ki6.M0(2131754272, null));
        wcVar.setGravity((ki6.a0 ? 5 : 3) | 16);
        wcVar.setOnEditorActionListener(new s6(this, b));
        wcVar.addTextChangedListener(new u(this, r12));
        frameLayout.addView(wcVar, nqh.d(-1, -1.0f, yv7.D1, 52.0f, 0.0f, 16.0f, 0.0f));
        addView(frameLayout, nqh.o(-1, 48));
        View view = new View(context);
        this.d = view;
        view.setBackgroundColor(aje.q1(0.1f, u0));
        addView(view, new LinearLayout.LayoutParams(-1, Math.max(1, nm.M(0.5f))));
        kf9 kf9Var = new kf9(context, wieVar);
        this.b = kf9Var;
        kf9Var.setLayoutManager(new tb6());
        vc vcVar = new vc(bdVar, b2);
        this.c = vcVar;
        kf9Var.setAdapter(vcVar);
        kf9Var.setVerticalScrollBarEnabled(false);
        kf9Var.setOverScrollMode(2);
        kf9Var.setItemAnimator(null);
        kf9Var.setClipToPadding(false);
        kf9Var.setPadding(0, nm.M(2.0f), 0, nm.M(2.0f));
        kf9Var.setSelectorDrawableColor(aje.q1(0.06f, u0));
        kf9Var.setOnItemClickListener(new t(this, r12));
        kf9Var.l(new x(this, (byte) 2));
        addView(kf9Var, nqh.o(-1, 0));
        View view2 = new View(context);
        this.e = view2;
        view2.setBackgroundColor(wieVar != null ? wieVar.a() : aje.I.o() ? 1023410176 : 251658240);
        addView(view2, nqh.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 8));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(nm.M(16.0f), nm.M(12.0f), nm.M(16.0f), nm.M(14.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(u0);
        textView.setText(ki6.M0(2131754280, null));
        frameLayout2.addView(textView, nqh.e(-2, -2, (ki6.a0 ? 5 : 3) | 16));
        vo voVar = new vo(context, false, true, true);
        this.h = voVar;
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTextColor(u0);
        voVar.setGravity(ki6.a0 ? 3 : 5);
        voVar.b(0.6f, 240L, h63.h);
        frameLayout2.addView(voVar, nqh.e(yv7.E1, 20, (ki6.a0 ? (byte) 3 : (byte) 5) | 16));
        linearLayout.addView(frameLayout2, nqh.o(-1, 20));
        sc scVar = new sc(context, wieVar);
        this.n = scVar;
        scVar.setListener(new l0(this, (byte) 9));
        linearLayout.addView(scVar, nqh.k(-14.0f, -4.0f, -14.0f, -14.0f, -1, 56));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        addView(linearLayout, nqh.o(-1, 84));
    }

    public final void a() {
        tb6 tb6Var;
        bd bdVar = this.w;
        if (bdVar.N || bdVar.M || (tb6Var = (tb6) this.b.getLayoutManager()) == null || tb6Var.M0() < this.c.b() - 4) {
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
                M0 = ki6.M0(2131754279, null);
                break;
            case "fast":
                M0 = ki6.M0(2131754278, null);
                break;
            case "ultra":
                M0 = ki6.M0(2131754275, null);
                break;
            default:
                M0 = ki6.M0(2131754277, null);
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
            arrayList2.add(new yc(3, null, ki6.M0(2131754269, null)));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                x4d x4dVar = (x4d) obj;
                x4d e = bd.e(x4dVar.id, bdVar.Q);
                if (e != null) {
                    x4dVar = e;
                }
                arrayList2.add(new yc(0, x4dVar, null));
            }
            arrayList2.add(new yc(3, null, ki6.M0(2131754271, null)));
        }
        ArrayList arrayList3 = bdVar.J;
        int size2 = arrayList3.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList3.get(i3);
            i3++;
            x4d x4dVar2 = (x4d) obj2;
            if (!z || bd.e(x4dVar2.id, arrayList) == null) {
                arrayList2.add(new yc(0, x4dVar2, null));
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
        e5d e5dVar = bdVar.y.d;
        int i = (e5dVar == null || !e5dVar.effort_supported) ? 8 : 0;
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
        e5d e5dVar = bdVar.y.d;
        if (e5dVar != null && e5dVar.effort_supported) {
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
            x4d x4dVar = ycVar.b;
            if (x4dVar != null) {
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
                    e5d e5dVar2 = bdVar.y.d;
                    str = e5dVar2 != null ? e5dVar2.model : null;
                }
                f = 55.0f;
                adVar.a(x4dVar, TextUtils.equals(x4dVar.id, str));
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
