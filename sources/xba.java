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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class xba extends FrameLayout {
    public long E;
    public final sba F;
    public final ArrayList G;
    public final ArrayList H;
    public final eba I;
    public float J;
    public final uba a;
    public float b;
    public float c;
    public float d;
    public final vba e;
    public float f;
    public final rba h;
    public float n;
    public final ukb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public xba(ukb ukbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new eba();
        e83 e83Var = ukbVar.E;
        this.r = ukbVar;
        rba rbaVar = new rba(this, ukbVar, getContext());
        this.h = rbaVar;
        Drawable e = j10.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        hxb.x(this, e, jwb.h5, e83Var, PorterDuff.Mode.MULTIPLY);
        vba vbaVar = new vba(this, context);
        this.e = vbaVar;
        sba sbaVar = new sba(this, context);
        this.F = sbaVar;
        sbaVar.b(new hw(this, (byte) 4));
        uba ubaVar = new uba(this, ukbVar, context);
        this.a = ubaVar;
        sbaVar.setAdapter(ubaVar);
        vbaVar.addView(sbaVar, b1f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(rbaVar, b1f.c(-1.0f, -1));
        addView(vbaVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        qba currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.G;
        arrayList2.clear();
        this.E = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            wba wbaVar = new wba();
            wbaVar.a = storyItem;
            arrayList2.add(wbaVar);
        }
        ArrayList E = li7.s1(this.r.h).g0.E(djc.h(djc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                leb lebVar = (leb) E.get(i3);
                wba wbaVar2 = new wba();
                wbaVar2.b = lebVar;
                arrayList2.add(wbaVar2);
            }
        }
        rba rbaVar = this.h;
        ArrayList arrayList3 = rbaVar.H;
        ArrayList arrayList4 = rbaVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        rbaVar.d();
        if (rbaVar.getMeasuredHeight() > 0) {
            rbaVar.c(i, false, false);
        } else {
            rbaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((xaa) arrayList3.get(i4)).a(((xaa) arrayList3.get(i4)).b);
        }
        sba sbaVar = this.F;
        sbaVar.setAdapter(null);
        uba ubaVar = this.a;
        sbaVar.setAdapter(ubaVar);
        ubaVar.g();
        sbaVar.setCurrentItem(i);
    }

    public xaa getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public qba getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((qba) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                return (qba) arrayList.get(i);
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
            return ((wba) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? am.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        rba rbaVar = this.h;
        ((FrameLayout.LayoutParams) rbaVar.getLayoutParams()).topMargin = i4;
        this.n = rbaVar.getFinalHeight();
        this.b = am.M(20.0f) + i4;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = am.m;
        float M = (((am.M(20.0f) + i4) + this.n) + am.M(24.0f)) - am.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i3 >= arrayList.size()) {
                super.onMeasure(i, i2);
                return;
            } else {
                ((qba) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        qba currentPage;
        boolean z = this.y >= am.M(20.0f);
        boolean z2 = i >= am.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new oaa(this, (byte) 2));
            ofFloat.setInterpolator(jb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i <= 0 || (currentPage = getCurrentPage()) == null) {
            return;
        }
        currentPage.r.dispatchTouchEvent(am.S());
        FrameLayout frameLayout = currentPage.c;
        if (frameLayout.getTranslationY() != 0.0f) {
            currentPage.d.A((int) frameLayout.getTranslationY(), 250L, jb.w);
        }
    }

    public void setOffset(float f) {
        int closestPosition;
        if (this.w != f) {
            this.w = f;
            this.e.setTranslationY(((-this.d) + getMeasuredHeight()) - this.w);
            float f2 = this.f;
            this.f = Utilities.i(f / this.c, 1.0f, 0.0f);
            ukb ukbVar = this.r;
            zd8 w = ukbVar.w();
            rkb rkbVar = ukbVar.t0;
            rba rbaVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (ukbVar.O0 != null) {
                    ca7 ca7Var = (ca7) ukbVar.O0.i.get(Utilities.j(rbaVar.getClosestPosition(), ukbVar.O0.i.size() - 1, 0));
                    long b = feb.b(ca7Var);
                    ImageReceiver imageReceiver = rkbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        rkbVar.c = null;
                    }
                    kkb kkbVar = ukbVar.o0;
                    int i = ca7Var.l.id;
                    ukb ukbVar2 = kkbVar.O0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= kkbVar.y0.size()) {
                            break;
                        }
                        if (b == feb.b(ukbVar2.O0.f(((Integer) ((ArrayList) kkbVar.y0.get(i2)).get(0)).intValue()))) {
                            int size = ukbVar2.R0 ? (kkbVar.y0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) kkbVar.y0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) kkbVar.y0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (kkbVar.getCurrentPeerView() == null || kkbVar.getCurrentItem() != size) {
                                kkbVar.x(size, false);
                                zd8 currentPeerView = kkbVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    ffb ffbVar = (ffb) currentPeerView.getParent();
                                    ffbVar.a(true);
                                    ArrayList arrayList = kkbVar.y0;
                                    zd8 zd8Var = ffbVar.a;
                                    long j = ffbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = ffbVar.c;
                                        zd8Var.b1 = j;
                                        zd8Var.Z0 = arrayList2;
                                        zd8Var.Y(i3);
                                    } else {
                                        zd8Var.J0(i3, j);
                                    }
                                }
                            } else {
                                zd8 currentPeerView2 = kkbVar.getCurrentPeerView();
                                if (currentPeerView2.j1 != i3) {
                                    currentPeerView2.j1 = i3;
                                    currentPeerView2.W0(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (w != null && w.j1 != (closestPosition = rbaVar.getClosestPosition())) {
                    w.j1 = closestPosition;
                    w.W0(false);
                }
                rbaVar.d.abortAnimation();
                ValueAnimator valueAnimator = rbaVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    rbaVar.N = null;
                }
                rbaVar.c(rbaVar.L, false, true);
            }
            if (w != null) {
                fd8 fd8Var = w.C0;
                rbaVar.a = fd8Var.getTop();
                rbaVar.b = fd8Var.getMeasuredWidth();
                rbaVar.c = fd8Var.getMeasuredHeight();
            }
            rbaVar.setProgressToOpen(this.f);
            sba sbaVar = this.F;
            if (sbaVar.x0 && this.f != 1.0f) {
                sbaVar.onTouchEvent(am.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                sbaVar.x0 = false;
            }
        }
    }
}
