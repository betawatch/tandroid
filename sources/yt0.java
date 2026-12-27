// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yt0 extends FrameLayout {
    public static final /* synthetic */ int K = 0;
    public boolean H;
    public final vt0 I;
    public final /* synthetic */ tya J;
    public zob a;
    public int b;
    public final st0 c;
    public final zde d;
    public final lh3 e;
    public final p42 f;
    public final xh5 h;
    public final tt0 n;
    public final ut0 r;
    public final hmb s;
    public final w8 w;
    public final z71 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt0(tya tyaVar, Context context) {
        super(context);
        this.J = tyaVar;
        this.b = Utilities.j(pxa.q1, 6, 2);
        this.f = new p42();
        byte b = 0;
        this.y = false;
        this.H = false;
        zde zdeVar = new zde();
        this.d = zdeVar;
        zdeVar.O = new rt0(this, b);
        zdeVar.x1(this.b);
        lh3 lh3Var = new lh3();
        this.e = lh3Var;
        lh3Var.n(280L);
        lh3Var.o(d93.h);
        lh3Var.m = false;
        st0 st0Var = new st0(this, context);
        this.c = st0Var;
        byte b2 = 1;
        st0Var.setScrollingTouchSlop(1);
        st0Var.setPinnedSectionOffsetY(-an.M(2.0f));
        st0Var.setPadding(0, an.M(2.0f), 0, 0);
        st0Var.setItemAnimator(null);
        st0Var.setClipToPadding(false);
        st0Var.setSectionsType(2);
        st0Var.setLayoutManager(zdeVar);
        addView(st0Var, tzg.c(-1.0f, -1));
        st0Var.i(new kt(this, b2));
        st0Var.setOnItemClickListener(new t(this, (byte) 8));
        st0Var.setOnItemLongClickListener(new tg0(this, (byte) 13));
        tt0 tt0Var = new tt0(this, context);
        this.n = tt0Var;
        st0Var.setAdapter(tt0Var);
        ut0 ut0Var = new ut0(this, context);
        this.r = ut0Var;
        ut0Var.x = false;
        hmb hmbVar = new hmb(context, ut0Var, 1, null);
        this.s = hmbVar;
        hmbVar.setVisibility(8);
        hmbVar.setAnimateLayoutChange(true);
        addView(hmbVar, tzg.c(-1.0f, -1));
        hmbVar.setOnTouchListener(new s8((byte) 17));
        hmbVar.e(true, false);
        hmbVar.b.setVisibility(8);
        hmbVar.d.setText(qo6.M0(2131746262, null));
        hmbVar.e.setText(qo6.G(kq7.w1(tyaVar.b).r4.J2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = qo6.M0(2131746266, null);
        z71 z71Var = hmbVar.f;
        z71Var.i(M0, false, true);
        z71Var.setVisibility(0);
        z71Var.setOnClickListener(new qt0(this, b));
        w8 w8Var = new w8(this, context);
        this.w = w8Var;
        int i = ord.s6;
        krd krdVar = tyaVar.c;
        qsd.X(w8Var, i, krdVar);
        w8Var.setText(qo6.M0(2131746267, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(an.o());
        LinearLayout.LayoutParams t = tzg.t(e38.u2, -2, 17, 0, 17, 0, 12);
        csd csdVar = hmbVar.a;
        csdVar.addView(w8Var, t);
        z71 z71Var2 = new z71(krdVar, context, false);
        this.x = z71Var2;
        z71Var2.setMinWidth(an.M(200.0f));
        csdVar.addView(z71Var2, tzg.r(-2, 44, 17));
        hmbVar.addView(ut0Var, 0, tzg.c(-1.0f, -1));
        st0Var.setEmptyView(hmbVar);
        st0Var.a2 = true;
        st0Var.b2 = false;
        new e76(new i40(this, b2)).h(st0Var);
        sl2 sl2Var = new sl2(this);
        xh5 xh5Var = new xh5(st0Var, sl2Var, cu0.K);
        this.h = xh5Var;
        bi5 bi5Var = new bi5(st0Var, xh5Var, sl2Var);
        st0Var.s3 = xh5Var;
        st0Var.t3 = bi5Var;
        st0Var.k(xh5Var.d);
        vt0 vt0Var = new vt0(context, krdVar);
        this.I = vt0Var;
        addView(vt0Var, tzg.e(-1, -2, 48));
    }

    public final void a(v1b v1bVar) {
        xh5 xh5Var = this.h;
        if (xh5Var != null && xh5Var.g()) {
            v1bVar.d0 = false;
            v1bVar.c0 = false;
            v1bVar.e0 = false;
            return;
        }
        this.c.getClass();
        int U = RecyclerView.U(v1bVar);
        int i = this.d.J;
        v1bVar.e0 = U >= 0 && U < i;
        int i2 = U % i;
        v1bVar.c0 = i2 == 0;
        v1bVar.d0 = i2 == i - 1;
    }

    public final void b() {
        st0 st0Var = this.c;
        int childCount = st0Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = st0Var.getChildAt(i);
            if (childAt instanceof v1b) {
                a((v1b) childAt);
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
        zob zobVar = this.a;
        int size = zobVar == null ? 0 : zobVar.i.size();
        zob zobVar2 = this.a;
        byte b = 1;
        boolean z = zobVar2 == null || TextUtils.isEmpty(zobVar2.E);
        int i3 = size > 0 ? 0 : 8;
        vt0 vt0Var = this.I;
        vt0Var.setVisibility(i3);
        String M02 = z ? qo6.M0(2131746259, null) : qo6.a0(null, null, 2131746258, a8e.G0(this.a.E, null, null));
        String M03 = qo6.M0(2131746281, null);
        f00 f00Var = new f00(this, (byte) 27);
        if (z) {
            i = 2131746261;
        } else {
            if (size > 0) {
                M0 = null;
                lfe lfeVar = (!z || size <= 0) ? new lfe((byte) 4, this, z) : null;
                z71 z71Var = (z71) vt0Var.e;
                ((TextView) vt0Var.b).setText(M02);
                xb xbVar = (xb) vt0Var.c;
                xbVar.i(M03, false, true);
                xbVar.setOnClickListener(new j1(f00Var, (byte) 21));
                w8 w8Var = (w8) vt0Var.d;
                if (M0 != null) {
                    w8Var.setVisibility(8);
                    z71Var.setVisibility(8);
                } else {
                    w8Var.setVisibility(0);
                    z71Var.setVisibility(0);
                    z71Var.i(M0, false, true);
                    z71Var.setOnClickListener(new j1(lfeVar, (byte) 22));
                }
                w8 w8Var2 = this.w;
                z71 z71Var2 = this.x;
                hmb hmbVar = this.s;
                if (z) {
                    hmbVar.d.setVisibility(8);
                    hmbVar.e.setText(qo6.a0(null, null, 2131746258, a8e.G0(this.a.E, null, null)));
                    hmbVar.f.i(qo6.M0(2131746266, null), false, true);
                    w8Var2.setVisibility(0);
                    z71Var2.setVisibility(0);
                    z71Var2.i(qo6.M0(2131746260, null), false, true);
                    z71Var2.setOnClickListener(new qt0(this, b));
                } else {
                    hmbVar.d.setVisibility(0);
                    hmbVar.d.setText(qo6.M0(2131746262, null));
                    hmbVar.e.setText(qo6.G(kq7.w1(i2).r4.J2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
                    hmbVar.f.i(qo6.M0(2131746266, null), false, true);
                    w8Var2.setVisibility(8);
                    z71Var2.setVisibility(8);
                }
                hmbVar.f.setVisibility(this.n.b() >= kq7.w1(i2).r4.J2.f() ? 8 : 0);
            }
            i = 2131746260;
        }
        M0 = qo6.M0(i, null);
        if (z) {
        }
        z71 z71Var3 = (z71) vt0Var.e;
        ((TextView) vt0Var.b).setText(M02);
        xb xbVar2 = (xb) vt0Var.c;
        xbVar2.i(M03, false, true);
        xbVar2.setOnClickListener(new j1(f00Var, (byte) 21));
        w8 w8Var3 = (w8) vt0Var.d;
        if (M0 != null) {
        }
        w8 w8Var22 = this.w;
        z71 z71Var22 = this.x;
        hmb hmbVar2 = this.s;
        if (z) {
        }
        hmbVar2.f.setVisibility(this.n.b() >= kq7.w1(i2).r4.J2.f() ? 8 : 0);
    }

    public final void d(int i) {
        if (i > 0) {
            int M = an.M(2.0f);
            int i2 = this.d.J;
            int M2 = an.M(2.0f);
            p42 p42Var = this.f;
            p42Var.b(i, M, i2, M2);
            int i3 = p42Var.d;
            int i4 = p42Var.e;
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

    public void setList(zob zobVar) {
        if (this.a != zobVar) {
            this.h.c();
            this.y = false;
            this.H = false;
            this.b = this.J.H;
        }
        this.a = zobVar;
        tt0 tt0Var = this.n;
        tt0Var.e = zobVar;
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
