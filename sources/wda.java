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
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class wda extends FrameLayout implements rle, ax7 {
    public static final /* synthetic */ int f0 = 0;
    public cea H;
    public vda I;
    public vda J;
    public rfb K;
    public int L;
    public boolean M;
    public final hg9 N;
    public final lmb O;
    public final jda P;
    public final kda Q;
    public final fq9 R;
    public final kda S;
    public final oda T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final View a;
    public boolean a0;
    public final View b;
    public Drawable b0;
    public final FrameLayout c;
    public boolean c0;
    public final wq d;
    public long d0;
    public byte e;
    public int e0;
    public nda f;
    public final TextView h;
    public int n;
    public final fda r;
    public final y73 s;
    public final int w;
    public final sda x;
    public final ni4 y;

    public wda(lmb lmbVar, Context context, kda kdaVar, fq9 fq9Var) {
        super(context);
        this.e = (byte) 96;
        this.S = new kda();
        this.Q = kdaVar;
        this.R = fq9Var;
        y73 y73Var = lmbVar.H;
        this.s = y73Var;
        this.O = lmbVar;
        this.w = lmbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        ane.X(textView, yle.d5, y73Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setPadding(nm.M(21.0f), nm.M(6.0f), nm.M(21.0f), nm.M(8.0f));
        oda odaVar = new oda(this, getContext());
        this.T = odaVar;
        fda fdaVar = new fda(this, context, y73Var);
        this.r = fdaVar;
        fdaVar.setClipToPadding(false);
        this.N = new hg9(fdaVar, true);
        ni4 ni4Var = new ni4(0, fdaVar);
        this.y = ni4Var;
        fdaVar.setLayoutManager(ni4Var);
        fdaVar.setNestedScrollingEnabled(true);
        sda sdaVar = new sda(this);
        this.x = sdaVar;
        fdaVar.setAdapter(sdaVar);
        addView(fdaVar);
        this.d = new wq(fdaVar, (byte) 13);
        fdaVar.setOnScrollListener(new xd7(this, (byte) 26));
        fdaVar.setOnItemClickListener(new k0(this, lmbVar, (byte) 21));
        fdaVar.setOnItemLongClickListener(new ida(this, lmbVar));
        sdaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = yle.b5;
        int u0 = yle.u0(i, y73Var);
        this.e0 = u0;
        view.setBackground(new GradientDrawable(orientation, new int[]{u0, 0}));
        frameLayout.addView(view, euh.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        ane.h(i, y73Var, view2);
        frameLayout.addView(view2, euh.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(odaVar);
        frameLayout.addView(textView);
        jda jdaVar = new jda(this, getContext(), y73Var);
        this.P = jdaVar;
        jdaVar.setHint(fj6.M0(2131745365, null));
        frameLayout.addView(jdaVar, euh.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) mk7.w1(i).j0.x.f(storyItem.dialogId);
            vda vdaVar = sparseArray == null ? null : (vda) sparseArray.get(storyItem.id);
            vuc vucVar = storyItem.views;
            int i2 = vucVar == null ? 0 : vucVar.views_count;
            if (vdaVar != null) {
                if (vdaVar.a == i2) {
                    return;
                } else {
                    vdaVar.d();
                }
            }
            vda vdaVar2 = new vda(i, j, storyItem);
            vdaVar2.c();
            if (sparseArray == null) {
                sp6 sp6Var = mk7.w1(i).j0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                sp6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, vdaVar2);
        }
    }

    public final void a() {
        if (this.I == null || this.y.M0() <= this.x.c.size() - 10) {
            return;
        }
        this.I.c();
    }

    public final boolean b(ruc rucVar) {
        fib fibVar;
        vjb vjbVar;
        if (rucVar == null) {
            return true;
        }
        int i = this.w;
        if (mk7.w1(i).S1().M(rucVar) || mk7.w1(i).C0.indexOfKey(rucVar.user_id) >= 0) {
            return false;
        }
        k2d b2 = mk7.w1(i).b2(Long.valueOf(rucVar.user_id));
        cea ceaVar = this.H;
        if (ceaVar == null) {
            return true;
        }
        TL_stories.StoryItem storyItem = ceaVar.a;
        if (storyItem != null) {
            if (storyItem.parsedPrivacy == null) {
                storyItem.parsedPrivacy = new vjb(i, storyItem.privacy);
            }
            return this.H.a.parsedPrivacy.b(b2);
        }
        wfb wfbVar = ceaVar.b;
        if (wfbVar == null || (fibVar = wfbVar.c) == null || (vjbVar = fibVar.E0) == null) {
            return true;
        }
        return vjbVar.b(b2);
    }

    public final void c(vda vdaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        sda sdaVar = this.x;
        int size = sdaVar.c.size();
        kda kdaVar = this.S;
        if (TextUtils.isEmpty(kdaVar.c) && !kdaVar.b) {
            h();
        }
        sdaVar.E();
        this.N.b(size - 1);
        a();
        if (this.K != null) {
            ArrayList arrayList = vdaVar.i;
            if (vdaVar != this.I || this.L >= arrayList.size()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = this.L; i < arrayList.size(); i++) {
                TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                    storyItem.dialogId = gj3.n(tL_storyReactionPublicRepost.peer_id);
                    arrayList2.add(storyItem);
                }
            }
            this.L = arrayList.size();
            if (arrayList2.isEmpty()) {
                return;
            }
            this.K.F(arrayList2);
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int U;
        int i3 = 0;
        if (i == ex7.E5) {
            if (this.H.b != null) {
                int i4 = this.w;
                flc x = mk7.w1(i4).j0.x(t9f.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.H.b.e)) {
                            cea ceaVar = this.H;
                            ceaVar.b = null;
                            ceaVar.a = storyItem;
                            f(this.d0, ceaVar);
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
        if (i != ex7.d3) {
            return;
        }
        while (true) {
            fda fdaVar = this.r;
            if (i3 >= fdaVar.getChildCount()) {
                return;
            }
            View childAt = fdaVar.getChildAt(i3);
            if ((childAt instanceof ld9) && (U = RecyclerView.U(childAt)) >= 0) {
                sda sdaVar = this.x;
                if (U < sdaVar.c.size()) {
                    ((ld9) childAt).a(true, b(((pda) sdaVar.c.get(U)).b) ? 1.0f : 0.5f);
                }
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        fda fdaVar;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            fdaVar = this.r;
            if (i2 >= fdaVar.getChildCount()) {
                break;
            }
            View childAt = fdaVar.getChildAt(i2);
            int V = RecyclerView.V(childAt);
            if (V < i || i == -1) {
                view = childAt;
                i = V;
            }
            i2++;
        }
        int max = i == 0 ? (int) Math.max(0.0f, view.getY()) : i > 0 ? 0 : fdaVar.getPaddingTop();
        FrameLayout frameLayout = this.c;
        float f = max;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            zda zdaVar = (zda) this;
            int intValue = ((Integer) zdaVar.getTag()).intValue();
            dea deaVar = zdaVar.g0.e;
            xda xdaVar = deaVar.h;
            if (intValue == deaVar.I.getCurrentItem()) {
                xdaVar.setAlpha(Utilities.i(f / deaVar.d, 1.0f, 0.0f));
                xdaVar.setTranslationY((-(deaVar.d - f)) / 2.0f);
            }
        }
        this.b0.setBounds(-nm.M(6.0f), max, nm.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.b0.draw(canvas);
        if (this.c0) {
            this.c0 = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != fdaVar.getPaddingTop()) {
                float translationY = frameLayout.getTranslationY();
                float paddingTop = fdaVar.getPaddingTop() / 2.0f;
                wq wqVar = this.d;
                if (translationY > paddingTop) {
                    wqVar.z((int) (-(fdaVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    wqVar.z((int) frameLayout.getTranslationY());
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
        canvas.clipRect(0, nm.M(this.e), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    public final void e() {
        vda vdaVar = this.I;
        if (vdaVar != null) {
            vdaVar.r.remove(this);
        }
        vda vdaVar2 = this.J;
        this.I = vdaVar2;
        if (vdaVar2 == null) {
            return;
        }
        ArrayList arrayList = vdaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.I.e(this.S, this.a0, this.W);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, cea ceaVar) {
        this.d0 = j;
        this.H = ceaVar;
        h();
        g(false);
        if (ceaVar == null || ceaVar.a == null) {
            return;
        }
        dz7 n = dz7.n(this.w);
        int i = ceaVar.a.id;
        if (j == n.getUserConfig().e()) {
            dz7.o0.b(new xy7(n, i, (byte) 5));
        }
    }

    public final void g(boolean z) {
        int i;
        kda kdaVar = this.S;
        boolean z2 = kdaVar.b;
        oda odaVar = this.T;
        if (z2 != odaVar.s || !z) {
            ValueAnimator valueAnimator = odaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                odaVar.x.cancel();
            }
            odaVar.s = z2;
            if (z) {
                odaVar.e.set(odaVar.n);
                odaVar.f = odaVar.c.getAlpha();
                odaVar.h = odaVar.d.getAlpha();
                odaVar.r = 0.0f;
                odaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                odaVar.x = ofFloat;
                ofFloat.addUpdateListener(new f8a(odaVar, (byte) 5));
                odaVar.x.addListener(new by8((Object) odaVar, (byte) 22));
                odaVar.x.setDuration(250L);
                odaVar.x.setInterpolator(i63.f);
                odaVar.x.start();
            } else {
                odaVar.r = 1.0f;
                odaVar.invalidate();
            }
        }
        boolean z3 = kdaVar.a;
        xk9 xk9Var = odaVar.w;
        if (z3) {
            vda vdaVar = this.I;
            i = (vdaVar == null || !vdaVar.f) ? R.drawable.menu_views_reactions3 : R.drawable.menu_views_reposts3;
        } else {
            i = R.drawable.menu_views_recent3;
        }
        xk9Var.a(i, z);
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
        vda vdaVar;
        vda vdaVar2;
        vda vdaVar3;
        vda vdaVar4;
        vuc vucVar;
        vda vdaVar5;
        ArrayList arrayList;
        this.V = false;
        this.a0 = false;
        this.W = false;
        TL_stories.StoryItem storyItem = this.H.a;
        jda jdaVar = this.P;
        TextView textView = this.h;
        oda odaVar = this.T;
        if (storyItem != null) {
            vuc vucVar2 = storyItem.views;
            if (vucVar2 != null) {
                int i = vucVar2.views_count;
                j = 0;
                this.V = i >= 15;
                int i2 = vucVar2.reactions_count;
                boolean z = z21.a;
                this.W = i2 >= 10;
                this.a0 = (storyItem.dialogId < 0 || i < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
            } else {
                j = 0;
            }
            int i3 = this.w;
            SparseArray sparseArray = (SparseArray) mk7.w1(i3).j0.x.f(storyItem.dialogId);
            vda vdaVar6 = sparseArray != null ? (vda) sparseArray.get(storyItem.id) : null;
            this.J = vdaVar6;
            vuc vucVar3 = storyItem.views;
            int i4 = vucVar3 == null ? 0 : vucVar3.views_count;
            kda kdaVar = this.S;
            if (vdaVar6 != null) {
                if (vdaVar6.f || vdaVar6.a == i4) {
                    vdaVar6.e(kdaVar, this.a0, this.W);
                    vdaVar = this.I;
                    if (vdaVar != null) {
                        vdaVar.r.remove(this);
                    }
                    vdaVar2 = this.J;
                    this.I = vdaVar2;
                    if (vdaVar2 != null && this.M) {
                        arrayList = vdaVar2.r;
                        if (!arrayList.contains(this)) {
                            arrayList.add(this);
                        }
                    }
                    vdaVar3 = this.I;
                    if (vdaVar3 != null || !vdaVar3.j || t9f.h(i3).p()) {
                        vdaVar4 = this.I;
                        if (!vdaVar4.e || vdaVar4.m || !vdaVar4.g.isEmpty() || !this.I.i.isEmpty() || !TextUtils.isEmpty(this.I.s.c)) {
                            vucVar = storyItem.views;
                            if (vucVar != null || vucVar.views_count == 0) {
                                this.V = false;
                                this.W = false;
                                this.a0 = false;
                                textView.setText(fj6.M0(this.I.f ? 2131745918 : 2131742948, null));
                                jdaVar.setVisibility(8);
                                odaVar.setVisibility(8);
                                this.e = (byte) 46;
                            } else {
                                odaVar.setVisibility(0);
                                vda vdaVar7 = this.I;
                                if (vdaVar7.k) {
                                    textView.setText(fj6.M0(vdaVar7.f ? 2131745918 : 2131742948, null));
                                    this.V = false;
                                    this.W = false;
                                    this.a0 = false;
                                } else {
                                    if (vdaVar7.b() < 20 && this.I.b() < storyItem.views.views_count) {
                                        vdaVar5 = this.I;
                                        if (!vdaVar5.e && !vdaVar5.m) {
                                            this.V = false;
                                            this.W = false;
                                            this.a0 = false;
                                            textView.setText(fj6.M0(vdaVar5.f ? 2131745918 : 2131742948, null));
                                        }
                                    }
                                    vdaVar5 = this.I;
                                    this.V = !vdaVar5.f && storyItem.views.views_count >= 15;
                                    vuc vucVar4 = storyItem.views;
                                    int i5 = vucVar4.reactions_count;
                                    boolean z2 = z21.a;
                                    this.W = i5 >= 5;
                                    this.a0 = (storyItem.dialogId < j || vucVar4.views_count < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
                                    textView.setText(fj6.M0(vdaVar5.f ? 2131745918 : 2131742948, null));
                                }
                                jdaVar.setVisibility(this.V ? 0 : 8);
                                this.e = this.V ? (byte) 96 : (byte) 46;
                            }
                        }
                    }
                    this.V = false;
                    this.W = false;
                    this.a0 = false;
                    textView.setText(fj6.M0(this.I.f ? 2131745918 : 2131742948, null));
                    jdaVar.setVisibility(8);
                    odaVar.setVisibility(8);
                    this.e = (byte) 46;
                } else {
                    vdaVar6.d();
                }
            }
            vda vdaVar8 = new vda(i3, this.d0, storyItem);
            this.J = vdaVar8;
            vdaVar8.e(kdaVar, this.a0, this.W);
            this.J.c();
            if (sparseArray != null) {
                sparseArray.put(storyItem.id, this.J);
            } else {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(storyItem.id, this.J);
                mk7.w1(i3).j0.x.k(storyItem.dialogId, sparseArray2);
            }
            vdaVar = this.I;
            if (vdaVar != null) {
            }
            vdaVar2 = this.J;
            this.I = vdaVar2;
            if (vdaVar2 != null) {
                arrayList = vdaVar2.r;
                if (!arrayList.contains(this)) {
                }
            }
            vdaVar3 = this.I;
            if (vdaVar3 != null) {
            }
            vdaVar4 = this.I;
            if (!vdaVar4.e) {
            }
            vucVar = storyItem.views;
            if (vucVar != null) {
            }
            this.V = false;
            this.W = false;
            this.a0 = false;
            textView.setText(fj6.M0(this.I.f ? 2131745918 : 2131742948, null));
            jdaVar.setVisibility(8);
            odaVar.setVisibility(8);
            this.e = (byte) 46;
        } else {
            this.e = (byte) 46;
            textView.setText(fj6.M0(2131743215, null));
            jdaVar.setVisibility(8);
            odaVar.setVisibility(8);
        }
        odaVar.a.setVisibility(this.W ? 0 : 8);
        odaVar.c.setVisibility(this.a0 ? 0 : 8);
        odaVar.d.setVisibility(this.a0 ? 0 : 8);
        if (this.a0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = nm.M(this.e - 8);
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).topMargin = nm.M(this.e - 17);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        vda vdaVar = this.I;
        if (vdaVar != null) {
            ArrayList arrayList = vdaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.I.p.clear();
        }
        this.x.E();
        int i = this.w;
        ex7.f(i).b(this, ex7.E5);
        ex7.f(i).b(this, ex7.d3);
        setTag(R.id.bulletin_delegate_tag, new tz(this, (byte) 20));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.M = false;
        vda vdaVar = this.I;
        if (vdaVar != null) {
            vdaVar.r.remove(this);
        }
        int i = this.w;
        ex7.f(i).n(this, ex7.E5);
        ex7.f(i).n(this, ex7.d3);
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
        fda fdaVar = this.r;
        if (f != fdaVar.getPaddingBottom()) {
            fdaVar.setPadding(0, (int) f, 0, 0);
            fdaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.b0 = drawable;
    }

    @Override // rle
    public final void updateColors() {
        try {
            int u0 = yle.u0(yle.b5, this.s);
            View view = this.a;
            if (view == null || u0 == this.e0) {
                return;
            }
            this.e0 = u0;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u0, 0}));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
