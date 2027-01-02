// default package

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w3b implements r9b {
    public final a89 a;
    public final ht8 b;
    public final int[] c;
    public final boolean d;
    public v3b e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public w3b(a89 a89Var, boolean z) {
        this.c = new int[2];
        this.a = a89Var;
        this.d = z;
        this.b = null;
    }

    public static w3b a(a89 a89Var) {
        return new w3b(a89Var, false);
    }

    @Override // r9b
    public final void F(long j, int i, p88 p88Var) {
        ArrayList arrayList;
        int i2 = 0;
        a89 a89Var = this.a;
        if (a89Var != null) {
            if (a89Var.getParent() instanceof gh3) {
                gh3 gh3Var = (gh3) a89Var.getParent();
                if (gh3Var.k(j)) {
                    gh3Var.f0.add(p88Var);
                    return;
                } else {
                    p88Var.run();
                    return;
                }
            }
            if (a89Var.getParent() instanceof i3a) {
                i3a i3aVar = (i3a) a89Var.getParent();
                qe4 qe4Var = i3aVar.y;
                st stVar = i3aVar.x;
                if (stVar != null && (arrayList = (ArrayList) stVar.d) != null && qe4Var != null) {
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            i2 = -1;
                            break;
                        }
                        c3a c3aVar = (c3a) arrayList.get(i2);
                        if (c3aVar != null) {
                            t0d t0dVar = c3aVar.c;
                            if (t0dVar instanceof w0d) {
                                w0d w0dVar = (w0d) t0dVar;
                                if (w0dVar.story != null && pth.n(w0dVar.peer_id) == j && w0dVar.story.id == i) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                        i2++;
                    }
                    if (i2 >= 0) {
                        int K0 = qe4Var.K0();
                        int M0 = qe4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            qe4Var.g1(i2, pm.M(60.0f));
                            a89Var.post(p88Var);
                            return;
                        }
                    }
                }
                p88Var.run();
                return;
            }
        }
        if (this.d) {
            o3b S1 = rd7.w1(yhf.w0).S1();
            ArrayList arrayList2 = S1.h;
            S1.u(arrayList2);
            Collections.sort(arrayList2, S1.J);
            jq7.f(S1.a).k(jq7.E5, new Object[0]);
        }
        p88Var.run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(s9b s9bVar) {
        View view = s9bVar.g;
        if (view == 0) {
            return;
        }
        if (view instanceof u3b) {
            ((u3b) view).a(this.c);
            s9bVar.h = r1[0];
            s9bVar.i = r1[1] - this.s;
            return;
        }
        if (view instanceof jn0) {
            s9bVar.h = ((jn0) view).i3;
            s9bVar.i = (view.getMeasuredHeight() - s9bVar.g.getPaddingBottom()) - this.s;
        } else {
            s9bVar.h = view.getPaddingTop();
            s9bVar.i = (s9bVar.g.getMeasuredHeight() - s9bVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override // r9b
    public final void j(boolean z) {
        v3b v3bVar = this.e;
        if (v3bVar != null) {
            v3bVar.j(z);
        }
    }

    @Override // r9b
    public final boolean q(long j, int i, int i2, int i3, s9b s9bVar) {
        p9b p9bVar = null;
        s9bVar.a = null;
        s9bVar.b = null;
        s9bVar.c = null;
        s9bVar.e = null;
        a89 a89Var = this.a;
        gh3 gh3Var = (a89Var == null || !(a89Var.getParent() instanceof gh3)) ? null : (gh3) a89Var.getParent();
        ViewGroup viewGroup = (gh3Var == null || gh3Var.g()) ? a89Var : gh3Var.r;
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof fh3) {
                    fh3 fh3Var = (fh3) childAt;
                    if (fh3Var.I == j) {
                        s9bVar.a = childAt;
                        s9bVar.b = fh3Var.r;
                        s9bVar.m = fh3Var.S;
                        s9bVar.d = fh3Var.V;
                        gh3 gh3Var2 = (gh3) fh3Var.getParent().getParent();
                        s9bVar.g = gh3Var2;
                        s9bVar.i = 0.0f;
                        s9bVar.h = 0.0f;
                        s9bVar.k = 1.0f;
                        if (fh3Var.K && gh3Var2.g()) {
                            s9bVar.f = new mr9(new Path(), (byte) 29);
                            return true;
                        }
                        s9bVar.f = p9bVar;
                        return true;
                    }
                } else if (childAt instanceof fg3) {
                    fg3 fg3Var = (fg3) childAt;
                    ImageReceiver imageReceiver = fg3Var.c2;
                    t72 t72Var = fg3Var.x0;
                    long dialogId = fg3Var.getDialogId();
                    boolean z = this.d;
                    if ((dialogId == j && !z) || (z && fg3Var.Q())) {
                        s9bVar.a = childAt;
                        s9bVar.m = t72Var;
                        s9bVar.b = imageReceiver;
                        s9bVar.g = (View) fg3Var.getParent();
                        if (z) {
                            s9bVar.l = imageReceiver;
                            boolean z2 = t72Var.w;
                        }
                        s9bVar.k = 1.0f;
                        b(s9bVar);
                        return true;
                    }
                } else if (childAt instanceof nb2) {
                    nb2 nb2Var = (nb2) childAt;
                    if (nb2Var.getMessageObject().j1() == i) {
                        s9bVar.a = childAt;
                        if (i3 == 1 || i3 == 2) {
                            s9bVar.c = nb2Var.getPhotoImage();
                        } else {
                            s9bVar.c = nb2Var.b8;
                        }
                        s9bVar.g = (View) nb2Var.getParent();
                        s9bVar.k = 1.0f;
                        b(s9bVar);
                        return true;
                    }
                } else if (childAt instanceof pl1) {
                    pl1 pl1Var = (pl1) childAt;
                    if (pl1Var.getMessageObject().j1() == i) {
                        s9bVar.a = childAt;
                        if (pl1Var.getMessageObject().k.media.storyItem.noforwards) {
                            s9bVar.b = pl1Var.getPhotoImage();
                        } else {
                            s9bVar.c = pl1Var.getPhotoImage();
                        }
                        s9bVar.g = (View) pl1Var.getParent();
                        s9bVar.k = 1.0f;
                        b(s9bVar);
                        return true;
                    }
                } else if ((childAt instanceof bha) && a89Var != null) {
                    bha bhaVar = (bha) childAt;
                    n57 messageObject = bhaVar.getMessageObject();
                    if ((bhaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.K4() && messageObject.j1() == i2 && messageObject.l.dialogId == j)) {
                        h79 fastScroll = a89Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        s9bVar.a = childAt;
                        s9bVar.c = bhaVar.c;
                        s9bVar.e = new k78((Object) bhaVar, (Object) fastScroll, (Object) iArr, (byte) 15);
                        s9bVar.g = (View) bhaVar.getParent();
                        s9bVar.k = 1.0f;
                        b(s9bVar);
                        return true;
                    }
                } else if (childAt instanceof vhf) {
                    vhf vhfVar = (vhf) childAt;
                    if (vhfVar.getDialogId() == j) {
                        id0 id0Var = vhfVar.a;
                        s9bVar.a = id0Var;
                        s9bVar.m = vhfVar.a0;
                        s9bVar.b = id0Var.getImageReceiver();
                        s9bVar.g = (View) vhfVar.getParent();
                        s9bVar.k = 1.0f;
                        b(s9bVar);
                        return true;
                    }
                } else if (childAt instanceof p49) {
                    p49 p49Var = (p49) childAt;
                    vf0 vf0Var = p49Var.h;
                    if (p49Var.H != j) {
                        continue;
                    } else {
                        boolean z3 = (vf0Var == null || vf0Var.getImageReceiver() == null || vf0Var.getImageReceiver().W == null) ? false : true;
                        if (p49Var.n == i2 && z3) {
                            s9bVar.a = vf0Var;
                            s9bVar.c = vf0Var.getImageReceiver();
                            s9bVar.g = (View) p49Var.getParent();
                            float alphaInternal = p49Var.getAlphaInternal() * p49Var.getAlpha();
                            s9bVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                s9bVar.j = paint;
                                paint.setColor(eve.u0(eve.b5, p49Var.getResourcesProvider()));
                            }
                            b(s9bVar);
                            return true;
                        }
                        if (!z3) {
                            o49 o49Var = p49Var.c;
                            s9bVar.a = o49Var;
                            s9bVar.m = p49Var.I;
                            s9bVar.b = o49Var.getImageReceiver();
                            s9bVar.g = (View) p49Var.getParent();
                            float alphaInternal2 = p49Var.getAlphaInternal() * p49Var.getAlpha();
                            s9bVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                s9bVar.j = paint2;
                                paint2.setColor(eve.u0(eve.b5, p49Var.getResourcesProvider()));
                            }
                            b(s9bVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof ww8) {
                    ww8 ww8Var = (ww8) childAt;
                    if (ww8Var.getDialogId() == j) {
                        s9bVar.a = ww8Var;
                        s9bVar.m = ww8Var.y0;
                        s9bVar.b = ww8Var.n;
                        s9bVar.g = (View) ww8Var.getParent();
                        s9bVar.k = 1.0f;
                        b(s9bVar);
                        return true;
                    }
                } else if (childAt instanceof uza) {
                    uza uzaVar = (uza) childAt;
                    if (uzaVar.getPostInfo().b() == i2) {
                        s9bVar.a = uzaVar.getImageView();
                        s9bVar.m = uzaVar.getStoryAvatarParams();
                        s9bVar.c = uzaVar.getImageView().getImageReceiver();
                        s9bVar.g = (View) uzaVar.getParent();
                        s9bVar.k = 1.0f;
                        b(s9bVar);
                        return true;
                    }
                } else if (childAt instanceof il6) {
                    il6 il6Var = (il6) childAt;
                    if (il6Var.getStoryItem() != null && il6Var.getStoryItem().dialogId == j && il6Var.getStoryItem().messageId == i) {
                        s9bVar.a = il6Var.getAvatarImageView();
                        s9bVar.m = il6Var.getStoryAvatarParams();
                        s9bVar.b = il6Var.getAvatarImageView().getImageReceiver();
                        s9bVar.g = (View) il6Var.getParent();
                        s9bVar.k = 1.0f;
                        b(s9bVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                p9bVar = null;
            }
        }
        return false;
    }

    public w3b(ht8 ht8Var) {
        this.c = new int[2];
        this.b = ht8Var;
        this.a = null;
    }
}
