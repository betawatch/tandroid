// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vi1 extends zf9 {
    public final /* synthetic */ ij1 c;

    public vi1(ij1 ij1Var) {
        this.c = ij1Var;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return i == 5 || i == 6;
    }

    @Override // fg9
    public final int b() {
        return this.c.S;
    }

    @Override // fg9
    public final int d(int i) {
        ij1 ij1Var = this.c;
        if (i == ij1Var.T) {
            return 0;
        }
        if (i == ij1Var.X) {
            return 2;
        }
        if (i == ij1Var.a0) {
            return 1;
        }
        if (i == ij1Var.U) {
            return 3;
        }
        if (i == ij1Var.c0) {
            return 4;
        }
        if (i == ij1Var.V || i == ij1Var.d0 || i == ij1Var.g0 || i == ij1Var.i0 || i == ij1Var.k0) {
            return 6;
        }
        return (i == ij1Var.Y || i == ij1Var.f0) ? 5 : 7;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        int i6;
        ij1 ij1Var = this.c;
        long j = ij1Var.a;
        int i7 = bh9Var.f;
        View view = bh9Var.a;
        if (i7 == 1) {
            bj1 bj1Var = (bj1) view;
            yb8 yb8Var = bj1Var.a;
            aj1 aj1Var = bj1Var.b;
            i2 = ((e) ij1Var).currentAccount;
            yb8Var.b(i2, ij1Var.s, false);
            aj1Var.b(ij1Var.s, false);
            aj1Var.d(ij1Var.x, false, false);
            aj1Var.setForum(ij1Var.W0());
            aj1Var.e(ri3.f(ij1Var.E), false, false);
            aj1Var.a(ij1Var.f);
            return;
        }
        if (i7 == 3) {
            ((zi1) view).a(ij1Var.f, false);
            return;
        }
        if (i7 == 4) {
            ((qc8) view).a(ij1Var.s, false);
            return;
        }
        if (i7 == 5) {
            pub pubVar = (pub) view;
            if (i == ij1Var.f0) {
                pubVar.k(fi6.M0(2131752288, null), false);
                return;
            }
            pubVar.k(fi6.M0(ij1Var.U0(), null), false);
            if (ij1Var.b < ij1Var.E0()) {
                pubVar.j(ij1Var.E0());
                return;
            } else {
                pubVar.j(0);
                return;
            }
        }
        if (i7 != 6) {
            if (i7 == 7) {
                fvb fvbVar = (fvb) view;
                fvbVar.setFixedSize(0);
                if (i == ij1Var.b0) {
                    fvbVar.setFixedSize(12);
                    fvbVar.setText("");
                    return;
                }
                if (i == ij1Var.W) {
                    fvbVar.setText(fi6.M0(2131752270, null));
                    return;
                }
                if (i == ij1Var.Z) {
                    fvbVar.setText(fi6.M0(ij1Var.S0(), null));
                    return;
                }
                if (i == ij1Var.e0) {
                    fvbVar.setText(fi6.M0(ij1Var.P0(), null));
                    return;
                }
                if (i == ij1Var.h0) {
                    fvbVar.setText(fi6.M0(ij1Var.J0(), null));
                    return;
                }
                if (i == ij1Var.j0) {
                    fvbVar.setText(fi6.M0(ij1Var.F0(), null));
                    return;
                }
                if (i == ij1Var.l0) {
                    fvbVar.setText(fi6.M0(ij1Var.Q0(), null));
                    return;
                } else {
                    if (i == 0) {
                        fvbVar.setText("");
                        fvbVar.setFixedSize(12);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        wi1 wi1Var = (wi1) view;
        wi1Var.e = false;
        sva svaVar = wi1Var.a;
        wi1Var.setWillNotDraw(true);
        if (i == ij1Var.V) {
            i6 = ((e) ij1Var).currentAccount;
            wi1Var.a(i6, ij1Var.f, true);
            svaVar.l(fi6.M0(2131752269, null), false);
            if (ij1Var.b < ij1Var.getMessagesController().n4.e2.f()) {
                wi1Var.e(ij1Var.getMessagesController().n4.e2.f());
            } else {
                wi1Var.e(0);
            }
            wi1Var.c(ij1Var.n, false, false);
            return;
        }
        if (i == ij1Var.d0) {
            i5 = ((e) ij1Var).currentAccount;
            wi1Var.a(i5, ij1Var.s, false);
            svaVar.l(fi6.M0(2131752283, null), false);
            boolean z = ij1Var.f0 >= 0;
            wi1Var.e = z;
            wi1Var.setWillNotDraw(!z);
            if (ij1Var.b < ij1Var.O0()) {
                wi1Var.e(ij1Var.O0());
            } else {
                wi1Var.e(0);
            }
            wi1Var.c(ij1Var.x, false, false);
            return;
        }
        if (i == ij1Var.g0) {
            i4 = ((e) ij1Var).currentAccount;
            wi1Var.a(i4, ij1Var.s, false);
            svaVar.l(fi6.M0(ij1Var.L0(), null), false);
            if (ij1Var.b < ij1Var.K0()) {
                wi1Var.e(ij1Var.K0());
            } else {
                wi1Var.e(0);
            }
            wi1Var.c(ri3.f(ij1Var.E), ri3.A(ij1Var.E), false);
            return;
        }
        if (i != ij1Var.i0) {
            if (i == ij1Var.k0) {
                svaVar.l(fi6.M0(ij1Var.R0(), null), false);
                wi1Var.e(0);
                TLRPC.ChatFull N0 = ij1Var.getMessagesController().N0(-j);
                if (N0 == null || (stickerSet = N0.stickerset) == null) {
                    wi1Var.c(0L, false, false);
                    return;
                } else {
                    wi1Var.d(ij1Var.H0(stickerSet));
                    return;
                }
            }
            return;
        }
        i3 = ((e) ij1Var).currentAccount;
        wi1Var.a(i3, ij1Var.s, false);
        svaVar.l(fi6.M0(ij1Var.G0(), null), false);
        if (ij1Var.b < ij1Var.M0()) {
            wi1Var.e(ij1Var.M0());
        } else {
            wi1Var.e(0);
        }
        TLRPC.ChatFull N02 = ij1Var.getMessagesController().N0(-j);
        if (N02 == null || (stickerSet2 = N02.emojiset) == null) {
            wi1Var.c(0L, false, false);
        } else {
            wi1Var.c(ij1Var.I0(stickerSet2), false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        rxb rxbVar;
        rxb rxbVar2;
        rxb rxbVar3;
        int i2;
        rxb rxbVar4;
        int i3;
        rxb rxbVar5;
        FrameLayout frameLayout;
        rxb rxbVar6;
        int i4;
        rxb rxbVar7;
        dr5 dr5Var;
        rxb rxbVar8;
        int i5;
        final byte b = 1;
        ij1 ij1Var = this.c;
        if (i == 0) {
            Activity parentActivity = ij1Var.getParentActivity();
            dr5Var = ((e) ij1Var).parentLayout;
            int N0 = ij1Var.N0();
            long j = ij1Var.a;
            rxbVar8 = ((e) ij1Var).resourceProvider;
            u0c u0cVar = new u0c(parentActivity, dr5Var, N0, j, rxbVar8);
            u0cVar.I = true;
            u0cVar.setImportantForAccessibility(4);
            u0cVar.y = ij1Var;
            Drawable drawable = ij1Var.I;
            i5 = ((e) ij1Var).currentAccount;
            Drawable e = gv8.e(drawable, i5, ij1Var.G, ij1Var.K);
            ij1Var.I = e;
            u0cVar.setOverrideBackground(e);
            frameLayout = u0cVar;
        } else {
            final byte b2 = 0;
            if (i == 2) {
                Activity parentActivity2 = ij1Var.getParentActivity();
                i4 = ((e) ij1Var).currentAccount;
                rxbVar7 = ((e) ij1Var).resourceProvider;
                gj1 gj1Var = new gj1(i4, rxbVar7, parentActivity2);
                gj1Var.setWithRemovedStub(true);
                String h = hh2.h(ij1Var.G);
                if (h == null && ij1Var.G == null && ij1Var.H != null) {
                    h = "❌";
                }
                gj1Var.a(h, false);
                gj1Var.setGalleryWallpaper(ij1Var.H);
                gj1Var.setOnEmoticonSelected(new qmc(this) { // from class: ui1
                    public final /* synthetic */ vi1 b;

                    {
                        this.b = this;
                    }

                    @Override // qmc
                    public final void a(Object obj) {
                        byte b3 = b2;
                        vi1 vi1Var = this.b;
                        switch (b3) {
                            case 0:
                                String str = (String) obj;
                                ij1 ij1Var2 = vi1Var.c;
                                if (str == null) {
                                    ij1Var2.G = ij1Var2.H;
                                } else if (str.equals("❌")) {
                                    ij1Var2.G = null;
                                } else {
                                    TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                    ij1Var2.G = tL_wallPaperNoFile;
                                    tL_wallPaperNoFile.id = 0L;
                                    tL_wallPaperNoFile.flags |= 4;
                                    tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                    ij1Var2.G.settings.emoticon = str;
                                }
                                ij1Var2.f1(true);
                                ij1Var2.i1(true);
                                break;
                            default:
                                ij1 ij1Var3 = vi1Var.c;
                                ij1Var3.s = ((Integer) obj).intValue();
                                if (ij1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                    ij1Var3.E = null;
                                }
                                ij1Var3.f1(true);
                                ij1Var3.j1();
                                ij1Var3.h1(true);
                                break;
                        }
                    }
                });
                frameLayout = gj1Var;
            } else if (i == 5) {
                frameLayout = new pub(ij1Var.getParentActivity(), ij1Var.getResourceProvider());
            } else {
                byte b3 = 6;
                if (i == 6) {
                    Activity parentActivity3 = ij1Var.getParentActivity();
                    rxbVar6 = ((e) ij1Var).resourceProvider;
                    wi1 wi1Var = new wi1(parentActivity3);
                    wi1Var.e = false;
                    wi1Var.d = rxbVar6;
                    sva svaVar = new sva(parentActivity3);
                    wi1Var.a = svaVar;
                    svaVar.setTextSize(16);
                    xyb.W(svaVar, vxb.A6, rxbVar6);
                    wi1Var.addView(svaVar, x2f.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
                    wi1Var.c = new om(bm.M(24.0f), 13, wi1Var, false);
                    frameLayout = wi1Var;
                } else if (i == 3) {
                    Activity parentActivity4 = ij1Var.getParentActivity();
                    i3 = ((e) ij1Var).currentAccount;
                    rxbVar5 = ((e) ij1Var).resourceProvider;
                    zi1 zi1Var = new zi1(i3, rxbVar5, parentActivity4);
                    zi1Var.b.setOnItemClickListener(new l0(this, zi1Var, b3));
                    frameLayout = zi1Var;
                } else if (i == 4) {
                    Activity parentActivity5 = ij1Var.getParentActivity();
                    i2 = ((e) ij1Var).currentAccount;
                    rxbVar4 = ((e) ij1Var).resourceProvider;
                    qc8 qc8Var = new qc8(0, i2, rxbVar4, parentActivity5);
                    qc8Var.setDivider(false);
                    qc8Var.setOnColorClick(new qmc(this) { // from class: ui1
                        public final /* synthetic */ vi1 b;

                        {
                            this.b = this;
                        }

                        @Override // qmc
                        public final void a(Object obj) {
                            byte b32 = b;
                            vi1 vi1Var = this.b;
                            switch (b32) {
                                case 0:
                                    String str = (String) obj;
                                    ij1 ij1Var2 = vi1Var.c;
                                    if (str == null) {
                                        ij1Var2.G = ij1Var2.H;
                                    } else if (str.equals("❌")) {
                                        ij1Var2.G = null;
                                    } else {
                                        TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                        ij1Var2.G = tL_wallPaperNoFile;
                                        tL_wallPaperNoFile.id = 0L;
                                        tL_wallPaperNoFile.flags |= 4;
                                        tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                        ij1Var2.G.settings.emoticon = str;
                                    }
                                    ij1Var2.f1(true);
                                    ij1Var2.i1(true);
                                    break;
                                default:
                                    ij1 ij1Var3 = vi1Var.c;
                                    ij1Var3.s = ((Integer) obj).intValue();
                                    if (ij1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                        ij1Var3.E = null;
                                    }
                                    ij1Var3.f1(true);
                                    ij1Var3.j1();
                                    ij1Var3.h1(true);
                                    break;
                            }
                        }
                    });
                    frameLayout = qc8Var;
                } else if (i == 1) {
                    FrameLayout bj1Var = new bj1(ij1Var, ij1Var.getParentActivity());
                    frameLayout = bj1Var;
                    if (ij1Var.d) {
                        bj1Var.setTag(-33024);
                        frameLayout = bj1Var;
                    }
                } else if (i == 8) {
                    Activity parentActivity6 = ij1Var.getParentActivity();
                    rxbVar3 = ((e) ij1Var).resourceProvider;
                    frameLayout = new tl5(parentActivity6, rxbVar3);
                } else if (i == 9) {
                    Activity parentActivity7 = ij1Var.getParentActivity();
                    rxbVar2 = ((e) ij1Var).resourceProvider;
                    frameLayout = new ac8(rxbVar2, parentActivity7, false);
                } else if (i == 10) {
                    Activity parentActivity8 = ij1Var.getParentActivity();
                    rxbVar = ((e) ij1Var).resourceProvider;
                    oo4 oo4Var = new oo4(parentActivity8, rxbVar);
                    oo4Var.setIsSingleCell(true);
                    oo4Var.setViewType(35);
                    frameLayout = oo4Var;
                } else {
                    frameLayout = new fvb(ij1Var.getParentActivity());
                }
            }
        }
        return new kf9(frameLayout);
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        View view = bh9Var.a;
        boolean z = view instanceof bj1;
        ij1 ij1Var = this.c;
        if (!z) {
            if (view instanceof u0c) {
                ((u0c) view).setOverrideBackground(ij1Var.I);
                return;
            } else {
                ij1.g1(view);
                return;
            }
        }
        aj1 aj1Var = ((bj1) view).b;
        TLRPC.EmojiStatus emojiStatus = ij1Var.E;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            aj1Var.c(xi7.a(emojiStatus), false);
            aj1Var.d(((TLRPC.TL_emojiStatusCollectible) ij1Var.E).pattern_document_id, true, false);
        } else {
            aj1Var.b(ij1Var.s, false);
            aj1Var.d(ij1Var.x, false, false);
        }
        aj1Var.e(ri3.f(ij1Var.E), ri3.A(ij1Var.E), false);
        aj1Var.setForum(ij1Var.W0());
        aj1Var.a(ij1Var.f);
    }
}
