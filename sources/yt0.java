// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yt0 extends FrameLayout {
    public static final /* synthetic */ int K = 0;
    public boolean H;
    public final vt0 I;
    public final /* synthetic */ uxa J;
    public aob a;
    public int b;
    public final st0 c;
    public final nce d;
    public final kh3 e;
    public final o42 f;
    public final vh5 h;
    public final tt0 n;
    public final ut0 r;
    public final ilb s;
    public final w8 w;
    public final y71 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt0(uxa uxaVar, Context context) {
        super(context);
        this.J = uxaVar;
        this.b = Utilities.j(pwa.q1, 6, 2);
        this.f = new o42();
        byte b = 0;
        this.y = false;
        this.H = false;
        nce nceVar = new nce();
        this.d = nceVar;
        nceVar.O = new rt0(this, b);
        nceVar.x1(this.b);
        kh3 kh3Var = new kh3();
        this.e = kh3Var;
        kh3Var.n(280L);
        kh3Var.o(c93.h);
        kh3Var.m = false;
        st0 st0Var = new st0(this, context);
        this.c = st0Var;
        byte b2 = 1;
        st0Var.setScrollingTouchSlop(1);
        st0Var.setPinnedSectionOffsetY(-an.M(2.0f));
        st0Var.setPadding(0, an.M(2.0f), 0, 0);
        st0Var.setItemAnimator(null);
        st0Var.setClipToPadding(false);
        st0Var.setSectionsType(2);
        st0Var.setLayoutManager(nceVar);
        addView(st0Var, hyg.c(-1.0f, -1));
        st0Var.i(new kt(this, b2));
        st0Var.setOnItemClickListener(new t(this, (byte) 8));
        st0Var.setOnItemLongClickListener(new tg0(this, (byte) 13));
        tt0 tt0Var = new tt0(this, context);
        this.n = tt0Var;
        st0Var.setAdapter(tt0Var);
        ut0 ut0Var = new ut0(this, context);
        this.r = ut0Var;
        ut0Var.x = false;
        ilb ilbVar = new ilb(context, ut0Var, 1, null);
        this.s = ilbVar;
        ilbVar.setVisibility(8);
        ilbVar.setAnimateLayoutChange(true);
        addView(ilbVar, hyg.c(-1.0f, -1));
        ilbVar.setOnTouchListener(new s8((byte) 17));
        ilbVar.e(true, false);
        ilbVar.b.setVisibility(8);
        ilbVar.d.setText(oo6.M0(2131746262, null));
        ilbVar.e.setText(oo6.G(wp7.w1(uxaVar.b).r4.I2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = oo6.M0(2131746266, null);
        y71 y71Var = ilbVar.f;
        y71Var.i(M0, false, true);
        y71Var.setVisibility(0);
        y71Var.setOnClickListener(new qt0(this, b));
        w8 w8Var = new w8(this, context);
        this.w = w8Var;
        int i = fqd.s6;
        bqd bqdVar = uxaVar.c;
        hrd.X(w8Var, i, bqdVar);
        w8Var.setText(oo6.M0(2131746267, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(an.o());
        LinearLayout.LayoutParams t = hyg.t(q28.u2, -2, 17, 0, 17, 0, 12);
        tqd tqdVar = ilbVar.a;
        tqdVar.addView(w8Var, t);
        y71 y71Var2 = new y71(bqdVar, context, false);
        this.x = y71Var2;
        y71Var2.setMinWidth(an.M(200.0f));
        tqdVar.addView(y71Var2, hyg.r(-2, 44, 17));
        ilbVar.addView(ut0Var, 0, hyg.c(-1.0f, -1));
        st0Var.setEmptyView(ilbVar);
        st0Var.a2 = true;
        st0Var.b2 = false;
        new c76(new i40(this, b2)).h(st0Var);
        rl2 rl2Var = new rl2(this);
        vh5 vh5Var = new vh5(st0Var, rl2Var, cu0.K);
        this.h = vh5Var;
        zh5 zh5Var = new zh5(st0Var, vh5Var, rl2Var);
        st0Var.s3 = vh5Var;
        st0Var.t3 = zh5Var;
        st0Var.k(vh5Var.d);
        vt0 vt0Var = new vt0(context, bqdVar);
        this.I = vt0Var;
        addView(vt0Var, hyg.e(-1, -2, 48));
    }

    public final void a(w0b w0bVar) {
        vh5 vh5Var = this.h;
        if (vh5Var != null && vh5Var.g()) {
            w0bVar.d0 = false;
            w0bVar.c0 = false;
            w0bVar.e0 = false;
            return;
        }
        this.c.getClass();
        int U = RecyclerView.U(w0bVar);
        int i = this.d.J;
        w0bVar.e0 = U >= 0 && U < i;
        int i2 = U % i;
        w0bVar.c0 = i2 == 0;
        w0bVar.d0 = i2 == i - 1;
    }

    public final void b() {
        st0 st0Var = this.c;
        int childCount = st0Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = st0Var.getChildAt(i);
            if (childAt instanceof w0b) {
                a((w0b) childAt);
                childAt.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        int i;
        String M0;
        int i2 = this.J.b;
        aob aobVar = this.a;
        int size = aobVar == null ? 0 : aobVar.i.size();
        aob aobVar2 = this.a;
        byte b = 1;
        boolean z = aobVar2 == null || TextUtils.isEmpty(aobVar2.E);
        int i3 = size > 0 ? 0 : 8;
        vt0 vt0Var = this.I;
        vt0Var.setVisibility(i3);
        String M02 = z ? oo6.M0(2131746259, null) : oo6.a0(null, null, 2131746258, o6e.G0(this.a.E, null, null));
        String M03 = oo6.M0(2131746281, null);
        f00 f00Var = new f00(this, (byte) 27);
        if (z) {
            i = 2131746261;
        } else {
            if (size > 0) {
                M0 = null;
                zde zdeVar = (!z || size <= 0) ? new zde((byte) 4, this, z) : null;
                y71 y71Var = (y71) vt0Var.e;
                ((TextView) vt0Var.b).setText(M02);
                xb xbVar = (xb) vt0Var.c;
                xbVar.i(M03, false, true);
                xbVar.setOnClickListener(new j1(f00Var, (byte) 21));
                w8 w8Var = (w8) vt0Var.d;
                if (M0 != null) {
                    w8Var.setVisibility(8);
                    y71Var.setVisibility(8);
                } else {
                    w8Var.setVisibility(0);
                    y71Var.setVisibility(0);
                    y71Var.i(M0, false, true);
                    y71Var.setOnClickListener(new j1(zdeVar, (byte) 22));
                }
                w8 w8Var2 = this.w;
                y71 y71Var2 = this.x;
                ilb ilbVar = this.s;
                if (z) {
                    ilbVar.d.setVisibility(8);
                    ilbVar.e.setText(oo6.a0(null, null, 2131746258, o6e.G0(this.a.E, null, null)));
                    ilbVar.f.i(oo6.M0(2131746266, null), false, true);
                    w8Var2.setVisibility(0);
                    y71Var2.setVisibility(0);
                    y71Var2.i(oo6.M0(2131746260, null), false, true);
                    y71Var2.setOnClickListener(new qt0(this, b));
                } else {
                    ilbVar.d.setVisibility(0);
                    ilbVar.d.setText(oo6.M0(2131746262, null));
                    ilbVar.e.setText(oo6.G(wp7.w1(i2).r4.I2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
                    ilbVar.f.i(oo6.M0(2131746266, null), false, true);
                    w8Var2.setVisibility(8);
                    y71Var2.setVisibility(8);
                }
                ilbVar.f.setVisibility(this.n.b() >= wp7.w1(i2).r4.I2.f() ? 8 : 0);
            }
            i = 2131746260;
        }
        M0 = oo6.M0(i, null);
        if (z) {
        }
        y71 y71Var3 = (y71) vt0Var.e;
        ((TextView) vt0Var.b).setText(M02);
        xb xbVar2 = (xb) vt0Var.c;
        xbVar2.i(M03, false, true);
        xbVar2.setOnClickListener(new j1(f00Var, (byte) 21));
        w8 w8Var3 = (w8) vt0Var.d;
        if (M0 != null) {
        }
        w8 w8Var22 = this.w;
        y71 y71Var22 = this.x;
        ilb ilbVar2 = this.s;
        if (z) {
        }
        ilbVar2.f.setVisibility(this.n.b() >= wp7.w1(i2).r4.I2.f() ? 8 : 0);
    }

    public final void d(int i) {
        if (i > 0) {
            int M = an.M(2.0f);
            int i2 = this.d.J;
            int M2 = an.M(2.0f);
            o42 o42Var = this.f;
            o42Var.b(i, M, i2, M2);
            int i3 = o42Var.d;
            int i4 = o42Var.e;
            st0 st0Var = this.c;
            if (st0Var.getPaddingLeft() == i3 && st0Var.getPaddingRight() == i4) {
                return;
            }
            st0Var.setPadding(i3, st0Var.getPaddingTop(), i4, st0Var.getPaddingBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        st0 st0Var = this.c;
        st0Var.setPadding(st0Var.getPaddingLeft(), st0Var.i3, st0Var.getPaddingRight(), this.I.getMeasuredHeight() + an.M(42.0f));
    }

    public void setList(aob aobVar) {
        if (this.a != aobVar) {
            this.h.c();
            this.y = false;
            this.H = false;
            this.b = this.J.H;
        }
        this.a = aobVar;
        tt0 tt0Var = this.n;
        tt0Var.e = aobVar;
        tt0Var.M();
        tt0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, an.M(280.0f)))) / 2.0f;
        this.s.setTranslationY(f);
        this.r.setTranslationY(-f);
    }
}
