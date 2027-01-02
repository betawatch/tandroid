// default package

import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class we3 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df3 b;

    public /* synthetic */ we3(df3 df3Var, byte b) {
        this.a = b;
        this.b = df3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0410  */
    @Override // qjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        df3 df3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jgf jgfVar = (jgf) obj2;
                cf3 cf3Var = df3Var.d2;
                cf3 cf3Var2 = df3Var.f2;
                mlb mlbVar = df3Var.q2;
                mlb mlbVar2 = df3Var.p2;
                if (df3Var.V1 != null) {
                    arrayList.add(zef.F(pm.M(12.0f)));
                    arrayList.add(zef.v(md6.M0(2131751516, null)));
                    df3Var.V0(arrayList, df3Var.c2);
                    if (df3Var.t2) {
                        cf3Var.i();
                        int i = (df3Var.w2 ? 1 : 0) + (df3Var.x2 ? 1 : 0);
                        String str = cf3Var.b;
                        Locale locale = Locale.US;
                        zef B = zef.B(i + "/2", str, 100);
                        B.N(i == 2);
                        B.f = df3Var.v2;
                        B.E = new mc1((Object) df3Var, (Object) jgfVar, (byte) 29);
                        arrayList.add(B);
                        if (!df3Var.v2) {
                            zef A = zef.A(101, md6.M0(2131745587, null));
                            A.N(df3Var.w2);
                            A.i = 1;
                            arrayList.add(A);
                            zef A2 = zef.A(jq7.m1, md6.M0(2131745586, null));
                            A2.N(df3Var.x2);
                            A2.i = 1;
                            arrayList.add(A2);
                        }
                    } else {
                        df3Var.V0(arrayList, cf3Var);
                        df3Var.V0(arrayList, df3Var.e2);
                    }
                    df3Var.V0(arrayList, cf3Var2);
                    if (!df3Var.b2 && cf3Var2.e()) {
                        if (df3Var.a2) {
                            arrayList.add(zef.E(null));
                            if (cf3Var2.d()) {
                                String G = md6.G(cf3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                zef zefVar = new zef(42);
                                zefVar.d = 0;
                                zefVar.p = G;
                                arrayList.add(zefVar);
                            } else {
                                String M0 = md6.M0(2131743074, null);
                                zef zefVar2 = new zef(42);
                                zefVar2.d = 0;
                                zefVar2.p = M0;
                                arrayList.add(zefVar2);
                            }
                            zef H = zef.H(0, md6.M0(2131743042, null));
                            H.N((mlbVar.send_plain || mlbVar2.send_plain) ? false : true);
                            H.u = mlbVar2.send_plain;
                            arrayList.add(H);
                            int i2 = (mlbVar.send_photos || mlbVar2.send_photos) ? 0 : 1;
                            if (!mlbVar.send_videos && !mlbVar2.send_videos) {
                                i2++;
                            }
                            if (!mlbVar.send_stickers && !mlbVar2.send_stickers) {
                                i2++;
                            }
                            if (!mlbVar.send_audios && !mlbVar2.send_audios) {
                                i2++;
                            }
                            if (!mlbVar.send_docs && !mlbVar2.send_docs) {
                                i2++;
                            }
                            if (!mlbVar.send_voices && !mlbVar2.send_voices) {
                                i2++;
                            }
                            if (!mlbVar.send_roundvideos && !mlbVar2.send_roundvideos) {
                                i2++;
                            }
                            if (!mlbVar.embed_links && !mlbVar2.embed_links && !mlbVar.send_plain && !mlbVar2.send_plain) {
                                i2++;
                            }
                            if (!mlbVar.send_polls && !mlbVar2.send_polls) {
                                i2++;
                            }
                            if (!mlbVar.send_reactions && !mlbVar2.send_reactions) {
                                i2++;
                            }
                            String M02 = md6.M0(2131743041, null);
                            Locale locale2 = Locale.US;
                            zef o = zef.o(1, M02, i2 + "/10");
                            o.N(i2 > 0);
                            o.u = df3Var.U0();
                            o.f = df3Var.s2;
                            o.E = new ag((Object) df3Var, i2, (Object) jgfVar, (byte) 6);
                            arrayList.add(o);
                            if (!df3Var.s2) {
                                zef A3 = zef.A(6, md6.M0(2131745130, null));
                                A3.N((mlbVar.send_photos || mlbVar2.send_photos) ? false : true);
                                A3.u = mlbVar2.send_photos;
                                A3.i = 1;
                                arrayList.add(A3);
                                zef A4 = zef.A(7, md6.M0(2131745127, null));
                                A4.N((mlbVar.send_videos || mlbVar2.send_videos) ? false : true);
                                A4.u = mlbVar2.send_videos;
                                A4.i = 1;
                                arrayList.add(A4);
                                zef A5 = zef.A(8, md6.M0(2131745132, null));
                                A5.N((mlbVar.send_docs || mlbVar2.send_docs) ? false : true);
                                A5.u = mlbVar2.send_docs;
                                A5.i = 1;
                                arrayList.add(A5);
                                zef A6 = zef.A(9, md6.M0(2131745131, null));
                                A6.N((mlbVar.send_audios || mlbVar2.send_audios) ? false : true);
                                A6.u = mlbVar2.send_audios;
                                A6.i = 1;
                                arrayList.add(A6);
                                zef A7 = zef.A(10, md6.M0(2131745126, null));
                                A7.N((mlbVar.send_voices || mlbVar2.send_voices) ? false : true);
                                A7.u = mlbVar2.send_voices;
                                A7.i = 1;
                                arrayList.add(A7);
                                zef A8 = zef.A(11, md6.M0(2131745129, null));
                                A8.N((mlbVar.send_roundvideos || mlbVar2.send_roundvideos) ? false : true);
                                A8.u = mlbVar2.send_roundvideos;
                                A8.i = 1;
                                arrayList.add(A8);
                                zef A9 = zef.A(12, md6.M0(2131745128, null));
                                A9.N((mlbVar.send_stickers || mlbVar2.send_stickers) ? false : true);
                                A9.u = mlbVar2.send_stickers;
                                A9.i = 1;
                                arrayList.add(A9);
                                zef A10 = zef.A(13, md6.M0(2131745125, null));
                                A10.N((mlbVar.send_polls || mlbVar2.send_polls) ? false : true);
                                A10.u = mlbVar2.send_polls;
                                A10.i = 1;
                                arrayList.add(A10);
                                zef A11 = zef.A(14, md6.M0(2131743063, null));
                                A11.N((mlbVar.embed_links || mlbVar2.embed_links || mlbVar.send_plain || mlbVar2.send_plain) ? false : true);
                                A11.u = mlbVar2.embed_links;
                                A11.i = 1;
                                arrayList.add(A11);
                                zef A12 = zef.A(15, md6.M0(2131743038, null));
                                A12.N((mlbVar.send_reactions || mlbVar2.send_reactions) ? false : true);
                                A12.u = mlbVar2.send_reactions;
                                A12.i = 1;
                                arrayList.add(A12);
                            }
                            zef H2 = zef.H(2, md6.M0(2131743062, null));
                            H2.N((mlbVar.invite_users || mlbVar2.invite_users) ? false : true);
                            H2.u = mlbVar2.invite_users;
                            arrayList.add(H2);
                            zef H3 = zef.H(3, md6.M0(2131743043, null));
                            H3.N((mlbVar.pin_messages || mlbVar2.pin_messages) ? false : true);
                            H3.u = mlbVar2.pin_messages;
                            arrayList.add(H3);
                            zef H4 = zef.H(4, md6.M0(2131743067, null));
                            H4.N((mlbVar.change_info || mlbVar2.change_info) ? false : true);
                            H4.u = mlbVar2.change_info;
                            arrayList.add(H4);
                            if (df3Var.U1) {
                                zef H5 = zef.H(5, md6.M0(2131751623, null));
                                H5.N((mlbVar.manage_topics || mlbVar2.manage_topics) ? false : true);
                                H5.u = mlbVar2.manage_topics;
                                arrayList.add(H5);
                            }
                        }
                        if (df3Var.i2) {
                            boolean d = cf3Var2.d();
                            boolean z = df3Var.a2;
                            String M03 = md6.M0(!d ? z ? 2131751402 : 2131751400 : z ? 2131751401 : 2131751399, null);
                            zef zefVar3 = new zef(38);
                            zefVar3.d = 1;
                            zefVar3.p = M03;
                            zefVar3.f = !df3Var.a2;
                            zefVar3.r = true;
                            arrayList.add(zefVar3);
                            objArr = false;
                            if (df3Var.k2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(zef.F(pm.M(12.0f)));
                                }
                                String M04 = md6.M0(2131751886, null);
                                zef zefVar4 = new zef(39);
                                zefVar4.d = jq7.n1;
                                zefVar4.m = M04;
                                zefVar4.A = 0;
                                zefVar4.N(df3Var.j2);
                                arrayList.add(zefVar4);
                                aid aidVar = df3Var.l2;
                                arrayList.add(zef.D(jq7.o1, pm.I2(pm.S2(md6.G(aidVar != null ? aidVar.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new xe3(df3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (df3Var.k2 == 0) {
                    }
                }
                break;
            default:
                aid aidVar2 = (aid) obj;
                if (aidVar2 != null) {
                    df3Var.l2 = aidVar2;
                    df3Var.R1.O(true);
                    break;
                }
                break;
        }
    }
}
