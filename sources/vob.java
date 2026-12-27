// default package

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vob implements cvb {
    public final pn9 a;
    public final s79 b;
    public final int[] c;
    public final boolean d;
    public uob e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public vob(pn9 pn9Var, boolean z) {
        this.c = new int[2];
        this.a = pn9Var;
        this.d = z;
        this.b = null;
    }

    public static vob a(pn9 pn9Var) {
        return new vob(pn9Var, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(dvb dvbVar) {
        View view = dvbVar.g;
        if (view == 0) {
            return;
        }
        if (view instanceof tob) {
            ((tob) view).b(this.c);
            dvbVar.h = r1[0];
            dvbVar.i = r1[1] - this.s;
            return;
        }
        if (view instanceof oo0) {
            dvbVar.h = ((oo0) view).i3;
            dvbVar.i = (view.getMeasuredHeight() - dvbVar.g.getPaddingBottom()) - this.s;
        } else {
            dvbVar.h = view.getPaddingTop();
            dvbVar.i = (dvbVar.g.getMeasuredHeight() - dvbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override // cvb
    public final void b0(long j, int i, pl8 pl8Var) {
        ArrayList arrayList;
        int i2 = 0;
        pn9 pn9Var = this.a;
        if (pn9Var != null) {
            if (pn9Var.getParent() instanceof wm3) {
                wm3 wm3Var = (wm3) pn9Var.getParent();
                if (wm3Var.k(j)) {
                    wm3Var.f0.add(pl8Var);
                    return;
                } else {
                    pl8Var.run();
                    return;
                }
            }
            if (pn9Var.getParent() instanceof ela) {
                ela elaVar = (ela) pn9Var.getParent();
                em4 em4Var = elaVar.y;
                ala alaVar = elaVar.x;
                if (alaVar != null && (arrayList = alaVar.c) != null && em4Var != null) {
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            i2 = -1;
                            break;
                        }
                        xka xkaVar = (xka) arrayList.get(i2);
                        if (xkaVar != null) {
                            TL_stories.StoryReaction storyReaction = xkaVar.c;
                            if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                if (tL_storyReactionPublicRepost.story != null && cm3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                        i2++;
                    }
                    if (i2 >= 0) {
                        int K0 = em4Var.K0();
                        int M0 = em4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            em4Var.g1(i2, an.M(60.0f));
                            pn9Var.post(pl8Var);
                            return;
                        }
                    }
                }
                pl8Var.run();
                return;
            }
        }
        if (this.d) {
            nob S1 = wp7.w1(aee.w0).S1();
            ArrayList arrayList2 = S1.h;
            S1.u(arrayList2);
            Collections.sort(arrayList2, S1.J);
            q28.f(S1.a).k(q28.E5, new Object[0]);
        }
        pl8Var.run();
    }

    @Override // cvb
    public final void g(boolean z) {
        uob uobVar = this.e;
        if (uobVar != null) {
            uobVar.g(z);
        }
    }

    @Override // cvb
    public final boolean m(long j, int i, int i2, int i3, dvb dvbVar) {
        avb avbVar = null;
        dvbVar.a = null;
        dvbVar.b = null;
        dvbVar.c = null;
        dvbVar.e = null;
        pn9 pn9Var = this.a;
        wm3 wm3Var = (pn9Var == null || !(pn9Var.getParent() instanceof wm3)) ? null : (wm3) pn9Var.getParent();
        ViewGroup viewGroup = (wm3Var == null || wm3Var.g()) ? pn9Var : wm3Var.r;
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof vm3) {
                    vm3 vm3Var = (vm3) childAt;
                    if (vm3Var.I == j) {
                        dvbVar.a = childAt;
                        dvbVar.b = vm3Var.r;
                        dvbVar.m = vm3Var.S;
                        dvbVar.d = vm3Var.V;
                        wm3 wm3Var2 = (wm3) vm3Var.getParent().getParent();
                        dvbVar.g = wm3Var2;
                        dvbVar.i = 0.0f;
                        dvbVar.h = 0.0f;
                        dvbVar.k = 1.0f;
                        if (vm3Var.K && wm3Var2.g()) {
                            dvbVar.f = new vja(new Path(), (byte) 23);
                            return true;
                        }
                        dvbVar.f = avbVar;
                        return true;
                    }
                } else if (childAt instanceof ul3) {
                    ul3 ul3Var = (ul3) childAt;
                    ImageReceiver imageReceiver = ul3Var.c2;
                    ml3 ml3Var = ul3Var.x0;
                    long dialogId = ul3Var.getDialogId();
                    boolean z = this.d;
                    if ((dialogId == j && !z) || (z && ul3Var.R())) {
                        dvbVar.a = childAt;
                        dvbVar.m = ml3Var;
                        dvbVar.b = imageReceiver;
                        dvbVar.g = (View) ul3Var.getParent();
                        if (z) {
                            dvbVar.l = imageReceiver;
                            boolean z2 = ml3Var.w;
                        }
                        dvbVar.k = 1.0f;
                        b(dvbVar);
                        return true;
                    }
                } else if (childAt instanceof vf2) {
                    vf2 vf2Var = (vf2) childAt;
                    if (vf2Var.getMessageObject().i1() == i) {
                        dvbVar.a = childAt;
                        if (i3 == 1 || i3 == 2) {
                            dvbVar.c = vf2Var.getPhotoImage();
                        } else {
                            dvbVar.c = vf2Var.b8;
                        }
                        dvbVar.g = (View) vf2Var.getParent();
                        dvbVar.k = 1.0f;
                        b(dvbVar);
                        return true;
                    }
                } else if (childAt instanceof yn1) {
                    yn1 yn1Var = (yn1) childAt;
                    if (yn1Var.getMessageObject().i1() == i) {
                        dvbVar.a = childAt;
                        if (yn1Var.getMessageObject().k.media.storyItem.noforwards) {
                            dvbVar.b = yn1Var.getPhotoImage();
                        } else {
                            dvbVar.c = yn1Var.getPhotoImage();
                        }
                        dvbVar.g = (View) yn1Var.getParent();
                        dvbVar.k = 1.0f;
                        b(dvbVar);
                        return true;
                    }
                } else if ((childAt instanceof w0b) && pn9Var != null) {
                    w0b w0bVar = (w0b) childAt;
                    hh7 messageObject = w0bVar.getMessageObject();
                    if ((w0bVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.I4() && messageObject.i1() == i2 && messageObject.l.dialogId == j)) {
                        wm9 fastScroll = pn9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        dvbVar.a = childAt;
                        dvbVar.c = w0bVar.c;
                        dvbVar.e = new ek8((Object) w0bVar, (Object) fastScroll, (Object) iArr, (byte) 15);
                        dvbVar.g = (View) w0bVar.getParent();
                        dvbVar.k = 1.0f;
                        b(dvbVar);
                        return true;
                    }
                } else if (childAt instanceof xde) {
                    xde xdeVar = (xde) childAt;
                    if (xdeVar.getDialogId() == j) {
                        ee0 ee0Var = xdeVar.a;
                        dvbVar.a = ee0Var;
                        dvbVar.m = xdeVar.a0;
                        dvbVar.b = ee0Var.getImageReceiver();
                        dvbVar.g = (View) xdeVar.getParent();
                        dvbVar.k = 1.0f;
                        b(dvbVar);
                        return true;
                    }
                } else if (childAt instanceof tj9) {
                    tj9 tj9Var = (tj9) childAt;
                    vg0 vg0Var = tj9Var.h;
                    if (tj9Var.H != j) {
                        continue;
                    } else {
                        boolean z3 = (vg0Var == null || vg0Var.getImageReceiver() == null || vg0Var.getImageReceiver().W == null) ? false : true;
                        if (tj9Var.n == i2 && z3) {
                            dvbVar.a = vg0Var;
                            dvbVar.c = vg0Var.getImageReceiver();
                            dvbVar.g = (View) tj9Var.getParent();
                            float alphaInternal = tj9Var.getAlphaInternal() * tj9Var.getAlpha();
                            dvbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                dvbVar.j = paint;
                                paint.setColor(fqd.u0(fqd.b5, tj9Var.getResourcesProvider()));
                            }
                            b(dvbVar);
                            return true;
                        }
                        if (!z3) {
                            sj9 sj9Var = tj9Var.c;
                            dvbVar.a = sj9Var;
                            dvbVar.m = tj9Var.I;
                            dvbVar.b = sj9Var.getImageReceiver();
                            dvbVar.g = (View) tj9Var.getParent();
                            float alphaInternal2 = tj9Var.getAlphaInternal() * tj9Var.getAlpha();
                            dvbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                dvbVar.j = paint2;
                                paint2.setColor(fqd.u0(fqd.b5, tj9Var.getResourcesProvider()));
                            }
                            b(dvbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof qb9) {
                    qb9 qb9Var = (qb9) childAt;
                    if (qb9Var.getDialogId() == j) {
                        dvbVar.a = qb9Var;
                        dvbVar.m = qb9Var.y0;
                        dvbVar.b = qb9Var.n;
                        dvbVar.g = (View) qb9Var.getParent();
                        dvbVar.k = 1.0f;
                        b(dvbVar);
                        return true;
                    }
                } else if (childAt instanceof ikb) {
                    ikb ikbVar = (ikb) childAt;
                    if (ikbVar.getPostInfo().b() == i2) {
                        dvbVar.a = ikbVar.getImageView();
                        dvbVar.m = ikbVar.getStoryAvatarParams();
                        dvbVar.c = ikbVar.getImageView().getImageReceiver();
                        dvbVar.g = (View) ikbVar.getParent();
                        dvbVar.k = 1.0f;
                        b(dvbVar);
                        return true;
                    }
                } else if (childAt instanceof qw6) {
                    qw6 qw6Var = (qw6) childAt;
                    if (qw6Var.getStoryItem() != null && qw6Var.getStoryItem().dialogId == j && qw6Var.getStoryItem().messageId == i) {
                        dvbVar.a = qw6Var.getAvatarImageView();
                        dvbVar.m = qw6Var.getStoryAvatarParams();
                        dvbVar.b = qw6Var.getAvatarImageView().getImageReceiver();
                        dvbVar.g = (View) qw6Var.getParent();
                        dvbVar.k = 1.0f;
                        b(dvbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                avbVar = null;
            }
        }
        return false;
    }

    public vob(s79 s79Var) {
        this.c = new int[2];
        this.b = s79Var;
        this.a = null;
    }
}
