// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf3 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg3 b;

    public /* synthetic */ zf3(gg3 gg3Var, byte b) {
        this.a = b;
        this.b = gg3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0410  */
    @Override // rjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        gg3 gg3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                kgf kgfVar = (kgf) obj2;
                fg3 fg3Var = gg3Var.d2;
                fg3 fg3Var2 = gg3Var.f2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = gg3Var.q2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = gg3Var.p2;
                if (gg3Var.V1 != null) {
                    arrayList.add(aff.F(pm.M(12.0f)));
                    arrayList.add(aff.v(rf6.M0(2131751516, null)));
                    gg3Var.V0(arrayList, gg3Var.c2);
                    if (gg3Var.t2) {
                        fg3Var.i();
                        int i = (gg3Var.w2 ? 1 : 0) + (gg3Var.x2 ? 1 : 0);
                        String str = fg3Var.b;
                        Locale locale = Locale.US;
                        aff B = aff.B(i + "/2", str, 100);
                        B.N(i == 2);
                        B.f = gg3Var.v2;
                        B.E = new sc1((Object) gg3Var, (Object) kgfVar, (byte) 29);
                        arrayList.add(B);
                        if (!gg3Var.v2) {
                            aff A = aff.A(101, rf6.M0(2131745587, null));
                            A.N(gg3Var.w2);
                            A.i = 1;
                            arrayList.add(A);
                            aff A2 = aff.A(ws7.m1, rf6.M0(2131745586, null));
                            A2.N(gg3Var.x2);
                            A2.i = 1;
                            arrayList.add(A2);
                        }
                    } else {
                        gg3Var.V0(arrayList, fg3Var);
                        gg3Var.V0(arrayList, gg3Var.e2);
                    }
                    gg3Var.V0(arrayList, fg3Var2);
                    if (!gg3Var.b2 && fg3Var2.e()) {
                        if (gg3Var.a2) {
                            arrayList.add(aff.E(null));
                            if (fg3Var2.d()) {
                                String G = rf6.G(fg3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                aff affVar = new aff(42);
                                affVar.d = 0;
                                affVar.p = G;
                                arrayList.add(affVar);
                            } else {
                                String M0 = rf6.M0(2131743136, null);
                                aff affVar2 = new aff(42);
                                affVar2.d = 0;
                                affVar2.p = M0;
                                arrayList.add(affVar2);
                            }
                            aff H = aff.H(0, rf6.M0(2131743104, null));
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
                            String M02 = rf6.M0(2131743103, null);
                            Locale locale2 = Locale.US;
                            aff o = aff.o(1, M02, i2 + "/10");
                            o.N(i2 > 0);
                            o.u = gg3Var.U0();
                            o.f = gg3Var.s2;
                            o.E = new ag((Object) gg3Var, i2, (Object) kgfVar, (byte) 6);
                            arrayList.add(o);
                            if (!gg3Var.s2) {
                                aff A3 = aff.A(6, rf6.M0(2131745130, null));
                                A3.N((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                A3.u = tL_chatBannedRights2.send_photos;
                                A3.i = 1;
                                arrayList.add(A3);
                                aff A4 = aff.A(7, rf6.M0(2131745127, null));
                                A4.N((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                A4.u = tL_chatBannedRights2.send_videos;
                                A4.i = 1;
                                arrayList.add(A4);
                                aff A5 = aff.A(8, rf6.M0(2131745132, null));
                                A5.N((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                A5.u = tL_chatBannedRights2.send_docs;
                                A5.i = 1;
                                arrayList.add(A5);
                                aff A6 = aff.A(9, rf6.M0(2131745131, null));
                                A6.N((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                A6.u = tL_chatBannedRights2.send_audios;
                                A6.i = 1;
                                arrayList.add(A6);
                                aff A7 = aff.A(10, rf6.M0(2131745126, null));
                                A7.N((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                A7.u = tL_chatBannedRights2.send_voices;
                                A7.i = 1;
                                arrayList.add(A7);
                                aff A8 = aff.A(11, rf6.M0(2131745129, null));
                                A8.N((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                A8.u = tL_chatBannedRights2.send_roundvideos;
                                A8.i = 1;
                                arrayList.add(A8);
                                aff A9 = aff.A(12, rf6.M0(2131745128, null));
                                A9.N((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                A9.u = tL_chatBannedRights2.send_stickers;
                                A9.i = 1;
                                arrayList.add(A9);
                                aff A10 = aff.A(13, rf6.M0(2131745125, null));
                                A10.N((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                A10.u = tL_chatBannedRights2.send_polls;
                                A10.i = 1;
                                arrayList.add(A10);
                                aff A11 = aff.A(14, rf6.M0(2131743125, null));
                                A11.N((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                A11.u = tL_chatBannedRights2.embed_links;
                                A11.i = 1;
                                arrayList.add(A11);
                                aff A12 = aff.A(15, rf6.M0(2131743100, null));
                                A12.N((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                A12.u = tL_chatBannedRights2.send_reactions;
                                A12.i = 1;
                                arrayList.add(A12);
                            }
                            aff H2 = aff.H(2, rf6.M0(2131743124, null));
                            H2.N((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            H2.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(H2);
                            aff H3 = aff.H(3, rf6.M0(2131743105, null));
                            H3.N((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            H3.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(H3);
                            aff H4 = aff.H(4, rf6.M0(2131743129, null));
                            H4.N((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            H4.u = tL_chatBannedRights2.change_info;
                            arrayList.add(H4);
                            if (gg3Var.U1) {
                                aff H5 = aff.H(5, rf6.M0(2131751623, null));
                                H5.N((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                H5.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(H5);
                            }
                        }
                        if (gg3Var.i2) {
                            boolean d = fg3Var2.d();
                            boolean z = gg3Var.a2;
                            String M03 = rf6.M0(!d ? z ? 2131751402 : 2131751400 : z ? 2131751401 : 2131751399, null);
                            aff affVar3 = new aff(38);
                            affVar3.d = 1;
                            affVar3.p = M03;
                            affVar3.f = !gg3Var.a2;
                            affVar3.r = true;
                            arrayList.add(affVar3);
                            objArr = false;
                            if (gg3Var.k2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(aff.F(pm.M(12.0f)));
                                }
                                String M04 = rf6.M0(2131751886, null);
                                aff affVar4 = new aff(39);
                                affVar4.d = ws7.n1;
                                affVar4.m = M04;
                                affVar4.A = 0;
                                affVar4.N(gg3Var.j2);
                                arrayList.add(affVar4);
                                whd whdVar = gg3Var.l2;
                                arrayList.add(aff.D(ws7.o1, pm.I2(pm.S2(rf6.G(whdVar != null ? whdVar.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new ag3(gg3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (gg3Var.k2 == 0) {
                    }
                }
                break;
            default:
                whd whdVar2 = (whd) obj;
                if (whdVar2 != null) {
                    gg3Var.l2 = whdVar2;
                    gg3Var.R1.O(true);
                    break;
                }
                break;
        }
    }
}
