// default package

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vpb implements awb {
    public final oo9 a;
    public final r89 b;
    public final int[] c;
    public final boolean d;
    public upb e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public vpb(oo9 oo9Var, boolean z) {
        this.c = new int[2];
        this.a = oo9Var;
        this.d = z;
        this.b = null;
    }

    public static vpb a(oo9 oo9Var) {
        return new vpb(oo9Var, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(bwb bwbVar) {
        View view = bwbVar.g;
        if (view == 0) {
            return;
        }
        if (view instanceof tpb) {
            ((tpb) view).b(this.c);
            bwbVar.h = r1[0];
            bwbVar.i = r1[1] - this.s;
            return;
        }
        if (view instanceof oo0) {
            bwbVar.h = ((oo0) view).i3;
            bwbVar.i = (view.getMeasuredHeight() - bwbVar.g.getPaddingBottom()) - this.s;
        } else {
            bwbVar.h = view.getPaddingTop();
            bwbVar.i = (bwbVar.g.getMeasuredHeight() - bwbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override // awb
    public final void c0(long j, int i, pm8 pm8Var) {
        ArrayList arrayList;
        int i2 = 0;
        oo9 oo9Var = this.a;
        if (oo9Var != null) {
            if (oo9Var.getParent() instanceof xm3) {
                xm3 xm3Var = (xm3) oo9Var.getParent();
                if (xm3Var.k(j)) {
                    xm3Var.f0.add(pm8Var);
                    return;
                } else {
                    pm8Var.run();
                    return;
                }
            }
            if (oo9Var.getParent() instanceof ema) {
                ema emaVar = (ema) oo9Var.getParent();
                fm4 fm4Var = emaVar.y;
                ama amaVar = emaVar.x;
                if (amaVar != null && (arrayList = amaVar.c) != null && fm4Var != null) {
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            i2 = -1;
                            break;
                        }
                        xla xlaVar = (xla) arrayList.get(i2);
                        if (xlaVar != null) {
                            TL_stories.StoryReaction storyReaction = xlaVar.c;
                            if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                if (tL_storyReactionPublicRepost.story != null && dm3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                        i2++;
                    }
                    if (i2 >= 0) {
                        int K0 = fm4Var.K0();
                        int M0 = fm4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            fm4Var.g1(i2, an.M(60.0f));
                            oo9Var.post(pm8Var);
                            return;
                        }
                    }
                }
                pm8Var.run();
                return;
            }
        }
        if (this.d) {
            npb S1 = kq7.w1(mfe.w0).S1();
            ArrayList arrayList2 = S1.h;
            S1.u(arrayList2);
            Collections.sort(arrayList2, S1.J);
            e38.f(S1.a).k(e38.E5, new Object[0]);
        }
        pm8Var.run();
    }

    @Override // awb
    public final void g(boolean z) {
        upb upbVar = this.e;
        if (upbVar != null) {
            upbVar.g(z);
        }
    }

    @Override // awb
    public final boolean m(long j, int i, int i2, int i3, bwb bwbVar) {
        yvb yvbVar = null;
        bwbVar.a = null;
        bwbVar.b = null;
        bwbVar.c = null;
        bwbVar.e = null;
        oo9 oo9Var = this.a;
        xm3 xm3Var = (oo9Var == null || !(oo9Var.getParent() instanceof xm3)) ? null : (xm3) oo9Var.getParent();
        ViewGroup viewGroup = (xm3Var == null || xm3Var.g()) ? oo9Var : xm3Var.r;
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof wm3) {
                    wm3 wm3Var = (wm3) childAt;
                    if (wm3Var.I == j) {
                        bwbVar.a = childAt;
                        bwbVar.b = wm3Var.r;
                        bwbVar.m = wm3Var.S;
                        bwbVar.d = wm3Var.V;
                        xm3 xm3Var2 = (xm3) wm3Var.getParent().getParent();
                        bwbVar.g = xm3Var2;
                        bwbVar.i = 0.0f;
                        bwbVar.h = 0.0f;
                        bwbVar.k = 1.0f;
                        if (wm3Var.K && xm3Var2.g()) {
                            bwbVar.f = new qha(new Path(), (byte) 25);
                            return true;
                        }
                        bwbVar.f = yvbVar;
                        return true;
                    }
                } else if (childAt instanceof vl3) {
                    vl3 vl3Var = (vl3) childAt;
                    ImageReceiver imageReceiver = vl3Var.c2;
                    nl3 nl3Var = vl3Var.x0;
                    long dialogId = vl3Var.getDialogId();
                    boolean z = this.d;
                    if ((dialogId == j && !z) || (z && vl3Var.R())) {
                        bwbVar.a = childAt;
                        bwbVar.m = nl3Var;
                        bwbVar.b = imageReceiver;
                        bwbVar.g = (View) vl3Var.getParent();
                        if (z) {
                            bwbVar.l = imageReceiver;
                            boolean z2 = nl3Var.w;
                        }
                        bwbVar.k = 1.0f;
                        b(bwbVar);
                        return true;
                    }
                } else if (childAt instanceof wf2) {
                    wf2 wf2Var = (wf2) childAt;
                    if (wf2Var.getMessageObject().i1() == i) {
                        bwbVar.a = childAt;
                        if (i3 == 1 || i3 == 2) {
                            bwbVar.c = wf2Var.getPhotoImage();
                        } else {
                            bwbVar.c = wf2Var.b8;
                        }
                        bwbVar.g = (View) wf2Var.getParent();
                        bwbVar.k = 1.0f;
                        b(bwbVar);
                        return true;
                    }
                } else if (childAt instanceof zn1) {
                    zn1 zn1Var = (zn1) childAt;
                    if (zn1Var.getMessageObject().i1() == i) {
                        bwbVar.a = childAt;
                        if (zn1Var.getMessageObject().k.media.storyItem.noforwards) {
                            bwbVar.b = zn1Var.getPhotoImage();
                        } else {
                            bwbVar.c = zn1Var.getPhotoImage();
                        }
                        bwbVar.g = (View) zn1Var.getParent();
                        bwbVar.k = 1.0f;
                        b(bwbVar);
                        return true;
                    }
                } else if ((childAt instanceof v1b) && oo9Var != null) {
                    v1b v1bVar = (v1b) childAt;
                    vh7 messageObject = v1bVar.getMessageObject();
                    if ((v1bVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.I4() && messageObject.i1() == i2 && messageObject.l.dialogId == j)) {
                        vn9 fastScroll = oo9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        bwbVar.a = childAt;
                        bwbVar.c = v1bVar.c;
                        bwbVar.e = new fl8((Object) v1bVar, (Object) fastScroll, (Object) iArr, (byte) 15);
                        bwbVar.g = (View) v1bVar.getParent();
                        bwbVar.k = 1.0f;
                        b(bwbVar);
                        return true;
                    }
                } else if (childAt instanceof jfe) {
                    jfe jfeVar = (jfe) childAt;
                    if (jfeVar.getDialogId() == j) {
                        ee0 ee0Var = jfeVar.a;
                        bwbVar.a = ee0Var;
                        bwbVar.m = jfeVar.a0;
                        bwbVar.b = ee0Var.getImageReceiver();
                        bwbVar.g = (View) jfeVar.getParent();
                        bwbVar.k = 1.0f;
                        b(bwbVar);
                        return true;
                    }
                } else if (childAt instanceof tk9) {
                    tk9 tk9Var = (tk9) childAt;
                    vg0 vg0Var = tk9Var.h;
                    if (tk9Var.H != j) {
                        continue;
                    } else {
                        boolean z3 = (vg0Var == null || vg0Var.getImageReceiver() == null || vg0Var.getImageReceiver().W == null) ? false : true;
                        if (tk9Var.n == i2 && z3) {
                            bwbVar.a = vg0Var;
                            bwbVar.c = vg0Var.getImageReceiver();
                            bwbVar.g = (View) tk9Var.getParent();
                            float alphaInternal = tk9Var.getAlphaInternal() * tk9Var.getAlpha();
                            bwbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                bwbVar.j = paint;
                                paint.setColor(ord.u0(ord.b5, tk9Var.getResourcesProvider()));
                            }
                            b(bwbVar);
                            return true;
                        }
                        if (!z3) {
                            sk9 sk9Var = tk9Var.c;
                            bwbVar.a = sk9Var;
                            bwbVar.m = tk9Var.I;
                            bwbVar.b = sk9Var.getImageReceiver();
                            bwbVar.g = (View) tk9Var.getParent();
                            float alphaInternal2 = tk9Var.getAlphaInternal() * tk9Var.getAlpha();
                            bwbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                bwbVar.j = paint2;
                                paint2.setColor(ord.u0(ord.b5, tk9Var.getResourcesProvider()));
                            }
                            b(bwbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof pc9) {
                    pc9 pc9Var = (pc9) childAt;
                    if (pc9Var.getDialogId() == j) {
                        bwbVar.a = pc9Var;
                        bwbVar.m = pc9Var.y0;
                        bwbVar.b = pc9Var.n;
                        bwbVar.g = (View) pc9Var.getParent();
                        bwbVar.k = 1.0f;
                        b(bwbVar);
                        return true;
                    }
                } else if (childAt instanceof hlb) {
                    hlb hlbVar = (hlb) childAt;
                    if (hlbVar.getPostInfo().b() == i2) {
                        bwbVar.a = hlbVar.getImageView();
                        bwbVar.m = hlbVar.getStoryAvatarParams();
                        bwbVar.c = hlbVar.getImageView().getImageReceiver();
                        bwbVar.g = (View) hlbVar.getParent();
                        bwbVar.k = 1.0f;
                        b(bwbVar);
                        return true;
                    }
                } else if (childAt instanceof sw6) {
                    sw6 sw6Var = (sw6) childAt;
                    if (sw6Var.getStoryItem() != null && sw6Var.getStoryItem().dialogId == j && sw6Var.getStoryItem().messageId == i) {
                        bwbVar.a = sw6Var.getAvatarImageView();
                        bwbVar.m = sw6Var.getStoryAvatarParams();
                        bwbVar.b = sw6Var.getAvatarImageView().getImageReceiver();
                        bwbVar.g = (View) sw6Var.getParent();
                        bwbVar.k = 1.0f;
                        b(bwbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                yvbVar = null;
            }
        }
        return false;
    }

    public vpb(r89 r89Var) {
        this.c = new int[2];
        this.b = r89Var;
        this.a = null;
    }
}
