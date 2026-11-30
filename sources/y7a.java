// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class y7a extends FrameLayout {
    public long E;
    public final t7a F;
    public final ArrayList G;
    public final ArrayList H;
    public final f7a I;
    public float J;
    public final v7a a;
    public float b;
    public float c;
    public float d;
    public final w7a e;
    public float f;
    public final s7a h;
    public float n;
    public final jgb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public y7a(jgb jgbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new f7a();
        j63 j63Var = jgbVar.E;
        this.r = jgbVar;
        s7a s7aVar = new s7a(this, jgbVar, getContext());
        this.h = s7aVar;
        Drawable e = b00.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        vsb.x(this, e, xrb.h5, j63Var, PorterDuff.Mode.MULTIPLY);
        w7a w7aVar = new w7a(this, context);
        this.e = w7aVar;
        t7a t7aVar = new t7a(this, context);
        this.F = t7aVar;
        t7aVar.b(new lv(this, (byte) 4));
        v7a v7aVar = new v7a(this, jgbVar, context);
        this.a = v7aVar;
        t7aVar.setAdapter(v7aVar);
        w7aVar.addView(t7aVar, rwe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(s7aVar, rwe.c(-1.0f, -1));
        addView(w7aVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        r7a currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.G;
        arrayList2.clear();
        this.E = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            x7a x7aVar = new x7a();
            x7aVar.a = storyItem;
            arrayList2.add(x7aVar);
        }
        ArrayList E = ef7.s1(this.r.h).e0.E(wec.h(wec.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                y9b y9bVar = (y9b) E.get(i3);
                x7a x7aVar2 = new x7a();
                x7aVar2.b = y9bVar;
                arrayList2.add(x7aVar2);
            }
        }
        s7a s7aVar = this.h;
        ArrayList arrayList3 = s7aVar.H;
        ArrayList arrayList4 = s7aVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        s7aVar.d();
        if (s7aVar.getMeasuredHeight() > 0) {
            s7aVar.c(i, false, false);
        } else {
            s7aVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((y6a) arrayList3.get(i4)).a(((y6a) arrayList3.get(i4)).b);
        }
        t7a t7aVar = this.F;
        t7aVar.setAdapter(null);
        v7a v7aVar = this.a;
        t7aVar.setAdapter(v7aVar);
        v7aVar.g();
        t7aVar.setCurrentItem(i);
    }

    public y6a getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public r7a getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((r7a) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                return (r7a) arrayList.get(i);
            }
            i++;
        }
    }

    public TL_stories.StoryItem getSelectedStory() {
        int closestPosition = this.h.getClosestPosition();
        if (closestPosition < 0) {
            return null;
        }
        ArrayList arrayList = this.G;
        if (closestPosition < arrayList.size()) {
            return ((x7a) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? hl.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        s7a s7aVar = this.h;
        ((FrameLayout.LayoutParams) s7aVar.getLayoutParams()).topMargin = i4;
        this.n = s7aVar.getFinalHeight();
        this.b = hl.M(20.0f) + i4;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = hl.m;
        float M = (((hl.M(20.0f) + i4) + this.n) + hl.M(24.0f)) - hl.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i3 >= arrayList.size()) {
                super.onMeasure(i, i2);
                return;
            } else {
                ((r7a) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        r7a currentPage;
        boolean z = this.y >= hl.M(20.0f);
        boolean z2 = i >= hl.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new q79(this, (byte) 22));
            ofFloat.setInterpolator(hb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i <= 0 || (currentPage = getCurrentPage()) == null) {
            return;
        }
        currentPage.r.dispatchTouchEvent(hl.S());
        FrameLayout frameLayout = currentPage.c;
        if (frameLayout.getTranslationY() != 0.0f) {
            currentPage.d.A((int) frameLayout.getTranslationY(), 250L, hb.w);
        }
    }

    public void setOffset(float f) {
        int closestPosition;
        if (this.w != f) {
            this.w = f;
            this.e.setTranslationY(((-this.d) + getMeasuredHeight()) - this.w);
            float f2 = this.f;
            this.f = Utilities.i(f / this.c, 1.0f, 0.0f);
            jgb jgbVar = this.r;
            t98 w = jgbVar.w();
            ggb ggbVar = jgbVar.t0;
            s7a s7aVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (jgbVar.O0 != null) {
                    a77 a77Var = (a77) jgbVar.O0.i.get(Utilities.j(s7aVar.getClosestPosition(), jgbVar.O0.i.size() - 1, 0));
                    long b = s9b.b(a77Var);
                    ImageReceiver imageReceiver = ggbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        ggbVar.c = null;
                    }
                    zfb zfbVar = jgbVar.o0;
                    int i = a77Var.l.id;
                    jgb jgbVar2 = zfbVar.O0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= zfbVar.y0.size()) {
                            break;
                        }
                        if (b == s9b.b(jgbVar2.O0.f(((Integer) ((ArrayList) zfbVar.y0.get(i2)).get(0)).intValue()))) {
                            int size = jgbVar2.R0 ? (zfbVar.y0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) zfbVar.y0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) zfbVar.y0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (zfbVar.getCurrentPeerView() == null || zfbVar.getCurrentItem() != size) {
                                zfbVar.x(size, false);
                                t98 currentPeerView = zfbVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    sab sabVar = (sab) currentPeerView.getParent();
                                    sabVar.a(true);
                                    ArrayList arrayList = zfbVar.y0;
                                    t98 t98Var = sabVar.a;
                                    long j = sabVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = sabVar.c;
                                        t98Var.r1 = j;
                                        t98Var.p1 = arrayList2;
                                        t98Var.e0(i3);
                                    } else {
                                        t98Var.P0(i3, j);
                                    }
                                }
                            } else {
                                t98 currentPeerView2 = zfbVar.getCurrentPeerView();
                                if (currentPeerView2.z1 != i3) {
                                    currentPeerView2.z1 = i3;
                                    currentPeerView2.c1(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (w != null && w.z1 != (closestPosition = s7aVar.getClosestPosition())) {
                    w.z1 = closestPosition;
                    w.c1(false);
                }
                s7aVar.d.abortAnimation();
                ValueAnimator valueAnimator = s7aVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    s7aVar.N = null;
                }
                s7aVar.c(s7aVar.L, false, true);
            }
            if (w != null) {
                z88 z88Var = w.S0;
                s7aVar.a = z88Var.getTop();
                s7aVar.b = z88Var.getMeasuredWidth();
                s7aVar.c = z88Var.getMeasuredHeight();
            }
            s7aVar.setProgressToOpen(this.f);
            t7a t7aVar = this.F;
            if (t7aVar.x0 && this.f != 1.0f) {
                t7aVar.onTouchEvent(hl.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                t7aVar.x0 = false;
            }
        }
    }
}
