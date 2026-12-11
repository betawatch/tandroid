// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vh2 extends xe9 {
    public final Context c;
    public final /* synthetic */ zh2 d;

    public vh2(zh2 zh2Var, Context context) {
        this.d = zh2Var;
        this.c = context;
    }

    @Override // df9
    public final void A(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof ip6) {
            ((ip6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.L0) goto L33;
     */
    @Override // xe9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        if (i != 16) {
            zh2 zh2Var = this.d;
            if (i == 7 || i == 14) {
                return ve2.w(2, zh2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((ip6) zf9Var.a).getCurrentObject();
                if (zh2Var.O != 1 && (currentObject instanceof TLRPC.User) && ((TLRPC.User) currentObject).self) {
                    return false;
                }
            } else {
                int b = zf9Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == zh2Var.x0) {
                            return ve2.y(13, zh2Var.n);
                        }
                        if (b == zh2Var.J0) {
                            return ve2.y(2, zh2Var.n);
                        }
                    }
                    if (i != 13) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final TLObject E(int i) {
        zh2 zh2Var = this.d;
        int i2 = zh2Var.E0;
        if (i >= i2 && i < zh2Var.F0) {
            return (TLObject) zh2Var.F.get(i - i2);
        }
        int i3 = zh2Var.U0;
        if (i >= i3 && i < zh2Var.V0) {
            return (TLObject) zh2Var.H.get(i - i3);
        }
        int i4 = zh2Var.X0;
        if (i < i4 || i >= zh2Var.Y0) {
            return null;
        }
        return (TLObject) zh2Var.G.get(i - i4);
    }

    @Override // df9
    public final int b() {
        return this.d.d1;
    }

    @Override // df9
    public final int d(int i) {
        zh2 zh2Var = this.d;
        if (i == zh2Var.z0 || i == zh2Var.A0 || i == zh2Var.v0 || i == zh2Var.t0) {
            return 2;
        }
        if (i >= zh2Var.E0 && i < zh2Var.F0) {
            return 0;
        }
        if (i >= zh2Var.X0 && i < zh2Var.Y0) {
            return 0;
        }
        if (i >= zh2Var.U0 && i < zh2Var.V0) {
            return 0;
        }
        if (i == zh2Var.C0 || i == zh2Var.G0 || i == zh2Var.H0) {
            return 3;
        }
        if (i == zh2Var.D0 || i == zh2Var.S || i == zh2Var.N0 || i == zh2Var.s0 || i == zh2Var.p0) {
            return 5;
        }
        if (i == zh2Var.b1 || i == zh2Var.P0 || i == zh2Var.R0 || i == zh2Var.u0 || i == zh2Var.y0 || i == zh2Var.K0 || i == zh2Var.M0 || i == zh2Var.j1 || i == zh2Var.o0 || i == zh2Var.r0) {
            return 1;
        }
        if (i == zh2Var.c1) {
            return 4;
        }
        if (i == zh2Var.B0) {
            return 6;
        }
        if (i == zh2Var.g0 || i == zh2Var.h0 || i == zh2Var.m0 || i == zh2Var.i0 || i == zh2Var.j0 || i == zh2Var.T || i == zh2Var.e0 || i == zh2Var.f0 || i == zh2Var.l0 || i == zh2Var.Q0) {
            return 7;
        }
        if (i == zh2Var.Z0 || i == zh2Var.T0 || i == zh2Var.W0 || i == zh2Var.g1) {
            return 8;
        }
        if (i == zh2Var.O0) {
            return 9;
        }
        if (i == zh2Var.a1) {
            return 10;
        }
        if (i == zh2Var.f1) {
            return 11;
        }
        if (i == zh2Var.x0 || i == zh2Var.J0 || i == zh2Var.L0) {
            return 12;
        }
        if (zh2Var.r0(i)) {
            return 13;
        }
        if (i == zh2Var.U) {
            return 14;
        }
        if (i == zh2Var.S0) {
            return 15;
        }
        if (i == zh2Var.h1 || i == zh2Var.i1 || i == zh2Var.n0) {
            return 16;
        }
        return i == zh2Var.q0 ? 17 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:472:0x0867, code lost:
    
        if (r3.n.megagroup == false) goto L474;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x0880, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:695:0x087e, code lost:
    
        if (r3.n.megagroup == false) goto L474;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:651:0x0bd4  */
    /* JADX WARN: Removed duplicated region for block: B:654:0x0bd6  */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        int i2;
        Object[] objArr;
        long j;
        boolean z;
        long j2;
        int i3;
        boolean z2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        boolean z3;
        long j3;
        long j4;
        boolean z4;
        int i4;
        Object[] objArr2;
        TLObject M0;
        boolean z5;
        CharSequence charSequence;
        TLRPC.User X1;
        CharSequence M02;
        boolean z6;
        CharSequence charSequence2;
        CharSequence charSequence3;
        TLRPC.User X12;
        int i5;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        zh2 zh2Var = this.d;
        int i6 = zf9Var.f;
        View view = zf9Var.a;
        byte b = 5;
        CharSequence charSequence4 = "";
        int i7 = R.drawable.permission_locked;
        r13 = true;
        r13 = true;
        boolean z7 = true;
        switch (i6) {
            case 0:
                ip6 ip6Var = (ip6) view;
                ip6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < zh2Var.E0 || i >= (i2 = zh2Var.F0)) {
                    if (i >= zh2Var.U0 && i < (i2 = zh2Var.V0)) {
                        if (ve2.T(zh2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = zh2Var.Y0;
                    }
                    objArr = false;
                } else {
                    if (ve2.T(zh2Var.n)) {
                        break;
                    }
                    objArr = false;
                }
                if (E instanceof TLRPC.User) {
                    long j5 = ((TLRPC.User) E).id;
                    z = false;
                    z2 = false;
                    i3 = 0;
                    z3 = false;
                    j = 0;
                    j2 = 0;
                    tL_chatBannedRights = null;
                    j3 = j5;
                    j4 = 0;
                } else if (E instanceof TLRPC.ChannelParticipant) {
                    TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
                    long C1 = ca7.C1(channelParticipant.peer);
                    j = 0;
                    long j6 = channelParticipant.kicked_by;
                    j4 = channelParticipant.promoted_by;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights3 = channelParticipant.banned_rights;
                    int i8 = channelParticipant.date;
                    boolean z8 = channelParticipant instanceof TLRPC.TL_channelParticipantBanned;
                    boolean z9 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                    z = channelParticipant instanceof TLRPC.TL_channelParticipantAdmin;
                    tL_chatBannedRights = tL_chatBannedRights3;
                    z2 = z9;
                    j3 = C1;
                    j2 = j6;
                    i3 = i8;
                    z3 = z8;
                } else {
                    j = 0;
                    if (E instanceof TLRPC.ChatParticipant) {
                        TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) E;
                        long j7 = chatParticipant.user_id;
                        int i9 = chatParticipant.date;
                        boolean z10 = chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                        z = chatParticipant instanceof TLRPC.TL_chatParticipantAdmin;
                        j2 = 0;
                        i3 = i9;
                        z2 = z10;
                        tL_chatBannedRights = null;
                        z3 = false;
                        j3 = j7;
                        j4 = 0;
                    }
                }
                if (j3 > j) {
                    z4 = z;
                    M0 = zh2Var.getMessagesController().X1(Long.valueOf(j3));
                    i4 = i2;
                    objArr2 = objArr;
                } else {
                    z4 = z;
                    i4 = i2;
                    objArr2 = objArr;
                    M0 = zh2Var.getMessagesController().M0(Long.valueOf(-j3));
                }
                if (M0 != null) {
                    int i10 = zh2Var.O;
                    if (i10 != 3) {
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    ip6Var.c(M0, null, (!objArr2 == true || i3 == 0) ? null : jh6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z4 || (X1 = zh2Var.getMessagesController().X1(Long.valueOf(j4))) == null) {
                                        z5 = false;
                                        charSequence = null;
                                    } else if (X1.id == j3) {
                                        M02 = jh6.M0(2131752487, null);
                                    } else {
                                        z5 = false;
                                        charSequence = jh6.a0(null, null, 2131751267, rjc.r(X1));
                                    }
                                    ip6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                                    break;
                                } else {
                                    M02 = jh6.M0(2131752391, null);
                                }
                                charSequence = M02;
                                z5 = false;
                                ip6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                            }
                        } else {
                            if (!z3 || (X12 = zh2Var.getMessagesController().X1(Long.valueOf(j2))) == null) {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = null;
                            } else {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = jh6.a0(null, null, 2131743306, rjc.r(X12));
                            }
                            ip6Var.c(M0, charSequence2, charSequence3, i != i4 + (-1) ? z6 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights != null) {
                            StringBuilder sb = new StringBuilder();
                            boolean z11 = tL_chatBannedRights.view_messages;
                            if (z11 && zh2Var.E.view_messages != z11) {
                                sb.append(jh6.M0(2131743279, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && zh2Var.E.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(jh6.M0(2131743269, "UserRestrictionsNoSendText"));
                            }
                            boolean z12 = tL_chatBannedRights.send_media;
                            if (!z12 || zh2Var.E.send_media == z12) {
                                boolean z13 = tL_chatBannedRights.send_photos;
                                if (z13 && zh2Var.E.send_photos != z13) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(jh6.M0(2131743274, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_videos;
                                if (z14 && zh2Var.E.send_videos != z14) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(jh6.M0(2131743268, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z15 = tL_chatBannedRights.send_audios;
                                if (z15 && zh2Var.E.send_audios != z15) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(jh6.M0(2131743275, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z16 = tL_chatBannedRights.send_docs;
                                if (z16 && zh2Var.E.send_docs != z16) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(jh6.M0(2131743277, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z17 = tL_chatBannedRights.send_voices;
                                if (z17 && zh2Var.E.send_voices != z17) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(jh6.M0(2131743267, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z18 = tL_chatBannedRights.send_roundvideos;
                                if (z18 && zh2Var.E.send_roundvideos != z18) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(jh6.M0(2131743271, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(jh6.M0(2131743276, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z19 = tL_chatBannedRights.send_stickers;
                            if (z19 && zh2Var.E.send_stickers != z19) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(jh6.M0(2131743270, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z20 = tL_chatBannedRights.send_polls;
                            if (z20 && zh2Var.E.send_polls != z20) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(jh6.M0(2131743273, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z21 = tL_chatBannedRights.embed_links;
                            if (z21 && !tL_chatBannedRights.send_plain && zh2Var.E.embed_links != z21) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(jh6.M0(2131743282, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z22 = tL_chatBannedRights.invite_users;
                            if (z22 && zh2Var.E.invite_users != z22) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(jh6.M0(2131743281, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z23 = tL_chatBannedRights.pin_messages;
                            if (z23 && zh2Var.E.pin_messages != z23) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(jh6.M0(2131743280, null));
                            }
                            boolean z24 = tL_chatBannedRights.edit_rank;
                            if (z24 && zh2Var.E.edit_rank != z24) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(jh6.M0(2131743283, null));
                            }
                            boolean z25 = tL_chatBannedRights.send_reactions;
                            if (z25 && zh2Var.E.send_reactions != z25) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(jh6.M0(2131743272, null));
                            }
                            boolean z26 = tL_chatBannedRights.change_info;
                            if (z26 && zh2Var.E.change_info != z26) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(jh6.M0(2131743284, null));
                            }
                            if (sb.length() != 0) {
                                sb.replace(0, 1, sb.substring(0, 1).toUpperCase());
                                sb.append('.');
                            }
                            charSequence4 = sb.toString();
                        }
                        ip6Var.c(M0, null, charSequence4, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                rtb rtbVar = (rtb) view;
                if (i != zh2Var.y0) {
                    if (i != zh2Var.b1) {
                        if (i != zh2Var.P0) {
                            if (i != zh2Var.o0) {
                                if (i != zh2Var.r0) {
                                    if (i != zh2Var.K0) {
                                        if (i != zh2Var.M0) {
                                            if (i != zh2Var.u0) {
                                                if (i != zh2Var.R0) {
                                                    if (i == zh2Var.j1) {
                                                        rtbVar.setText(jh6.M0(zh2Var.v1 ? 2131752252 : 2131752256, null));
                                                        break;
                                                    }
                                                } else if (!zh2Var.r1) {
                                                    rtbVar.setText(jh6.M0(2131749138, null));
                                                    break;
                                                } else {
                                                    rtbVar.setText(jh6.M0(2131749137, null));
                                                    break;
                                                }
                                            } else {
                                                rtbVar.setText(jh6.M0(2131752857, null));
                                                break;
                                            }
                                        } else {
                                            rtbVar.setText(jh6.M0(2131752344, null));
                                            break;
                                        }
                                    } else {
                                        rtbVar.setText(jh6.M0(2131752370, null));
                                        break;
                                    }
                                } else {
                                    rtbVar.setText(jh6.a0(null, null, 2131749153, ec.K0(zh2Var.getMessagesController().n4.S1.f()), String.valueOf(((int) (zh2Var.getMessagesController().n4.C3.i * ((zh2Var.A1 * (zh2Var.getMessagesController().n4.S1.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                rtbVar.setText(jh6.M0(2131749155, null));
                                break;
                            }
                        } else {
                            int o0 = zh2.o0(zh2Var.p1);
                            if (zh2Var.r != null && o0 != 0) {
                                rtbVar.setText(jh6.a0(null, null, 2131744957, o0 < 60 ? jh6.G(o0, "Seconds", new Object[0]) : o0 < 3600 ? jh6.G(o0 / 60, "Minutes", new Object[0]) : jh6.G((o0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                rtbVar.setText(jh6.M0(2131744958, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = zh2Var.O;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!zh2Var.s || zh2Var.e1 != 0) {
                                        rtbVar.setText("");
                                        break;
                                    } else {
                                        rtbVar.setText(jh6.M0(2131752342, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (zh2Var.z0 == -1) {
                                rtbVar.setText("");
                                break;
                            } else if (!zh2Var.s) {
                                rtbVar.setText(jh6.M0(2131748372, "MegaAdminsInfo"));
                                break;
                            } else {
                                rtbVar.setText(jh6.M0(2131752484, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!zh2Var.s) {
                            if (!zh2Var.w) {
                                rtbVar.setText(jh6.M0(2131747898, null));
                                break;
                            } else {
                                rtbVar.setText(jh6.M0(2131747899, null));
                                break;
                            }
                        } else {
                            rtbVar.setText(jh6.M0(2131747900, null));
                            break;
                        }
                    }
                } else {
                    rtbVar.setText(jh6.M0(2131752431, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                fp6 fp6Var = (fp6) view;
                fp6Var.a(jwb.m6, jwb.G6);
                if (i != zh2Var.z0) {
                    if (i != zh2Var.v0) {
                        if (i != zh2Var.A0) {
                            if (i == zh2Var.t0) {
                                fp6Var.a(jwb.v6, jwb.u6);
                                fp6Var.b(R.drawable.msg_channel, 5, jh6.M0(2131752858, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            fp6Var.a(jwb.v6, jwb.u6);
                            if ((!zh2Var.Q || zh2Var.R) && zh2Var.Z0 == -1 && !zh2Var.F.isEmpty()) {
                                r12 = true;
                            }
                            fp6Var.b(R.drawable.msg_link2, 5, jh6.M0(2131752368, "ChannelInviteViaLink"), r12);
                            break;
                        }
                    } else {
                        fp6Var.b(R.drawable.msg_log, 5, jh6.M0(2131751038, null), zh2Var.x0 > zh2Var.v0);
                        break;
                    }
                } else {
                    int i12 = zh2Var.O;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    fp6Var.a(jwb.v6, jwb.u6);
                                    if (zh2Var.A0 != -1 || ((!zh2Var.Q || zh2Var.R) && zh2Var.Z0 == -1 && !zh2Var.F.isEmpty())) {
                                        r12 = true;
                                    }
                                    if (!zh2Var.s) {
                                        fp6Var.b(R.drawable.msg_contact_add, 5, jh6.M0(2131754394, null), r12);
                                        break;
                                    } else {
                                        fp6Var.b(R.drawable.msg_contact_add, 5, jh6.M0(2131754376, null), r12);
                                        break;
                                    }
                                }
                            } else {
                                fp6Var.a(jwb.v6, jwb.u6);
                                fp6Var.b(R.drawable.msg_admin_add, 5, jh6.M0(2131752503, "ChannelAddAdmin"), !zh2Var.Q || zh2Var.R);
                                break;
                            }
                        } else {
                            fp6Var.b(R.drawable.msg_user_remove, 5, jh6.M0(2131752420, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        fp6Var.a(jwb.v6, jwb.u6);
                        fp6Var.b(R.drawable.msg_contact_add, 5, jh6.M0(2131752502, "ChannelAddException"), zh2Var.E0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                yk5 yk5Var = (yk5) view;
                if (i != zh2Var.D0) {
                    if (i != zh2Var.S) {
                        if (i != zh2Var.N0) {
                            if (i != zh2Var.s0) {
                                if (i == zh2Var.p0) {
                                    yk5Var.setText(jh6.M0(2131749154, null));
                                    break;
                                }
                            } else {
                                yk5Var.setText(jh6.M0(2131752859, null));
                                break;
                            }
                        } else {
                            yk5Var.setText(jh6.M0(2131744960, null));
                            break;
                        }
                    } else {
                        yk5Var.setText(jh6.M0(zh2Var.w ? 2131751844 : 2131752296, null));
                        break;
                    }
                } else if (zh2Var.O != 0) {
                    yk5Var.setText(jh6.M0(2131752268, null));
                    break;
                } else {
                    TLRPC.ChatFull chatFull3 = zh2Var.r;
                    int size = chatFull3 != null ? chatFull3.kicked_count : zh2Var.F.size();
                    if (size == 0) {
                        yk5Var.setText(jh6.M0(2131752419, null));
                        break;
                    } else {
                        yk5Var.setText(jh6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                avb avbVar = (avb) view;
                String M03 = jh6.M0(2131752421, "ChannelBlacklist");
                TLRPC.ChatFull chatFull4 = zh2Var.r;
                avbVar.c(M03, String.format("%d", Integer.valueOf(chatFull4 != null ? chatFull4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                etb etbVar = (etb) view;
                etbVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = etbVar.getCheckBox();
                int i13 = jwb.r7;
                int i14 = jwb.V6;
                int i15 = jwb.d6;
                checkBox.d(i13, i14, i15, i15);
                boolean z27 = etbVar.getTag() != null && ((Integer) etbVar.getTag()).intValue() == i;
                etbVar.setTag(Integer.valueOf(i));
                if (i == zh2Var.g0) {
                    etbVar.d(jh6.M0(zh2Var.w ? 2131751926 : 2131743290, null), (zh2Var.E.change_info || ve2.t0(zh2Var.n)) ? false : true, zh2Var.l0 != -1, z27);
                } else if (i == zh2Var.m0) {
                    etbVar.d(jh6.M0(2131751925, null), !zh2Var.E.manage_linked_peers, false, z27);
                } else if (i == zh2Var.h0) {
                    etbVar.d(jh6.M0(2131743285, "UserRestrictionsInviteUsers"), !zh2Var.E.invite_users, true, z27);
                } else if (i == zh2Var.i0) {
                    etbVar.d(jh6.M0(2131743266, null), (zh2Var.E.pin_messages || ve2.t0(zh2Var.n)) ? false : true, true, z27);
                } else if (i == zh2Var.j0) {
                    etbVar.d(jh6.M0(2131743287, null), !zh2Var.E.edit_rank, true, z27);
                } else if (i == zh2Var.T) {
                    etbVar.d(jh6.M0(2131743259, "UserRestrictionsSendText"), !zh2Var.E.send_plain, true, z27);
                } else if (i == zh2Var.Q0) {
                    etbVar.d(jh6.M0(2131749139, null), zh2Var.r1, false, z27);
                    etbVar.getCheckBox().setDrawIconType(0);
                    etbVar.getCheckBox().d(jwb.M6, jwb.N6, i15, i15);
                } else if (i == zh2Var.U) {
                    int p0 = zh2.p0(zh2Var.E);
                    etbVar.d(jh6.M0(2131743264, "UserRestrictionsSendMedia"), p0 > 0, true, z27);
                    Locale locale = Locale.US;
                    etbVar.a(new gw4(this, etbVar, r12, b), kq1.p(p0, "/10"), !zh2Var.l1);
                } else if (i == zh2Var.e0) {
                    etbVar.d(jh6.M0(2131743260, "UserRestrictionsSendStickers"), !zh2Var.E.send_stickers, true, z27);
                } else if (i == zh2Var.f0) {
                    etbVar.d(jh6.M0(2131743286, "UserRestrictionsEmbedLinks"), !zh2Var.E.embed_links, true, z27);
                } else if (i == zh2Var.d0) {
                    etbVar.d(jh6.M0(2131743262, "UserRestrictionsSendPollsShort"), !zh2Var.E.send_polls, true, false);
                } else if (i == zh2Var.l0) {
                    etbVar.d(jh6.M0(2131751659, "CreateTopicsPermission"), !zh2Var.E.manage_topics, false, z27);
                }
                if (i == zh2Var.i0 || i == zh2Var.g0) {
                    i5 = ((e) zh2Var).currentAccount;
                    if (ve2.Z(i5, zh2Var.N)) {
                        etbVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!ve2.w(2, zh2Var.n)) {
                    etbVar.setIcon(0);
                    break;
                } else if ((i == zh2Var.h0 && !ve2.y(3, zh2Var.n)) || ((i == zh2Var.i0 && !ve2.y(0, zh2Var.n)) || ((i == zh2Var.g0 && !ve2.y(1, zh2Var.n)) || ((i == zh2Var.l0 && !ve2.y(15, zh2Var.n)) || (ve2.t0(zh2Var.n) && (i == zh2Var.i0 || i == zh2Var.g0)))))) {
                    etbVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    etbVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                ab5 ab5Var = (ab5) view;
                if (i != zh2Var.Z0) {
                    if (i != zh2Var.W0) {
                        if (i != zh2Var.T0) {
                            if (i == zh2Var.g1) {
                                ab5Var.setText("");
                                break;
                            }
                        } else if (ve2.T(zh2Var.n) && !zh2Var.n.megagroup) {
                            ab5Var.setText(jh6.M0(2131752392, "ChannelContacts"));
                            break;
                        } else {
                            ab5Var.setText(jh6.M0(2131749186, "GroupContacts"));
                            break;
                        }
                    } else {
                        ab5Var.setText(jh6.M0(2131752416, "ChannelBots"));
                        break;
                    }
                } else if (ve2.T(zh2Var.n) && !zh2Var.n.megagroup) {
                    ab5Var.setText(jh6.M0(2131752298, "ChannelOtherSubscribers"));
                    break;
                } else {
                    ab5Var.setText(jh6.M0(2131752300, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                ao4 ao4Var = (ao4) view;
                if (zh2Var.O != 0) {
                    ao4Var.setItemsCount(1);
                    break;
                } else {
                    TLRPC.ChatFull chatFull5 = zh2Var.r;
                    ao4Var.setItemsCount(chatFull5 != null ? chatFull5.kicked_count : 1);
                    break;
                }
            case 12:
                btb btbVar = (btb) view;
                if (i != zh2Var.x0) {
                    if (i != zh2Var.J0) {
                        if (i == zh2Var.L0) {
                            btbVar.getCheckBox().setIcon(0);
                            String M04 = jh6.M0(2131752345, null);
                            TLRPC.Chat chat = zh2Var.n;
                            if (chat != null && (tL_chatBannedRights2 = chat.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z7 = false;
                            }
                            btbVar.l(M04, z7, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = btbVar.getCheckBox();
                        if (ve2.y(2, zh2Var.n) && ((chatFull = zh2Var.r) == null || chatFull.participants_hidden || zh2Var.n0() >= zh2Var.getMessagesController().n4.B1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M05 = jh6.M0(2131752371, null);
                        TLRPC.ChatFull chatFull6 = zh2Var.r;
                        btbVar.l(M05, chatFull6 != null && chatFull6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = btbVar.getCheckBox();
                    if (ve2.y(13, zh2Var.n) && ((chatFull2 = zh2Var.r) == null || chatFull2.antispam || zh2Var.n0() >= zh2Var.getMessagesController().n4.A1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M06 = jh6.M0(2131752436, "ChannelAntiSpam");
                    TLRPC.ChatFull chatFull7 = zh2Var.r;
                    if (chatFull7 != null && chatFull7.antispam) {
                        r12 = true;
                    }
                    btbVar.n(R.drawable.msg_policy, M06, r12);
                    break;
                }
                break;
            case 13:
                ri2 ri2Var = (ri2) view;
                boolean z28 = ri2Var.getTag() != null && ((Integer) ri2Var.getTag()).intValue() == i;
                ri2Var.setTag(Integer.valueOf(i));
                if (i != zh2Var.V) {
                    if (i != zh2Var.W) {
                        if (i != zh2Var.X) {
                            if (i != zh2Var.Y) {
                                if (i != zh2Var.Z) {
                                    if (i != zh2Var.a0) {
                                        if (i != zh2Var.b0) {
                                            if (i != zh2Var.c0) {
                                                if (i != zh2Var.k0) {
                                                    if (i != zh2Var.d0) {
                                                        ri2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        ri2Var.e(jh6.M0(2131745252, "SendMediaPolls"), "", !zh2Var.E.send_polls, true, z28);
                                                        break;
                                                    }
                                                } else {
                                                    ri2Var.e(jh6.M0(2131743261, null), "", !zh2Var.E.send_reactions, false, z28);
                                                    break;
                                                }
                                            } else {
                                                String M07 = jh6.M0(2131745260, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = zh2Var.E;
                                                ri2Var.e(M07, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z28);
                                                break;
                                            }
                                        } else {
                                            ri2Var.e(jh6.M0(2131745256, "SendMediaPermissionRound"), "", !zh2Var.E.send_roundvideos, true, z28);
                                            break;
                                        }
                                    } else {
                                        ri2Var.e(jh6.M0(2131745253, "SendMediaPermissionVoice"), "", !zh2Var.E.send_voices, true, z28);
                                        break;
                                    }
                                } else {
                                    ri2Var.e(jh6.M0(2131745259, "SendMediaPermissionFiles"), "", !zh2Var.E.send_docs, true, z28);
                                    break;
                                }
                            } else {
                                ri2Var.e(jh6.M0(2131745258, "SendMediaPermissionMusic"), "", !zh2Var.E.send_audios, true, z28);
                                break;
                            }
                        } else {
                            ri2Var.e(jh6.M0(2131745255, "SendMediaPermissionStickersGifs"), "", !zh2Var.E.send_stickers, true, z28);
                            break;
                        }
                    } else {
                        ri2Var.e(jh6.M0(2131745254, "SendMediaPermissionVideos"), "", !zh2Var.E.send_videos, true, z28);
                        break;
                    }
                } else {
                    ri2Var.e(jh6.M0(2131745257, "SendMediaPermissionPhotos"), "", !zh2Var.E.send_photos, true, z28);
                    break;
                }
                break;
            case 16:
                ftb ftbVar = (ftb) view;
                if (i != zh2Var.h1) {
                    if (i != zh2Var.i1) {
                        if (i == zh2Var.n0) {
                            ftbVar.f(jh6.M0(2131749156, null), zh2Var.y1, false);
                            break;
                        }
                    } else {
                        ftbVar.f(jh6.M0(2131752253, null), zh2Var.w1, false);
                        break;
                    }
                } else {
                    String M08 = jh6.M0(2131752255, null);
                    boolean z29 = zh2Var.v1;
                    ftbVar.f(M08, z29, z29);
                    break;
                }
                break;
            case 17:
                gva gvaVar = (gva) view;
                if (i == zh2Var.q0) {
                    int[] a = gva.a(new int[]{1, 10, 50, 100, ru7.d3, ru7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) zh2Var.getMessagesController().n4.R1.f());
                    int k = (int) Utilities.k(zh2Var.A1, zh2Var.getMessagesController().n4.R1.f(), 1L);
                    p32 p32Var = new p32((byte) 10);
                    fva fvaVar = new fva();
                    fvaVar.c = a;
                    fvaVar.d = (byte) 20;
                    fvaVar.e = p32Var;
                    gvaVar.d(k, fvaVar, new rg2(this, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        ewb ewbVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        zh2 zh2Var = this.d;
        switch (i) {
            case 0:
                int i2 = zh2Var.O;
                ip6 ip6Var = new ip6(this.c, (i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, zh2Var.e1 == 0, null);
                ip6Var.setDelegate(new uh2(this, false ? 1 : 0));
                view2 = ip6Var;
                view = view2;
                break;
            case 1:
                view = new rtb(context);
                break;
            case 2:
                view = new fp6(context, null);
                break;
            case 3:
                view = new mka(context, (gp9) null);
                break;
            case 4:
                rtb rtbVar = new rtb(context);
                if (!zh2Var.s) {
                    if (!zh2Var.w) {
                        rtbVar.setText(jh6.M0(2131747898, null));
                        view = rtbVar;
                        break;
                    } else {
                        rtbVar.setText(jh6.M0(2131747899, null));
                        view = rtbVar;
                        break;
                    }
                } else {
                    rtbVar.setText(jh6.M0(2131747900, null));
                    view = rtbVar;
                    break;
                }
            case 5:
                yk5 yk5Var = new yk5(this.c, jwb.L6, 21, 11, false, null);
                yk5Var.setHeight(43);
                view2 = yk5Var;
                view = view2;
                break;
            case 6:
                view = new avb(context);
                break;
            case 7:
            case 14:
                view = new etb(context);
                break;
            case 8:
                ewbVar = ((e) zh2Var).resourceProvider;
                View ab5Var = new ab5(26, ewbVar, context);
                ab5Var.setBackground(null);
                view = ab5Var;
                break;
            case 9:
            default:
                eva evaVar = new eva(context, null);
                evaVar.b(zh2Var.p1, null, jh6.M0(2131744955, "SlowmodeOff"), jh6.a0(null, null, 2131744954, 5), jh6.a0(null, null, 2131744954, 10), jh6.a0(null, null, 2131744954, 30), jh6.a0(null, null, 2131744956, 1), jh6.a0(null, null, 2131744956, 5), jh6.a0(null, null, 2131744956, 15), jh6.a0(null, null, 2131744959, 1));
                evaVar.setCallback(new uh2(this, b));
                view = evaVar;
                break;
            case 10:
                view = new og6(context, am.M(40.0f), am.M(120.0f));
                break;
            case 11:
                ao4 ao4Var = new ao4(context, null);
                ao4Var.setIsSingleCell(true);
                ao4Var.setViewType(6);
                ao4Var.x = false;
                ao4Var.setUseHeaderOffset(false);
                ao4Var.setPaddingLeft(am.M(5.0f));
                lf9 lf9Var = new lf9(-1, -1);
                int M = am.M(12.0f);
                ((ViewGroup.MarginLayoutParams) lf9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) lf9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) lf9Var).topMargin = am.M(30.0f);
                ao4Var.setLayoutParams(lf9Var);
                view = ao4Var;
                break;
            case 12:
                btb btbVar = new btb(23, zh2Var.getResourceProvider(), this.c, false, true);
                btbVar.x = (byte) 50;
                view = btbVar;
                break;
            case 13:
                ri2 ri2Var = new ri2(this.c, 4, 21, false, zh2Var.getResourceProvider());
                ri2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ri2Var.getCheckBoxRound().b(jwb.V6, jwb.g7, jwb.k7);
                ri2Var.setEnabled(true);
                view = ri2Var;
                break;
            case 15:
                eva evaVar2 = new eva(context, null);
                Drawable[] drawableArr = {zh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), zh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), zh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), zh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), zh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = zh2Var.s1;
                evaVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                evaVar2.setCallback(new uh2(this, r5));
                view2 = evaVar2;
                view = view2;
                break;
            case 16:
                view = new ftb(context, zh2Var.getResourceProvider());
                break;
            case 17:
                view = new gva(context, zh2Var.getResourceProvider());
                break;
        }
        return new ie9(view);
    }
}
