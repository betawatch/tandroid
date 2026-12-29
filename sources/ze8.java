// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ze8 implements re, q61 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg8 b;

    public /* synthetic */ ze8(tg8 tg8Var, byte b) {
        this.a = b;
        this.b = tg8Var;
    }

    @Override // q61
    public final void g(int i) {
        if (i == 0) {
            this.b.D0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [l2d] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v8, types: [cn7] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [flc, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // re
    public final void u(ze zeVar, int i) {
        dxb dxbVar;
        ?? r8;
        ?? r14;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        tg8 tg8Var = this.b;
        switch (b) {
            case 0:
                sg8 sg8Var = tg8Var.s1;
                dxb dxbVar2 = null;
                if (sg8Var.f && (storyItem = sg8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        y6c y6cVar = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        wg6 wg6Var = wg6.Q;
                        if (wg6Var != null && wg6Var.i(y6cVar)) {
                            wg6.Q.h();
                            if (wg6.Q != null) {
                                wg6.Q = null;
                                ex7.f(tg8Var.g2).k(ex7.H2, Long.valueOf(wg6.Q.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = sg8Var.a;
                if (storyItem2 instanceof ifb) {
                    jfb jfbVar = ((ifb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    jfbVar.getClass();
                    jfbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    tg8 tg8Var2 = sg8Var.k;
                    xfb xfbVar = tg8Var2.w1;
                    long j = tg8Var2.f1;
                    sp6 sp6Var = xfbVar.i;
                    int i2 = xfbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                dxb dxbVar3 = dxbVar2;
                                dxbVar = dxbVar3;
                                r8 = (flc) sp6Var.f(j);
                                r14 = dxbVar3;
                            } else if (j >= 0) {
                                l2d c2 = mk7.w1(i2).c2(j);
                                if (c2 != null) {
                                    r14 = c2;
                                    r8 = c2.stories;
                                    dxbVar = dxbVar2;
                                } else {
                                    dxbVar = dxbVar2;
                                    r14 = c2;
                                    r8 = dxbVar;
                                }
                            } else {
                                dxb P0 = mk7.w1(i2).P0(-j);
                                if (P0 != null) {
                                    dxbVar = P0;
                                    r8 = P0.stories;
                                    r14 = dxbVar2;
                                } else {
                                    dxb dxbVar4 = dxbVar2;
                                    dxbVar = P0;
                                    r8 = dxbVar4;
                                    r14 = dxbVar4;
                                }
                            }
                            if (r8 != 0) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < r8.stories.size()) {
                                        if (r8.stories.get(i4).id == storyItem2.id) {
                                            r8.stories.remove(i4);
                                            if (r8.stories.size() == 0) {
                                                if (!xfbVar.L(j)) {
                                                    sp6Var.l(j);
                                                    xfbVar.g.remove(r8);
                                                    xfbVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    k2d b2 = mk7.w1(i2).b2(Long.valueOf(j));
                                                    if (b2 != null) {
                                                        b2.stories_unavailable = true;
                                                    }
                                                } else {
                                                    bxb O0 = mk7.w1(i2).O0(Long.valueOf(-j));
                                                    if (O0 != null) {
                                                        O0.stories_unavailable = true;
                                                    }
                                                }
                                            }
                                        } else {
                                            i4++;
                                        }
                                    }
                                }
                            }
                            if (dxbVar != null) {
                                cn7.c0(i2).U1(dxbVar, false);
                            }
                            if (r14 != 0) {
                                cn7.c0(i2).r2(r14, false);
                            }
                            i3++;
                            dxbVar2 = null;
                        }
                        ade adeVar = new ade();
                        adeVar.peer = mk7.w1(i2).n1(j);
                        adeVar.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(adeVar, new afb(xfbVar, (byte) 3));
                        igb igbVar = xfbVar.k;
                        igbVar.b.a.b(new ggb(igbVar, j, storyItem2.id, (byte) 0));
                        ex7.f(i2).k(ex7.E5, new Object[0]);
                        mk7.w1(i2).B();
                        xfbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    wfb wfbVar = sg8Var.b;
                    if (wfbVar != null) {
                        wfbVar.a();
                    }
                }
                tg8Var.b1();
                if (!tg8Var.o1 || tg8Var.e1 != 0) {
                    int i5 = tg8Var.n1;
                    int i6 = tg8Var.e1;
                    if (i5 >= i6) {
                        tg8Var.n1 = i6 - 1;
                    } else if (i5 < 0) {
                        tg8Var.n1 = 0;
                    }
                    tg8Var.W0(false);
                    lmb lmbVar = tg8Var.n0;
                    if (lmbVar != null) {
                        lmbVar.n();
                        break;
                    }
                } else {
                    ((cmb) tg8Var.u1).j();
                    break;
                }
                break;
            default:
                nf8 nf8Var = tg8Var.F1;
                if (nf8Var != null) {
                    nf8Var.I();
                    break;
                }
                break;
        }
    }
}
