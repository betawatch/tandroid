// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg3 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh3 b;

    public /* synthetic */ xg3(eh3 eh3Var, byte b) {
        this.a = b;
        this.b = eh3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    @Override // vpc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        eh3 eh3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jmc jmcVar = (jmc) obj2;
                dh3 dh3Var = eh3Var.a2;
                dh3 dh3Var2 = eh3Var.c2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = eh3Var.n2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = eh3Var.m2;
                if (eh3Var.S1 != null) {
                    arrayList.add(ykc.F(bm.M(12.0f)));
                    arrayList.add(ykc.v(wi6.M0(2131751549, null)));
                    eh3Var.V0(arrayList, eh3Var.Z1);
                    byte b3 = 0;
                    if (eh3Var.q2) {
                        dh3Var.i();
                        int i = (eh3Var.t2 ? 1 : 0) + (eh3Var.u2 ? 1 : 0);
                        String str = dh3Var.b;
                        Locale locale = Locale.US;
                        ykc B = ykc.B(i + "/2", str, 100);
                        B.N(i == 2);
                        B.f = eh3Var.s2;
                        B.E = new bh3(eh3Var, jmcVar, b3);
                        arrayList.add(B);
                        if (!eh3Var.s2) {
                            ykc A = ykc.A(101, wi6.M0(2131745648, null));
                            A.N(eh3Var.t2);
                            A.i = 1;
                            arrayList.add(A);
                            ykc A2 = ykc.A(xw7.m1, wi6.M0(2131745647, null));
                            A2.N(eh3Var.u2);
                            A2.i = 1;
                            arrayList.add(A2);
                        }
                    } else {
                        eh3Var.V0(arrayList, dh3Var);
                        eh3Var.V0(arrayList, eh3Var.b2);
                    }
                    eh3Var.V0(arrayList, dh3Var2);
                    if (!eh3Var.Y1 && dh3Var2.e()) {
                        if (eh3Var.X1) {
                            arrayList.add(ykc.E(null));
                            if (dh3Var2.d()) {
                                String G = wi6.G(dh3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                ykc ykcVar = new ykc(42);
                                ykcVar.d = 0;
                                ykcVar.p = G;
                                arrayList.add(ykcVar);
                            } else {
                                String M0 = wi6.M0(2131743200, null);
                                ykc ykcVar2 = new ykc(42);
                                ykcVar2.d = 0;
                                ykcVar2.p = M0;
                                arrayList.add(ykcVar2);
                            }
                            ykc H = ykc.H(0, wi6.M0(2131743168, null));
                            H.N((tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                            H.u = tL_chatBannedRights2.send_plain;
                            arrayList.add(H);
                            int i2 = (tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? 0 : 1;
                            if (!tL_chatBannedRights.send_videos && !tL_chatBannedRights2.send_videos) {
                                i2++;
                            }
                            if (!tL_chatBannedRights.send_stickers && !tL_chatBannedRights2.send_stickers) {
                                i2++;
                            }
                            if (!tL_chatBannedRights.send_audios && !tL_chatBannedRights2.send_audios) {
                                i2++;
                            }
                            if (!tL_chatBannedRights.send_docs && !tL_chatBannedRights2.send_docs) {
                                i2++;
                            }
                            if (!tL_chatBannedRights.send_voices && !tL_chatBannedRights2.send_voices) {
                                i2++;
                            }
                            if (!tL_chatBannedRights.send_roundvideos && !tL_chatBannedRights2.send_roundvideos) {
                                i2++;
                            }
                            if (!tL_chatBannedRights.embed_links && !tL_chatBannedRights2.embed_links && !tL_chatBannedRights.send_plain && !tL_chatBannedRights2.send_plain) {
                                i2++;
                            }
                            if (!tL_chatBannedRights.send_polls && !tL_chatBannedRights2.send_polls) {
                                i2++;
                            }
                            if (!tL_chatBannedRights.send_reactions && !tL_chatBannedRights2.send_reactions) {
                                i2++;
                            }
                            String M02 = wi6.M0(2131743167, null);
                            Locale locale2 = Locale.US;
                            ykc o = ykc.o(1, M02, i2 + "/10");
                            o.N(i2 > 0);
                            o.u = eh3Var.U0();
                            o.f = eh3Var.p2;
                            o.E = new ue((Object) eh3Var, i2, (Object) jmcVar, (byte) 6);
                            arrayList.add(o);
                            if (!eh3Var.p2) {
                                ykc A3 = ykc.A(6, wi6.M0(2131745191, null));
                                A3.N((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                A3.u = tL_chatBannedRights2.send_photos;
                                A3.i = 1;
                                arrayList.add(A3);
                                ykc A4 = ykc.A(7, wi6.M0(2131745188, null));
                                A4.N((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                A4.u = tL_chatBannedRights2.send_videos;
                                A4.i = 1;
                                arrayList.add(A4);
                                ykc A5 = ykc.A(8, wi6.M0(2131745193, null));
                                A5.N((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                A5.u = tL_chatBannedRights2.send_docs;
                                A5.i = 1;
                                arrayList.add(A5);
                                ykc A6 = ykc.A(9, wi6.M0(2131745192, null));
                                A6.N((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                A6.u = tL_chatBannedRights2.send_audios;
                                A6.i = 1;
                                arrayList.add(A6);
                                ykc A7 = ykc.A(10, wi6.M0(2131745187, null));
                                A7.N((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                A7.u = tL_chatBannedRights2.send_voices;
                                A7.i = 1;
                                arrayList.add(A7);
                                ykc A8 = ykc.A(11, wi6.M0(2131745190, null));
                                A8.N((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                A8.u = tL_chatBannedRights2.send_roundvideos;
                                A8.i = 1;
                                arrayList.add(A8);
                                ykc A9 = ykc.A(12, wi6.M0(2131745189, null));
                                A9.N((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                A9.u = tL_chatBannedRights2.send_stickers;
                                A9.i = 1;
                                arrayList.add(A9);
                                ykc A10 = ykc.A(13, wi6.M0(2131745186, null));
                                A10.N((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                A10.u = tL_chatBannedRights2.send_polls;
                                A10.i = 1;
                                arrayList.add(A10);
                                ykc A11 = ykc.A(14, wi6.M0(2131743189, null));
                                A11.N((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                A11.u = tL_chatBannedRights2.embed_links;
                                A11.i = 1;
                                arrayList.add(A11);
                                ykc A12 = ykc.A(15, wi6.M0(2131743164, null));
                                A12.N((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                A12.u = tL_chatBannedRights2.send_reactions;
                                A12.i = 1;
                                arrayList.add(A12);
                            }
                            ykc H2 = ykc.H(2, wi6.M0(2131743188, null));
                            H2.N((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            H2.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(H2);
                            ykc H3 = ykc.H(3, wi6.M0(2131743169, null));
                            H3.N((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            H3.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(H3);
                            ykc H4 = ykc.H(4, wi6.M0(2131743193, null));
                            H4.N((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            H4.u = tL_chatBannedRights2.change_info;
                            arrayList.add(H4);
                            if (eh3Var.R1) {
                                ykc H5 = ykc.H(5, wi6.M0(2131751656, null));
                                H5.N((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                H5.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(H5);
                            }
                        }
                        if (eh3Var.f2) {
                            boolean d = dh3Var2.d();
                            boolean z = eh3Var.X1;
                            String M03 = wi6.M0(!d ? z ? 2131751435 : 2131751433 : z ? 2131751434 : 2131751432, null);
                            ykc ykcVar3 = new ykc(38);
                            ykcVar3.d = 1;
                            ykcVar3.p = M03;
                            ykcVar3.f = !eh3Var.X1;
                            ykcVar3.r = true;
                            arrayList.add(ykcVar3);
                            objArr = false;
                            if (eh3Var.h2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(ykc.F(bm.M(12.0f)));
                                }
                                String M04 = wi6.M0(2131751919, null);
                                ykc ykcVar4 = new ykc(39);
                                ykcVar4.d = xw7.n1;
                                ykcVar4.m = M04;
                                ykcVar4.A = 0;
                                ykcVar4.N(eh3Var.g2);
                                arrayList.add(ykcVar4);
                                TL_communities.ParticipantJoinedChats participantJoinedChats = eh3Var.i2;
                                arrayList.add(ykc.D(xw7.o1, bm.H2(bm.R2(wi6.G(participantJoinedChats != null ? participantJoinedChats.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new yg3(eh3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (eh3Var.h2 == 0) {
                    }
                }
                break;
            default:
                TL_communities.ParticipantJoinedChats participantJoinedChats2 = (TL_communities.ParticipantJoinedChats) obj;
                if (participantJoinedChats2 != null) {
                    eh3Var.i2 = participantJoinedChats2;
                    eh3Var.O1.O(true);
                    break;
                }
                break;
        }
    }
}
