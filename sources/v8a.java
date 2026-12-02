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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public abstract class v8a extends FrameLayout implements xsb, kr7 {
    public static final /* synthetic */ int c0 = 0;
    public b9a E;
    public u8a F;
    public u8a G;
    public zab H;
    public int I;
    public boolean J;
    public final ya9 K;
    public final ohb L;
    public final i8a M;
    public final j8a N;
    public final lm9 O;
    public final j8a P;
    public final n8a Q;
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
    public final jp d;
    public byte e;
    public m8a f;
    public final TextView h;
    public int n;
    public final e8a r;
    public final d73 s;
    public final int w;
    public final r8a x;
    public final qf4 y;

    public v8a(ohb ohbVar, Context context, j8a j8aVar, lm9 lm9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new j8a();
        this.N = j8aVar;
        this.O = lm9Var;
        d73 d73Var = ohbVar.E;
        this.s = d73Var;
        this.L = ohbVar;
        this.w = ohbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        cub.X(textView, etb.j5, d73Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setPadding(gl.M(21.0f), gl.M(6.0f), gl.M(21.0f), gl.M(8.0f));
        n8a n8aVar = new n8a(this, getContext());
        this.Q = n8aVar;
        e8a e8aVar = new e8a(this, context, d73Var);
        this.r = e8aVar;
        e8aVar.setClipToPadding(false);
        this.K = new ya9(e8aVar, true);
        qf4 qf4Var = new qf4(0, e8aVar);
        this.y = qf4Var;
        e8aVar.setLayoutManager(qf4Var);
        e8aVar.setNestedScrollingEnabled(true);
        r8a r8aVar = new r8a(this);
        this.x = r8aVar;
        e8aVar.setAdapter(r8aVar);
        addView(e8aVar);
        this.d = new jp(e8aVar);
        byte b = 21;
        e8aVar.setOnScrollListener(new wt7(this, b));
        e8aVar.setOnItemClickListener(new l0(this, ohbVar, b));
        e8aVar.setOnItemLongClickListener(new h8a(this, ohbVar));
        r8aVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = etb.h5;
        int v0 = etb.v0(i, d73Var);
        this.b0 = v0;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        frameLayout.addView(view, vxe.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        cub.h(i, d73Var, view2);
        frameLayout.addView(view2, vxe.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(n8aVar);
        frameLayout.addView(textView);
        i8a i8aVar = new i8a(this, getContext(), d73Var);
        this.M = i8aVar;
        i8aVar.setHint(ue6.M0(2131745551, null));
        frameLayout.addView(i8aVar, vxe.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) fg7.s1(i).e0.x.f(storyItem.dialogId);
            u8a u8aVar = sparseArray == null ? null : (u8a) sparseArray.get(storyItem.id);
            TL_stories.StoryViews storyViews = storyItem.views;
            int i2 = storyViews == null ? 0 : storyViews.views_count;
            if (u8aVar != null) {
                if (u8aVar.a == i2) {
                    return;
                } else {
                    u8aVar.d();
                }
            }
            u8a u8aVar2 = new u8a(i, j, storyItem);
            u8aVar2.c();
            if (sparseArray == null) {
                fl6 fl6Var = fg7.s1(i).e0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                fl6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, u8aVar2);
        }
    }

    public final void a() {
        if (this.F == null || this.y.M0() <= this.x.c.size() - 10) {
            return;
        }
        this.F.c();
    }

    public final boolean b(TL_stories.StoryView storyView) {
        ddb ddbVar;
        xeb xebVar;
        if (storyView == null) {
            return true;
        }
        int i = this.w;
        if (fg7.s1(i).O1().M(storyView) || fg7.s1(i).x0.indexOfKey(storyView.user_id) >= 0) {
            return false;
        }
        TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(storyView.user_id));
        b9a b9aVar = this.E;
        if (b9aVar == null) {
            return true;
        }
        TL_stories.StoryItem storyItem = b9aVar.a;
        if (storyItem != null) {
            if (storyItem.parsedPrivacy == null) {
                storyItem.parsedPrivacy = new xeb(i, storyItem.privacy);
            }
            return this.E.a.parsedPrivacy.b(X1);
        }
        dbb dbbVar = b9aVar.b;
        if (dbbVar == null || (ddbVar = dbbVar.c) == null || (xebVar = ddbVar.E0) == null) {
            return true;
        }
        return xebVar.b(X1);
    }

    public final void c(u8a u8aVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        r8a r8aVar = this.x;
        int size = r8aVar.c.size();
        j8a j8aVar = this.P;
        if (TextUtils.isEmpty(j8aVar.c) && !j8aVar.b) {
            h();
        }
        r8aVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = u8aVar.i;
            if (u8aVar != this.F || this.I >= arrayList.size()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = this.I; i < arrayList.size(); i++) {
                TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                    storyItem.dialogId = bh3.n(tL_storyReactionPublicRepost.peer_id);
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

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int S;
        int i3 = 0;
        if (i == or7.y5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = fg7.s1(i4).e0.x(dgc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            b9a b9aVar = this.E;
                            b9aVar.b = null;
                            b9aVar.a = storyItem;
                            f(this.a0, b9aVar);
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
        if (i != or7.b3) {
            return;
        }
        while (true) {
            e8a e8aVar = this.r;
            if (i3 >= e8aVar.getChildCount()) {
                return;
            }
            View childAt = e8aVar.getChildAt(i3);
            if ((childAt instanceof v79) && (S = RecyclerView.S(childAt)) >= 0) {
                r8a r8aVar = this.x;
                if (S < r8aVar.c.size()) {
                    ((v79) childAt).a(true, b(((o8a) r8aVar.c.get(S)).b) ? 1.0f : 0.5f);
                }
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        e8a e8aVar;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            e8aVar = this.r;
            if (i2 >= e8aVar.getChildCount()) {
                break;
            }
            View childAt = e8aVar.getChildAt(i2);
            int T = RecyclerView.T(childAt);
            if (T < i || i == -1) {
                view = childAt;
                i = T;
            }
            i2++;
        }
        int max = i == 0 ? (int) Math.max(0.0f, view.getY()) : i > 0 ? 0 : e8aVar.getPaddingTop();
        FrameLayout frameLayout = this.c;
        float f = max;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            y8a y8aVar = (y8a) this;
            int intValue = ((Integer) y8aVar.getTag()).intValue();
            c9a c9aVar = y8aVar.d0.e;
            w8a w8aVar = c9aVar.h;
            if (intValue == c9aVar.F.getCurrentItem()) {
                w8aVar.setAlpha(Utilities.i(f / c9aVar.d, 1.0f, 0.0f));
                w8aVar.setTranslationY((-(c9aVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-gl.M(6.0f), max, gl.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != e8aVar.getPaddingTop()) {
                float translationY = frameLayout.getTranslationY();
                float paddingTop = e8aVar.getPaddingTop() / 2.0f;
                jp jpVar = this.d;
                if (translationY > paddingTop) {
                    jpVar.z((int) (-(e8aVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    jpVar.z((int) frameLayout.getTranslationY());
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
        canvas.clipRect(0, gl.M(this.e), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    public final void e() {
        u8a u8aVar = this.F;
        if (u8aVar != null) {
            u8aVar.r.remove(this);
        }
        u8a u8aVar2 = this.G;
        this.F = u8aVar2;
        if (u8aVar2 == null) {
            return;
        }
        ArrayList arrayList = u8aVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, b9a b9aVar) {
        this.a0 = j;
        this.E = b9aVar;
        h();
        g(false);
        if (b9aVar == null || b9aVar.a == null) {
            return;
        }
        pt7 n = pt7.n(this.w);
        int i = b9aVar.a.id;
        if (j == n.getUserConfig().e()) {
            pt7.l0.c(new it7(n, i, (byte) 5));
        }
    }

    public final void g(boolean z) {
        int i;
        j8a j8aVar = this.P;
        boolean z2 = j8aVar.b;
        n8a n8aVar = this.Q;
        if (z2 != n8aVar.s || !z) {
            ValueAnimator valueAnimator = n8aVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                n8aVar.x.cancel();
            }
            n8aVar.s = z2;
            if (z) {
                n8aVar.e.set(n8aVar.n);
                n8aVar.f = n8aVar.c.getAlpha();
                n8aVar.h = n8aVar.d.getAlpha();
                n8aVar.r = 0.0f;
                n8aVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                n8aVar.x = ofFloat;
                ofFloat.addUpdateListener(new x79(n8aVar, (byte) 25));
                n8aVar.x.addListener(new za9((Object) n8aVar, (byte) 11));
                n8aVar.x.setDuration(250L);
                n8aVar.x.setInterpolator(q53.f);
                n8aVar.x.start();
            } else {
                n8aVar.r = 1.0f;
                n8aVar.invalidate();
            }
        }
        boolean z3 = j8aVar.a;
        sf9 sf9Var = n8aVar.w;
        if (z3) {
            u8a u8aVar = this.F;
            i = (u8aVar == null || !u8aVar.f) ? R.drawable.menu_views_reactions3 : R.drawable.menu_views_reposts3;
        } else {
            i = R.drawable.menu_views_recent3;
        }
        sf9Var.a(i, z);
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
        u8a u8aVar;
        u8a u8aVar2;
        u8a u8aVar3;
        u8a u8aVar4;
        TL_stories.StoryViews storyViews;
        u8a u8aVar5;
        ArrayList arrayList;
        this.S = false;
        this.U = false;
        this.T = false;
        TL_stories.StoryItem storyItem = this.E.a;
        i8a i8aVar = this.M;
        TextView textView = this.h;
        n8a n8aVar = this.Q;
        if (storyItem != null) {
            TL_stories.StoryViews storyViews2 = storyItem.views;
            if (storyViews2 != null) {
                int i = storyViews2.views_count;
                j = 0;
                this.S = i >= 15;
                int i2 = storyViews2.reactions_count;
                boolean z = r11.a;
                this.T = i2 >= 10;
                this.U = (storyItem.dialogId < 0 || i < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
            } else {
                j = 0;
            }
            int i3 = this.w;
            SparseArray sparseArray = (SparseArray) fg7.s1(i3).e0.x.f(storyItem.dialogId);
            u8a u8aVar6 = sparseArray != null ? (u8a) sparseArray.get(storyItem.id) : null;
            this.G = u8aVar6;
            TL_stories.StoryViews storyViews3 = storyItem.views;
            int i4 = storyViews3 == null ? 0 : storyViews3.views_count;
            j8a j8aVar = this.P;
            if (u8aVar6 != null) {
                if (u8aVar6.f || u8aVar6.a == i4) {
                    u8aVar6.e(j8aVar, this.U, this.T);
                    u8aVar = this.F;
                    if (u8aVar != null) {
                        u8aVar.r.remove(this);
                    }
                    u8aVar2 = this.G;
                    this.F = u8aVar2;
                    if (u8aVar2 != null && this.J) {
                        arrayList = u8aVar2.r;
                        if (!arrayList.contains(this)) {
                            arrayList.add(this);
                        }
                    }
                    u8aVar3 = this.F;
                    if (u8aVar3 != null || !u8aVar3.j || dgc.h(i3).p()) {
                        u8aVar4 = this.F;
                        if (!u8aVar4.e || u8aVar4.m || !u8aVar4.g.isEmpty() || !this.F.i.isEmpty() || !TextUtils.isEmpty(this.F.s.c)) {
                            storyViews = storyItem.views;
                            if (storyViews != null || storyViews.views_count == 0) {
                                this.S = false;
                                this.T = false;
                                this.U = false;
                                textView.setText(ue6.M0(this.F.f ? 2131746101 : 2131743176, null));
                                i8aVar.setVisibility(8);
                                n8aVar.setVisibility(8);
                                this.e = (byte) 46;
                            } else {
                                n8aVar.setVisibility(0);
                                u8a u8aVar7 = this.F;
                                if (u8aVar7.k) {
                                    textView.setText(ue6.M0(u8aVar7.f ? 2131746101 : 2131743176, null));
                                    this.S = false;
                                    this.T = false;
                                    this.U = false;
                                } else {
                                    if (u8aVar7.b() < 20 && this.F.b() < storyItem.views.views_count) {
                                        u8aVar5 = this.F;
                                        if (!u8aVar5.e && !u8aVar5.m) {
                                            this.S = false;
                                            this.T = false;
                                            this.U = false;
                                            textView.setText(ue6.M0(u8aVar5.f ? 2131746101 : 2131743176, null));
                                        }
                                    }
                                    u8aVar5 = this.F;
                                    this.S = !u8aVar5.f && storyItem.views.views_count >= 15;
                                    TL_stories.StoryViews storyViews4 = storyItem.views;
                                    int i5 = storyViews4.reactions_count;
                                    boolean z2 = r11.a;
                                    this.T = i5 >= 5;
                                    this.U = (storyItem.dialogId < j || storyViews4.views_count < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
                                    textView.setText(ue6.M0(u8aVar5.f ? 2131746101 : 2131743176, null));
                                }
                                i8aVar.setVisibility(this.S ? 0 : 8);
                                this.e = this.S ? (byte) 96 : (byte) 46;
                            }
                        }
                    }
                    this.S = false;
                    this.T = false;
                    this.U = false;
                    textView.setText(ue6.M0(this.F.f ? 2131746101 : 2131743176, null));
                    i8aVar.setVisibility(8);
                    n8aVar.setVisibility(8);
                    this.e = (byte) 46;
                } else {
                    u8aVar6.d();
                }
            }
            u8a u8aVar8 = new u8a(i3, this.a0, storyItem);
            this.G = u8aVar8;
            u8aVar8.e(j8aVar, this.U, this.T);
            this.G.c();
            if (sparseArray != null) {
                sparseArray.put(storyItem.id, this.G);
            } else {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(storyItem.id, this.G);
                fg7.s1(i3).e0.x.k(storyItem.dialogId, sparseArray2);
            }
            u8aVar = this.F;
            if (u8aVar != null) {
            }
            u8aVar2 = this.G;
            this.F = u8aVar2;
            if (u8aVar2 != null) {
                arrayList = u8aVar2.r;
                if (!arrayList.contains(this)) {
                }
            }
            u8aVar3 = this.F;
            if (u8aVar3 != null) {
            }
            u8aVar4 = this.F;
            if (!u8aVar4.e) {
            }
            storyViews = storyItem.views;
            if (storyViews != null) {
            }
            this.S = false;
            this.T = false;
            this.U = false;
            textView.setText(ue6.M0(this.F.f ? 2131746101 : 2131743176, null));
            i8aVar.setVisibility(8);
            n8aVar.setVisibility(8);
            this.e = (byte) 46;
        } else {
            this.e = (byte) 46;
            textView.setText(ue6.M0(2131743442, null));
            i8aVar.setVisibility(8);
            n8aVar.setVisibility(8);
        }
        n8aVar.a.setVisibility(this.T ? 0 : 8);
        n8aVar.c.setVisibility(this.U ? 0 : 8);
        n8aVar.d.setVisibility(this.U ? 0 : 8);
        if (this.U) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = gl.M(this.e - 8);
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).topMargin = gl.M(this.e - 17);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        u8a u8aVar = this.F;
        if (u8aVar != null) {
            ArrayList arrayList = u8aVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        or7.f(i).b(this, or7.y5);
        or7.f(i).b(this, or7.b3);
        setTag(R.id.bulletin_delegate_tag, new fy(this, (byte) 18));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        u8a u8aVar = this.F;
        if (u8aVar != null) {
            u8aVar.r.remove(this);
        }
        int i = this.w;
        or7.f(i).n(this, or7.y5);
        or7.f(i).n(this, or7.b3);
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
        e8a e8aVar = this.r;
        if (f != e8aVar.getPaddingBottom()) {
            e8aVar.setPadding(0, (int) f, 0, 0);
            e8aVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override // xsb
    public final void updateColors() {
        try {
            int v0 = etb.v0(etb.h5, this.s);
            View view = this.a;
            if (view == null || v0 == this.b0) {
                return;
            }
            this.b0 = v0;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{v0, 0}));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
