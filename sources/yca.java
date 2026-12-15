// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public abstract class yca extends FrameLayout implements xxb, ov7 {
    public static final /* synthetic */ int c0 = 0;
    public eda E;
    public xca F;
    public xca G;
    public xfb H;
    public int I;
    public boolean J;
    public final if9 K;
    public final qmb L;
    public final lca M;
    public final mca N;
    public final ip9 O;
    public final mca P;
    public final qca Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public Drawable V;
    public boolean W;
    public final View a;
    public long a0;
    public final View b;
    public int b0;
    public final FrameLayout c;
    public final kq d;
    public byte e;
    public pca f;
    public final TextView h;
    public int n;
    public final hca r;
    public final s83 s;
    public final int w;
    public final uca x;
    public final th4 y;

    public yca(qmb qmbVar, Context context, mca mcaVar, ip9 ip9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new mca();
        this.N = mcaVar;
        this.O = ip9Var;
        s83 s83Var = qmbVar.E;
        this.s = s83Var;
        this.L = qmbVar;
        this.w = qmbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        gzb.X(textView, eyb.d5, s83Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setPadding(bm.M(21.0f), bm.M(6.0f), bm.M(21.0f), bm.M(8.0f));
        qca qcaVar = new qca(this, getContext());
        this.Q = qcaVar;
        hca hcaVar = new hca(this, context, s83Var);
        this.r = hcaVar;
        hcaVar.setClipToPadding(false);
        this.K = new if9(hcaVar, true);
        th4 th4Var = new th4(0, hcaVar);
        this.y = th4Var;
        hcaVar.setLayoutManager(th4Var);
        hcaVar.setNestedScrollingEnabled(true);
        uca ucaVar = new uca(this);
        this.x = ucaVar;
        hcaVar.setAdapter(ucaVar);
        addView(hcaVar);
        this.d = new kq(hcaVar);
        hcaVar.setOnScrollListener(new ap7(this, (byte) 23));
        hcaVar.setOnItemClickListener(new l0(this, qmbVar, (byte) 21));
        hcaVar.setOnItemLongClickListener(new kca(this, qmbVar));
        ucaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = eyb.b5;
        int u0 = eyb.u0(i, s83Var);
        this.b0 = u0;
        view.setBackground(new GradientDrawable(orientation, new int[]{u0, 0}));
        frameLayout.addView(view, j3f.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        gzb.h(i, s83Var, view2);
        frameLayout.addView(view2, j3f.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(qcaVar);
        frameLayout.addView(textView);
        lca lcaVar = new lca(this, getContext(), s83Var);
        this.M = lcaVar;
        lcaVar.setHint(ii6.M0(2131745476, null));
        frameLayout.addView(lcaVar, j3f.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) mj7.s1(i).g0.x.f(storyItem.dialogId);
            xca xcaVar = sparseArray == null ? null : (xca) sparseArray.get(storyItem.id);
            TL_stories.StoryViews storyViews = storyItem.views;
            int i2 = storyViews == null ? 0 : storyViews.views_count;
            if (xcaVar != null) {
                if (xcaVar.a == i2) {
                    return;
                } else {
                    xcaVar.d();
                }
            }
            xca xcaVar2 = new xca(i, j, storyItem);
            xcaVar2.c();
            if (sparseArray == null) {
                uo6 uo6Var = mj7.s1(i).g0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                uo6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, xcaVar2);
        }
    }

    public final void a() {
        if (this.F == null || this.y.M0() <= this.x.c.size() - 10) {
            return;
        }
        this.F.c();
    }

    public final boolean b(TL_stories.StoryView storyView) {
        gib gibVar;
        zjb zjbVar;
        if (storyView == null) {
            return true;
        }
        int i = this.w;
        if (mj7.s1(i).O1().M(storyView) || mj7.s1(i).z0.indexOfKey(storyView.user_id) >= 0) {
            return false;
        }
        TLRPC.User X1 = mj7.s1(i).X1(Long.valueOf(storyView.user_id));
        eda edaVar = this.E;
        if (edaVar == null) {
            return true;
        }
        TL_stories.StoryItem storyItem = edaVar.a;
        if (storyItem != null) {
            if (storyItem.parsedPrivacy == null) {
                storyItem.parsedPrivacy = new zjb(i, storyItem.privacy);
            }
            return this.E.a.parsedPrivacy.b(X1);
        }
        bgb bgbVar = edaVar.b;
        if (bgbVar == null || (gibVar = bgbVar.c) == null || (zjbVar = gibVar.E0) == null) {
            return true;
        }
        return zjbVar.b(X1);
    }

    public final void c(xca xcaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        uca ucaVar = this.x;
        int size = ucaVar.c.size();
        mca mcaVar = this.P;
        if (TextUtils.isEmpty(mcaVar.c) && !mcaVar.b) {
            h();
        }
        ucaVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = xcaVar.i;
            if (xcaVar != this.F || this.I >= arrayList.size()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = this.I; i < arrayList.size(); i++) {
                TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                    storyItem.dialogId = si3.n(tL_storyReactionPublicRepost.peer_id);
                    arrayList2.add(storyItem);
                }
            }
            this.I = arrayList.size();
            if (arrayList2.isEmpty()) {
                return;
            }
            this.H.F(arrayList2);
        }
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int T;
        int i3 = 0;
        if (i == sv7.A5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = mj7.s1(i4).g0.x(glc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            eda edaVar = this.E;
                            edaVar.b = null;
                            edaVar.a = storyItem;
                            f(this.a0, edaVar);
                            return;
                        }
                        i3++;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i != sv7.d3) {
            return;
        }
        while (true) {
            hca hcaVar = this.r;
            if (i3 >= hcaVar.getChildCount()) {
                return;
            }
            View childAt = hcaVar.getChildAt(i3);
            if ((childAt instanceof gc9) && (T = RecyclerView.T(childAt)) >= 0) {
                uca ucaVar = this.x;
                if (T < ucaVar.c.size()) {
                    ((gc9) childAt).a(true, b(((rca) ucaVar.c.get(T)).b) ? 1.0f : 0.5f);
                }
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hca hcaVar;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            hcaVar = this.r;
            if (i2 >= hcaVar.getChildCount()) {
                break;
            }
            View childAt = hcaVar.getChildAt(i2);
            int U = RecyclerView.U(childAt);
            if (U < i || i == -1) {
                view = childAt;
                i = U;
            }
            i2++;
        }
        int max = i == 0 ? (int) Math.max(0.0f, view.getY()) : i > 0 ? 0 : hcaVar.getPaddingTop();
        FrameLayout frameLayout = this.c;
        float f = max;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            bda bdaVar = (bda) this;
            int intValue = ((Integer) bdaVar.getTag()).intValue();
            fda fdaVar = bdaVar.d0.e;
            zca zcaVar = fdaVar.h;
            if (intValue == fdaVar.F.getCurrentItem()) {
                zcaVar.setAlpha(Utilities.i(f / fdaVar.d, 1.0f, 0.0f));
                zcaVar.setTranslationY((-(fdaVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-bm.M(6.0f), max, bm.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != hcaVar.getPaddingTop()) {
                float translationY = frameLayout.getTranslationY();
                float paddingTop = hcaVar.getPaddingTop() / 2.0f;
                kq kqVar = this.d;
                if (translationY > paddingTop) {
                    kqVar.y((int) (-(hcaVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    kqVar.y((int) frameLayout.getTranslationY());
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.r) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, bm.M(this.e), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    public final void e() {
        xca xcaVar = this.F;
        if (xcaVar != null) {
            xcaVar.r.remove(this);
        }
        xca xcaVar2 = this.G;
        this.F = xcaVar2;
        if (xcaVar2 == null) {
            return;
        }
        ArrayList arrayList = xcaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, eda edaVar) {
        this.a0 = j;
        this.E = edaVar;
        h();
        g(false);
        if (edaVar == null || edaVar.a == null) {
            return;
        }
        qx7 n = qx7.n(this.w);
        int i = edaVar.a.id;
        if (j == n.getUserConfig().e()) {
            qx7.l0.b(new kx7(n, i, (byte) 5));
        }
    }

    public final void g(boolean z) {
        int i;
        mca mcaVar = this.P;
        boolean z2 = mcaVar.b;
        qca qcaVar = this.Q;
        if (z2 != qcaVar.s || !z) {
            ValueAnimator valueAnimator = qcaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                qcaVar.x.cancel();
            }
            qcaVar.s = z2;
            if (z) {
                qcaVar.e.set(qcaVar.n);
                qcaVar.f = qcaVar.c.getAlpha();
                qcaVar.h = qcaVar.d.getAlpha();
                qcaVar.r = 0.0f;
                qcaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                qcaVar.x = ofFloat;
                ofFloat.addUpdateListener(new eaa(qcaVar, (byte) 2));
                qcaVar.x.addListener(new a19((Object) qcaVar, (byte) 18));
                qcaVar.x.setDuration(250L);
                qcaVar.x.setInterpolator(f73.f);
                qcaVar.x.start();
            } else {
                qcaVar.r = 1.0f;
                qcaVar.invalidate();
            }
        }
        boolean z3 = mcaVar.a;
        yj9 yj9Var = qcaVar.w;
        if (z3) {
            xca xcaVar = this.F;
            i = (xcaVar == null || !xcaVar.f) ? R.drawable.menu_views_reactions3 : R.drawable.menu_views_reposts3;
        } else {
            i = R.drawable.menu_views_recent3;
        }
        yj9Var.a(i, z);
    }

    public float getTopOffset() {
        return this.c.getTranslationY();
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        long j;
        xca xcaVar;
        xca xcaVar2;
        xca xcaVar3;
        xca xcaVar4;
        TL_stories.StoryViews storyViews;
        xca xcaVar5;
        ArrayList arrayList;
        this.S = false;
        this.U = false;
        this.T = false;
        TL_stories.StoryItem storyItem = this.E.a;
        lca lcaVar = this.M;
        TextView textView = this.h;
        qca qcaVar = this.Q;
        if (storyItem != null) {
            TL_stories.StoryViews storyViews2 = storyItem.views;
            if (storyViews2 != null) {
                int i = storyViews2.views_count;
                j = 0;
                this.S = i >= 15;
                int i2 = storyViews2.reactions_count;
                boolean z = o21.a;
                this.T = i2 >= 10;
                this.U = (storyItem.dialogId < 0 || i < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
            } else {
                j = 0;
            }
            int i3 = this.w;
            SparseArray sparseArray = (SparseArray) mj7.s1(i3).g0.x.f(storyItem.dialogId);
            xca xcaVar6 = sparseArray != null ? (xca) sparseArray.get(storyItem.id) : null;
            this.G = xcaVar6;
            TL_stories.StoryViews storyViews3 = storyItem.views;
            int i4 = storyViews3 == null ? 0 : storyViews3.views_count;
            mca mcaVar = this.P;
            if (xcaVar6 != null) {
                if (xcaVar6.f || xcaVar6.a == i4) {
                    xcaVar6.e(mcaVar, this.U, this.T);
                    xcaVar = this.F;
                    if (xcaVar != null) {
                        xcaVar.r.remove(this);
                    }
                    xcaVar2 = this.G;
                    this.F = xcaVar2;
                    if (xcaVar2 != null && this.J) {
                        arrayList = xcaVar2.r;
                        if (!arrayList.contains(this)) {
                            arrayList.add(this);
                        }
                    }
                    xcaVar3 = this.F;
                    if (xcaVar3 != null || !xcaVar3.j || glc.h(i3).p()) {
                        xcaVar4 = this.F;
                        if (!xcaVar4.e || xcaVar4.m || !xcaVar4.g.isEmpty() || !this.F.i.isEmpty() || !TextUtils.isEmpty(this.F.s.c)) {
                            storyViews = storyItem.views;
                            if (storyViews != null || storyViews.views_count == 0) {
                                this.S = false;
                                this.T = false;
                                this.U = false;
                                textView.setText(ii6.M0(this.F.f ? 2131746029 : 2131743092, null));
                                lcaVar.setVisibility(8);
                                qcaVar.setVisibility(8);
                                this.e = (byte) 46;
                            } else {
                                qcaVar.setVisibility(0);
                                xca xcaVar7 = this.F;
                                if (xcaVar7.k) {
                                    textView.setText(ii6.M0(xcaVar7.f ? 2131746029 : 2131743092, null));
                                    this.S = false;
                                    this.T = false;
                                    this.U = false;
                                } else {
                                    if (xcaVar7.b() < 20 && this.F.b() < storyItem.views.views_count) {
                                        xcaVar5 = this.F;
                                        if (!xcaVar5.e && !xcaVar5.m) {
                                            this.S = false;
                                            this.T = false;
                                            this.U = false;
                                            textView.setText(ii6.M0(xcaVar5.f ? 2131746029 : 2131743092, null));
                                        }
                                    }
                                    xcaVar5 = this.F;
                                    this.S = !xcaVar5.f && storyItem.views.views_count >= 15;
                                    TL_stories.StoryViews storyViews4 = storyItem.views;
                                    int i5 = storyViews4.reactions_count;
                                    boolean z2 = o21.a;
                                    this.T = i5 >= 5;
                                    this.U = (storyItem.dialogId < j || storyViews4.views_count < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
                                    textView.setText(ii6.M0(xcaVar5.f ? 2131746029 : 2131743092, null));
                                }
                                lcaVar.setVisibility(this.S ? 0 : 8);
                                this.e = this.S ? (byte) 96 : (byte) 46;
                            }
                        }
                    }
                    this.S = false;
                    this.T = false;
                    this.U = false;
                    textView.setText(ii6.M0(this.F.f ? 2131746029 : 2131743092, null));
                    lcaVar.setVisibility(8);
                    qcaVar.setVisibility(8);
                    this.e = (byte) 46;
                } else {
                    xcaVar6.d();
                }
            }
            xca xcaVar8 = new xca(i3, this.a0, storyItem);
            this.G = xcaVar8;
            xcaVar8.e(mcaVar, this.U, this.T);
            this.G.c();
            if (sparseArray != null) {
                sparseArray.put(storyItem.id, this.G);
            } else {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(storyItem.id, this.G);
                mj7.s1(i3).g0.x.k(storyItem.dialogId, sparseArray2);
            }
            xcaVar = this.F;
            if (xcaVar != null) {
            }
            xcaVar2 = this.G;
            this.F = xcaVar2;
            if (xcaVar2 != null) {
                arrayList = xcaVar2.r;
                if (!arrayList.contains(this)) {
                }
            }
            xcaVar3 = this.F;
            if (xcaVar3 != null) {
            }
            xcaVar4 = this.F;
            if (!xcaVar4.e) {
            }
            storyViews = storyItem.views;
            if (storyViews != null) {
            }
            this.S = false;
            this.T = false;
            this.U = false;
            textView.setText(ii6.M0(this.F.f ? 2131746029 : 2131743092, null));
            lcaVar.setVisibility(8);
            qcaVar.setVisibility(8);
            this.e = (byte) 46;
        } else {
            this.e = (byte) 46;
            textView.setText(ii6.M0(2131743358, null));
            lcaVar.setVisibility(8);
            qcaVar.setVisibility(8);
        }
        qcaVar.a.setVisibility(this.T ? 0 : 8);
        qcaVar.c.setVisibility(this.U ? 0 : 8);
        qcaVar.d.setVisibility(this.U ? 0 : 8);
        if (this.U) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = bm.M(this.e - 8);
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).topMargin = bm.M(this.e - 17);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        xca xcaVar = this.F;
        if (xcaVar != null) {
            ArrayList arrayList = xcaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        sv7.f(i).b(this, sv7.A5);
        sv7.f(i).b(this, sv7.d3);
        setTag(R.id.bulletin_delegate_tag, new dz(this, (byte) 19));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        xca xcaVar = this.F;
        if (xcaVar != null) {
            xcaVar.r.remove(this);
        }
        int i = this.w;
        sv7.f(i).n(this, sv7.A5);
        sv7.f(i).n(this, sv7.d3);
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getY() < this.c.getTranslationY()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getY() < this.c.getTranslationY()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListBottomPadding(float f) {
        hca hcaVar = this.r;
        if (f != hcaVar.getPaddingBottom()) {
            hcaVar.setPadding(0, (int) f, 0, 0);
            hcaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override // xxb
    public final void updateColors() {
        try {
            int u0 = eyb.u0(eyb.b5, this.s);
            View view = this.a;
            if (view == null || u0 == this.b0) {
                return;
            }
            this.b0 = u0;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u0, 0}));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
