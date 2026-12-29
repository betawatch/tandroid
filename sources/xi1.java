// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xi1 extends bh9 {
    public final /* synthetic */ kj1 c;

    public xi1(kj1 kj1Var) {
        this.c = kj1Var;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return i == 5 || i == 6;
    }

    @Override // gh9
    public final int b() {
        return this.c.V;
    }

    @Override // gh9
    public final int d(int i) {
        kj1 kj1Var = this.c;
        if (i == kj1Var.W) {
            return 0;
        }
        if (i == kj1Var.a0) {
            return 2;
        }
        if (i == kj1Var.d0) {
            return 1;
        }
        if (i == kj1Var.X) {
            return 3;
        }
        if (i == kj1Var.f0) {
            return 4;
        }
        if (i == kj1Var.Y || i == kj1Var.g0 || i == kj1Var.j0 || i == kj1Var.l0 || i == kj1Var.n0) {
            return 6;
        }
        return (i == kj1Var.b0 || i == kj1Var.i0) ? 5 : 7;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        int i6;
        kj1 kj1Var = this.c;
        long j = kj1Var.a;
        int i7 = ci9Var.f;
        View view = ci9Var.a;
        if (i7 == 1) {
            dj1 dj1Var = (dj1) view;
            rd8 rd8Var = dj1Var.a;
            cj1 cj1Var = dj1Var.b;
            i2 = ((e) kj1Var).currentAccount;
            rd8Var.b(i2, kj1Var.s, false);
            cj1Var.b(kj1Var.s, false);
            cj1Var.d(kj1Var.x, false, false);
            cj1Var.setForum(kj1Var.d1());
            cj1Var.e(gj3.f(kj1Var.H), false, false);
            cj1Var.a(kj1Var.f);
            return;
        }
        if (i7 == 3) {
            ((bj1) view).a(kj1Var.f, false);
            return;
        }
        if (i7 == 4) {
            ((ie8) view).a(kj1Var.s, false);
            return;
        }
        if (i7 == 5) {
            pie pieVar = (pie) view;
            if (i == kj1Var.i0) {
                pieVar.k(fj6.M0(2131752253, null), false);
                return;
            }
            pieVar.k(fj6.M0(kj1Var.b1(), null), false);
            if (kj1Var.b < kj1Var.L0()) {
                pieVar.j(kj1Var.L0());
                return;
            } else {
                pieVar.j(0);
                return;
            }
        }
        if (i7 != 6) {
            if (i7 == 7) {
                fje fjeVar = (fje) view;
                fjeVar.setFixedSize(0);
                if (i == kj1Var.e0) {
                    fjeVar.setFixedSize(12);
                    fjeVar.setText("");
                    return;
                }
                if (i == kj1Var.Z) {
                    fjeVar.setText(fj6.M0(2131752235, null));
                    return;
                }
                if (i == kj1Var.c0) {
                    fjeVar.setText(fj6.M0(kj1Var.Z0(), null));
                    return;
                }
                if (i == kj1Var.h0) {
                    fjeVar.setText(fj6.M0(kj1Var.W0(), null));
                    return;
                }
                if (i == kj1Var.k0) {
                    fjeVar.setText(fj6.M0(kj1Var.Q0(), null));
                    return;
                }
                if (i == kj1Var.m0) {
                    fjeVar.setText(fj6.M0(kj1Var.M0(), null));
                    return;
                }
                if (i == kj1Var.o0) {
                    fjeVar.setText(fj6.M0(kj1Var.X0(), null));
                    return;
                } else {
                    if (i == 0) {
                        fjeVar.setText("");
                        fjeVar.setFixedSize(12);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        yi1 yi1Var = (yi1) view;
        yi1Var.e = false;
        bwa bwaVar = yi1Var.a;
        yi1Var.setWillNotDraw(true);
        if (i == kj1Var.Y) {
            i6 = ((e) kj1Var).currentAccount;
            yi1Var.a(i6, kj1Var.f, true);
            bwaVar.l(fj6.M0(2131752234, null), false);
            if (kj1Var.b < kj1Var.getMessagesController().r4.n2.f()) {
                yi1Var.e(kj1Var.getMessagesController().r4.n2.f());
            } else {
                yi1Var.e(0);
            }
            yi1Var.c(kj1Var.n, false, false);
            return;
        }
        if (i == kj1Var.g0) {
            i5 = ((e) kj1Var).currentAccount;
            yi1Var.a(i5, kj1Var.s, false);
            bwaVar.l(fj6.M0(2131752248, null), false);
            boolean z = kj1Var.i0 >= 0;
            yi1Var.e = z;
            yi1Var.setWillNotDraw(!z);
            if (kj1Var.b < kj1Var.V0()) {
                yi1Var.e(kj1Var.V0());
            } else {
                yi1Var.e(0);
            }
            yi1Var.c(kj1Var.x, false, false);
            return;
        }
        if (i == kj1Var.j0) {
            i4 = ((e) kj1Var).currentAccount;
            yi1Var.a(i4, kj1Var.s, false);
            bwaVar.l(fj6.M0(kj1Var.S0(), null), false);
            if (kj1Var.b < kj1Var.R0()) {
                yi1Var.e(kj1Var.R0());
            } else {
                yi1Var.e(0);
            }
            yi1Var.c(gj3.f(kj1Var.H), gj3.A(kj1Var.H), false);
            return;
        }
        if (i != kj1Var.l0) {
            if (i == kj1Var.n0) {
                bwaVar.l(fj6.M0(kj1Var.Y0(), null), false);
                yi1Var.e(0);
                dxb P0 = kj1Var.getMessagesController().P0(-j);
                if (P0 == null || (stickerSet = P0.stickerset) == null) {
                    yi1Var.c(0L, false, false);
                    return;
                } else {
                    yi1Var.d(kj1Var.O0(stickerSet));
                    return;
                }
            }
            return;
        }
        i3 = ((e) kj1Var).currentAccount;
        yi1Var.a(i3, kj1Var.s, false);
        bwaVar.l(fj6.M0(kj1Var.N0(), null), false);
        if (kj1Var.b < kj1Var.T0()) {
            yi1Var.e(kj1Var.T0());
        } else {
            yi1Var.e(0);
        }
        dxb P02 = kj1Var.getMessagesController().P0(-j);
        if (P02 == null || (stickerSet2 = P02.emojiset) == null) {
            yi1Var.c(0L, false, false);
        } else {
            yi1Var.c(kj1Var.P0(stickerSet2), false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        ule uleVar;
        ule uleVar2;
        ule uleVar3;
        int i2;
        ule uleVar4;
        int i3;
        ule uleVar5;
        FrameLayout frameLayout;
        ule uleVar6;
        int i4;
        ule uleVar7;
        lr5 lr5Var;
        ule uleVar8;
        int i5;
        final byte b = 1;
        kj1 kj1Var = this.c;
        if (i == 0) {
            Activity parentActivity = kj1Var.getParentActivity();
            lr5Var = ((e) kj1Var).parentLayout;
            int U0 = kj1Var.U0();
            long j = kj1Var.a;
            uleVar8 = ((e) kj1Var).resourceProvider;
            toe toeVar = new toe(parentActivity, lr5Var, U0, j, uleVar8);
            toeVar.L = true;
            toeVar.setImportantForAccessibility(4);
            toeVar.y = kj1Var;
            Drawable drawable = kj1Var.L;
            i5 = ((e) kj1Var).currentAccount;
            Drawable e = tw8.e(drawable, i5, kj1Var.J, kj1Var.N);
            kj1Var.L = e;
            toeVar.setOverrideBackground(e);
            frameLayout = toeVar;
        } else {
            final byte b2 = 0;
            if (i == 2) {
                Activity parentActivity2 = kj1Var.getParentActivity();
                i4 = ((e) kj1Var).currentAccount;
                uleVar7 = ((e) kj1Var).resourceProvider;
                ij1 ij1Var = new ij1(i4, uleVar7, parentActivity2);
                ij1Var.setWithRemovedStub(true);
                String h = tg2.h(kj1Var.J);
                if (h == null && kj1Var.J == null && kj1Var.K != null) {
                    h = "❌";
                }
                ij1Var.a(h, false);
                ij1Var.setGalleryWallpaper(kj1Var.K);
                ij1Var.setOnEmoticonSelected(new ubf(this) { // from class: wi1
                    public final /* synthetic */ xi1 b;

                    {
                        this.b = this;
                    }

                    @Override // ubf
                    public final void a(Object obj) {
                        byte b3 = b2;
                        xi1 xi1Var = this.b;
                        switch (b3) {
                            case 0:
                                String str = (String) obj;
                                kj1 kj1Var2 = xi1Var.c;
                                if (str == null) {
                                    kj1Var2.J = kj1Var2.K;
                                } else if (str.equals("❌")) {
                                    kj1Var2.J = null;
                                } else {
                                    r4d r4dVar = new r4d();
                                    kj1Var2.J = r4dVar;
                                    r4dVar.id = 0L;
                                    r4dVar.flags |= 4;
                                    r4dVar.settings = new o4d();
                                    kj1Var2.J.settings.emoticon = str;
                                }
                                kj1Var2.m1(true);
                                kj1Var2.p1(true);
                                break;
                            default:
                                kj1 kj1Var3 = xi1Var.c;
                                kj1Var3.s = ((Integer) obj).intValue();
                                if (kj1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                    kj1Var3.H = null;
                                }
                                kj1Var3.m1(true);
                                kj1Var3.q1();
                                kj1Var3.o1(true);
                                break;
                        }
                    }
                });
                frameLayout = ij1Var;
            } else if (i == 5) {
                frameLayout = new pie(kj1Var.getParentActivity(), kj1Var.getResourceProvider());
            } else {
                byte b3 = 6;
                if (i == 6) {
                    Activity parentActivity3 = kj1Var.getParentActivity();
                    uleVar6 = ((e) kj1Var).resourceProvider;
                    yi1 yi1Var = new yi1(parentActivity3);
                    yi1Var.e = false;
                    yi1Var.d = uleVar6;
                    bwa bwaVar = new bwa(parentActivity3);
                    yi1Var.a = bwaVar;
                    bwaVar.setTextSize(16);
                    ane.W(bwaVar, yle.A6, uleVar6);
                    yi1Var.addView(bwaVar, euh.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
                    yi1Var.c = new an(nm.M(24.0f), 13, yi1Var, false);
                    frameLayout = yi1Var;
                } else if (i == 3) {
                    Activity parentActivity4 = kj1Var.getParentActivity();
                    i3 = ((e) kj1Var).currentAccount;
                    uleVar5 = ((e) kj1Var).resourceProvider;
                    bj1 bj1Var = new bj1(i3, uleVar5, parentActivity4);
                    bj1Var.b.setOnItemClickListener(new k0(this, bj1Var, b3));
                    frameLayout = bj1Var;
                } else if (i == 4) {
                    Activity parentActivity5 = kj1Var.getParentActivity();
                    i2 = ((e) kj1Var).currentAccount;
                    uleVar4 = ((e) kj1Var).resourceProvider;
                    ie8 ie8Var = new ie8(0, i2, uleVar4, parentActivity5);
                    ie8Var.setDivider(false);
                    ie8Var.setOnColorClick(new ubf(this) { // from class: wi1
                        public final /* synthetic */ xi1 b;

                        {
                            this.b = this;
                        }

                        @Override // ubf
                        public final void a(Object obj) {
                            byte b32 = b;
                            xi1 xi1Var = this.b;
                            switch (b32) {
                                case 0:
                                    String str = (String) obj;
                                    kj1 kj1Var2 = xi1Var.c;
                                    if (str == null) {
                                        kj1Var2.J = kj1Var2.K;
                                    } else if (str.equals("❌")) {
                                        kj1Var2.J = null;
                                    } else {
                                        r4d r4dVar = new r4d();
                                        kj1Var2.J = r4dVar;
                                        r4dVar.id = 0L;
                                        r4dVar.flags |= 4;
                                        r4dVar.settings = new o4d();
                                        kj1Var2.J.settings.emoticon = str;
                                    }
                                    kj1Var2.m1(true);
                                    kj1Var2.p1(true);
                                    break;
                                default:
                                    kj1 kj1Var3 = xi1Var.c;
                                    kj1Var3.s = ((Integer) obj).intValue();
                                    if (kj1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                        kj1Var3.H = null;
                                    }
                                    kj1Var3.m1(true);
                                    kj1Var3.q1();
                                    kj1Var3.o1(true);
                                    break;
                            }
                        }
                    });
                    frameLayout = ie8Var;
                } else if (i == 1) {
                    FrameLayout dj1Var = new dj1(kj1Var, kj1Var.getParentActivity());
                    frameLayout = dj1Var;
                    if (kj1Var.d) {
                        dj1Var.setTag(-33024);
                        frameLayout = dj1Var;
                    }
                } else if (i == 8) {
                    Activity parentActivity6 = kj1Var.getParentActivity();
                    uleVar3 = ((e) kj1Var).resourceProvider;
                    frameLayout = new bm5(parentActivity6, uleVar3);
                } else if (i == 9) {
                    Activity parentActivity7 = kj1Var.getParentActivity();
                    uleVar2 = ((e) kj1Var).resourceProvider;
                    frameLayout = new td8(uleVar2, parentActivity7, false);
                } else if (i == 10) {
                    Activity parentActivity8 = kj1Var.getParentActivity();
                    uleVar = ((e) kj1Var).resourceProvider;
                    lp4 lp4Var = new lp4(parentActivity8, uleVar);
                    lp4Var.setIsSingleCell(true);
                    lp4Var.setViewType(35);
                    frameLayout = lp4Var;
                } else {
                    frameLayout = new fje(kj1Var.getParentActivity());
                }
            }
        }
        return new mg9(frameLayout);
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        View view = ci9Var.a;
        boolean z = view instanceof dj1;
        kj1 kj1Var = this.c;
        if (!z) {
            if (view instanceof toe) {
                ((toe) view).setOverrideBackground(kj1Var.L);
                return;
            } else {
                kj1.n1(view);
                return;
            }
        }
        cj1 cj1Var = ((dj1) view).b;
        TLRPC.EmojiStatus emojiStatus = kj1Var.H;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            cj1Var.c(ck7.a(emojiStatus), false);
            cj1Var.d(((TLRPC.TL_emojiStatusCollectible) kj1Var.H).pattern_document_id, true, false);
        } else {
            cj1Var.b(kj1Var.s, false);
            cj1Var.d(kj1Var.x, false, false);
        }
        cj1Var.e(gj3.f(kj1Var.H), gj3.A(kj1Var.H), false);
        cj1Var.setForum(kj1Var.d1());
        cj1Var.a(kj1Var.f);
    }
}
