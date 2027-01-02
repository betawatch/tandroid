// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ye3 implements akf, p79, bg7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df3 b;

    public /* synthetic */ ye3(df3 df3Var, byte b) {
        this.a = b;
        this.b = df3Var;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x018a  */
    @Override // akf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, TLObject tLObject) {
        long j;
        mlb mlbVar;
        byte b = this.a;
        df3 df3Var = this.b;
        switch (b) {
            case 0:
                jlb jlbVar = df3Var.S1;
                if (df3Var.w2) {
                    if (tLObject instanceof w8d) {
                        rd7.w1(df3Var.a).j0(jlbVar, (w8d) tLObject, null, 0);
                    } else if (tLObject instanceof jlb) {
                        rd7.w1(df3Var.a).j0(jlbVar, null, (jlb) tLObject, 0);
                    }
                }
                if (df3Var.x2) {
                    if (!(tLObject instanceof w8d)) {
                        if (tLObject instanceof jlb) {
                            rd7.w1(df3Var.a).i0(jlbVar, null, (jlb) tLObject);
                            break;
                        }
                    } else {
                        rd7.w1(df3Var.a).i0(jlbVar, (w8d) tLObject, null);
                        break;
                    }
                }
                break;
            case 1:
                jlb jlbVar2 = df3Var.S1;
                if (!(tLObject instanceof w8d)) {
                    if (tLObject instanceof jlb) {
                        rd7.w1(df3Var.a).j0(jlbVar2, null, (jlb) tLObject, 0);
                        break;
                    }
                } else {
                    rd7.w1(df3Var.a).j0(jlbVar2, (w8d) tLObject, null, 0);
                    break;
                }
                break;
            case 2:
                jlb jlbVar3 = df3Var.S1;
                if (!(tLObject instanceof w8d)) {
                    if (tLObject instanceof jlb) {
                        rd7.w1(df3Var.a).i0(jlbVar3, null, (jlb) tLObject);
                        break;
                    }
                } else {
                    rd7.w1(df3Var.a).i0(jlbVar3, (w8d) tLObject, null);
                    break;
                }
                break;
            default:
                jlb jlbVar4 = df3Var.S1;
                long j2 = jlbVar4.id;
                if (lc2.p0(jlbVar4) && lc2.A(df3Var.a, jlbVar4, 24)) {
                    long j3 = jlbVar4.linked_monoforum_id;
                    if (j3 != 0) {
                        j = j3;
                        if (!df3Var.a2) {
                            mlb mlbVar2 = df3Var.q2;
                            mlb mlbVar3 = (mlb) df3Var.r2.get(i);
                            if (mlbVar2 == null) {
                                mlbVar = mlbVar3;
                            } else if (mlbVar3 == null) {
                                mlbVar = mlbVar2;
                            } else {
                                mlb mlbVar4 = new mlb();
                                mlbVar4.view_messages = mlbVar2.view_messages || mlbVar3.view_messages;
                                mlbVar4.send_messages = mlbVar2.send_messages || mlbVar3.send_messages;
                                mlbVar4.send_media = mlbVar2.send_media || mlbVar3.send_media;
                                mlbVar4.send_stickers = mlbVar2.send_stickers || mlbVar3.send_stickers;
                                mlbVar4.send_gifs = mlbVar2.send_gifs || mlbVar3.send_gifs;
                                mlbVar4.send_games = mlbVar2.send_games || mlbVar3.send_games;
                                mlbVar4.send_inline = mlbVar2.send_inline || mlbVar3.send_inline;
                                mlbVar4.embed_links = mlbVar2.embed_links || mlbVar3.embed_links;
                                mlbVar4.send_polls = mlbVar2.send_polls || mlbVar3.send_polls;
                                mlbVar4.send_reactions = mlbVar2.send_reactions || mlbVar3.send_reactions;
                                mlbVar4.change_info = mlbVar2.change_info || mlbVar3.change_info;
                                mlbVar4.invite_users = mlbVar2.invite_users || mlbVar3.invite_users;
                                mlbVar4.pin_messages = mlbVar2.pin_messages || mlbVar3.pin_messages;
                                mlbVar4.manage_topics = mlbVar2.manage_topics || mlbVar3.manage_topics;
                                mlbVar4.send_photos = mlbVar2.send_photos || mlbVar3.send_photos;
                                mlbVar4.send_videos = mlbVar2.send_videos || mlbVar3.send_videos;
                                mlbVar4.send_roundvideos = mlbVar2.send_roundvideos || mlbVar3.send_roundvideos;
                                mlbVar4.send_audios = mlbVar2.send_audios || mlbVar3.send_audios;
                                mlbVar4.send_voices = mlbVar2.send_voices || mlbVar3.send_voices;
                                mlbVar4.send_docs = mlbVar2.send_docs || mlbVar3.send_docs;
                                mlbVar4.send_plain = mlbVar2.send_plain || mlbVar3.send_plain;
                                mlbVar = mlbVar4;
                            }
                            if (!(tLObject instanceof w8d)) {
                                if (tLObject instanceof jlb) {
                                    rd7.w1(df3Var.a).f5(j, null, (jlb) tLObject, mlbVar, false, df3Var.q1, null);
                                    break;
                                }
                            } else {
                                rd7.w1(df3Var.a).f5(j, (w8d) tLObject, null, mlbVar, false, df3Var.q1, null);
                                break;
                            }
                        } else if (!(tLObject instanceof w8d)) {
                            if (tLObject instanceof jlb) {
                                rd7.w1(df3Var.a).f0(j, null, (jlb) tLObject, false, false);
                                break;
                            }
                        } else {
                            rd7.w1(df3Var.a).f0(j, (w8d) tLObject, null, false, false);
                            break;
                        }
                    }
                }
                j = j2;
                if (!df3Var.a2) {
                }
                break;
        }
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        boolean z;
        df3 df3Var = this.b;
        zef G = df3Var.R1.G(i - 1);
        if (G != null) {
            cf3 cf3Var = df3Var.e2;
            cf3 cf3Var2 = df3Var.d2;
            cf3 cf3Var3 = df3Var.c2;
            cf3 cf3Var4 = df3Var.f2;
            mlb mlbVar = df3Var.q2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !df3Var.j2;
                df3Var.j2 = z2;
                ((zre) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    cf3Var3.g(i5);
                    return;
                }
                if (i4 == 1) {
                    cf3Var2.g(i5);
                    df3Var.X0();
                    return;
                } else if (i2 == 3) {
                    cf3Var.g(i5);
                    df3Var.X0();
                    return;
                } else {
                    if (i4 == 2) {
                        cf3Var4.g(i5);
                        return;
                    }
                    return;
                }
            }
            if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(df3Var.getContext());
                        String M0 = md6.M0(2131743070, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = md6.M0(2131743069, null);
                        alertDialog$Builder.j(md6.M0(2131747363, null), null);
                        bfVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        mlbVar.invite_users = !mlbVar.invite_users;
                        df3Var.Y0();
                    } else if (i2 == 3) {
                        mlbVar.pin_messages = !mlbVar.pin_messages;
                        df3Var.Y0();
                    } else if (i2 == 4) {
                        mlbVar.change_info = !mlbVar.change_info;
                        df3Var.Y0();
                    } else if (i2 == 5) {
                        mlbVar.manage_topics = !mlbVar.manage_topics;
                        df3Var.Y0();
                    } else if (i2 == 0) {
                        mlbVar.send_plain = !mlbVar.send_plain;
                        df3Var.Y0();
                    }
                    df3Var.R1.O(true);
                    return;
                }
                if (i3 == 40) {
                    df3Var.s2 = !df3Var.s2;
                    df3Var.O0();
                    df3Var.R1.O(true);
                    df3Var.z0();
                    return;
                }
                if (i2 == 100) {
                    df3Var.v2 = false;
                    boolean z3 = !df3Var.w2;
                    df3Var.w2 = z3;
                    df3Var.x2 = z3;
                    df3Var.O0();
                    df3Var.R1.O(true);
                    df3Var.z0();
                    df3Var.X0();
                    return;
                }
                if (i3 == 38) {
                    boolean z4 = df3Var.a2;
                    df3Var.a2 = !z4;
                    boolean[] zArr = !z4 ? df3Var.h2 : df3Var.g2;
                    if (cf3Var4.g != 0) {
                        cf3Var4.e = zArr;
                        cf3Var4.h();
                        cf3Var4.i();
                    }
                    df3Var.R1.O(true);
                    df3Var.Y0();
                    return;
                }
                return;
            }
            if (i2 == 0) {
                cf3Var3.f();
                return;
            }
            if (i2 == 1) {
                cf3Var2.f();
                df3Var.X0();
                return;
            }
            if (i2 == 3) {
                cf3Var.f();
                df3Var.X0();
                return;
            }
            if (i2 == 2) {
                cf3Var4.f();
                return;
            }
            if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(df3Var.getContext());
                    String M02 = md6.M0(2131743070, null);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.V = M02;
                    bfVar2.X = md6.M0(2131743069, null);
                    alertDialog$Builder2.j(md6.M0(2131747363, null), null);
                    bfVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    mlbVar.send_photos = !mlbVar.send_photos;
                    df3Var.Y0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        mlbVar.send_videos = !mlbVar.send_videos;
                        df3Var.Y0();
                    } else if (i2 == 9) {
                        mlbVar.send_audios = !mlbVar.send_audios;
                        df3Var.Y0();
                    } else if (i2 == 8) {
                        mlbVar.send_docs = !mlbVar.send_docs;
                        df3Var.Y0();
                    } else if (i2 == 11) {
                        mlbVar.send_roundvideos = !mlbVar.send_roundvideos;
                        df3Var.Y0();
                    } else if (i2 == 10) {
                        mlbVar.send_voices = !mlbVar.send_voices;
                        df3Var.Y0();
                    } else if (i2 == 15) {
                        mlbVar.send_reactions = !mlbVar.send_reactions;
                        df3Var.Y0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !mlbVar.send_stickers;
                            mlbVar.send_inline = z5;
                            mlbVar.send_gifs = z5;
                            mlbVar.send_games = z5;
                            mlbVar.send_stickers = z5;
                            df3Var.Y0();
                        } else if (i2 == 14) {
                            if (mlbVar.send_plain || df3Var.p2.send_plain) {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= df3Var.R1.H.size()) {
                                        break;
                                    }
                                    zef G2 = df3Var.R1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        z89 N = df3Var.m1.N(i6 + 1);
                                        if (N != null) {
                                            View view2 = N.a;
                                            float f3 = -df3Var.z2;
                                            df3Var.z2 = f3;
                                            pm.F3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                yx0.H.a();
                                return;
                            }
                            mlbVar.embed_links = !mlbVar.embed_links;
                            df3Var.Y0();
                        } else if (i2 == 13) {
                            z = true;
                            mlbVar.send_polls = !mlbVar.send_polls;
                            df3Var.Y0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                df3Var.w2 = !df3Var.w2;
                                df3Var.X0();
                            } else if (i2 == 102) {
                                df3Var.x2 = !df3Var.x2;
                                df3Var.T0();
                            }
                        }
                        z = true;
                    }
                }
                df3Var.R1.O(z);
            }
        }
    }

    @Override // bg7
    public final void run(long j) {
        byte b = this.a;
        df3 df3Var = this.b;
        switch (b) {
            case 5:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(ku1.ra(j));
                }
                df3Var.dismiss();
                break;
            default:
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.presentFragment(ku1.ra(j));
                }
                df3Var.dismiss();
                break;
        }
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}
