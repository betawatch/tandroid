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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wh2 extends gf9 {
    public final Context c;
    public final /* synthetic */ ai2 d;

    public wh2(ai2 ai2Var, Context context) {
        this.d = ai2Var;
        this.c = context;
    }

    @Override // mf9
    public final void A(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof jp6) {
            ((jp6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.L0) goto L33;
     */
    @Override // gf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i != 16) {
            ai2 ai2Var = this.d;
            if (i == 7 || i == 14) {
                return we2.w(2, ai2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((jp6) ig9Var.a).getCurrentObject();
                if (ai2Var.O != 1 && (currentObject instanceof TLRPC.User) && ((TLRPC.User) currentObject).self) {
                    return false;
                }
            } else {
                int b = ig9Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == ai2Var.x0) {
                            return we2.y(13, ai2Var.n);
                        }
                        if (b == ai2Var.J0) {
                            return we2.y(2, ai2Var.n);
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
        ai2 ai2Var = this.d;
        int i2 = ai2Var.E0;
        if (i >= i2 && i < ai2Var.F0) {
            return (TLObject) ai2Var.F.get(i - i2);
        }
        int i3 = ai2Var.U0;
        if (i >= i3 && i < ai2Var.V0) {
            return (TLObject) ai2Var.H.get(i - i3);
        }
        int i4 = ai2Var.X0;
        if (i < i4 || i >= ai2Var.Y0) {
            return null;
        }
        return (TLObject) ai2Var.G.get(i - i4);
    }

    @Override // mf9
    public final int b() {
        return this.d.d1;
    }

    @Override // mf9
    public final int d(int i) {
        ai2 ai2Var = this.d;
        if (i == ai2Var.z0 || i == ai2Var.A0 || i == ai2Var.v0 || i == ai2Var.t0) {
            return 2;
        }
        if (i >= ai2Var.E0 && i < ai2Var.F0) {
            return 0;
        }
        if (i >= ai2Var.X0 && i < ai2Var.Y0) {
            return 0;
        }
        if (i >= ai2Var.U0 && i < ai2Var.V0) {
            return 0;
        }
        if (i == ai2Var.C0 || i == ai2Var.G0 || i == ai2Var.H0) {
            return 3;
        }
        if (i == ai2Var.D0 || i == ai2Var.S || i == ai2Var.N0 || i == ai2Var.s0 || i == ai2Var.p0) {
            return 5;
        }
        if (i == ai2Var.b1 || i == ai2Var.P0 || i == ai2Var.R0 || i == ai2Var.u0 || i == ai2Var.y0 || i == ai2Var.K0 || i == ai2Var.M0 || i == ai2Var.j1 || i == ai2Var.o0 || i == ai2Var.r0) {
            return 1;
        }
        if (i == ai2Var.c1) {
            return 4;
        }
        if (i == ai2Var.B0) {
            return 6;
        }
        if (i == ai2Var.g0 || i == ai2Var.h0 || i == ai2Var.m0 || i == ai2Var.i0 || i == ai2Var.j0 || i == ai2Var.T || i == ai2Var.e0 || i == ai2Var.f0 || i == ai2Var.l0 || i == ai2Var.Q0) {
            return 7;
        }
        if (i == ai2Var.Z0 || i == ai2Var.T0 || i == ai2Var.W0 || i == ai2Var.g1) {
            return 8;
        }
        if (i == ai2Var.O0) {
            return 9;
        }
        if (i == ai2Var.a1) {
            return 10;
        }
        if (i == ai2Var.f1) {
            return 11;
        }
        if (i == ai2Var.x0 || i == ai2Var.J0 || i == ai2Var.L0) {
            return 12;
        }
        if (ai2Var.q0(i)) {
            return 13;
        }
        if (i == ai2Var.U) {
            return 14;
        }
        if (i == ai2Var.S0) {
            return 15;
        }
        if (i == ai2Var.h1 || i == ai2Var.i1 || i == ai2Var.n0) {
            return 16;
        }
        return i == ai2Var.q0 ? 17 : 0;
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
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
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
        ai2 ai2Var = this.d;
        int i6 = ig9Var.f;
        View view = ig9Var.a;
        byte b = 5;
        CharSequence charSequence4 = "";
        int i7 = R.drawable.permission_locked;
        r13 = true;
        r13 = true;
        boolean z7 = true;
        switch (i6) {
            case 0:
                jp6 jp6Var = (jp6) view;
                jp6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < ai2Var.E0 || i >= (i2 = ai2Var.F0)) {
                    if (i >= ai2Var.U0 && i < (i2 = ai2Var.V0)) {
                        if (we2.T(ai2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = ai2Var.Y0;
                    }
                    objArr = false;
                } else {
                    if (we2.T(ai2Var.n)) {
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
                    long C1 = pa7.C1(channelParticipant.peer);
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
                    M0 = ai2Var.getMessagesController().X1(Long.valueOf(j3));
                    i4 = i2;
                    objArr2 = objArr;
                } else {
                    z4 = z;
                    i4 = i2;
                    objArr2 = objArr;
                    M0 = ai2Var.getMessagesController().M0(Long.valueOf(-j3));
                }
                if (M0 != null) {
                    int i10 = ai2Var.O;
                    if (i10 != 3) {
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    jp6Var.c(M0, null, (!objArr2 == true || i3 == 0) ? null : kh6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z4 || (X1 = ai2Var.getMessagesController().X1(Long.valueOf(j4))) == null) {
                                        z5 = false;
                                        charSequence = null;
                                    } else if (X1.id == j3) {
                                        M02 = kh6.M0(2131752486, null);
                                    } else {
                                        z5 = false;
                                        charSequence = kh6.a0(null, null, 2131751266, bkc.r(X1));
                                    }
                                    jp6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                                    break;
                                } else {
                                    M02 = kh6.M0(2131752390, null);
                                }
                                charSequence = M02;
                                z5 = false;
                                jp6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                            }
                        } else {
                            if (!z3 || (X12 = ai2Var.getMessagesController().X1(Long.valueOf(j2))) == null) {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = null;
                            } else {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = kh6.a0(null, null, 2131743320, bkc.r(X12));
                            }
                            jp6Var.c(M0, charSequence2, charSequence3, i != i4 + (-1) ? z6 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights != null) {
                            StringBuilder sb = new StringBuilder();
                            boolean z11 = tL_chatBannedRights.view_messages;
                            if (z11 && ai2Var.E.view_messages != z11) {
                                sb.append(kh6.M0(2131743293, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && ai2Var.E.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(kh6.M0(2131743283, "UserRestrictionsNoSendText"));
                            }
                            boolean z12 = tL_chatBannedRights.send_media;
                            if (!z12 || ai2Var.E.send_media == z12) {
                                boolean z13 = tL_chatBannedRights.send_photos;
                                if (z13 && ai2Var.E.send_photos != z13) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(kh6.M0(2131743288, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_videos;
                                if (z14 && ai2Var.E.send_videos != z14) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(kh6.M0(2131743282, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z15 = tL_chatBannedRights.send_audios;
                                if (z15 && ai2Var.E.send_audios != z15) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(kh6.M0(2131743289, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z16 = tL_chatBannedRights.send_docs;
                                if (z16 && ai2Var.E.send_docs != z16) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(kh6.M0(2131743291, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z17 = tL_chatBannedRights.send_voices;
                                if (z17 && ai2Var.E.send_voices != z17) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(kh6.M0(2131743281, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z18 = tL_chatBannedRights.send_roundvideos;
                                if (z18 && ai2Var.E.send_roundvideos != z18) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(kh6.M0(2131743285, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(kh6.M0(2131743290, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z19 = tL_chatBannedRights.send_stickers;
                            if (z19 && ai2Var.E.send_stickers != z19) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(kh6.M0(2131743284, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z20 = tL_chatBannedRights.send_polls;
                            if (z20 && ai2Var.E.send_polls != z20) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(kh6.M0(2131743287, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z21 = tL_chatBannedRights.embed_links;
                            if (z21 && !tL_chatBannedRights.send_plain && ai2Var.E.embed_links != z21) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(kh6.M0(2131743296, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z22 = tL_chatBannedRights.invite_users;
                            if (z22 && ai2Var.E.invite_users != z22) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(kh6.M0(2131743295, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z23 = tL_chatBannedRights.pin_messages;
                            if (z23 && ai2Var.E.pin_messages != z23) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(kh6.M0(2131743294, null));
                            }
                            boolean z24 = tL_chatBannedRights.edit_rank;
                            if (z24 && ai2Var.E.edit_rank != z24) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(kh6.M0(2131743297, null));
                            }
                            boolean z25 = tL_chatBannedRights.send_reactions;
                            if (z25 && ai2Var.E.send_reactions != z25) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(kh6.M0(2131743286, null));
                            }
                            boolean z26 = tL_chatBannedRights.change_info;
                            if (z26 && ai2Var.E.change_info != z26) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(kh6.M0(2131743298, null));
                            }
                            if (sb.length() != 0) {
                                sb.replace(0, 1, sb.substring(0, 1).toUpperCase());
                                sb.append('.');
                            }
                            charSequence4 = sb.toString();
                        }
                        jp6Var.c(M0, null, charSequence4, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                wtb wtbVar = (wtb) view;
                if (i != ai2Var.y0) {
                    if (i != ai2Var.b1) {
                        if (i != ai2Var.P0) {
                            if (i != ai2Var.o0) {
                                if (i != ai2Var.r0) {
                                    if (i != ai2Var.K0) {
                                        if (i != ai2Var.M0) {
                                            if (i != ai2Var.u0) {
                                                if (i != ai2Var.R0) {
                                                    if (i == ai2Var.j1) {
                                                        wtbVar.setText(kh6.M0(ai2Var.v1 ? 2131752251 : 2131752255, null));
                                                        break;
                                                    }
                                                } else if (!ai2Var.r1) {
                                                    wtbVar.setText(kh6.M0(2131749146, null));
                                                    break;
                                                } else {
                                                    wtbVar.setText(kh6.M0(2131749145, null));
                                                    break;
                                                }
                                            } else {
                                                wtbVar.setText(kh6.M0(2131752856, null));
                                                break;
                                            }
                                        } else {
                                            wtbVar.setText(kh6.M0(2131752343, null));
                                            break;
                                        }
                                    } else {
                                        wtbVar.setText(kh6.M0(2131752369, null));
                                        break;
                                    }
                                } else {
                                    wtbVar.setText(kh6.a0(null, null, 2131749161, fc.J0(ai2Var.getMessagesController().n4.T1.f()), String.valueOf(((int) (ai2Var.getMessagesController().n4.D3.i * ((ai2Var.A1 * (ai2Var.getMessagesController().n4.T1.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                wtbVar.setText(kh6.M0(2131749163, null));
                                break;
                            }
                        } else {
                            int n0 = ai2.n0(ai2Var.p1);
                            if (ai2Var.r != null && n0 != 0) {
                                wtbVar.setText(kh6.a0(null, null, 2131744971, n0 < 60 ? kh6.G(n0, "Seconds", new Object[0]) : n0 < 3600 ? kh6.G(n0 / 60, "Minutes", new Object[0]) : kh6.G((n0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                wtbVar.setText(kh6.M0(2131744972, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = ai2Var.O;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!ai2Var.s || ai2Var.e1 != 0) {
                                        wtbVar.setText("");
                                        break;
                                    } else {
                                        wtbVar.setText(kh6.M0(2131752341, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (ai2Var.z0 == -1) {
                                wtbVar.setText("");
                                break;
                            } else if (!ai2Var.s) {
                                wtbVar.setText(kh6.M0(2131748380, "MegaAdminsInfo"));
                                break;
                            } else {
                                wtbVar.setText(kh6.M0(2131752483, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!ai2Var.s) {
                            if (!ai2Var.w) {
                                wtbVar.setText(kh6.M0(2131747906, null));
                                break;
                            } else {
                                wtbVar.setText(kh6.M0(2131747907, null));
                                break;
                            }
                        } else {
                            wtbVar.setText(kh6.M0(2131747908, null));
                            break;
                        }
                    }
                } else {
                    wtbVar.setText(kh6.M0(2131752430, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                gp6 gp6Var = (gp6) view;
                gp6Var.a(nwb.m6, nwb.G6);
                if (i != ai2Var.z0) {
                    if (i != ai2Var.v0) {
                        if (i != ai2Var.A0) {
                            if (i == ai2Var.t0) {
                                gp6Var.a(nwb.v6, nwb.u6);
                                gp6Var.b(R.drawable.msg_channel, 5, kh6.M0(2131752857, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            gp6Var.a(nwb.v6, nwb.u6);
                            if ((!ai2Var.Q || ai2Var.R) && ai2Var.Z0 == -1 && !ai2Var.F.isEmpty()) {
                                r12 = true;
                            }
                            gp6Var.b(R.drawable.msg_link2, 5, kh6.M0(2131752367, "ChannelInviteViaLink"), r12);
                            break;
                        }
                    } else {
                        gp6Var.b(R.drawable.msg_log, 5, kh6.M0(2131751037, null), ai2Var.x0 > ai2Var.v0);
                        break;
                    }
                } else {
                    int i12 = ai2Var.O;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    gp6Var.a(nwb.v6, nwb.u6);
                                    if (ai2Var.A0 != -1 || ((!ai2Var.Q || ai2Var.R) && ai2Var.Z0 == -1 && !ai2Var.F.isEmpty())) {
                                        r12 = true;
                                    }
                                    if (!ai2Var.s) {
                                        gp6Var.b(R.drawable.msg_contact_add, 5, kh6.M0(2131754394, null), r12);
                                        break;
                                    } else {
                                        gp6Var.b(R.drawable.msg_contact_add, 5, kh6.M0(2131754376, null), r12);
                                        break;
                                    }
                                }
                            } else {
                                gp6Var.a(nwb.v6, nwb.u6);
                                gp6Var.b(R.drawable.msg_admin_add, 5, kh6.M0(2131752502, "ChannelAddAdmin"), !ai2Var.Q || ai2Var.R);
                                break;
                            }
                        } else {
                            gp6Var.b(R.drawable.msg_user_remove, 5, kh6.M0(2131752419, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        gp6Var.a(nwb.v6, nwb.u6);
                        gp6Var.b(R.drawable.msg_contact_add, 5, kh6.M0(2131752501, "ChannelAddException"), ai2Var.E0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                zk5 zk5Var = (zk5) view;
                if (i != ai2Var.D0) {
                    if (i != ai2Var.S) {
                        if (i != ai2Var.N0) {
                            if (i != ai2Var.s0) {
                                if (i == ai2Var.p0) {
                                    zk5Var.setText(kh6.M0(2131749162, null));
                                    break;
                                }
                            } else {
                                zk5Var.setText(kh6.M0(2131752858, null));
                                break;
                            }
                        } else {
                            zk5Var.setText(kh6.M0(2131744974, null));
                            break;
                        }
                    } else {
                        zk5Var.setText(kh6.M0(ai2Var.w ? 2131751843 : 2131752295, null));
                        break;
                    }
                } else if (ai2Var.O != 0) {
                    zk5Var.setText(kh6.M0(2131752267, null));
                    break;
                } else {
                    TLRPC.ChatFull chatFull3 = ai2Var.r;
                    int size = chatFull3 != null ? chatFull3.kicked_count : ai2Var.F.size();
                    if (size == 0) {
                        zk5Var.setText(kh6.M0(2131752418, null));
                        break;
                    } else {
                        zk5Var.setText(kh6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                evb evbVar = (evb) view;
                String M03 = kh6.M0(2131752420, "ChannelBlacklist");
                TLRPC.ChatFull chatFull4 = ai2Var.r;
                evbVar.c(M03, String.format("%d", Integer.valueOf(chatFull4 != null ? chatFull4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                jtb jtbVar = (jtb) view;
                jtbVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = jtbVar.getCheckBox();
                int i13 = nwb.r7;
                int i14 = nwb.V6;
                int i15 = nwb.d6;
                checkBox.d(i13, i14, i15, i15);
                boolean z27 = jtbVar.getTag() != null && ((Integer) jtbVar.getTag()).intValue() == i;
                jtbVar.setTag(Integer.valueOf(i));
                if (i == ai2Var.g0) {
                    jtbVar.d(kh6.M0(ai2Var.w ? 2131751925 : 2131743304, null), (ai2Var.E.change_info || we2.t0(ai2Var.n)) ? false : true, ai2Var.l0 != -1, z27);
                } else if (i == ai2Var.m0) {
                    jtbVar.d(kh6.M0(2131751924, null), !ai2Var.E.manage_linked_peers, false, z27);
                } else if (i == ai2Var.h0) {
                    jtbVar.d(kh6.M0(2131743299, "UserRestrictionsInviteUsers"), !ai2Var.E.invite_users, true, z27);
                } else if (i == ai2Var.i0) {
                    jtbVar.d(kh6.M0(2131743280, null), (ai2Var.E.pin_messages || we2.t0(ai2Var.n)) ? false : true, true, z27);
                } else if (i == ai2Var.j0) {
                    jtbVar.d(kh6.M0(2131743301, null), !ai2Var.E.edit_rank, true, z27);
                } else if (i == ai2Var.T) {
                    jtbVar.d(kh6.M0(2131743273, "UserRestrictionsSendText"), !ai2Var.E.send_plain, true, z27);
                } else if (i == ai2Var.Q0) {
                    jtbVar.d(kh6.M0(2131749147, null), ai2Var.r1, false, z27);
                    jtbVar.getCheckBox().setDrawIconType(0);
                    jtbVar.getCheckBox().d(nwb.M6, nwb.N6, i15, i15);
                } else if (i == ai2Var.U) {
                    int o0 = ai2.o0(ai2Var.E);
                    jtbVar.d(kh6.M0(2131743278, "UserRestrictionsSendMedia"), o0 > 0, true, z27);
                    Locale locale = Locale.US;
                    jtbVar.a(new iw4(this, jtbVar, r12, b), nq1.p(o0, "/10"), !ai2Var.l1);
                } else if (i == ai2Var.e0) {
                    jtbVar.d(kh6.M0(2131743274, "UserRestrictionsSendStickers"), !ai2Var.E.send_stickers, true, z27);
                } else if (i == ai2Var.f0) {
                    jtbVar.d(kh6.M0(2131743300, "UserRestrictionsEmbedLinks"), !ai2Var.E.embed_links, true, z27);
                } else if (i == ai2Var.d0) {
                    jtbVar.d(kh6.M0(2131743276, "UserRestrictionsSendPollsShort"), !ai2Var.E.send_polls, true, false);
                } else if (i == ai2Var.l0) {
                    jtbVar.d(kh6.M0(2131751658, "CreateTopicsPermission"), !ai2Var.E.manage_topics, false, z27);
                }
                if (i == ai2Var.i0 || i == ai2Var.g0) {
                    i5 = ((e) ai2Var).currentAccount;
                    if (we2.Z(i5, ai2Var.N)) {
                        jtbVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!we2.w(2, ai2Var.n)) {
                    jtbVar.setIcon(0);
                    break;
                } else if ((i == ai2Var.h0 && !we2.y(3, ai2Var.n)) || ((i == ai2Var.i0 && !we2.y(0, ai2Var.n)) || ((i == ai2Var.g0 && !we2.y(1, ai2Var.n)) || ((i == ai2Var.l0 && !we2.y(15, ai2Var.n)) || (we2.t0(ai2Var.n) && (i == ai2Var.i0 || i == ai2Var.g0)))))) {
                    jtbVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    jtbVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                bb5 bb5Var = (bb5) view;
                if (i != ai2Var.Z0) {
                    if (i != ai2Var.W0) {
                        if (i != ai2Var.T0) {
                            if (i == ai2Var.g1) {
                                bb5Var.setText("");
                                break;
                            }
                        } else if (we2.T(ai2Var.n) && !ai2Var.n.megagroup) {
                            bb5Var.setText(kh6.M0(2131752391, "ChannelContacts"));
                            break;
                        } else {
                            bb5Var.setText(kh6.M0(2131749194, "GroupContacts"));
                            break;
                        }
                    } else {
                        bb5Var.setText(kh6.M0(2131752415, "ChannelBots"));
                        break;
                    }
                } else if (we2.T(ai2Var.n) && !ai2Var.n.megagroup) {
                    bb5Var.setText(kh6.M0(2131752297, "ChannelOtherSubscribers"));
                    break;
                } else {
                    bb5Var.setText(kh6.M0(2131752299, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                bo4 bo4Var = (bo4) view;
                if (ai2Var.O != 0) {
                    bo4Var.setItemsCount(1);
                    break;
                } else {
                    TLRPC.ChatFull chatFull5 = ai2Var.r;
                    bo4Var.setItemsCount(chatFull5 != null ? chatFull5.kicked_count : 1);
                    break;
                }
            case 12:
                gtb gtbVar = (gtb) view;
                if (i != ai2Var.x0) {
                    if (i != ai2Var.J0) {
                        if (i == ai2Var.L0) {
                            gtbVar.getCheckBox().setIcon(0);
                            String M04 = kh6.M0(2131752344, null);
                            TLRPC.Chat chat = ai2Var.n;
                            if (chat != null && (tL_chatBannedRights2 = chat.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z7 = false;
                            }
                            gtbVar.l(M04, z7, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = gtbVar.getCheckBox();
                        if (we2.y(2, ai2Var.n) && ((chatFull = ai2Var.r) == null || chatFull.participants_hidden || ai2Var.m0() >= ai2Var.getMessagesController().n4.C1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M05 = kh6.M0(2131752370, null);
                        TLRPC.ChatFull chatFull6 = ai2Var.r;
                        gtbVar.l(M05, chatFull6 != null && chatFull6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = gtbVar.getCheckBox();
                    if (we2.y(13, ai2Var.n) && ((chatFull2 = ai2Var.r) == null || chatFull2.antispam || ai2Var.m0() >= ai2Var.getMessagesController().n4.B1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M06 = kh6.M0(2131752435, "ChannelAntiSpam");
                    TLRPC.ChatFull chatFull7 = ai2Var.r;
                    if (chatFull7 != null && chatFull7.antispam) {
                        r12 = true;
                    }
                    gtbVar.n(R.drawable.msg_policy, M06, r12);
                    break;
                }
                break;
            case 13:
                ri2 ri2Var = (ri2) view;
                boolean z28 = ri2Var.getTag() != null && ((Integer) ri2Var.getTag()).intValue() == i;
                ri2Var.setTag(Integer.valueOf(i));
                if (i != ai2Var.V) {
                    if (i != ai2Var.W) {
                        if (i != ai2Var.X) {
                            if (i != ai2Var.Y) {
                                if (i != ai2Var.Z) {
                                    if (i != ai2Var.a0) {
                                        if (i != ai2Var.b0) {
                                            if (i != ai2Var.c0) {
                                                if (i != ai2Var.k0) {
                                                    if (i != ai2Var.d0) {
                                                        ri2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        ri2Var.e(kh6.M0(2131745266, "SendMediaPolls"), "", !ai2Var.E.send_polls, true, z28);
                                                        break;
                                                    }
                                                } else {
                                                    ri2Var.e(kh6.M0(2131743275, null), "", !ai2Var.E.send_reactions, false, z28);
                                                    break;
                                                }
                                            } else {
                                                String M07 = kh6.M0(2131745274, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = ai2Var.E;
                                                ri2Var.e(M07, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z28);
                                                break;
                                            }
                                        } else {
                                            ri2Var.e(kh6.M0(2131745270, "SendMediaPermissionRound"), "", !ai2Var.E.send_roundvideos, true, z28);
                                            break;
                                        }
                                    } else {
                                        ri2Var.e(kh6.M0(2131745267, "SendMediaPermissionVoice"), "", !ai2Var.E.send_voices, true, z28);
                                        break;
                                    }
                                } else {
                                    ri2Var.e(kh6.M0(2131745273, "SendMediaPermissionFiles"), "", !ai2Var.E.send_docs, true, z28);
                                    break;
                                }
                            } else {
                                ri2Var.e(kh6.M0(2131745272, "SendMediaPermissionMusic"), "", !ai2Var.E.send_audios, true, z28);
                                break;
                            }
                        } else {
                            ri2Var.e(kh6.M0(2131745269, "SendMediaPermissionStickersGifs"), "", !ai2Var.E.send_stickers, true, z28);
                            break;
                        }
                    } else {
                        ri2Var.e(kh6.M0(2131745268, "SendMediaPermissionVideos"), "", !ai2Var.E.send_videos, true, z28);
                        break;
                    }
                } else {
                    ri2Var.e(kh6.M0(2131745271, "SendMediaPermissionPhotos"), "", !ai2Var.E.send_photos, true, z28);
                    break;
                }
                break;
            case 16:
                ktb ktbVar = (ktb) view;
                if (i != ai2Var.h1) {
                    if (i != ai2Var.i1) {
                        if (i == ai2Var.n0) {
                            ktbVar.f(kh6.M0(2131749164, null), ai2Var.y1, false);
                            break;
                        }
                    } else {
                        ktbVar.f(kh6.M0(2131752252, null), ai2Var.w1, false);
                        break;
                    }
                } else {
                    String M08 = kh6.M0(2131752254, null);
                    boolean z29 = ai2Var.v1;
                    ktbVar.f(M08, z29, z29);
                    break;
                }
                break;
            case 17:
                mva mvaVar = (mva) view;
                if (i == ai2Var.q0) {
                    int[] a = mva.a(new int[]{1, 10, 50, 100, dv7.d3, dv7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) ai2Var.getMessagesController().n4.S1.f());
                    int k = (int) Utilities.k(ai2Var.A1, ai2Var.getMessagesController().n4.S1.f(), 1L);
                    t32 t32Var = new t32((byte) 10);
                    lva lvaVar = new lva();
                    lvaVar.c = a;
                    lvaVar.d = (byte) 20;
                    lvaVar.e = t32Var;
                    mvaVar.d(k, lvaVar, new sg2(this, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        iwb iwbVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        ai2 ai2Var = this.d;
        switch (i) {
            case 0:
                int i2 = ai2Var.O;
                jp6 jp6Var = new jp6(this.c, (i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, ai2Var.e1 == 0, null);
                jp6Var.setDelegate(new vh2(this, false ? 1 : 0));
                view2 = jp6Var;
                view = view2;
                break;
            case 1:
                view = new wtb(context);
                break;
            case 2:
                view = new gp6(context, null);
                break;
            case 3:
                view = new ska(context, (op9) null);
                break;
            case 4:
                wtb wtbVar = new wtb(context);
                if (!ai2Var.s) {
                    if (!ai2Var.w) {
                        wtbVar.setText(kh6.M0(2131747906, null));
                        view = wtbVar;
                        break;
                    } else {
                        wtbVar.setText(kh6.M0(2131747907, null));
                        view = wtbVar;
                        break;
                    }
                } else {
                    wtbVar.setText(kh6.M0(2131747908, null));
                    view = wtbVar;
                    break;
                }
            case 5:
                zk5 zk5Var = new zk5(this.c, nwb.L6, 21, 11, false, null);
                zk5Var.setHeight(43);
                view2 = zk5Var;
                view = view2;
                break;
            case 6:
                view = new evb(context);
                break;
            case 7:
            case 14:
                view = new jtb(context);
                break;
            case 8:
                iwbVar = ((e) ai2Var).resourceProvider;
                View bb5Var = new bb5(26, iwbVar, context);
                bb5Var.setBackground(null);
                view = bb5Var;
                break;
            case 9:
            default:
                kva kvaVar = new kva(context, null);
                kvaVar.b(ai2Var.p1, null, kh6.M0(2131744969, "SlowmodeOff"), kh6.a0(null, null, 2131744968, 5), kh6.a0(null, null, 2131744968, 10), kh6.a0(null, null, 2131744968, 30), kh6.a0(null, null, 2131744970, 1), kh6.a0(null, null, 2131744970, 5), kh6.a0(null, null, 2131744970, 15), kh6.a0(null, null, 2131744973, 1));
                kvaVar.setCallback(new vh2(this, b));
                view = kvaVar;
                break;
            case 10:
                view = new pg6(context, bm.M(40.0f), bm.M(120.0f));
                break;
            case 11:
                bo4 bo4Var = new bo4(context, null);
                bo4Var.setIsSingleCell(true);
                bo4Var.setViewType(6);
                bo4Var.x = false;
                bo4Var.setUseHeaderOffset(false);
                bo4Var.setPaddingLeft(bm.M(5.0f));
                uf9 uf9Var = new uf9(-1, -1);
                int M = bm.M(12.0f);
                ((ViewGroup.MarginLayoutParams) uf9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) uf9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) uf9Var).topMargin = bm.M(30.0f);
                bo4Var.setLayoutParams(uf9Var);
                view = bo4Var;
                break;
            case 12:
                gtb gtbVar = new gtb(23, ai2Var.getResourceProvider(), this.c, false, true);
                gtbVar.w = (byte) 50;
                view = gtbVar;
                break;
            case 13:
                ri2 ri2Var = new ri2(this.c, 4, 21, false, ai2Var.getResourceProvider());
                ri2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ri2Var.getCheckBoxRound().b(nwb.V6, nwb.g7, nwb.k7);
                ri2Var.setEnabled(true);
                view = ri2Var;
                break;
            case 15:
                kva kvaVar2 = new kva(context, null);
                Drawable[] drawableArr = {ai2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), ai2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), ai2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), ai2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), ai2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = ai2Var.s1;
                kvaVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                kvaVar2.setCallback(new vh2(this, r5));
                view2 = kvaVar2;
                view = view2;
                break;
            case 16:
                view = new ktb(context, ai2Var.getResourceProvider());
                break;
            case 17:
                view = new mva(context, ai2Var.getResourceProvider());
                break;
        }
        return new re9(view);
    }
}
