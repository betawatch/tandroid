// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg3 implements fqc, qh9, ym7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh3 b;

    public /* synthetic */ zg3(eh3 eh3Var, byte b) {
        this.a = b;
        this.b = eh3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x018a  */
    @Override // fqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, TLObject tLObject) {
        long j;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        byte b = this.a;
        eh3 eh3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat chat = eh3Var.P1;
                if (eh3Var.t2) {
                    if (tLObject instanceof TLRPC.User) {
                        pk7.u1(eh3Var.a).i0(chat, (TLRPC.User) tLObject, null, 0);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        pk7.u1(eh3Var.a).i0(chat, null, (TLRPC.Chat) tLObject, 0);
                    }
                }
                if (eh3Var.u2) {
                    if (!(tLObject instanceof TLRPC.User)) {
                        if (tLObject instanceof TLRPC.Chat) {
                            pk7.u1(eh3Var.a).h0(chat, null, (TLRPC.Chat) tLObject);
                            break;
                        }
                    } else {
                        pk7.u1(eh3Var.a).h0(chat, (TLRPC.User) tLObject, null);
                        break;
                    }
                }
                break;
            case 1:
                TLRPC.Chat chat2 = eh3Var.P1;
                if (!(tLObject instanceof TLRPC.User)) {
                    if (tLObject instanceof TLRPC.Chat) {
                        pk7.u1(eh3Var.a).i0(chat2, null, (TLRPC.Chat) tLObject, 0);
                        break;
                    }
                } else {
                    pk7.u1(eh3Var.a).i0(chat2, (TLRPC.User) tLObject, null, 0);
                    break;
                }
                break;
            case 2:
                TLRPC.Chat chat3 = eh3Var.P1;
                if (!(tLObject instanceof TLRPC.User)) {
                    if (tLObject instanceof TLRPC.Chat) {
                        pk7.u1(eh3Var.a).h0(chat3, null, (TLRPC.Chat) tLObject);
                        break;
                    }
                } else {
                    pk7.u1(eh3Var.a).h0(chat3, (TLRPC.User) tLObject, null);
                    break;
                }
                break;
            default:
                TLRPC.Chat chat4 = eh3Var.P1;
                long j2 = chat4.id;
                if (bf2.p0(chat4) && bf2.A(eh3Var.a, chat4, 24)) {
                    long j3 = chat4.linked_monoforum_id;
                    if (j3 != 0) {
                        j = j3;
                        if (!eh3Var.X1) {
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = eh3Var.n2;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = (TLRPC.TL_chatBannedRights) eh3Var.o2.get(i);
                            if (tL_chatBannedRights2 == null) {
                                tL_chatBannedRights = tL_chatBannedRights3;
                            } else if (tL_chatBannedRights3 == null) {
                                tL_chatBannedRights = tL_chatBannedRights2;
                            } else {
                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = new TLRPC.TL_chatBannedRights();
                                tL_chatBannedRights4.view_messages = tL_chatBannedRights2.view_messages || tL_chatBannedRights3.view_messages;
                                tL_chatBannedRights4.send_messages = tL_chatBannedRights2.send_messages || tL_chatBannedRights3.send_messages;
                                tL_chatBannedRights4.send_media = tL_chatBannedRights2.send_media || tL_chatBannedRights3.send_media;
                                tL_chatBannedRights4.send_stickers = tL_chatBannedRights2.send_stickers || tL_chatBannedRights3.send_stickers;
                                tL_chatBannedRights4.send_gifs = tL_chatBannedRights2.send_gifs || tL_chatBannedRights3.send_gifs;
                                tL_chatBannedRights4.send_games = tL_chatBannedRights2.send_games || tL_chatBannedRights3.send_games;
                                tL_chatBannedRights4.send_inline = tL_chatBannedRights2.send_inline || tL_chatBannedRights3.send_inline;
                                tL_chatBannedRights4.embed_links = tL_chatBannedRights2.embed_links || tL_chatBannedRights3.embed_links;
                                tL_chatBannedRights4.send_polls = tL_chatBannedRights2.send_polls || tL_chatBannedRights3.send_polls;
                                tL_chatBannedRights4.send_reactions = tL_chatBannedRights2.send_reactions || tL_chatBannedRights3.send_reactions;
                                tL_chatBannedRights4.change_info = tL_chatBannedRights2.change_info || tL_chatBannedRights3.change_info;
                                tL_chatBannedRights4.invite_users = tL_chatBannedRights2.invite_users || tL_chatBannedRights3.invite_users;
                                tL_chatBannedRights4.pin_messages = tL_chatBannedRights2.pin_messages || tL_chatBannedRights3.pin_messages;
                                tL_chatBannedRights4.manage_topics = tL_chatBannedRights2.manage_topics || tL_chatBannedRights3.manage_topics;
                                tL_chatBannedRights4.send_photos = tL_chatBannedRights2.send_photos || tL_chatBannedRights3.send_photos;
                                tL_chatBannedRights4.send_videos = tL_chatBannedRights2.send_videos || tL_chatBannedRights3.send_videos;
                                tL_chatBannedRights4.send_roundvideos = tL_chatBannedRights2.send_roundvideos || tL_chatBannedRights3.send_roundvideos;
                                tL_chatBannedRights4.send_audios = tL_chatBannedRights2.send_audios || tL_chatBannedRights3.send_audios;
                                tL_chatBannedRights4.send_voices = tL_chatBannedRights2.send_voices || tL_chatBannedRights3.send_voices;
                                tL_chatBannedRights4.send_docs = tL_chatBannedRights2.send_docs || tL_chatBannedRights3.send_docs;
                                tL_chatBannedRights4.send_plain = tL_chatBannedRights2.send_plain || tL_chatBannedRights3.send_plain;
                                tL_chatBannedRights = tL_chatBannedRights4;
                            }
                            if (!(tLObject instanceof TLRPC.User)) {
                                if (tLObject instanceof TLRPC.Chat) {
                                    pk7.u1(eh3Var.a).d5(j, null, (TLRPC.Chat) tLObject, tL_chatBannedRights, false, eh3Var.n1, null);
                                    break;
                                }
                            } else {
                                pk7.u1(eh3Var.a).d5(j, (TLRPC.User) tLObject, null, tL_chatBannedRights, false, eh3Var.n1, null);
                                break;
                            }
                        } else if (!(tLObject instanceof TLRPC.User)) {
                            if (tLObject instanceof TLRPC.Chat) {
                                pk7.u1(eh3Var.a).e0(j, null, (TLRPC.Chat) tLObject, false, false);
                                break;
                            }
                        } else {
                            pk7.u1(eh3Var.a).e0(j, (TLRPC.User) tLObject, null, false, false);
                            break;
                        }
                    }
                }
                j = j2;
                if (!eh3Var.X1) {
                }
                break;
        }
    }

    @Override // qh9
    public final void f(float f, float f2, int i, View view) {
        boolean z;
        eh3 eh3Var = this.b;
        ykc G = eh3Var.O1.G(i - 1);
        if (G != null) {
            dh3 dh3Var = eh3Var.b2;
            dh3 dh3Var2 = eh3Var.a2;
            dh3 dh3Var3 = eh3Var.Z1;
            dh3 dh3Var4 = eh3Var.c2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = eh3Var.n2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !eh3Var.g2;
                eh3Var.g2 = z2;
                ((jxb) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    dh3Var3.g(i5);
                    return;
                }
                if (i4 == 1) {
                    dh3Var2.g(i5);
                    eh3Var.X0();
                    return;
                } else if (i2 == 3) {
                    dh3Var.g(i5);
                    eh3Var.X0();
                    return;
                } else {
                    if (i4 == 2) {
                        dh3Var4.g(i5);
                        return;
                    }
                    return;
                }
            }
            if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eh3Var.getContext());
                        String M0 = wi6.M0(2131743196, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = wi6.M0(2131743195, null);
                        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                        deVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        eh3Var.Y0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        eh3Var.Y0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        eh3Var.Y0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        eh3Var.Y0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        eh3Var.Y0();
                    }
                    eh3Var.O1.O(true);
                    return;
                }
                if (i3 == 40) {
                    eh3Var.p2 = !eh3Var.p2;
                    eh3Var.O0();
                    eh3Var.O1.O(true);
                    eh3Var.z0();
                    return;
                }
                if (i2 == 100) {
                    eh3Var.s2 = false;
                    boolean z3 = !eh3Var.t2;
                    eh3Var.t2 = z3;
                    eh3Var.u2 = z3;
                    eh3Var.O0();
                    eh3Var.O1.O(true);
                    eh3Var.z0();
                    eh3Var.X0();
                    return;
                }
                if (i3 == 38) {
                    boolean z4 = eh3Var.X1;
                    eh3Var.X1 = !z4;
                    boolean[] zArr = !z4 ? eh3Var.e2 : eh3Var.d2;
                    if (dh3Var4.g != 0) {
                        dh3Var4.e = zArr;
                        dh3Var4.h();
                        dh3Var4.i();
                    }
                    eh3Var.O1.O(true);
                    eh3Var.Y0();
                    return;
                }
                return;
            }
            if (i2 == 0) {
                dh3Var3.f();
                return;
            }
            if (i2 == 1) {
                dh3Var2.f();
                eh3Var.X0();
                return;
            }
            if (i2 == 3) {
                dh3Var.f();
                eh3Var.X0();
                return;
            }
            if (i2 == 2) {
                dh3Var4.f();
                return;
            }
            if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eh3Var.getContext());
                    String M02 = wi6.M0(2131743196, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M02;
                    deVar2.U = wi6.M0(2131743195, null);
                    alertDialog$Builder2.j(wi6.M0(2131747424, null), null);
                    deVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    eh3Var.Y0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        eh3Var.Y0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        eh3Var.Y0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        eh3Var.Y0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        eh3Var.Y0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        eh3Var.Y0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        eh3Var.Y0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            eh3Var.Y0();
                        } else if (i2 == 14) {
                            if (tL_chatBannedRights.send_plain || eh3Var.m2.send_plain) {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= eh3Var.O1.E.size()) {
                                        break;
                                    }
                                    ykc G2 = eh3Var.O1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        cj9 N = eh3Var.j1.N(i6 + 1);
                                        if (N != null) {
                                            View view2 = N.a;
                                            float f3 = -eh3Var.w2;
                                            eh3Var.w2 = f3;
                                            bm.E3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                cy0.E.a();
                                return;
                            }
                            tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                            eh3Var.Y0();
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            eh3Var.Y0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                eh3Var.t2 = !eh3Var.t2;
                                eh3Var.X0();
                            } else if (i2 == 102) {
                                eh3Var.u2 = !eh3Var.u2;
                                eh3Var.T0();
                            }
                        }
                        z = true;
                    }
                }
                eh3Var.O1.O(z);
            }
        }
    }

    @Override // ym7
    public final void run(long j) {
        byte b = this.a;
        eh3 eh3Var = this.b;
        switch (b) {
            case 5:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(zv1.fa(j));
                }
                eh3Var.dismiss();
                break;
            default:
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.presentFragment(zv1.fa(j));
                }
                eh3Var.dismiss();
                break;
        }
    }

    @Override // qh9
    public final boolean v(View view) {
        return false;
    }

    @Override // qh9
    public final void s(View view, float f, float f2) {
    }
}
