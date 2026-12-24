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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public abstract class wea extends FrameLayout implements h0c, tw7 {
    public static final /* synthetic */ int c0 = 0;
    public cfa E;
    public vea F;
    public vea G;
    public thb H;
    public int I;
    public boolean J;
    public final fh9 K;
    public final qob L;
    public final jea M;
    public final kea N;
    public final gr9 O;
    public final kea P;
    public final oea Q;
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
    public nea f;
    public final TextView h;
    public int n;
    public final fea r;
    public final n83 s;
    public final int w;
    public final sea x;
    public final qh4 y;

    public wea(qob qobVar, Context context, kea keaVar, gr9 gr9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new kea();
        this.N = keaVar;
        this.O = gr9Var;
        n83 n83Var = qobVar.E;
        this.s = n83Var;
        this.L = qobVar;
        this.w = qobVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        r1c.X(textView, p0c.d5, n83Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setPadding(bm.M(21.0f), bm.M(6.0f), bm.M(21.0f), bm.M(8.0f));
        oea oeaVar = new oea(this, getContext());
        this.Q = oeaVar;
        fea feaVar = new fea(this, context, n83Var);
        this.r = feaVar;
        feaVar.setClipToPadding(false);
        this.K = new fh9(feaVar, true);
        qh4 qh4Var = new qh4(0, feaVar);
        this.y = qh4Var;
        feaVar.setLayoutManager(qh4Var);
        feaVar.setNestedScrollingEnabled(true);
        sea seaVar = new sea(this);
        this.x = seaVar;
        feaVar.setAdapter(seaVar);
        addView(feaVar);
        this.d = new kq(feaVar, (byte) 13);
        feaVar.setOnScrollListener(new eq7(this, (byte) 23));
        feaVar.setOnItemClickListener(new l0(this, qobVar, (byte) 21));
        feaVar.setOnItemLongClickListener(new iea(this, qobVar));
        seaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = p0c.b5;
        int u0 = p0c.u0(i, n83Var);
        this.b0 = u0;
        view.setBackground(new GradientDrawable(orientation, new int[]{u0, 0}));
        frameLayout.addView(view, n6f.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        r1c.h(i, n83Var, view2);
        frameLayout.addView(view2, n6f.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(oeaVar);
        frameLayout.addView(textView);
        jea jeaVar = new jea(this, getContext(), n83Var);
        this.M = jeaVar;
        jeaVar.setHint(wi6.M0(2131745426, null));
        frameLayout.addView(jeaVar, n6f.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) pk7.u1(i).g0.x.f(storyItem.dialogId);
            vea veaVar = sparseArray == null ? null : (vea) sparseArray.get(storyItem.id);
            TL_stories.StoryViews storyViews = storyItem.views;
            int i2 = storyViews == null ? 0 : storyViews.views_count;
            if (veaVar != null) {
                if (veaVar.a == i2) {
                    return;
                } else {
                    veaVar.d();
                }
            }
            vea veaVar2 = new vea(i, j, storyItem);
            veaVar2.c();
            if (sparseArray == null) {
                kp6 kp6Var = pk7.u1(i).g0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                kp6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, veaVar2);
        }
    }

    public final void a() {
        if (this.F == null || this.y.M0() <= this.x.c.size() - 10) {
            return;
        }
        this.F.c();
    }

    public final boolean b(TL_stories.StoryView storyView) {
        hkb hkbVar;
        zlb zlbVar;
        if (storyView == null) {
            return true;
        }
        int i = this.w;
        if (pk7.u1(i).Q1().M(storyView) || pk7.u1(i).z0.indexOfKey(storyView.user_id) >= 0) {
            return false;
        }
        TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(storyView.user_id));
        cfa cfaVar = this.E;
        if (cfaVar == null) {
            return true;
        }
        TL_stories.StoryItem storyItem = cfaVar.a;
        if (storyItem != null) {
            if (storyItem.parsedPrivacy == null) {
                storyItem.parsedPrivacy = new zlb(i, storyItem.privacy);
            }
            return this.E.a.parsedPrivacy.b(Z1);
        }
        xhb xhbVar = cfaVar.b;
        if (xhbVar == null || (hkbVar = xhbVar.c) == null || (zlbVar = hkbVar.E0) == null) {
            return true;
        }
        return zlbVar.b(Z1);
    }

    public final void c(vea veaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        sea seaVar = this.x;
        int size = seaVar.c.size();
        kea keaVar = this.P;
        if (TextUtils.isEmpty(keaVar.c) && !keaVar.b) {
            h();
        }
        seaVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = veaVar.i;
            if (veaVar != this.F || this.I >= arrayList.size()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = this.I; i < arrayList.size(); i++) {
                TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                    storyItem.dialogId = qi3.n(tL_storyReactionPublicRepost.peer_id);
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

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int U;
        int i3 = 0;
        if (i == xw7.D5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = pk7.u1(i4).g0.x(znc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            cfa cfaVar = this.E;
                            cfaVar.b = null;
                            cfaVar.a = storyItem;
                            f(this.a0, cfaVar);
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
        if (i != xw7.d3) {
            return;
        }
        while (true) {
            fea feaVar = this.r;
            if (i3 >= feaVar.getChildCount()) {
                return;
            }
            View childAt = feaVar.getChildAt(i3);
            if ((childAt instanceof ee9) && (U = RecyclerView.U(childAt)) >= 0) {
                sea seaVar = this.x;
                if (U < seaVar.c.size()) {
                    ((ee9) childAt).a(true, b(((pea) seaVar.c.get(U)).b) ? 1.0f : 0.5f);
                }
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        fea feaVar;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            feaVar = this.r;
            if (i2 >= feaVar.getChildCount()) {
                break;
            }
            View childAt = feaVar.getChildAt(i2);
            int V = RecyclerView.V(childAt);
            if (V < i || i == -1) {
                view = childAt;
                i = V;
            }
            i2++;
        }
        int max = i == 0 ? (int) Math.max(0.0f, view.getY()) : i > 0 ? 0 : feaVar.getPaddingTop();
        FrameLayout frameLayout = this.c;
        float f = max;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            zea zeaVar = (zea) this;
            int intValue = ((Integer) zeaVar.getTag()).intValue();
            dfa dfaVar = zeaVar.d0.e;
            xea xeaVar = dfaVar.h;
            if (intValue == dfaVar.F.getCurrentItem()) {
                xeaVar.setAlpha(Utilities.i(f / dfaVar.d, 1.0f, 0.0f));
                xeaVar.setTranslationY((-(dfaVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-bm.M(6.0f), max, bm.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != feaVar.getPaddingTop()) {
                float translationY = frameLayout.getTranslationY();
                float paddingTop = feaVar.getPaddingTop() / 2.0f;
                kq kqVar = this.d;
                if (translationY > paddingTop) {
                    kqVar.z((int) (-(feaVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    kqVar.z((int) frameLayout.getTranslationY());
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
        vea veaVar = this.F;
        if (veaVar != null) {
            veaVar.r.remove(this);
        }
        vea veaVar2 = this.G;
        this.F = veaVar2;
        if (veaVar2 == null) {
            return;
        }
        ArrayList arrayList = veaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, cfa cfaVar) {
        this.a0 = j;
        this.E = cfaVar;
        h();
        g(false);
        if (cfaVar == null || cfaVar.a == null) {
            return;
        }
        vy7 n = vy7.n(this.w);
        int i = cfaVar.a.id;
        if (j == n.getUserConfig().e()) {
            vy7.l0.b(new py7(n, i, (byte) 5));
        }
    }

    public final void g(boolean z) {
        int i;
        kea keaVar = this.P;
        boolean z2 = keaVar.b;
        oea oeaVar = this.Q;
        if (z2 != oeaVar.s || !z) {
            ValueAnimator valueAnimator = oeaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                oeaVar.x.cancel();
            }
            oeaVar.s = z2;
            if (z) {
                oeaVar.e.set(oeaVar.n);
                oeaVar.f = oeaVar.c.getAlpha();
                oeaVar.h = oeaVar.d.getAlpha();
                oeaVar.r = 0.0f;
                oeaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                oeaVar.x = ofFloat;
                ofFloat.addUpdateListener(new bca(oeaVar, (byte) 2));
                oeaVar.x.addListener(new o29((Object) oeaVar, (byte) 18));
                oeaVar.x.setDuration(250L);
                oeaVar.x.setInterpolator(a73.f);
                oeaVar.x.start();
            } else {
                oeaVar.r = 1.0f;
                oeaVar.invalidate();
            }
        }
        boolean z3 = keaVar.a;
        vl9 vl9Var = oeaVar.w;
        if (z3) {
            vea veaVar = this.F;
            i = (veaVar == null || !veaVar.f) ? R.drawable.menu_views_reactions3 : R.drawable.menu_views_reposts3;
        } else {
            i = R.drawable.menu_views_recent3;
        }
        vl9Var.a(i, z);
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
        vea veaVar;
        vea veaVar2;
        vea veaVar3;
        vea veaVar4;
        TL_stories.StoryViews storyViews;
        vea veaVar5;
        ArrayList arrayList;
        this.S = false;
        this.U = false;
        this.T = false;
        TL_stories.StoryItem storyItem = this.E.a;
        jea jeaVar = this.M;
        TextView textView = this.h;
        oea oeaVar = this.Q;
        if (storyItem != null) {
            TL_stories.StoryViews storyViews2 = storyItem.views;
            if (storyViews2 != null) {
                int i = storyViews2.views_count;
                j = 0;
                this.S = i >= 15;
                int i2 = storyViews2.reactions_count;
                boolean z = l21.a;
                this.T = i2 >= 10;
                this.U = (storyItem.dialogId < 0 || i < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
            } else {
                j = 0;
            }
            int i3 = this.w;
            SparseArray sparseArray = (SparseArray) pk7.u1(i3).g0.x.f(storyItem.dialogId);
            vea veaVar6 = sparseArray != null ? (vea) sparseArray.get(storyItem.id) : null;
            this.G = veaVar6;
            TL_stories.StoryViews storyViews3 = storyItem.views;
            int i4 = storyViews3 == null ? 0 : storyViews3.views_count;
            kea keaVar = this.P;
            if (veaVar6 != null) {
                if (veaVar6.f || veaVar6.a == i4) {
                    veaVar6.e(keaVar, this.U, this.T);
                    veaVar = this.F;
                    if (veaVar != null) {
                        veaVar.r.remove(this);
                    }
                    veaVar2 = this.G;
                    this.F = veaVar2;
                    if (veaVar2 != null && this.J) {
                        arrayList = veaVar2.r;
                        if (!arrayList.contains(this)) {
                            arrayList.add(this);
                        }
                    }
                    veaVar3 = this.F;
                    if (veaVar3 != null || !veaVar3.j || znc.h(i3).p()) {
                        veaVar4 = this.F;
                        if (!veaVar4.e || veaVar4.m || !veaVar4.g.isEmpty() || !this.F.i.isEmpty() || !TextUtils.isEmpty(this.F.s.c)) {
                            storyViews = storyItem.views;
                            if (storyViews != null || storyViews.views_count == 0) {
                                this.S = false;
                                this.T = false;
                                this.U = false;
                                textView.setText(wi6.M0(this.F.f ? 2131745979 : 2131743011, null));
                                jeaVar.setVisibility(8);
                                oeaVar.setVisibility(8);
                                this.e = (byte) 46;
                            } else {
                                oeaVar.setVisibility(0);
                                vea veaVar7 = this.F;
                                if (veaVar7.k) {
                                    textView.setText(wi6.M0(veaVar7.f ? 2131745979 : 2131743011, null));
                                    this.S = false;
                                    this.T = false;
                                    this.U = false;
                                } else {
                                    if (veaVar7.b() < 20 && this.F.b() < storyItem.views.views_count) {
                                        veaVar5 = this.F;
                                        if (!veaVar5.e && !veaVar5.m) {
                                            this.S = false;
                                            this.T = false;
                                            this.U = false;
                                            textView.setText(wi6.M0(veaVar5.f ? 2131745979 : 2131743011, null));
                                        }
                                    }
                                    veaVar5 = this.F;
                                    this.S = !veaVar5.f && storyItem.views.views_count >= 15;
                                    TL_stories.StoryViews storyViews4 = storyItem.views;
                                    int i5 = storyViews4.reactions_count;
                                    boolean z2 = l21.a;
                                    this.T = i5 >= 5;
                                    this.U = (storyItem.dialogId < j || storyViews4.views_count < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
                                    textView.setText(wi6.M0(veaVar5.f ? 2131745979 : 2131743011, null));
                                }
                                jeaVar.setVisibility(this.S ? 0 : 8);
                                this.e = this.S ? (byte) 96 : (byte) 46;
                            }
                        }
                    }
                    this.S = false;
                    this.T = false;
                    this.U = false;
                    textView.setText(wi6.M0(this.F.f ? 2131745979 : 2131743011, null));
                    jeaVar.setVisibility(8);
                    oeaVar.setVisibility(8);
                    this.e = (byte) 46;
                } else {
                    veaVar6.d();
                }
            }
            vea veaVar8 = new vea(i3, this.a0, storyItem);
            this.G = veaVar8;
            veaVar8.e(keaVar, this.U, this.T);
            this.G.c();
            if (sparseArray != null) {
                sparseArray.put(storyItem.id, this.G);
            } else {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(storyItem.id, this.G);
                pk7.u1(i3).g0.x.k(storyItem.dialogId, sparseArray2);
            }
            veaVar = this.F;
            if (veaVar != null) {
            }
            veaVar2 = this.G;
            this.F = veaVar2;
            if (veaVar2 != null) {
                arrayList = veaVar2.r;
                if (!arrayList.contains(this)) {
                }
            }
            veaVar3 = this.F;
            if (veaVar3 != null) {
            }
            veaVar4 = this.F;
            if (!veaVar4.e) {
            }
            storyViews = storyItem.views;
            if (storyViews != null) {
            }
            this.S = false;
            this.T = false;
            this.U = false;
            textView.setText(wi6.M0(this.F.f ? 2131745979 : 2131743011, null));
            jeaVar.setVisibility(8);
            oeaVar.setVisibility(8);
            this.e = (byte) 46;
        } else {
            this.e = (byte) 46;
            textView.setText(wi6.M0(2131743277, null));
            jeaVar.setVisibility(8);
            oeaVar.setVisibility(8);
        }
        oeaVar.a.setVisibility(this.T ? 0 : 8);
        oeaVar.c.setVisibility(this.U ? 0 : 8);
        oeaVar.d.setVisibility(this.U ? 0 : 8);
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
        vea veaVar = this.F;
        if (veaVar != null) {
            ArrayList arrayList = veaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        xw7.f(i).b(this, xw7.D5);
        xw7.f(i).b(this, xw7.d3);
        setTag(R.id.bulletin_delegate_tag, new dz(this, (byte) 20));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        vea veaVar = this.F;
        if (veaVar != null) {
            veaVar.r.remove(this);
        }
        int i = this.w;
        xw7.f(i).n(this, xw7.D5);
        xw7.f(i).n(this, xw7.d3);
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
        fea feaVar = this.r;
        if (f != feaVar.getPaddingBottom()) {
            feaVar.setPadding(0, (int) f, 0, 0);
            feaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override // h0c
    public final void updateColors() {
        try {
            int u0 = p0c.u0(p0c.b5, this.s);
            View view = this.a;
            if (view == null || u0 == this.b0) {
                return;
            }
            this.b0 = u0;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u0, 0}));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
