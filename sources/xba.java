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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public abstract class xba extends FrameLayout implements fwb, zu7 {
    public static final /* synthetic */ int c0 = 0;
    public dca E;
    public wba F;
    public wba G;
    public meb H;
    public int I;
    public boolean J;
    public final le9 K;
    public final zkb L;
    public final kba M;
    public final lba N;
    public final xx9 O;
    public final lba P;
    public final pba Q;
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
    public final jq d;
    public byte e;
    public oba f;
    public final TextView h;
    public int n;
    public final gba r;
    public final g83 s;
    public final int w;
    public final tba x;
    public final eh4 y;

    public xba(zkb zkbVar, Context context, lba lbaVar, xx9 xx9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new lba();
        this.N = lbaVar;
        this.O = xx9Var;
        g83 g83Var = zkbVar.E;
        this.s = g83Var;
        this.L = zkbVar;
        this.w = zkbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        lxb.X(textView, nwb.j5, g83Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setPadding(bm.M(21.0f), bm.M(6.0f), bm.M(21.0f), bm.M(8.0f));
        pba pbaVar = new pba(this, getContext());
        this.Q = pbaVar;
        gba gbaVar = new gba(this, context, g83Var);
        this.r = gbaVar;
        gbaVar.setClipToPadding(false);
        this.K = new le9(gbaVar, true);
        eh4 eh4Var = new eh4(0, gbaVar);
        this.y = eh4Var;
        gbaVar.setLayoutManager(eh4Var);
        gbaVar.setNestedScrollingEnabled(true);
        tba tbaVar = new tba(this);
        this.x = tbaVar;
        gbaVar.setAdapter(tbaVar);
        addView(gbaVar);
        this.d = new jq(gbaVar);
        gbaVar.setOnScrollListener(new no7(this, (byte) 23));
        gbaVar.setOnItemClickListener(new l0(this, zkbVar, (byte) 21));
        gbaVar.setOnItemLongClickListener(new jba(this, zkbVar));
        tbaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = nwb.h5;
        int w0 = nwb.w0(i, g83Var);
        this.b0 = w0;
        view.setBackground(new GradientDrawable(orientation, new int[]{w0, 0}));
        frameLayout.addView(view, k1f.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        lxb.h(i, g83Var, view2);
        frameLayout.addView(view2, k1f.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(pbaVar);
        frameLayout.addView(textView);
        kba kbaVar = new kba(this, getContext(), g83Var);
        this.M = kbaVar;
        kbaVar.setHint(kh6.M0(2131745500, null));
        frameLayout.addView(kbaVar, k1f.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) xi7.s1(i).g0.x.f(storyItem.dialogId);
            wba wbaVar = sparseArray == null ? null : (wba) sparseArray.get(storyItem.id);
            TL_stories.StoryViews storyViews = storyItem.views;
            int i2 = storyViews == null ? 0 : storyViews.views_count;
            if (wbaVar != null) {
                if (wbaVar.a == i2) {
                    return;
                } else {
                    wbaVar.d();
                }
            }
            wba wbaVar2 = new wba(i, j, storyItem);
            wbaVar2.c();
            if (sparseArray == null) {
                wn6 wn6Var = xi7.s1(i).g0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                wn6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, wbaVar2);
        }
    }

    public final void a() {
        if (this.F == null || this.y.M0() <= this.x.c.size() - 10) {
            return;
        }
        this.F.c();
    }

    public final boolean b(TL_stories.StoryView storyView) {
        pgb pgbVar;
        iib iibVar;
        if (storyView == null) {
            return true;
        }
        int i = this.w;
        if (xi7.s1(i).O1().M(storyView) || xi7.s1(i).z0.indexOfKey(storyView.user_id) >= 0) {
            return false;
        }
        TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(storyView.user_id));
        dca dcaVar = this.E;
        if (dcaVar == null) {
            return true;
        }
        TL_stories.StoryItem storyItem = dcaVar.a;
        if (storyItem != null) {
            if (storyItem.parsedPrivacy == null) {
                storyItem.parsedPrivacy = new iib(i, storyItem.privacy);
            }
            return this.E.a.parsedPrivacy.b(X1);
        }
        qeb qebVar = dcaVar.b;
        if (qebVar == null || (pgbVar = qebVar.c) == null || (iibVar = pgbVar.E0) == null) {
            return true;
        }
        return iibVar.b(X1);
    }

    public final void c(wba wbaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        tba tbaVar = this.x;
        int size = tbaVar.c.size();
        lba lbaVar = this.P;
        if (TextUtils.isEmpty(lbaVar.c) && !lbaVar.b) {
            h();
        }
        tbaVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = wbaVar.i;
            if (wbaVar != this.F || this.I >= arrayList.size()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = this.I; i < arrayList.size(); i++) {
                TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                    storyItem.dialogId = gi3.n(tL_storyReactionPublicRepost.peer_id);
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

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int S;
        int i3 = 0;
        if (i == dv7.A5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = xi7.s1(i4).g0.x(njc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            dca dcaVar = this.E;
                            dcaVar.b = null;
                            dcaVar.a = storyItem;
                            f(this.a0, dcaVar);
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
        if (i != dv7.d3) {
            return;
        }
        while (true) {
            gba gbaVar = this.r;
            if (i3 >= gbaVar.getChildCount()) {
                return;
            }
            View childAt = gbaVar.getChildAt(i3);
            if ((childAt instanceof kb9) && (S = RecyclerView.S(childAt)) >= 0) {
                tba tbaVar = this.x;
                if (S < tbaVar.c.size()) {
                    ((kb9) childAt).a(true, b(((qba) tbaVar.c.get(S)).b) ? 1.0f : 0.5f);
                }
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gba gbaVar;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            gbaVar = this.r;
            if (i2 >= gbaVar.getChildCount()) {
                break;
            }
            View childAt = gbaVar.getChildAt(i2);
            int T = RecyclerView.T(childAt);
            if (T < i || i == -1) {
                view = childAt;
                i = T;
            }
            i2++;
        }
        int max = i == 0 ? (int) Math.max(0.0f, view.getY()) : i > 0 ? 0 : gbaVar.getPaddingTop();
        FrameLayout frameLayout = this.c;
        float f = max;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            aca acaVar = (aca) this;
            int intValue = ((Integer) acaVar.getTag()).intValue();
            eca ecaVar = acaVar.d0.e;
            yba ybaVar = ecaVar.h;
            if (intValue == ecaVar.F.getCurrentItem()) {
                ybaVar.setAlpha(Utilities.i(f / ecaVar.d, 1.0f, 0.0f));
                ybaVar.setTranslationY((-(ecaVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-bm.M(6.0f), max, bm.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != gbaVar.getPaddingTop()) {
                float translationY = frameLayout.getTranslationY();
                float paddingTop = gbaVar.getPaddingTop() / 2.0f;
                jq jqVar = this.d;
                if (translationY > paddingTop) {
                    jqVar.z((int) (-(gbaVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    jqVar.z((int) frameLayout.getTranslationY());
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
        wba wbaVar = this.F;
        if (wbaVar != null) {
            wbaVar.r.remove(this);
        }
        wba wbaVar2 = this.G;
        this.F = wbaVar2;
        if (wbaVar2 == null) {
            return;
        }
        ArrayList arrayList = wbaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, dca dcaVar) {
        this.a0 = j;
        this.E = dcaVar;
        h();
        g(false);
        if (dcaVar == null || dcaVar.a == null) {
            return;
        }
        cx7 n = cx7.n(this.w);
        int i = dcaVar.a.id;
        if (j == n.getUserConfig().e()) {
            cx7.l0.b(new vw7(n, i, (byte) 5));
        }
    }

    public final void g(boolean z) {
        int i;
        lba lbaVar = this.P;
        boolean z2 = lbaVar.b;
        pba pbaVar = this.Q;
        if (z2 != pbaVar.s || !z) {
            ValueAnimator valueAnimator = pbaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                pbaVar.x.cancel();
            }
            pbaVar.s = z2;
            if (z) {
                pbaVar.e.set(pbaVar.n);
                pbaVar.f = pbaVar.c.getAlpha();
                pbaVar.h = pbaVar.d.getAlpha();
                pbaVar.r = 0.0f;
                pbaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                pbaVar.x = ofFloat;
                ofFloat.addUpdateListener(new y8a(pbaVar, (byte) 3));
                pbaVar.x.addListener(new h39((Object) pbaVar, (byte) 17));
                pbaVar.x.setDuration(250L);
                pbaVar.x.setInterpolator(t63.f);
                pbaVar.x.start();
            } else {
                pbaVar.r = 1.0f;
                pbaVar.invalidate();
            }
        }
        boolean z3 = lbaVar.a;
        bj9 bj9Var = pbaVar.w;
        if (z3) {
            wba wbaVar = this.F;
            i = (wbaVar == null || !wbaVar.f) ? R.drawable.menu_views_reactions3 : R.drawable.menu_views_reposts3;
        } else {
            i = R.drawable.menu_views_recent3;
        }
        bj9Var.a(i, z);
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
        wba wbaVar;
        wba wbaVar2;
        wba wbaVar3;
        wba wbaVar4;
        TL_stories.StoryViews storyViews;
        wba wbaVar5;
        ArrayList arrayList;
        this.S = false;
        this.U = false;
        this.T = false;
        TL_stories.StoryItem storyItem = this.E.a;
        kba kbaVar = this.M;
        TextView textView = this.h;
        pba pbaVar = this.Q;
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
            SparseArray sparseArray = (SparseArray) xi7.s1(i3).g0.x.f(storyItem.dialogId);
            wba wbaVar6 = sparseArray != null ? (wba) sparseArray.get(storyItem.id) : null;
            this.G = wbaVar6;
            TL_stories.StoryViews storyViews3 = storyItem.views;
            int i4 = storyViews3 == null ? 0 : storyViews3.views_count;
            lba lbaVar = this.P;
            if (wbaVar6 != null) {
                if (wbaVar6.f || wbaVar6.a == i4) {
                    wbaVar6.e(lbaVar, this.U, this.T);
                    wbaVar = this.F;
                    if (wbaVar != null) {
                        wbaVar.r.remove(this);
                    }
                    wbaVar2 = this.G;
                    this.F = wbaVar2;
                    if (wbaVar2 != null && this.J) {
                        arrayList = wbaVar2.r;
                        if (!arrayList.contains(this)) {
                            arrayList.add(this);
                        }
                    }
                    wbaVar3 = this.F;
                    if (wbaVar3 != null || !wbaVar3.j || njc.h(i3).p()) {
                        wbaVar4 = this.F;
                        if (!wbaVar4.e || wbaVar4.m || !wbaVar4.g.isEmpty() || !this.F.i.isEmpty() || !TextUtils.isEmpty(this.F.s.c)) {
                            storyViews = storyItem.views;
                            if (storyViews != null || storyViews.views_count == 0) {
                                this.S = false;
                                this.T = false;
                                this.U = false;
                                textView.setText(kh6.M0(this.F.f ? 2131746053 : 2131743122, null));
                                kbaVar.setVisibility(8);
                                pbaVar.setVisibility(8);
                                this.e = (byte) 46;
                            } else {
                                pbaVar.setVisibility(0);
                                wba wbaVar7 = this.F;
                                if (wbaVar7.k) {
                                    textView.setText(kh6.M0(wbaVar7.f ? 2131746053 : 2131743122, null));
                                    this.S = false;
                                    this.T = false;
                                    this.U = false;
                                } else {
                                    if (wbaVar7.b() < 20 && this.F.b() < storyItem.views.views_count) {
                                        wbaVar5 = this.F;
                                        if (!wbaVar5.e && !wbaVar5.m) {
                                            this.S = false;
                                            this.T = false;
                                            this.U = false;
                                            textView.setText(kh6.M0(wbaVar5.f ? 2131746053 : 2131743122, null));
                                        }
                                    }
                                    wbaVar5 = this.F;
                                    this.S = !wbaVar5.f && storyItem.views.views_count >= 15;
                                    TL_stories.StoryViews storyViews4 = storyItem.views;
                                    int i5 = storyViews4.reactions_count;
                                    boolean z2 = o21.a;
                                    this.T = i5 >= 5;
                                    this.U = (storyItem.dialogId < j || storyViews4.views_count < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
                                    textView.setText(kh6.M0(wbaVar5.f ? 2131746053 : 2131743122, null));
                                }
                                kbaVar.setVisibility(this.S ? 0 : 8);
                                this.e = this.S ? (byte) 96 : (byte) 46;
                            }
                        }
                    }
                    this.S = false;
                    this.T = false;
                    this.U = false;
                    textView.setText(kh6.M0(this.F.f ? 2131746053 : 2131743122, null));
                    kbaVar.setVisibility(8);
                    pbaVar.setVisibility(8);
                    this.e = (byte) 46;
                } else {
                    wbaVar6.d();
                }
            }
            wba wbaVar8 = new wba(i3, this.a0, storyItem);
            this.G = wbaVar8;
            wbaVar8.e(lbaVar, this.U, this.T);
            this.G.c();
            if (sparseArray != null) {
                sparseArray.put(storyItem.id, this.G);
            } else {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(storyItem.id, this.G);
                xi7.s1(i3).g0.x.k(storyItem.dialogId, sparseArray2);
            }
            wbaVar = this.F;
            if (wbaVar != null) {
            }
            wbaVar2 = this.G;
            this.F = wbaVar2;
            if (wbaVar2 != null) {
                arrayList = wbaVar2.r;
                if (!arrayList.contains(this)) {
                }
            }
            wbaVar3 = this.F;
            if (wbaVar3 != null) {
            }
            wbaVar4 = this.F;
            if (!wbaVar4.e) {
            }
            storyViews = storyItem.views;
            if (storyViews != null) {
            }
            this.S = false;
            this.T = false;
            this.U = false;
            textView.setText(kh6.M0(this.F.f ? 2131746053 : 2131743122, null));
            kbaVar.setVisibility(8);
            pbaVar.setVisibility(8);
            this.e = (byte) 46;
        } else {
            this.e = (byte) 46;
            textView.setText(kh6.M0(2131743388, null));
            kbaVar.setVisibility(8);
            pbaVar.setVisibility(8);
        }
        pbaVar.a.setVisibility(this.T ? 0 : 8);
        pbaVar.c.setVisibility(this.U ? 0 : 8);
        pbaVar.d.setVisibility(this.U ? 0 : 8);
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
        wba wbaVar = this.F;
        if (wbaVar != null) {
            ArrayList arrayList = wbaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        dv7.f(i).b(this, dv7.A5);
        dv7.f(i).b(this, dv7.d3);
        setTag(R.id.bulletin_delegate_tag, new ez(this, (byte) 18));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        wba wbaVar = this.F;
        if (wbaVar != null) {
            wbaVar.r.remove(this);
        }
        int i = this.w;
        dv7.f(i).n(this, dv7.A5);
        dv7.f(i).n(this, dv7.d3);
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
        gba gbaVar = this.r;
        if (f != gbaVar.getPaddingBottom()) {
            gbaVar.setPadding(0, (int) f, 0, 0);
            gbaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override // fwb
    public final void updateColors() {
        try {
            int w0 = nwb.w0(nwb.h5, this.s);
            View view = this.a;
            if (view == null || w0 == this.b0) {
                return;
            }
            this.b0 = w0;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{w0, 0}));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
