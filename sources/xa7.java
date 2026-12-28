// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.URLSpan;
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.net.URLEncoder;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.x;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class xa7 {
    public static SpannableStringBuilder A3;
    public static SpannableStringBuilder B3;
    public static Pattern u3;
    public static Pattern v3;
    public static Pattern w3;
    public static final String[] x3 = {" vs. ", " vs ", " versus ", " ft. ", " ft ", " featuring ", " feat. ", " feat ", " presents ", " pres. ", " pres ", " and ", " & ", " . "};
    public static Pattern y3;
    public static CharSequence[] z3;
    public CharSequence A;
    public uu6 A0;
    public boolean A1;
    public ylc A2;
    public SpannableString B;
    public boolean B0;
    public ArrayList B1;
    public boolean B2;
    public xa7 C;
    public boolean C0;
    public String C1;
    public ArrayList C2;
    public int D;
    public String D0;
    public TLRPC.MessageMedia D1;
    public boolean D2;
    public long E;
    public boolean E0;
    public TLRPC.TL_document E1;
    public boolean E2;
    public long F;
    public StringBuilder F0;
    public ArrayList F1;
    public boolean F2;
    public String G;
    public boolean G0;
    public String G1;
    public boolean G2;
    public boolean H;
    public long H0;
    public final lob H1;
    public boolean H2;
    public boolean I;
    public boolean I0;
    public BitmapDrawable I1;
    public boolean I2;
    public boolean J;
    public long J0;
    public Bitmap J1;
    public boolean J2;
    public boolean K;
    public HashSet K0;
    public final int K1;
    public boolean K2;
    public boolean L;
    public boolean L0;
    public final dsb L1;
    public boolean L2;
    public boolean M;
    public boolean M0;
    public boolean M1;
    public boolean M2;
    public boolean N;
    public boolean N0;
    public sa7 N1;
    public boolean N2;
    public boolean O;
    public boolean O0;
    public boolean O1;
    public boolean O2;
    public boolean P;
    public boolean P0;
    public int P1;
    public boolean P2;
    public boolean Q;
    public boolean Q0;
    public int Q1;
    public boolean Q2;
    public boolean R;
    public byte[] R0;
    public int R1;
    public boolean R2;
    public byte S;
    public String S0;
    public boolean S1;
    public boolean S2;
    public long T;
    public String T0;
    public int T1;
    public boolean T2;
    public ub2 U;
    public boolean U0;
    public float U1;
    public boolean U2;
    public final int V;
    public TLRPC.Photo V0;
    public boolean V1;
    public boolean V2;
    public final String W;
    public String W0;
    public int W1;
    public Boolean W2;
    public final int X;
    public String X0;
    public float X1;
    public boolean X2;
    public final String Y;
    public String Y0;
    public boolean Y1;
    public byte Y2;
    public boolean Z;
    public TLRPC.PeerColor Z0;
    public boolean Z1;
    public byte Z2;
    public byte a;
    public boolean a0;
    public TLRPC.MessageMedia a1;
    public StringBuilder a2;
    public byte a3;
    public final String b;
    public float b0;
    public boolean b1;
    public ArrayList b2;
    public Integer b3;
    public String c;
    public float c0;
    public boolean c1;
    public boolean c2;
    public Boolean c3;
    public long d;
    public int d0;
    public boolean d1;
    public CharSequence d2;
    public SpannableString d3;
    public long e;
    public long e0;
    public int e1;
    public int e2;
    public SpannableString e3;
    public final boolean f;
    public long f0;
    public long f1;
    public yt5 f2;
    public Integer f3;
    public final boolean g;
    public float g0;
    public TLRPC.TL_peerColorCollectible g1;
    public yt5 g2;
    public xx9 g3;
    public Boolean h;
    public float h0;
    public boolean h1;
    public boolean h2;
    public h1d h3;
    public final boolean i;
    public int i0;
    public boolean i1;
    public cic i2;
    public int i3;
    public qdb j;
    public int j0;
    public TLRPC.TL_forumTopic j1;
    public final Drawable[] j2;
    public k2d j3;
    public TLRPC.Message k;
    public double k0;
    public boolean k1;
    public final boolean k2;
    public boolean k3;
    public final TL_stories.StoryItem l;
    public boolean l0;
    public boolean l1;
    public final boolean l2;
    public Boolean l3;
    public ceb m;
    public boolean m0;
    public int m1;
    public boolean m2;
    public ArrayList m3;
    public TLRPC.Document n;
    public TLObject n0;
    public boolean n1;
    public Drawable n2;
    public TLRPC.Document n3;
    public Long o;
    public TLRPC.Photo o0;
    public boolean o1;
    public boolean o2;
    public bcf o3;
    public boolean p;
    public ArrayList p0;
    public boolean p1;
    public boolean p2;
    public bcf p3;
    public boolean q;
    public ArrayList q0;
    public boolean q1;
    public final int q2;
    public bcf q3;
    public boolean r;
    public daf r0;
    public boolean r1;
    public ne r2;
    public boolean r3;
    public TLRPC.VideoSize s;
    public ArrayList s0;
    public boolean s1;
    public byte[] s2;
    public Integer s3;
    public boolean t;
    public boolean t0;
    public boolean t1;
    public boolean t2;
    public Float t3;
    public String u;
    public boolean u0;
    public boolean u1;
    public Boolean u2;
    public CharSequence v;
    public boolean v0;
    public boolean v1;
    public int v2;
    public CharSequence w;
    public long w0;
    public boolean w1;
    public int w2;
    public SpannableStringBuilder x;
    public int x0;
    public ArrayList x1;
    public boolean x2;
    public CharSequence y;
    public boolean y0;
    public CharSequence y1;
    public float y2;
    public CharSequence z;
    public boolean z0;
    public ArrayList z1;
    public ft9 z2;

    /* JADX WARN: Code restructure failed: missing block: B:416:0x046c, code lost:
    
        if (r10.until_date != r15.until_date) goto L205;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x1cb0  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x1cff  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x1d04  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x1d99  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x04e5 A[LOOP:0: B:421:0x04a3->B:435:0x04e5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:436:0x04fe A[EDGE_INSN: B:436:0x04fe->B:437:0x04fe BREAK  A[LOOP:0: B:421:0x04a3->B:435:0x04e5], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x1d90  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x1d01  */
    /* JADX WARN: Removed duplicated region for block: B:744:0x0cd8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xa7(int i, dsb dsbVar, ArrayList arrayList, HashMap hashMap, tub tubVar, int[] iArr, boolean z) {
        qzc qzcVar;
        String str;
        TLRPC.ChannelParticipant channelParticipant;
        TLRPC.ChannelParticipant channelParticipant2;
        tub tubVar2;
        StringBuilder sb;
        SpannableString spannableString;
        SpannableString spannableString2;
        SpannableString spannableString3;
        boolean z2;
        SpannableString spannableString4;
        int i2;
        CharSequence S5;
        TLRPC.Message message;
        char c;
        String G;
        CharSequence S52;
        ArrayList<TLRPC.MessageEntity> arrayList2;
        j2d j2dVar;
        TLRPC.Message message2;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        int i3;
        boolean z4;
        boolean z5;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        cic cicVar;
        String str2;
        hfc hfcVar;
        qzc qzcVar2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        StringBuilder sb2;
        boolean z6;
        char c2;
        int i4;
        String G2;
        int i5;
        boolean z7;
        char c3;
        TLRPC.Message message3;
        TLRPC.Message message4;
        String str3;
        int[] iArr2;
        int i6;
        dsb dsbVar2 = dsbVar;
        this.D = 1000;
        this.U = ub2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
        this.L1 = dsbVar2;
        this.K1 = i;
        qzc b2 = dsbVar2.user_id > 0 ? gj7.w1(i).b2(Long.valueOf(dsbVar2.user_id)) : null;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(dsbVar2.date * 1000);
        int i7 = gregorianCalendar.get(6);
        int i8 = gregorianCalendar.get(1);
        int i9 = gregorianCalendar.get(2);
        this.W = String.format("%d_%02d_%02d", Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i7));
        this.X = (i7 * 100000) + (i9 * 1000) + i8;
        this.Y = String.format("%d_%02d", Integer.valueOf(i8), Integer.valueOf(i9));
        pic picVar = new pic();
        picVar.channel_id = tubVar.id;
        esb esbVar = dsbVar2.action;
        if (esbVar instanceof ssb) {
            String str4 = ((ssb) esbVar).new_value;
            if (tubVar.megagroup) {
                this.v = S5(ki6.Y(2131750941, "EventLogEditedGroupTitle", str4), "un1", b2);
            } else {
                this.v = S5(ki6.Y(2131750946, "EventLogEditedChannelTitle", str4), "un1", b2);
            }
        } else if (esbVar instanceof psb) {
            psb psbVar = (psb) esbVar;
            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
            this.k = tL_messageService;
            if (psbVar.new_photo instanceof TLRPC.TL_photoEmpty) {
                tL_messageService.action = new vbc();
                if (tubVar.megagroup) {
                    this.v = S5(ki6.L0(2131750851), "un1", b2);
                } else {
                    this.v = S5(ki6.L0(2131750858), "un1", b2);
                }
            } else {
                tL_messageService.action = new ybc();
                this.k.action.photo = psbVar.new_photo;
                if (tubVar.megagroup) {
                    if (V4()) {
                        this.v = S5(ki6.L0(2131750940), "un1", b2);
                    } else {
                        this.v = S5(ki6.L0(2131750943), "un1", b2);
                    }
                } else if (V4()) {
                    this.v = S5(ki6.L0(2131750945), "un1", b2);
                } else {
                    this.v = S5(ki6.L0(2131750948), "un1", b2);
                }
            }
        } else if (esbVar instanceof itb) {
            if (tubVar.megagroup) {
                this.v = S5(ki6.L0(2131750901), "un1", b2);
            } else {
                this.v = S5(ki6.L0(2131750969), "un1", b2);
            }
        } else if (esbVar instanceof ltb) {
            TLRPC.TL_messageService tL_messageService2 = new TLRPC.TL_messageService();
            this.k = tL_messageService2;
            tL_messageService2.action = new wbc();
            this.k.action.user_id = dsbVar2.user_id;
            if (tubVar.megagroup) {
                this.v = S5(ki6.L0(2131750896), "un1", b2);
            } else {
                this.v = S5(ki6.L0(2131750897), "un1", b2);
            }
        } else if (esbVar instanceof htb) {
            TLRPC.TL_messageService tL_messageService3 = new TLRPC.TL_messageService();
            this.k = tL_messageService3;
            tL_messageService3.action = new rbc();
            long G1 = G1(((htb) esbVar).participant.peer);
            TLObject b22 = G1 > 0 ? gj7.w1(i).b2(Long.valueOf(G1)) : gj7.w1(i).O0(Long.valueOf(-G1));
            cic cicVar2 = this.k.from_id;
            if (!(cicVar2 instanceof tic) || G1 != cicVar2.user_id) {
                CharSequence S53 = S5(ki6.L0(2131751000), "un2", b22);
                this.v = S53;
                this.v = S5(S53, "un1", b2);
            } else if (tubVar.megagroup) {
                this.v = S5(ki6.L0(2131750901), "un1", b2);
            } else {
                this.v = S5(ki6.L0(2131750969), "un1", b2);
            }
        } else {
            if (esbVar instanceof otb) {
                qzcVar = b2;
                str = "";
                otb otbVar = (otb) esbVar;
                channelParticipant = otbVar.prev_participant;
                channelParticipant2 = otbVar.new_participant;
            } else {
                boolean z8 = esbVar instanceof ptb;
                if (z8) {
                    ptb ptbVar = (ptb) esbVar;
                    if ((ptbVar.prev_participant instanceof TLRPC.TL_channelParticipantAdmin) && (ptbVar.new_participant instanceof TLRPC.TL_channelParticipant)) {
                        ptb ptbVar2 = (ptb) esbVar;
                        channelParticipant = ptbVar2.prev_participant;
                        channelParticipant2 = ptbVar2.new_participant;
                        qzcVar = b2;
                        str = "";
                    }
                }
                if (esbVar instanceof xsb) {
                    xsb xsbVar = (xsb) esbVar;
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    this.k = tL_message;
                    tL_message.realId = -1;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = xsbVar.prev_banned_rights;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights3 = xsbVar.new_banned_rights;
                    StringBuilder sb3 = new StringBuilder(ki6.L0(2131750963));
                    tL_chatBannedRights2 = tL_chatBannedRights2 == null ? new TLRPC.TL_chatBannedRights() : tL_chatBannedRights2;
                    tL_chatBannedRights3 = tL_chatBannedRights3 == null ? new TLRPC.TL_chatBannedRights() : tL_chatBannedRights3;
                    if (tL_chatBannedRights2.send_messages != tL_chatBannedRights3.send_messages) {
                        sb3.append("\n\n");
                        ss6.w(sb3, !tL_chatBannedRights3.send_messages ? '+' : '-', ' ', 2131750840);
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (tL_chatBannedRights2.send_stickers == tL_chatBannedRights3.send_stickers && tL_chatBannedRights2.send_inline == tL_chatBannedRights3.send_inline && tL_chatBannedRights2.send_gifs == tL_chatBannedRights3.send_gifs && tL_chatBannedRights2.send_games == tL_chatBannedRights3.send_games) {
                        c3 = '\n';
                    } else {
                        c3 = '\n';
                        if (!z7) {
                            sb3.append('\n');
                            z7 = true;
                        }
                        sb3.append('\n');
                        ss6.w(sb3, !tL_chatBannedRights3.send_stickers ? '+' : '-', ' ', 2131750837);
                    }
                    if (tL_chatBannedRights2.send_media != tL_chatBannedRights3.send_media) {
                        if (!z7) {
                            sb3.append(c3);
                            z7 = true;
                        }
                        sb3.append(c3);
                        ss6.w(sb3, !tL_chatBannedRights3.send_media ? '+' : '-', ' ', 2131750841);
                    }
                    if (tL_chatBannedRights2.send_polls != tL_chatBannedRights3.send_polls) {
                        if (!z7) {
                            sb3.append('\n');
                            z7 = true;
                        }
                        sb3.append('\n');
                        ss6.w(sb3, !tL_chatBannedRights3.send_polls ? '+' : '-', ' ', 2131750839);
                    }
                    if (tL_chatBannedRights2.embed_links != tL_chatBannedRights3.embed_links) {
                        if (!z7) {
                            sb3.append('\n');
                            z7 = true;
                        }
                        sb3.append('\n');
                        ss6.w(sb3, !tL_chatBannedRights3.embed_links ? '+' : '-', ' ', 2131750842);
                    }
                    if (tL_chatBannedRights2.change_info != tL_chatBannedRights3.change_info) {
                        if (!z7) {
                            sb3.append('\n');
                            z7 = true;
                        }
                        sb3.append('\n');
                        ss6.w(sb3, !tL_chatBannedRights3.change_info ? '+' : '-', ' ', 2131750847);
                    }
                    if (tL_chatBannedRights2.invite_users != tL_chatBannedRights3.invite_users) {
                        if (!z7) {
                            sb3.append('\n');
                            z7 = true;
                        }
                        sb3.append('\n');
                        ss6.w(sb3, !tL_chatBannedRights3.invite_users ? '+' : '-', ' ', 2131750845);
                    }
                    if (tL_chatBannedRights2.pin_messages != tL_chatBannedRights3.pin_messages) {
                        if (!z7) {
                            sb3.append('\n');
                        }
                        sb3.append('\n');
                        ss6.w(sb3, !tL_chatBannedRights3.pin_messages ? '+' : '-', ' ', 2131750844);
                    }
                    if (tL_chatBannedRights2.edit_rank != tL_chatBannedRights3.edit_rank) {
                        if (!z7) {
                            sb3.append('\n');
                        }
                        sb3.append('\n');
                        ss6.w(sb3, !tL_chatBannedRights3.edit_rank ? '+' : '-', ' ', 2131750846);
                    }
                    if (tL_chatBannedRights2.send_reactions != tL_chatBannedRights3.send_reactions) {
                        if (!z7) {
                            sb3.append('\n');
                        }
                        sb3.append('\n');
                        ss6.w(sb3, !tL_chatBannedRights3.send_reactions ? '+' : '-', ' ', 2131750838);
                    }
                    this.v = sb3.toString();
                } else {
                    if (z8) {
                        ptb ptbVar3 = (ptb) esbVar;
                        TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                        this.k = tL_message2;
                        tL_message2.realId = -1;
                        long G12 = G1(ptbVar3.prev_participant.peer);
                        TLObject b23 = G12 > 0 ? gj7.w1(i).b2(Long.valueOf(G12)) : gj7.w1(i).O0(Long.valueOf(-G12));
                        TLRPC.TL_chatBannedRights tL_chatBannedRights4 = ptbVar3.prev_participant.banned_rights;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights5 = ptbVar3.new_participant.banned_rights;
                        if (tubVar.megagroup) {
                            if (tL_chatBannedRights5 != null && tL_chatBannedRights5.view_messages) {
                                if (tL_chatBannedRights4 != null) {
                                }
                            }
                            if (tL_chatBannedRights5 == null || nm.F1(tL_chatBannedRights5)) {
                                qzcVar2 = b2;
                                str = "";
                                tL_chatBannedRights = tL_chatBannedRights4;
                                sb2 = new StringBuilder(ki6.L0(2131743133));
                            } else {
                                sb2 = new StringBuilder();
                                int i10 = tL_chatBannedRights5.until_date - dsbVar2.date;
                                int i11 = ((i10 / 60) / 60) / 24;
                                int i12 = i10 - (i11 * 86400);
                                tL_chatBannedRights = tL_chatBannedRights4;
                                int i13 = (i12 / 60) / 60;
                                str = "";
                                int i14 = (i12 - (i13 * 3600)) / 60;
                                int i15 = 0;
                                int i16 = 0;
                                while (true) {
                                    qzcVar2 = b2;
                                    if (i15 >= 3) {
                                        break;
                                    }
                                    if (i15 == 0) {
                                        if (i11 != 0) {
                                            G2 = ki6.G(i11, "Days", new Object[0]);
                                            i4 = i16 + 1;
                                            i5 = i4;
                                            if (G2 != null) {
                                                if (sb2.length() > 0) {
                                                    sb2.append(", ");
                                                }
                                                sb2.append(G2);
                                            }
                                            if (i5 == 2) {
                                                break;
                                            }
                                            i15++;
                                            i16 = i5;
                                            b2 = qzcVar2;
                                        }
                                        i5 = i16;
                                        G2 = null;
                                        if (G2 != null) {
                                        }
                                        if (i5 == 2) {
                                        }
                                    } else {
                                        if (i15 == 1) {
                                            if (i13 != 0) {
                                                G2 = ki6.G(i13, "Hours", new Object[0]);
                                                i4 = i16 + 1;
                                                i5 = i4;
                                                if (G2 != null) {
                                                }
                                                if (i5 == 2) {
                                                }
                                            }
                                        } else if (i14 != 0) {
                                            i4 = i16 + 1;
                                            G2 = ki6.G(i14, "Minutes", new Object[0]);
                                            i5 = i4;
                                            if (G2 != null) {
                                            }
                                            if (i5 == 2) {
                                            }
                                        }
                                        i5 = i16;
                                        G2 = null;
                                        if (G2 != null) {
                                        }
                                        if (i5 == 2) {
                                        }
                                    }
                                }
                            }
                            String L0 = ki6.L0(2131750836);
                            StringBuilder sb4 = new StringBuilder(String.format(L0, m2(b23, this.k.entities, L0.indexOf("%1$s")), sb2.toString()));
                            TLRPC.TL_chatBannedRights tL_chatBannedRights6 = tL_chatBannedRights == null ? new TLRPC.TL_chatBannedRights() : tL_chatBannedRights;
                            tL_chatBannedRights5 = tL_chatBannedRights5 == null ? new TLRPC.TL_chatBannedRights() : tL_chatBannedRights5;
                            if (tL_chatBannedRights6.view_messages != tL_chatBannedRights5.view_messages) {
                                sb4.append("\n\n");
                                ss6.w(sb4, !tL_chatBannedRights5.view_messages ? '+' : '-', ' ', 2131750843);
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (tL_chatBannedRights6.send_messages != tL_chatBannedRights5.send_messages) {
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                ss6.w(sb4, !tL_chatBannedRights5.send_messages ? '+' : '-', ' ', 2131750840);
                            }
                            if (tL_chatBannedRights6.send_stickers == tL_chatBannedRights5.send_stickers && tL_chatBannedRights6.send_inline == tL_chatBannedRights5.send_inline && tL_chatBannedRights6.send_gifs == tL_chatBannedRights5.send_gifs && tL_chatBannedRights6.send_games == tL_chatBannedRights5.send_games) {
                                c2 = '\n';
                            } else {
                                c2 = '\n';
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                ss6.w(sb4, !tL_chatBannedRights5.send_stickers ? '+' : '-', ' ', 2131750837);
                            }
                            if (tL_chatBannedRights6.send_media != tL_chatBannedRights5.send_media) {
                                if (!z6) {
                                    sb4.append(c2);
                                    z6 = true;
                                }
                                sb4.append(c2);
                                ss6.w(sb4, !tL_chatBannedRights5.send_media ? '+' : '-', ' ', 2131750841);
                            }
                            if (tL_chatBannedRights6.send_polls != tL_chatBannedRights5.send_polls) {
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                ss6.w(sb4, !tL_chatBannedRights5.send_polls ? '+' : '-', ' ', 2131750839);
                            }
                            if (tL_chatBannedRights6.embed_links != tL_chatBannedRights5.embed_links) {
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                ss6.w(sb4, !tL_chatBannedRights5.embed_links ? '+' : '-', ' ', 2131750842);
                            }
                            if (tL_chatBannedRights6.change_info != tL_chatBannedRights5.change_info) {
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                ss6.w(sb4, !tL_chatBannedRights5.change_info ? '+' : '-', ' ', 2131750847);
                            }
                            if (tL_chatBannedRights6.invite_users != tL_chatBannedRights5.invite_users) {
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                ss6.w(sb4, !tL_chatBannedRights5.invite_users ? '+' : '-', ' ', 2131750845);
                            }
                            if (tL_chatBannedRights6.pin_messages != tL_chatBannedRights5.pin_messages) {
                                if (!z6) {
                                    sb4.append('\n');
                                }
                                sb4.append('\n');
                                ss6.w(sb4, !tL_chatBannedRights5.pin_messages ? '+' : '-', ' ', 2131750844);
                            }
                            if (tL_chatBannedRights6.edit_rank != tL_chatBannedRights5.edit_rank) {
                                if (!z6) {
                                    sb4.append('\n');
                                }
                                sb4.append('\n');
                                ss6.w(sb4, !tL_chatBannedRights5.edit_rank ? '+' : '-', ' ', 2131750846);
                            }
                            if (tL_chatBannedRights6.send_reactions != tL_chatBannedRights5.send_reactions) {
                                if (!z6) {
                                    sb4.append('\n');
                                }
                                sb4.append('\n');
                                ss6.w(sb4, !tL_chatBannedRights5.send_reactions ? '+' : '-', ' ', 2131750838);
                            }
                            this.v = sb4.toString();
                            dsbVar2 = dsbVar;
                            tubVar2 = tubVar;
                            qzcVar = qzcVar2;
                        }
                        qzcVar2 = b2;
                        str = "";
                        String L02 = (tL_chatBannedRights5 == null || !(tL_chatBannedRights4 == null || tL_chatBannedRights5.view_messages)) ? ki6.L0(2131750967) : ki6.L0(2131750968);
                        this.v = String.format(L02, m2(b23, this.k.entities, L02.indexOf("%1$s")));
                        dsbVar2 = dsbVar;
                        tubVar2 = tubVar;
                        qzcVar = qzcVar2;
                    } else {
                        qzc qzcVar3 = b2;
                        str = "";
                        if (esbVar instanceof gub) {
                            gub gubVar = (gub) esbVar;
                            message2 = gubVar.message;
                            qzcVar = qzcVar3;
                            if (qzcVar3 != null && qzcVar.id == 136817688 && (hfcVar = message2.fwd_from) != null && (hfcVar.from_id instanceof pic)) {
                                tub O0 = gj7.w1(i).O0(Long.valueOf(gubVar.message.fwd_from.from_id.channel_id));
                                TLRPC.Message message5 = gubVar.message;
                                if ((message5 instanceof TLRPC.TL_messageEmpty) || !message5.pinned) {
                                    this.v = S5(ki6.L0(2131750813), "un1", O0);
                                } else {
                                    this.v = S5(ki6.L0(2131750891), "un1", O0);
                                }
                            } else if ((message2 instanceof TLRPC.TL_messageEmpty) || !message2.pinned) {
                                this.v = S5(ki6.L0(2131750813), "un1", qzcVar);
                            } else {
                                this.v = S5(ki6.L0(2131750891), "un1", qzcVar);
                            }
                        } else {
                            qzcVar = qzcVar3;
                            if (esbVar instanceof vtb) {
                                message2 = ((vtb) esbVar).message;
                                if ((s1(message2) instanceof TLRPC.TL_messageMediaPoll) && ((TLRPC.TL_messageMediaPoll) s1(message2)).poll.quiz) {
                                    this.v = S5(ki6.L0(2131750830), "un1", qzcVar);
                                } else {
                                    this.v = S5(ki6.L0(2131750831), "un1", qzcVar);
                                }
                            } else {
                                if (esbVar instanceof eub) {
                                    if (((eub) esbVar).new_value) {
                                        this.v = S5(ki6.L0(2131750819), "un1", qzcVar);
                                    } else {
                                        this.v = S5(ki6.L0(2131750820), "un1", qzcVar);
                                    }
                                } else if (esbVar instanceof ntb) {
                                    this.v = S5(ki6.L0(2131750829), "un1", qzcVar);
                                } else if (esbVar instanceof dub) {
                                    if (((dub) esbVar).value) {
                                        this.v = S5(ki6.L0(2131750817), "un1", qzcVar);
                                    } else {
                                        this.v = S5(ki6.L0(2131750818), "un1", qzcVar);
                                    }
                                } else if (esbVar instanceof aub) {
                                    if (((aub) esbVar).new_value) {
                                        this.v = S5(ki6.L0(2131750821), "un1", qzcVar);
                                    } else {
                                        this.v = S5(ki6.L0(2131750822), "un1", qzcVar);
                                    }
                                } else if (esbVar instanceof ysb) {
                                    message2 = ((ysb) esbVar).message;
                                    if (qzcVar == null || qzcVar.id != gj7.w1(i).R3) {
                                        this.v = S5(ki6.L0(2131750961), "un1", qzcVar);
                                    } else {
                                        this.v = ki6.L0(2131750961).replace("un1", n6f.r(qzcVar));
                                    }
                                } else {
                                    if (esbVar instanceof msb) {
                                        msb msbVar = (msb) esbVar;
                                        long j = msbVar.new_value;
                                        long j2 = msbVar.prev_value;
                                        tubVar2 = tubVar;
                                        if (tubVar2.megagroup) {
                                            if (j == 0) {
                                                tub O02 = gj7.w1(i).O0(Long.valueOf(j2));
                                                CharSequence S54 = S5(ki6.L0(2131750855), "un1", qzcVar);
                                                this.v = S54;
                                                this.v = S5(S54, "un2", O02);
                                            } else {
                                                tub O03 = gj7.w1(i).O0(Long.valueOf(j));
                                                CharSequence S55 = S5(ki6.L0(2131750980), "un1", qzcVar);
                                                this.v = S55;
                                                this.v = S5(S55, "un2", O03);
                                            }
                                        } else if (j == 0) {
                                            tub O04 = gj7.w1(i).O0(Long.valueOf(j2));
                                            CharSequence S56 = S5(ki6.L0(2131750854), "un1", qzcVar);
                                            this.v = S56;
                                            this.v = S5(S56, "un2", O04);
                                        } else {
                                            tub O05 = gj7.w1(i).O0(Long.valueOf(j));
                                            CharSequence S57 = S5(ki6.L0(2131750979), "un1", qzcVar);
                                            this.v = S57;
                                            this.v = S5(S57, "un2", O05);
                                        }
                                    } else {
                                        tubVar2 = tubVar;
                                        if (!(esbVar instanceof cub)) {
                                            if (esbVar instanceof fsb) {
                                                this.v = S5(ki6.L0(tubVar2.megagroup ? 2131750944 : 2131750949), "un1", qzcVar);
                                                message2 = new TLRPC.TL_message();
                                                message2.out = false;
                                                message2.unread = false;
                                                tic ticVar = new tic();
                                                message2.from_id = ticVar;
                                                ticVar.user_id = dsbVar.user_id;
                                                message2.peer_id = picVar;
                                                message2.date = dsbVar.date;
                                                fsb fsbVar = (fsb) dsbVar.action;
                                                message2.message = fsbVar.new_value;
                                                if (TextUtils.isEmpty(fsbVar.prev_value)) {
                                                    str2 = str;
                                                    message2.media = new TLRPC.TL_messageMediaEmpty();
                                                } else {
                                                    TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                                                    message2.media = tL_messageMediaWebPage;
                                                    tL_messageMediaWebPage.webpage = new k2d();
                                                    j2d j2dVar2 = message2.media.webpage;
                                                    j2dVar2.flags = 10;
                                                    str2 = str;
                                                    j2dVar2.display_url = str2;
                                                    j2dVar2.url = str2;
                                                    j2dVar2.site_name = ki6.L0(2131750890);
                                                    message2.media.webpage.description = ((fsb) dsbVar.action).prev_value;
                                                }
                                                dsbVar2 = dsbVar;
                                                str = str2;
                                            } else {
                                                if (esbVar instanceof TLRPC.TL_channelAdminLogEventActionChangeTheme) {
                                                    this.v = S5(ki6.L0(tubVar2.megagroup ? 2131750942 : 2131750947), "un1", qzcVar);
                                                    message = new TLRPC.TL_message();
                                                    message.out = false;
                                                    message.unread = false;
                                                    tic ticVar2 = new tic();
                                                    message.from_id = ticVar2;
                                                    ticVar2.user_id = dsbVar.user_id;
                                                    message.peer_id = picVar;
                                                    message.date = dsbVar.date;
                                                    TLRPC.TL_channelAdminLogEventActionChangeTheme tL_channelAdminLogEventActionChangeTheme = (TLRPC.TL_channelAdminLogEventActionChangeTheme) dsbVar.action;
                                                    message.message = tL_channelAdminLogEventActionChangeTheme.new_value;
                                                    if (TextUtils.isEmpty(tL_channelAdminLogEventActionChangeTheme.prev_value)) {
                                                        message.media = new TLRPC.TL_messageMediaEmpty();
                                                    } else {
                                                        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage2 = new TLRPC.TL_messageMediaWebPage();
                                                        message.media = tL_messageMediaWebPage2;
                                                        tL_messageMediaWebPage2.webpage = new k2d();
                                                        j2d j2dVar3 = message.media.webpage;
                                                        j2dVar3.flags = 10;
                                                        j2dVar3.display_url = str;
                                                        j2dVar3.url = str;
                                                        j2dVar3.site_name = ki6.L0(2131750889);
                                                        message.media.webpage.description = ((TLRPC.TL_channelAdminLogEventActionChangeTheme) dsbVar.action).prev_value;
                                                    }
                                                } else if (esbVar instanceof tsb) {
                                                    String str5 = ((tsb) esbVar).new_value;
                                                    boolean isEmpty = TextUtils.isEmpty(str5);
                                                    boolean z9 = tubVar2.megagroup;
                                                    if (isEmpty) {
                                                        this.v = S5(ki6.L0(z9 ? 2131750856 : 2131750859), "un1", qzcVar);
                                                    } else {
                                                        this.v = S5(ki6.L0(z9 ? 2131750981 : 2131750995), "un1", qzcVar);
                                                    }
                                                    TLRPC.Message tL_message3 = new TLRPC.TL_message();
                                                    tL_message3.out = false;
                                                    tL_message3.unread = false;
                                                    tic ticVar3 = new tic();
                                                    tL_message3.from_id = ticVar3;
                                                    ticVar3.user_id = dsbVar.user_id;
                                                    tL_message3.peer_id = picVar;
                                                    tL_message3.date = dsbVar.date;
                                                    if (TextUtils.isEmpty(str5)) {
                                                        tL_message3.message = str;
                                                    } else {
                                                        tL_message3.message = ss6.q(gj7.w1(i).S2, "/", str5, new StringBuilder("https://"));
                                                    }
                                                    TLRPC.TL_messageEntityUrl tL_messageEntityUrl = new TLRPC.TL_messageEntityUrl();
                                                    tL_messageEntityUrl.offset = 0;
                                                    tL_messageEntityUrl.length = tL_message3.message.length();
                                                    tL_message3.entities.add(tL_messageEntityUrl);
                                                    if (TextUtils.isEmpty(((tsb) dsbVar.action).prev_value)) {
                                                        tL_message3.media = new TLRPC.TL_messageMediaEmpty();
                                                    } else {
                                                        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage3 = new TLRPC.TL_messageMediaWebPage();
                                                        tL_message3.media = tL_messageMediaWebPage3;
                                                        tL_messageMediaWebPage3.webpage = new k2d();
                                                        j2d j2dVar4 = tL_message3.media.webpage;
                                                        j2dVar4.flags = 10;
                                                        j2dVar4.display_url = str;
                                                        j2dVar4.url = str;
                                                        j2dVar4.site_name = ki6.L0(2131750888);
                                                        tL_message3.media.webpage.description = "https://" + gj7.w1(i).S2 + "/" + ((tsb) dsbVar.action).prev_value;
                                                    }
                                                    str = str;
                                                    dsbVar2 = dsbVar;
                                                    message2 = tL_message3;
                                                } else {
                                                    if (esbVar instanceof btb) {
                                                        TLRPC.Message tL_message4 = new TLRPC.TL_message();
                                                        tL_message4.out = false;
                                                        tL_message4.unread = false;
                                                        tL_message4.peer_id = picVar;
                                                        tL_message4.date = dsbVar.date;
                                                        btb btbVar = (btb) dsbVar.action;
                                                        TLRPC.Message message6 = btbVar.new_message;
                                                        TLRPC.Message message7 = btbVar.prev_message;
                                                        if (message7 != null) {
                                                            tL_message4.reply_to = message7.reply_to;
                                                            tL_message4.id = message7.id;
                                                        } else if (message6 != null) {
                                                            tL_message4.reply_to = message6.reply_to;
                                                            tL_message4.id = message6.id;
                                                        }
                                                        if (message6 == null || (cicVar = message6.from_id) == null) {
                                                            tic ticVar4 = new tic();
                                                            tL_message4.from_id = ticVar4;
                                                            ticVar4.user_id = dsbVar.user_id;
                                                        } else {
                                                            tL_message4.from_id = cicVar;
                                                        }
                                                        if (s1(message6) == null || (s1(message6) instanceof TLRPC.TL_messageMediaEmpty) || (s1(message6) instanceof TLRPC.TL_messageMediaWebPage)) {
                                                            this.v = S5(ki6.L0(2131750937), "un1", qzcVar);
                                                            if (message6.action instanceof wcc) {
                                                                message6.media = new TLRPC.TL_messageMediaEmpty();
                                                                tL_message4 = message6;
                                                            } else {
                                                                tL_message4.message = message6.message;
                                                                tL_message4.entities = message6.entities;
                                                                TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage4 = new TLRPC.TL_messageMediaWebPage();
                                                                tL_message4.media = tL_messageMediaWebPage4;
                                                                tL_messageMediaWebPage4.webpage = new k2d();
                                                                tL_message4.media.webpage.site_name = ki6.L0(2131750893);
                                                                boolean isEmpty2 = TextUtils.isEmpty(message7.message);
                                                                TLRPC.MessageMedia messageMedia2 = tL_message4.media;
                                                                if (isEmpty2) {
                                                                    messageMedia2.webpage.description = ki6.L0(2131750894);
                                                                } else {
                                                                    messageMedia2.webpage.description = message7.message;
                                                                    arrayList2 = message7.entities;
                                                                    tL_message4.reply_markup = message6.reply_markup;
                                                                    j2dVar = tL_message4.media.webpage;
                                                                    if (j2dVar != null) {
                                                                        j2dVar.flags = 10;
                                                                        j2dVar.display_url = str;
                                                                        j2dVar.url = str;
                                                                    }
                                                                    str = str;
                                                                    message2 = tL_message4;
                                                                    dsbVar2 = dsbVar;
                                                                    arrayList3 = arrayList2;
                                                                }
                                                            }
                                                            arrayList2 = null;
                                                            tL_message4.reply_markup = message6.reply_markup;
                                                            j2dVar = tL_message4.media.webpage;
                                                            if (j2dVar != null) {
                                                            }
                                                            str = str;
                                                            message2 = tL_message4;
                                                            dsbVar2 = dsbVar;
                                                            arrayList3 = arrayList2;
                                                        } else {
                                                            boolean equals = TextUtils.equals(message6.message, message7.message);
                                                            TLRPC.MessageMedia s1 = s1(message6);
                                                            TLRPC.MessageMedia s12 = s1(message7);
                                                            if (s12 == null) {
                                                                i3 = 2131750894;
                                                                z4 = false;
                                                                z5 = true;
                                                            } else {
                                                                if (s1.getClass() == s12.getClass()) {
                                                                    TLRPC.Photo photo2 = s1.photo;
                                                                    if (photo2 == null || (photo = s12.photo) == null) {
                                                                        i3 = 2131750894;
                                                                        messageMedia = s1;
                                                                    } else {
                                                                        i3 = 2131750894;
                                                                        messageMedia = photo2.id == photo.id ? s1 : messageMedia;
                                                                    }
                                                                    if (messageMedia.document == null || s12.document == null || s1(message6).document.id == s12.document.id) {
                                                                        z4 = false;
                                                                        z5 = false;
                                                                    }
                                                                } else {
                                                                    i3 = 2131750894;
                                                                }
                                                                z4 = true;
                                                                z5 = false;
                                                            }
                                                            if (z5) {
                                                                this.v = S5(ki6.L0(2131750999), "un1", qzcVar);
                                                            } else if (z4 && !equals) {
                                                                this.v = S5(ki6.L0(2131750938), "un1", qzcVar);
                                                            } else if (equals) {
                                                                this.v = S5(ki6.L0(2131750939), "un1", qzcVar);
                                                            } else {
                                                                this.v = S5(ki6.L0(2131750950), "un1", qzcVar);
                                                            }
                                                            TLRPC.MessageMedia s13 = s1(message6);
                                                            tL_message4.media = s13;
                                                            if (!equals) {
                                                                s13.webpage = new k2d();
                                                                tL_message4.media.webpage.site_name = ki6.L0(2131750895);
                                                                boolean isEmpty3 = TextUtils.isEmpty(message7.message);
                                                                TLRPC.MessageMedia messageMedia3 = tL_message4.media;
                                                                if (isEmpty3) {
                                                                    messageMedia3.webpage.description = ki6.L0(i3);
                                                                } else {
                                                                    messageMedia3.webpage.description = message7.message;
                                                                    arrayList2 = message7.entities;
                                                                    tL_message4.reply_markup = message6.reply_markup;
                                                                    j2dVar = tL_message4.media.webpage;
                                                                    if (j2dVar != null) {
                                                                    }
                                                                    str = str;
                                                                    message2 = tL_message4;
                                                                    dsbVar2 = dsbVar;
                                                                    arrayList3 = arrayList2;
                                                                }
                                                            }
                                                            arrayList2 = null;
                                                            tL_message4.reply_markup = message6.reply_markup;
                                                            j2dVar = tL_message4.media.webpage;
                                                            if (j2dVar != null) {
                                                            }
                                                            str = str;
                                                            message2 = tL_message4;
                                                            dsbVar2 = dsbVar;
                                                            arrayList3 = arrayList2;
                                                        }
                                                        message3 = this.k;
                                                        if (message3 == null) {
                                                            message3 = new TLRPC.TL_messageService();
                                                            this.k = message3;
                                                        }
                                                        message3.message = this.v.toString();
                                                        this.k.from_id = new tic();
                                                        TLRPC.Message message8 = this.k;
                                                        message8.from_id.user_id = dsbVar2.user_id;
                                                        message8.date = dsbVar2.date;
                                                        int i17 = iArr[0];
                                                        iArr[0] = i17 + 1;
                                                        message8.id = i17;
                                                        this.T = dsbVar2.id;
                                                        message8.out = false;
                                                        message8.peer_id = new pic();
                                                        TLRPC.Message message9 = this.k;
                                                        message9.peer_id.channel_id = tubVar2.id;
                                                        message9.unread = false;
                                                        MediaController x = MediaController.x();
                                                        this.c3 = null;
                                                        message4 = !(message2 instanceof TLRPC.TL_messageEmpty) ? null : message2;
                                                        if (message4 == null) {
                                                            message4.out = false;
                                                            message4.realId = message4.id;
                                                            int i18 = iArr[0];
                                                            iArr[0] = i18 + 1;
                                                            message4.id = i18;
                                                            message4.flags &= -32769;
                                                            message4.dialog_id = -tubVar2.id;
                                                            if (dsbVar2.action instanceof ysb) {
                                                                i6 = message4.date;
                                                                message4.date = dsbVar2.date;
                                                            } else {
                                                                i6 = 0;
                                                            }
                                                            xa7 xa7Var = new xa7(this.K1, message4, (AbstractMap) null, (AbstractMap) null, true, true, this.T);
                                                            xa7Var.V = i6;
                                                            xa7Var.L1 = dsbVar2;
                                                            ub2 ub2Var = xa7Var.U;
                                                            ub2 ub2Var2 = ub2.y;
                                                            if (ub2Var != ub2Var2) {
                                                                if (x.H(xa7Var)) {
                                                                    xa7 xa7Var2 = x.y0;
                                                                    xa7Var.b0 = xa7Var2.b0;
                                                                    xa7Var.i0 = xa7Var2.i0;
                                                                }
                                                                str3 = str;
                                                                P(this.K1, dsbVar2, arrayList, hashMap, z);
                                                                if (z) {
                                                                    arrayList.add(0, xa7Var);
                                                                } else {
                                                                    arrayList.add(arrayList.size() - 1, xa7Var);
                                                                }
                                                            } else {
                                                                str3 = str;
                                                                this.U = ub2Var2;
                                                            }
                                                            if (arrayList3 != null) {
                                                                xa7Var.B1 = arrayList3;
                                                                iArr2 = null;
                                                                xa7Var.y = null;
                                                                xa7Var.p0();
                                                                if ((dsbVar2.action instanceof ysb) || this.U == ub2.y) {
                                                                    return;
                                                                }
                                                                P(this.K1, dsbVar2, arrayList, hashMap, z);
                                                                if (z) {
                                                                    arrayList.add(0, this);
                                                                } else {
                                                                    arrayList.add(arrayList.size() - 1, this);
                                                                }
                                                                if (this.v == null) {
                                                                    this.v = str3;
                                                                }
                                                                TextPaint textPaint = s1(this.k) instanceof TLRPC.TL_messageMediaGame ? aje.r2 : aje.i2;
                                                                int[] iArr3 = i() ? new int[1] : iArr2;
                                                                CharSequence o = nz3.o(this.v, textPaint.getFontMetricsInt(), iArr3);
                                                                this.v = o;
                                                                Spannable O5 = O5(o, textPaint.getFontMetricsInt());
                                                                this.v = O5;
                                                                if (iArr3 != null && iArr3[0] > 1) {
                                                                    R5(O5, iArr3);
                                                                }
                                                                I(iArr3);
                                                                a6();
                                                                x5();
                                                                l0();
                                                                if (x.H(this)) {
                                                                    xa7 xa7Var3 = x.y0;
                                                                    this.b0 = xa7Var3.b0;
                                                                    this.i0 = xa7Var3.i0;
                                                                }
                                                                o0(qzcVar);
                                                                this.S1 = true;
                                                                s0(false);
                                                                K();
                                                                return;
                                                            }
                                                        } else {
                                                            str3 = str;
                                                        }
                                                        iArr2 = null;
                                                        if (dsbVar2.action instanceof ysb) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    if (esbVar instanceof ksb) {
                                                        x7c x7cVar = ((ksb) esbVar).new_stickerset;
                                                        if (x7cVar == null || (x7cVar instanceof e8c)) {
                                                            this.v = S5(ki6.L0(2131750857), "un1", qzcVar);
                                                        } else {
                                                            this.v = S5(ki6.L0(2131750990), "un1", qzcVar);
                                                        }
                                                    } else if (esbVar instanceof rsb) {
                                                        x7c x7cVar2 = ((rsb) esbVar).new_stickerset;
                                                        if (x7cVar2 == null || (x7cVar2 instanceof e8c)) {
                                                            this.v = S5(ki6.L0(2131750852), "un1", qzcVar);
                                                        } else {
                                                            this.v = S5(ki6.L0(2131750972), "un1", qzcVar);
                                                        }
                                                    } else if (esbVar instanceof nsb) {
                                                        iub iubVar = ((nsb) esbVar).new_value;
                                                        if (iubVar instanceof kub) {
                                                            this.v = S5(ki6.L0(2131750853), "un1", qzcVar);
                                                        } else {
                                                            this.v = S5(ki6.Y(2131750978, "EventLogChangedLocation", ((jub) iubVar).address), "un1", qzcVar);
                                                        }
                                                    } else if (esbVar instanceof fub) {
                                                        int i19 = ((fub) esbVar).new_value;
                                                        if (i19 == 0) {
                                                            this.v = S5(ki6.L0(2131750816), "un1", qzcVar);
                                                        } else {
                                                            this.v = S5(ki6.Z(2131750815, i19 < 60 ? ki6.G(i19, "Seconds", new Object[0]) : i19 < 3600 ? ki6.G(i19 / 60, "Minutes", new Object[0]) : ki6.G((i19 / 60) / 60, "Hours", new Object[0])), "un1", qzcVar);
                                                        }
                                                    } else if (esbVar instanceof xtb) {
                                                        this.v = S5(ki6.L0(((xtb) esbVar).new_value ? 2131750825 : 2131750826), "un1", qzcVar);
                                                    } else if (esbVar instanceof utb) {
                                                        if (!pe2.T(tubVar2) || (tubVar2.megagroup && !tubVar2.gigagroup)) {
                                                            this.v = S5(ki6.L0(2131750832), "un1", qzcVar);
                                                        } else {
                                                            this.v = S5(ki6.L0(2131750833), "un1", qzcVar);
                                                        }
                                                    } else if (esbVar instanceof atb) {
                                                        if (!pe2.T(tubVar2) || (tubVar2.megagroup && !tubVar2.gigagroup)) {
                                                            this.v = S5(ki6.L0(2131750931), "un1", qzcVar);
                                                        } else {
                                                            this.v = S5(ki6.L0(2131750932), "un1", qzcVar);
                                                        }
                                                    } else if (esbVar instanceof mtb) {
                                                        long G13 = G1(((mtb) esbVar).participant.peer);
                                                        TLObject b24 = G13 > 0 ? gj7.w1(i).b2(Long.valueOf(G13)) : gj7.w1(i).O0(Long.valueOf(-G13));
                                                        CharSequence S58 = S5(ki6.L0(2131750811), "un1", qzcVar);
                                                        this.v = S58;
                                                        this.v = S5(S58, "un2", b24);
                                                    } else if (esbVar instanceof qtb) {
                                                        long G14 = G1(((qtb) esbVar).participant.peer);
                                                        TLObject b25 = G14 > 0 ? gj7.w1(i).b2(Long.valueOf(G14)) : gj7.w1(i).O0(Long.valueOf(-G14));
                                                        CharSequence S59 = S5(ki6.L0(2131750809), "un1", qzcVar);
                                                        this.v = S59;
                                                        this.v = S5(S59, "un2", b25);
                                                    } else if (esbVar instanceof ztb) {
                                                        if (((ztb) esbVar).join_muted) {
                                                            this.v = S5(ki6.L0(2131750810), "un1", qzcVar);
                                                        } else {
                                                            this.v = S5(ki6.L0(2131750812), "un1", qzcVar);
                                                        }
                                                    } else if (esbVar instanceof jtb) {
                                                        jtb jtbVar = (jtb) esbVar;
                                                        if (jtbVar.via_chatlist) {
                                                            this.v = S5(ki6.L0(pe2.V(tubVar2) ? 2131754607 : 2131754605), "un1", qzcVar);
                                                        } else {
                                                            this.v = S5(ki6.L0(pe2.V(tubVar2) ? 2131754608 : 2131754606), "un1", qzcVar);
                                                        }
                                                        xzb xzbVar = jtbVar.invite;
                                                        if (xzbVar != null && !TextUtils.isEmpty(xzbVar.link)) {
                                                            this.v = TextUtils.concat(this.v, " ", jtbVar.invite.link);
                                                        }
                                                    } else if (esbVar instanceof bub) {
                                                        bub bubVar = (bub) esbVar;
                                                        boolean z10 = pe2.T(tubVar2) && !tubVar2.megagroup;
                                                        if (bubVar.new_value) {
                                                            if (z10) {
                                                                this.v = S5(ki6.L0(2131754642), "un1", qzcVar);
                                                            } else {
                                                                this.v = S5(ki6.L0(2131754641), "un1", qzcVar);
                                                            }
                                                        } else if (z10) {
                                                            this.v = S5(ki6.L0(2131754644), "un1", qzcVar);
                                                        } else {
                                                            this.v = S5(ki6.L0(2131754643), "un1", qzcVar);
                                                        }
                                                    } else if (esbVar instanceof dtb) {
                                                        CharSequence S510 = S5(ki6.Z(2131754647, new Object[0]), "un1", qzcVar);
                                                        this.v = S510;
                                                        this.v = S5(S510, "un2", ((dtb) esbVar).invite);
                                                    } else if (esbVar instanceof ftb) {
                                                        ftb ftbVar = (ftb) esbVar;
                                                        CharSequence S511 = S5(ki6.Z(2131754561, ftbVar.invite.link), "un1", qzcVar);
                                                        this.v = S511;
                                                        this.v = S5(S511, "un2", ftbVar.invite);
                                                    } else if (esbVar instanceof etb) {
                                                        etb etbVar = (etb) esbVar;
                                                        String str6 = etbVar.prev_invite.link;
                                                        if (str6 == null || !str6.equals(etbVar.new_invite.link)) {
                                                            S52 = S5(ki6.Z(2131754646, new Object[0]), "un1", qzcVar);
                                                            this.v = S52;
                                                        } else {
                                                            S52 = S5(ki6.Z(2131754645, new Object[0]), "un1", qzcVar);
                                                            this.v = S52;
                                                        }
                                                        CharSequence S512 = S5(S52, "un2", etbVar.prev_invite);
                                                        this.v = S512;
                                                        this.v = S5(S512, "un3", etbVar.new_invite);
                                                    } else if (esbVar instanceof rtb) {
                                                        long G15 = G1(((rtb) esbVar).participant.peer);
                                                        TLObject b26 = G15 > 0 ? gj7.w1(i).b2(Long.valueOf(G15)) : gj7.w1(i).O0(Long.valueOf(-G15));
                                                        double H = pe2.H(r10.participant) / 100.0d;
                                                        CharSequence S513 = S5(ki6.Y(2131754494, "ActionVolumeChanged", Integer.valueOf((int) (H > 0.0d ? Math.max(H, 1.0d) : 0.0d))), "un1", qzcVar);
                                                        this.v = S513;
                                                        this.v = S5(S513, "un2", b26);
                                                    } else if (esbVar instanceof lsb) {
                                                        boolean z11 = tubVar2.megagroup;
                                                        int i20 = ((lsb) esbVar).new_value;
                                                        if (z11) {
                                                            if (i20 == 0) {
                                                                this.v = S5(ki6.L0(2131754531), "un1", qzcVar);
                                                            } else {
                                                                if (i20 > 86400) {
                                                                    c = 0;
                                                                    G = ki6.G(i20 / 86400, "Days", new Object[0]);
                                                                } else {
                                                                    c = 0;
                                                                    G = i20 >= 3600 ? ki6.G(i20 / 3600, "Hours", new Object[0]) : i20 >= 60 ? ki6.G(i20 / 60, "Minutes", new Object[0]) : ki6.G(i20, "Seconds", new Object[0]);
                                                                }
                                                                Object[] objArr = new Object[1];
                                                                objArr[c] = G;
                                                                this.v = S5(ki6.Z(2131754534, objArr), "un1", qzcVar);
                                                            }
                                                        } else if (i20 != 0) {
                                                            this.v = ki6.Y(2131754533, "ActionTTLChannelChanged", ki6.c0(i20));
                                                        } else {
                                                            this.v = ki6.L0(2131754532);
                                                        }
                                                    } else if (esbVar instanceof ktb) {
                                                        ktb ktbVar = (ktb) esbVar;
                                                        xzb xzbVar2 = ktbVar.invite;
                                                        if ((xzbVar2 == null || !"https://t.me/+PublicChat".equals(xzbVar2.link)) && !(ktbVar.invite instanceof a0c)) {
                                                            CharSequence S514 = S5(ki6.L0(2131748710), "un1", qzcVar);
                                                            this.v = S514;
                                                            CharSequence S515 = S5(S514, "un2", ktbVar.invite);
                                                            this.v = S515;
                                                            this.v = S5(S515, "un3", gj7.w1(i).b2(Long.valueOf(ktbVar.approved_by)));
                                                        } else {
                                                            CharSequence S516 = S5(ki6.L0(2131748709), "un1", qzcVar);
                                                            this.v = S516;
                                                            this.v = S5(S516, "un2", gj7.w1(i).b2(Long.valueOf(ktbVar.approved_by)));
                                                        }
                                                    } else if (esbVar instanceof ttb) {
                                                        message = ((ttb) esbVar).message;
                                                        this.v = S5(ki6.L0(2131750834), "un1", qzcVar);
                                                    } else if (esbVar instanceof gtb) {
                                                        gtb gtbVar = (gtb) esbVar;
                                                        if (gtbVar.user_id != dsbVar.user_id) {
                                                            qzc b27 = gj7.w1(i).b2(Long.valueOf(gtbVar.user_id));
                                                            if (!TextUtils.isEmpty(gtbVar.prev_rank) && !TextUtils.isEmpty(gtbVar.new_rank)) {
                                                                String Z = ki6.Z(2131750864, gtbVar.prev_rank, gtbVar.new_rank);
                                                                this.v = Z;
                                                                CharSequence S517 = S5(Z, "un1", qzcVar);
                                                                this.v = S517;
                                                                this.v = S5(S517, "un2", b27);
                                                            } else if (!TextUtils.isEmpty(gtbVar.prev_rank) || TextUtils.isEmpty(gtbVar.new_rank)) {
                                                                String Z2 = ki6.Z(2131750863, gtbVar.prev_rank);
                                                                this.v = Z2;
                                                                CharSequence S518 = S5(Z2, "un1", qzcVar);
                                                                this.v = S518;
                                                                this.v = S5(S518, "un2", b27);
                                                            } else {
                                                                String Z3 = ki6.Z(2131750865, gtbVar.new_rank);
                                                                this.v = Z3;
                                                                CharSequence S519 = S5(Z3, "un1", qzcVar);
                                                                this.v = S519;
                                                                this.v = S5(S519, "un2", b27);
                                                            }
                                                        } else if (!TextUtils.isEmpty(gtbVar.prev_rank) && !TextUtils.isEmpty(gtbVar.new_rank)) {
                                                            String Z4 = ki6.Z(2131750861, gtbVar.prev_rank, gtbVar.new_rank);
                                                            this.v = Z4;
                                                            this.v = S5(Z4, "un1", qzcVar);
                                                        } else if (!TextUtils.isEmpty(gtbVar.prev_rank) || TextUtils.isEmpty(gtbVar.new_rank)) {
                                                            String Z5 = ki6.Z(2131750860, gtbVar.prev_rank);
                                                            this.v = Z5;
                                                            this.v = S5(Z5, "un1", qzcVar);
                                                        } else {
                                                            String Z6 = ki6.Z(2131750862, gtbVar.new_rank);
                                                            this.v = Z6;
                                                            this.v = S5(Z6, "un1", qzcVar);
                                                        }
                                                    } else if (esbVar instanceof gsb) {
                                                        gsb gsbVar = (gsb) esbVar;
                                                        boolean z12 = (gsbVar.prev_value instanceof twb) && (gsbVar.new_value instanceof twb);
                                                        CharSequence f2 = f2(gsbVar.new_value);
                                                        if (z12) {
                                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(S5(ki6.Z(2131754574, "**new**"), "un1", qzcVar));
                                                            int indexOf = spannableStringBuilder.toString().indexOf("**new**");
                                                            if (indexOf > 0) {
                                                                spannableStringBuilder.replace(indexOf, indexOf + 7, f2);
                                                            }
                                                            this.v = spannableStringBuilder;
                                                        } else {
                                                            CharSequence f22 = f2(gsbVar.prev_value);
                                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(S5(ki6.Z(2131754575, "**old**", "**new**"), "un1", qzcVar));
                                                            int indexOf2 = spannableStringBuilder2.toString().indexOf("**old**");
                                                            if (indexOf2 > 0) {
                                                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 7, f22);
                                                            }
                                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("**new**");
                                                            if (indexOf3 > 0) {
                                                                spannableStringBuilder2.replace(indexOf3, indexOf3 + 7, f2);
                                                            }
                                                            this.v = spannableStringBuilder2;
                                                        }
                                                    } else if (esbVar instanceof usb) {
                                                        usb usbVar = (usb) esbVar;
                                                        ArrayList<String> arrayList4 = usbVar.prev_value;
                                                        ArrayList<String> arrayList5 = usbVar.new_value;
                                                        this.v = null;
                                                        if (arrayList4 != null && arrayList5 != null) {
                                                            if (arrayList5.size() + 1 == arrayList4.size()) {
                                                                int i21 = 0;
                                                                String str7 = null;
                                                                while (true) {
                                                                    if (i21 >= arrayList4.size()) {
                                                                        break;
                                                                    }
                                                                    String str8 = arrayList4.get(i21);
                                                                    if (!arrayList5.contains(str8)) {
                                                                        if (str7 != null) {
                                                                            str7 = null;
                                                                            break;
                                                                        }
                                                                        str7 = str8;
                                                                    }
                                                                    i21++;
                                                                }
                                                                if (str7 != null) {
                                                                    this.v = S5(ki6.Y(2131750964, "EventLogDeactivatedUsername", "@".concat(str7)), "un1", qzcVar);
                                                                }
                                                            } else if (arrayList4.size() + 1 == arrayList5.size()) {
                                                                int i22 = 0;
                                                                String str9 = null;
                                                                while (true) {
                                                                    if (i22 >= arrayList5.size()) {
                                                                        break;
                                                                    }
                                                                    String str10 = arrayList5.get(i22);
                                                                    if (!arrayList4.contains(str10)) {
                                                                        if (str9 != null) {
                                                                            str9 = null;
                                                                            break;
                                                                        }
                                                                        str9 = str10;
                                                                    }
                                                                    i22++;
                                                                }
                                                                if (str9 != null) {
                                                                    this.v = S5(ki6.Y(2131751001, "EventLogActivatedUsername", "@".concat(str9)), "un1", qzcVar);
                                                                }
                                                            }
                                                        }
                                                        if (this.v == null) {
                                                            this.v = S5(ki6.Y(2131750996, "EventLogChangeUsernames", n2(arrayList4), n2(arrayList5)), "un1", qzcVar);
                                                        }
                                                    } else if (esbVar instanceof ytb) {
                                                        if (((ytb) esbVar).new_value) {
                                                            this.v = S5(ki6.Y(2131750828, "EventLogSwitchToForum", new Object[0]), "un1", qzcVar);
                                                        } else {
                                                            this.v = S5(ki6.Y(2131750827, "EventLogSwitchToGroup", new Object[0]), "un1", qzcVar);
                                                        }
                                                    } else if (esbVar instanceof wsb) {
                                                        CharSequence S520 = S5(ki6.Y(2131750965, "EventLogCreateTopic", new Object[0]), "un1", qzcVar);
                                                        this.v = S520;
                                                        this.v = S5(S520, "un2", ((wsb) esbVar).topic);
                                                    } else if (esbVar instanceof ctb) {
                                                        ctb ctbVar = (ctb) esbVar;
                                                        TLRPC.ForumTopic forumTopic = ctbVar.prev_topic;
                                                        boolean z13 = forumTopic instanceof TLRPC.TL_forumTopic;
                                                        if (z13) {
                                                            TLRPC.ForumTopic forumTopic2 = ctbVar.new_topic;
                                                            if (forumTopic2 instanceof TLRPC.TL_forumTopic) {
                                                                boolean z14 = ((TLRPC.TL_forumTopic) forumTopic).hidden;
                                                                boolean z15 = ((TLRPC.TL_forumTopic) forumTopic2).hidden;
                                                                if (z14 != z15) {
                                                                    this.v = S5(ki6.L0(z15 ? 2131743468 : 2131743454), "%s", qzcVar);
                                                                }
                                                            }
                                                        }
                                                        if (z13) {
                                                            TLRPC.ForumTopic forumTopic3 = ctbVar.new_topic;
                                                            if (forumTopic3 instanceof TLRPC.TL_forumTopic) {
                                                                boolean z16 = ((TLRPC.TL_forumTopic) forumTopic).closed;
                                                                boolean z17 = ((TLRPC.TL_forumTopic) forumTopic3).closed;
                                                                if (z16 != z17) {
                                                                    if (z17) {
                                                                        S5 = S5(ki6.L0(2131750966), "%s", qzcVar);
                                                                        this.v = S5;
                                                                    } else {
                                                                        S5 = S5(ki6.L0(2131750848), "%s", qzcVar);
                                                                        this.v = S5;
                                                                    }
                                                                    this.v = S5(S5, "un2", ctbVar.new_topic);
                                                                }
                                                            }
                                                        }
                                                        CharSequence S521 = S5(ki6.L0(2131750951), "un1", qzcVar);
                                                        this.v = S521;
                                                        CharSequence S522 = S5(S521, "un2", ctbVar.prev_topic);
                                                        this.v = S522;
                                                        this.v = S5(S522, "un3", ctbVar.new_topic);
                                                    } else if (esbVar instanceof zsb) {
                                                        CharSequence S523 = S5(ki6.L0(2131750962), "un1", qzcVar);
                                                        this.v = S523;
                                                        this.v = S5(S523, "un2", ((zsb) esbVar).topic);
                                                    } else if (esbVar instanceof stb) {
                                                        stb stbVar = (stb) esbVar;
                                                        TLRPC.ForumTopic forumTopic4 = stbVar.new_topic;
                                                        if ((forumTopic4 instanceof TLRPC.TL_forumTopic) && ((TLRPC.TL_forumTopic) forumTopic4).pinned) {
                                                            CharSequence S524 = S5(ki6.Y(2131750892, "EventLogPinTopic", new Object[0]), "un1", qzcVar);
                                                            this.v = S524;
                                                            this.v = S5(S524, "un2", stbVar.new_topic);
                                                        } else {
                                                            CharSequence S525 = S5(ki6.Y(2131750814, "EventLogUnpinTopic", new Object[0]), "un1", qzcVar);
                                                            this.v = S525;
                                                            this.v = S5(S525, "un2", stbVar.new_topic);
                                                        }
                                                    } else if (esbVar instanceof wtb) {
                                                        this.v = S5(((wtb) esbVar).new_value ? ki6.L0(2131750933) : ki6.L0(2131750952), "un1", qzcVar);
                                                    } else if (esbVar instanceof isb) {
                                                        boolean V = pe2.V(tubVar2);
                                                        isb isbVar = (isb) dsbVar.action;
                                                        int i23 = V ? 2131750994 : 2131750993;
                                                        int i24 = isbVar.prev_value;
                                                        int[][] iArr4 = sd0.L;
                                                        this.v = S5(ki6.Z(i23, ki6.M0(new int[]{2131751935, 2131751940, 2131751931, 2131751941, 2131751942, 2131751943, 2131751936}[i24 % 7], null).toLowerCase(), ki6.M0(new int[]{2131751935, 2131751940, 2131751931, 2131751941, 2131751942, 2131751943, 2131751936}[isbVar.new_value % 7], null).toLowerCase()), "un1", qzcVar);
                                                    } else if (esbVar instanceof osb) {
                                                        boolean V2 = pe2.V(tubVar2);
                                                        osb osbVar = (osb) dsbVar.action;
                                                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ki6.L0(V2 ? 2131750976 : 2131750975));
                                                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                                                        if ((osbVar.prev_value.flags & 1) != 0) {
                                                            spannableStringBuilder4.append((CharSequence) "c");
                                                            str = str;
                                                            i2 = i;
                                                            qc8 qc8Var = new qc8(false, i2, osbVar.prev_value.color);
                                                            qc8Var.a(nm.M(18.0f));
                                                            spannableStringBuilder4.setSpan(qc8Var, spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                                                        } else {
                                                            str = str;
                                                            i2 = i;
                                                        }
                                                        if ((osbVar.prev_value.flags & 2) != 0) {
                                                            if (spannableStringBuilder4.length() > 0) {
                                                                spannableStringBuilder4.append((CharSequence) ", ");
                                                            }
                                                            spannableStringBuilder4.append((CharSequence) "e");
                                                            spannableStringBuilder4.setSpan(new nn(osbVar.prev_value.background_emoji_id, aje.m2.getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                                                        }
                                                        if (spannableStringBuilder4.length() == 0) {
                                                            spannableStringBuilder4.append((CharSequence) ki6.L0(2131750936));
                                                        }
                                                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                                                        if ((osbVar.new_value.flags & 1) != 0) {
                                                            spannableStringBuilder5.append((CharSequence) "c");
                                                            qc8 qc8Var2 = new qc8(false, i2, osbVar.new_value.color);
                                                            qc8Var2.a(nm.M(18.0f));
                                                            spannableStringBuilder5.setSpan(qc8Var2, spannableStringBuilder5.length() - 1, spannableStringBuilder5.length(), 33);
                                                        }
                                                        if ((osbVar.new_value.flags & 2) != 0) {
                                                            if (spannableStringBuilder5.length() > 0) {
                                                                spannableStringBuilder5.append((CharSequence) ", ");
                                                            }
                                                            spannableStringBuilder5.append((CharSequence) "e");
                                                            spannableStringBuilder5.setSpan(new nn(osbVar.new_value.background_emoji_id, aje.m2.getFontMetricsInt()), spannableStringBuilder5.length() - 1, spannableStringBuilder5.length(), 33);
                                                        }
                                                        if (spannableStringBuilder5.length() == 0) {
                                                            spannableStringBuilder5.append((CharSequence) ki6.L0(2131750936));
                                                        }
                                                        this.v = S5(nm.L2(nm.L2(spannableStringBuilder3, spannableStringBuilder4, "%1$s"), spannableStringBuilder5, "%2$s"), "un1", qzcVar);
                                                    } else {
                                                        str = str;
                                                        if (esbVar instanceof qsb) {
                                                            boolean V3 = pe2.V(tubVar);
                                                            qsb qsbVar = (qsb) dsbVar.action;
                                                            SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(ki6.L0(V3 ? 2131750974 : 2131750973));
                                                            SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                                                            if ((qsbVar.prev_value.flags & 1) != 0) {
                                                                spannableStringBuilder7.append((CharSequence) "c");
                                                                qc8 qc8Var3 = new qc8(true, i, qsbVar.prev_value.color);
                                                                qc8Var3.a(nm.M(18.0f));
                                                                spannableStringBuilder7.setSpan(qc8Var3, spannableStringBuilder7.length() - 1, spannableStringBuilder7.length(), 33);
                                                            }
                                                            if ((qsbVar.prev_value.flags & 2) != 0) {
                                                                if (spannableStringBuilder7.length() > 0) {
                                                                    spannableStringBuilder7.append((CharSequence) ", ");
                                                                }
                                                                spannableStringBuilder7.append((CharSequence) "e");
                                                                spannableStringBuilder7.setSpan(new nn(qsbVar.prev_value.background_emoji_id, aje.m2.getFontMetricsInt()), spannableStringBuilder7.length() - 1, spannableStringBuilder7.length(), 33);
                                                            }
                                                            if (spannableStringBuilder7.length() == 0) {
                                                                spannableStringBuilder7.append((CharSequence) ki6.L0(2131750936));
                                                            }
                                                            SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                                                            if ((qsbVar.new_value.flags & 1) != 0) {
                                                                spannableStringBuilder8.append((CharSequence) "c");
                                                                qc8 qc8Var4 = new qc8(true, i, qsbVar.new_value.color);
                                                                qc8Var4.a(nm.M(18.0f));
                                                                spannableStringBuilder8.setSpan(qc8Var4, spannableStringBuilder8.length() - 1, spannableStringBuilder8.length(), 33);
                                                            }
                                                            if ((qsbVar.new_value.flags & 2) != 0) {
                                                                if (spannableStringBuilder8.length() > 0) {
                                                                    spannableStringBuilder8.append((CharSequence) ", ");
                                                                }
                                                                spannableStringBuilder8.append((CharSequence) "e");
                                                                spannableStringBuilder8.setSpan(new nn(qsbVar.new_value.background_emoji_id, aje.m2.getFontMetricsInt()), spannableStringBuilder8.length() - 1, spannableStringBuilder8.length(), 33);
                                                            }
                                                            if (spannableStringBuilder8.length() == 0) {
                                                                spannableStringBuilder8.append((CharSequence) ki6.L0(2131750936));
                                                            }
                                                            this.v = S5(nm.L2(nm.L2(spannableStringBuilder6, spannableStringBuilder7, "%1$s"), spannableStringBuilder8, "%2$s"), "un1", qzcVar);
                                                        } else {
                                                            if (esbVar instanceof jsb) {
                                                                boolean V4 = pe2.V(tubVar);
                                                                dsbVar2 = dsbVar;
                                                                jsb jsbVar = (jsb) dsbVar2.action;
                                                                if (jsbVar.prev_value instanceof TLRPC.TL_emojiStatusEmpty) {
                                                                    spannableString3 = new SpannableString(ki6.L0(2131750936));
                                                                    z2 = true;
                                                                } else {
                                                                    spannableString3 = new SpannableString("e");
                                                                    spannableString3.setSpan(new nn(fj3.f(jsbVar.prev_value), aje.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    z2 = false;
                                                                }
                                                                int g = fj3.g(jsbVar.new_value);
                                                                if (jsbVar.new_value instanceof TLRPC.TL_emojiStatusEmpty) {
                                                                    spannableString4 = new SpannableString(ki6.L0(2131750936));
                                                                } else {
                                                                    SpannableString spannableString5 = new SpannableString("e");
                                                                    spannableString5.setSpan(new nn(fj3.f(jsbVar.new_value), aje.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    spannableString4 = spannableString5;
                                                                }
                                                                SpannableStringBuilder L2 = nm.L2(nm.L2(new SpannableStringBuilder(ki6.L0(z2 ? g != 0 ? V4 ? 2131750988 : 2131750987 : V4 ? 2131750989 : 2131750982 : g != 0 ? V4 ? 2131750985 : 2131750984 : V4 ? 2131750986 : 2131750983)), spannableString3, "%1$s"), spannableString4, "%2$s");
                                                                this.v = S5(g != 0 ? nm.L2(L2, ki6.c0((int) ((g - dsbVar2.date) * 1.05f)), "%3$s") : L2, "un1", qzcVar);
                                                            } else {
                                                                dsbVar2 = dsbVar;
                                                                if (esbVar instanceof vsb) {
                                                                    vsb vsbVar = (vsb) esbVar;
                                                                    boolean V5 = pe2.V(tubVar);
                                                                    s1d s1dVar = vsbVar.new_value;
                                                                    if ((s1dVar instanceof x1d) && s1dVar.id == 0 && s1dVar.settings == null) {
                                                                        this.v = S5(ki6.L0(V5 ? 2131750850 : 2131750849), "un1", qzcVar);
                                                                    } else {
                                                                        ArrayList arrayList6 = new ArrayList();
                                                                        this.p0 = arrayList6;
                                                                        TLRPC.Document document = vsbVar.new_value.document;
                                                                        if (document != null) {
                                                                            arrayList6.addAll(document.thumbs);
                                                                            this.n0 = vsbVar.new_value.document;
                                                                        }
                                                                        this.v = S5(ki6.L0(V5 ? 2131750971 : 2131750970), "un1", qzcVar);
                                                                    }
                                                                } else if (esbVar instanceof hsb) {
                                                                    boolean V6 = pe2.V(tubVar);
                                                                    hsb hsbVar = (hsb) dsbVar2.action;
                                                                    this.v = S5(ki6.L0(V6 ? 2131750992 : 2131750991), "un1", qzcVar);
                                                                    if (hsbVar.prev_value == 0) {
                                                                        spannableString = new SpannableString(ki6.L0(2131750936));
                                                                    } else {
                                                                        spannableString = new SpannableString("e");
                                                                        spannableString.setSpan(new nn(hsbVar.prev_value, aje.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    }
                                                                    this.v = nm.L2(this.v, spannableString, "%1$s");
                                                                    if (hsbVar.new_value == 0) {
                                                                        spannableString2 = new SpannableString(ki6.L0(2131750936));
                                                                    } else {
                                                                        spannableString2 = new SpannableString("e");
                                                                        spannableString2.setSpan(new nn(hsbVar.new_value, aje.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    }
                                                                    this.v = nm.L2(this.v, spannableString2, "%2$s");
                                                                } else {
                                                                    this.v = "unsupported " + dsbVar2.action;
                                                                }
                                                            }
                                                            tubVar2 = tubVar;
                                                        }
                                                    }
                                                    str = str;
                                                    dsbVar2 = dsbVar;
                                                }
                                                str = str;
                                                message2 = message;
                                                dsbVar2 = dsbVar;
                                            }
                                            arrayList3 = null;
                                            message3 = this.k;
                                            if (message3 == null) {
                                            }
                                            message3.message = this.v.toString();
                                            this.k.from_id = new tic();
                                            TLRPC.Message message82 = this.k;
                                            message82.from_id.user_id = dsbVar2.user_id;
                                            message82.date = dsbVar2.date;
                                            int i172 = iArr[0];
                                            iArr[0] = i172 + 1;
                                            message82.id = i172;
                                            this.T = dsbVar2.id;
                                            message82.out = false;
                                            message82.peer_id = new pic();
                                            TLRPC.Message message92 = this.k;
                                            message92.peer_id.channel_id = tubVar2.id;
                                            message92.unread = false;
                                            MediaController x2 = MediaController.x();
                                            this.c3 = null;
                                            if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
                                            }
                                            if (message4 == null) {
                                            }
                                            iArr2 = null;
                                            if (dsbVar2.action instanceof ysb) {
                                            }
                                        } else if (((cub) esbVar).new_value) {
                                            this.v = S5(ki6.L0(2131750824), "un1", qzcVar);
                                        } else {
                                            this.v = S5(ki6.L0(2131750823), "un1", qzcVar);
                                        }
                                    }
                                    dsbVar2 = dsbVar;
                                }
                                dsbVar2 = dsbVar;
                                tubVar2 = tubVar;
                            }
                        }
                        dsbVar2 = dsbVar;
                        tubVar2 = tubVar;
                        arrayList3 = null;
                        message3 = this.k;
                        if (message3 == null) {
                        }
                        message3.message = this.v.toString();
                        this.k.from_id = new tic();
                        TLRPC.Message message822 = this.k;
                        message822.from_id.user_id = dsbVar2.user_id;
                        message822.date = dsbVar2.date;
                        int i1722 = iArr[0];
                        iArr[0] = i1722 + 1;
                        message822.id = i1722;
                        this.T = dsbVar2.id;
                        message822.out = false;
                        message822.peer_id = new pic();
                        TLRPC.Message message922 = this.k;
                        message922.peer_id.channel_id = tubVar2.id;
                        message922.unread = false;
                        MediaController x22 = MediaController.x();
                        this.c3 = null;
                        if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
                        }
                        if (message4 == null) {
                        }
                        iArr2 = null;
                        if (dsbVar2.action instanceof ysb) {
                        }
                    }
                    message2 = null;
                    arrayList3 = null;
                    message3 = this.k;
                    if (message3 == null) {
                    }
                    message3.message = this.v.toString();
                    this.k.from_id = new tic();
                    TLRPC.Message message8222 = this.k;
                    message8222.from_id.user_id = dsbVar2.user_id;
                    message8222.date = dsbVar2.date;
                    int i17222 = iArr[0];
                    iArr[0] = i17222 + 1;
                    message8222.id = i17222;
                    this.T = dsbVar2.id;
                    message8222.out = false;
                    message8222.peer_id = new pic();
                    TLRPC.Message message9222 = this.k;
                    message9222.peer_id.channel_id = tubVar2.id;
                    message9222.unread = false;
                    MediaController x222 = MediaController.x();
                    this.c3 = null;
                    if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
                    }
                    if (message4 == null) {
                    }
                    iArr2 = null;
                    if (dsbVar2.action instanceof ysb) {
                    }
                }
            }
            TLRPC.TL_message tL_message5 = new TLRPC.TL_message();
            this.k = tL_message5;
            tL_message5.realId = -1;
            long G16 = G1(channelParticipant.peer);
            qzc b28 = G16 > 0 ? gj7.w1(i).b2(Long.valueOf(G16)) : gj7.w1(i).b2(Long.valueOf(-G16));
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantCreator) || !(channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) {
                TLRPC.TL_chatAdminRights tL_chatAdminRights = channelParticipant.admin_rights;
                TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant2.admin_rights;
                tL_chatAdminRights = tL_chatAdminRights == null ? new TLRPC.TL_chatAdminRights() : tL_chatAdminRights;
                tL_chatAdminRights2 = tL_chatAdminRights2 == null ? new TLRPC.TL_chatAdminRights() : tL_chatAdminRights2;
                String L03 = tL_chatAdminRights2.other ? ki6.L0(2131750872) : ki6.L0(2131750887);
                StringBuilder sb5 = new StringBuilder(String.format(L03, m2(b28, this.k.entities, L03.indexOf("%1$s"))));
                sb5.append("\n");
                if (!TextUtils.equals(channelParticipant.rank, channelParticipant2.rank)) {
                    if (TextUtils.isEmpty(channelParticipant2.rank)) {
                        sb5.append("\n- ");
                        sb5.append(ki6.L0(2131750868));
                    } else {
                        sb5.append("\n+ ");
                        sb5.append(ki6.Y(2131750866, "EventLogPromotedTitle", channelParticipant2.rank));
                    }
                }
                if (tL_chatAdminRights.change_info != tL_chatAdminRights2.change_info) {
                    sb5.append('\n');
                    sb5.append(tL_chatAdminRights2.change_info ? '+' : '-');
                    sb5.append(' ');
                    tubVar2 = tubVar;
                    sb5.append(ki6.L0(tubVar2.megagroup ? 2131750882 : 2131750883));
                } else {
                    tubVar2 = tubVar;
                }
                if (!tubVar2.megagroup) {
                    if (tL_chatAdminRights.post_messages != tL_chatAdminRights2.post_messages) {
                        sb5.append('\n');
                        ss6.w(sb5, tL_chatAdminRights2.post_messages ? '+' : '-', ' ', 2131750870);
                    }
                    if (tL_chatAdminRights.edit_messages != tL_chatAdminRights2.edit_messages) {
                        sb5.append('\n');
                        ss6.w(sb5, tL_chatAdminRights2.edit_messages ? '+' : '-', ' ', 2131750879);
                    }
                }
                if (tL_chatAdminRights.post_stories != tL_chatAdminRights2.post_stories) {
                    sb5.append('\n');
                    ss6.w(sb5, tL_chatAdminRights2.post_stories ? '+' : '-', ' ', 2131750869);
                }
                if (tL_chatAdminRights.edit_stories != tL_chatAdminRights2.edit_stories) {
                    sb5.append('\n');
                    ss6.w(sb5, tL_chatAdminRights2.edit_stories ? '+' : '-', ' ', 2131750877);
                }
                if (tL_chatAdminRights.delete_stories != tL_chatAdminRights2.delete_stories) {
                    sb5.append('\n');
                    ss6.w(sb5, tL_chatAdminRights2.delete_stories ? '+' : '-', ' ', 2131750880);
                }
                if (tL_chatAdminRights.delete_messages != tL_chatAdminRights2.delete_messages) {
                    sb5.append('\n');
                    ss6.w(sb5, tL_chatAdminRights2.delete_messages ? '+' : '-', ' ', 2131750881);
                }
                if (tL_chatAdminRights.add_admins != tL_chatAdminRights2.add_admins) {
                    sb5.append('\n');
                    ss6.w(sb5, tL_chatAdminRights2.add_admins ? '+' : '-', ' ', 2131750886);
                }
                if (tL_chatAdminRights.anonymous != tL_chatAdminRights2.anonymous) {
                    sb5.append('\n');
                    ss6.w(sb5, tL_chatAdminRights2.anonymous ? '+' : '-', ' ', 2131750867);
                }
                if (tubVar2.megagroup) {
                    if (tL_chatAdminRights.ban_users != tL_chatAdminRights2.ban_users) {
                        sb5.append('\n');
                        ss6.w(sb5, tL_chatAdminRights2.ban_users ? '+' : '-', ' ', 2131750884);
                    }
                    if (tL_chatAdminRights.manage_call != tL_chatAdminRights2.manage_call) {
                        sb5.append('\n');
                        ss6.w(sb5, tL_chatAdminRights2.manage_call ? '+' : '-', ' ', 2131750876);
                    }
                }
                if (tL_chatAdminRights.invite_users != tL_chatAdminRights2.invite_users) {
                    sb5.append('\n');
                    ss6.w(sb5, tL_chatAdminRights2.invite_users ? '+' : '-', ' ', 2131750885);
                }
                if (tubVar2.megagroup) {
                    if (tL_chatAdminRights.pin_messages != tL_chatAdminRights2.pin_messages) {
                        sb5.append('\n');
                        ss6.w(sb5, tL_chatAdminRights2.pin_messages ? '+' : '-', ' ', 2131750871);
                    }
                    if (tL_chatAdminRights.manage_ranks != tL_chatAdminRights2.manage_ranks) {
                        sb5.append('\n');
                        ss6.w(sb5, tL_chatAdminRights2.manage_ranks ? '+' : '-', ' ', 2131750878);
                    }
                    if (tL_chatAdminRights.manage_topics != tL_chatAdminRights2.manage_topics) {
                        sb5.append('\n');
                        ss6.w(sb5, tL_chatAdminRights2.manage_topics ? '+' : '-', ' ', 2131750874);
                    }
                }
                if (tL_chatAdminRights.manage_direct_messages != tL_chatAdminRights2.manage_direct_messages) {
                    sb5.append('\n');
                    ss6.w(sb5, tL_chatAdminRights2.manage_direct_messages ? '+' : '-', ' ', 2131750875);
                }
                if (tL_chatAdminRights.manage_welcome_messages != tL_chatAdminRights2.manage_welcome_messages) {
                    sb5.append('\n');
                    ss6.w(sb5, tL_chatAdminRights2.manage_welcome_messages ? '+' : '-', ' ', 2131750873);
                }
                sb = sb5;
            } else {
                String L04 = ki6.L0(2131750977);
                sb = new StringBuilder(String.format(L04, m2(b28, this.k.entities, L04.indexOf("%1$s"))));
                tubVar2 = tubVar;
            }
            this.v = sb.toString();
            message2 = null;
            arrayList3 = null;
            message3 = this.k;
            if (message3 == null) {
            }
            message3.message = this.v.toString();
            this.k.from_id = new tic();
            TLRPC.Message message82222 = this.k;
            message82222.from_id.user_id = dsbVar2.user_id;
            message82222.date = dsbVar2.date;
            int i172222 = iArr[0];
            iArr[0] = i172222 + 1;
            message82222.id = i172222;
            this.T = dsbVar2.id;
            message82222.out = false;
            message82222.peer_id = new pic();
            TLRPC.Message message92222 = this.k;
            message92222.peer_id.channel_id = tubVar2.id;
            message92222.unread = false;
            MediaController x2222 = MediaController.x();
            this.c3 = null;
            if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
            }
            if (message4 == null) {
            }
            iArr2 = null;
            if (dsbVar2.action instanceof ysb) {
            }
        }
        qzcVar = b2;
        str = "";
        tubVar2 = tubVar;
        message2 = null;
        arrayList3 = null;
        message3 = this.k;
        if (message3 == null) {
        }
        message3.message = this.v.toString();
        this.k.from_id = new tic();
        TLRPC.Message message822222 = this.k;
        message822222.from_id.user_id = dsbVar2.user_id;
        message822222.date = dsbVar2.date;
        int i1722222 = iArr[0];
        iArr[0] = i1722222 + 1;
        message822222.id = i1722222;
        this.T = dsbVar2.id;
        message822222.out = false;
        message822222.peer_id = new pic();
        TLRPC.Message message922222 = this.k;
        message922222.peer_id.channel_id = tubVar2.id;
        message922222.unread = false;
        MediaController x22222 = MediaController.x();
        this.c3 = null;
        if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
        }
        if (message4 == null) {
        }
        iArr2 = null;
        if (dsbVar2.action instanceof ysb) {
        }
    }

    public static boolean A(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        rjc rjcVar = tL_messageMediaPoll.results;
        if (rjcVar == null || rjcVar.results.isEmpty()) {
            return false;
        }
        ojc ojcVar = tL_messageMediaPoll.poll;
        if (!ojcVar.public_voters) {
            return false;
        }
        if (ojcVar.closed || ojcVar.creator) {
            return true;
        }
        return j5(tL_messageMediaPoll) && !tL_messageMediaPoll.poll.hide_results_until_close;
    }

    public static String A1(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && !documentAttribute.voice) {
                    String str = documentAttribute.performer;
                    return TextUtils.isEmpty(str) ? ki6.M0(2131753854, null) : str;
                }
            }
        }
        return ki6.M0(2131753854, null);
    }

    public static int C0(TLRPC.TL_messageMediaToDo tL_messageMediaToDo) {
        osc oscVar = tL_messageMediaToDo.todo;
        if (oscVar == null || oscVar.list == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < tL_messageMediaToDo.completions.size(); i2++) {
            lsc lscVar = tL_messageMediaToDo.completions.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 >= tL_messageMediaToDo.todo.list.size()) {
                    break;
                }
                if (tL_messageMediaToDo.todo.list.get(i3).id == lscVar.id) {
                    i++;
                    break;
                }
                i3++;
            }
        }
        return i;
    }

    public static String C1(TLRPC.Document document) {
        if (document == null) {
            return ki6.M0(2131753853, null);
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                String str = documentAttribute.title;
                if (str != null && !str.isEmpty()) {
                    return str;
                }
                String D = og4.D(document);
                return TextUtils.isEmpty(D) ? ki6.M0(2131753853, null) : D;
            }
        }
        String D2 = og4.D(document);
        return !TextUtils.isEmpty(D2) ? D2 : ki6.M0(2131753853, null);
    }

    public static boolean E(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        rjc rjcVar = tL_messageMediaPoll.results;
        if (rjcVar != null && !rjcVar.results.isEmpty() && !tL_messageMediaPoll.poll.revoting_disabled) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                if (tL_messageMediaPoll.results.results.get(i).chosen) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long E0(TLRPC.Message message) {
        cic cicVar;
        long j = message.dialog_id;
        if (j != 0 || (cicVar = message.peer_id) == null) {
            return j;
        }
        long j2 = cicVar.chat_id;
        if (j2 != 0) {
            long j3 = -j2;
            message.dialog_id = j3;
            return j3;
        }
        long j4 = cicVar.channel_id;
        if (j4 != 0) {
            long j5 = -j4;
            message.dialog_id = j5;
            return j5;
        }
        cic cicVar2 = message.from_id;
        if (cicVar2 == null || message.out || message.guestchat_via_from != null) {
            long j6 = cicVar.user_id;
            message.dialog_id = j6;
            return j6;
        }
        long j7 = cicVar2.user_id;
        message.dialog_id = j7;
        return j7;
    }

    public static boolean E3(zuf zufVar) {
        if (zufVar != null) {
            if (zufVar.e.equals("image/gif")) {
                return true;
            }
            if ("video/mp4".equals(zufVar.e)) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < zufVar.c.size(); i3++) {
                    TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) zufVar.c.get(i3);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeAnimated) && (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i = documentAttribute.w;
                        i2 = documentAttribute.h;
                    }
                }
                if (i <= 1280 && i2 <= 1280) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean F3(TLRPC.Document document, boolean z) {
        String str;
        if (document == null || (str = document.mime_type) == null) {
            return false;
        }
        return (str.equals("image/gif") && !z) || Z3(document);
    }

    public static void F5(TLRPC.Message message) {
        cic cicVar = message.from_id;
        if (cicVar == null) {
            message.flags &= -257;
        }
        if (cicVar == null) {
            message.flags &= -5;
        }
        if (message.reply_to == null) {
            message.flags &= -9;
        }
        if (message.media == null) {
            message.flags &= -513;
        }
        if (message.reply_markup == null) {
            message.flags &= -65;
        }
        if (message.replies == null) {
            message.flags &= -8388609;
        }
        if (message.reactions == null) {
            message.flags &= -1048577;
        }
    }

    public static CharSequence G() {
        if (B3 == null) {
            B3 = new SpannableStringBuilder("c");
            so2 so2Var = new so2(R.drawable.msg_folders_channels, 0);
            so2Var.L = 0.7f;
            so2Var.M = 0.7f;
            B3.setSpan(so2Var, 0, 1, 33);
        }
        return B3;
    }

    public static long G1(cic cicVar) {
        long j;
        if (cicVar == null) {
            return 0L;
        }
        if (cicVar instanceof ric) {
            j = cicVar.chat_id;
        } else {
            if (!(cicVar instanceof pic)) {
                return cicVar.user_id;
            }
            j = cicVar.channel_id;
        }
        return -j;
    }

    public static boolean G3(TLRPC.Message message) {
        if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return F3(s1(message).webpage.document, false);
        }
        if (s1(message) != null) {
            if (F3(s1(message).document, message.grouped_id != 0)) {
                return true;
            }
        }
        return false;
    }

    public static boolean G4(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker) {
                    return "image/webp".equals(document.mime_type) || "video/webm".equals(document.mime_type);
                }
            }
        }
        return false;
    }

    public static TLRPC.Photo H1(TLRPC.Message message) {
        ylc ylcVar;
        if (message != null && (ylcVar = message.rich_message) != null) {
            return X(ylcVar, TL_iv.pageBlockGroup.unwrap(ylcVar.blocks));
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return s1(message).webpage.photo;
        }
        if (s1(message) != null) {
            return s1(message).photo;
        }
        return null;
    }

    public static boolean H4(TLRPC.Document document) {
        x7c x7cVar;
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) && (x7cVar = documentAttribute.stickerset) != null && !(x7cVar instanceof e8c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence H5(int i, long j) {
        if (j >= 0) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
            return b2 != null ? nm.E2(n6f.r(b2)) : "";
        }
        tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            return new SpannableStringBuilder(pe2.V(O0) ? G() : v2()).append((CharSequence) " ").append((CharSequence) nm.E2(O0.title));
        }
        return "";
    }

    public static boolean I4(TLRPC.Message message) {
        return s1(message) != null && G4(s1(message).document);
    }

    public static CharSequence I5(int i, cic cicVar, boolean z) {
        tub O0;
        if (cicVar instanceof tic) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(cicVar.user_id));
            return b2 != null ? z ? new SpannableStringBuilder(w6()).append((CharSequence) " ").append((CharSequence) n6f.r(b2)) : n6f.r(b2) : "";
        }
        if (cicVar instanceof ric) {
            tub O02 = gj7.w1(i).O0(Long.valueOf(cicVar.chat_id));
            if (O02 == null) {
                return "";
            }
            if (z) {
                return new SpannableStringBuilder(pe2.V(O02) ? G() : v2()).append((CharSequence) " ").append((CharSequence) O02.title);
            }
            return O02.title;
        }
        if (!(cicVar instanceof pic) || (O0 = gj7.w1(i).O0(Long.valueOf(cicVar.channel_id))) == null) {
            return "";
        }
        if (z) {
            return new SpannableStringBuilder(pe2.V(O0) ? G() : v2()).append((CharSequence) " ").append((CharSequence) O0.title);
        }
        return O0.title;
    }

    public static TLRPC.Document J0(TLRPC.Message message) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        ylc ylcVar;
        if (message != null && (ylcVar = message.rich_message) != null) {
            return b0(ylcVar, TL_iv.pageBlockGroup.unwrap(ylcVar.blocks));
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return s1(message).webpage.document;
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaGame) {
            return s1(message).game.document;
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaStory) {
            TL_stories.StoryItem storyItem = ((TLRPC.TL_messageMediaStory) s1(message)).storyItem;
            if (storyItem != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                return document;
            }
        } else if (s1(message) instanceof TLRPC.TL_messageMediaPaidMedia) {
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) s1(message);
            if (tL_messageMediaPaidMedia.extended_media.size() == 1 && (tL_messageMediaPaidMedia.extended_media.get(0) instanceof ffc)) {
                return ((ffc) tL_messageMediaPaidMedia.extended_media.get(0)).media.document;
            }
        }
        if (s1(message) != null) {
            return s1(message).document;
        }
        return null;
    }

    public static pjc J1(TLRPC.TL_messageMediaPoll tL_messageMediaPoll, byte[] bArr) {
        rjc rjcVar = tL_messageMediaPoll.results;
        if (rjcVar == null || rjcVar.results.isEmpty()) {
            return null;
        }
        int size = tL_messageMediaPoll.results.results.size();
        for (int i = 0; i < size; i++) {
            pjc pjcVar = tL_messageMediaPoll.results.results.get(i);
            if (Arrays.equals(pjcVar.option, bArr)) {
                return pjcVar;
            }
        }
        return null;
    }

    public static boolean J2(TLRPC.Message message) {
        if (message == null || !message.transcribed || TextUtils.isEmpty(message.message)) {
            return false;
        }
        return e5(message) || v4(message);
    }

    public static boolean J5(p5c p5cVar, p5c p5cVar2) {
        if (p5cVar == null) {
            if (p5cVar2 == null) {
                return true;
            }
        } else if (p5cVar2 != null) {
            return ((p5cVar instanceof v5c) && (p5cVar2 instanceof v5c)) ? p5cVar.chat_id == p5cVar2.chat_id : ((p5cVar instanceof r5c) && (p5cVar2 instanceof r5c)) ? p5cVar.channel_id == p5cVar2.channel_id : ((p5cVar instanceof z5c) && (p5cVar2 instanceof z5c)) ? p5cVar.user_id == p5cVar2.user_id : (p5cVar instanceof y5c) && (p5cVar2 instanceof y5c);
        }
        return false;
    }

    public static double K0(TLRPC.Document document) {
        if (document == null) {
            return 0.0d;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                return documentAttribute.duration;
            }
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                return documentAttribute.duration;
            }
        }
        return 0.0d;
    }

    public static TLRPC.VideoSize K1(TLRPC.Document document) {
        if (document != null && document.thumbs != null) {
            for (int i = 0; i < document.video_thumbs.size(); i++) {
                if ("f".equals(document.video_thumbs.get(i).type)) {
                    return document.video_thumbs.get(i);
                }
            }
        }
        return null;
    }

    public static boolean K5(cic cicVar, cic cicVar2) {
        if (cicVar == null) {
            if (cicVar2 == null) {
                return true;
            }
        } else if (cicVar2 != null) {
            return ((cicVar instanceof ric) && (cicVar2 instanceof ric)) ? cicVar.chat_id == cicVar2.chat_id : ((cicVar instanceof pic) && (cicVar2 instanceof pic)) ? cicVar.channel_id == cicVar2.channel_id : (cicVar instanceof tic) && (cicVar2 instanceof tic) && cicVar.user_id == cicVar2.user_id;
        }
        return false;
    }

    public static SpannableStringBuilder M(boolean z) {
        String str;
        int i;
        if (z) {
            str = "✅";
            i = R.drawable.iv_checkbox_on;
        } else {
            str = "☑️";
            i = R.drawable.iv_checkbox_off;
        }
        return i6(i, str);
    }

    public static int M1(int i, TLRPC.Message message) {
        p99 d;
        if (message == null) {
            return 0;
        }
        if ((message.flags & TLObject.FLAG_30) != 0) {
            return message.quick_reply_shortcut_id;
        }
        q6c q6cVar = message.quick_reply_shortcut;
        if (q6cVar instanceof s6c) {
            return ((s6c) q6cVar).shortcut_id;
        }
        String O1 = O1(message);
        if (O1 == null || (d = q99.f(i).d(O1)) == null) {
            return 0;
        }
        return d.a;
    }

    public static TLRPC.TL_textWithEntities M5(TLRPC.TL_textWithEntities tL_textWithEntities) {
        if (tL_textWithEntities == null) {
            return null;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
        tL_textWithEntities2.text = tL_textWithEntities.text;
        for (int i = 0; i < tL_textWithEntities.entities.size(); i++) {
            TLRPC.MessageEntity messageEntity = tL_textWithEntities.entities.get(i);
            if (!(messageEntity instanceof TLRPC.TL_messageEntityUrl) && !(messageEntity instanceof TLRPC.TL_messageEntityTextUrl)) {
                tL_textWithEntities2.entities.add(messageEntity);
            }
        }
        return tL_textWithEntities2;
    }

    public static boolean N(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() >= 2 && charSequence.length() <= 20480) {
            int length = charSequence.length();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            char c = 0;
            while (i < length) {
                char charAt = charSequence.charAt(i);
                if (charAt >= '0' && charAt <= '9') {
                    i2++;
                    if (i2 >= 6) {
                        return true;
                    }
                    i3 = 0;
                    i4 = 0;
                } else if (charAt == ' ' || i2 <= 0) {
                    i2 = 0;
                }
                if ((charAt != '@' && charAt != '#' && charAt != '/' && charAt != '$') || i != 0) {
                    if (i != 0) {
                        int i5 = i - 1;
                        if (charSequence.charAt(i5) != ' ') {
                            if (charSequence.charAt(i5) == '\n') {
                            }
                        }
                    }
                    if (charAt == ':') {
                        if (i3 == 0) {
                            i3 = 1;
                        }
                        i3 = 0;
                    } else if (charAt != '/') {
                        if (charAt == '.') {
                            if (i4 == 0 && c != ' ') {
                                i4++;
                            }
                        } else if (charAt != ' ' && c == '.' && i4 == 1) {
                            return true;
                        }
                        i4 = 0;
                    } else {
                        if (i3 == 2) {
                            return true;
                        }
                        if (i3 == 1) {
                            i3++;
                        }
                        i3 = 0;
                    }
                    i++;
                    c = charAt;
                }
                return true;
            }
        }
        return false;
    }

    public static TLRPC.VideoSize N0(TLRPC.Document document) {
        if (document == null || document.video_thumbs.isEmpty()) {
            return null;
        }
        return document.video_thumbs.get(0);
    }

    public static int N1(TLRPC.Message message) {
        if (message == null) {
            return 0;
        }
        if ((message.flags & TLObject.FLAG_30) != 0) {
            return message.quick_reply_shortcut_id;
        }
        q6c q6cVar = message.quick_reply_shortcut;
        if (q6cVar instanceof s6c) {
            return ((s6c) q6cVar).shortcut_id;
        }
        return 0;
    }

    public static boolean N4(xa7 xa7Var) {
        if (xa7Var == null) {
            return false;
        }
        TLRPC.Message message = xa7Var.k;
        return (message instanceof TLRPC.TL_messageService) && (((TLRPC.TL_messageService) message).action instanceof hcc);
    }

    public static void N5(CharSequence charSequence) {
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            for (URLSpan uRLSpan : (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class)) {
                if (!(uRLSpan instanceof gt4)) {
                    spannable.removeSpan(uRLSpan);
                }
            }
        }
    }

    public static TLRPC.Document O0(j2d j2dVar, long j) {
        if (j2dVar.cached_page == null) {
            return null;
        }
        TLRPC.Document document = j2dVar.document;
        if (document != null && document.id == j) {
            return document;
        }
        for (int i = 0; i < j2dVar.cached_page.documents.size(); i++) {
            TLRPC.Document document2 = j2dVar.cached_page.documents.get(i);
            if (document2.id == j) {
                return document2;
            }
        }
        return null;
    }

    public static String O1(TLRPC.Message message) {
        if (message == null) {
            return null;
        }
        q6c q6cVar = message.quick_reply_shortcut;
        if (q6cVar instanceof r6c) {
            return ((r6c) q6cVar).shortcut;
        }
        return null;
    }

    public static boolean O4(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        n1(document);
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) {
                x7c x7cVar = documentAttribute.stickerset;
                if ((x7cVar instanceof f8c) && x7cVar.id == 1269403972611866647L) {
                    return true;
                }
                return ((TLRPC.TL_documentAttributeCustomEmoji) documentAttribute).text_color;
            }
        }
        return false;
    }

    public static Spannable P5(CharSequence charSequence, ArrayList arrayList, Paint.FontMetricsInt fontMetricsInt, boolean z) {
        return Q5(charSequence, arrayList, fontMetricsInt, z, 1.2f, 0);
    }

    public static boolean Q4(xa7 xa7Var) {
        TLRPC.Message message;
        if (xa7Var == null || (message = xa7Var.k) == null) {
            return false;
        }
        ibc ibcVar = message.action;
        return (ibcVar instanceof yec) || (ibcVar instanceof zec);
    }

    public static Spannable Q5(CharSequence charSequence, ArrayList arrayList, Paint.FontMetricsInt fontMetricsInt, boolean z, float f, int i) {
        kz3 kz3Var;
        kz3 kz3Var2;
        kz3 kz3Var3 = null;
        if (charSequence == null) {
            return null;
        }
        Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
        if (arrayList != null) {
            int i2 = (fna.o() >= 2 ? 100 : 50) - i;
            kz3[] kz3VarArr = (kz3[]) spannableString.getSpans(0, spannableString.length(), kz3.class);
            int i3 = 0;
            while (i3 < arrayList.size() && i2 > 0) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i3);
                if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                    int i4 = 0;
                    while (i4 < kz3VarArr.length) {
                        kz3 kz3Var4 = kz3VarArr[i4];
                        if (kz3Var4 != null) {
                            int spanStart = spannableString.getSpanStart(kz3Var4);
                            int spanEnd = spannableString.getSpanEnd(kz3Var4);
                            int i5 = tL_messageEntityCustomEmoji.offset;
                            kz3Var2 = kz3Var3;
                            if (nm.D1(i5, tL_messageEntityCustomEmoji.length + i5, spanStart, spanEnd)) {
                                spannableString.removeSpan(kz3Var4);
                                kz3VarArr[i4] = kz3Var2;
                            }
                        } else {
                            kz3Var2 = kz3Var3;
                        }
                        i4++;
                        kz3Var3 = kz3Var2;
                    }
                    kz3Var = kz3Var3;
                    if (messageEntity.offset + messageEntity.length <= spannableString.length()) {
                        int i6 = messageEntity.offset;
                        nn[] nnVarArr = (nn[]) spannableString.getSpans(i6, messageEntity.length + i6, nn.class);
                        if (nnVarArr != null && nnVarArr.length > 0) {
                            for (nn nnVar : nnVarArr) {
                                spannableString.removeSpan(nnVar);
                            }
                        }
                        nn nnVar2 = tL_messageEntityCustomEmoji.document != null ? new nn(tL_messageEntityCustomEmoji.document, f, fontMetricsInt) : new nn(tL_messageEntityCustomEmoji.document_id, f, fontMetricsInt);
                        nnVar2.top = z;
                        int i7 = messageEntity.offset;
                        spannableString.setSpan(nnVar2, i7, messageEntity.length + i7, 33);
                        i2--;
                    }
                } else {
                    kz3Var = kz3Var3;
                }
                i3++;
                kz3Var3 = kz3Var;
            }
        }
        return spannableString;
    }

    public static boolean R3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) && documentAttribute.mask) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void S(Spanned spanned, ArrayList arrayList) {
        String str;
        int i;
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        ea9[] ea9VarArr = (ea9[]) spanned.getSpans(0, spanned.length(), ea9.class);
        int i2 = 0;
        while (true) {
            if (i2 >= ea9VarArr.length) {
                break;
            }
            ea9 ea9Var = ea9VarArr[i2];
            ea9Var.a.b = false;
            int spanStart = spanned.getSpanStart(ea9Var);
            int spanEnd = spanned.getSpanEnd(ea9VarArr[i2]);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (ea9VarArr[i2].a.e ? 16 : 1)));
            treeSet.add(Integer.valueOf(spanEnd));
            hashMap.put(Integer.valueOf(spanEnd), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanEnd)) ? ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue() : 0) | 2));
            i2++;
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int intValue = num.intValue();
            if (intValue >= 0 && intValue < spanned.length() && hashMap.containsKey(num)) {
                int intValue2 = ((Integer) hashMap.get(num)).intValue();
                if ((intValue2 & 17) != 0 && (intValue2 & 2) != 0 && spanned.charAt(intValue) != '\n' && (intValue - 1 <= 0 || spanned.charAt(i) != '\n')) {
                    it.remove();
                    hashMap.remove(num);
                }
            }
        }
        cm2[] cm2VarArr = (cm2[]) spanned.getSpans(0, spanned.length(), cm2.class);
        for (int i3 = 0; i3 < cm2VarArr.length; i3++) {
            int spanStart2 = spanned.getSpanStart(cm2VarArr[i3]);
            int spanEnd2 = spanned.getSpanEnd(cm2VarArr[i3]);
            treeSet.add(Integer.valueOf(spanStart2));
            hashMap.put(Integer.valueOf(spanStart2), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart2)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart2))).intValue() : 0) | 4));
            treeSet.add(Integer.valueOf(spanEnd2));
            hashMap.put(Integer.valueOf(spanEnd2), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanEnd2)) ? ((Integer) hashMap.get(Integer.valueOf(spanEnd2))).intValue() : 0) | 8));
        }
        Iterator it2 = treeSet.iterator();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        boolean z = false;
        int i7 = 0;
        while (it2.hasNext()) {
            Integer num2 = (Integer) it2.next();
            int intValue3 = num2.intValue();
            int intValue4 = ((Integer) hashMap.get(num2)).intValue();
            if (i6 != intValue3) {
                int i8 = intValue3 - 1;
                if (i8 >= 0 && i8 < spanned.length() && spanned.charAt(i8) == '\n') {
                    intValue3--;
                }
                int i9 = intValue3;
                if ((intValue4 & 8) == 0 || i5 >= cm2VarArr.length) {
                    str = null;
                } else {
                    str = cm2VarArr[i5].a;
                    i5++;
                }
                int i10 = i5;
                arrayList.add(new va7(i6, i9, i4 > 0, i7 > 0, z, str));
                i6 = i9 + 1;
                if (i6 >= spanned.length() || spanned.charAt(i9) != '\n') {
                    i6 = i9;
                }
                i5 = i10;
            }
            if ((intValue4 & 2) != 0) {
                i4--;
            }
            if ((intValue4 & 1) != 0 || (intValue4 & 16) != 0) {
                i4++;
                z = (intValue4 & 16) != 0;
            }
            if ((intValue4 & 8) != 0) {
                i7--;
            }
            if ((intValue4 & 4) != 0) {
                i7++;
            }
        }
        if (i6 < spanned.length()) {
            arrayList.add(new va7(i6, spanned.length(), i4 > 0, i7 > 0, z, null));
        }
    }

    public static boolean S2(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeCustomEmoji) {
                return true;
            }
        }
        return false;
    }

    public static CharSequence S5(CharSequence charSequence, String str, TLObject tLObject) {
        CharSequence charSequence2;
        String str2;
        String str3;
        TLObject tLObject2;
        int indexOf = TextUtils.indexOf(charSequence, str);
        if (indexOf < 0) {
            return charSequence;
        }
        TLObject tLObject3 = null;
        if (tLObject instanceof qzc) {
            qzc qzcVar = (qzc) tLObject;
            charSequence2 = n6f.r(qzcVar).replace('\n', ' ');
            str2 = String.valueOf(qzcVar.id);
        } else if (tLObject instanceof tub) {
            tub tubVar = (tub) tLObject;
            charSequence2 = tubVar.title.replace('\n', ' ');
            str2 = String.valueOf(-tubVar.id);
        } else if (tLObject instanceof s0c) {
            charSequence2 = ((s0c) tLObject).title.replace('\n', ' ');
            str2 = "game";
        } else {
            if (tLObject instanceof xzb) {
                xzb xzbVar = (xzb) tLObject;
                charSequence2 = xzbVar.link.replace('\n', ' ');
                str3 = "invite";
                tLObject2 = xzbVar;
            } else if (tLObject instanceof TLRPC.ForumTopic) {
                charSequence2 = kt4.j((TLRPC.ForumTopic) tLObject, null, null);
                str3 = "topic";
                tLObject2 = tLObject;
            } else {
                charSequence2 = "";
                str2 = "0";
            }
            String str4 = str3;
            tLObject3 = tLObject2;
            str2 = str4;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TextUtils.replace(charSequence, new String[]{str}, new CharSequence[]{charSequence2}));
        i3f i3fVar = new i3f(str2);
        i3fVar.c = tLObject3;
        spannableStringBuilder.setSpan(i3fVar, indexOf, charSequence2.length() + indexOf, 33);
        return spannableStringBuilder;
    }

    public static int T(int i) {
        return s3(i) ? i & (-1879048193) : i;
    }

    public static boolean T3(TLRPC.Message message, boolean z) {
        if (message == null || s1(message) == null || (s1(message) instanceof TLRPC.TL_messageMediaEmpty)) {
            return true;
        }
        return z && (s1(message) instanceof TLRPC.TL_messageMediaWebPage);
    }

    public static String V(TLRPC.Document document) {
        return W(document, "😀", null);
    }

    public static TLRPC.TL_documentAttributeVideo V1(TLRPC.Document document) {
        if (document != null && document.attributes != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeVideo) && documentAttribute.round_message) {
                    return (TLRPC.TL_documentAttributeVideo) documentAttribute;
                }
            }
        }
        return null;
    }

    public static boolean V2(TLRPC.Document document, boolean z) {
        if (document != null && (("application/x-tgsticker".equals(document.mime_type) && !document.thumbs.isEmpty()) || "application/x-tgsdice".equals(document.mime_type))) {
            if (z) {
                return true;
            }
            int size = document.attributes.size();
            for (int i = 0; i < size; i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                    return documentAttribute.stickerset instanceof h8c;
                }
                if (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int[] V5(TLRPC.Message message) {
        int i;
        int i2;
        ArrayList<ysc> arrayList = message.transcription_timestamps;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        String str = message.message;
        int length = str.length();
        while (length > 0 && Character.isWhitespace(str.charAt(length - 1))) {
            length--;
        }
        int size = arrayList.size() << 2;
        int[] iArr = new int[size];
        int i3 = -1;
        int i4 = -1;
        int i5 = 0;
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ysc yscVar = arrayList.get(i6);
            if (yscVar != null && (i = yscVar.offset) >= 0 && (i2 = yscVar.time_ms) >= i3 && i2 >= 0) {
                while (i < length && Character.isWhitespace(str.charAt(i))) {
                    i++;
                }
                if (i > i4 && i < length) {
                    if (i5 > 0) {
                        int i7 = i;
                        while (i7 > i4 + 1 && Character.isWhitespace(str.charAt(i7 - 1))) {
                            i7--;
                        }
                        iArr[i5 - 3] = i7;
                        iArr[i5 - 1] = yscVar.time_ms;
                    }
                    iArr[i5] = i;
                    iArr[i5 + 1] = length;
                    int i8 = i5 + 3;
                    int i9 = yscVar.time_ms;
                    iArr[i5 + 2] = i9;
                    i5 += 4;
                    iArr[i8] = i9 + 600;
                    i3 = i9;
                    i4 = i;
                }
            }
        }
        if (i5 == 0) {
            return null;
        }
        return i5 == size ? iArr : Arrays.copyOf(iArr, i5);
    }

    public static String W(TLRPC.Document document, String str, Integer num) {
        if (document != null) {
            int size = document.attributes.size();
            for (int i = 0; i < size; i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) || (documentAttribute instanceof TLRPC.TL_documentAttributeSticker)) {
                    if (num != null) {
                        TLRPC.TL_messages_stickerSet o0 = sy6.e0(num.intValue()).o0(documentAttribute.stickerset, true);
                        StringBuilder sb = new StringBuilder("");
                        if (o0 != null && o0.packs != null) {
                            for (int i2 = 0; i2 < o0.packs.size(); i2++) {
                                qrc qrcVar = o0.packs.get(i2);
                                if (qrcVar.documents.contains(Long.valueOf(document.id))) {
                                    sb.append(qrcVar.emoticon);
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(sb)) {
                            return sb.toString();
                        }
                    }
                    return documentAttribute.alt;
                }
            }
        }
        return str;
    }

    public static boolean W2(TLRPC.Message message) {
        boolean B = fj3.B(message.dialog_id);
        if ((!B || message.stickerVerified == 1) && s1(message) != null) {
            if (V2(s1(message).document, !B || message.out)) {
                return true;
            }
        }
        return false;
    }

    public static boolean W3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeAudio) {
                    return !r2.voice;
                }
            }
            if (!TextUtils.isEmpty(document.mime_type)) {
                String lowerCase = document.mime_type.toLowerCase();
                if (lowerCase.equals("audio/flac") || lowerCase.equals("audio/ogg") || lowerCase.equals("audio/opus") || lowerCase.equals("audio/x-opus+ogg") || (lowerCase.equals("application/octet-stream") && og4.D(document).endsWith(".opus"))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TLRPC.Photo X(ylc ylcVar, ArrayList arrayList) {
        if (arrayList != null && ylcVar != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                    ArrayList<TLRPC.Photo> arrayList2 = ylcVar.photos;
                    long j = ((TL_iv.pageBlockPhoto) pageBlock).photo_id;
                    Typeface typeface = nm.a;
                    if (arrayList2 != null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            TLRPC.Photo photo = arrayList2.get(i2);
                            if (photo != null && photo.id == j) {
                                return photo;
                            }
                        }
                    }
                    return null;
                }
                if (pageBlock instanceof TL_iv.pageBlockCollage) {
                    return X(ylcVar, ((TL_iv.pageBlockCollage) pageBlock).items);
                }
                if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                    return X(ylcVar, ((TL_iv.pageBlockSlideshow) pageBlock).items);
                }
            }
        }
        return null;
    }

    public static String X0(TLRPC.Message message) {
        TLRPC.PhotoSize y;
        if (s1(message) instanceof TLRPC.TL_messageMediaDocument) {
            return og4.t(null, J0(message));
        }
        if (!(s1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
            return (!(s1(message) instanceof TLRPC.TL_messageMediaWebPage) || s1(message).webpage == null) ? "" : og4.t(null, s1(message).webpage.document);
        }
        ArrayList<TLRPC.PhotoSize> arrayList = s1(message).photo.sizes;
        return (arrayList.size() <= 0 || (y = og4.y(arrayList, nm.b1(false), false, null, false)) == null) ? "" : og4.t(null, y);
    }

    public static boolean X3(TLRPC.Message message) {
        return s1(message) instanceof TLRPC.TL_messageMediaWebPage ? W3(s1(message).webpage.document) : s1(message) != null && W3(s1(message).document);
    }

    public static boolean X4(TLRPC.Document document) {
        int lastIndexOf;
        if (document != null) {
            String str = null;
            int i = 0;
            boolean z = false;
            int i2 = 0;
            int i3 = 0;
            boolean z2 = false;
            while (true) {
                if (i >= document.attributes.size()) {
                    if (str != null && (lastIndexOf = str.lastIndexOf(".")) >= 0) {
                        switch (str.substring(lastIndexOf + 1).toLowerCase().hashCode()) {
                            case -1535907675:
                            case -1422950858:
                            case -1253501876:
                            case -907685685:
                            case -788047292:
                            case -338481545:
                            case 3106:
                            case 3184:
                            case 3215:
                            case 3401:
                            case 3479:
                            case 3494:
                            case 3580:
                            case 3581:
                            case 3593:
                            case 3632:
                            case 3669:
                            case 3756:
                            case 3804:
                            case 96400:
                            case 96586:
                            case 96796:
                            case 96801:
                            case 96894:
                            case 97013:
                            case 97300:
                            case 97301:
                            case 97543:
                            case 98437:
                            case 98472:
                            case 98618:
                            case 98689:
                            case 98719:
                            case 98789:
                            case 98808:
                            case 98819:
                            case 99338:
                            case 99351:
                            case 99548:
                            case 99556:
                            case 99582:
                            case 99640:
                            case 99752:
                            case 100208:
                            case 100511:
                            case 100542:
                            case 100730:
                            case 100882:
                            case 100958:
                            case 101460:
                            case 101671:
                            case 101854:
                            case 102556:
                            case 102572:
                            case 103404:
                            case 103438:
                            case 103637:
                            case 103649:
                            case 104074:
                            case 104269:
                            case 104417:
                            case 104430:
                            case 104435:
                            case 104474:
                            case 104479:
                            case 104582:
                            case 104587:
                            case 104987:
                            case 105532:
                            case 105543:
                            case 105551:
                            case 106202:
                            case 106496:
                            case 107141:
                            case 107305:
                            case 107932:
                            case 107988:
                            case 107989:
                            case 108341:
                            case 108382:
                            case 108413:
                            case 108419:
                            case 108426:
                            case 108430:
                            case 108570:
                            case 109824:
                            case 109860:
                            case 110754:
                            case 110801:
                            case 110834:
                            case 110883:
                            case 110968:
                            case 110989:
                            case 111052:
                            case 111220:
                            case 111265:
                            case 111269:
                            case 111390:
                            case 111420:
                            case 111482:
                            case 111494:
                            case 112185:
                            case 112712:
                            case 112788:
                            case 112862:
                            case 113115:
                            case 113132:
                            case 113291:
                            case 113698:
                            case 113700:
                            case 113837:
                            case 113854:
                            case 114101:
                            case 114130:
                            case 114276:
                            case 114381:
                            case 114809:
                            case 114922:
                            case 114970:
                            case 115161:
                            case 115312:
                            case 115639:
                            case 116079:
                            case 116537:
                            case 116551:
                            case 116609:
                            case 117218:
                            case 117537:
                            case 117840:
                            case 117938:
                            case 118023:
                            case 118026:
                            case 118028:
                            case 118439:
                            case 118783:
                            case 118807:
                            case 118939:
                            case 120703:
                            case 3003834:
                            case 3016404:
                            case 3088960:
                            case 3213227:
                            case 3271912:
                            case 3358271:
                            case 3444044:
                            case 3446979:
                            case 3447940:
                            case 3524225:
                            case 3524692:
                            case 3526257:
                            case 3682393:
                            case 35379135:
                            case 114035747:
                                break;
                        }
                    }
                    if (z && (i2 > 1280 || i3 > 1280)) {
                        z = false;
                    }
                    if (fna.x0 && !z2 && "video/x-matroska".equals(document.mime_type)) {
                        z2 = true;
                    }
                    if (!z2 || z) {
                        break;
                    }
                    return true;
                }
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    if (documentAttribute.round_message) {
                        break;
                    }
                    i2 = documentAttribute.w;
                    i3 = documentAttribute.h;
                    z2 = true;
                } else if (documentAttribute instanceof TLRPC.TL_documentAttributeAnimated) {
                    z = true;
                } else if (documentAttribute instanceof TLRPC.TL_documentAttributeFilename) {
                    str = documentAttribute.file_name;
                }
                i++;
            }
        }
        return false;
    }

    public static TLRPC.PollAnswer Y(xa7 xa7Var, byte[] bArr) {
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll;
        ojc ojcVar;
        TLRPC.MessageMedia r1 = r1(xa7Var);
        if ((r1 instanceof TLRPC.TL_messageMediaPoll) && (ojcVar = (tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1).poll) != null && ojcVar.answers != null) {
            for (int i = 0; i < tL_messageMediaPoll.poll.answers.size(); i++) {
                TLRPC.PollAnswer pollAnswer = tL_messageMediaPoll.poll.answers.get(i);
                if (Arrays.equals(pollAnswer.option, bArr)) {
                    return pollAnswer;
                }
            }
        }
        return null;
    }

    public static String Y0(TLRPC.MessageMedia messageMedia) {
        j2d j2dVar;
        TLRPC.PhotoSize y;
        if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            return og4.t(null, messageMedia.document);
        }
        if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
            return (!(messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (j2dVar = messageMedia.webpage) == null) ? "" : og4.t(null, j2dVar.document);
        }
        ArrayList<TLRPC.PhotoSize> arrayList = messageMedia.photo.sizes;
        return (arrayList.size() <= 0 || (y = og4.y(arrayList, nm.b1(false), false, null, false)) == null) ? "" : og4.t(null, y);
    }

    public static long Y1(long j, TLRPC.Message message) {
        cic cicVar;
        cic cicVar2 = message.saved_peer_id;
        if (cicVar2 != null) {
            long j2 = cicVar2.chat_id;
            if (j2 == 0) {
                j2 = cicVar2.channel_id;
                if (j2 == 0) {
                    return cicVar2.user_id;
                }
            }
            return -j2;
        }
        if (message.from_id.user_id != j) {
            return 0L;
        }
        hfc hfcVar = message.fwd_from;
        if (hfcVar != null && (cicVar = hfcVar.saved_from_peer) != null) {
            return fj3.n(cicVar);
        }
        if ((hfcVar == null || hfcVar.from_id == null) && hfcVar != null) {
            return 2666000L;
        }
        return j;
    }

    public static boolean Y2(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji)) {
                return true;
            }
        }
        return false;
    }

    public static boolean Y4(TLRPC.Message message) {
        ylc ylcVar;
        if (message != null && (ylcVar = message.rich_message) != null) {
            return X4(b0(ylcVar, TL_iv.pageBlockGroup.unwrap(ylcVar.blocks)));
        }
        if (s1(message) == null || !a5(s1(message).document)) {
            return s1(message) instanceof TLRPC.TL_messageMediaWebPage ? X4(s1(message).webpage.document) : s1(message) != null && X4(s1(message).document);
        }
        return false;
    }

    public static int Z(int i, String str, String str2) {
        if (str == null || str2 == null) {
            return -1;
        }
        if (i == -1) {
            return str.indexOf(str2);
        }
        if (str2.length() + i < str.length() && str.startsWith(str2, i)) {
            return i;
        }
        int indexOf = str.indexOf(str2, i);
        int lastIndexOf = str.lastIndexOf(str2, i);
        return (indexOf == -1 || (lastIndexOf != -1 && indexOf - i >= i - lastIndexOf)) ? lastIndexOf : indexOf;
    }

    public static boolean Z2(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockTable) || (pageBlock instanceof TL_iv.pageBlockMath) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || (pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow);
    }

    public static boolean Z3(TLRPC.Document document) {
        if (document != null && "video/mp4".equals(document.mime_type)) {
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAnimated) {
                    z = true;
                } else if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    i = documentAttribute.w;
                    i2 = documentAttribute.h;
                }
            }
            if (z && i <= 1280 && i2 <= 1280) {
                return true;
            }
        }
        return false;
    }

    public static void a(Spannable spannable, ArrayList arrayList, boolean z) {
        b(spannable, arrayList, z, false, false, false, 0);
    }

    public static nsc a0(int i, xa7 xa7Var) {
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        osc oscVar;
        TLRPC.MessageMedia r1 = r1(xa7Var);
        if ((r1 instanceof TLRPC.TL_messageMediaToDo) && (oscVar = (tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) r1).todo) != null && oscVar.list != null) {
            for (int i2 = 0; i2 < tL_messageMediaToDo.todo.list.size(); i2++) {
                nsc nscVar = tL_messageMediaToDo.todo.list.get(i2);
                if (nscVar.id == i) {
                    return nscVar;
                }
            }
        }
        return null;
    }

    public static boolean a5(TLRPC.Document document) {
        return document != null && b5(document);
    }

    /* JADX WARN: Code restructure failed: missing block: B:166:0x01bc, code lost:
    
        if (r8.contains("domain=telegrampassport") == false) goto L145;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean b(CharSequence charSequence, ArrayList arrayList, boolean z, boolean z2, boolean z4, boolean z5, int i) {
        int i2;
        CharSequence charSequence2;
        Spannable spannable;
        byte b;
        int i3;
        String str;
        int i4;
        boolean z6;
        int i5;
        int i6;
        String str2;
        int i7;
        if (!(charSequence instanceof Spannable)) {
            return false;
        }
        CharSequence a = gt4.a(charSequence, false);
        Spannable spannable2 = (Spannable) a;
        URLSpan[] uRLSpanArr = (URLSpan[]) spannable2.getSpans(0, a.length(), URLSpan.class);
        boolean z7 = uRLSpanArr != null && uRLSpanArr.length > 0;
        if (arrayList != null && !arrayList.isEmpty()) {
            byte b2 = z4 ? (byte) 2 : z ? (byte) 1 : (byte) 0;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList(arrayList);
            Collections.sort(arrayList3, new uf6((byte) 13));
            int size = arrayList3.size();
            int i8 = 0;
            while (i8 < size) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList3.get(i8);
                if (messageEntity.length > 0 && (i6 = messageEntity.offset) >= 0 && i6 < a.length()) {
                    if (messageEntity.offset + messageEntity.length > a.length()) {
                        messageEntity.length = a.length() - messageEntity.offset;
                    }
                    if ((!z5 || (messageEntity instanceof TLRPC.TL_messageEntityBold) || (messageEntity instanceof TLRPC.TL_messageEntityItalic) || (messageEntity instanceof TLRPC.TL_messageEntityStrike) || (messageEntity instanceof TLRPC.TL_messageEntityUnderline) || (messageEntity instanceof TLRPC.TL_messageEntityBlockquote) || (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) || (messageEntity instanceof TLRPC.TL_messageEntityCode) || (messageEntity instanceof TLRPC.TL_messageEntityPre) || (messageEntity instanceof TLRPC.TL_messageEntityMentionName) || (messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName) || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) || (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) || (messageEntity instanceof TLRPC.TL_messageEntityDiffInsert) || (messageEntity instanceof TLRPC.TL_messageEntityDiffReplace) || (messageEntity instanceof TLRPC.TL_messageEntityDiffDelete)) && uRLSpanArr != null && uRLSpanArr.length > 0) {
                        for (int i9 = 0; i9 < uRLSpanArr.length; i9++) {
                            URLSpan uRLSpan = uRLSpanArr[i9];
                            if (uRLSpan != null) {
                                int spanStart = spannable2.getSpanStart(uRLSpan);
                                int spanEnd = spannable2.getSpanEnd(uRLSpanArr[i9]);
                                int i10 = messageEntity.offset;
                                if ((i10 <= spanStart && messageEntity.length + i10 >= spanStart) || (i10 <= spanEnd && i10 + messageEntity.length >= spanEnd)) {
                                    spannable2.removeSpan(uRLSpanArr[i9]);
                                    uRLSpanArr[i9] = null;
                                }
                            }
                        }
                    }
                    if ((i != 1 || (messageEntity instanceof TLRPC.TL_messageEntityHashtag)) && !(messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) && !(messageEntity instanceof TLRPC.TL_messageEntityBlockquote) && !(messageEntity instanceof TLRPC.TL_messageEntityPre) && !(messageEntity instanceof TLRPC.TL_messageEntityDiffReplace)) {
                        she sheVar = new she();
                        int i11 = messageEntity.offset;
                        sheVar.b = i11;
                        sheVar.c = i11 + messageEntity.length;
                        if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                            sheVar.a = 256;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                            sheVar.a = 8;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityDiffDelete) {
                            sheVar.a = TLObject.FLAG_13;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                            sheVar.a = 16;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                            sheVar.a = 1;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                            sheVar.a = 2;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            sheVar.a = 4;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityDiffInsert) {
                            sheVar.a = TLObject.FLAG_12;
                        } else {
                            if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                                if (z2) {
                                    sheVar.a = 64;
                                    sheVar.d = messageEntity;
                                }
                            } else if (messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                if (z2) {
                                    sheVar.a = 64;
                                    sheVar.d = messageEntity;
                                }
                            } else if (!z5 || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate)) {
                                if (((messageEntity instanceof TLRPC.TL_messageEntityUrl) || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl)) && (str2 = messageEntity.url) != null) {
                                    try {
                                        String lowerCase = str2.toLowerCase();
                                        if (!lowerCase.startsWith("tg:passport")) {
                                            if (!lowerCase.startsWith("tg://passport")) {
                                                if (!lowerCase.startsWith("tg:secureid")) {
                                                    if (lowerCase.contains("resolve")) {
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable unused) {
                                    }
                                }
                                if (!(messageEntity instanceof TLRPC.TL_messageEntityMention) || z2) {
                                    sheVar.a = 128;
                                    sheVar.d = messageEntity;
                                    if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                        sheVar.a = 1152;
                                    }
                                }
                            }
                            i8++;
                            size = i5;
                        }
                        int size2 = arrayList2.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            she sheVar2 = (she) arrayList2.get(i12);
                            if ((sheVar2.a & 256) == 0 || sheVar.b < sheVar2.b || sheVar.c > sheVar2.c) {
                                int i13 = sheVar.b;
                                int i14 = sheVar2.b;
                                if (i13 > i14) {
                                    int i15 = sheVar2.c;
                                    if (i13 < i15) {
                                        if (sheVar.c < i15) {
                                            she sheVar3 = new she(sheVar);
                                            sheVar3.c(sheVar2);
                                            arrayList2.add(i12 + 1, sheVar3);
                                            she sheVar4 = new she(sheVar2);
                                            sheVar4.b = sheVar.c;
                                            i12 += 2;
                                            size2 += 2;
                                            arrayList2.add(i12, sheVar4);
                                        } else {
                                            she sheVar5 = new she(sheVar);
                                            sheVar5.c(sheVar2);
                                            sheVar5.c = sheVar2.c;
                                            i12++;
                                            size2++;
                                            arrayList2.add(i12, sheVar5);
                                        }
                                        int i16 = sheVar.b;
                                        sheVar.b = sheVar2.c;
                                        sheVar2.c = i16;
                                    }
                                } else {
                                    int i17 = sheVar.c;
                                    if (i14 < i17) {
                                        i7 = size;
                                        int i18 = sheVar2.c;
                                        if (i17 == i18) {
                                            sheVar2.c(sheVar);
                                        } else if (i17 < i18) {
                                            she sheVar6 = new she(sheVar2);
                                            sheVar6.c(sheVar);
                                            sheVar6.c = sheVar.c;
                                            i12++;
                                            size2++;
                                            arrayList2.add(i12, sheVar6);
                                            sheVar2.b = sheVar.c;
                                        } else {
                                            she sheVar7 = new she(sheVar);
                                            sheVar7.b = sheVar2.c;
                                            i12++;
                                            size2++;
                                            arrayList2.add(i12, sheVar7);
                                            sheVar2.c(sheVar);
                                        }
                                        sheVar.c = i14;
                                        i12++;
                                        size = i7;
                                    }
                                }
                            }
                            i7 = size;
                            i12++;
                            size = i7;
                        }
                        i5 = size;
                        if (sheVar.b < sheVar.c) {
                            arrayList2.add(sheVar);
                        }
                        i8++;
                        size = i5;
                    }
                }
                i5 = size;
                i8++;
                size = i5;
            }
            int min = Math.min(1000, arrayList2.size());
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < min) {
                she sheVar8 = (she) arrayList2.get(i19);
                int i22 = sheVar8.b;
                if (i22 >= 0 && i22 < (i3 = sheVar8.c) && i3 <= a.length() && (i != 1 || (sheVar8.d instanceof TLRPC.TL_messageEntityHashtag))) {
                    TLRPC.MessageEntity messageEntity2 = sheVar8.d;
                    if (messageEntity2 != null) {
                        int i23 = messageEntity2.offset;
                        str = TextUtils.substring(a, i23, messageEntity2.length + i23);
                    } else {
                        str = null;
                    }
                    TLRPC.MessageEntity messageEntity3 = sheVar8.d;
                    if (!(messageEntity3 instanceof TLRPC.TL_messageEntityBotCommand)) {
                        if ((messageEntity3 instanceof TLRPC.TL_messageEntityHashtag) || (messageEntity3 instanceof TLRPC.TL_messageEntityMention)) {
                            charSequence2 = a;
                            spannable = spannable2;
                            b = b2;
                            i4 = yv7.Y3;
                        } else if (messageEntity3 instanceof TLRPC.TL_messageEntityCashtag) {
                            charSequence2 = a;
                            spannable = spannable2;
                            i4 = 250;
                            b = b2;
                        } else if (!(messageEntity3 instanceof TLRPC.TL_messageEntityEmail)) {
                            charSequence2 = a;
                            if (messageEntity3 instanceof TLRPC.TL_messageEntityUrl) {
                                if (i20 < 250) {
                                    i20++;
                                    if (!str.toLowerCase().contains("://")) {
                                        boolean z8 = hx0.U0;
                                        str = (hx0.n(Uri.parse(str)) ? "tonsite://" : "http://").concat(str);
                                    }
                                    String replaceAll = str.replaceAll("∕|⁄|%E2%81%84|%E2%88%95", "/");
                                    if (e21.l(replaceAll)) {
                                        spannable = spannable2;
                                        b = b2;
                                        z7 = true;
                                        i19++;
                                        spannable2 = spannable;
                                        b2 = b;
                                        a = charSequence2;
                                    } else {
                                        spannable2.setSpan(new f3f(replaceAll, sheVar8), sheVar8.b, sheVar8.c, 33);
                                        spannable = spannable2;
                                        b = b2;
                                        z6 = false;
                                        z7 = true;
                                    }
                                }
                                spannable = spannable2;
                                b = b2;
                                i19++;
                                spannable2 = spannable;
                                b2 = b;
                                a = charSequence2;
                            } else if (messageEntity3 instanceof TLRPC.TL_messageEntityFormattedDate) {
                                if (i20 < 250) {
                                    i20++;
                                    spannable2.setSpan(new gt4(str, sheVar8, (TLRPC.TL_messageEntityFormattedDate) sheVar8.d), sheVar8.b, sheVar8.c, 33);
                                    spannable = spannable2;
                                    b = b2;
                                    z6 = false;
                                }
                                spannable = spannable2;
                                b = b2;
                                i19++;
                                spannable2 = spannable;
                                b2 = b;
                                a = charSequence2;
                            } else {
                                if (messageEntity3 instanceof TLRPC.TL_messageEntityTonAddress) {
                                    spannable2.setSpan(new h3f(h50.i("tonaddress:", str), sheVar8), sheVar8.b, sheVar8.c, 33);
                                } else if (messageEntity3 instanceof TLRPC.TL_messageEntityBankCard) {
                                    spannable2.setSpan(new h3f(h50.i("card:", str), sheVar8), sheVar8.b, sheVar8.c, 33);
                                } else if (messageEntity3 instanceof TLRPC.TL_messageEntityPhone) {
                                    String i24 = sf8.i(str, false);
                                    if (str.startsWith("+")) {
                                        i24 = h50.i("+", i24);
                                    }
                                    spannable2.setSpan(new h3f(h50.i("tel:", i24), sheVar8), sheVar8.b, sheVar8.c, 33);
                                } else {
                                    if (messageEntity3 instanceof TLRPC.TL_messageEntityTextUrl) {
                                        if (i20 < 250) {
                                            i20++;
                                            String str3 = messageEntity3.url;
                                            if (str3 != null) {
                                                str3 = str3.replaceAll("∕|⁄|%E2%81%84|%E2%88%95", "/");
                                            }
                                            if (!e21.l(str3)) {
                                                spannable2.setSpan(new j3f(str3, sheVar8), sheVar8.b, sheVar8.c, 33);
                                            }
                                        }
                                        spannable = spannable2;
                                        b = b2;
                                        i19++;
                                        spannable2 = spannable;
                                        b2 = b;
                                        a = charSequence2;
                                    } else if (messageEntity3 instanceof TLRPC.TL_messageEntityMentionName) {
                                        spannable2.setSpan(new k3f(String.valueOf(((TLRPC.TL_messageEntityMentionName) sheVar8.d).user_id), b2, sheVar8), sheVar8.b, sheVar8.c, 33);
                                    } else if (messageEntity3 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                        spannable2.setSpan(new k3f(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) sheVar8.d).user_id.user_id), b2, sheVar8), sheVar8.b, sheVar8.c, 33);
                                    } else if ((sheVar8.a & 4) != 0) {
                                        Spannable spannable3 = spannable2;
                                        byte b3 = b2;
                                        spannable = spannable3;
                                        b = b3;
                                        spannable.setSpan(new g3f(spannable3, sheVar8.b, sheVar8.c, b3, sheVar8), sheVar8.b, sheVar8.c, 33);
                                        z6 = false;
                                    } else {
                                        spannable = spannable2;
                                        b = b2;
                                        spannable.setSpan(new the(sheVar8, 0), sheVar8.b, sheVar8.c, 33);
                                        z6 = true;
                                    }
                                    spannable = spannable2;
                                    b = b2;
                                    z6 = false;
                                }
                                spannable = spannable2;
                                b = b2;
                                z6 = false;
                                z7 = true;
                            }
                        } else if (i20 < 250) {
                            i20++;
                            spannable2.setSpan(new j3f(h50.i("mailto:", str), sheVar8), sheVar8.b, sheVar8.c, 33);
                            charSequence2 = a;
                            spannable = spannable2;
                            b = b2;
                            z6 = false;
                        }
                        if (i20 < i4) {
                            i20++;
                            spannable.setSpan(new h3f(str, sheVar8), sheVar8.b, sheVar8.c, 33);
                            z6 = false;
                        } else {
                            i19++;
                            spannable2 = spannable;
                            b2 = b;
                            a = charSequence2;
                        }
                    } else if (i20 < 250) {
                        i20++;
                        spannable2.setSpan(new e3f(str, b2, sheVar8), sheVar8.b, sheVar8.c, 33);
                        charSequence2 = a;
                        spannable = spannable2;
                        b = b2;
                        z6 = false;
                    }
                    if (!z6 && (sheVar8.a & 256) != 0 && i21 < 100) {
                        i21++;
                        spannable.setSpan(new the(sheVar8, 0), sheVar8.b, sheVar8.c, 33);
                    }
                    i19++;
                    spannable2 = spannable;
                    b2 = b;
                    a = charSequence2;
                }
                charSequence2 = a;
                spannable = spannable2;
                b = b2;
                i19++;
                spannable2 = spannable;
                b2 = b;
                a = charSequence2;
            }
            CharSequence charSequence3 = a;
            Spannable spannable4 = spannable2;
            int i25 = 0;
            int size3 = arrayList3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                TLRPC.MessageEntity messageEntity4 = (TLRPC.MessageEntity) arrayList3.get(i26);
                if (messageEntity4.length > 0 && (i2 = messageEntity4.offset) >= 0 && i2 < charSequence3.length()) {
                    if (messageEntity4.offset + messageEntity4.length > charSequence3.length()) {
                        messageEntity4.length = charSequence3.length() - messageEntity4.offset;
                    }
                    if (messageEntity4 instanceof TLRPC.TL_messageEntityBlockquote) {
                        int i27 = messageEntity4.offset;
                        fa9.d(spannable4, i27, messageEntity4.length + i27, messageEntity4.collapsed);
                    } else if (messageEntity4 instanceof TLRPC.TL_messageEntityPre) {
                        if (i25 < 50) {
                            i25++;
                            int i28 = messageEntity4.offset;
                            int i29 = messageEntity4.length + i28;
                            spannable4.setSpan(new cm2(messageEntity4.language, spannable4.subSequence(i28, i29).toString(), true), i28, i29, 33);
                        }
                    } else if (messageEntity4 instanceof TLRPC.TL_messageEntityDiffReplace) {
                        int i30 = messageEntity4.offset;
                        spannable4.setSpan(new zxa(), i30, messageEntity4.length + i30, 33);
                    }
                }
            }
        }
        return z7;
    }

    public static TLRPC.Document b0(ylc ylcVar, ArrayList arrayList) {
        if (arrayList != null && ylcVar != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    return nm.a0(((TL_iv.pageBlockVideo) pageBlock).video_id, ylcVar.documents);
                }
                if (pageBlock instanceof TL_iv.pageBlockCollage) {
                    return b0(ylcVar, ((TL_iv.pageBlockCollage) pageBlock).items);
                }
                if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                    return b0(ylcVar, ((TL_iv.pageBlockSlideshow) pageBlock).items);
                }
            }
        }
        return null;
    }

    public static boolean b5(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji)) {
                    return "video/webm".equals(document.mime_type);
                }
            }
        }
        return false;
    }

    public static void b6(int i, TLRPC.Message message) {
        message.unread = (i & 1) == 0;
        message.media_unread = (i & 2) == 0;
    }

    public static void c0(ArrayList arrayList, long j) {
        if (arrayList == null || arrayList.isEmpty() || j == 0) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            if (message instanceof TLRPC.TL_messageEmpty) {
                pic picVar = new pic();
                message.peer_id = picVar;
                picVar.channel_id = j;
            }
        }
    }

    public static void d(CharSequence charSequence, boolean z) {
        e(z, charSequence, true, false, false);
    }

    public static void d0(TL_iv.PageBlock pageBlock, int i, SpannableStringBuilder spannableStringBuilder, ylc ylcVar) {
        if ((pageBlock instanceof TL_iv.pageBlockTitle) || (pageBlock instanceof TL_iv.pageBlockHeader) || (pageBlock instanceof TL_iv.pageBlockSubheader) || (pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote)) {
            g0(pageBlock.text, i, spannableStringBuilder, 1);
            return;
        }
        int i2 = 0;
        if ((pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockFooter) || (pageBlock instanceof TL_iv.pageBlockKicker)) {
            g0(pageBlock.text, i, spannableStringBuilder, 0);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
            TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
            while (i2 < pageblockblockquoteblocks.blocks.size()) {
                if (i2 > 0) {
                    spannableStringBuilder.append("  ");
                }
                d0(pageblockblockquoteblocks.blocks.get(i2), i, spannableStringBuilder, ylcVar);
                if (spannableStringBuilder.length() >= i) {
                    spannableStringBuilder.delete(i, spannableStringBuilder.length());
                    spannableStringBuilder.append("…");
                    return;
                }
                i2++;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            g0(((TL_iv.pageBlockDetails) pageBlock).title, i, spannableStringBuilder, 0);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockAuthorDate) {
            g0(((TL_iv.pageBlockAuthorDate) pageBlock).author, i, spannableStringBuilder, 0);
            return;
        }
        TLRPC.Document document = null;
        if (pageBlock instanceof TL_iv.pageBlockMath) {
            spannableStringBuilder.append((CharSequence) i6(R.drawable.iv_formula, "fx")).append(" ").append((CharSequence) ki6.M0(2131754859, null));
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockMap) {
            spannableStringBuilder.append((CharSequence) ki6.M0(2131748329, null));
            ghc ghcVar = pageBlock.caption;
            if (ghcVar == null || (ghcVar.text instanceof TL_iv.textEmpty)) {
                return;
            }
            spannableStringBuilder.append("  ");
            g0(pageBlock.caption.text, i, spannableStringBuilder, 0);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
            g0(pageBlock.text, i, spannableStringBuilder, 4);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockList) {
            TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
            for (int i3 = 0; i3 < pageblocklist.items.size(); i3++) {
                if (i3 > 0) {
                    spannableStringBuilder.append("  ");
                }
                hhc hhcVar = pageblocklist.items.get(i3);
                if (hhcVar instanceof khc) {
                    khc khcVar = (khc) hhcVar;
                    if (khcVar.checkbox) {
                        spannableStringBuilder.append((CharSequence) M(khcVar.checked)).append(" ");
                    } else {
                        spannableStringBuilder.append("• ");
                    }
                    g0(khcVar.text, i, spannableStringBuilder, 0);
                } else if (hhcVar instanceof ihc) {
                    ihc ihcVar = (ihc) hhcVar;
                    if (ihcVar.checkbox) {
                        spannableStringBuilder.append((CharSequence) M(ihcVar.checked)).append(" ");
                    } else {
                        spannableStringBuilder.append("• ");
                    }
                    for (int i4 = 0; i4 < ihcVar.blocks.size(); i4++) {
                        if (i4 > 0) {
                            spannableStringBuilder.append("  ");
                        }
                        d0(ihcVar.blocks.get(i4), i, spannableStringBuilder, ylcVar);
                        if (spannableStringBuilder.length() >= i) {
                            spannableStringBuilder.delete(i, spannableStringBuilder.length());
                            spannableStringBuilder.append("…");
                            return;
                        }
                    }
                }
                if (spannableStringBuilder.length() >= i) {
                    spannableStringBuilder.delete(i, spannableStringBuilder.length());
                    spannableStringBuilder.append("…");
                    return;
                }
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
            TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
            for (int i5 = 0; i5 < pageblockorderedlist.items.size(); i5++) {
                if (i5 > 0) {
                    spannableStringBuilder.append("  ");
                }
                mhc mhcVar = pageblockorderedlist.items.get(i5);
                if (mhcVar instanceof ohc) {
                    ohc ohcVar = (ohc) mhcVar;
                    spannableStringBuilder.append((CharSequence) ohcVar.num);
                    spannableStringBuilder.append(". ");
                    if (ohcVar.checkbox) {
                        spannableStringBuilder.append((CharSequence) M(ohcVar.checked)).append(" ");
                    }
                    g0(ohcVar.text, i, spannableStringBuilder, 0);
                } else if (mhcVar instanceof nhc) {
                    nhc nhcVar = (nhc) mhcVar;
                    spannableStringBuilder.append((CharSequence) nhcVar.num);
                    spannableStringBuilder.append(". ");
                    if (nhcVar.checkbox) {
                        spannableStringBuilder.append((CharSequence) M(nhcVar.checked)).append(" ");
                    }
                    for (int i6 = 0; i6 < nhcVar.blocks.size(); i6++) {
                        if (i6 > 0) {
                            spannableStringBuilder.append("  ");
                        }
                        d0(nhcVar.blocks.get(i6), i, spannableStringBuilder, ylcVar);
                        if (spannableStringBuilder.length() >= i) {
                            spannableStringBuilder.delete(i, spannableStringBuilder.length());
                            spannableStringBuilder.append("…");
                            return;
                        }
                    }
                }
                if (spannableStringBuilder.length() >= i) {
                    spannableStringBuilder.delete(i, spannableStringBuilder.length());
                    spannableStringBuilder.append("…");
                    return;
                }
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockTable) {
            spannableStringBuilder.append((CharSequence) i6(R.drawable.iv_preview_table, "⊞")).append(" ");
            TL_iv.RichText richText = ((TL_iv.pageBlockTable) pageBlock).title;
            if (richText == null || (richText instanceof TL_iv.textEmpty)) {
                spannableStringBuilder.append((CharSequence) ki6.M0(2131754850, null));
                return;
            } else {
                g0(richText, i, spannableStringBuilder, 0);
                return;
            }
        }
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TL_iv.pageBlockAudio pageblockaudio = (TL_iv.pageBlockAudio) pageBlock;
            while (true) {
                if (i2 >= ylcVar.documents.size()) {
                    break;
                }
                if (ylcVar.documents.get(i2).id == pageblockaudio.audio_id) {
                    document = ylcVar.documents.get(i2);
                    break;
                }
                i2++;
            }
            if (document != null) {
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) nm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes);
                TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = (TLRPC.TL_documentAttributeFilename) nm.W(TLRPC.TL_documentAttributeFilename.class, document.attributes);
                if (tL_documentAttributeAudio == null) {
                    if (tL_documentAttributeFilename == null || tL_documentAttributeFilename.file_name == null) {
                        return;
                    }
                    spannableStringBuilder.append((CharSequence) i6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) tL_documentAttributeFilename.file_name);
                    return;
                }
                if (!TextUtils.isEmpty(tL_documentAttributeAudio.title) && !TextUtils.isEmpty(tL_documentAttributeAudio.performer)) {
                    spannableStringBuilder.append((CharSequence) i6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) tL_documentAttributeAudio.performer).append(" – ").append((CharSequence) tL_documentAttributeAudio.title);
                    return;
                }
                if (!TextUtils.isEmpty(tL_documentAttributeAudio.title)) {
                    spannableStringBuilder.append((CharSequence) i6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) tL_documentAttributeAudio.title);
                    return;
                } else {
                    if (tL_documentAttributeFilename == null || tL_documentAttributeFilename.file_name == null) {
                        return;
                    }
                    spannableStringBuilder.append((CharSequence) i6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) tL_documentAttributeFilename.file_name);
                    return;
                }
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document a0 = nm.a0(((TL_iv.pageBlockDocument) pageBlock).document_id, ylcVar.documents);
            if (a0 != null) {
                String D = og4.D(a0);
                SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) i6(R.drawable.msg_filled_data_files, "📎")).append(" ");
                if (TextUtils.isEmpty(D)) {
                    D = ki6.M0(2131753928, null);
                }
                append.append((CharSequence) D);
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockCover) {
            d0(((TL_iv.pageBlockCover) pageBlock).cover, i, spannableStringBuilder, ylcVar);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            spannableStringBuilder.append((CharSequence) ki6.M0(2131753901, null));
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            spannableStringBuilder.append((CharSequence) ki6.M0(2131753886, null));
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockCollage) {
            spannableStringBuilder.append((CharSequence) ki6.M0(2131754891, null));
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            spannableStringBuilder.append((CharSequence) ki6.M0(2131754851, null));
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockUnsupported) {
            spannableStringBuilder.append((CharSequence) ki6.M0(2131743282, null));
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
            TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
            for (int i7 = 0; i7 < pageblockbuttonrow.buttons.size(); i7++) {
                if (i7 > 0) {
                    spannableStringBuilder.append("  ");
                }
                g0(pageblockbuttonrow.buttons.get(i7).text, i, spannableStringBuilder, 0);
            }
        }
    }

    public static boolean d3(int i, xa7 xa7Var) {
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        osc oscVar;
        TLRPC.MessageMedia r1 = r1(xa7Var);
        if ((r1 instanceof TLRPC.TL_messageMediaToDo) && (oscVar = (tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) r1).todo) != null && oscVar.list != null) {
            for (int i2 = 0; i2 < tL_messageMediaToDo.completions.size(); i2++) {
                if (tL_messageMediaToDo.completions.get(i2).id == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean d5(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    return documentAttribute.voice;
                }
            }
        }
        return false;
    }

    public static void e(boolean z, CharSequence charSequence, boolean z2, boolean z4, boolean z5) {
        if ((charSequence instanceof Spannable) && N(charSequence)) {
            try {
                nm.c((Spannable) charSequence, 1, z5, false);
            } catch (Exception e) {
                tg4.g(e, true);
            }
            h(z, charSequence, z2, 0, 0, z4);
        }
    }

    public static SpannableStringBuilder e0(ylc ylcVar) {
        return f0(ylcVar, 1024);
    }

    public static long e1(TLRPC.Message message) {
        return G1(message.from_id);
    }

    public static boolean e4(TLRPC.Message message) {
        TLRPC.Photo photo;
        ylc ylcVar;
        if (message != null && (ylcVar = message.rich_message) != null) {
            return X(ylcVar, TL_iv.pageBlockGroup.unwrap(ylcVar.blocks)) != null;
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return (s1(message).webpage.photo instanceof TLRPC.TL_photo) && !(s1(message).webpage.document instanceof TLRPC.TL_document);
        }
        ibc ibcVar = message.action;
        return (ibcVar == null || (photo = ibcVar.photo) == null) ? s1(message) instanceof TLRPC.TL_messageMediaPhoto : photo instanceof TLRPC.TL_photo;
    }

    public static boolean e5(TLRPC.Message message) {
        return s1(message) instanceof TLRPC.TL_messageMediaWebPage ? d5(s1(message).webpage.document) : s1(message) != null && d5(s1(message).document);
    }

    public static SpannableStringBuilder f0(ylc ylcVar, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (ylcVar != null) {
            ArrayList<TL_iv.PageBlock> unwrap = TL_iv.pageBlockGroup.unwrap(ylcVar.blocks);
            for (int i2 = 0; i2 < unwrap.size(); i2++) {
                TL_iv.PageBlock pageBlock = unwrap.get(i2);
                if (i2 > 0) {
                    spannableStringBuilder.append((CharSequence) "  ");
                }
                d0(pageBlock, i, spannableStringBuilder, ylcVar);
                if (spannableStringBuilder.length() >= i) {
                    spannableStringBuilder.delete(i, spannableStringBuilder.length());
                    spannableStringBuilder.append((CharSequence) "…");
                    return spannableStringBuilder;
                }
            }
        }
        return spannableStringBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CharSequence f2(qwb qwbVar) {
        String str;
        if (qwbVar instanceof rwb) {
            return ki6.M0(2131754244, null);
        }
        if (!(qwbVar instanceof twb)) {
            return ki6.M0(2131747744, null);
        }
        twb twbVar = (twb) qwbVar;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < twbVar.reactions.size(); i++) {
            if (i != 0) {
                spannableStringBuilder.append((CharSequence) " ");
            }
            TLRPC.Reaction reaction = twbVar.reactions.get(i);
            if (reaction instanceof TLRPC.TL_reactionEmoji) {
                str = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            } else if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d");
                spannableStringBuilder2.setSpan(new nn(((TLRPC.TL_reactionCustomEmoji) reaction).document_id, (Paint.FontMetricsInt) null), 0, 1, 0);
                str = spannableStringBuilder2;
            } else {
                str = "";
            }
            spannableStringBuilder.append(nz3.m(str, null, false, null, 0));
        }
        return spannableStringBuilder;
    }

    public static void g(int i, qfc qfcVar, int i2, long j, boolean z) {
        tfc tfcVar = null;
        TLRPC.ReactionCount reactionCount = null;
        for (int i3 = 0; i3 < qfcVar.results.size(); i3++) {
            if (qfcVar.results.get(i3).reaction instanceof TLRPC.TL_reactionPaid) {
                reactionCount = qfcVar.results.get(i3);
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 >= qfcVar.top_reactors.size()) {
                break;
            }
            if (qfcVar.top_reactors.get(i4).my) {
                tfcVar = qfcVar.top_reactors.get(i4);
                break;
            }
            i4++;
        }
        if (reactionCount == null && i2 > 0) {
            reactionCount = new TLRPC.TL_reactionCount();
            reactionCount.reaction = new TLRPC.TL_reactionPaid();
            qfcVar.results.add(0, reactionCount);
        }
        if (reactionCount != null) {
            reactionCount.chosen = z;
            int max = Math.max(0, reactionCount.count + i2);
            reactionCount.count = max;
            if (max <= 0) {
                qfcVar.results.remove(reactionCount);
            }
        }
        if (tfcVar == null && i2 > 0) {
            tfcVar = new ufc();
            tfcVar.my = true;
            qfcVar.top_reactors.add(tfcVar);
        }
        if (tfcVar != null) {
            tfcVar.count = Math.max(0, tfcVar.count + i2);
            tfcVar.anonymous = j == 2666000;
            if (j == 0 || j == 2666000) {
                tfcVar.peer_id = gj7.w1(i).C1(b6f.h(i).e());
            } else {
                tfcVar.peer_id = gj7.w1(i).C1(j);
            }
            if (tfcVar.count <= 0) {
                qfcVar.top_reactors.remove(tfcVar);
            }
        }
    }

    public static void g0(TL_iv.RichText richText, int i, SpannableStringBuilder spannableStringBuilder, int i2) {
        if (richText != null) {
            int length = spannableStringBuilder.length();
            if (richText instanceof TL_iv.textPlain) {
                spannableStringBuilder.append((CharSequence) ((TL_iv.textPlain) richText).text);
            } else if (richText instanceof TL_iv.textButton) {
                g0(richText.text, i, spannableStringBuilder, i2);
            } else if (richText instanceof TL_iv.textBold) {
                g0(richText.text, i, spannableStringBuilder, i2 | 1);
            } else if (richText instanceof TL_iv.textItalic) {
                g0(richText.text, i, spannableStringBuilder, i2 | 2);
            } else if (richText instanceof TL_iv.textUnderline) {
                g0(richText.text, i, spannableStringBuilder, i2 | 16);
            } else if (richText instanceof TL_iv.textStrike) {
                g0(richText.text, i, spannableStringBuilder, i2 | 8);
            } else if (richText instanceof TL_iv.textFixed) {
                g0(richText.text, i, spannableStringBuilder, i2 | 4);
            } else if (richText instanceof TL_iv.textSpoiler) {
                g0(richText.text, i, spannableStringBuilder, i2 | 256);
            } else if (richText instanceof TL_iv.textUrl) {
                g0(richText.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    she sheVar = new she();
                    sheVar.a = i2;
                    spannableStringBuilder.setSpan(new f3f(richText.url, sheVar), length, spannableStringBuilder.length(), 33);
                }
            } else if (richText instanceof TL_iv.textEmail) {
                g0(richText.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    she sheVar2 = new she();
                    sheVar2.a = i2;
                    spannableStringBuilder.setSpan(new j3f("mailto:" + richText.email, sheVar2), length, spannableStringBuilder.length(), 33);
                }
            } else if (richText instanceof TL_iv.textMath) {
                spannableStringBuilder.append((CharSequence) i6(R.drawable.iv_formula, "fx")).append(" ").append((CharSequence) ki6.M0(2131754859, null));
            } else if (richText instanceof TL_iv.textPhone) {
                g0(richText.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    TL_iv.textPhone textphone = (TL_iv.textPhone) richText;
                    String i3 = sf8.i(textphone.phone, false);
                    if (textphone.phone.startsWith("+")) {
                        i3 = h50.i("+", i3);
                    }
                    she sheVar3 = new she();
                    sheVar3.a = i2;
                    spannableStringBuilder.setSpan(new h3f(h50.i("tel:", i3), sheVar3), length, spannableStringBuilder.length(), 33);
                }
            } else if (richText instanceof TL_iv.textConcat) {
                ArrayList<TL_iv.RichText> arrayList = ((TL_iv.textConcat) richText).texts;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    TL_iv.RichText richText2 = arrayList.get(i4);
                    i4++;
                    g0(richText2, i, spannableStringBuilder, i2);
                    if (spannableStringBuilder.length() >= i) {
                        spannableStringBuilder.delete(i, spannableStringBuilder.length());
                        spannableStringBuilder.append("…");
                        return;
                    }
                }
            }
            if (spannableStringBuilder.length() <= length || i2 == 0) {
                return;
            }
            she sheVar4 = new she();
            sheVar4.a = i2;
            spannableStringBuilder.setSpan(new the(sheVar4, 0), length, spannableStringBuilder.length(), 33);
        }
    }

    public static int g1(ibc ibcVar) {
        return Math.round(ibcVar.days / 30.0f);
    }

    public static boolean g4(rrc rrcVar) {
        TLRPC.StickerSet stickerSet;
        if (rrcVar != null && (stickerSet = rrcVar.set) != null && !stickerSet.emojis) {
            return false;
        }
        ArrayList<TLRPC.Document> arrayList = rrcVar instanceof trc ? ((trc) rrcVar).documents : rrcVar.covers;
        if (rrcVar != null && arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (!z3(arrayList.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean g6(TLRPC.Message message) {
        int i;
        if ((message == null || message.media == null || !((d5(J0(message)) || v4(message)) && message.media.ttl_seconds == Integer.MAX_VALUE)) && !(s1(message) instanceof TLRPC.TL_messageMediaPaidMedia)) {
            return message instanceof TLRPC.TL_message_secret ? ((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || Y4(message)) && (i = message.ttl) > 0 && i <= 60 : ((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || (s1(message) instanceof TLRPC.TL_messageMediaDocument)) && s1(message).ttl_seconds != 0;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0230  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void h(boolean z, CharSequence charSequence, boolean z2, int i, int i2, boolean z4) {
        boolean z5;
        Matcher matcher;
        int i3;
        int i4;
        int i5;
        h3f h3fVar;
        Object[] objArr;
        h3f e3fVar;
        if (charSequence == null) {
            return;
        }
        int i6 = 3;
        int i7 = 1;
        try {
            if (i == 3 || i == 4) {
                try {
                    Pattern pattern = w3;
                    if (pattern == null) {
                        pattern = Pattern.compile("\\b(?:(\\d{1,2}):)?(\\d{1,3}):([0-5][0-9])\\b(?: - |)([^\\n]*)");
                        w3 = pattern;
                    }
                    matcher = pattern.matcher(charSequence);
                } catch (Exception e) {
                    e = e;
                    z5 = 1;
                    tg4.g(e, z5);
                    return;
                }
            } else if (i == 1) {
                Pattern pattern2 = v3;
                if (pattern2 == null) {
                    pattern2 = Pattern.compile("(^|\\s|\\()@[a-zA-Z\\d_.]{1,32}|(^|\\s|\\()#[\\w.]+");
                    v3 = pattern2;
                }
                matcher = pattern2.matcher(charSequence);
            } else {
                Pattern pattern3 = u3;
                if (pattern3 == null) {
                    pattern3 = Pattern.compile("(^|\\s)/[a-zA-Z@\\d_]{1,255}|(^|\\s|\\()@[a-zA-Z\\d_]{1,32}|(^|\\s|\\()#[^0-9][\\w.]+(@[^0-9][\\w.]+)?|(^|\\s|\\()\\$[^0-9][\\w.]+(@[^0-9][\\w.]+)?|(^|\\s)\\$[A-Z]{3,8}([ ,.]|$)");
                    u3 = pattern3;
                }
                matcher = pattern3.matcher(charSequence);
            }
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                int i8 = 0;
                while (matcher.find() && i8 < 100) {
                    int start = matcher.start();
                    int end = matcher.end();
                    h3f h3fVar2 = null;
                    if (i == i6 || i == 4) {
                        i3 = 0;
                        matcher.groupCount();
                        int start2 = matcher.start(i7);
                        int end2 = matcher.end(i7);
                        int start3 = matcher.start(2);
                        int end3 = matcher.end(2);
                        int start4 = matcher.start(i6);
                        int end4 = matcher.end(i6);
                        int start5 = matcher.start(4);
                        i4 = i8;
                        int end5 = matcher.end(4);
                        int intValue = Utilities.A(charSequence.subSequence(start3, end3)).intValue();
                        int intValue2 = Utilities.A(charSequence.subSequence(start4, end4)).intValue();
                        int intValue3 = (start2 < 0 || end2 < 0) ? -1 : Utilities.A(charSequence.subSequence(start2, end2)).intValue();
                        String charSequence2 = (start5 < 0 || end5 < 0) ? null : charSequence.subSequence(start5, end5).toString();
                        if (start5 >= 0 || end5 >= 0) {
                            end = end4;
                        }
                        URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(start, end, URLSpan.class);
                        if (uRLSpanArr == null || uRLSpanArr.length <= 0) {
                            int i9 = (intValue * 60) + intValue2;
                            if (intValue3 > 0) {
                                i9 += intValue3 * 3600;
                            }
                            if (i9 <= i2) {
                                i5 = 3;
                                if (i == 3) {
                                    h3fVar = new h3f("video?" + i9, (she) null);
                                } else {
                                    h3fVar = new h3f("audio?" + i9, (she) null);
                                }
                                h3fVar2 = h3fVar;
                                h3fVar2.d = charSequence2;
                                if (h3fVar2 == null) {
                                    if (z4 && (objArr = (ClickableSpan[]) spannable.getSpans(start, end, ClickableSpan.class)) != null && objArr.length > 0) {
                                        spannable.removeSpan(objArr[i3]);
                                    }
                                    spannable.setSpan(h3fVar2, start, end, i3);
                                    i8 = i4 + 1;
                                } else {
                                    i8 = i4;
                                }
                                i6 = i5;
                            }
                        }
                        i8 = i4;
                        i6 = 3;
                    } else {
                        char charAt = charSequence.charAt(start);
                        i3 = 0;
                        if (i != 0) {
                            if (charAt != '@' && charAt != '#') {
                                start++;
                            }
                            charAt = charSequence.charAt(start);
                            if (charAt != '@' && charAt != '#') {
                                i4 = i8;
                                i8 = i4;
                                i6 = 3;
                            }
                        } else if (charAt != '@' && charAt != '#' && charAt != '/' && charAt != '$') {
                            start++;
                        }
                        if (i == i7) {
                            if (charAt == '@') {
                                e3fVar = new h3f("https://instagram.com/" + charSequence.subSequence(start + 1, end).toString(), (she) null);
                            } else {
                                e3fVar = new h3f("https://www.instagram.com/explore/tags/" + charSequence.subSequence(start + 1, end).toString(), (she) null);
                            }
                        } else if (i == 2) {
                            if (charAt == '@') {
                                e3fVar = new h3f("https://twitter.com/" + charSequence.subSequence(start + 1, end).toString(), (she) null);
                            } else {
                                e3fVar = new h3f("https://twitter.com/hashtag/" + charSequence.subSequence(start + 1, end).toString(), (she) null);
                            }
                        } else if (charSequence.charAt(start) != '/') {
                            String charSequence3 = charSequence.subSequence(start, end).toString();
                            if (charSequence3 != null) {
                                charSequence3 = charSequence3.replaceAll("∕|⁄|%E2%81%84|%E2%88%95", "/");
                            }
                            i5 = i6;
                            i4 = i8;
                            h3fVar2 = new h3f(charSequence3, (she) null);
                            if (h3fVar2 == null) {
                            }
                            i6 = i5;
                        } else if (z2) {
                            e3fVar = new e3f(charSequence.subSequence(start, end).toString(), z ? 1 : 0, null);
                        } else {
                            i5 = i6;
                            i4 = i8;
                            if (h3fVar2 == null) {
                            }
                            i6 = i5;
                        }
                        i5 = i6;
                        h3fVar2 = e3fVar;
                        i4 = i8;
                        if (h3fVar2 == null) {
                        }
                        i6 = i5;
                    }
                    i7 = 1;
                }
            }
        } catch (Exception e2) {
            e = e2;
            z5 = i7;
        }
    }

    public static long h2(int i, TLRPC.Message message, int i2) {
        long j2 = j2(i, message, esg.a(i2, 1), esg.a(i2, 4));
        if (j2 == 0 && esg.a(i2, 8)) {
            return -1L;
        }
        return j2;
    }

    public static boolean h4(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.StickerSet stickerSet;
        if ((tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) && tL_messages_stickerSet != null && tL_messages_stickerSet.documents != null) {
            for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                if (!z3(tL_messages_stickerSet.documents.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean h5(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        rjc rjcVar;
        if (tL_messageMediaPoll != null && (rjcVar = tL_messageMediaPoll.results) != null && !rjcVar.results.isEmpty()) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                if (tL_messageMediaPoll.results.results.get(i).voters > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence i0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        aje.M();
        TextPaint textPaint = aje.m2;
        if (textPaint == null) {
            textPaint = new TextPaint(1);
            textPaint.setTypeface(nm.o());
            textPaint.setTextSize(nm.M(Math.max(16, fna.S0) - 2));
        }
        return k0(tL_textWithEntities, z, false, textPaint);
    }

    public static long i2(int i, TLRPC.Message message, boolean z) {
        return j2(i, message, z, false);
    }

    public static boolean i3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeHasStickers) {
                    return true;
                }
            }
        }
        return false;
    }

    public static SpannableStringBuilder i6(int i, String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new so2(i, 0), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static CharSequence j0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, TextPaint textPaint) {
        return k0(tL_textWithEntities, z, false, textPaint);
    }

    public static long j2(int i, TLRPC.Message message, boolean z, boolean z2) {
        int i2;
        long e = b6f.h(i).e();
        if (z2) {
            return z1(message);
        }
        if ((message.flags & TLObject.FLAG_30) != 0 && fj3.n(message.peer_id) == e) {
            i2 = message.quick_reply_shortcut_id;
        } else {
            if (!z && i >= 0 && fj3.n(message.peer_id) == e) {
                return Y1(e, message);
            }
            ibc ibcVar = message.action;
            if (ibcVar instanceof yec) {
                i2 = message.id;
            } else {
                TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
                if (messageReplyHeader == null || !messageReplyHeader.forum_topic) {
                    return z ? 1L : 0L;
                }
                if (!(message instanceof TLRPC.TL_messageService) || (ibcVar instanceof pdc)) {
                    i2 = messageReplyHeader.reply_to_top_id;
                    if (i2 == 0) {
                        i2 = messageReplyHeader.reply_to_msg_id;
                    }
                } else {
                    i2 = messageReplyHeader.reply_to_msg_id;
                    if (i2 == 0) {
                        i2 = messageReplyHeader.reply_to_top_id;
                    }
                }
            }
        }
        return i2;
    }

    public static boolean j3(TLRPC.Document document) {
        if (document != null && !document.thumbs.isEmpty()) {
            int size = document.thumbs.size();
            for (int i = 0; i < size; i++) {
                TLRPC.PhotoSize photoSize = document.thumbs.get(i);
                if (photoSize != null && !(photoSize instanceof TLRPC.TL_photoSizeEmpty) && (!(photoSize.location instanceof TLRPC.TL_fileLocationUnavailable) || photoSize.bytes != null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean j4(TLRPC.Document document) {
        if (document != null && document.thumbs != null) {
            for (int i = 0; i < document.video_thumbs.size(); i++) {
                if ("f".equals(document.video_thumbs.get(i).type)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean j5(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        rjc rjcVar;
        if (tL_messageMediaPoll != null && (rjcVar = tL_messageMediaPoll.results) != null && !rjcVar.results.isEmpty()) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                if (tL_messageMediaPoll.results.results.get(i).chosen) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence k0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, boolean z2, TextPaint textPaint) {
        if (tL_textWithEntities == null || tL_textWithEntities.text == null) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
        b(spannableStringBuilder, tL_textWithEntities.entities, z, false, z2, false, 0);
        return P5(nz3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
    }

    public static int k1(frb frbVar) {
        int s2 = (int) s2(frbVar.content);
        return s2 == 0 ? (int) s2(frbVar.thumb) : s2;
    }

    public static int k2(TLRPC.Message message) {
        int i = !message.unread ? 1 : 0;
        return !message.media_unread ? i | 2 : i;
    }

    public static int[] l1(frb frbVar) {
        int[] t2 = t2(frbVar.content);
        if (t2 != null) {
            return t2;
        }
        int[] t22 = t2(frbVar.thumb);
        return t22 == null ? new int[]{0, 0} : t22;
    }

    public static String m2(TLObject tLObject, ArrayList arrayList, int i) {
        String str;
        String K;
        long j;
        String str2;
        long j2;
        String str3 = null;
        if (tLObject == null) {
            str2 = "";
            j2 = 0;
        } else {
            if (tLObject instanceof qzc) {
                qzc qzcVar = (qzc) tLObject;
                str = qzcVar.deleted ? ki6.M0(2131748970, null) : hx2.m(0, qzcVar.first_name, qzcVar.last_name);
                K = n6f.p(qzcVar);
                j = qzcVar.id;
            } else {
                tub tubVar = (tub) tLObject;
                str = tubVar.title;
                K = pe2.K(tubVar, false);
                j = -tubVar.id;
            }
            str2 = str;
            str3 = K;
            j2 = j;
        }
        if (i >= 0) {
            TLRPC.TL_messageEntityMentionName tL_messageEntityMentionName = new TLRPC.TL_messageEntityMentionName();
            tL_messageEntityMentionName.user_id = j2;
            tL_messageEntityMentionName.offset = i;
            tL_messageEntityMentionName.length = str2.length();
            arrayList.add(tL_messageEntityMentionName);
        }
        if (TextUtils.isEmpty(str3)) {
            return str2;
        }
        if (i >= 0) {
            TLRPC.TL_messageEntityMentionName tL_messageEntityMentionName2 = new TLRPC.TL_messageEntityMentionName();
            tL_messageEntityMentionName2.user_id = j2;
            tL_messageEntityMentionName2.offset = str2.length() + i + 2;
            tL_messageEntityMentionName2.length = str3.length() + 1;
            arrayList.add(tL_messageEntityMentionName2);
        }
        return String.format("%1$s (@%2$s)", str2, str3);
    }

    public static x7c n1(TLRPC.Document document) {
        if (document == null) {
            return null;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji)) {
                x7c x7cVar = documentAttribute.stickerset;
                if (x7cVar instanceof e8c) {
                    return null;
                }
                return x7cVar;
            }
        }
        return null;
    }

    public static String n2(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return ki6.M0(2131743110, null).toLowerCase();
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            sb.append("@");
            sb.append((String) arrayList.get(i));
            if (i < arrayList.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    public static boolean n4(TLRPC.Message message) {
        if (message != null) {
            return ((message.flags & TLObject.FLAG_30) == 0 && message.quick_reply_shortcut == null) ? false : true;
        }
        return false;
    }

    public static x7c o1(TLRPC.Message message) {
        TLRPC.Document J0 = J0(message);
        if (J0 != null) {
            return n1(J0);
        }
        return null;
    }

    public static void o6(int i, long j, TLRPC.TL_messageMediaToDo tL_messageMediaToDo, int i2, boolean z, int i3) {
        int i4 = 0;
        while (i4 < tL_messageMediaToDo.completions.size()) {
            if (tL_messageMediaToDo.completions.get(i4).id == i2) {
                tL_messageMediaToDo.completions.remove(i4);
                if (tL_messageMediaToDo.completions.isEmpty()) {
                    tL_messageMediaToDo.flags &= -2;
                }
                i4--;
            }
            i4++;
        }
        if (z) {
            msc mscVar = new msc();
            mscVar.id = i2;
            mscVar.completed_by = gj7.w1(i).C1(j);
            mscVar.date = i3;
            tL_messageMediaToDo.flags |= 1;
            tL_messageMediaToDo.completions.add(mscVar);
        }
    }

    public static boolean p(TLRPC.Document document) {
        return (V2(document, true) || b5(document)) && crh.e(1);
    }

    public static boolean p3(TLRPC.Message message) {
        if (message != null) {
            return s3(message.id) || message.ephemeralReceiverBotId != 0;
        }
        return false;
    }

    public static int q2(TLRPC.TL_document tL_document) {
        if (tL_document != null) {
            int size = tL_document.attributes.size();
            for (int i = 0; i < size; i++) {
                TLRPC.DocumentAttribute documentAttribute = tL_document.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    return documentAttribute.w;
                }
            }
        }
        return 0;
    }

    public static boolean q5(TLRPC.Message message) {
        if (p3(message)) {
            return message.ephemeralReceiverBotId == -1 || message.ephemeralAnchorMsgId != 0;
        }
        return false;
    }

    public static boolean r(int i, boolean z, TLRPC.Message message, tub tubVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        cic cicVar;
        if (message == null) {
            return false;
        }
        if (pe2.V(tubVar) && (message.action instanceof ccc)) {
            return false;
        }
        if (message.id >= 0) {
            if (tubVar == null && (cicVar = message.peer_id) != null && cicVar.channel_id != 0) {
                tubVar = gj7.w1(i).O0(Long.valueOf(message.peer_id.channel_id));
            }
            if (pe2.T(tubVar)) {
                if (!z || tubVar.megagroup) {
                    boolean z2 = message.out;
                    if (z2 && (message instanceof TLRPC.TL_messageService)) {
                        if (message.id == 1 || !pe2.y(13, tubVar)) {
                            return false;
                        }
                    } else if (!z) {
                        if (message.id == 1) {
                            return false;
                        }
                        if (!tubVar.creator && (((tL_chatAdminRights = tubVar.admin_rights) == null || (!tL_chatAdminRights.delete_messages && (!z2 || (!tubVar.megagroup && !tL_chatAdminRights.post_messages)))) && (!tubVar.megagroup || !z2))) {
                            return false;
                        }
                    }
                } else if (!tubVar.creator) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = tubVar.admin_rights;
                    if (tL_chatAdminRights2 == null) {
                        return false;
                    }
                    if (!tL_chatAdminRights2.delete_messages && !message.out) {
                        return false;
                    }
                }
            } else if (!z && !message.out && pe2.T(tubVar)) {
                return false;
            }
        }
        return true;
    }

    public static TLRPC.MessageMedia r1(xa7 xa7Var) {
        TLRPC.Message message;
        if (xa7Var == null || (message = xa7Var.k) == null) {
            return null;
        }
        TLRPC.MessageMedia messageMedia = xa7Var.a1;
        return messageMedia != null ? messageMedia : s1(message);
    }

    public static boolean r3(TLRPC.Message message) {
        return p3(message) && !q5(message);
    }

    public static void r6(ArrayList arrayList, List list) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) arrayList.get(i);
            if (photoSize != null) {
                int size2 = list.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size2) {
                        TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) list.get(i2);
                        if (!(photoSize2 instanceof TLRPC.TL_photoSizeEmpty) && !(photoSize2 instanceof TLRPC.TL_photoCachedSize) && photoSize2 != null && photoSize2.type.equals(photoSize.type)) {
                            photoSize.location = photoSize2.location;
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
    }

    public static TLRPC.MessageMedia s1(TLRPC.Message message) {
        TLRPC.MessageMedia messageMedia = message.media;
        return (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || messageMedia.extended_media.isEmpty() || !(message.media.extended_media.get(0) instanceof ffc)) ? message.media : ((ffc) message.media.extended_media.get(0)).media;
    }

    public static double s2(f2d f2dVar) {
        if (f2dVar == null) {
            return 0.0d;
        }
        int size = f2dVar.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = f2dVar.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                return documentAttribute.duration;
            }
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                return documentAttribute.duration;
            }
        }
        return 0.0d;
    }

    public static boolean s3(int i) {
        return (i & 1879048192) == 1610612736;
    }

    public static void s5(TLRPC.Message message, TLRPC.Message message2) {
        if (message == null || message2 == null) {
            return;
        }
        message2.via_bot_id = message.via_bot_id;
        message2.via_bot_name = message.via_bot_name;
        int i = message.flags & 2048;
        int i2 = message2.flags;
        if (i != 0) {
            message2.flags = i2 | 2048;
        } else {
            message2.flags = i2 & (-2049);
        }
    }

    public static void s6(TLRPC.TL_messageMediaPoll tL_messageMediaPoll, rjc rjcVar) {
        ojc ojcVar;
        ArrayList<pjc> arrayList;
        ArrayList arrayList2;
        byte[] bArr;
        ArrayList<pjc> arrayList3;
        if (tL_messageMediaPoll == null || rjcVar == null) {
            return;
        }
        int i = rjcVar.flags & 2;
        boolean z = rjcVar.min;
        if (i != 0) {
            if (!z || (arrayList3 = tL_messageMediaPoll.results.results) == null) {
                arrayList2 = null;
                bArr = null;
            } else {
                int size = arrayList3.size();
                arrayList2 = null;
                bArr = null;
                for (int i2 = 0; i2 < size; i2++) {
                    pjc pjcVar = tL_messageMediaPoll.results.results.get(i2);
                    if (pjcVar.chosen) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(pjcVar.option);
                    }
                    if (pjcVar.correct) {
                        bArr = pjcVar.option;
                    }
                }
            }
            rjc rjcVar2 = tL_messageMediaPoll.results;
            ArrayList<pjc> arrayList4 = rjcVar.results;
            rjcVar2.results = arrayList4;
            if (arrayList2 != null || bArr != null) {
                int size2 = arrayList4.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    pjc pjcVar2 = tL_messageMediaPoll.results.results.get(i3);
                    if (arrayList2 != null) {
                        int size3 = arrayList2.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size3) {
                                break;
                            }
                            if (Arrays.equals(pjcVar2.option, (byte[]) arrayList2.get(i4))) {
                                pjcVar2.chosen = true;
                                arrayList2.remove(i4);
                                break;
                            }
                            i4++;
                        }
                        if (arrayList2.isEmpty()) {
                            arrayList2 = null;
                        }
                    }
                    if (bArr != null && Arrays.equals(pjcVar2.option, bArr)) {
                        pjcVar2.correct = true;
                        bArr = null;
                    }
                    if (arrayList2 == null && bArr == null) {
                        break;
                    }
                }
            }
            tL_messageMediaPoll.results.flags |= 2;
        } else if (!z && (ojcVar = tL_messageMediaPoll.poll) != null && ojcVar.hide_results_until_close && ((arrayList = rjcVar.results) == null || arrayList.isEmpty())) {
            tL_messageMediaPoll.results.results = new ArrayList<>();
            rjc rjcVar3 = tL_messageMediaPoll.results;
            rjcVar3.flags = esg.b(rjcVar3.flags, 2, false);
        }
        if ((rjcVar.flags & 4) != 0) {
            rjc rjcVar4 = tL_messageMediaPoll.results;
            rjcVar4.total_voters = rjcVar.total_voters;
            rjcVar4.flags |= 4;
        }
        if ((rjcVar.flags & 8) != 0) {
            rjc rjcVar5 = tL_messageMediaPoll.results;
            rjcVar5.recent_voters = rjcVar.recent_voters;
            rjcVar5.flags |= 8;
        }
        if ((rjcVar.flags & 16) != 0) {
            rjc rjcVar6 = tL_messageMediaPoll.results;
            rjcVar6.solution = rjcVar.solution;
            rjcVar6.solution_entities = rjcVar.solution_entities;
            rjcVar6.flags |= 16;
        }
        if (rjcVar.min) {
            return;
        }
        rjc rjcVar7 = tL_messageMediaPoll.results;
        rjcVar7.has_unread_votes = rjcVar.has_unread_votes;
        rjcVar7.can_view_stats = rjcVar.can_view_stats;
    }

    public static int[] t2(f2d f2dVar) {
        if (f2dVar == null) {
            return null;
        }
        int size = f2dVar.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = f2dVar.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                return new int[]{documentAttribute.w, documentAttribute.h};
            }
            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                return new int[]{documentAttribute.w, documentAttribute.h};
            }
        }
        return null;
    }

    public static String u0(TLRPC.Document document, boolean z) {
        if (document == null || "audio/ogg".equals(document.mime_type)) {
            return null;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                if (documentAttribute.voice) {
                    return null;
                }
                String str = documentAttribute.performer;
                String str2 = documentAttribute.title;
                if (!TextUtils.isEmpty(str)) {
                    for (int i2 = 0; i2 < 14; i2++) {
                        str = str.replace(x3[i2], " ");
                    }
                }
                if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                    return null;
                }
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append("athumb://itunes.apple.com/search?term=");
                    sb.append(URLEncoder.encode(str + " - " + str2, "UTF-8"));
                    sb.append("&entity=song&limit=4");
                    sb.append(z ? "&s=1" : "");
                    return sb.toString();
                } catch (Exception unused) {
                    continue;
                }
            }
        }
        return null;
    }

    public static long u1(TLRPC.MessageMedia messageMedia) {
        j2d j2dVar;
        TLRPC.Document document = (!(messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (j2dVar = messageMedia.webpage) == null) ? messageMedia instanceof TLRPC.TL_messageMediaGame ? messageMedia.game.document : messageMedia != null ? messageMedia.document : null : j2dVar.document;
        if (document != null) {
            return document.size;
        }
        return 0L;
    }

    public static boolean u4(TLRPC.Document document) {
        if (document != null && "video/mp4".equals(document.mime_type)) {
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    i = documentAttribute.w;
                    i2 = documentAttribute.h;
                    z = documentAttribute.round_message;
                }
            }
            if (z && i <= 1280 && i2 <= 1280) {
                return true;
            }
        }
        return false;
    }

    public static StaticLayout u5(CharSequence charSequence, TextPaint textPaint, int i, float f, float f2, boolean z, Layout.Alignment alignment, boolean z2) {
        if (i <= 0) {
            i = 1;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 24) {
            return new StaticLayout(charSequence, textPaint, i, alignment, f, f2, false);
        }
        StaticLayout.Builder alignment2 = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setLineSpacing(f2, f).setBreakStrategy(!z2 ? 1 : 0).setHyphenationFrequency(0).setAlignment(alignment);
        if (z) {
            alignment2.setIncludePad(false);
        }
        if (i2 >= 28) {
            alignment2.setUseLineSpacingFromFallbacks(false);
        }
        StaticLayout build = alignment2.build();
        for (int i3 = 0; i3 < build.getLineCount(); i3++) {
            if (build.getLineRight(i3) > i) {
                StaticLayout.Builder alignment3 = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setLineSpacing(f2, f).setBreakStrategy(0).setHyphenationFrequency(0).setAlignment(alignment);
                if (z) {
                    alignment3.setIncludePad(false);
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    alignment3.setUseLineSpacingFromFallbacks(false);
                }
                return alignment3.build();
            }
        }
        return build;
    }

    public static void u6(TLRPC.Message message, qfc qfcVar) {
        if (message == null || qfcVar == null) {
            return;
        }
        qfc qfcVar2 = message.reactions;
        if (qfcVar2 != null) {
            int size = qfcVar2.results.size();
            boolean z = false;
            for (int i = 0; i < size; i++) {
                TLRPC.ReactionCount reactionCount = message.reactions.results.get(i);
                int size2 = qfcVar.results.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    TLRPC.ReactionCount reactionCount2 = qfcVar.results.get(i2);
                    if (jd9.g(reactionCount.reaction, reactionCount2.reaction)) {
                        if (!z && qfcVar.min && reactionCount.chosen) {
                            reactionCount2.chosen = true;
                            z = true;
                        }
                        reactionCount2.lastDrawnPosition = reactionCount.lastDrawnPosition;
                    }
                }
                if (reactionCount.chosen) {
                    z = true;
                }
            }
        }
        message.reactions = qfcVar;
        message.flags |= TLObject.FLAG_20;
    }

    public static CharSequence v2() {
        if (A3 == null) {
            A3 = new SpannableStringBuilder("g");
            so2 so2Var = new so2(R.drawable.msg_folders_groups, 0);
            so2Var.L = 0.7f;
            so2Var.M = 0.7f;
            A3.setSpan(so2Var, 0, 1, 33);
        }
        return A3;
    }

    public static boolean v4(TLRPC.Message message) {
        return (!(s1(message) instanceof TLRPC.TL_messageMediaWebPage) || s1(message).webpage == null) ? s1(message) != null && u4(s1(message).document) : u4(s1(message).webpage.document);
    }

    public static StaticLayout v5(CharSequence charSequence, TextPaint textPaint, int i, float f, boolean z) {
        return u5(charSequence, textPaint, i, 1.0f, f, z, Layout.Alignment.ALIGN_NORMAL, false);
    }

    public static long w0(TLRPC.Message message) {
        cic cicVar = message.peer_id;
        if (cicVar != null) {
            return cicVar.channel_id;
        }
        return 0L;
    }

    public static CharSequence w6() {
        CharSequence[] charSequenceArr = z3;
        if (charSequenceArr == null) {
            charSequenceArr = new CharSequence[2];
            z3 = charSequenceArr;
        }
        if (charSequenceArr[0] == null) {
            charSequenceArr[0] = new SpannableStringBuilder("u");
            so2 so2Var = new so2(R.drawable.mini_reply_user, 0);
            so2Var.K = 0.9f;
            float M = nm.M(1.0f);
            so2Var.r = 0.0f;
            so2Var.s = M;
            ((SpannableStringBuilder) z3[0]).setSpan(so2Var, 0, 1, 33);
        }
        return z3[0];
    }

    public static boolean y(TLRPC.Document document) {
        String str;
        if (document != null && (str = document.mime_type) != null) {
            if (!(j3(document) && (str.equalsIgnoreCase("image/png") || str.equalsIgnoreCase("image/jpg") || str.equalsIgnoreCase("image/jpeg"))) && (Build.VERSION.SDK_INT < 26 || !str.equalsIgnoreCase("image/heic"))) {
                boolean z = y21.a;
            } else {
                for (int i = 0; i < document.attributes.size(); i++) {
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                        TLRPC.TL_documentAttributeImageSize tL_documentAttributeImageSize = (TLRPC.TL_documentAttributeImageSize) documentAttribute;
                        return tL_documentAttributeImageSize.w < 6000 && tL_documentAttributeImageSize.h < 6000;
                    }
                }
            }
        }
        return false;
    }

    public static boolean y3(TLRPC.Message message) {
        return ((message.flags & 4) == 0 || message.fwd_from == null) ? false : true;
    }

    public static boolean y4(TLRPC.Message message) {
        if (message instanceof TLRPC.TL_message_secret) {
            return ((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || v4(message) || Y4(message)) && s1(message).ttl_seconds != 0;
        }
        if (message instanceof TLRPC.TL_message) {
            return ((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || (s1(message) instanceof TLRPC.TL_messageMediaDocument)) && s1(message).ttl_seconds != 0;
        }
        return false;
    }

    public static long z1(TLRPC.Message message) {
        cic cicVar;
        if (message == null || (cicVar = message.saved_peer_id) == null) {
            return 0L;
        }
        long j = cicVar.chat_id;
        if (j == 0) {
            j = cicVar.channel_id;
            if (j == 0) {
                return cicVar.user_id;
            }
        }
        return -j;
    }

    public static boolean z3(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) {
                return ((TLRPC.TL_documentAttributeCustomEmoji) documentAttribute).free;
            }
        }
        return false;
    }

    public final int A0() {
        if (y2()) {
            return nm.M(52.0f);
        }
        return 0;
    }

    public final boolean A2() {
        TLRPC.MessageMedia messageMedia = this.k.media;
        return (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || messageMedia.extended_media.isEmpty() || !(this.k.media.extended_media.get(0) instanceof gfc)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A3() {
        tub tubVar;
        cic cicVar;
        cic cicVar2 = this.k.peer_id;
        tub tubVar2 = null;
        if (cicVar2 != null) {
            long j = cicVar2.channel_id;
            if (j != 0) {
                tubVar = x0(null, null, j);
                if (!(this.k.peer_id instanceof pic) && pe2.V(tubVar)) {
                    return true;
                }
                cicVar = this.k.from_id;
                if (cicVar != null) {
                    long j2 = cicVar.channel_id;
                    if (j2 != 0) {
                        tubVar2 = x0(null, null, j2);
                    }
                }
                return (this.k.from_id instanceof pic) && pe2.V(tubVar2);
            }
        }
        tubVar = null;
        if (!(this.k.peer_id instanceof pic)) {
        }
        cicVar = this.k.from_id;
        if (cicVar != null) {
        }
        if (this.k.from_id instanceof pic) {
            return false;
        }
    }

    public final boolean A4() {
        TLRPC.Message message = this.k;
        return message.send_state == 1 && message.id < 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x004f, code lost:
    
        if (r0.signature_profiles != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0091, code lost:
    
        if (r6.megagroup != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a9, code lost:
    
        if (r6.megagroup != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00af, code lost:
    
        if (C3() == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x005d, code lost:
    
        if (E0(r10.k) == 489000) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A5() {
        TLRPC.Message message;
        boolean z;
        hfc hfcVar;
        if (!this.k2 && !this.o2 && !this.m2 && this.n2 == null && (((message = this.k) == null || message.guestchat_via_from == null) && this.q2 == 0)) {
            long E0 = E0(message);
            int i = this.K1;
            if (E0 < 0) {
                tub O0 = gj7.w1(i).O0(Long.valueOf(-E0(this.k)));
                if (!p3(this.k) || !pe2.V(O0)) {
                    if (O0 != null) {
                    }
                    z = false;
                }
                return false;
            }
            if (!D4()) {
                if (E0(this.k) != b6f.h(i).n) {
                    cic cicVar = this.k.peer_id;
                    tub tubVar = null;
                    if (cicVar != null) {
                        long j = cicVar.channel_id;
                        if (j != 0) {
                            tubVar = x0(null, null, j);
                        }
                    }
                    if (pe2.T(tubVar)) {
                    }
                    cic cicVar2 = this.k.peer_id;
                    if (cicVar2 != null) {
                        if (cicVar2.chat_id == 0) {
                            if (cicVar2.channel_id != 0) {
                                if (tubVar != null) {
                                }
                            }
                        }
                    }
                    if (B3() || z || this.T != 0 || ((hfcVar = this.k.fwd_from) != null && hfcVar.saved_from_peer != null)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean B() {
        if (O2(true)) {
            return true;
        }
        TLRPC.Document I0 = I0();
        if (I0 != null && !(I0 instanceof TLRPC.TL_documentEncrypted)) {
            if (fna.w0) {
                return true;
            }
            for (int i = 0; i < I0.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    return documentAttribute.supports_streaming;
                }
            }
            if (fna.x0 && "video/x-matroska".equals(I0.mime_type)) {
                return true;
            }
        }
        return false;
    }

    public final int B0() {
        if (fna.B0 && !b4() && c3()) {
            return nm.M(3.0f);
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x003a, code lost:
    
        if (r5.round_message != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0137 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String B1(boolean z) {
        qzc b2;
        tub O0;
        tub tubVar;
        TLRPC.Document L0 = L0();
        if (L0 != null) {
            boolean z2 = false;
            for (int i = 0; i < L0.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = L0.attributes.get(i);
                if (!(documentAttribute instanceof TLRPC.TL_documentAttributeAudio)) {
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    }
                    if (z2) {
                        if (!z) {
                            return null;
                        }
                        if (!b4()) {
                            hfc hfcVar = this.k.fwd_from;
                            int i2 = this.K1;
                            if (hfcVar != null) {
                                cic cicVar = hfcVar.from_id;
                                if ((cicVar instanceof tic) && cicVar.user_id == b6f.h(i2).e()) {
                                }
                            }
                            TLRPC.Message message = this.k;
                            hfc hfcVar2 = message.fwd_from;
                            if (hfcVar2 != null) {
                                cic cicVar2 = hfcVar2.from_id;
                                if (cicVar2 instanceof pic) {
                                    O0 = gj7.w1(i2).O0(Long.valueOf(this.k.fwd_from.from_id.channel_id));
                                } else if (cicVar2 instanceof ric) {
                                    O0 = gj7.w1(i2).O0(Long.valueOf(this.k.fwd_from.from_id.chat_id));
                                } else if (cicVar2 instanceof tic) {
                                    b2 = gj7.w1(i2).b2(Long.valueOf(this.k.fwd_from.from_id.user_id));
                                    tubVar = null;
                                    if (b2 == null) {
                                        return n6f.r(b2);
                                    }
                                    if (tubVar != null) {
                                        return tubVar.title;
                                    }
                                } else {
                                    String str = hfcVar2.from_name;
                                    if (str != null) {
                                        return str;
                                    }
                                }
                                tubVar = O0;
                                b2 = null;
                                if (b2 == null) {
                                }
                            }
                            cic cicVar3 = message.from_id;
                            if (cicVar3 instanceof ric) {
                                O0 = gj7.w1(i2).O0(Long.valueOf(this.k.from_id.chat_id));
                            } else if (cicVar3 instanceof pic) {
                                O0 = gj7.w1(i2).O0(Long.valueOf(this.k.from_id.channel_id));
                            } else if (cicVar3 != null || message.peer_id.channel_id == 0) {
                                b2 = gj7.w1(i2).b2(Long.valueOf(this.k.from_id.user_id));
                                tubVar = null;
                                if (b2 == null) {
                                }
                            } else {
                                O0 = gj7.w1(i2).O0(Long.valueOf(this.k.peer_id.channel_id));
                            }
                            tubVar = O0;
                            b2 = null;
                            if (b2 == null) {
                            }
                        }
                        return ki6.M0(2131750383, null);
                    }
                } else if (!documentAttribute.voice) {
                    String str2 = documentAttribute.performer;
                    return (TextUtils.isEmpty(str2) && z) ? ki6.M0(2131753854, null) : str2;
                }
                z2 = true;
                if (z2) {
                }
            }
        }
        return ki6.M0(2131753854, null);
    }

    public final boolean B2() {
        ArrayList arrayList = this.b2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public final boolean B3() {
        TLRPC.Message message = this.k;
        if (message == null) {
            return false;
        }
        cic cicVar = message.peer_id;
        tub tubVar = null;
        if (cicVar != null) {
            long j = cicVar.channel_id;
            if (j != 0) {
                tubVar = x0(null, null, j);
            }
        }
        return (this.k.from_id instanceof pic) && pe2.T(tubVar) && tubVar.megagroup;
    }

    public final boolean B4() {
        int i;
        tub O0;
        Boolean bool = this.u2;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.k != null && (((i = this.D) == 1 || i == 3 || i == 9 || i == 8 || i == 5) && !this.B0 && !this.k2 && !b4())) {
            TLRPC.Message message = this.k;
            if (message.send_state == 0) {
                if (!message.restriction_reason.isEmpty()) {
                    for (int i2 = 0; i2 < this.k.restriction_reason.size(); i2++) {
                        wlc wlcVar = this.k.restriction_reason.get(i2);
                        if ("sensitive".equals(wlcVar.reason)) {
                            if (!"all".equals(wlcVar.platform)) {
                                if ("android".equals(wlcVar.platform) || "android-ios".equals(wlcVar.platform) || "ios-android".equals(wlcVar.platform)) {
                                    a.t();
                                    if (!y21.a()) {
                                    }
                                }
                                if ("android-all".equals(wlcVar.platform)) {
                                }
                            }
                            this.u2 = Boolean.TRUE;
                            return true;
                        }
                    }
                }
                if (E0(this.k) < 0 && (O0 = gj7.w1(this.K1).O0(Long.valueOf(-E0(this.k)))) != null && O0.restriction_reason != null) {
                    for (int i3 = 0; i3 < O0.restriction_reason.size(); i3++) {
                        wlc wlcVar2 = O0.restriction_reason.get(i3);
                        if ("sensitive".equals(wlcVar2.reason)) {
                            if (!"all".equals(wlcVar2.platform)) {
                                if ("android".equals(wlcVar2.platform) || "android-ios".equals(wlcVar2.platform) || "ios-android".equals(wlcVar2.platform)) {
                                    a.t();
                                    if (!y21.a()) {
                                    }
                                }
                                if ("android-all".equals(wlcVar2.platform)) {
                                }
                            }
                            this.u2 = Boolean.TRUE;
                            return true;
                        }
                    }
                }
                this.u2 = Boolean.FALSE;
            }
        }
        return false;
    }

    public final boolean B5() {
        if (this.k2) {
            return false;
        }
        if (A2()) {
            return true;
        }
        TLRPC.Message message = this.k;
        if (message instanceof TLRPC.TL_message_secret) {
            int max = Math.max(message.ttl, s1(message).ttl_seconds);
            if (max > 0) {
                return (((s1(this.k) instanceof TLRPC.TL_messageMediaPhoto) || Y4(this.k) || G3(this.k)) && max <= 60) || t4();
            }
            return false;
        }
        if (!(message instanceof TLRPC.TL_message) || s1(message) == null || s1(this.k).ttl_seconds == 0) {
            return false;
        }
        return (s1(this.k) instanceof TLRPC.TL_messageMediaPhoto) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument);
    }

    public final boolean C() {
        if (this.k == null || this.Q2 || this.M2 || !g5()) {
            return false;
        }
        TLRPC.Message message = this.k;
        return message.voiceTranscriptionFinal && !TextUtils.isEmpty(message.voiceTranscription);
    }

    public final boolean C2() {
        TLRPC.Message message;
        if (this.G0 || this.k2 || (message = this.k) == null) {
            return false;
        }
        if (!this.O2) {
            TLRPC.ReplyMarkup replyMarkup = message.reply_markup;
            if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                return true;
            }
        }
        return this.r2 != null;
    }

    public final boolean C3() {
        TLRPC.Message message = this.k;
        return (message.from_id instanceof tic) && !message.post;
    }

    public final boolean C4() {
        TLRPC.Message message = this.k;
        return message.send_state == 0 || message.id > 0;
    }

    public boolean C5() {
        hfc hfcVar;
        if (this.D == 23 && !t3()) {
            return true;
        }
        if (E0(this.k) == 489000) {
            return false;
        }
        boolean z = this.o2;
        TLRPC.Message message = this.k;
        int i = this.K1;
        if (z) {
            if (message == null || message.fwd_from == null) {
                return false;
            }
            long e = b6f.h(i).e();
            long Y1 = Y1(e, this.k);
            long n = fj3.n(this.k.fwd_from.saved_from_peer);
            if (n >= 0) {
                n = fj3.n(this.k.fwd_from.from_id);
            }
            return n == 0 ? Y1 >= 0 && Y1 != 2666000 : (Y1 == n || n == e) ? false : true;
        }
        if (((message.flags & 4) == 0 && !(r1(this) instanceof TLRPC.TL_messageMediaPaidMedia)) || (hfcVar = this.k.fwd_from) == null || hfcVar.imported) {
            return false;
        }
        cic cicVar = hfcVar.saved_from_peer;
        if (cicVar != null) {
            cic cicVar2 = hfcVar.from_id;
            if ((cicVar2 instanceof pic) && cicVar.channel_id == cicVar2.channel_id) {
                return false;
            }
        }
        return b6f.h(i).e() != E0(this.k);
    }

    public final boolean D() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (s1 instanceof TLRPC.TL_messageMediaPoll) {
            return E((TLRPC.TL_messageMediaPoll) s1);
        }
        return false;
    }

    public final long D0() {
        return E0(this.k);
    }

    public final String D1(boolean z) {
        TLRPC.Document L0 = L0();
        if (L0 != null) {
            for (int i = 0; i < L0.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = L0.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    if (documentAttribute.voice) {
                        if (z) {
                            return ki6.s(this.k.date, true);
                        }
                        return null;
                    }
                    String str = documentAttribute.title;
                    if (str != null && str.length() != 0) {
                        return str;
                    }
                    String D = og4.D(L0);
                    return (TextUtils.isEmpty(D) && z) ? ki6.M0(2131753853, null) : D;
                }
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeVideo) && documentAttribute.round_message) {
                    boolean n4 = n4(this.k);
                    TLRPC.Message message = this.k;
                    if (!n4) {
                        return ki6.s(message.date, true);
                    }
                    StringBuilder sb = new StringBuilder("/");
                    String O1 = O1(message);
                    if (O1 == null) {
                        p99 c = q99.f(this.K1).c(N1(this.k));
                        O1 = c != null ? c.b : "";
                    }
                    sb.append(O1);
                    return ki6.a0(null, null, 2131752669, sb.toString());
                }
            }
            String D2 = og4.D(L0);
            if (!TextUtils.isEmpty(D2)) {
                return D2;
            }
        }
        return ki6.M0(2131753853, null);
    }

    public final boolean D2() {
        TLRPC.MessageMedia messageMedia;
        return (!this.k2 && (((messageMedia = this.k.media) != null && messageMedia.spoiler) || B5())) || K3();
    }

    public final boolean D3() {
        return G3(this.k);
    }

    public final boolean D4() {
        return this.R0 != null;
    }

    public boolean D5() {
        TLRPC.Message message;
        hfc hfcVar;
        if (this.k2 || this.X2 || E0(this.k) == 489000) {
            return false;
        }
        boolean z = this.o2;
        int i = this.K1;
        if (z) {
            long j = b6f.h(i).n;
            long Y1 = Y1(j, this.k);
            if (Y1 == j || Y1 == 2666000 || (message = this.k) == null || (hfcVar = message.fwd_from) == null) {
                return false;
            }
            return (hfcVar.from_id == null && hfcVar.saved_from_id == null) ? false : true;
        }
        if (this.D == 27 || D4() || this.D2 || this.t1 || this.r1 || this.T != 0) {
            return false;
        }
        if (this.q2 == 2) {
            return true;
        }
        TLRPC.Message message2 = this.k;
        if (message2.noforwards) {
            return false;
        }
        if (message2.fwd_from != null && !b4()) {
            TLRPC.Message message3 = this.k;
            if (message3.fwd_from.saved_from_peer != null && E0(message3) == b6f.h(i).e()) {
                return true;
            }
        }
        int i2 = this.D;
        if (i2 == 13 || i2 == 15 || i2 == 19) {
            return false;
        }
        hfc hfcVar2 = this.k.fwd_from;
        if (hfcVar2 != null && (hfcVar2.from_id instanceof pic) && !b4()) {
            return true;
        }
        if (!C3()) {
            TLRPC.Message message4 = this.k;
            if (!(message4.from_id instanceof pic) && !message4.post) {
                return false;
            }
            if ((s1(message4) instanceof TLRPC.TL_messageMediaWebPage) && !b4()) {
                return true;
            }
            if (M4()) {
                return false;
            }
            TLRPC.Message message5 = this.k;
            if (message5.peer_id.channel_id == 0) {
                return false;
            }
            if (message5.via_bot_id == 0 && message5.reply_to == null) {
                return true;
            }
            int i3 = this.D;
            return (i3 == 13 || i3 == 15) ? false : true;
        }
        qzc b2 = gj7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
        if (b2 != null && b2.bot && ("reviews_bot".equals(n6f.p(b2)) || "ReviewInsightsBot".equals(n6f.p(b2)))) {
            return true;
        }
        if ((s1(this.k) instanceof TLRPC.TL_messageMediaEmpty) || s1(this.k) == null) {
            return false;
        }
        if ((s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && !(s1(this.k).webpage instanceof k2d)) {
            return false;
        }
        if (b2 != null && b2.bot && !z2()) {
            return true;
        }
        if (a4()) {
            return false;
        }
        if (s1(this.k) instanceof TLRPC.TL_messageMediaGame) {
            return true;
        }
        if (((s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) && !z2()) || (s1(this.k) instanceof TLRPC.TL_messageMediaWebPage)) {
            return true;
        }
        cic cicVar = this.k.peer_id;
        tub tubVar = null;
        if (cicVar != null) {
            long j2 = cicVar.channel_id;
            if (j2 != 0) {
                tubVar = x0(null, null, j2);
            }
        }
        return pe2.T(tubVar) && tubVar.megagroup && pe2.t0(tubVar) && !(s1(this.k) instanceof TLRPC.TL_messageMediaContact) && !(s1(this.k) instanceof TLRPC.TL_messageMediaGeo);
    }

    public final Long E1() {
        qfc qfcVar;
        ArrayList<tfc> arrayList;
        TLRPC.Message message = this.k;
        if (message == null || (qfcVar = message.reactions) == null || (arrayList = qfcVar.top_reactors) == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            tfc tfcVar = arrayList.get(i);
            i++;
            tfc tfcVar2 = tfcVar;
            if (tfcVar2 != null && tfcVar2.my) {
                if (tfcVar2.anonymous) {
                    return 2666000L;
                }
                cic cicVar = tfcVar2.peer_id;
                if (cicVar != null) {
                    return Long.valueOf(fj3.n(cicVar));
                }
            }
        }
        return null;
    }

    public final boolean E2() {
        TLRPC.Message message = this.k;
        if (message != null && message.entities != null) {
            for (int i = 0; i < this.k.entities.size(); i++) {
                if (!(this.k.entities.get(i) instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean E4() {
        TLRPC.Message message = this.k;
        if (message == null) {
            return false;
        }
        ibc ibcVar = message.action;
        return (ibcVar instanceof cec) || (ibcVar instanceof gec);
    }

    public final boolean E5() {
        long E0 = E0(this.k);
        int i = this.K1;
        return (!pe2.o0(i, E0) || d1() == b6f.h(i).e() || b4()) ? false : true;
    }

    public final boolean F() {
        if (this.k.action == null) {
            if (H2()) {
                return true;
            }
            xa7 xa7Var = this.C;
            if (xa7Var != null && xa7Var.k.replies != null) {
                return true;
            }
            TLRPC.MessageReplyHeader messageReplyHeader = this.k.reply_to;
            if ((messageReplyHeader != null ? messageReplyHeader.reply_to_top_id : 0) != 0) {
                return true;
            }
        }
        return false;
    }

    public final String F0() {
        if (!g3()) {
            return null;
        }
        TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) s1(this.k);
        return TextUtils.isEmpty(tL_messageMediaDice.emoticon) ? "🎲" : tL_messageMediaDice.emoticon.replace("️", "");
    }

    public final int F1() {
        int i;
        int M;
        int i2;
        if (this.t1 && (i2 = this.e2) > 0) {
            return i2;
        }
        if (!nm.S1()) {
            Point point = nm.q;
            i = point.x;
            if (i <= point.y) {
                return i;
            }
            M = nm.M(50.0f);
        } else {
            if (this.D != 36) {
                return nm.S0();
            }
            Point point2 = nm.q;
            i = point2.x;
            if (nm.E) {
                return i;
            }
            if (nm.R1() && i <= point2.y) {
                return i;
            }
            M = nm.o1(i, 0, 0);
        }
        return i - M;
    }

    public final boolean F2(id9 id9Var) {
        if (G2() && id9Var != null) {
            for (int i = 0; i < this.k.reactions.results.size(); i++) {
                if (id9Var.f(this.k.reactions.results.get(i).reaction)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean F4() {
        int i = this.D;
        if (i != 1000) {
            return i == 13;
        }
        TLRPC.Document L0 = L0();
        return G4(L0) || a5(L0);
    }

    public final int G0() {
        if (s1(this.k) instanceof TLRPC.TL_messageMediaDice) {
            return ((TLRPC.TL_messageMediaDice) s1(this.k)).value;
        }
        return -1;
    }

    public final boolean G2() {
        qfc qfcVar = this.k.reactions;
        return (qfcVar == null || qfcVar.results.isEmpty()) ? false : true;
    }

    public final hd7 G5() {
        TLRPC.Message message;
        xa7 xa7Var = this.C;
        if (xa7Var != null && (message = xa7Var.k) != null) {
            gsc gscVar = message.suggested_post;
            if (gscVar != null) {
                return hd7.b(gscVar);
            }
            ibc ibcVar = message.action;
            if (ibcVar instanceof tec) {
                return new hd7(uk.m(((tec) ibcVar).price), r3.schedule_date);
            }
        }
        return null;
    }

    public final void H() {
        nn[] nnVarArr;
        int i;
        this.n = null;
        this.o = null;
        if (this.P1 == 1 && !(s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && !(s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) && ((s1(this.k) instanceof TLRPC.TL_messageMediaEmpty) || s1(this.k) == null)) {
            TLRPC.Message message = this.k;
            if (message.grouped_id == 0) {
                boolean isEmpty = message.entities.isEmpty();
                int i2 = this.K1;
                if (isEmpty) {
                    CharSequence charSequence = this.v;
                    int indexOf = TextUtils.indexOf(charSequence, "🏻");
                    if (indexOf >= 0) {
                        this.u = "_c1";
                        charSequence = charSequence.subSequence(0, indexOf);
                    } else {
                        indexOf = TextUtils.indexOf(charSequence, "🏼");
                        if (indexOf >= 0) {
                            this.u = "_c2";
                            charSequence = charSequence.subSequence(0, indexOf);
                        } else {
                            indexOf = TextUtils.indexOf(charSequence, "🏽");
                            if (indexOf >= 0) {
                                this.u = "_c3";
                                charSequence = charSequence.subSequence(0, indexOf);
                            } else {
                                indexOf = TextUtils.indexOf(charSequence, "🏾");
                                if (indexOf >= 0) {
                                    this.u = "_c4";
                                    charSequence = charSequence.subSequence(0, indexOf);
                                } else {
                                    indexOf = TextUtils.indexOf(charSequence, "🏿");
                                    if (indexOf >= 0) {
                                        this.u = "_c5";
                                        charSequence = charSequence.subSequence(0, indexOf);
                                    } else {
                                        this.u = "";
                                    }
                                }
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(this.u) && (i = indexOf + 2) < this.v.length()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(charSequence.toString());
                        CharSequence charSequence2 = this.v;
                        sb.append(charSequence2.subSequence(i, charSequence2.length()).toString());
                        charSequence = sb.toString();
                    }
                    if (TextUtils.isEmpty(this.u) || f14.k.contains(charSequence.toString())) {
                        this.n = sy6.e0(i2).W(charSequence);
                    }
                } else if (this.k.entities.size() == 1 && (this.k.entities.get(0) instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                    try {
                        Long valueOf = Long.valueOf(((TLRPC.TL_messageEntityCustomEmoji) this.k.entities.get(0)).document_id);
                        this.o = valueOf;
                        TLRPC.Document e = cn.e(i2, valueOf.longValue());
                        this.n = e;
                        if (e == null) {
                            CharSequence charSequence3 = this.v;
                            if ((charSequence3 instanceof Spanned) && (nnVarArr = (nn[]) ((Spanned) charSequence3).getSpans(0, charSequence3.length(), nn.class)) != null && nnVarArr.length == 1) {
                                this.n = nnVarArr[0].document;
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        if (this.n == null && this.o == null) {
            o0(null);
            return;
        }
        if (F4()) {
            this.D = 13;
        } else if (U2()) {
            this.D = 15;
        } else {
            this.D = 1000;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0093, code lost:
    
        if (r10 > 0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ylc H0() {
        cyf cyfVar;
        long j;
        ylc ylcVar;
        TLRPC.Message message = this.k;
        if (message == null) {
            return null;
        }
        if (this.M2 && (ylcVar = message.translatedRichMessage) != null) {
            return ylcVar;
        }
        if (message.rich_message != null || !(s1(message) instanceof TLRPC.TL_messageMediaWidget)) {
            return this.k.rich_message;
        }
        ylc ylcVar2 = this.A2;
        if (ylcVar2 != null) {
            return ylcVar2;
        }
        TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) s1(this.k);
        ConcurrentHashMap concurrentHashMap = fyf.a;
        String str = "tg-widget:" + this.K1 + "/" + E0(this.k) + "/" + this.k.id + "/" + Arrays.hashCode(tL_messageMediaWidget.payload);
        ConcurrentHashMap concurrentHashMap2 = fyf.a;
        cyf cyfVar2 = (cyf) concurrentHashMap2.get(str);
        if (cyfVar2 == null) {
            int i = this.K1;
            long E0 = E0(this.k);
            TLRPC.Message message2 = this.k;
            int i2 = message2.id;
            long j2 = message2.via_bot_id;
            if (j2 == 0) {
                hfc hfcVar = message2.fwd_from;
                if (hfcVar != null) {
                    cic cicVar = hfcVar.from_id;
                    if (cicVar instanceof tic) {
                        j2 = cicVar.user_id;
                    }
                    j = 0;
                } else {
                    j2 = d1();
                }
                cyfVar = new cyf(str, i, E0, i2, j, tL_messageMediaWidget, false);
                if (!z.a()) {
                    x xVar = x.w;
                    synchronized (xVar.a) {
                        if (xVar.k && xVar.l && xVar.s() > 1) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime >= xVar.f) {
                                xVar.e = 1;
                            }
                            xVar.e = Math.min(4, xVar.e + 1);
                            xVar.f = elapsedRealtime + 4000;
                            xVar.w();
                            xVar.b.removeCallbacks(xVar.u);
                            xVar.b.postDelayed(xVar.u, 4050L);
                        }
                    }
                }
                if (((cyf) concurrentHashMap2.putIfAbsent(str, cyfVar)) == null) {
                    xl7 b0 = xl7.b0(cyfVar.b);
                    b0.a.b(new gvf(b0, cyfVar, (byte) 8));
                }
            }
            j = j2;
            cyfVar = new cyf(str, i, E0, i2, j, tL_messageMediaWidget, false);
            if (!z.a()) {
            }
            if (((cyf) concurrentHashMap2.putIfAbsent(str, cyfVar)) == null) {
            }
        } else if (cyfVar2.t != tL_messageMediaWidget) {
            nm.h3(new gvf(cyfVar2, tL_messageMediaWidget, (byte) 7));
        }
        ylc n = fyf.n(str);
        this.A2 = n;
        return n;
    }

    public final boolean H2() {
        vfc vfcVar = this.k.replies;
        return vfcVar != null && vfcVar.replies > 0;
    }

    public final boolean H3() {
        return this.D == 26;
    }

    public final void I(int[] iArr) {
        TextPaint textPaint;
        Integer valueOf = iArr == null ? null : Integer.valueOf(iArr[0]);
        if (valueOf == null || valueOf.intValue() < 1 || this.k == null || E2()) {
            CharSequence charSequence = this.v;
            nn[] nnVarArr = (nn[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), nn.class);
            if (nnVarArr == null || nnVarArr.length <= 0) {
                this.R1 = 0;
                return;
            }
            this.R1 = nnVarArr.length;
            for (int i = 0; i < nnVarArr.length; i++) {
                nnVarArr[i].replaceFontMetrics(aje.i2.getFontMetricsInt(), (int) (aje.i2.getTextSize() + nm.M(4.0f)), -1);
                nnVarArr[i].full = false;
            }
            return;
        }
        CharSequence charSequence2 = this.v;
        kz3[] kz3VarArr = (kz3[]) ((Spannable) charSequence2).getSpans(0, charSequence2.length(), kz3.class);
        CharSequence charSequence3 = this.v;
        nn[] nnVarArr2 = (nn[]) ((Spannable) charSequence3).getSpans(0, charSequence3.length(), nn.class);
        this.P1 = Math.max(valueOf.intValue(), (kz3VarArr == null ? 0 : kz3VarArr.length) + (nnVarArr2 == null ? 0 : nnVarArr2.length));
        this.R1 = nnVarArr2 == null ? 0 : nnVarArr2.length;
        this.Q1 = 0;
        if (nnVarArr2 != null) {
            for (nn nnVar : nnVarArr2) {
                if (!nnVar.standard) {
                    this.Q1++;
                }
            }
        }
        int i2 = this.P1;
        boolean z = (i2 - (kz3VarArr == null ? 0 : kz3VarArr.length)) - (nnVarArr2 == null ? 0 : nnVarArr2.length) > 0;
        this.O1 = z;
        if (i2 == 0 || z) {
            if (nnVarArr2 == null || nnVarArr2.length <= 0) {
                return;
            }
            for (int i3 = 0; i3 < nnVarArr2.length; i3++) {
                nnVarArr2[i3].replaceFontMetrics(aje.i2.getFontMetricsInt(), (int) (aje.i2.getTextSize() + nm.M(4.0f)), -1);
                nnVarArr2[i3].full = false;
            }
            return;
        }
        int i4 = this.Q1;
        boolean z2 = i2 == i4;
        int i5 = 2;
        switch (Math.max(i2, i4)) {
            case 0:
            case 1:
            case 2:
                TextPaint[] textPaintArr = aje.s2;
                textPaint = z2 ? textPaintArr[0] : textPaintArr[2];
                i5 = 1;
                break;
            case 3:
                TextPaint[] textPaintArr2 = aje.s2;
                textPaint = z2 ? textPaintArr2[1] : textPaintArr2[3];
                i5 = 1;
                break;
            case 4:
                TextPaint[] textPaintArr3 = aje.s2;
                textPaint = z2 ? textPaintArr3[2] : textPaintArr3[4];
                i5 = 1;
                break;
            case 5:
                TextPaint[] textPaintArr4 = aje.s2;
                if (z2) {
                    textPaint = textPaintArr4[3];
                    break;
                } else {
                    textPaint = textPaintArr4[5];
                    break;
                }
            case 6:
                TextPaint[] textPaintArr5 = aje.s2;
                if (z2) {
                    textPaint = textPaintArr5[4];
                    break;
                } else {
                    textPaint = textPaintArr5[5];
                    break;
                }
            default:
                int i6 = this.P1 > 9 ? 0 : -1;
                textPaint = aje.s2[5];
                i5 = i6;
                break;
        }
        int textSize = (int) (textPaint.getTextSize() + nm.M(4.0f));
        if (kz3VarArr != null && kz3VarArr.length > 0) {
            for (kz3 kz3Var : kz3VarArr) {
                kz3Var.a = textPaint.getFontMetricsInt();
                kz3Var.c = textSize;
            }
        }
        if (nnVarArr2 == null || nnVarArr2.length <= 0) {
            return;
        }
        for (int i7 = 0; i7 < nnVarArr2.length; i7++) {
            nnVarArr2[i7].replaceFontMetrics(textPaint.getFontMetricsInt(), textSize, i5);
            nnVarArr2[i7].full = true;
        }
    }

    public final TLRPC.Document I0() {
        bcf bcfVar;
        TLRPC.Document document = this.n;
        return document != null ? document : (!O2(true) || (bcfVar = this.o3) == null) ? J0(this.k) : bcfVar.g;
    }

    public final long I1() {
        if (this.D != 17) {
            return 0L;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (s1 instanceof TLRPC.TL_messageMediaPoll) {
            return ((TLRPC.TL_messageMediaPoll) s1).poll.id;
        }
        return 0L;
    }

    public final boolean I2() {
        TLRPC.MessageMedia messageMedia = this.k.media;
        return (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || messageMedia.extended_media.isEmpty() || !(this.k.media.extended_media.get(0) instanceof ffc)) ? false : true;
    }

    public final boolean I3() {
        return H3() || J3();
    }

    public final boolean J() {
        CharSequence charSequence;
        int i = this.D;
        if ((i == 0 || i == 19 || i == 36) && this.k.peer_id != null && (charSequence = this.v) != null && (charSequence.length() != 0 || this.Z1)) {
            if (this.S1) {
                int F1 = (!nm.S1() || this.T == 0) ? F1() : nm.M(530.0f);
                TextPaint textPaint = aje.i2;
                float textSize = textPaint != null ? textPaint.getTextSize() : 0.0f;
                if (Math.abs(this.T1 - F1) > (this.D == 36 ? 0 : nm.M(52.0f)) || this.U1 != nm.p || this.X1 != textSize || this.V1 != fna.B0 || this.W1 != A0()) {
                    this.S1 = false;
                }
            }
            if (!this.S1) {
                this.S1 = true;
                qzc b2 = C3() ? gj7.w1(this.K1).b2(Long.valueOf(this.k.from_id.user_id)) : null;
                TextPaint textPaint2 = s1(this.k) instanceof TLRPC.TL_messageMediaGame ? aje.r2 : aje.i2;
                int[] iArr = i() ? new int[1] : null;
                CharSequence m = nz3.m(this.v, textPaint2.getFontMetricsInt(), false, iArr, 0);
                this.v = m;
                Spannable O5 = O5(m, textPaint2.getFontMetricsInt());
                this.v = O5;
                if (iArr != null && iArr[0] > 1) {
                    R5(O5, iArr);
                }
                I(iArr);
                H();
                a6();
                o0(b2);
                if (this.z != null) {
                    this.z = null;
                    l0();
                }
                return true;
            }
        }
        return false;
    }

    public final boolean J3() {
        return this.D == 28;
    }

    public final boolean J4() {
        return this.l != null;
    }

    public final void K() {
        L(true);
    }

    public final boolean K2() {
        int i;
        if (h1() == 0) {
            return false;
        }
        ArrayList arrayList = this.p0;
        return !(arrayList == null || arrayList.isEmpty()) || (i = this.D) == 3 || i == 1 || V3() || h3();
    }

    public final boolean K3() {
        return B4() && !gj7.w1(this.K1).n5();
    }

    public final boolean K4() {
        TLRPC.Message message = this.k;
        return message != null && (message.media instanceof TLRPC.TL_messageMediaStory);
    }

    public final void L(boolean z) {
        int i;
        bcf bcfVar;
        File P;
        this.y0 = false;
        this.z0 = false;
        int i2 = this.D;
        int i3 = this.K1;
        if (i2 == 20) {
            gfc gfcVar = (gfc) this.k.media.extended_media.get(0);
            if (gfcVar.thumb != null) {
                og4.I(i3);
                File M = og4.M(gfcVar.thumb, null, z, true);
                if (!this.z0) {
                    this.z0 = bh4.e(M) || (gfcVar.thumb instanceof TLRPC.TL_photoStrippedSize);
                }
            }
        } else if (i2 == 1 && og4.y(this.p0, nm.b1(true), false, null, false) != null) {
            og4.I(i3);
            File P2 = og4.P(this.k, false, z);
            if (B5()) {
                this.z0 = bh4.e(new File(P2.getAbsolutePath() + ".enc"));
            }
            if (!this.z0) {
                this.z0 = bh4.e(P2);
            }
        }
        if ((!this.z0 && this.D == 8) || (i = this.D) == 3 || i == 9 || i == 2 || i == 14 || i == 5) {
            String str = this.k.attachPath;
            if (str != null && str.length() > 0) {
                this.y0 = bh4.e(new File(this.k.attachPath));
            }
            if (!this.y0) {
                if (this.D == 3 && B5() && Q3() && L0() != null) {
                    og4.I(i3);
                    P = og4.M(L0(), null, true, z);
                } else {
                    og4.I(i3);
                    P = og4.P(this.k, false, z);
                }
                if ((this.D == 3 && B5()) || f5() || s4()) {
                    this.z0 = bh4.e(new File(P.getAbsolutePath() + ".enc"));
                }
                if (!this.z0) {
                    this.z0 = bh4.e(P);
                }
            }
        }
        if (!this.z0) {
            TLRPC.Document L0 = L0();
            if (L0 == null) {
                int i4 = this.D;
                if (i4 == 0) {
                    TLRPC.PhotoSize y = og4.y(this.p0, nm.b1(false), false, null, false);
                    if (y == null) {
                        return;
                    }
                    og4.I(i3);
                    this.z0 = bh4.e(og4.M(y, null, true, z));
                } else if (i4 == 11) {
                    TLRPC.Photo photo = this.k.action.photo;
                    if (photo == null || photo.video_sizes.isEmpty()) {
                        return;
                    }
                    og4.I(i3);
                    this.z0 = bh4.e(og4.M(photo.video_sizes.get(0), null, true, z));
                }
            } else if ((s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && s1(this.k).webpage != null && "telegram_background".equals(s1(this.k).webpage.type)) {
                og4.I(i3);
                this.z0 = bh4.e(og4.M(L0, null, true, z));
            } else {
                og4.I(i3);
                this.z0 = bh4.e(og4.M(L0, null, false, z));
            }
        }
        t6(z);
        if (this.z0 || !Boolean.TRUE.equals(this.l3) || (bcfVar = this.o3) == null) {
            return;
        }
        this.z0 = bcfVar.b();
    }

    public final TLRPC.Document L0() {
        TLRPC.Document document = this.n;
        return document != null ? document : J0(this.k);
    }

    public float L1() {
        return 0.0f;
    }

    public final boolean L2() {
        int i;
        if (h1() == 0) {
            return false;
        }
        ArrayList arrayList = this.p0;
        return !(arrayList == null || arrayList.isEmpty()) || (i = this.D) == 3 || i == 1 || i == 14 || i == 9;
    }

    public final boolean L3() {
        hfc hfcVar = this.k.fwd_from;
        return hfcVar != null && hfcVar.imported;
    }

    public final boolean L4() {
        return this.D == 24 && !t3();
    }

    public final boolean L5() {
        if (!f5() && I0() != null && uu9.i.contains(I0().mime_type) && I0().size < (gj7.w1(this.K1).r4.h1.f() << 1)) {
            for (int i = 0; i < I0().attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = I0().attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration < 5.0d) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String M0() {
        return og4.D(L0());
    }

    public final boolean M2() {
        xa7 xa7Var;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.Message message = this.k;
        if ((message == null || (messageReplyHeader = message.reply_to) == null || !messageReplyHeader.forum_topic || messageReplyHeader.reply_to_msg_id != messageReplyHeader.reply_to_top_id) && (xa7Var = this.C) != null) {
            TLRPC.Message message2 = xa7Var.k;
            if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
                ibc ibcVar = message2.action;
                if (!(ibcVar instanceof ycc) && !(ibcVar instanceof yec)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean M3() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaInvoice;
    }

    public final boolean M4() {
        if (this.g) {
            return true;
        }
        Boolean bool = this.h;
        if (bool != null) {
            return bool.booleanValue();
        }
        cic cicVar = this.k.peer_id;
        if (cicVar != null) {
            long j = cicVar.channel_id;
            if (j != 0) {
                tub x0 = x0(null, null, j);
                if (x0 == null) {
                    return false;
                }
                boolean z = x0.megagroup;
                this.h = Boolean.valueOf(z);
                return z;
            }
        }
        this.h = Boolean.FALSE;
        return false;
    }

    public final boolean N2() {
        return O2(true);
    }

    public final boolean N3() {
        j2d j2dVar = (this.G0 || this.O2 || !(s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) || !(s1(this.k).webpage instanceof k2d)) ? null : s1(this.k).webpage;
        String str = j2dVar != null ? j2dVar.type : null;
        if (j2dVar != null && TextUtils.isEmpty(j2dVar.description) && TextUtils.isEmpty(j2dVar.title)) {
            return false;
        }
        return "app".equals(str) || "profile".equals(str) || "article".equals(str) || "telegram_bot".equals(str) || "telegram_botinvite".equals(str) || "telegram_user".equals(str) || "telegram_channel".equals(str) || "telegram_megagroup".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str);
    }

    public final void O(xa7 xa7Var) {
        ArrayList arrayList;
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.ReactionCount> arrayList2;
        qfc qfcVar;
        this.m1 = xa7Var.m1;
        TLRPC.Message message = this.k;
        message.premiumEffectWasPlayed = xa7Var.k.premiumEffectWasPlayed;
        this.R = xa7Var.R;
        this.Y1 = xa7Var.Y1;
        qfc qfcVar2 = message.reactions;
        int i = 0;
        if (qfcVar2 != null && (arrayList2 = qfcVar2.results) != null && !arrayList2.isEmpty() && (qfcVar = xa7Var.k.reactions) != null && qfcVar.results != null) {
            for (int i2 = 0; i2 < this.k.reactions.results.size(); i2++) {
                TLRPC.ReactionCount reactionCount = this.k.reactions.results.get(i2);
                for (int i3 = 0; i3 < xa7Var.k.reactions.results.size(); i3++) {
                    TLRPC.ReactionCount reactionCount2 = xa7Var.k.reactions.results.get(i3);
                    if (jd9.g(reactionCount.reaction, reactionCount2.reaction)) {
                        reactionCount.lastDrawnPosition = reactionCount2.lastDrawnPosition;
                    }
                }
            }
        }
        boolean z = xa7Var.N0;
        this.N0 = z;
        TLRPC.Message message2 = this.k;
        TLRPC.Message message3 = xa7Var.k;
        message2.replyStory = message3.replyStory;
        TLRPC.MessageMedia messageMedia2 = message2.media;
        if (messageMedia2 != null && (messageMedia = message3.media) != null) {
            messageMedia2.storyItem = messageMedia.storyItem;
        }
        if (!z || (arrayList = this.C2) == null) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ta7) obj).y.clear();
        }
    }

    public final boolean O2(boolean z) {
        TLRPC.MessageMedia messageMedia;
        ArrayList X;
        if (this.l3 == null) {
            try {
                TLRPC.Message message = this.k;
                if (message == null || (messageMedia = message.media) == null || messageMedia.document == null || messageMedia.alt_documents.isEmpty()) {
                    this.l3 = Boolean.FALSE;
                    return false;
                }
                int i = this.K1;
                TLRPC.Message message2 = this.k;
                TLRPC.MessageMedia messageMedia2 = message2 != null ? message2.media : null;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                    X = ccf.X(i, messageMedia2.document, messageMedia2.alt_documents, 0, z);
                } else {
                    int i2 = ccf.s0;
                    X = new ArrayList();
                }
                this.m3 = X;
                this.l3 = Boolean.valueOf(X.size() > 1);
                this.o3 = ccf.a0(this.m3);
                this.p3 = ccf.b0(this.m3);
                this.q3 = ccf.O(this.m3);
            } catch (Exception e) {
                tg4.g(e, true);
                this.l3 = Boolean.FALSE;
            }
        }
        return this.l3.booleanValue();
    }

    public final boolean O3(long j) {
        vfc vfcVar = this.k.replies;
        if (vfcVar != null) {
            return j == 0 || vfcVar.channel_id == j;
        }
        return false;
    }

    public final Spannable O5(CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt) {
        return P5(charSequence, S0(), fontMetricsInt, false);
    }

    public final void P(int i, dsb dsbVar, ArrayList arrayList, HashMap hashMap, boolean z) {
        String str = this.W;
        if (((ArrayList) hashMap.get(str)) == null) {
            hashMap.put(str, new ArrayList());
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = ki6.u(dsbVar.date, false);
            tL_message.id = 0;
            tL_message.date = dsbVar.date;
            xa7 xa7Var = new xa7(i, tL_message, false, false);
            xa7Var.D = 10;
            xa7Var.U = ub2.b;
            xa7Var.l0 = true;
            if (z) {
                arrayList.add(0, xa7Var);
            } else {
                arrayList.add(xa7Var);
            }
        }
    }

    public final double P0() {
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        double d = this.k0;
        if (d > 0.0d) {
            return d;
        }
        TLRPC.Document L0 = L0();
        if (L0 == null && this.D == 23 && (storyItem = s1(this.k).storyItem) != null && (messageMedia = storyItem.media) != null) {
            L0 = messageMedia.document;
        }
        if (L0 == null) {
            return 0.0d;
        }
        int i = this.j0;
        if (i > 0) {
            return i;
        }
        for (int i2 = 0; i2 < L0.attributes.size(); i2++) {
            TLRPC.DocumentAttribute documentAttribute = L0.attributes.get(i2);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                double d2 = documentAttribute.duration;
                this.k0 = d2;
                return d2;
            }
            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                double d3 = documentAttribute.duration;
                this.k0 = d3;
                return d3;
            }
        }
        return this.j0;
    }

    public final kfc P1() {
        ArrayList<kfc> arrayList;
        qfc qfcVar = this.k.reactions;
        if (qfcVar == null || (arrayList = qfcVar.recent_reactions) == null || arrayList.isEmpty()) {
            return null;
        }
        return this.k.reactions.recent_reactions.get(0);
    }

    public final boolean P2() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (s1 instanceof TLRPC.TL_messageMediaPoll) {
            return h5((TLRPC.TL_messageMediaPoll) s1);
        }
        return false;
    }

    public final boolean P3() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaGeoLive;
    }

    public final boolean P4() {
        return this.D == 17 && (s1(this.k) instanceof TLRPC.TL_messageMediaToDo);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006c, code lost:
    
        if (X4(r6.document) != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0078, code lost:
    
        if ((((gfc) r6).flags & 4) != 0) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q(boolean z) {
        boolean z2;
        String str;
        TLRPC.Message message;
        String str2;
        String str3;
        int i;
        String str4;
        String str5;
        int parseInt;
        TLRPC.MessageMedia f;
        daf dafVar = this.r0;
        boolean z4 = dafVar != null && dafVar.P;
        TLRPC.Message message2 = this.k;
        if (message2.message == null) {
            return;
        }
        if ((message2.id >= 0 && !l3()) || this.k.params == null) {
            return;
        }
        TLRPC.MessageMedia r1 = r1(this);
        if (!z && !Y4(this.k) && !Y3() && !t4() && !Z4()) {
            if ((r1 instanceof TLRPC.TL_messageMediaPaidMedia) && r1.extended_media.size() == 1) {
                efc efcVar = r1.extended_media.get(0);
                if (efcVar instanceof ffc) {
                    TLRPC.MessageMedia messageMedia = ((ffc) efcVar).media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    }
                } else if (efcVar instanceof gfc) {
                }
                if (!z2 && (r1 instanceof TLRPC.TL_messageMediaPoll)) {
                    str5 = this.k.params.get("pollMediaIndex");
                    if (str5 != null) {
                        try {
                            parseInt = Integer.parseInt(str5);
                        } catch (Throwable unused) {
                        }
                        f = up8.f((TLRPC.TL_messageMediaPoll) r1, parseInt);
                        if (f != null && X4(f.document)) {
                            z2 = true;
                        }
                    }
                    parseInt = -1;
                    f = up8.f((TLRPC.TL_messageMediaPoll) r1, parseInt);
                    if (f != null) {
                        z2 = true;
                    }
                }
                str = this.k.params.get("ve");
                if (str != null && z2) {
                    daf dafVar2 = new daf();
                    this.r0 = dafVar2;
                    if (str.length() >= 6) {
                        try {
                            String[] split = str.split("_");
                            if (split.length >= 12) {
                                dafVar2.a = Long.parseLong(split[1]);
                                dafVar2.b = Long.parseLong(split[2]);
                                dafVar2.g = Integer.parseInt(split[3]);
                                dafVar2.h = Integer.parseInt(split[4]);
                                dafVar2.i = Integer.parseInt(split[5]);
                                dafVar2.m = Integer.parseInt(split[6]);
                                dafVar2.k = Integer.parseInt(split[7]);
                                dafVar2.l = Integer.parseInt(split[8]);
                                dafVar2.w = Long.parseLong(split[9]);
                                dafVar2.n = Integer.parseInt(split[10]);
                                dafVar2.p = Long.parseLong(split[11]);
                                dafVar2.u = dafVar2.m == -1;
                                if (split[12].startsWith("-")) {
                                    String substring = split[12].substring(1);
                                    if (substring.length() > 0) {
                                        SerializedData serializedData = new SerializedData(Utilities.w(substring));
                                        int readInt32 = serializedData.readInt32(false);
                                        if (readInt32 >= 3) {
                                            str3 = "_";
                                            dafVar2.c = serializedData.readInt64(false);
                                            dafVar2.j = serializedData.readInt32(false);
                                        } else {
                                            str3 = "_";
                                        }
                                        if (serializedData.readByte(false) != 0) {
                                            wu6 wu6Var = new wu6();
                                            dafVar2.B = wu6Var;
                                            wu6Var.a = serializedData.readFloat(false);
                                            if (readInt32 >= 5) {
                                                dafVar2.B.b = serializedData.readFloat(false);
                                            }
                                            dafVar2.B.c = serializedData.readFloat(false);
                                            dafVar2.B.d = serializedData.readFloat(false);
                                            dafVar2.B.e = serializedData.readFloat(false);
                                            dafVar2.B.f = serializedData.readFloat(false);
                                            dafVar2.B.g = serializedData.readFloat(false);
                                            dafVar2.B.h = serializedData.readInt32(false);
                                            dafVar2.B.i = serializedData.readInt32(false);
                                            dafVar2.B.j = serializedData.readFloat(false);
                                            dafVar2.B.k = serializedData.readFloat(false);
                                            dafVar2.B.l = serializedData.readFloat(false);
                                            dafVar2.B.m = serializedData.readFloat(false);
                                            dafVar2.B.n = serializedData.readInt32(false);
                                            dafVar2.B.o = serializedData.readFloat(false);
                                            dafVar2.B.q = serializedData.readFloat(false);
                                            dafVar2.B.r = new PointF(serializedData.readFloat(false), serializedData.readFloat(false));
                                            dafVar2.B.s = serializedData.readFloat(false);
                                            dafVar2.B.t = serializedData.readFloat(false);
                                            int i2 = 0;
                                            while (i2 < 4) {
                                                wu6 wu6Var2 = dafVar2.B;
                                                gh8 gh8Var = i2 == 0 ? (gh8) wu6Var2.p.b : i2 == 1 ? (gh8) wu6Var2.p.c : i2 == 2 ? (gh8) wu6Var2.p.d : (gh8) wu6Var2.p.e;
                                                gh8Var.a = serializedData.readFloat(false);
                                                gh8Var.b = serializedData.readFloat(false);
                                                gh8Var.c = serializedData.readFloat(false);
                                                gh8Var.d = serializedData.readFloat(false);
                                                gh8Var.e = serializedData.readFloat(false);
                                                i2++;
                                            }
                                        }
                                        if (serializedData.readByte(false) != 0) {
                                            dafVar2.C = new String(serializedData.readByteArray(false));
                                        }
                                        if (serializedData.readByte(false) != 0) {
                                            int readInt322 = serializedData.readInt32(false);
                                            dafVar2.H = new ArrayList(readInt322);
                                            for (int i3 = 0; i3 < readInt322; i3++) {
                                                dafVar2.H.add(new baf(serializedData, false, false));
                                            }
                                            dafVar2.J = serializedData.readByte(false) == 1;
                                        }
                                        if (readInt32 >= 2 && serializedData.readByte(false) != 0) {
                                            nu6 nu6Var = new nu6();
                                            dafVar2.I = nu6Var;
                                            nu6Var.a = serializedData.readFloat(false);
                                            dafVar2.I.b = serializedData.readFloat(false);
                                            dafVar2.I.e = serializedData.readFloat(false);
                                            dafVar2.I.f = serializedData.readFloat(false);
                                            dafVar2.I.c = serializedData.readFloat(false);
                                            dafVar2.I.d = serializedData.readFloat(false);
                                            dafVar2.I.i = serializedData.readInt32(false);
                                            dafVar2.I.j = serializedData.readInt32(false);
                                            dafVar2.I.k = serializedData.readInt32(false);
                                            if (readInt32 >= 4) {
                                                dafVar2.I.l = serializedData.readBool(false);
                                            }
                                        }
                                        if (readInt32 >= 6) {
                                            serializedData.readInt32(false);
                                        }
                                        if (readInt32 >= 7) {
                                            dafVar2.K = serializedData.readBool(false);
                                            dafVar2.a0 = serializedData.readBool(false);
                                        }
                                        if (readInt32 >= 8 && serializedData.readByte(false) != 0) {
                                            dafVar2.D = new String(serializedData.readByteArray(false));
                                        }
                                        if (readInt32 >= 9) {
                                            dafVar2.v = serializedData.readFloat(false);
                                        }
                                        if (readInt32 >= 10) {
                                            dafVar2.O = serializedData.readBool(false);
                                        }
                                        if (readInt32 >= 11 && serializedData.readInt32(false) == -559038737) {
                                            dafVar2.M = new um2(serializedData.readString(false));
                                            dafVar2.N = new ArrayList();
                                            for (int i4 = 0; i4 < dafVar2.M.e.size(); i4++) {
                                                caf cafVar = new caf();
                                                cafVar.r = (tm2) dafVar2.M.e.get(i4);
                                                cafVar.readParams(serializedData, false);
                                                dafVar2.N.add(cafVar);
                                            }
                                        }
                                        serializedData.cleanup();
                                    } else {
                                        str3 = "_";
                                    }
                                    i = 13;
                                } else {
                                    str3 = "_";
                                    i = 12;
                                }
                                while (i < split.length) {
                                    if (dafVar2.o == null) {
                                        dafVar2.o = split[i];
                                        str4 = str3;
                                    } else {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(dafVar2.o);
                                        str4 = str3;
                                        sb.append(str4);
                                        sb.append(split[i]);
                                        dafVar2.o = sb.toString();
                                    }
                                    i++;
                                    str3 = str4;
                                }
                            }
                            this.r0.s = t4();
                            this.r0.P = z4;
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                    }
                    this.r0 = null;
                }
                message = this.k;
                if (message.send_state != 3 || (str2 = message.params.get("prevMedia")) == null) {
                    return;
                }
                SerializedData serializedData2 = new SerializedData(Base64.decode(str2, 0));
                this.D1 = TLRPC.MessageMedia.TLdeserialize(serializedData2, serializedData2.readInt32(false), false);
                this.C1 = serializedData2.readString(false);
                this.G1 = serializedData2.readString(false);
                int readInt323 = serializedData2.readInt32(false);
                this.F1 = new ArrayList(readInt323);
                for (int i5 = 0; i5 < readInt323; i5++) {
                    this.F1.add(TLRPC.MessageEntity.TLdeserialize(serializedData2, serializedData2.readInt32(false), false));
                }
                serializedData2.cleanup();
                return;
            }
            z2 = false;
            if (!z2) {
                str5 = this.k.params.get("pollMediaIndex");
                if (str5 != null) {
                }
                parseInt = -1;
                f = up8.f((TLRPC.TL_messageMediaPoll) r1, parseInt);
                if (f != null) {
                }
            }
            str = this.k.params.get("ve");
            if (str != null) {
                daf dafVar22 = new daf();
                this.r0 = dafVar22;
                if (str.length() >= 6) {
                }
                this.r0 = null;
            }
            message = this.k;
            if (message.send_state != 3) {
                return;
            } else {
                return;
            }
        }
        z2 = true;
        if (!z2) {
        }
        str = this.k.params.get("ve");
        if (str != null) {
        }
        message = this.k;
        if (message.send_state != 3) {
        }
    }

    public final cqb Q0() {
        TLRPC.Message message = this.k;
        if (message == null || (message.flags2 & 4) == 0) {
            return null;
        }
        return gj7.w1(this.K1).b1(this.k.effect);
    }

    public final int Q1() {
        TLRPC.Message message = this.k;
        int i = message.realId;
        return i != 0 ? i : message.id;
    }

    public final boolean Q2() {
        return R2() && S2(I0());
    }

    public final boolean Q3() {
        TLRPC.MessageMedia r1 = r1(this);
        return r1 != null && r1.live_photo;
    }

    public final void R() {
        if (this.p0 != null) {
            if ((fna.o() == 2 || A2()) && this.I1 == null) {
                try {
                    String str = t4() ? "br" : "b";
                    int size = this.p0.size();
                    for (int i = 0; i < size; i++) {
                        TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.p0.get(i);
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            this.I1 = new BitmapDrawable(a.b.getResources(), xt5.B(str, photoSize.bytes));
                            return;
                        }
                    }
                } catch (Throwable th) {
                    tg4.g(th, true);
                }
            }
        }
    }

    public final long R0() {
        TLRPC.Message message = this.k;
        if (message == null || (message.flags2 & 4) == 0) {
            return 0L;
        }
        return message.effect;
    }

    public final int R1() {
        vfc vfcVar = this.k.replies;
        if (vfcVar != null) {
            return vfcVar.replies;
        }
        return 0;
    }

    public final boolean R2() {
        return (this.n == null && this.o == null) ? false : true;
    }

    public final boolean R4() {
        return C() && !this.k.voiceTranscriptionExpanded;
    }

    public final void R5(Spannable spannable, int[] iArr) {
        boolean z;
        CharSequence charSequence;
        if (vs8.B(spannable)) {
            kz3[] kz3VarArr = (kz3[]) spannable.getSpans(0, spannable.length(), kz3.class);
            nn[] nnVarArr = (nn[]) spannable.getSpans(0, spannable.length(), nn.class);
            if (kz3VarArr != null) {
                if ((iArr[0] - kz3VarArr.length) - (nnVarArr == null ? 0 : nnVarArr.length) <= 0) {
                    for (int i = 0; i < kz3VarArr.length; i++) {
                        String str = kz3VarArr[i].d;
                        if (nz3.b(str)) {
                            z = true;
                            charSequence = str.subSequence(0, str.length() - 2);
                        } else {
                            z = false;
                            charSequence = str;
                        }
                        TLRPC.Document W = sy6.e0(this.K1).W(charSequence);
                        if (W != null) {
                            int spanStart = spannable.getSpanStart(kz3VarArr[i]);
                            int spanEnd = spannable.getSpanEnd(kz3VarArr[i]);
                            spannable.removeSpan(kz3VarArr[i]);
                            nn nnVar = new nn(W, kz3VarArr[i].a);
                            nnVar.standard = true;
                            nnVar.invert = z;
                            spannable.setSpan(nnVar, spanStart, spanEnd, 33);
                        }
                    }
                }
            }
        }
    }

    public final ArrayList S0() {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message = this.k;
        if (message == null) {
            return null;
        }
        boolean z = this.N2;
        boolean z2 = this.M2;
        if (z) {
            if (z2 && (tL_textWithEntities = message.translatedSummaryText) != null) {
                return tL_textWithEntities.entities;
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = message.summaryText;
            if (tL_textWithEntities2 != null) {
                return tL_textWithEntities2.entities;
            }
            return null;
        }
        if (!z2) {
            return message.entities;
        }
        if (message.voiceTranscriptionOpen) {
            TLRPC.TL_textWithEntities tL_textWithEntities3 = message.translatedVoiceTranscription;
            if (tL_textWithEntities3 != null) {
                return tL_textWithEntities3.entities;
            }
            return null;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities4 = message.translatedText;
        if (tL_textWithEntities4 != null) {
            return tL_textWithEntities4.entities;
        }
        return null;
    }

    public final int S1() {
        TLRPC.MessageReplyHeader messageReplyHeader = this.k.reply_to;
        if (messageReplyHeader != null) {
            return messageReplyHeader.reply_to_msg_id;
        }
        return 0;
    }

    public final boolean S3() {
        return T3(this.k, true);
    }

    public final boolean S4() {
        TLRPC.Message message = this.k;
        return message != null && message.unread;
    }

    public final int T0() {
        if (p3(this.k)) {
            return T(this.k.id);
        }
        return 0;
    }

    public final CharSequence T1() {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence I5;
        TLRPC.Message message = this.k;
        if (message == null) {
            return "";
        }
        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
        int i = this.K1;
        if (messageReplyHeader == null) {
            boolean y = fj3.y(E0(message));
            TLRPC.Message message2 = this.k;
            if (y) {
                I5 = H5(i, E0(message2));
                charSequence2 = I5;
                charSequence = null;
            } else {
                charSequence = H5(i, E0(message2));
                charSequence2 = null;
            }
        } else {
            if (messageReplyHeader.reply_from != null) {
                cic cicVar = messageReplyHeader.reply_to_peer_id;
                boolean z = cicVar == null || fj3.n(cicVar) != E0(this.k);
                hfc hfcVar = this.k.reply_to.reply_from;
                cic cicVar2 = hfcVar.from_id;
                if (cicVar2 == null) {
                    cic cicVar3 = hfcVar.saved_from_peer;
                    if (cicVar3 != null) {
                        if (cicVar3 instanceof tic) {
                            charSequence = I5(i, cicVar3, z);
                        } else {
                            I5 = I5(i, cicVar3, z);
                            charSequence2 = I5;
                            charSequence = null;
                        }
                    } else if (!TextUtils.isEmpty(hfcVar.from_name)) {
                        charSequence = z ? new SpannableStringBuilder(w6()).append((CharSequence) " ").append((CharSequence) this.k.reply_to.reply_from.from_name) : new SpannableStringBuilder(this.k.reply_to.reply_from.from_name);
                    }
                    charSequence2 = null;
                } else if (cicVar2 instanceof tic) {
                    charSequence = I5(i, cicVar2, z);
                    charSequence2 = null;
                } else {
                    I5 = I5(i, cicVar2, z);
                    charSequence2 = I5;
                    charSequence = null;
                }
            }
            charSequence = null;
            charSequence2 = null;
        }
        cic cicVar4 = this.k.reply_to.reply_to_peer_id;
        if (cicVar4 != null && fj3.n(cicVar4) != E0(this.k)) {
            cic cicVar5 = this.k.reply_to.reply_to_peer_id;
            boolean z2 = cicVar5 instanceof tic;
            if (z2) {
                charSequence = I5(i, cicVar5, true);
            } else {
                charSequence2 = I5(i, cicVar5, !z2);
            }
        }
        xa7 xa7Var = this.C;
        if (xa7Var != null) {
            if (fj3.y(xa7Var.Z1())) {
                if (charSequence2 == null) {
                    charSequence2 = H5(i, this.C.Z1());
                }
            } else if (charSequence == null) {
                charSequence = H5(i, this.C.Z1());
            }
        }
        return charSequence2 != null ? charSequence != null ? new SpannableStringBuilder(charSequence).append((CharSequence) " ").append(charSequence2) : charSequence2 : charSequence != null ? charSequence : ki6.M0(2131748418, null);
    }

    public final boolean T2() {
        return this.D == 19;
    }

    public final boolean T4() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaUnsupported;
    }

    public final CharSequence T5(String str, ArrayList arrayList, AbstractMap abstractMap, xo6 xo6Var) {
        if (TextUtils.indexOf(str, "un2") < 0) {
            return str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        for (int i = 0; i < arrayList.size(); i++) {
            qzc qzcVar = abstractMap != null ? (qzc) abstractMap.get(arrayList.get(i)) : xo6Var != null ? (qzc) xo6Var.f(((Long) arrayList.get(i)).longValue()) : null;
            if (qzcVar == null) {
                qzcVar = gj7.w1(this.K1).b2((Long) arrayList.get(i));
            }
            if (qzcVar != null) {
                String r = n6f.r(qzcVar);
                int length = spannableStringBuilder.length();
                if (spannableStringBuilder.length() != 0) {
                    spannableStringBuilder.append((CharSequence) ", ");
                }
                spannableStringBuilder.append((CharSequence) r);
                spannableStringBuilder.setSpan(new i3f(String.valueOf(qzcVar.id)), length, r.length() + length, 33);
            }
        }
        return TextUtils.replace(str, new String[]{"un2"}, new CharSequence[]{spannableStringBuilder});
    }

    public final boolean U(xa7 xa7Var) {
        return xa7Var != null && j1() == xa7Var.j1() && E0(this.k) == E0(xa7Var.k);
    }

    public final String U0() {
        String W0 = W0();
        int lastIndexOf = W0.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? W0.substring(lastIndexOf + 1) : null;
        if (substring == null || substring.length() == 0) {
            substring = I0().mime_type;
        }
        if (substring == null) {
            substring = "";
        }
        return substring.toUpperCase();
    }

    public final int U1(boolean z) {
        TLRPC.MessageReplyHeader messageReplyHeader = this.k.reply_to;
        if (messageReplyHeader == null) {
            return 0;
        }
        if (z && (messageReplyHeader.flags & 2) > 0 && messageReplyHeader.reply_to_top_id == 0) {
            return 1;
        }
        return messageReplyHeader.reply_to_top_id;
    }

    public final boolean U2() {
        int i = this.D;
        if (i != 1000) {
            return i == 15;
        }
        boolean B = fj3.B(E0(this.k));
        if (B && this.k.stickerVerified != 1) {
            return false;
        }
        if (this.o == null || this.n != null) {
            return V2(L0(), (this.n == null && B && !a4()) ? false : true);
        }
        return true;
    }

    public final boolean U3() {
        TLRPC.Message message = this.k;
        return message == null || s1(message) == null || (s1(message) instanceof TLRPC.TL_messageMediaEmpty);
    }

    public final boolean U4() {
        return Y4(this.k);
    }

    public final void U5() {
        this.b0 = 0.0f;
        this.i0 = 0;
        this.g0 = 0.0f;
    }

    public final g0c V0() {
        g0c g0cVar;
        ic4 b = ic4.b(this.K1);
        LongSparseArray longSparseArray = b.c;
        LongSparseArray longSparseArray2 = b.b;
        TLRPC.Message message = this.k;
        if (message == null || (g0cVar = message.factcheck) == null) {
            return null;
        }
        if (!g0cVar.need_check) {
            if (longSparseArray2.get(g0cVar.hash) == null) {
                g0c g0cVar2 = this.k.factcheck;
                longSparseArray2.put(g0cVar2.hash, g0cVar2);
                g0c g0cVar3 = this.k.factcheck;
                int i = b.a;
                if (g0cVar3 != null) {
                    xl7 b0 = xl7.b0(i);
                    b0.a.b(new b04(b0, g0cVar3, (byte) 14));
                    if (!b.f) {
                        b.f = true;
                        xl7 b02 = xl7.b0(i);
                        b02.a.b(new lj7(b02, (byte) 9));
                    }
                }
            }
            return this.k.factcheck;
        }
        long E0 = E0(message);
        int j1 = j1();
        long j = this.k.factcheck.hash;
        hc4 hc4Var = new hc4(E0, j1, j);
        if (j1 < 0) {
            return null;
        }
        g0c g0cVar4 = (g0c) longSparseArray2.get(j);
        if (g0cVar4 != null) {
            this.k.factcheck = g0cVar4;
            return g0cVar4;
        }
        if (b.d.contains(hc4Var)) {
            return this.k.factcheck;
        }
        HashMap hashMap = (HashMap) longSparseArray.get(E0);
        if (hashMap == null) {
            hashMap = new HashMap();
            longSparseArray.put(E0, hashMap);
        }
        if (!hashMap.containsKey(hc4Var)) {
            hashMap.put(hc4Var, new sh7(b, hc4Var, this, (byte) 18));
            wy3 wy3Var = b.e;
            nm.r(wy3Var);
            nm.i3(wy3Var, 80L);
        }
        return this.k.factcheck;
    }

    public final boolean V3() {
        return (!X3(this.k) || Y4(this.k) || t4()) ? false : true;
    }

    public final boolean V4() {
        TLRPC.Photo photo;
        ibc ibcVar = this.k.action;
        return (ibcVar == null || (photo = ibcVar.photo) == null || photo.video_sizes.isEmpty()) ? false : true;
    }

    public final String W0() {
        return I0() != null ? og4.t(null, I0()) : X0(this.k);
    }

    public final xx9 W1(int i) {
        h1d o2 = o2();
        if (o2 == null) {
            return null;
        }
        if (i <= 0) {
            i = 30;
        }
        if (this.h3 != o2 || this.i3 != i) {
            this.h3 = o2;
            this.i3 = i;
            TLRPC.TL_documentAttributeVideo V1 = V1(I0());
            this.g3 = V1 != null ? xx9.c(o2, V1.w, V1.h, i) : null;
        }
        return this.g3;
    }

    public final boolean W4() {
        ibc ibcVar = this.k.action;
        if ((ibcVar instanceof odc) && ibcVar.video) {
            return true;
        }
        return (ibcVar instanceof gcc) && ibcVar.video;
    }

    public final boolean W5(id9 id9Var, boolean z) {
        cic ticVar;
        cic ticVar2;
        int i;
        qfc qfcVar;
        TLRPC.Message message = this.k;
        qfc qfcVar2 = message.reactions;
        int i2 = this.K1;
        if (qfcVar2 == null) {
            message.reactions = new rfc();
            TLRPC.Message message2 = this.k;
            message2.reactions.reactions_as_tags = E0(message2) == b6f.h(i2).e();
            this.k.reactions.can_see_list = B3() || C3();
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.ReactionCount reactionCount = null;
        int i3 = 0;
        for (int i4 = 0; i4 < this.k.reactions.results.size(); i4++) {
            TLRPC.ReactionCount reactionCount2 = this.k.reactions.results.get(i4);
            if (reactionCount2.chosen && !(reactionCount2.reaction instanceof TLRPC.TL_reactionPaid)) {
                arrayList.add(reactionCount2);
                int i5 = reactionCount2.chosen_order;
                if (i5 > i3) {
                    i3 = i5;
                }
            }
            TLRPC.Reaction reaction = this.k.reactions.results.get(i4).reaction;
            if (reaction instanceof TLRPC.TL_reactionEmoji) {
                String str = id9Var.f;
                if (str != null) {
                    if (((TLRPC.TL_reactionEmoji) reaction).emoticon.equals(str)) {
                        reactionCount = this.k.reactions.results.get(i4);
                    }
                }
            }
            if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                long j = id9Var.g;
                if (j != 0 && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == j) {
                    reactionCount = this.k.reactions.results.get(i4);
                }
            }
        }
        if (!arrayList.isEmpty() && arrayList.contains(reactionCount) && z) {
            return true;
        }
        gj7 w1 = gj7.w1(i2);
        boolean p = w1.getUserConfig().p();
        ss ssVar = w1.r4;
        int f = (p ? ssVar.D1 : ssVar.C1).f();
        if (!arrayList.isEmpty() && arrayList.contains(reactionCount)) {
            if (reactionCount != null) {
                reactionCount.chosen = false;
                int i6 = reactionCount.count - 1;
                reactionCount.count = i6;
                if (i6 <= 0) {
                    this.k.reactions.results.remove(reactionCount);
                }
            }
            if (this.k.reactions.can_see_list) {
                int i7 = 0;
                while (i7 < this.k.reactions.recent_reactions.size()) {
                    if (G1(this.k.reactions.recent_reactions.get(i7).peer_id) == b6f.h(i2).e() && ld9.c(this.k.reactions.recent_reactions.get(i7).reaction, id9Var)) {
                        this.k.reactions.recent_reactions.remove(i7);
                        i7--;
                    }
                    i7++;
                }
            }
            this.H = true;
            return false;
        }
        while (!arrayList.isEmpty() && arrayList.size() >= f) {
            int i8 = 0;
            for (int i9 = 1; i9 < arrayList.size(); i9++) {
                if (!(((TLRPC.ReactionCount) arrayList.get(i9)).reaction instanceof TLRPC.TL_reactionPaid) && ((TLRPC.ReactionCount) arrayList.get(i9)).chosen_order < ((TLRPC.ReactionCount) arrayList.get(i8)).chosen_order) {
                    i8 = i9;
                }
            }
            TLRPC.ReactionCount reactionCount3 = (TLRPC.ReactionCount) arrayList.get(i8);
            reactionCount3.chosen = false;
            int i10 = reactionCount3.count - 1;
            reactionCount3.count = i10;
            if (i10 <= 0) {
                this.k.reactions.results.remove(reactionCount3);
            }
            arrayList.remove(reactionCount3);
            if (this.k.reactions.can_see_list) {
                int i11 = 0;
                while (i11 < this.k.reactions.recent_reactions.size()) {
                    if (G1(this.k.reactions.recent_reactions.get(i11).peer_id) == b6f.h(i2).e() && ld9.c(this.k.reactions.recent_reactions.get(i11).reaction, id9Var)) {
                        this.k.reactions.recent_reactions.remove(i11);
                        i11--;
                    }
                    i11++;
                }
            }
        }
        if (reactionCount == null) {
            int Q0 = gj7.w1(i2).Q0(E0(this.k));
            TLRPC.Message message3 = this.k;
            if (message3 == null || (qfcVar = message3.reactions) == null) {
                i = 0;
            } else {
                ArrayList<TLRPC.ReactionCount> arrayList2 = qfcVar.results;
                int size = arrayList2.size();
                i = 0;
                int i12 = 0;
                while (i12 < size) {
                    TLRPC.ReactionCount reactionCount4 = arrayList2.get(i12);
                    i12++;
                    if (!(reactionCount4.reaction instanceof TLRPC.TL_reactionPaid)) {
                        i++;
                    }
                }
            }
            if (i + 1 > Q0) {
                return false;
            }
            reactionCount = new TLRPC.TL_reactionCount();
            reactionCount.reaction = id9Var.g();
            this.k.reactions.results.add(reactionCount);
        }
        reactionCount.chosen = true;
        reactionCount.count++;
        reactionCount.chosen_order = i3 + 1;
        TLRPC.Message message4 = this.k;
        if (message4.reactions.can_see_list || (message4.dialog_id > 0 && f > 1)) {
            lfc lfcVar = new lfc();
            TLRPC.Message message5 = this.k;
            if (!message5.isThreadMessage || message5.fwd_from == null) {
                gj7 w12 = gj7.w1(i2);
                vub P0 = w12.P0(-E0(this.k));
                if (P0 == null || (ticVar = P0.default_send_as) == null) {
                    ticVar = new tic();
                    ticVar.user_id = b6f.h(w12.getAccountInstance().a).n;
                }
                lfcVar.peer_id = ticVar;
            } else {
                gj7 w13 = gj7.w1(i2);
                vub P02 = w13.P0(-d1());
                if (P02 == null || (ticVar2 = P02.default_send_as) == null) {
                    ticVar2 = new tic();
                    ticVar2.user_id = b6f.h(w13.getAccountInstance().a).n;
                }
                lfcVar.peer_id = ticVar2;
            }
            this.k.reactions.recent_reactions.add(0, lfcVar);
            if (id9Var.f != null) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                lfcVar.reaction = tL_reactionEmoji;
                tL_reactionEmoji.emoticon = id9Var.f;
            } else {
                TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = new TLRPC.TL_reactionCustomEmoji();
                lfcVar.reaction = tL_reactionCustomEmoji;
                tL_reactionCustomEmoji.document_id = id9Var.g;
            }
        }
        this.H = true;
        return true;
    }

    public final long X1() {
        return Y1(b6f.h(this.K1).e(), this.k);
    }

    public final boolean X2() {
        int i = this.D;
        return i == 13 || i == 15 || i == 19;
    }

    public final void X5() {
        this.k.unread = false;
    }

    public final boolean Y3() {
        return s1(this.k) != null && Z3(L0());
    }

    public final void Y5(long j) {
        qfc qfcVar;
        ArrayList<tfc> arrayList;
        TLRPC.Message message = this.k;
        if (message == null || (qfcVar = message.reactions) == null || (arrayList = qfcVar.top_reactors) == null) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            tfc tfcVar = arrayList.get(i);
            i++;
            tfc tfcVar2 = tfcVar;
            if (tfcVar2 != null && tfcVar2.my) {
                boolean z = j == 2666000;
                tfcVar2.anonymous = z;
                int i2 = tfcVar2.flags;
                if (z) {
                    tfcVar2.flags = i2 & (-9);
                    tfcVar2.peer_id = null;
                } else {
                    tfcVar2.flags = i2 | 8;
                    tfcVar2.peer_id = gj7.w1(this.K1).C1(j);
                }
            }
        }
    }

    public final String Z0() {
        return L0() != null ? og4.t(null, L0()) : X0(this.k);
    }

    public final long Z1() {
        cic cicVar;
        TLRPC.Message message = this.k;
        hfc hfcVar = message.fwd_from;
        if (hfcVar == null || (cicVar = hfcVar.saved_from_peer) == null) {
            cic cicVar2 = message.from_id;
            if (cicVar2 instanceof tic) {
                return cicVar2.user_id;
            }
            if (cicVar2 instanceof pic) {
                return -cicVar2.channel_id;
            }
            if (cicVar2 instanceof ric) {
                return -cicVar2.chat_id;
            }
            if (message.post) {
                return message.peer_id.channel_id;
            }
        } else {
            long j = cicVar.user_id;
            if (j != 0) {
                cic cicVar3 = hfcVar.from_id;
                return cicVar3 instanceof tic ? cicVar3.user_id : j;
            }
            if (cicVar.channel_id != 0) {
                if (w4()) {
                    cic cicVar4 = this.k.fwd_from.from_id;
                    if (cicVar4 instanceof tic) {
                        return cicVar4.user_id;
                    }
                }
                hfc hfcVar2 = this.k.fwd_from;
                cic cicVar5 = hfcVar2.from_id;
                return cicVar5 instanceof pic ? -cicVar5.channel_id : cicVar5 instanceof ric ? -cicVar5.chat_id : -hfcVar2.saved_from_peer.channel_id;
            }
            long j2 = cicVar.chat_id;
            if (j2 != 0) {
                cic cicVar6 = hfcVar.from_id;
                return cicVar6 instanceof tic ? cicVar6.user_id : cicVar6 instanceof pic ? -cicVar6.channel_id : cicVar6 instanceof ric ? -cicVar6.chat_id : -j2;
            }
        }
        return 0L;
    }

    public final boolean Z4() {
        return I0() != null && b5(I0());
    }

    public final void Z5(String str, boolean z) {
        String str2;
        int indexOf;
        if (TextUtils.isEmpty(str)) {
            this.b2 = null;
            this.d2 = null;
            this.c2 = true;
            return;
        }
        ArrayList arrayList = new ArrayList();
        String lowerCase = str.trim().toLowerCase();
        String[] split = lowerCase.split("[^\\p{L}#$]+");
        ArrayList arrayList2 = new ArrayList();
        TLRPC.MessageReplyHeader messageReplyHeader = this.k.reply_to;
        if (messageReplyHeader != null && !TextUtils.isEmpty(messageReplyHeader.quote_text)) {
            String lowerCase2 = this.k.reply_to.quote_text.trim().toLowerCase();
            if (lowerCase2.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
                w2(arrayList, split, true, z);
                return;
            }
            arrayList2.addAll(Arrays.asList(lowerCase2.split("[^\\p{L}#$]+")));
        }
        if (!TextUtils.isEmpty(this.k.message)) {
            String lowerCase3 = this.k.message.trim().toLowerCase();
            if (lowerCase3.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
                w2(arrayList, split, false, z);
                return;
            }
            arrayList2.addAll(Arrays.asList(lowerCase3.split("[^\\p{L}#$]+")));
        }
        if (I0() != null) {
            String lowerCase4 = og4.D(I0()).toLowerCase();
            if (lowerCase4.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
            }
            arrayList2.addAll(Arrays.asList(lowerCase4.split("[^\\p{L}#$]+")));
        }
        if ((s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && (s1(this.k).webpage instanceof k2d)) {
            j2d j2dVar = s1(this.k).webpage;
            String str3 = j2dVar.title;
            if (str3 == null) {
                str3 = j2dVar.site_name;
            }
            if (str3 != null) {
                String lowerCase5 = str3.toLowerCase();
                if (lowerCase5.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                    arrayList.add(lowerCase);
                }
                arrayList2.addAll(Arrays.asList(lowerCase5.split("[^\\p{L}#$]+")));
            }
        }
        String B1 = B1(true);
        if (B1 != null) {
            String lowerCase6 = B1.toLowerCase();
            if (lowerCase6.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
            }
            arrayList2.addAll(Arrays.asList(lowerCase6.split("[^\\p{L}#$]+")));
        }
        for (String str4 : split) {
            if (str4.length() >= 2) {
                for (int i = 0; i < arrayList2.size(); i++) {
                    if (!arrayList.contains(arrayList2.get(i)) && (indexOf = (str2 = (String) arrayList2.get(i)).indexOf(str4.charAt(0))) >= 0) {
                        int max = Math.max(str4.length(), str2.length());
                        if (indexOf != 0) {
                            str2 = str2.substring(indexOf);
                        }
                        int min = Math.min(str4.length(), str2.length());
                        int i2 = 0;
                        for (int i3 = 0; i3 < min && str2.charAt(i3) == str4.charAt(i3); i3++) {
                            i2++;
                        }
                        if (i2 / max >= 0.5d) {
                            arrayList.add((String) arrayList2.get(i));
                        }
                    }
                }
            }
        }
        w2(arrayList, split, false, z);
    }

    public final Long a1() {
        hfc hfcVar;
        cic cicVar;
        TLRPC.Message message = this.k;
        if (message == null || (hfcVar = message.fwd_from) == null || (cicVar = hfcVar.from_id) == null) {
            return null;
        }
        return Long.valueOf(fj3.n(cicVar));
    }

    public final long a2() {
        bcf bcfVar = this.o3;
        if (bcfVar != null) {
            return bcfVar.g.size;
        }
        bcf bcfVar2 = this.p3;
        if (bcfVar2 != null) {
            return bcfVar2.g.size;
        }
        bcf bcfVar3 = this.q3;
        return bcfVar3 != null ? bcfVar3.g.size : u1(s1(this.k));
    }

    public final boolean a3() {
        byte b = this.Y2;
        if (b == 0) {
            qzc b2 = E0(this.k) > 0 ? gj7.w1(this.K1).b2(Long.valueOf(E0(this.k))) : null;
            b = (b2 == null || !b2.bot) ? (byte) 1 : (byte) 2;
            this.Y2 = b;
        }
        return b == 2;
    }

    public boolean a4() {
        return this.k.out;
    }

    public final void a6() {
        int i;
        int i2 = this.D;
        this.D = 1000;
        this.S = (byte) 0;
        boolean D4 = D4();
        int i3 = this.K1;
        if (D4) {
            this.D = 0;
        } else {
            if (this.h1) {
                this.U = ub2.a;
                this.D = 27;
                this.i1 = gj7.w1(i3).d4.getBoolean("c" + E0(this.k) + "_rec", true);
            } else {
                TLRPC.Message message = this.k;
                if (!(message instanceof TLRPC.TL_message) && !(message instanceof TLRPC.TL_messageForwarded_old2)) {
                    dsb dsbVar = this.L1;
                    if (dsbVar != null) {
                        esb esbVar = dsbVar.action;
                        if (esbVar instanceof vsb) {
                            vsb vsbVar = (vsb) esbVar;
                            this.U = ub2.b;
                            s1d s1dVar = vsbVar.new_value;
                            if ((s1dVar instanceof x1d) && s1dVar.id == 0 && s1dVar.settings == null) {
                                this.D = 10;
                            } else {
                                this.D = 22;
                                ArrayList arrayList = new ArrayList();
                                this.p0 = arrayList;
                                TLRPC.Document document = vsbVar.new_value.document;
                                if (document != null) {
                                    arrayList.addAll(document.thumbs);
                                    this.n0 = vsbVar.new_value.document;
                                }
                            }
                        }
                    }
                    if (message instanceof TLRPC.TL_messageService) {
                        ibc ibcVar = message.action;
                        if ((ibcVar instanceof nbc) || (ibcVar instanceof cdc) || (ibcVar instanceof bdc)) {
                            this.U = ub2.b;
                            this.D = 10;
                        } else if (ibcVar instanceof TLRPC.TL_messageActionSetSameChatWallPaper) {
                            this.U = ub2.b;
                            this.D = 10;
                        } else if (ibcVar instanceof ydc) {
                            this.U = ub2.b;
                            this.D = 22;
                            ydc ydcVar = (ydc) ibcVar;
                            ArrayList arrayList2 = new ArrayList();
                            this.p0 = arrayList2;
                            TLRPC.Document document2 = ydcVar.wallpaper.document;
                            if (document2 != null) {
                                arrayList2.addAll(document2.thumbs);
                                this.n0 = ydcVar.wallpaper.document;
                            }
                        } else if (ibcVar instanceof sec) {
                            this.U = ub2.b;
                            this.D = 21;
                            ArrayList arrayList3 = new ArrayList();
                            this.p0 = arrayList3;
                            arrayList3.addAll(this.k.action.photo.sizes);
                            this.n0 = this.k.action.photo;
                        } else if (ibcVar instanceof TLRPC.TL_messageActionLoginUnknownLocation) {
                            this.D = 0;
                        } else {
                            boolean z = ibcVar instanceof mcc;
                            if (z && ((mcc) ibcVar).boost_peer != null) {
                                this.U = ub2.b;
                                this.D = 25;
                            } else if ((ibcVar instanceof ncc) || z) {
                                this.U = ub2.b;
                                this.D = 18;
                            } else if ((ibcVar instanceof occ) || (ibcVar instanceof cec) || (ibcVar instanceof sdc) || (((ibcVar instanceof gec) && ((gec) ibcVar).refunded) || (ibcVar instanceof pcc))) {
                                this.U = ub2.b;
                                this.D = 30;
                            } else if ((ibcVar instanceof ybc) || (ibcVar instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                                this.U = ub2.b;
                                this.D = 11;
                            } else if (ibcVar instanceof TLRPC.TL_messageEncryptedAction) {
                                TLRPC.DecryptedMessageAction decryptedMessageAction = ibcVar.encryptedAction;
                                if ((decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) || (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                                    this.U = ub2.b;
                                    this.D = 10;
                                } else {
                                    this.U = ub2.y;
                                    this.D = -1;
                                }
                            } else if (ibcVar instanceof ycc) {
                                this.U = ub2.y;
                                this.D = -1;
                            } else if ((ibcVar instanceof odc) || (ibcVar instanceof gcc)) {
                                this.D = 16;
                            } else if ((ibcVar instanceof wdc) && (((wdc) ibcVar).theme instanceof wwb)) {
                                this.D = 31;
                                this.U = ub2.b;
                            } else if (l18.o(message)) {
                                this.D = 10;
                                this.U = ub2.b;
                            } else {
                                ibc ibcVar2 = this.k.action;
                                if ((ibcVar2 instanceof eec) || (ibcVar2 instanceof dec)) {
                                    this.D = 33;
                                    this.U = ub2.b;
                                } else if ((ibcVar2 instanceof mbc) && ((mbc) ibcVar2).community_id != 0) {
                                    this.D = 37;
                                    this.U = ub2.b;
                                } else if (ibcVar2 instanceof fec) {
                                    this.D = 34;
                                    this.U = ub2.b;
                                } else if (ibcVar2 instanceof rec) {
                                    this.D = 32;
                                    this.U = ub2.b;
                                } else if (ibcVar2 instanceof ddc) {
                                    this.D = 35;
                                    this.U = ub2.b;
                                } else {
                                    this.U = ub2.b;
                                    this.D = 10;
                                }
                            }
                        }
                    }
                } else if (s1(message) instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.U = ub2.s;
                    this.D = 38;
                } else if (this.G0) {
                    this.D = 0;
                } else {
                    TLRPC.Message message2 = this.k;
                    if (message2.rich_message != null || (s1(message2) instanceof TLRPC.TL_messageMediaWidget)) {
                        this.D = 36;
                    } else if (this.n == null && this.o == null) {
                        TLRPC.Message message3 = this.k;
                        if (message3.media instanceof TLRPC.TL_messageMediaPaidMedia) {
                            this.D = 29;
                        } else if (T3(message3, false) && !g3() && !D4() && this.P1 >= 1 && !this.O1 && this.k != null && !E2()) {
                            this.D = 19;
                        } else if (S3()) {
                            this.D = 0;
                            if (TextUtils.isEmpty(this.v) && this.T == 0) {
                                this.v = "";
                            }
                        } else if (A2()) {
                            this.D = 20;
                        } else if (s1(this.k).ttl_seconds != 0 && ((s1(this.k).photo instanceof TLRPC.TL_photoEmpty) || (L0() instanceof TLRPC.TL_documentEmpty) || (((s1(this.k) instanceof TLRPC.TL_messageMediaDocument) && L0() == null) || this.I0))) {
                            this.U = ub2.b;
                            this.D = 10;
                        } else if (s1(this.k) instanceof TLRPC.TL_messageMediaGiveaway) {
                            this.D = 26;
                        } else if (s1(this.k) instanceof TLRPC.TL_messageMediaGiveawayResults) {
                            this.D = 28;
                        } else if (s1(this.k) instanceof TLRPC.TL_messageMediaDice) {
                            this.D = 15;
                            if (s1(this.k).document == null) {
                                s1(this.k).document = new TLRPC.TL_document();
                                s1(this.k).document.file_reference = new byte[0];
                                s1(this.k).document.mime_type = "application/x-tgsdice";
                                s1(this.k).document.dc_id = TLObject.FLAG_31;
                                s1(this.k).document.id = -2147483648L;
                                TLRPC.TL_documentAttributeImageSize tL_documentAttributeImageSize = new TLRPC.TL_documentAttributeImageSize();
                                tL_documentAttributeImageSize.w = 512;
                                tL_documentAttributeImageSize.h = 512;
                                s1(this.k).document.attributes.add(tL_documentAttributeImageSize);
                            }
                        } else {
                            boolean z2 = s1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
                            TLRPC.Message message4 = this.k;
                            if (z2) {
                                this.D = Y4(message4) ? 3 : 1;
                            } else if ((s1(message4) instanceof TLRPC.TL_messageMediaGeo) || (s1(this.k) instanceof TLRPC.TL_messageMediaVenue) || (s1(this.k) instanceof TLRPC.TL_messageMediaGeoLive)) {
                                this.D = 4;
                            } else if (t4()) {
                                this.D = 5;
                            } else if (Y4(this.k)) {
                                this.D = 3;
                            } else if (e5(this.k)) {
                                this.D = 2;
                            } else if (V3()) {
                                this.D = 14;
                            } else if (s1(this.k) instanceof TLRPC.TL_messageMediaContact) {
                                this.D = 12;
                            } else if ((s1(this.k) instanceof TLRPC.TL_messageMediaPoll) || (s1(this.k) instanceof TLRPC.TL_messageMediaToDo)) {
                                this.D = 17;
                                this.x1 = new ArrayList();
                            } else if (s1(this.k) instanceof TLRPC.TL_messageMediaUnsupported) {
                                this.D = 0;
                            } else if (s1(this.k) instanceof TLRPC.TL_messageMediaDocument) {
                                TLRPC.Document L0 = L0();
                                if (L0 == null || L0.mime_type == null) {
                                    this.D = 9;
                                } else if (F3(L0, K2())) {
                                    this.D = 8;
                                } else if (F4()) {
                                    this.D = 13;
                                } else if (U2()) {
                                    this.D = 15;
                                } else {
                                    this.D = 9;
                                }
                            } else if (s1(this.k) instanceof TLRPC.TL_messageMediaGame) {
                                this.D = 0;
                            } else if (s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                this.D = 0;
                            } else if (s1(this.k) instanceof TLRPC.TL_messageMediaStory) {
                                int i4 = s1(this.k).via_mention ? 24 : 23;
                                this.D = i4;
                                if (i4 == 24) {
                                    this.U = ub2.b;
                                }
                            }
                        }
                    } else if (F4()) {
                        this.D = 13;
                    } else {
                        this.D = 15;
                    }
                }
            }
        }
        if (i2 == 1000 || i2 == (i = this.D) || i == 19) {
            return;
        }
        q6(gj7.w1(i3).d, gj7.w1(i3).b, null, null);
        s0(false);
    }

    public final TLObject b1() {
        Long a1 = a1();
        if (a1 == null) {
            return null;
        }
        return gj7.w1(this.K1).f2(a1.longValue());
    }

    public final long b2() {
        mbd mbdVar;
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaDice) || (mbdVar = ((TLRPC.TL_messageMediaDice) s1).game_outcome) == null) {
            return 0L;
        }
        long j = mbdVar.ton_amount;
        return j > 0 ? j : -mbdVar.stake_ton_amount;
    }

    public final boolean b3() {
        byte b = this.Z2;
        if (b == 0) {
            b = (E0(this.k) >= 0 || !pe2.V(gj7.w1(this.K1).O0(Long.valueOf(-E0(this.k))))) ? (byte) 1 : (byte) 2;
            this.Z2 = b;
        }
        return b == 2;
    }

    public boolean b4() {
        boolean z = true;
        if (this.u1) {
            return true;
        }
        Boolean bool = this.c3;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (q5(this.k) && !o5()) {
            this.c3 = Boolean.FALSE;
            return false;
        }
        long e = b6f.h(this.K1).e();
        if (this.o2 || E0(this.k) == e) {
            hfc hfcVar = this.k.fwd_from;
            if (hfcVar == null) {
                this.c3 = Boolean.TRUE;
                return true;
            }
            cic cicVar = hfcVar.from_id;
            if ((cicVar == null || cicVar.user_id != e) && !hfcVar.saved_out) {
                z = false;
            }
            this.c3 = Boolean.valueOf(z);
            return z;
        }
        cic cicVar2 = this.k.peer_id;
        tub tubVar = null;
        if (cicVar2 != null) {
            long j = cicVar2.channel_id;
            if (j != 0) {
                tubVar = x0(null, null, j);
            }
        }
        TLRPC.Message message = this.k;
        if (message.out) {
            cic cicVar3 = message.from_id;
            if ((cicVar3 instanceof tic) || ((cicVar3 instanceof pic) && !pe2.V(tubVar))) {
                TLRPC.Message message2 = this.k;
                if (!message2.post) {
                    hfc hfcVar2 = message2.fwd_from;
                    if (hfcVar2 == null) {
                        this.c3 = Boolean.TRUE;
                        return true;
                    }
                    cic cicVar4 = hfcVar2.saved_from_peer;
                    if (cicVar4 != null && cicVar4.user_id != e) {
                        z = false;
                    }
                    this.c3 = Boolean.valueOf(z);
                    return z;
                }
            }
        }
        this.c3 = Boolean.FALSE;
        return false;
    }

    public final boolean c(CharSequence charSequence, boolean z, boolean z2) {
        if (charSequence == null) {
            return false;
        }
        if (!this.G0 && !(s1(this.k) instanceof TLRPC.TL_messageMediaUnsupported)) {
            return b(charSequence, S0(), b4(), true, z, z2, 0);
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityItalic tL_messageEntityItalic = new TLRPC.TL_messageEntityItalic();
        tL_messageEntityItalic.offset = 0;
        tL_messageEntityItalic.length = charSequence.length();
        arrayList.add(tL_messageEntityItalic);
        return b(charSequence, arrayList, b4(), true, z, z2, 0);
    }

    public final String c1() {
        hfc hfcVar = this.k.fwd_from;
        if (hfcVar == null) {
            return null;
        }
        cic cicVar = hfcVar.from_id;
        boolean z = cicVar instanceof pic;
        int i = this.K1;
        if (z) {
            tub O0 = gj7.w1(i).O0(Long.valueOf(this.k.fwd_from.from_id.channel_id));
            if (O0 != null) {
                return O0.title;
            }
            return null;
        }
        if (cicVar instanceof ric) {
            tub O02 = gj7.w1(i).O0(Long.valueOf(this.k.fwd_from.from_id.chat_id));
            if (O02 != null) {
                return O02.title;
            }
            return null;
        }
        if (cicVar instanceof tic) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(this.k.fwd_from.from_id.user_id));
            if (b2 != null) {
                return n6f.r(b2);
            }
            return null;
        }
        String str = hfcVar.from_name;
        if (str != null) {
            return str;
        }
        return null;
    }

    public final String c2() {
        TLRPC.Document L0 = L0();
        if (L0 == null) {
            return null;
        }
        ArrayList<TLRPC.DocumentAttribute> arrayList = L0.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
            i++;
            TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
            if (documentAttribute2 instanceof TLRPC.TL_documentAttributeSticker) {
                return documentAttribute2.alt;
            }
        }
        return null;
    }

    public final boolean c3() {
        if (b3()) {
            return true;
        }
        return a3() && !b4();
    }

    public final boolean c4() {
        TLRPC.Message message = this.k;
        if (message == null) {
            return false;
        }
        if (!message.paid_suggested_post_stars && !message.paid_suggested_post_ton) {
            return false;
        }
        int i = this.K1;
        return ((long) (ConnectionsManager.getInstance(i).getCurrentTime() - this.k.date)) < gj7.w1(i).r4.h.g(TimeUnit.SECONDS);
    }

    public final boolean c5() {
        return e5(this.k);
    }

    public final boolean c6() {
        if (!this.Y1) {
            return false;
        }
        if (this.D == 5 || e5(this.k)) {
            return true;
        }
        if (!X2() || this.N1 == null) {
            return (this.v == null || this.N1 == null) ? false : true;
        }
        return true;
    }

    public final long d1() {
        return G1(this.k.from_id);
    }

    public final String d2() {
        TLRPC.Document I0 = I0();
        if (I0 == null) {
            return null;
        }
        for (int i = 0; i < I0.attributes.size(); i++) {
            TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji)) {
                String str = documentAttribute.alt;
                if (str != null && str.length() > 0) {
                    return documentAttribute.alt;
                }
                return null;
            }
        }
        return null;
    }

    public final boolean d4() {
        return e4(this.k);
    }

    public final boolean d6() {
        return !this.k2;
    }

    public final j2d e2() {
        if (!L4()) {
            return null;
        }
        k2d k2dVar = this.j3;
        if (k2dVar != null) {
            return k2dVar;
        }
        k2d k2dVar2 = new k2d();
        k2dVar2.type = "telegram_story";
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory = new TLRPC.TL_webPageAttributeStory();
        tL_webPageAttributeStory.id = this.k.media.id;
        tL_webPageAttributeStory.peer = gj7.w1(this.K1).C1(this.k.media.user_id);
        TL_stories.StoryItem storyItem = this.k.media.storyItem;
        if (storyItem != null) {
            tL_webPageAttributeStory.flags |= 1;
            tL_webPageAttributeStory.storyItem = storyItem;
        }
        k2dVar2.attributes.add(tL_webPageAttributeStory);
        this.j3 = k2dVar2;
        return k2dVar2;
    }

    public final boolean e3() {
        return this.k.media_unread;
    }

    public final boolean e6() {
        if (D4()) {
            return false;
        }
        int i = this.D;
        return i == 13 || i == 15 || i == 5 || i == 19 || t3();
    }

    public final void f(int i, long j, boolean z) {
        TLRPC.Message message = this.k;
        if (message.reactions == null) {
            message.reactions = new rfc();
            TLRPC.Message message2 = this.k;
            message2.reactions.reactions_as_tags = E0(message2) == b6f.h(this.K1).e();
            this.k.reactions.can_see_list = B3() || C3();
        }
        g(this.K1, this.k.reactions, i, j, z);
    }

    public final TLObject f1() {
        TLRPC.Message message = this.k;
        if (message == null) {
            return null;
        }
        cic cicVar = message.from_id;
        boolean z = cicVar instanceof pic;
        int i = this.K1;
        if (z) {
            return gj7.w1(i).O0(Long.valueOf(this.k.from_id.channel_id));
        }
        if (cicVar instanceof tic) {
            return gj7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
        }
        if (cicVar instanceof ric) {
            return gj7.w1(i).O0(Long.valueOf(this.k.from_id.chat_id));
        }
        return null;
    }

    public final boolean f3() {
        TLRPC.Message message;
        ibc ibcVar;
        rzc c2;
        s1d s1dVar;
        return (!k5() || (message = this.k) == null || (ibcVar = message.action) == null || ibcVar.wallpaper == null || (c2 = gj7.w1(this.K1).c2(E0(this.k))) == null || (s1dVar = c2.wallpaper) == null || !c2.wallpaper_overridden || this.k.action.wallpaper.id != s1dVar.id) ? false : true;
    }

    public final boolean f4() {
        return this.D == 17 && (s1(this.k) instanceof TLRPC.TL_messageMediaPoll);
    }

    public final boolean f5() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        return e5(this.k) && (message = this.k) != null && (messageMedia = message.media) != null && messageMedia.ttl_seconds == Integer.MAX_VALUE;
    }

    public final boolean f6() {
        return g6(this.k);
    }

    public final long g2() {
        int i = this.K1;
        tub O0 = gj7.w1(i).O0(Long.valueOf(-E0(this.k)));
        return h2(i, this.k, esg.b(esg.b(esg.b(0, 1, pe2.c0(O0)), 4, pe2.p0(O0)), 8, n6f.w(gj7.w1(i).b2(Long.valueOf(E0(this.k))))));
    }

    public final boolean g3() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaDice;
    }

    public final boolean g5() {
        TLRPC.Message message = this.k;
        if (message == null) {
            return false;
        }
        if (!e5(message) && (!t4() || !xxe.p(this))) {
            return false;
        }
        TLRPC.Message message2 = this.k;
        if (!message2.voiceTranscriptionOpen || message2.voiceTranscription == null) {
            return false;
        }
        return message2.voiceTranscriptionFinal || xxe.o(this);
    }

    public final Spannable h0(nsc nscVar) {
        CharSequence i0 = i0(nscVar.title, b4());
        if (!(i0 instanceof Spannable)) {
            i0 = new SpannableStringBuilder(i0);
        }
        Spannable spannable = (Spannable) i0;
        spannable.setSpan(new h3f("task?" + nscVar.id, 0), 0, i0.length(), 33);
        return spannable;
    }

    public final long h1() {
        long j = this.d;
        return j != 0 ? j : i1();
    }

    public final boolean h3() {
        return (L0() == null || Y4(this.k) || V3() || e5(this.k) || X2()) ? false : true;
    }

    public final boolean h6() {
        TLRPC.Message message = this.k;
        return (message == null || message.peer_id == null || a4() || D4() || !gj7.w1(this.K1).S2(E0(this.k))) ? false : true;
    }

    public final boolean i() {
        cic cicVar;
        if (!fna.P0) {
            return false;
        }
        TLRPC.Message message = this.k;
        if (message != null && (cicVar = message.peer_id) != null && (cicVar.channel_id != 0 || cicVar.chat_id != 0)) {
            gj7 w1 = gj7.w1(this.K1);
            cic cicVar2 = this.k.peer_id;
            long j = cicVar2.channel_id;
            if (j == 0) {
                j = cicVar2.chat_id;
            }
            tub O0 = w1.O0(Long.valueOf(j));
            if ((O0 == null || !O0.gigagroup) && O0 != null && ((pe2.C(O0.banned_rights, 8) || pe2.C(O0.default_banned_rights, 8)) && !pe2.N(O0))) {
                return false;
            }
        }
        return true;
    }

    public final long i1() {
        long j = this.e;
        return j != 0 ? j : this.k.grouped_id;
    }

    public final boolean i4() {
        if (s1(this.k) == null || !s1(this.k).nopremium) {
            return j4(I0());
        }
        return false;
    }

    public final boolean i5() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (s1 instanceof TLRPC.TL_messageMediaPoll) {
            return j5((TLRPC.TL_messageMediaPoll) s1);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0053, code lost:
    
        if (r9.k.send_state == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0059, code lost:
    
        if (r9.k.id >= 0) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j() {
        boolean z;
        boolean h6;
        p0();
        j6();
        if (!(this.k.send_state != 0 ? false : !S0().isEmpty())) {
            if (this.T == 0) {
                TLRPC.Message message = this.k;
                if (!(message instanceof TLRPC.TL_message_old)) {
                    if (!(message instanceof TLRPC.TL_message_old2)) {
                        if (!(message instanceof TLRPC.TL_message_old3)) {
                            if (!(message instanceof TLRPC.TL_message_old4)) {
                                if (!(message instanceof TLRPC.TL_messageForwarded_old)) {
                                    if (!(message instanceof TLRPC.TL_messageForwarded_old2)) {
                                        if (!(message instanceof TLRPC.TL_message_secret)) {
                                            if (!(s1(message) instanceof TLRPC.TL_messageMediaInvoice)) {
                                                if (a4()) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            z = true;
            if (z) {
                e(b4(), this.v, true, true, false);
            }
            if (r5()) {
                m();
            } else {
                h(b4(), this.v, false, 3, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
            }
            if (!(this.v instanceof Spannable)) {
                this.v = new SpannableStringBuilder(this.v);
            }
            c(this.v, false, z);
            h6 = h6();
            this.P2 = h6;
            if (h6) {
                return;
            }
            N5(this.v);
            return;
        }
        z = false;
        if (z) {
        }
        if (r5()) {
        }
        if (!(this.v instanceof Spannable)) {
        }
        c(this.v, false, z);
        h6 = h6();
        this.P2 = h6;
        if (h6) {
        }
    }

    public final int j1() {
        TLRPC.Message message = this.k;
        int i = message.ephemeralAnchorMsgId;
        return i != 0 ? i : message.id;
    }

    public final void j6() {
        TLRPC.Message message;
        if (this.L2 || this.v == null || (message = this.k) == null || message.entities == null) {
            return;
        }
        cic cicVar = message.from_id;
        if (cicVar instanceof tic) {
            long j = cicVar.user_id;
            if (j == 777000 || j == 489000) {
                Pattern pattern = y3;
                if (pattern == null) {
                    pattern = Pattern.compile("[\\d\\-]{5,8}");
                    y3 = pattern;
                }
                try {
                    Matcher matcher = pattern.matcher(this.v);
                    if (matcher.find()) {
                        TLRPC.TL_messageEntitySpoiler tL_messageEntitySpoiler = new TLRPC.TL_messageEntitySpoiler();
                        tL_messageEntitySpoiler.offset = matcher.start();
                        tL_messageEntitySpoiler.length = matcher.end() - tL_messageEntitySpoiler.offset;
                        this.k.entities.add(tL_messageEntitySpoiler);
                    }
                } catch (Exception e) {
                    tg4.g(e, false);
                }
                this.L2 = true;
            }
        }
    }

    public final void k(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        qzc b2 = C3() ? gj7.w1(this.K1).b2(Long.valueOf(this.k.from_id.user_id)) : null;
        this.v = charSequence;
        ArrayList S0 = S0();
        TextPaint textPaint = s1(this.k) instanceof TLRPC.TL_messageMediaGame ? aje.r2 : aje.i2;
        int[] iArr = i() ? new int[1] : null;
        CharSequence m = nz3.m(this.v, textPaint.getFontMetricsInt(), false, iArr, 0);
        this.v = m;
        Spannable P5 = P5(m, S0, textPaint.getFontMetricsInt(), false);
        this.v = P5;
        if (iArr != null && iArr[0] > 1) {
            R5(P5, iArr);
        }
        I(iArr);
        o0(b2);
        a6();
    }

    public final boolean k3() {
        TLRPC.Message message = this.k;
        return (message == null || (message.flags & 32768) == 0 || message.edit_date == 0 || message.edit_hide) ? false : true;
    }

    public final boolean k4() {
        hfc hfcVar = this.k.fwd_from;
        return (hfcVar == null || TextUtils.isEmpty(hfcVar.from_name)) ? false : true;
    }

    public final boolean k5() {
        if (this.D == 22) {
            return true;
        }
        TLRPC.Message message = this.k;
        return message != null && (message.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper);
    }

    public final int k6() {
        ft9 ft9Var = this.z2;
        if (ft9Var != null) {
            return ft9Var.t();
        }
        if (this.C2 == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.C2.size(); i2++) {
            int i3 = ((ta7) this.C2.get(i2)).f;
            ta7 ta7Var = (ta7) this.C2.get(i2);
            i += ((ta7Var.N && ta7Var.h()) ? ta7Var.J : ta7Var.w) + i3 + ((ta7) this.C2.get(i2)).h;
        }
        return i;
    }

    public final void l(int i, String str) {
        TLRPC.Message message = this.k;
        if (message == null) {
            return;
        }
        if (i != 0) {
            message.flags |= TLObject.FLAG_30;
            message.quick_reply_shortcut_id = i;
            s6c s6cVar = new s6c();
            s6cVar.shortcut_id = i;
            this.k.quick_reply_shortcut = s6cVar;
            return;
        }
        if (str != null) {
            r6c r6cVar = new r6c();
            r6cVar.shortcut = str;
            this.k.quick_reply_shortcut = r6cVar;
        } else {
            message.flags &= -1073741825;
            message.quick_reply_shortcut_id = 0;
            message.quick_reply_shortcut = null;
        }
    }

    public final void l0() {
        boolean z;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        TL_stories.StoryItem storyItem;
        boolean z2;
        if (t4()) {
            return;
        }
        if (J2(this.k)) {
            this.z = null;
            return;
        }
        boolean h6 = h6();
        if (this.z != null) {
            if (this.M2) {
                TLRPC.Message message = this.k;
                if (message.translatedText != null || (this.N2 && message.translatedSummaryText != null)) {
                    z2 = true;
                    if (z2 == this.S2 && this.N2 == this.U2 && h6 == this.T2) {
                        return;
                    }
                }
            }
            z2 = false;
            if (z2 == this.S2) {
                return;
            }
        }
        this.T2 = h6;
        TLRPC.Message message2 = this.k;
        String str = message2.message;
        ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
        if (this.D == 23) {
            TLRPC.MessageMedia messageMedia = message2.media;
            if (messageMedia != null && (storyItem = messageMedia.storyItem) != null) {
                str = storyItem.caption;
                arrayList = storyItem.entities;
                z = true;
                TLRPC.Message message3 = this.k;
                tL_textWithEntities = message3.translatedSummaryText;
                if (tL_textWithEntities == null && this.N2 && this.M2) {
                    this.U2 = true;
                    this.S2 = true;
                    str = tL_textWithEntities.text;
                    arrayList = tL_textWithEntities.entities;
                } else {
                    tL_textWithEntities2 = message3.summaryText;
                    if (tL_textWithEntities2 == null && this.N2) {
                        this.U2 = true;
                        this.S2 = false;
                        str = tL_textWithEntities2.text;
                        arrayList = tL_textWithEntities2.entities;
                    } else {
                        tL_textWithEntities3 = message3.translatedText;
                        if (tL_textWithEntities3 == null && this.M2) {
                            this.U2 = false;
                            this.S2 = true;
                            str = tL_textWithEntities3.text;
                            arrayList = tL_textWithEntities3.entities;
                        } else {
                            this.U2 = false;
                            this.S2 = false;
                        }
                    }
                }
                if (!S3() || (s1(this.k) instanceof TLRPC.TL_messageMediaGame) || TextUtils.isEmpty(str)) {
                    return;
                }
                CharSequence m = nz3.m(str, aje.i2.getFontMetricsInt(), false, null, 0);
                this.z = m;
                this.z = P5(m, arrayList, aje.i2.getFontMetricsInt(), false);
                boolean z4 = z || (!(this.k.send_state != 0 ? false : arrayList.isEmpty() ^ true) && (this.T != 0 || (s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_old) || (s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_layer68) || (s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_layer74) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument_old) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument_layer68) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument_layer74) || ((a4() && this.k.send_state != 0) || this.k.id < 0)));
                if (z4) {
                    if (N(this.z)) {
                        try {
                            nm.c((Spannable) this.z, 5, false, true);
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                    }
                    h(b4(), this.z, true, 0, 0, true);
                }
                c(this.z, false, z4);
                this.z = gt4.a(this.z, true);
                if (Y4(this.k)) {
                    h(b4(), this.z, true, 3, (int) P0(), false);
                } else if (V3() || e5(this.k)) {
                    h(b4(), this.z, true, 4, (int) P0(), false);
                }
                n(this.z);
                if (this.T2) {
                    N5(this.z);
                    return;
                }
                return;
            }
            arrayList = new ArrayList<>();
            str = "";
        } else if (z2()) {
            TLRPC.Message message4 = this.k;
            str = message4.media.description;
            message4.message = str;
        }
        z = false;
        TLRPC.Message message32 = this.k;
        tL_textWithEntities = message32.translatedSummaryText;
        if (tL_textWithEntities == null) {
        }
        tL_textWithEntities2 = message32.summaryText;
        if (tL_textWithEntities2 == null) {
        }
        tL_textWithEntities3 = message32.translatedText;
        if (tL_textWithEntities3 == null) {
        }
        this.U2 = false;
        this.S2 = false;
        if (S3()) {
        }
    }

    public final qzc l2(AbstractMap abstractMap, xo6 xo6Var, long j) {
        qzc qzcVar = abstractMap != null ? (qzc) abstractMap.get(Long.valueOf(j)) : xo6Var != null ? (qzc) xo6Var.f(j) : null;
        return qzcVar == null ? gj7.w1(this.K1).b2(Long.valueOf(j)) : qzcVar;
    }

    public final boolean l3() {
        TLRPC.Message message = this.k;
        return message.send_state == 3 && message.id > 0;
    }

    public final boolean l4() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (s1 instanceof TLRPC.TL_messageMediaPoll) {
            return ((TLRPC.TL_messageMediaPoll) s1).poll.public_voters;
        }
        return false;
    }

    public final boolean l5() {
        TLRPC.Message message;
        if (!k5() || (message = this.k) == null) {
            return false;
        }
        ibc ibcVar = message.action;
        return (ibcVar instanceof ydc) && ((ydc) ibcVar).for_both;
    }

    public final int l6(vd2 vd2Var) {
        if (this.C2 == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.C2.size(); i2++) {
            i += ((ta7) this.C2.get(i2)).l(vd2Var) + ((ta7) this.C2.get(i2)).f + ((ta7) this.C2.get(i2)).h;
        }
        return i;
    }

    public final void m() {
        n(this.v);
    }

    public final void m0() {
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        rjc rjcVar;
        if (this.D != 17) {
            return;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaPoll) || (rjcVar = ((TLRPC.TL_messageMediaPoll) s1).results) == null) {
            str = null;
            arrayList = null;
        } else {
            str = rjcVar.solution;
            arrayList = rjcVar.solution_entities;
        }
        if (str == null) {
            this.A = null;
            return;
        }
        CharSequence m = nz3.m(str, aje.V2.getFontMetricsInt(), false, null, 0);
        this.A = m;
        Spannable P5 = P5(m, arrayList, aje.V2.getFontMetricsInt(), false);
        this.A = P5;
        b(P5, arrayList, b4(), true, false, false, 0);
    }

    public final x7c m1() {
        return o1(this.k);
    }

    public final boolean m3() {
        boolean z = s1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
        TLRPC.Message message = this.k;
        return z ? s1(message).photo.id == 0 : (s1(message) instanceof TLRPC.TL_messageMediaDocument) && s1(this.k).document.dc_id == 0;
    }

    public final boolean m4() {
        return n4(this.k);
    }

    public final boolean m5() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaWebPage;
    }

    public final int m6() {
        ft9 ft9Var = this.z2;
        if (ft9Var != null) {
            return ft9Var.t();
        }
        Integer num = this.b3;
        if (num != null) {
            return num.intValue();
        }
        if (this.C2 == null) {
            this.b3 = 0;
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.C2.size(); i2++) {
            int i3 = ((ta7) this.C2.get(i2)).f;
            ta7 ta7Var = (ta7) this.C2.get(i2);
            i += i3 + (ta7Var.N ? ta7Var.J : ta7Var.w) + ((ta7) this.C2.get(i2)).h;
        }
        this.b3 = Integer.valueOf(i);
        return i;
    }

    public final void n(CharSequence charSequence) {
        TLRPC.Message message;
        xa7 xa7Var = this.C;
        if (xa7Var != null) {
            if (xa7Var.r5()) {
                h(b4(), charSequence, false, 3, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                return;
            }
            if (Y4(xa7Var.k)) {
                h(b4(), charSequence, false, 3, (int) xa7Var.P0(), false);
                return;
            }
            if (xa7Var.V3() || e5(xa7Var.k)) {
                h(b4(), charSequence, false, 4, (int) xa7Var.P0(), false);
            }
            if (charSequence != this.v || (message = this.k) == null) {
                return;
            }
            ibc ibcVar = message.action;
            if ((ibcVar instanceof xec) || (ibcVar instanceof wec)) {
                p6();
            }
        }
    }

    public final void n0(qzc qzcVar) {
        int i = this.K1;
        if (qzcVar == null && C3()) {
            qzcVar = gj7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
        }
        xa7 xa7Var = this.C;
        s0c s0cVar = (xa7Var == null || r1(xa7Var) == null || r1(this.C).game == null) ? null : r1(this.C).game;
        if (s0cVar == null) {
            if (qzcVar == null || qzcVar.id != b6f.h(i).e()) {
                this.v = S5(ki6.a0("ActionUserScored", null, 2131754499, ki6.G(this.k.action.score, "Points", new Object[0])), "un1", qzcVar);
                return;
            } else {
                this.v = ki6.a0("ActionYouScored", null, 2131754485, ki6.G(this.k.action.score, "Points", new Object[0]));
                return;
            }
        }
        if (qzcVar == null || qzcVar.id != b6f.h(i).e()) {
            this.v = S5(ki6.a0("ActionUserScoredInGame", null, 2131754498, ki6.G(this.k.action.score, "Points", new Object[0])), "un1", qzcVar);
        } else {
            this.v = ki6.a0("ActionYouScoredInGame", null, 2131754484, ki6.G(this.k.action.score, "Points", new Object[0]));
        }
        this.v = S5(this.v, "un2", s0cVar);
    }

    public final boolean n3() {
        TLRPC.MessageMedia messageMedia;
        j2d j2dVar;
        TLRPC.MessageMedia messageMedia2;
        Boolean bool = this.W2;
        TLRPC.Message message = this.k;
        boolean z = false;
        if (bool != null) {
            return (message == null || (messageMedia2 = message.media) == null || messageMedia2.webpage == null || !bool.booleanValue()) ? false : true;
        }
        if (message != null && (messageMedia = message.media) != null && (j2dVar = messageMedia.webpage) != null && !TextUtils.isEmpty(awf.e(j2dVar.url))) {
            z = true;
        }
        this.W2 = Boolean.valueOf(z);
        return z;
    }

    public final boolean n5() {
        return (!(s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) || s1(this.k).webpage.document == null || F3(s1(this.k).webpage.document, false)) ? false : true;
    }

    public final void n6() {
        boolean z = !this.i1;
        SharedPreferences.Editor edit = gj7.w1(this.K1).d4.edit();
        String str = "c" + E0(this.k) + "_rec";
        this.i1 = z;
        edit.putBoolean(str, z).apply();
    }

    public final boolean o() {
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaToDo) || y3(this.k)) {
            return false;
        }
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) s1;
        if (tL_messageMediaToDo.todo.list.size() >= gj7.w1(this.K1).r4.N3.f()) {
            return false;
        }
        if (b4()) {
            return true;
        }
        osc oscVar = tL_messageMediaToDo.todo;
        return oscVar.others_can_complete && oscVar.others_can_append;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:286|(3:287|288|289)|290|(1:292)(14:322|(1:324)|294|295|296|(1:298)(1:319)|299|300|(2:302|(5:304|(3:307|308|(1:310))|315|316|314))(1:318)|317|(3:307|308|(0))|315|316|314)|293|294|295|296|(0)(0)|299|300|(0)(0)|317|(0)|315|316|314) */
    /* JADX WARN: Can't wrap try/catch for region: R(48:171|(1:173)|174|(1:176)(1:450)|177|(1:179)(1:449)|180|(1:182)|(1:184)|(1:448)(1:189)|190|(1:447)(1:197)|198|(3:200|(1:(1:203))(1:421)|420)(2:422|(1:(5:425|(1:427)(1:433)|428|(1:430)(1:432)|431)(7:434|(1:436)(1:446)|437|(1:439)(1:445)|440|(1:442)(1:444)|443)))|204|(2:206|(1:208)(2:415|(1:417)(1:418)))(1:419)|209|(1:211)(2:411|(1:413)(29:414|213|(4:215|(1:389)(7:221|(1:223)(1:388)|224|(1:226)(1:387)|227|(1:229)(1:386)|230)|231|(2:233|(2:235|(2:237|(1:239))(1:240))(1:241)))(2:(2:391|392)(8:393|394|395|(1:406)(1:399)|400|(1:402)(1:405)|403|404)|351)|242|243|244|(1:248)|249|250|251|252|(1:254)(18:375|(1:377)|256|257|(1:259)|260|(1:262)|263|(3:265|(8:267|268|269|270|271|272|274|275)|281)|282|(6:284|(19:286|287|288|289|290|(1:292)(14:322|(1:324)|294|295|296|(1:298)(1:319)|299|300|(2:302|(5:304|(3:307|308|(1:310))|315|316|314))(1:318)|317|(3:307|308|(0))|315|316|314)|293|294|295|296|(0)(0)|299|300|(0)(0)|317|(0)|315|316|314)|327|328|(1:(1:331))(2:(1:360)|361)|332)(3:362|(5:364|(1:366)(1:373)|367|(1:369)(1:372)|370)(1:374)|371)|333|(1:335)(2:352|(3:354|(1:356)(1:358)|357))|336|(5:340|(1:342)(4:346|(1:348)|344|345)|343|344|345)|349|350|351)|255|256|257|(0)|260|(0)|263|(0)|282|(0)(0)|333|(0)(0)|336|(6:338|340|(0)(0)|343|344|345)|349|350|351))|212|213|(0)(0)|242|243|244|(2:246|248)|249|250|251|252|(0)(0)|255|256|257|(0)|260|(0)|263|(0)|282|(0)(0)|333|(0)(0)|336|(0)|349|350|351|169) */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x0675, code lost:
    
        r4 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x05cf, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x05d0, code lost:
    
        tg4.g(r0, true);
        r0 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x05ba, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x05bb, code lost:
    
        if (r10 == 0) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x05bd, code lost:
    
        r32.y2 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x05c1, code lost:
    
        tg4.g(r0, true);
        r5 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x013a, code lost:
    
        if (r8.length <= 0) goto L78;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02bf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x06bf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0797  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x079f  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x07a6  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x071d  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x033e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:494:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void o0(qzc qzcVar) {
        int M;
        float f;
        CharSequence charSequence;
        int i;
        int M2;
        boolean z;
        boolean z2;
        int ceil;
        ArrayList arrayList;
        int i2;
        boolean z4;
        int i3;
        int i4;
        int i5;
        boolean z5;
        TextPaint textPaint;
        int i6;
        int c;
        TextPaint textPaint2;
        CharSequence charSequence2;
        int lineCount;
        int c2;
        int ceil2;
        int i7;
        int ceil3;
        StaticLayout staticLayout;
        int i8;
        int max;
        int c3;
        float f2;
        int c4;
        StaticLayout staticLayout2;
        float f3;
        float f4;
        boolean z6;
        int i9;
        int i10;
        float lineLeft;
        CharSequence charSequence3;
        View view;
        int i11 = this.D;
        if (i11 == 36) {
            int q1 = q1();
            ft9 ft9Var = this.z2;
            if (ft9Var == null || (this.k != null && ft9Var.K(H0(), q1))) {
                ft9 ft9Var2 = this.z2;
                this.z2 = new ft9(this, q1, ft9Var2);
                if (ft9Var2 == null || (view = ft9Var2.Q) == null) {
                    return;
                }
                ft9Var2.f(view);
                return;
            }
            return;
        }
        if ((i11 != 0 && i11 != 19 && i11 != 24) || this.k.peer_id == null) {
            return;
        }
        if (TextUtils.isEmpty(this.v) && !this.Z1) {
            return;
        }
        j();
        TLRPC.Message message = this.k;
        boolean z7 = message != null && message.noforwards;
        if (!z7) {
            z7 = gj7.w1(this.K1).I2(E0(message));
        }
        this.C2 = new ArrayList();
        this.w2 = 0;
        CharSequence charSequence4 = this.v;
        this.D2 = (charSequence4 instanceof Spanned) && ((cm2[]) ((Spanned) charSequence4).getSpans(0, charSequence4.length(), cm2.class)).length > 0;
        CharSequence charSequence5 = this.v;
        this.H2 = (charSequence5 instanceof Spanned) && ((ea9[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), ea9.class)).length > 0;
        this.I2 = false;
        this.J2 = false;
        CharSequence a = gt4.a(this.v, true);
        this.v = a;
        if (a instanceof Spanned) {
            Spanned spanned = (Spanned) a;
            fa9[] fa9VarArr = (fa9[]) spanned.getSpans(0, spanned.length(), fa9.class);
            for (fa9 fa9Var : fa9VarArr) {
                fa9Var.b = false;
            }
            this.I2 = fa9VarArr.length == 1 && spanned.getSpanStart(fa9VarArr[0]) == 0 && spanned.getSpanEnd(fa9VarArr[0]) == spanned.length();
            cm2[] cm2VarArr = (cm2[]) spanned.getSpans(0, spanned.length(), cm2.class);
            this.J2 = cm2VarArr.length == 1 && spanned.getSpanStart(cm2VarArr[0]) == 0 && spanned.getSpanEnd(cm2VarArr[0]) == spanned.length();
        }
        if (this.Z1) {
            CharSequence charSequence6 = this.v;
            if ((charSequence6 instanceof Spannable) && (r8 = (rr0[]) ((Spannable) charSequence6).getSpans(0, charSequence6.length(), rr0.class)) != null) {
                charSequence3 = charSequence6;
            }
            SpannableStringBuilder spannableStringBuilder = charSequence6 instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence6 : new SpannableStringBuilder(charSequence6);
            b3f b3fVar = new b3f(true);
            b3fVar.b(-1);
            b3fVar.d();
            rr0 rr0Var = new rr0(1, b3fVar);
            rr0Var.a(aje.Pc);
            rr0Var.n = -nm.M(10.0f);
            spannableStringBuilder.append((CharSequence) " _");
            spannableStringBuilder.setSpan(rr0Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            charSequence3 = spannableStringBuilder;
            this.v = charSequence3;
        }
        int q12 = q1();
        boolean z8 = fna.B0 && !b4();
        try {
            if (!this.I2) {
                if (this.J2) {
                    M = nm.M(15.0f);
                }
                TextPaint textPaint3 = !(s1(this.k) instanceof TLRPC.TL_messageMediaGame) ? aje.r2 : aje.i2;
                CharSequence charSequence7 = this.v;
                StaticLayout v5 = v5(charSequence7, textPaint3, q12, this.R1 < 4 ? -1.0f : 0.0f, this.P1 <= 0);
                if (this.k2) {
                    int i12 = this.D != 0 ? K2() ? 7 : 12 : 22;
                    if (m5()) {
                        i12 -= 8;
                    }
                    if (v5.getLineCount() > i12) {
                        f = 0.0f;
                        String M0 = ki6.M0(2131745935, null);
                        int ceil4 = (int) Math.ceil(textPaint3.measureText("… ".concat(M0)) + nm.M(1.0f));
                        float f5 = 0.0f;
                        for (int i13 = 0; i13 < i12; i13++) {
                            f5 = Math.max(f5, v5.getLineRight(i13));
                        }
                        int i14 = i12 - 1;
                        int lineStart = v5.getLineStart(i14);
                        int lineEnd = v5.getLineEnd(i14) - 1;
                        while (lineEnd >= lineStart && v5.getPrimaryHorizontal(lineEnd) >= f5 - ceil4) {
                            lineEnd--;
                        }
                        while (lineEnd >= lineStart && !Character.isWhitespace(charSequence7.charAt(lineEnd))) {
                            lineEnd--;
                        }
                        SpannableStringBuilder append = new SpannableStringBuilder(charSequence7.subSequence(0, lineEnd)).append((CharSequence) "… ").append((CharSequence) M0);
                        append.setSpan(new yv4((byte) 3), append.length() - M0.length(), append.length(), 33);
                        try {
                            v5 = v5(append, textPaint3, q12, this.R1 >= 4 ? -1.0f : 0.0f, this.P1 > 0);
                            charSequence = append;
                            if (this.I2) {
                                M2 = nm.M(32.0f);
                            } else {
                                if (!this.J2) {
                                    i = q12;
                                    int lineCount2 = v5.getLineCount();
                                    int i15 = this.R1;
                                    int i16 = i15 < 50 ? 5 : 10;
                                    z = Build.VERSION.SDK_INT < 24 && i15 < 50;
                                    if (z) {
                                        z2 = z;
                                        ceil = (int) Math.ceil(lineCount2 / i16);
                                    } else {
                                        z2 = z;
                                        ceil = 1;
                                    }
                                    arrayList = new ArrayList();
                                    if (!(charSequence instanceof Spanned) && (this.H2 || this.D2)) {
                                        S((Spanned) charSequence, arrayList);
                                    } else {
                                        if (!z2 || ceil == 1) {
                                            i2 = q12;
                                            z4 = false;
                                            arrayList.add(new va7(0, v5.getText().length()));
                                            int size = arrayList.size();
                                            this.F2 = z4;
                                            this.G2 = z4;
                                            this.K2 = z4;
                                            this.I2 = z4;
                                            this.J2 = z4;
                                            int i17 = i2;
                                            i5 = 0;
                                            CharSequence charSequence8 = charSequence;
                                            while (i5 < arrayList.size()) {
                                                ta7 ta7Var = new ta7();
                                                va7 va7Var = (va7) arrayList.get(i5);
                                                boolean z9 = va7Var.d;
                                                int i18 = va7Var.a;
                                                int i19 = va7Var.b;
                                                ArrayList arrayList2 = arrayList;
                                                String str = va7Var.f;
                                                ta7Var.L = z9;
                                                ta7Var.M = va7Var.c;
                                                boolean z10 = va7Var.e;
                                                ta7Var.N = z10;
                                                if (z10) {
                                                    ta7Var.I = this;
                                                }
                                                ta7Var.c = i5;
                                                ta7Var.a = i5 == 0;
                                                boolean z11 = i5 == arrayList2.size() + (-1);
                                                ta7Var.b = z11;
                                                boolean z12 = ta7Var.a;
                                                boolean z13 = z11;
                                                if (z12) {
                                                    this.F2 = ta7Var.L;
                                                }
                                                if (z13) {
                                                    this.K2 = ta7Var.M;
                                                    this.G2 = ta7Var.L;
                                                }
                                                this.I2 = z12 && z13 && ta7Var.M;
                                                this.J2 = z12 && z13 && !ta7Var.M && ta7Var.L;
                                                float f6 = 8.0f;
                                                if (ta7Var.M) {
                                                    if (!z12) {
                                                        f6 = 6.0f;
                                                    } else if (z13) {
                                                        int M3 = nm.M(6.0f);
                                                        ta7Var.h = M3;
                                                        ta7Var.f = M3;
                                                    }
                                                    ta7Var.f = nm.M(f6);
                                                    ta7Var.h = nm.M(7.0f);
                                                } else if (ta7Var.L) {
                                                    if (z8) {
                                                        ta7Var.p(str, z7);
                                                        ta7Var.f = ta7Var.i() + (ta7Var.a ? 0 : nm.M(8.0f));
                                                        ta7Var.h = nm.M(12.0f) + (ta7Var.b ? 0 : nm.M(8.0f));
                                                    } else {
                                                        ta7Var.o(i19 - i18, str, z7);
                                                        ta7Var.f = nm.M(4.0f) + ta7Var.Q + (ta7Var.a ? 0 : nm.M(5.0f));
                                                        ta7Var.h = nm.M(4.0f) + (ta7Var.b ? 0 : nm.M(7.0f)) + (ta7Var.R ? nm.M(38.0f) : 0);
                                                    }
                                                }
                                                if (ta7Var.L) {
                                                    int i20 = i19 - i18;
                                                    textPaint = i20 > 220 ? aje.l2 : i20 > 80 ? aje.k2 : aje.j2;
                                                } else {
                                                    textPaint = textPaint3;
                                                }
                                                CharSequence subSequence = charSequence8.subSequence(i18, i19);
                                                boolean z14 = z7;
                                                if (ta7Var.M) {
                                                    c = nm.M(24.0f);
                                                } else if (ta7Var.L) {
                                                    c = ta7Var.c();
                                                } else {
                                                    i6 = i;
                                                    boolean z15 = z8;
                                                    if (size != 1) {
                                                        if (ta7Var.L && !ta7Var.M && (v5.getText() instanceof Spannable)) {
                                                            SpannableString b = !TextUtils.isEmpty(str) ? fm2.b(subSequence.toString(), str) : new SpannableString(subSequence.toString());
                                                            ta7Var.s = i6;
                                                            v5 = v5(b, textPaint, i6, this.R1 >= 4 ? -1.0f : f, this.P1 > 0);
                                                            i17 = i6;
                                                        } else {
                                                            ta7Var.s = i17;
                                                        }
                                                        ta7Var.e = v5;
                                                        ta7Var.n = 0;
                                                        ta7Var.r = v5.getText().length();
                                                        ta7Var.w = v5.getHeight();
                                                        ta7Var.J = (int) Math.min(textPaint3.getTextSize() * 1.4f * 3.0f, ta7Var.w);
                                                        int i21 = this.P1;
                                                        if (i21 != 0) {
                                                            if (i21 == 1) {
                                                                ta7Var.f -= nm.M(5.3f);
                                                            } else if (i21 == 2) {
                                                                ta7Var.f -= nm.M(4.5f);
                                                            } else if (i21 == 3) {
                                                                ta7Var.f -= nm.M(4.2f);
                                                            }
                                                        }
                                                    } else {
                                                        if (i19 < i18) {
                                                            textPaint2 = textPaint3;
                                                            charSequence2 = charSequence8;
                                                        } else {
                                                            ta7Var.n = i18;
                                                            ta7Var.r = i19;
                                                            try {
                                                                SpannableString valueOf = (!ta7Var.L || ta7Var.M) ? SpannableString.valueOf(subSequence) : fm2.b(subSequence.toString(), str);
                                                                ta7Var.s = i6;
                                                                StaticLayout v52 = v5(valueOf, textPaint, i6, this.R1 >= 4 ? -1.0f : f, false);
                                                                ta7Var.e = v52;
                                                                ta7Var.w = v52.getHeight();
                                                                ta7Var.J = (int) Math.min(textPaint3.getTextSize() * 1.4f * 3.0f, ta7Var.w);
                                                            } catch (Exception e) {
                                                                textPaint2 = textPaint3;
                                                                charSequence2 = charSequence8;
                                                                tg4.g(e, true);
                                                            }
                                                        }
                                                        i5++;
                                                        arrayList = arrayList2;
                                                        z7 = z14;
                                                        z8 = z15;
                                                        textPaint3 = textPaint2;
                                                        charSequence8 = charSequence2;
                                                    }
                                                    this.C2.add(ta7Var);
                                                    lineCount = ta7Var.e.getLineCount();
                                                    lineLeft = ta7Var.e.getLineLeft(lineCount - 1);
                                                    if (i5 == 0 && lineLeft >= f) {
                                                        this.y2 = lineLeft;
                                                    }
                                                    float f7 = lineLeft;
                                                    float f8 = ta7Var.e.getLineWidth(lineCount - 1);
                                                    if (ta7Var.M) {
                                                        if (ta7Var.L) {
                                                            c2 = ta7Var.c();
                                                        }
                                                        TextPaint textPaint4 = textPaint3;
                                                        ceil2 = (int) Math.ceil(f8);
                                                        if (ceil2 > i + 80) {
                                                            ceil2 = i;
                                                        }
                                                        i7 = size - 1;
                                                        if (i5 == i7) {
                                                            this.v2 = ceil2;
                                                        }
                                                        float f9 = ceil2;
                                                        ceil3 = (int) Math.ceil(Math.max(0.0f, f7) + f9);
                                                        if (ta7Var.M) {
                                                            ta7Var.H = 0.0f;
                                                            int i22 = 0;
                                                            while (i22 < lineCount) {
                                                                int i23 = ceil2;
                                                                try {
                                                                    i10 = i17;
                                                                    try {
                                                                        ta7Var.H = Math.max(ta7Var.H, ta7Var.e.getLineRight(i22));
                                                                    } catch (Exception unused) {
                                                                        ta7Var.H = this.w2;
                                                                        i22++;
                                                                        ceil2 = i23;
                                                                        i17 = i10;
                                                                    }
                                                                } catch (Exception unused2) {
                                                                    i10 = i17;
                                                                }
                                                                i22++;
                                                                ceil2 = i23;
                                                                i17 = i10;
                                                            }
                                                        }
                                                        int i24 = ceil2;
                                                        int i25 = i17;
                                                        textPaint2 = textPaint4;
                                                        if (lineCount > 1) {
                                                            int i26 = ceil3;
                                                            int i27 = i24;
                                                            float f10 = 0.0f;
                                                            float f11 = 0.0f;
                                                            int i28 = 0;
                                                            boolean z16 = false;
                                                            CharSequence charSequence9 = charSequence8;
                                                            while (i28 < lineCount) {
                                                                int i29 = lineCount;
                                                                try {
                                                                    f2 = ta7Var.e.getLineWidth(i28);
                                                                } catch (Exception unused3) {
                                                                    f2 = 0.0f;
                                                                }
                                                                if (ta7Var.M) {
                                                                    c4 = nm.M(32.0f);
                                                                } else {
                                                                    if (ta7Var.L) {
                                                                        c4 = ta7Var.c();
                                                                    }
                                                                    float f12 = ta7Var.e.getLineLeft(i28);
                                                                    float f13 = f12;
                                                                    if (f2 <= i + 20) {
                                                                        f4 = i;
                                                                        staticLayout2 = v5;
                                                                        f3 = 0.0f;
                                                                    } else {
                                                                        staticLayout2 = v5;
                                                                        f3 = f13;
                                                                        f4 = f2;
                                                                    }
                                                                    CharSequence charSequence10 = charSequence9;
                                                                    if (f3 > 0.0f) {
                                                                        z6 = z16;
                                                                        if (ta7Var.e.getParagraphDirection(i28) != -1) {
                                                                            ta7Var.x = (byte) (ta7Var.x | 2);
                                                                            i9 = 1;
                                                                            if (!z6 && f3 == 0.0f) {
                                                                                try {
                                                                                    if (ta7Var.e.getParagraphDirection(i28) == i9) {
                                                                                        z6 = true;
                                                                                    }
                                                                                } catch (Exception unused4) {
                                                                                    z16 = true;
                                                                                }
                                                                            }
                                                                            z16 = z6;
                                                                            f11 = Math.max(f11, f4);
                                                                            float f14 = f3 + f4;
                                                                            float max2 = Math.max(f10, f14);
                                                                            i27 = Math.max(i27, (int) Math.ceil(f4));
                                                                            i26 = Math.max(i26, (int) Math.ceil(f14));
                                                                            i28++;
                                                                            f10 = max2;
                                                                            lineCount = i29;
                                                                            v5 = staticLayout2;
                                                                            charSequence9 = charSequence10;
                                                                        }
                                                                    } else {
                                                                        z6 = z16;
                                                                    }
                                                                    this.y2 = Math.min(this.y2, f3);
                                                                    i9 = 1;
                                                                    ta7Var.x = (byte) (ta7Var.x | 1);
                                                                    this.x2 = true;
                                                                    if (!z6) {
                                                                        if (ta7Var.e.getParagraphDirection(i28) == i9) {
                                                                        }
                                                                    }
                                                                    z16 = z6;
                                                                    f11 = Math.max(f11, f4);
                                                                    float f142 = f3 + f4;
                                                                    float max22 = Math.max(f10, f142);
                                                                    i27 = Math.max(i27, (int) Math.ceil(f4));
                                                                    i26 = Math.max(i26, (int) Math.ceil(f142));
                                                                    i28++;
                                                                    f10 = max22;
                                                                    lineCount = i29;
                                                                    v5 = staticLayout2;
                                                                    charSequence9 = charSequence10;
                                                                }
                                                                f2 += c4;
                                                                float f122 = ta7Var.e.getLineLeft(i28);
                                                                float f132 = f122;
                                                                if (f2 <= i + 20) {
                                                                }
                                                                CharSequence charSequence102 = charSequence9;
                                                                if (f3 > 0.0f) {
                                                                }
                                                                this.y2 = Math.min(this.y2, f3);
                                                                i9 = 1;
                                                                ta7Var.x = (byte) (ta7Var.x | 1);
                                                                this.x2 = true;
                                                                if (!z6) {
                                                                }
                                                                z16 = z6;
                                                                f11 = Math.max(f11, f4);
                                                                float f1422 = f3 + f4;
                                                                float max222 = Math.max(f10, f1422);
                                                                i27 = Math.max(i27, (int) Math.ceil(f4));
                                                                i26 = Math.max(i26, (int) Math.ceil(f1422));
                                                                i28++;
                                                                f10 = max222;
                                                                lineCount = i29;
                                                                v5 = staticLayout2;
                                                                charSequence9 = charSequence102;
                                                            }
                                                            staticLayout = v5;
                                                            charSequence2 = charSequence9;
                                                            if (!z16) {
                                                                if (i5 == i7) {
                                                                    this.v2 = i27;
                                                                }
                                                                f10 = f11;
                                                            } else if (i5 == i7) {
                                                                this.v2 = ceil3;
                                                            }
                                                            max = Math.max(this.w2, (int) Math.ceil(f10));
                                                            this.w2 = max;
                                                            ceil3 = i26;
                                                            f = 0.0f;
                                                        } else {
                                                            staticLayout = v5;
                                                            charSequence2 = charSequence8;
                                                            f = 0.0f;
                                                            if (f7 > 0.0f) {
                                                                float min = Math.min(this.y2, f7);
                                                                this.y2 = min;
                                                                i8 = min == 0.0f ? (int) (f9 + f7) : i24;
                                                                this.x2 = size != 1;
                                                                ta7Var.x = (byte) (ta7Var.x | 1);
                                                            } else {
                                                                ta7Var.x = (byte) (ta7Var.x | 2);
                                                                i8 = i24;
                                                            }
                                                            max = Math.max(this.w2, Math.min(i, i8));
                                                            this.w2 = max;
                                                        }
                                                        if (ta7Var.Y) {
                                                            this.w2 = Math.max(max, i);
                                                        } else {
                                                            qfe qfeVar = ta7Var.P;
                                                            if (qfeVar != null) {
                                                                this.w2 = (int) Math.max(max, Math.min(qfeVar.c + nm.M(15.0f), ta7Var.e == null ? f : r5.getWidth()));
                                                            }
                                                        }
                                                        ta7Var.y.clear();
                                                        if (!this.N0 && !this.L2) {
                                                            if (ta7Var.M) {
                                                                if (ta7Var.L) {
                                                                    c3 = ta7Var.c();
                                                                }
                                                                pxa.b(null, ta7Var.e, -1, ceil3, null, ta7Var.y);
                                                            } else {
                                                                c3 = nm.M(32.0f);
                                                            }
                                                            ceil3 -= c3;
                                                            pxa.b(null, ta7Var.e, -1, ceil3, null, ta7Var.y);
                                                        }
                                                        i17 = i25;
                                                        v5 = staticLayout;
                                                        i5++;
                                                        arrayList = arrayList2;
                                                        z7 = z14;
                                                        z8 = z15;
                                                        textPaint3 = textPaint2;
                                                        charSequence8 = charSequence2;
                                                    } else {
                                                        c2 = nm.M(32.0f);
                                                    }
                                                    f8 += c2;
                                                    TextPaint textPaint42 = textPaint3;
                                                    ceil2 = (int) Math.ceil(f8);
                                                    if (ceil2 > i + 80) {
                                                    }
                                                    i7 = size - 1;
                                                    if (i5 == i7) {
                                                    }
                                                    float f92 = ceil2;
                                                    ceil3 = (int) Math.ceil(Math.max(0.0f, f7) + f92);
                                                    if (ta7Var.M) {
                                                    }
                                                    int i242 = ceil2;
                                                    int i252 = i17;
                                                    textPaint2 = textPaint42;
                                                    if (lineCount > 1) {
                                                    }
                                                    if (ta7Var.Y) {
                                                    }
                                                    ta7Var.y.clear();
                                                    if (!this.N0) {
                                                        if (ta7Var.M) {
                                                        }
                                                        ceil3 -= c3;
                                                        pxa.b(null, ta7Var.e, -1, ceil3, null, ta7Var.y);
                                                    }
                                                    i17 = i252;
                                                    v5 = staticLayout;
                                                    i5++;
                                                    arrayList = arrayList2;
                                                    z7 = z14;
                                                    z8 = z15;
                                                    textPaint3 = textPaint2;
                                                    charSequence8 = charSequence2;
                                                }
                                                i6 = i - c;
                                                boolean z152 = z8;
                                                if (size != 1) {
                                                }
                                                this.C2.add(ta7Var);
                                                lineCount = ta7Var.e.getLineCount();
                                                lineLeft = ta7Var.e.getLineLeft(lineCount - 1);
                                                if (i5 == 0) {
                                                    this.y2 = lineLeft;
                                                }
                                                float f72 = lineLeft;
                                                float f82 = ta7Var.e.getLineWidth(lineCount - 1);
                                                if (ta7Var.M) {
                                                }
                                                f82 += c2;
                                                TextPaint textPaint422 = textPaint3;
                                                ceil2 = (int) Math.ceil(f82);
                                                if (ceil2 > i + 80) {
                                                }
                                                i7 = size - 1;
                                                if (i5 == i7) {
                                                }
                                                float f922 = ceil2;
                                                ceil3 = (int) Math.ceil(Math.max(0.0f, f72) + f922);
                                                if (ta7Var.M) {
                                                }
                                                int i2422 = ceil2;
                                                int i2522 = i17;
                                                textPaint2 = textPaint422;
                                                if (lineCount > 1) {
                                                }
                                                if (ta7Var.Y) {
                                                }
                                                ta7Var.y.clear();
                                                if (!this.N0) {
                                                }
                                                i17 = i2522;
                                                v5 = staticLayout;
                                                i5++;
                                                arrayList = arrayList2;
                                                z7 = z14;
                                                z8 = z152;
                                                textPaint3 = textPaint2;
                                                charSequence8 = charSequence2;
                                            }
                                            if (this.D2) {
                                                if (this.w2 > this.T1 - nm.M(80 + ((!A5() || b4() || this.k.isThreadMessage) ? 0 : 52))) {
                                                    z5 = true;
                                                    this.E2 = z5;
                                                    return;
                                                }
                                            }
                                            z5 = false;
                                            this.E2 = z5;
                                            return;
                                        }
                                        int i30 = 0;
                                        int i31 = 0;
                                        while (i30 < ceil) {
                                            int min2 = z2 ? lineCount2 : Math.min(i16, lineCount2 - i31);
                                            int i32 = q12;
                                            int lineStart2 = v5.getLineStart(i31);
                                            int i33 = min2 + i31;
                                            int i34 = ceil;
                                            int lineEnd2 = v5.getLineEnd(i33 - 1);
                                            int i35 = lineEnd2 - 1;
                                            if (i35 >= 0) {
                                                i3 = i30;
                                                if (i35 < v5.getText().length() && v5.getText().charAt(i35) == '\n') {
                                                    i4 = lineEnd2 - 1;
                                                    if (i4 < lineStart2) {
                                                        arrayList.add(new va7(lineStart2, i4));
                                                        i31 = i33;
                                                    }
                                                    i30 = i3 + 1;
                                                    q12 = i32;
                                                    ceil = i34;
                                                }
                                            } else {
                                                i3 = i30;
                                            }
                                            i4 = lineEnd2;
                                            if (i4 < lineStart2) {
                                            }
                                            i30 = i3 + 1;
                                            q12 = i32;
                                            ceil = i34;
                                        }
                                    }
                                    i2 = q12;
                                    z4 = false;
                                    int size2 = arrayList.size();
                                    this.F2 = z4;
                                    this.G2 = z4;
                                    this.K2 = z4;
                                    this.I2 = z4;
                                    this.J2 = z4;
                                    int i172 = i2;
                                    i5 = 0;
                                    CharSequence charSequence82 = charSequence;
                                    while (i5 < arrayList.size()) {
                                    }
                                    if (this.D2) {
                                    }
                                    z5 = false;
                                    this.E2 = z5;
                                    return;
                                }
                                M2 = nm.M(15.0f);
                            }
                            i = M2 + q12;
                            int lineCount22 = v5.getLineCount();
                            int i152 = this.R1;
                            if (i152 < 50) {
                            }
                            if (Build.VERSION.SDK_INT < 24) {
                            }
                            if (z) {
                            }
                            arrayList = new ArrayList();
                            if (!(charSequence instanceof Spanned)) {
                            }
                            if (z2) {
                            }
                            i2 = q12;
                            z4 = false;
                            arrayList.add(new va7(0, v5.getText().length()));
                            int size22 = arrayList.size();
                            this.F2 = z4;
                            this.G2 = z4;
                            this.K2 = z4;
                            this.I2 = z4;
                            this.J2 = z4;
                            int i1722 = i2;
                            i5 = 0;
                            CharSequence charSequence822 = charSequence;
                            while (i5 < arrayList.size()) {
                            }
                            if (this.D2) {
                            }
                            z5 = false;
                            this.E2 = z5;
                            return;
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                            return;
                        }
                    }
                }
                f = 0.0f;
                charSequence = charSequence7;
                if (this.I2) {
                }
                i = M2 + q12;
                int lineCount222 = v5.getLineCount();
                int i1522 = this.R1;
                if (i1522 < 50) {
                }
                if (Build.VERSION.SDK_INT < 24) {
                }
                if (z) {
                }
                arrayList = new ArrayList();
                if (!(charSequence instanceof Spanned)) {
                }
                if (z2) {
                }
                i2 = q12;
                z4 = false;
                arrayList.add(new va7(0, v5.getText().length()));
                int size222 = arrayList.size();
                this.F2 = z4;
                this.G2 = z4;
                this.K2 = z4;
                this.I2 = z4;
                this.J2 = z4;
                int i17222 = i2;
                i5 = 0;
                CharSequence charSequence8222 = charSequence;
                while (i5 < arrayList.size()) {
                }
                if (this.D2) {
                }
                z5 = false;
                this.E2 = z5;
                return;
            }
            M = nm.M(32.0f);
            StaticLayout v53 = v5(charSequence7, textPaint3, q12, this.R1 < 4 ? -1.0f : 0.0f, this.P1 <= 0);
            if (this.k2) {
            }
            f = 0.0f;
            charSequence = charSequence7;
            if (this.I2) {
            }
            i = M2 + q12;
            int lineCount2222 = v53.getLineCount();
            int i15222 = this.R1;
            if (i15222 < 50) {
            }
            if (Build.VERSION.SDK_INT < 24) {
            }
            if (z) {
            }
            arrayList = new ArrayList();
            if (!(charSequence instanceof Spanned)) {
            }
            if (z2) {
            }
            i2 = q12;
            z4 = false;
            arrayList.add(new va7(0, v53.getText().length()));
            int size2222 = arrayList.size();
            this.F2 = z4;
            this.G2 = z4;
            this.K2 = z4;
            this.I2 = z4;
            this.J2 = z4;
            int i172222 = i2;
            i5 = 0;
            CharSequence charSequence82222 = charSequence;
            while (i5 < arrayList.size()) {
            }
            if (this.D2) {
            }
            z5 = false;
            this.E2 = z5;
            return;
        } catch (Exception e3) {
            tg4.g(e3, true);
            return;
        }
        q12 -= M;
        if (!(s1(this.k) instanceof TLRPC.TL_messageMediaGame)) {
        }
        CharSequence charSequence72 = this.v;
    }

    public final h1d o2() {
        TLRPC.TL_documentAttributeVideo V1;
        if (t4() && (V1 = V1(I0())) != null) {
            return V1.display_metadata;
        }
        return null;
    }

    public final boolean o3() {
        return p3(this.k);
    }

    public final boolean o4() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (s1 instanceof TLRPC.TL_messageMediaPoll) {
            return ((TLRPC.TL_messageMediaPoll) s1).poll.quiz;
        }
        return false;
    }

    public final boolean o5() {
        TLRPC.Message message = this.k;
        return p3(message) && message.ephemeralAnchorMsgId != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0() {
        boolean z;
        int i;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        TL_stories.StoryItem storyItem;
        if (this.y != null) {
            return;
        }
        j2d j2dVar = this.j3;
        if (j2dVar == null) {
            j2dVar = s1(this.k) instanceof TLRPC.TL_messageMediaWebPage ? ((TLRPC.TL_messageMediaWebPage) s1(this.k)).webpage : null;
        }
        if (j2dVar != null) {
            for (int i2 = 0; i2 < j2dVar.attributes.size(); i2++) {
                TLRPC.WebPageAttribute webPageAttribute = j2dVar.attributes.get(i2);
                if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem) != null && storyItem.caption != null) {
                    this.y = new SpannableStringBuilder(tL_webPageAttributeStory.storyItem.caption);
                    this.B1 = tL_webPageAttributeStory.storyItem.entities;
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (this.y == null) {
            if ((s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && (s1(this.k).webpage instanceof k2d) && s1(this.k).webpage.description != null) {
                this.y = Spannable.Factory.getInstance().newSpannable(s1(this.k).webpage.description);
                String str = s1(this.k).webpage.site_name;
                if (str != null) {
                    str = str.toLowerCase();
                }
                i = "instagram".equals(str) ? 1 : "twitter".equals(str) ? 2 : 0;
                if (TextUtils.isEmpty(this.y)) {
                    if (N(this.y)) {
                        try {
                            nm.c((Spannable) this.y, 1, false, true);
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                    }
                    CharSequence m = nz3.m(this.y, aje.i2.getFontMetricsInt(), false, null, 0);
                    this.y = m;
                    ArrayList arrayList = this.B1;
                    if (arrayList != null) {
                        b(m, arrayList, a4(), z, false, !z, 0);
                        P5(this.y, this.B1, aje.i2.getFontMetricsInt(), false);
                    }
                    if (i != 0) {
                        if (!(this.y instanceof Spannable)) {
                            this.y = new SpannableStringBuilder(this.y);
                        }
                        h(b4(), this.y, false, i, 0, false);
                        return;
                    }
                    return;
                }
                return;
            }
            if ((s1(this.k) instanceof TLRPC.TL_messageMediaGame) && s1(this.k).game.description != null) {
                this.y = Spannable.Factory.getInstance().newSpannable(s1(this.k).game.description);
            } else if ((s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) && s1(this.k).description != null) {
                this.y = Spannable.Factory.getInstance().newSpannable(s1(this.k).description);
            }
        }
        i = 0;
        if (TextUtils.isEmpty(this.y)) {
        }
    }

    public final int p1() {
        ft9 ft9Var = this.z2;
        if (ft9Var == null) {
            return this.v2;
        }
        ArrayList arrayList = ft9Var.h;
        ArrayList arrayList2 = ft9Var.g;
        if (arrayList2.isEmpty() || ft9Var.d || ft9Var.H()) {
            return ft9Var.C;
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((yr9) obj).b >= arrayList2.size() - 1) {
                    return ft9Var.C;
                }
            }
        }
        bs9 bs9Var = (bs9) h50.g(1, arrayList2);
        return bs9Var.w() ? ft9Var.C : bs9Var.K();
    }

    public final int p2() {
        String str;
        Integer num = this.s3;
        if (num != null) {
            return num.intValue();
        }
        if (!Y4(this.k)) {
            this.s3 = -1;
            return -1;
        }
        TLRPC.MessageMedia r1 = r1(this);
        int i = r1.video_timestamp;
        if (i != 0) {
            return i;
        }
        j2d j2dVar = r1.webpage;
        if (j2dVar != null && (str = j2dVar.url) != null) {
            try {
                int V = LaunchActivity.V(Uri.parse(str));
                this.s3 = Integer.valueOf(V);
                return V;
            } catch (Exception unused) {
            }
        }
        this.s3 = -1;
        return -1;
    }

    public final boolean p4() {
        return (l3() || D4() || !C4() || p3(this.k) || t3() || !z()) ? false : true;
    }

    public final boolean p5() {
        return q5(this.k);
    }

    public final void p6() {
        int i = this.K1;
        q6(gj7.w1(i).d, gj7.w1(i).b, null, null);
    }

    public final boolean q() {
        TLRPC.MessageMedia s1 = s1(this.k);
        if ((s1 instanceof TLRPC.TL_messageMediaToDo) && !y3(this.k)) {
            return b4() || ((TLRPC.TL_messageMediaToDo) s1).todo.others_can_complete;
        }
        return false;
    }

    public final void q0(qzc qzcVar, boolean z) {
        String str;
        String a0;
        if (qzcVar == null) {
            qzcVar = gj7.w1(this.K1).b2(Long.valueOf(E0(this.k)));
        }
        String k = qzcVar != null ? n6f.k(qzcVar, true) : "";
        try {
            if ("XTR".equals(this.k.action.currency)) {
                str = "XTR " + this.k.action.total_amount;
            } else {
                ki6 D0 = ki6.D0();
                ibc ibcVar = this.k.action;
                str = D0.p(ibcVar.total_amount, ibcVar.currency);
            }
        } catch (Exception e) {
            tg4.g(e, true);
            str = "<error>";
        }
        xa7 xa7Var = this.C;
        if (xa7Var == null || !(r1(xa7Var) instanceof TLRPC.TL_messageMediaInvoice)) {
            ibc ibcVar2 = this.k.action;
            int i = ibcVar2.subscription_until_date;
            if (i != 0) {
                long j = i;
                if (z) {
                    a0 = ki6.a0(null, null, 2131746930, k, str, ki6.x(j, false));
                    this.v = a0;
                } else {
                    a0 = ki6.a0(null, null, 2131746924, str, k, ki6.x(j, false));
                    this.v = a0;
                }
            } else if (!ibcVar2.recurring_init || z) {
                a0 = ki6.a0(null, null, 2131746928, str, k);
                this.v = a0;
            } else {
                a0 = ki6.a0(null, null, 2131746927, str, k);
                this.v = a0;
            }
        } else {
            ibc ibcVar3 = this.k.action;
            if (ibcVar3.subscription_until_date != 0) {
                xa7 xa7Var2 = this.C;
                if (z) {
                    a0 = ki6.a0(null, null, 2131746929, k, str, r1(xa7Var2).title, ki6.x(this.k.action.subscription_until_date, false));
                    this.v = a0;
                } else {
                    a0 = ki6.a0(null, null, 2131746925, str, k, r1(xa7Var2).title, ki6.x(this.k.action.subscription_until_date, false));
                    this.v = a0;
                }
            } else if (!ibcVar3.recurring_init || z) {
                a0 = ki6.a0(null, null, 2131746931, str, k, r1(this.C).title);
                this.v = a0;
            } else {
                a0 = ki6.a0(null, null, 2131746926, str, k, r1(this.C).title);
                this.v = a0;
            }
        }
        this.v = s7b.b1(a0);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0211  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int q1() {
        int M;
        Uri parse;
        String lastPathSegment;
        int M2;
        int M3;
        if (!nm.S1() || this.T == 0) {
            this.T1 = F1();
        } else {
            this.T1 = nm.M(530.0f);
        }
        this.U1 = nm.p;
        TextPaint textPaint = aje.i2;
        this.X1 = textPaint != null ? textPaint.getTextSize() : 0.0f;
        this.V1 = fna.B0;
        this.W1 = A0();
        boolean z = this.V1 && !b4();
        int M4 = this.X2 ? nm.M(71.0f) : 0;
        if (this.D2 && !this.o2) {
            M = this.T1 - nm.M(60.0f);
            if (z) {
                M = ss6.A(24.0f, this.T1, M4) - A0();
                M3 = B0() << 1;
            } else if (this.X2) {
                M3 = nm.M(64.0f);
            } else if (A5() && !b4() && !this.k.isThreadMessage) {
                M3 = nm.M(52.0f);
            }
            M -= M3;
        } else if ((s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && s1(this.k).webpage != null && "telegram_background".equals(s1(this.k).webpage.type)) {
            try {
                parse = Uri.parse(s1(this.k).webpage.url);
                lastPathSegment = parse.getLastPathSegment();
            } catch (Exception unused) {
            }
            if (parse.getQueryParameter("bg_color") != null) {
                M = nm.M(220.0f);
            } else {
                if (lastPathSegment.length() == 6 || (lastPathSegment.length() == 13 && lastPathSegment.charAt(6) == '-')) {
                    M = nm.M(200.0f);
                }
                M = 0;
            }
        } else {
            if (s1(this.k) != null && s1(this.k).webpage != null && !s1(this.k).webpage.attributes.isEmpty()) {
                int size = s1(this.k).webpage.attributes.size();
                loop0: for (int i = 0; i < size; i++) {
                    TLRPC.WebPageAttribute webPageAttribute = s1(this.k).webpage.attributes.get(i);
                    if (webPageAttribute instanceof TLRPC.TL_webPageAttributeTheme) {
                        TLRPC.TL_webPageAttributeTheme tL_webPageAttributeTheme = (TLRPC.TL_webPageAttributeTheme) webPageAttribute;
                        ArrayList<TLRPC.Document> arrayList = tL_webPageAttributeTheme.documents;
                        int size2 = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size2) {
                                if ("application/x-tgtheme-android".equals(arrayList.get(i2).mime_type)) {
                                    break loop0;
                                }
                                i2++;
                            } else if (tL_webPageAttributeTheme.settings != null) {
                            }
                        }
                        M = nm.M(200.0f);
                        break loop0;
                    }
                }
            }
            M = 0;
        }
        if (M == 0) {
            if (z) {
                int A = (ss6.A(24.0f, this.T1, M4) - A0()) - (B0() << 1);
                M = s1(this.k) instanceof TLRPC.TL_messageMediaGame ? A - nm.M(10.0f) : A;
            } else {
                boolean A5 = A5();
                int M5 = this.T1 - nm.M(this.D == 36 ? 40.0f : 80.0f);
                if (this.X2) {
                    M2 = nm.M(this.D == 36 ? 75.0f : 64.0f);
                } else {
                    if (A5 && !b4() && !this.k.isThreadMessage) {
                        M2 = nm.M(52.0f);
                    }
                    if (D5() && (this.o2 || !b4())) {
                        M5 -= nm.M((this.o2 || !b4()) ? 14.0f : 40.0f);
                    }
                    M = !(s1(this.k) instanceof TLRPC.TL_messageMediaGame) ? M5 - nm.M(10.0f) : M5;
                }
                M5 -= M2;
                if (D5()) {
                    M5 -= nm.M((this.o2 || !b4()) ? 14.0f : 40.0f);
                }
                if (!(s1(this.k) instanceof TLRPC.TL_messageMediaGame)) {
                }
            }
        }
        int i3 = this.P1;
        if (i3 < 1) {
            return M;
        }
        int i4 = this.R1;
        if (i4 <= 100) {
            return i3 - i4 < (fna.o() < 2 ? 50 : 100) ? (M2() || y3(this.k)) ? Math.min(M, (int) (this.T1 * 0.65f)) : M : M;
        }
        return M;
    }

    public final boolean q3() {
        return r3(this.k);
    }

    public final boolean q4() {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        xa7 xa7Var = this.C;
        if ((xa7Var == null || !(xa7Var.k instanceof TLRPC.TL_messageEmpty)) && (messageReplyHeader = (message = this.k).reply_to) != null) {
            return ((messageReplyHeader.reply_to_msg_id == 0 && messageReplyHeader.reply_to_random_id == 0) || (message.flags & 8) == 0) ? false : true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:1507:0x279f, code lost:
    
        if (X4(r4.document) != false) goto L1490;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1508:0x27b0, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1528:0x27ae, code lost:
    
        if ((((gfc) r5).flags & 4) != 0) goto L1490;
     */
    /* JADX WARN: Removed duplicated region for block: B:1434:0x25ae  */
    /* JADX WARN: Removed duplicated region for block: B:1452:0x2619  */
    /* JADX WARN: Removed duplicated region for block: B:1454:0x261d  */
    /* JADX WARN: Removed duplicated region for block: B:1634:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x08d5  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x08f6  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x09a3  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x09bd  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x09e6  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x09ae  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0a42  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0a66  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x0f58  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x1132  */
    /* JADX WARN: Removed duplicated region for block: B:684:0x114e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:703:0x11ab  */
    /* JADX WARN: Removed duplicated region for block: B:704:0x11c0  */
    /* JADX WARN: Removed duplicated region for block: B:720:0x1208  */
    /* JADX WARN: Removed duplicated region for block: B:721:0x1213  */
    /* JADX WARN: Removed duplicated region for block: B:811:0x1419  */
    /* JADX WARN: Removed duplicated region for block: B:831:0x14b8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x2a56  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q6(AbstractMap abstractMap, AbstractMap abstractMap2, xo6 xo6Var, xo6 xo6Var2) {
        qzc qzcVar;
        tub x0;
        boolean z;
        String str;
        char c;
        String G;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String str2;
        String p;
        boolean V;
        tub x02;
        nsc nscVar;
        String p2;
        String str3;
        tub tubVar;
        tub tubVar2;
        long j;
        String str4;
        String str5;
        TLObject tLObject;
        tub tubVar3;
        tub tubVar4;
        tub tubVar5;
        ArrayList<TLRPC.VideoSize> arrayList;
        CharSequence S5;
        int indexOf;
        SpannableStringBuilder X2;
        int i;
        TLObject tLObject2;
        cic cicVar;
        tub tubVar6;
        boolean z2;
        tub tubVar7;
        String str6;
        boolean z4;
        tub tubVar8;
        uk ukVar;
        uk ukVar2;
        tub x03;
        char c2;
        String G2;
        String L0;
        cic cicVar2 = this.k.from_id;
        if (cicVar2 instanceof tic) {
            qzcVar = l2(abstractMap, xo6Var, cicVar2.user_id);
        } else {
            if (cicVar2 instanceof pic) {
                x0 = x0(abstractMap2, xo6Var2, cicVar2.channel_id);
                qzcVar = null;
                TLObject tLObject3 = qzcVar == null ? qzcVar : x0;
                this.t2 = false;
                this.h1 = false;
                TLRPC.Message message = this.k;
                z = message instanceof TLRPC.TL_messageService;
                int i2 = this.K1;
                if (z) {
                    tub tubVar9 = x0;
                    str = "";
                    this.G0 = false;
                    String I1 = gj7.w1(i2).I1(this.k.restriction_reason);
                    if (TextUtils.isEmpty(I1)) {
                        ylc ylcVar = this.k.rich_message;
                        if (ylcVar != null) {
                            b4();
                            SpannableStringBuilder e0 = e0(ylcVar);
                            this.v = e0;
                            this.v = nm.O2(e0);
                        } else if (S3() || D4()) {
                            String str7 = this.k.message;
                            if (str7 != null) {
                                try {
                                    if (str7.length() > 200) {
                                        this.v = nm.V.matcher(this.k.message).replaceAll("\u200c");
                                    } else {
                                        this.v = nm.U.matcher(this.k.message).replaceAll("\u200c");
                                    }
                                } catch (Throwable unused) {
                                    this.v = this.k.message;
                                }
                            } else {
                                this.v = str7;
                            }
                        } else {
                            boolean z5 = s1(this.k) instanceof TLRPC.TL_messageMediaGiveaway;
                            TLRPC.Message message2 = this.k;
                            if (z5) {
                                hfc hfcVar = message2.fwd_from;
                                if (hfcVar != null) {
                                    cic cicVar3 = hfcVar.from_id;
                                    if (cicVar3 instanceof pic) {
                                        V = pe2.V(x0(abstractMap2, xo6Var2, cicVar3.channel_id));
                                        this.v = ki6.L0(!V ? 2131753437 : 2131753431);
                                    }
                                }
                                V = pe2.V(tubVar9);
                                this.v = ki6.L0(!V ? 2131753437 : 2131753431);
                            } else if (s1(message2) instanceof TLRPC.TL_messageMediaGiveawayResults) {
                                this.v = ki6.L0(2131753347);
                            } else {
                                boolean z6 = s1(this.k) instanceof TLRPC.TL_messageMediaStory;
                                TLRPC.Message message3 = this.k;
                                if (z6) {
                                    if (s1(message3).via_mention) {
                                        qzc b2 = gj7.w1(i2).b2(Long.valueOf(s1(this.k).user_id));
                                        if (b2 == null || (p = n6f.p(b2)) == null) {
                                            str2 = null;
                                        } else {
                                            StringBuilder sb = new StringBuilder();
                                            ss6.x(sb, gj7.w1(i2).S2, "/", p, "/s/");
                                            sb.append(s1(this.k).id);
                                            str2 = sb.toString();
                                        }
                                        if (str2 != null) {
                                            SpannableString spannableString = new SpannableString(str2);
                                            this.v = spannableString;
                                            spannableString.setSpan(new j3f("https://".concat(str2), new she()), 0, this.v.length(), 33);
                                        } else {
                                            this.v = str;
                                        }
                                    } else {
                                        this.v = ki6.L0(2131750461);
                                    }
                                } else if (s1(message3) instanceof TLRPC.TL_messageMediaDice) {
                                    this.v = F0();
                                } else {
                                    boolean z7 = s1(this.k) instanceof TLRPC.TL_messageMediaPoll;
                                    TLRPC.Message message4 = this.k;
                                    if (z7) {
                                        if (((TLRPC.TL_messageMediaPoll) s1(message4)).poll.quiz) {
                                            this.v = ki6.L0(2131746009);
                                        } else {
                                            this.v = ki6.L0(2131746749);
                                        }
                                    } else if (s1(message4) instanceof TLRPC.TL_messageMediaToDo) {
                                        TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) s1(this.k);
                                        osc oscVar = tL_messageMediaToDo.todo;
                                        if (oscVar == null || (tL_textWithEntities = oscVar.title) == null || tL_textWithEntities.text.isEmpty()) {
                                            this.v = ki6.L0(2131748103);
                                        } else {
                                            this.v = ki6.U(2131748101, i0(tL_messageMediaToDo.todo.title, b4()));
                                        }
                                    } else if (f5()) {
                                        this.v = ki6.L0(2131753904);
                                    } else if (s4()) {
                                        this.v = ki6.L0(2131753903);
                                    } else {
                                        boolean z8 = s1(this.k) instanceof TLRPC.TL_messageMediaPaidMedia;
                                        TLRPC.Message message5 = this.k;
                                        if (z8) {
                                            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) s1(message5);
                                            int size = tL_messageMediaPaidMedia.extended_media.size();
                                            boolean z9 = false;
                                            for (int i3 = 0; i3 < size; i3++) {
                                                efc efcVar = tL_messageMediaPaidMedia.extended_media.get(i3);
                                                if (efcVar instanceof ffc) {
                                                    TLRPC.MessageMedia messageMedia = ((ffc) efcVar).media;
                                                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                                    }
                                                    z9 = false;
                                                } else if (efcVar instanceof gfc) {
                                                }
                                                if (z9) {
                                                    break;
                                                }
                                            }
                                            if (size == 1) {
                                                G = ki6.L0(z9 ? 2131753886 : 2131753901);
                                                c = 0;
                                            } else {
                                                c = 0;
                                                G = ki6.G(size, z9 ? "Media" : "Photos", new Object[0]);
                                            }
                                            this.v = G;
                                            Object[] objArr = new Object[1];
                                            objArr[c] = G;
                                            this.v = s7b.b1(ki6.Z(2131753902, objArr));
                                        } else if (s1(message5) instanceof TLRPC.TL_messageMediaPhoto) {
                                            if (s1(this.k).ttl_seconds != 0 && !(this.k instanceof TLRPC.TL_message_secret)) {
                                                this.v = ki6.L0(2131753930);
                                            } else if (h1() != 0) {
                                                this.v = ki6.L0(2131754258);
                                            } else if (Q3()) {
                                                this.v = ki6.L0(2131753915);
                                            } else {
                                                this.v = ki6.L0(2131753901);
                                            }
                                        } else if (U4() || ((s1(this.k) instanceof TLRPC.TL_messageMediaDocument) && (((L0() instanceof TLRPC.TL_documentEmpty) || L0() == null) && s1(this.k).ttl_seconds != 0))) {
                                            if (s1(this.k).ttl_seconds != 0) {
                                                TLRPC.Message message6 = this.k;
                                                if (!(message6 instanceof TLRPC.TL_message_secret)) {
                                                    if (s1(message6).voice) {
                                                        this.v = ki6.L0(2131753882);
                                                    } else if (s1(this.k).round) {
                                                        this.v = ki6.L0(2131753893);
                                                    } else {
                                                        this.v = ki6.L0(2131753929);
                                                    }
                                                }
                                            }
                                            this.v = ki6.L0(2131753886);
                                        } else if (c5()) {
                                            this.v = ki6.L0(2131753935);
                                        } else if (t4()) {
                                            this.v = ki6.L0(2131753894);
                                        } else if ((s1(this.k) instanceof TLRPC.TL_messageMediaGeo) || (s1(this.k) instanceof TLRPC.TL_messageMediaVenue)) {
                                            this.v = ki6.L0(2131753914);
                                        } else if (s1(this.k) instanceof TLRPC.TL_messageMediaGeoLive) {
                                            this.v = ki6.L0(2131753919);
                                        } else if (s1(this.k) instanceof TLRPC.TL_messageMediaContact) {
                                            this.v = ki6.L0(2131753932);
                                            if (!TextUtils.isEmpty(s1(this.k).vcard)) {
                                                this.a2 = wa7.M(s1(this.k).vcard);
                                            }
                                        } else {
                                            boolean z10 = s1(this.k) instanceof TLRPC.TL_messageMediaGame;
                                            TLRPC.Message message7 = this.k;
                                            if (z10) {
                                                this.v = message7.message;
                                            } else {
                                                boolean z11 = s1(message7) instanceof TLRPC.TL_messageMediaInvoice;
                                                TLRPC.Message message8 = this.k;
                                                if (z11) {
                                                    this.v = s1(message8).description;
                                                } else if (s1(message8) instanceof TLRPC.TL_messageMediaUnsupported) {
                                                    this.v = ki6.L0(2131743278);
                                                } else {
                                                    boolean z12 = s1(this.k) instanceof TLRPC.TL_messageMediaWidget;
                                                    TLRPC.Message message9 = this.k;
                                                    if (z12) {
                                                        this.v = TextUtils.isEmpty(message9.message) ? ki6.L0(2131753879) : this.k.message;
                                                    } else if (s1(message9) instanceof TLRPC.TL_messageMediaDocument) {
                                                        if (F4() || V2(L0(), true)) {
                                                            String c22 = c2();
                                                            if (c22 == null || c22.length() <= 0) {
                                                                this.v = ki6.L0(2131753889);
                                                            } else {
                                                                this.v = ss6.o(c22, " ", ki6.L0(2131753889));
                                                            }
                                                        } else if (V3()) {
                                                            this.v = ki6.L0(2131753905);
                                                        } else if (D3()) {
                                                            this.v = ki6.L0(2131753924);
                                                        } else {
                                                            String D = og4.D(L0());
                                                            if (TextUtils.isEmpty(D)) {
                                                                this.v = ki6.L0(2131753928);
                                                            } else {
                                                                this.v = D;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        this.v = I1;
                        this.G0 = true;
                    }
                } else {
                    ibc ibcVar = message.action;
                    if (ibcVar != null) {
                        String str8 = "un1";
                        if (ibcVar instanceof cdc) {
                            qzc l2 = l2(abstractMap, xo6Var, ((cdc) ibcVar).new_creator_id);
                            String L02 = ki6.L0(2131754594);
                            this.v = L02;
                            CharSequence S52 = S5(L02, "un1", l2);
                            this.v = S52;
                            this.v = S5(S52, "un2", tLObject3);
                        } else if (ibcVar instanceof nbc) {
                            qzc l22 = l2(abstractMap, xo6Var, ((nbc) ibcVar).new_creator_id);
                            String L03 = ki6.L0(2131754661);
                            this.v = L03;
                            CharSequence S53 = S5(L03, "un1", tLObject3);
                            this.v = S53;
                            this.v = S5(S53, "un2", l22);
                        } else if (ibcVar instanceof bdc) {
                            qzc l23 = l2(abstractMap, xo6Var, ((bdc) ibcVar).bot_id);
                            qzc l24 = l2(abstractMap, xo6Var, this.k.peer_id.user_id);
                            String L04 = ki6.L0(2131754597);
                            this.v = L04;
                            CharSequence S54 = S5(L04, "un1", l23);
                            this.v = S54;
                            this.v = S5(S54, "un2", l24);
                        } else if (ibcVar instanceof lbc) {
                            long j2 = ((lbc) ibcVar).inviter_id;
                            qzc l25 = j2 != 0 ? l2(abstractMap, xo6Var, j2) : null;
                            if (l25 == null || n6f.D(l25)) {
                                this.v = ki6.L0(2131754663);
                            } else {
                                this.v = S5(ki6.L0(2131754664), "un1", l25);
                            }
                        } else if (ibcVar instanceof TLRPC.TL_messageActionSetSameChatWallPaper) {
                            this.U = ub2.b;
                            this.D = 10;
                            TLRPC.TL_messageActionSetSameChatWallPaper tL_messageActionSetSameChatWallPaper = (TLRPC.TL_messageActionSetSameChatWallPaper) ibcVar;
                            qzc l26 = l2(abstractMap, xo6Var, b4() ? 0L : D0());
                            ArrayList arrayList2 = new ArrayList();
                            this.p0 = arrayList2;
                            TLRPC.Document document = tL_messageActionSetSameChatWallPaper.wallpaper.document;
                            if (document != null) {
                                arrayList2.addAll(document.thumbs);
                                this.n0 = tL_messageActionSetSameChatWallPaper.wallpaper.document;
                            }
                            if (l26 != null) {
                                if (l26.id == b6f.h(i2).n) {
                                    this.v = ki6.Z(2131754559, new Object[0]);
                                } else {
                                    this.v = ki6.Z(2131754560, l26.first_name);
                                }
                            } else if (x0 != null) {
                                this.v = ki6.L0(pe2.V(x0) ? 2131754558 : 2131754553);
                            } else if (qzcVar != null) {
                                this.v = ki6.Z(2131754552, n6f.j(qzcVar));
                            }
                        } else if (ibcVar instanceof ydc) {
                            this.U = ub2.b;
                            ydc ydcVar = (ydc) ibcVar;
                            this.D = 22;
                            ArrayList arrayList3 = new ArrayList();
                            this.p0 = arrayList3;
                            TLRPC.Document document2 = ydcVar.wallpaper.document;
                            if (document2 != null) {
                                arrayList3.addAll(document2.thumbs);
                                this.n0 = ydcVar.wallpaper.document;
                            }
                            qzc l27 = l2(abstractMap, xo6Var, b4() ? 0L : D0());
                            qzc l28 = l2(abstractMap, xo6Var, D0());
                            if (l27 != null) {
                                if (l27.id != b6f.h(i2).n) {
                                    SpannableString spannableString2 = new SpannableString(n6f.j(l27));
                                    spannableString2.setSpan(new a3f(nm.o()), 0, spannableString2.length(), 33);
                                    if (ydcVar.same) {
                                        this.D = 10;
                                        L0 = ki6.L0(2131754560);
                                        this.v = L0;
                                    } else if (ydcVar.for_both) {
                                        L0 = ki6.L0(2131754556);
                                        this.v = L0;
                                    } else {
                                        L0 = ki6.L0(2131754557);
                                        this.v = L0;
                                    }
                                    this.v = nm.L2(L0, spannableString2, "%s");
                                } else if (ydcVar.same) {
                                    this.D = 10;
                                    this.v = ki6.Z(2131754559, new Object[0]);
                                } else if (!ydcVar.for_both || l28 == null) {
                                    this.v = ki6.L0(2131754555);
                                } else {
                                    this.v = ki6.L0(2131754554);
                                    SpannableString spannableString3 = new SpannableString(n6f.j(l28));
                                    spannableString3.setSpan(new a3f(nm.o()), 0, spannableString3.length(), 33);
                                    this.v = nm.L2(this.v, spannableString3, "%s");
                                }
                            } else if (x0 != null) {
                                this.v = ki6.L0(pe2.V(x0) ? 2131754558 : 2131754553);
                            } else if (qzcVar != null) {
                                this.v = ki6.Z(2131754552, n6f.j(qzcVar));
                            }
                        } else {
                            if (ibcVar instanceof xcc) {
                                xcc xccVar = (xcc) ibcVar;
                                if ((message.peer_id instanceof ric) || M4()) {
                                    this.v = ki6.Z(2131754612, ki6.W(3, xccVar.schedule_date, false));
                                } else {
                                    this.v = ki6.Z(2131754655, ki6.W(3, xccVar.schedule_date, false));
                                }
                            } else if (ibcVar instanceof wcc) {
                                int i4 = ibcVar.duration;
                                if (i4 != 0) {
                                    int i5 = i4 / 86400;
                                    if (i5 > 0) {
                                        c2 = 0;
                                        G2 = ki6.G(i5, "Days", new Object[0]);
                                    } else {
                                        c2 = 0;
                                        int i6 = i4 / 3600;
                                        if (i6 > 0) {
                                            G2 = ki6.G(i6, "Hours", new Object[0]);
                                        } else {
                                            int i7 = i4 / 60;
                                            G2 = i7 > 0 ? ki6.G(i7, "Minutes", new Object[0]) : ki6.G(i4, "Seconds", new Object[0]);
                                        }
                                    }
                                    if (!(this.k.peer_id instanceof ric) && !M4()) {
                                        Object[] objArr2 = new Object[1];
                                        objArr2[c2] = G2;
                                        this.v = ki6.Z(2131754657, objArr2);
                                    } else if (a4()) {
                                        Object[] objArr3 = new Object[1];
                                        objArr3[c2] = G2;
                                        this.v = ki6.Z(2131754615, objArr3);
                                    } else {
                                        Object[] objArr4 = new Object[1];
                                        objArr4[c2] = G2;
                                        this.v = S5(ki6.Z(2131754616, objArr4), "un1", tLObject3);
                                    }
                                } else if (!(message.peer_id instanceof ric) && !M4()) {
                                    this.v = ki6.L0(2131754656);
                                } else if (a4()) {
                                    this.v = ki6.L0(2131754610);
                                } else {
                                    this.v = S5(ki6.L0(2131754611), "un1", tLObject3);
                                }
                            } else if (ibcVar instanceof zcc) {
                                long j3 = ibcVar.user_id;
                                if (j3 == 0 && ibcVar.users.size() == 1) {
                                    j3 = this.k.action.users.get(0).longValue();
                                }
                                if (j3 != 0) {
                                    qzc l29 = l2(abstractMap, xo6Var, j3);
                                    if (a4()) {
                                        this.v = S5(ki6.L0(2131754609), "un2", l29);
                                    } else if (j3 == b6f.h(i2).e()) {
                                        this.v = S5(ki6.L0(2131754613), "un1", tLObject3);
                                    } else {
                                        CharSequence S55 = S5(ki6.L0(2131754614), "un2", l29);
                                        this.v = S55;
                                        this.v = S5(S55, "un1", tLObject3);
                                    }
                                } else if (a4()) {
                                    this.v = T5(ki6.L0(2131754609), this.k.action.users, abstractMap, xo6Var);
                                } else {
                                    CharSequence T5 = T5(ki6.L0(2131754614), this.k.action.users, abstractMap, xo6Var);
                                    this.v = T5;
                                    this.v = S5(T5, "un1", tLObject3);
                                }
                            } else if (ibcVar instanceof lcc) {
                                lcc lccVar = (lcc) ibcVar;
                                long G1 = G1(lccVar.from_id);
                                TLObject l210 = G1 > 0 ? l2(abstractMap, xo6Var, G1) : x0(abstractMap2, xo6Var2, -G1);
                                long G12 = G1(lccVar.to_id);
                                long e = b6f.h(i2).e();
                                if (G12 == e) {
                                    this.v = S5(ki6.Z(2131754496, ki6.y(lccVar.distance, 2, null)), "un1", l210);
                                } else {
                                    TLObject l211 = G12 > 0 ? l2(abstractMap, xo6Var, G12) : x0(abstractMap2, xo6Var2, -G12);
                                    int i8 = lccVar.distance;
                                    if (G1 == e) {
                                        this.v = S5(ki6.Z(2131754495, ki6.y(i8, 2, null)), "un1", l211);
                                    } else {
                                        CharSequence S56 = S5(ki6.Z(2131754497, ki6.y(i8, 2, null)), "un2", l211);
                                        this.v = S56;
                                        this.v = S5(S56, "un1", l210);
                                    }
                                }
                            } else if (ibcVar instanceof icc) {
                                this.v = ((icc) ibcVar).message;
                            } else if (ibcVar instanceof tbc) {
                                if (a4()) {
                                    this.v = ki6.L0(2131754489);
                                } else {
                                    this.v = S5(ki6.L0(2131754649), "un1", tLObject3);
                                }
                            } else if (ibcVar instanceof wbc) {
                                if (C3()) {
                                    TLRPC.Message message10 = this.k;
                                    if (message10.action.user_id == message10.from_id.user_id) {
                                        if (a4()) {
                                            this.v = ki6.L0(2131754487);
                                        } else {
                                            this.v = S5(ki6.L0(2131754598), "un1", tLObject3);
                                        }
                                    }
                                }
                                qzc l212 = l2(abstractMap, xo6Var, this.k.action.user_id);
                                if (a4()) {
                                    this.v = S5(ki6.L0(2131754488), "un2", l212);
                                } else if (this.k.action.user_id == b6f.h(i2).e()) {
                                    this.v = S5(ki6.L0(2131754599), "un1", tLObject3);
                                } else {
                                    CharSequence S57 = S5(ki6.L0(2131754600), "un2", l212);
                                    this.v = S57;
                                    this.v = S5(S57, "un1", tLObject3);
                                }
                            } else if (ibcVar instanceof jdc) {
                                jdc jdcVar = (jdc) ibcVar;
                                long n = fj3.n(jdcVar.peer);
                                TLObject l213 = n >= 0 ? l2(abstractMap, xo6Var, n) : x0(abstractMap2, xo6Var2, -n);
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(jdcVar.currency);
                                sb2.append(" ");
                                this.v = s7b.b1(S5(ki6.Z(2131754573, ss6.m(jdcVar.total_amount, ',', sb2)), "un1", l213));
                            } else {
                                boolean g = goe.g(ibcVar, uec.class, vec.class);
                                TLRPC.Message message11 = this.k;
                                vk vkVar = vk.b;
                                if (g) {
                                    String h = kt4.h(i2, fj3.n(message11.peer_id));
                                    if (h == null) {
                                        tub x04 = x0(abstractMap2, xo6Var2, -fj3.n(this.k.peer_id));
                                        if (x04 != null) {
                                            long j4 = x04.linked_monoforum_id;
                                            if (j4 != 0 && (x03 = x0(abstractMap2, xo6Var2, j4)) != null) {
                                                x04 = x03;
                                            }
                                        }
                                        h = fj3.G(null, null, x04);
                                    }
                                    String l = fj3.l(l2(abstractMap, xo6Var, fj3.n(this.k.saved_peer_id)));
                                    hd7 G5 = G5();
                                    ibc ibcVar2 = this.k.action;
                                    if (ibcVar2 instanceof uec) {
                                        boolean z13 = ((uec) ibcVar2).payer_initiated;
                                        if (G5 == null || (ukVar2 = G5.a) == null) {
                                            this.v = ki6.Z(z13 ? 2131743827 : 2131743829, l, h);
                                        } else {
                                            this.v = s7b.d1(ki6.Z(z13 ? 2131743828 : 2131743830, l, h, ukVar2.b()), ukVar2.a == vkVar);
                                        }
                                    } else if (ibcVar2 instanceof vec) {
                                        if (G5 == null || (ukVar = G5.a) == null) {
                                            this.v = ki6.Z(2131743832, h);
                                        } else {
                                            this.v = s7b.d1(ki6.Z(2131743833, h, ukVar.b()), ukVar.a == vkVar);
                                        }
                                    }
                                } else {
                                    ibc ibcVar3 = message11.action;
                                    if (ibcVar3 instanceof rbc) {
                                        long j5 = ibcVar3.user_id;
                                        if (j5 == 0 && ibcVar3.users.size() == 1) {
                                            j5 = this.k.action.users.get(0).longValue();
                                        }
                                        if (j5 != 0) {
                                            qzc l214 = l2(abstractMap, xo6Var, j5);
                                            long j6 = this.k.peer_id.channel_id;
                                            tub x05 = j6 != 0 ? x0(abstractMap2, xo6Var2, j6) : null;
                                            cic cicVar4 = this.k.from_id;
                                            if (cicVar4 == null || j5 != cicVar4.user_id) {
                                                if (a4()) {
                                                    this.v = S5(ki6.L0(2131754493), "un2", l214);
                                                } else if (j5 != b6f.h(i2).e()) {
                                                    CharSequence S58 = S5(ki6.L0(2131754687), "un2", l214);
                                                    this.v = S58;
                                                    this.v = S5(S58, "un1", tLObject3);
                                                } else if (this.k.peer_id.channel_id == 0) {
                                                    this.v = S5(ki6.L0(2131754683), "un1", tLObject3);
                                                } else if (x05 == null || !x05.megagroup) {
                                                    this.v = S5(ki6.L0(2131752463), "un1", tLObject3);
                                                } else {
                                                    this.v = S5(ki6.L0(2131748285), "un1", tLObject3);
                                                }
                                            } else if (pe2.T(x05) && !x05.megagroup) {
                                                this.h1 = true;
                                                this.v = ki6.L0(2131752322);
                                            } else if (this.k.peer_id.channel_id != 0) {
                                                if (j5 == b6f.h(i2).e()) {
                                                    this.v = ki6.L0(2131752311);
                                                } else {
                                                    this.v = S5(ki6.L0(2131754685), "un1", tLObject3);
                                                }
                                            } else if (a4()) {
                                                this.v = ki6.L0(2131754684);
                                            } else {
                                                this.v = S5(ki6.L0(2131754686), "un1", tLObject3);
                                            }
                                        } else if (a4()) {
                                            this.v = T5(ki6.L0(2131754493), this.k.action.users, abstractMap, xo6Var);
                                        } else {
                                            CharSequence T52 = T5(ki6.L0(2131754687), this.k.action.users, abstractMap, xo6Var);
                                            this.v = T52;
                                            this.v = S5(T52, "un1", tLObject3);
                                        }
                                    } else if (ibcVar3 instanceof dcc) {
                                        tub x06 = x0(abstractMap2, xo6Var2, ((dcc) ibcVar3).community_id);
                                        boolean V2 = pe2.V(x0(abstractMap2, xo6Var2, -fj3.n(this.k.peer_id)));
                                        if (a4()) {
                                            this.v = S5(ki6.L0(V2 ? 2131754601 : 2131754602), "un1", x06);
                                        } else {
                                            CharSequence S59 = S5(ki6.L0(2131754603), "un1", x06);
                                            this.v = S59;
                                            this.v = S5(S59, "un2", tLObject3);
                                        }
                                    } else if (ibcVar3 instanceof acc) {
                                        if (a4()) {
                                            this.v = ki6.L0(2131754604);
                                        } else {
                                            this.v = S5(ki6.L0(2131754606), "un1", tLObject3);
                                        }
                                    } else if (ibcVar3 instanceof qcc) {
                                        qcc qccVar = (qcc) ibcVar3;
                                        cic cicVar5 = message11.peer_id;
                                        if (cicVar5 != null) {
                                            long j7 = cicVar5.channel_id;
                                            if (j7 != 0) {
                                                tubVar8 = x0(abstractMap2, xo6Var2, j7);
                                                boolean V3 = pe2.V(tubVar8);
                                                if ((qccVar.flags & 1) == 0) {
                                                    this.v = ki6.J((int) qccVar.stars, V3 ? "BoostingStarsGiveawayJustStarted" : "BoostingStarsGiveawayJustStartedGroup", tubVar8 != null ? tubVar8.title : "");
                                                } else {
                                                    this.v = ki6.Z(V3 ? 2131753385 : 2131753384, tubVar8 != null ? tubVar8.title : "");
                                                }
                                            }
                                        }
                                        tubVar8 = null;
                                        boolean V32 = pe2.V(tubVar8);
                                        if ((qccVar.flags & 1) == 0) {
                                        }
                                    } else if (ibcVar3 instanceof bfc) {
                                        bfc bfcVar = (bfc) ibcVar3;
                                        boolean isEmpty = TextUtils.isEmpty(bfcVar.dapp_name);
                                        boolean z14 = bfcVar.declined;
                                        if (isEmpty) {
                                            this.v = ki6.L0(z14 ? 2131742357 : bfcVar.accepted ? 2131742354 : bfcVar.expires <= ConnectionsManager.getInstance(i2).getCurrentTime() ? 2131742356 : 2131742355);
                                        } else {
                                            this.v = ki6.Z(z14 ? 2131742361 : bfcVar.accepted ? 2131742358 : bfcVar.expires <= ConnectionsManager.getInstance(i2).getCurrentTime() ? 2131742360 : 2131742359, bfcVar.dapp_name);
                                        }
                                    } else if (ibcVar3 instanceof jbc) {
                                        cic cicVar6 = message11.peer_id;
                                        if (cicVar6 != null) {
                                            long j8 = cicVar6.channel_id;
                                            if (j8 != 0) {
                                                tubVar7 = x0(abstractMap2, xo6Var2, j8);
                                                boolean V4 = pe2.V(tubVar7);
                                                jbc jbcVar = (jbc) this.k.action;
                                                if (tLObject3 instanceof qzc) {
                                                    str6 = tLObject3 instanceof tub ? ((tub) tLObject3).title : "";
                                                    z4 = false;
                                                } else {
                                                    qzc qzcVar2 = (qzc) tLObject3;
                                                    z4 = n6f.D(qzcVar2);
                                                    str6 = n6f.j(qzcVar2);
                                                }
                                                if (z4) {
                                                    int i9 = jbcVar.boosts;
                                                    if (i9 <= 1) {
                                                        this.v = ki6.Z(V4 ? 2131753535 : 2131753523, str6);
                                                    } else {
                                                        this.v = ki6.G(i9, V4 ? "BoostingBoostsChannelByUserServiceMsgCount" : "BoostingBoostsGroupByUserServiceMsgCount", str6);
                                                    }
                                                } else {
                                                    int i10 = jbcVar.boosts;
                                                    if (i10 <= 1) {
                                                        this.v = ki6.L0(V4 ? 2131753532 : 2131753520);
                                                    } else {
                                                        this.v = ki6.G(i10, V4 ? "BoostingBoostsChannelByYouServiceMsgCount" : "BoostingBoostsGroupByYouServiceMsgCount", new Object[0]);
                                                    }
                                                }
                                            }
                                        }
                                        tubVar7 = null;
                                        boolean V42 = pe2.V(tubVar7);
                                        jbc jbcVar2 = (jbc) this.k.action;
                                        if (tLObject3 instanceof qzc) {
                                        }
                                        if (z4) {
                                        }
                                    } else if (ibcVar3 instanceof scc) {
                                        cic cicVar7 = message11.peer_id;
                                        if (cicVar7 != null) {
                                            long j9 = cicVar7.channel_id;
                                            if (j9 != 0) {
                                                tubVar6 = x0(abstractMap2, xo6Var2, j9);
                                                boolean V5 = pe2.V(tubVar6);
                                                scc sccVar = (scc) this.k.action;
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                                z2 = sccVar.stars;
                                                int i11 = sccVar.winners_count;
                                                if (z2) {
                                                    spannableStringBuilder.append((CharSequence) ki6.G(i11, "BoostingGiveawayServiceWinnersSelected", new Object[0]));
                                                    if (sccVar.unclaimed_count > 0) {
                                                        spannableStringBuilder.append((CharSequence) "\n");
                                                        spannableStringBuilder.append((CharSequence) ki6.G(sccVar.unclaimed_count, V5 ? "BoostingGiveawayServiceUndistributed" : "BoostingGiveawayServiceUndistributedGroup", new Object[0]));
                                                    }
                                                } else {
                                                    spannableStringBuilder.append((CharSequence) ki6.I(i11, "BoostingStarsGiveawayServiceWinnersSelected"));
                                                    if (sccVar.unclaimed_count > 0) {
                                                        spannableStringBuilder.append((CharSequence) "\n");
                                                        spannableStringBuilder.append((CharSequence) ki6.G(sccVar.unclaimed_count, V5 ? "BoostingStarsGiveawayServiceUndistributed" : "BoostingStarsGiveawayServiceUndistributedGroup", new Object[0]));
                                                    }
                                                }
                                                this.v = spannableStringBuilder;
                                            }
                                        }
                                        tubVar6 = null;
                                        boolean V52 = pe2.V(tubVar6);
                                        scc sccVar2 = (scc) this.k.action;
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                        z2 = sccVar2.stars;
                                        int i112 = sccVar2.winners_count;
                                        if (z2) {
                                        }
                                        this.v = spannableStringBuilder2;
                                    } else if (ibcVar3 instanceof sdc) {
                                        sdc sdcVar = (sdc) ibcVar3;
                                        this.v = S5(nm.X2(ki6.I((int) sdcVar.stars, "ActionStarGiveawayPrize")), "un1", x0(abstractMap2, xo6Var2, -fj3.n(sdcVar.boost_peer)));
                                    } else if (ibcVar3 instanceof cec) {
                                        cec cecVar = (cec) ibcVar3;
                                        if (cecVar.prepaid_upgrade) {
                                            i = (int) cecVar.upgrade_stars;
                                        } else {
                                            TL_stars.StarGift starGift = cecVar.gift;
                                            i = starGift != null ? (int) starGift.stars : 0;
                                            if (!cecVar.upgrade_separate) {
                                                i += (int) cecVar.upgrade_stars;
                                            }
                                        }
                                        cic cicVar8 = cecVar.peer;
                                        boolean z15 = cicVar8 != null && fj3.n(cicVar8) < 0;
                                        qzc l215 = l2(abstractMap, xo6Var, this.k.peer_id.user_id);
                                        if (!cecVar.prepaid_upgrade && (cicVar = cecVar.from_id) != null) {
                                            long n2 = fj3.n(cicVar);
                                            tLObject3 = n2 >= 0 ? l2(abstractMap, xo6Var, n2) : x0(abstractMap2, xo6Var2, -n2);
                                        }
                                        cic cicVar9 = cecVar.peer;
                                        if (cicVar9 != null) {
                                            long n3 = fj3.n(cicVar9);
                                            tLObject2 = n3 >= 0 ? l2(abstractMap, xo6Var, n3) : x0(abstractMap2, xo6Var2, -n3);
                                        } else {
                                            tLObject2 = null;
                                        }
                                        if (!cecVar.prepaid_upgrade) {
                                            if (n6f.C(D0()) && cecVar.from_id == null) {
                                                this.v = nm.X2(ki6.L0(cecVar.auction_acquired ? 2131754640 : 2131754625));
                                                this.w = ki6.L0(2131754549);
                                            } else if (z15) {
                                                SpannableStringBuilder X22 = nm.X2(ki6.I(i, "ActionGiftChannel"));
                                                this.v = X22;
                                                CharSequence S510 = S5(X22, "un1", tLObject3);
                                                this.v = S510;
                                                this.v = S5(S510, "un2", tLObject2);
                                                this.w = ki6.L0(2131754549);
                                            } else if (n6f.D(l215)) {
                                                this.v = nm.X2(ki6.L0(cecVar.auction_acquired ? 2131754640 : 2131754626));
                                                this.w = ki6.L0(2131754549);
                                            } else {
                                                boolean z16 = tLObject3 instanceof qzc;
                                                if (z16 && ((qzc) tLObject3).self && !cecVar.forceIn) {
                                                    this.v = S5(nm.X2(ki6.L0(2131754635)), "un1", l215);
                                                    TLRPC.TL_textWithEntities tL_textWithEntities2 = cecVar.message;
                                                    if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                                        this.w = ki6.L0(2131754549);
                                                    } else {
                                                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(cecVar.message.text);
                                                        a(spannableStringBuilder3, cecVar.message.entities, b4());
                                                        this.w = spannableStringBuilder3;
                                                    }
                                                } else if (z16 && n6f.C(((qzc) tLObject3).id)) {
                                                    this.v = TextUtils.replace(nm.X2(ki6.L0(2131754636)), new String[]{"un1"}, new CharSequence[]{ki6.L0(2131744378)});
                                                } else {
                                                    this.v = S5(nm.X2(ki6.L0(2131754636)), "un1", tLObject3);
                                                    TLRPC.TL_textWithEntities tL_textWithEntities3 = cecVar.message;
                                                    if (tL_textWithEntities3 == null || TextUtils.isEmpty(tL_textWithEntities3.text)) {
                                                        this.w = ki6.L0(2131754549);
                                                    } else {
                                                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(cecVar.message.text);
                                                        a(spannableStringBuilder4, cecVar.message.entities, b4());
                                                        this.w = spannableStringBuilder4;
                                                    }
                                                }
                                            }
                                        } else if ((tLObject3 instanceof qzc) && ((qzc) tLObject3).self && !cecVar.forceIn) {
                                            this.v = S5(nm.X2(ki6.L0(2131754576)), "un1", l215);
                                        } else {
                                            this.v = S5(nm.X2(ki6.L0(2131754577)), "un1", tLObject3);
                                        }
                                        int indexOf2 = this.v.toString().indexOf("un2");
                                        if (indexOf2 != -1) {
                                            this.v = SpannableStringBuilder.valueOf(this.v).replace(indexOf2, indexOf2 + 3, (CharSequence) ki6.I(i, "Gift2StarsCount"));
                                        }
                                    } else if (ibcVar3 instanceof gec) {
                                        gec gecVar = (gec) ibcVar3;
                                        qzc l216 = l2(abstractMap, xo6Var, D0());
                                        TL_stars.StarsAmount starsAmount = gecVar.resale_amount;
                                        if (starsAmount != null) {
                                            uk n4 = uk.n(starsAmount);
                                            long D0 = D0();
                                            cic cicVar10 = gecVar.from_id;
                                            if (cicVar10 != null) {
                                                D0 = fj3.n(cicVar10);
                                            }
                                            TLObject l217 = D0 >= 0 ? l2(abstractMap, xo6Var, D0) : x0(abstractMap2, xo6Var2, -D0);
                                            if (gecVar.craft) {
                                                this.v = nm.X2(ki6.L0(2131754526));
                                            } else {
                                                cic cicVar11 = gecVar.peer;
                                                if (cicVar11 != null) {
                                                    long n5 = fj3.n(cicVar11);
                                                    TLObject l218 = n5 >= 0 ? l2(abstractMap, xo6Var, n5) : x0(abstractMap2, xo6Var2, -n5);
                                                    if (n4.a == vkVar) {
                                                        X2 = nm.X2(ki6.Z(2131754516, n4.d()));
                                                        this.v = X2;
                                                    } else {
                                                        X2 = nm.X2(ki6.I((int) n4.a(), "ActionUniqueGiftResaleService"));
                                                        this.v = X2;
                                                    }
                                                    CharSequence S511 = S5(X2, "un1", l217);
                                                    this.v = S511;
                                                    this.v = S5(S511, "un2", l218);
                                                } else {
                                                    if (gecVar.from_offer) {
                                                        boolean z17 = b4() && D0() != b6f.h(i2).e();
                                                        if (n4.a == vkVar) {
                                                            this.v = nm.X2(ki6.Z(z17 ? 2131754512 : 2131754520, n4.d()));
                                                        } else {
                                                            this.v = nm.X2(ki6.I((int) n4.a(), z17 ? "ActionUniqueGiftResaleSoldOutbound" : "ActionUniqueGiftResaleOutbound"));
                                                        }
                                                    } else if (n4.a == vkVar) {
                                                        this.v = S5(nm.X2(ki6.Z(b4() ? 2131754520 : 2131754524, n4.d())), "un1", l217);
                                                    } else {
                                                        this.v = S5(nm.X2(ki6.I((int) n4.a(), b4() ? "ActionUniqueGiftResaleOutbound" : "ActionUniqueGiftResaleInbound")), "un1", l217);
                                                    }
                                                }
                                            }
                                        } else if (gecVar.upgrade) {
                                            cic cicVar12 = gecVar.peer;
                                            if (cicVar12 != null) {
                                                long n6 = fj3.n(cicVar12);
                                                this.v = S5(nm.X2(ki6.L0(2131754504)), "un1", n6 >= 0 ? l2(abstractMap, xo6Var, n6) : x0(abstractMap2, xo6Var2, -n6));
                                            } else if (n6f.D(l216)) {
                                                this.v = nm.X2(ki6.L0(2131754502));
                                            } else {
                                                this.v = S5(nm.X2(ki6.L0(b4() ? 2131754503 : 2131754505)), "un1", l216);
                                            }
                                        } else {
                                            long D02 = D0();
                                            cic cicVar13 = gecVar.from_id;
                                            if (cicVar13 != null) {
                                                D02 = fj3.n(cicVar13);
                                            }
                                            TLObject l219 = D02 >= 0 ? l2(abstractMap, xo6Var, D02) : x0(abstractMap2, xo6Var2, -D02);
                                            if (gecVar.craft) {
                                                this.v = nm.X2(ki6.L0(2131754526));
                                            } else {
                                                cic cicVar14 = gecVar.peer;
                                                if (cicVar14 != null) {
                                                    long n7 = fj3.n(cicVar14);
                                                    TLObject l220 = n7 >= 0 ? l2(abstractMap, xo6Var, n7) : x0(abstractMap2, xo6Var2, -n7);
                                                    SpannableStringBuilder X23 = nm.X2(ki6.L0(2131754506));
                                                    this.v = X23;
                                                    CharSequence S512 = S5(X23, "un1", l219);
                                                    this.v = S512;
                                                    this.v = S5(S512, "un2", l220);
                                                } else if (gecVar.assigned) {
                                                    StringBuilder sb3 = new StringBuilder();
                                                    sb3.append(gecVar.gift.title);
                                                    sb3.append(" #");
                                                    this.v = S5(nm.X2(ki6.Z(2131754507, ss6.m(gecVar.gift.num, ',', sb3))), "un1", l219);
                                                } else {
                                                    this.v = S5(nm.X2(ki6.L0(b4() ? 2131754508 : 2131754509)), "un1", l219);
                                                }
                                            }
                                        }
                                    } else {
                                        tub tubVar10 = x0;
                                        if (ibcVar3 instanceof occ) {
                                            if (tLObject3 instanceof qzc) {
                                                qzc qzcVar3 = (qzc) tLObject3;
                                                if (qzcVar3.self) {
                                                    S5 = S5(nm.X2(ki6.L0(2131754635)), "un1", l2(abstractMap, xo6Var, message11.peer_id.user_id));
                                                    this.v = S5;
                                                } else if (n6f.C(qzcVar3.id)) {
                                                    S5 = TextUtils.replace(nm.X2(ki6.L0(2131754636)), new String[]{"un1"}, new CharSequence[]{ki6.L0(2131744378)});
                                                    this.v = S5;
                                                }
                                                indexOf = S5.toString().indexOf("un2");
                                                if (indexOf != -1) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(this.v);
                                                    ck0 h2 = ck0.h();
                                                    ibc ibcVar4 = this.k.action;
                                                    String e2 = h2.e(ibcVar4.amount, ibcVar4.currency);
                                                    if ((this.k.action.flags & 1) != 0) {
                                                        e2 = String.format("%.2f", Double.valueOf(r4.cryptoAmount * 1.0E-9d)) + " " + this.k.action.cryptoCurrency + " (~ " + ((Object) e2) + ")";
                                                    }
                                                    this.v = valueOf.replace(indexOf, indexOf + 3, (CharSequence) e2);
                                                }
                                            }
                                            S5 = S5(nm.X2(ki6.L0(2131754636)), "un1", tLObject3);
                                            this.v = S5;
                                            indexOf = S5.toString().indexOf("un2");
                                            if (indexOf != -1) {
                                            }
                                        } else if ((ibcVar3 instanceof mcc) && ((mcc) ibcVar3).boost_peer != null) {
                                            this.v = ki6.L0(2131753265);
                                        } else if (goe.g(ibcVar3, ncc.class, mcc.class, pcc.class)) {
                                            if ((tLObject3 instanceof qzc) && ((qzc) tLObject3).self) {
                                                this.v = S5(nm.X2(ki6.L0(2131754635)), "un1", l2(abstractMap, xo6Var, this.k.peer_id.user_id));
                                            } else if (this.k.action instanceof pcc) {
                                                this.v = nm.X2(ki6.L0(2131754618));
                                            } else {
                                                this.v = S5(nm.X2(ki6.L0(2131754636)), "un1", tLObject3);
                                            }
                                            int indexOf3 = this.v.toString().indexOf("un2");
                                            if (indexOf3 != -1) {
                                                SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(this.v);
                                                ck0 h3 = ck0.h();
                                                ibc ibcVar5 = this.k.action;
                                                String e3 = h3.e(ibcVar5.amount, ibcVar5.currency);
                                                if ((this.k.action.flags & 1) != 0) {
                                                    e3 = String.format("%.2f", Double.valueOf(r4.cryptoAmount * 1.0E-9d)) + " " + this.k.action.cryptoCurrency + " (~ " + ((Object) e3) + ")";
                                                }
                                                this.v = valueOf2.replace(indexOf3, indexOf3 + 3, (CharSequence) e3);
                                            }
                                            this.v = s7b.b1(this.v);
                                        } else {
                                            TLRPC.Message message12 = this.k;
                                            ibc ibcVar6 = message12.action;
                                            if (ibcVar6 instanceof rec) {
                                                if (b4()) {
                                                    this.v = ki6.L0(2131754483);
                                                } else {
                                                    this.v = S5(nm.X2(ki6.L0(2131754543)), "un1", tLObject3);
                                                }
                                            } else if (ibcVar6 instanceof sec) {
                                                TLRPC.Photo photo = ibcVar6.photo;
                                                if (photo == null || (arrayList = photo.video_sizes) == null || arrayList.isEmpty()) {
                                                    this.v = ki6.L0(2131754540);
                                                } else {
                                                    this.v = ki6.L0(2131754536);
                                                }
                                            } else if (ibcVar6 instanceof ybc) {
                                                cic cicVar15 = message12.peer_id;
                                                if (cicVar15 != null) {
                                                    long j10 = cicVar15.channel_id;
                                                    if (j10 != 0) {
                                                        tubVar5 = x0(abstractMap2, xo6Var2, j10);
                                                        if (pe2.T(tubVar5) || tubVar5.megagroup) {
                                                            if (a4()) {
                                                                if (V4()) {
                                                                    this.v = S5(ki6.L0(2131754658), "un1", tLObject3);
                                                                } else {
                                                                    this.v = S5(ki6.L0(2131754660), "un1", tLObject3);
                                                                }
                                                            } else if (V4()) {
                                                                this.v = ki6.L0(2131754490);
                                                            } else {
                                                                this.v = ki6.L0(2131754492);
                                                            }
                                                        } else if (V4()) {
                                                            this.v = ki6.L0(2131754652);
                                                        } else {
                                                            this.v = ki6.L0(2131754654);
                                                        }
                                                    }
                                                }
                                                tubVar5 = null;
                                                if (pe2.T(tubVar5)) {
                                                }
                                                if (a4()) {
                                                }
                                            } else if (ibcVar6 instanceof zbc) {
                                                cic cicVar16 = message12.peer_id;
                                                if (cicVar16 != null) {
                                                    long j11 = cicVar16.channel_id;
                                                    if (j11 != 0) {
                                                        tubVar4 = x0(abstractMap2, xo6Var2, j11);
                                                        if (!pe2.T(tubVar4) && !tubVar4.megagroup) {
                                                            this.v = ki6.L0(2131754653).replace("un2", this.k.action.title);
                                                        } else if (a4()) {
                                                            this.v = S5(ki6.L0(2131754659).replace("un2", this.k.action.title), "un1", tLObject3);
                                                        } else {
                                                            this.v = ki6.L0(2131754491).replace("un2", this.k.action.title);
                                                        }
                                                    }
                                                }
                                                tubVar4 = null;
                                                if (!pe2.T(tubVar4)) {
                                                }
                                                if (a4()) {
                                                }
                                            } else if (ibcVar6 instanceof vbc) {
                                                cic cicVar17 = message12.peer_id;
                                                if (cicVar17 != null) {
                                                    long j12 = cicVar17.channel_id;
                                                    if (j12 != 0) {
                                                        tubVar3 = x0(abstractMap2, xo6Var2, j12);
                                                        if (!pe2.T(tubVar3) && !tubVar3.megagroup) {
                                                            this.v = ki6.L0(2131754651);
                                                        } else if (a4()) {
                                                            this.v = S5(ki6.L0(2131754572), "un1", tLObject3);
                                                        } else {
                                                            this.v = ki6.L0(2131754486);
                                                        }
                                                    }
                                                }
                                                tubVar3 = null;
                                                if (!pe2.T(tubVar3)) {
                                                }
                                                if (a4()) {
                                                }
                                            } else if (!(ibcVar6 instanceof TLRPC.TL_messageActionTTLChange)) {
                                                String str9 = ", ";
                                                if (ibcVar6 instanceof tdc) {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    ArrayList<cic> arrayList5 = ((tdc) this.k.action).peers;
                                                    int size2 = arrayList5.size();
                                                    int i12 = 0;
                                                    int i13 = 0;
                                                    int i14 = 0;
                                                    int i15 = 0;
                                                    while (i15 < size2) {
                                                        cic cicVar18 = arrayList5.get(i15);
                                                        i15++;
                                                        cic cicVar19 = cicVar18;
                                                        ArrayList<cic> arrayList6 = arrayList5;
                                                        boolean z18 = cicVar19 instanceof tic;
                                                        if (z18) {
                                                            str4 = str9;
                                                            str5 = str8;
                                                            tLObject = gj7.w1(i2).b2(Long.valueOf(cicVar19.user_id));
                                                            if (tLObject == null) {
                                                                tLObject = l2(abstractMap, xo6Var, cicVar19.user_id);
                                                            }
                                                        } else {
                                                            str4 = str9;
                                                            str5 = str8;
                                                            if (cicVar19 instanceof ric) {
                                                                tLObject = gj7.w1(i2).O0(Long.valueOf(cicVar19.chat_id));
                                                                if (tLObject == null) {
                                                                    tLObject = x0(abstractMap2, xo6Var2, cicVar19.chat_id);
                                                                }
                                                            } else if (cicVar19 instanceof pic) {
                                                                tLObject = gj7.w1(i2).O0(Long.valueOf(cicVar19.channel_id));
                                                                if (tLObject == null) {
                                                                    tLObject = x0(abstractMap2, xo6Var2, cicVar19.channel_id);
                                                                }
                                                            } else {
                                                                tLObject = null;
                                                            }
                                                        }
                                                        if (z18) {
                                                            i12++;
                                                        } else if (cicVar19 instanceof ric) {
                                                            i14++;
                                                        } else {
                                                            i13++;
                                                        }
                                                        if (tLObject != null) {
                                                            arrayList4.add(tLObject);
                                                        }
                                                        arrayList5 = arrayList6;
                                                        str8 = str5;
                                                        str9 = str4;
                                                    }
                                                    String str10 = str9;
                                                    String str11 = str8;
                                                    if (i12 > 0 && i12 != arrayList4.size()) {
                                                        this.v = ki6.J0(i12, "ActionRequestedPeerUserPlural");
                                                    } else if (i13 > 0 && i13 != arrayList4.size()) {
                                                        this.v = ki6.J0(i13, "ActionRequestedPeerChannelPlural");
                                                    } else if (i14 <= 0 || i14 == arrayList4.size()) {
                                                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                                                        int i16 = 0;
                                                        while (i16 < arrayList4.size()) {
                                                            String str12 = str11;
                                                            spannableStringBuilder5.append(S5(str12, str12, (TLObject) arrayList4.get(i16)));
                                                            String str13 = str10;
                                                            if (i16 < arrayList4.size() - 1) {
                                                                spannableStringBuilder5.append((CharSequence) str13);
                                                            }
                                                            i16++;
                                                            str11 = str12;
                                                            str10 = str13;
                                                        }
                                                        this.v = nm.L2(ki6.L0(2131754571), spannableStringBuilder5, str11);
                                                    } else {
                                                        this.v = ki6.J0(i14, "ActionRequestedPeerChatPlural");
                                                    }
                                                    qzc b22 = gj7.w1(i2).b2(Long.valueOf(D0()));
                                                    if (b22 == null) {
                                                        b22 = l2(abstractMap, xo6Var, D0());
                                                    }
                                                    this.v = S5(this.v, "un2", b22);
                                                } else if (ibcVar6 instanceof aec) {
                                                    aec aecVar = (aec) ibcVar6;
                                                    cic cicVar20 = message12.peer_id;
                                                    if (cicVar20 != null) {
                                                        long j13 = cicVar20.channel_id;
                                                        if (j13 != 0) {
                                                            tubVar2 = x0(abstractMap2, xo6Var2, j13);
                                                            if (tubVar2 != null || tubVar2.megagroup) {
                                                                j = aecVar.auto_setting_from;
                                                                if (j == 0) {
                                                                    this.t2 = true;
                                                                    if (j == b6f.h(i2).n) {
                                                                        this.v = nm.X2(ki6.Z(2131753813, ki6.c0(aecVar.period)));
                                                                    } else {
                                                                        TLObject tLObject4 = xo6Var != null ? (TLObject) xo6Var.f(aecVar.auto_setting_from) : null;
                                                                        if (tLObject4 == null && abstractMap != null) {
                                                                            tLObject4 = (TLObject) abstractMap.get(Long.valueOf(aecVar.auto_setting_from));
                                                                        }
                                                                        if (tLObject4 == null && abstractMap2 != null) {
                                                                            tLObject4 = (TLObject) abstractMap2.get(Long.valueOf(aecVar.auto_setting_from));
                                                                        }
                                                                        if (tLObject4 == null) {
                                                                            tLObject4 = aecVar.auto_setting_from > 0 ? gj7.w1(i2).b2(Long.valueOf(aecVar.auto_setting_from)) : gj7.w1(i2).O0(Long.valueOf(-aecVar.auto_setting_from));
                                                                        }
                                                                        if (tLObject4 != null) {
                                                                            tLObject3 = tLObject4;
                                                                        }
                                                                        this.v = S5(nm.X2(ki6.Z(2131753814, ki6.c0(aecVar.period))), "un1", tLObject3);
                                                                    }
                                                                } else if (aecVar.period != 0) {
                                                                    boolean a4 = a4();
                                                                    int i17 = aecVar.period;
                                                                    if (a4) {
                                                                        this.v = ki6.Z(2131754530, ki6.c0(i17));
                                                                    } else {
                                                                        this.v = S5(ki6.Z(2131754534, ki6.c0(i17)), "un1", tLObject3);
                                                                    }
                                                                } else if (a4()) {
                                                                    this.v = ki6.L0(2131754529);
                                                                } else {
                                                                    this.v = S5(ki6.L0(2131754531), "un1", tLObject3);
                                                                }
                                                            } else {
                                                                int i18 = aecVar.period;
                                                                if (i18 != 0) {
                                                                    this.v = ki6.Z(2131754533, ki6.c0(i18));
                                                                } else {
                                                                    this.v = ki6.L0(2131754532);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    tubVar2 = null;
                                                    if (tubVar2 != null) {
                                                    }
                                                    j = aecVar.auto_setting_from;
                                                    if (j == 0) {
                                                    }
                                                } else if (ibcVar6 instanceof TLRPC.TL_messageActionLoginUnknownLocation) {
                                                    long j14 = message12.date * 1000;
                                                    String valueOf3 = (ki6.D0().o0() == null || ki6.D0().B0() == null) ? String.valueOf(this.k.date) : ki6.Z(2131742129, ki6.D0().B0().format(j14), ki6.D0().o0().format(j14));
                                                    qzc f = b6f.h(i2).f();
                                                    if (f == null) {
                                                        f = l2(abstractMap, xo6Var, this.k.peer_id.user_id);
                                                    }
                                                    String j15 = f != null ? n6f.j(f) : "";
                                                    ibc ibcVar7 = this.k.action;
                                                    this.v = ki6.Z(2131747492, j15, valueOf3, ibcVar7.title, ibcVar7.address);
                                                } else if ((ibcVar6 instanceof TLRPC.TL_messageActionUserJoined) || (ibcVar6 instanceof hcc)) {
                                                    str = "";
                                                    this.v = ki6.Z(2131747612, n6f.r(qzcVar));
                                                } else if (ibcVar6 instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                                                    this.v = ki6.Z(2131747611, n6f.r(qzcVar));
                                                } else if (ibcVar6 instanceof TLRPC.TL_messageEncryptedAction) {
                                                    TLRPC.DecryptedMessageAction decryptedMessageAction = ibcVar6.encryptedAction;
                                                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) {
                                                        if (a4()) {
                                                            this.v = ki6.L0(2131754527);
                                                        } else {
                                                            this.v = S5(ki6.L0(2131754528), "un1", tLObject3);
                                                        }
                                                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) {
                                                        TLRPC.TL_decryptedMessageActionSetMessageTTL tL_decryptedMessageActionSetMessageTTL = (TLRPC.TL_decryptedMessageActionSetMessageTTL) decryptedMessageAction;
                                                        if (tL_decryptedMessageActionSetMessageTTL.ttl_seconds != 0) {
                                                            if (a4()) {
                                                                this.v = ki6.Z(2131748224, ki6.c0(tL_decryptedMessageActionSetMessageTTL.ttl_seconds));
                                                            } else {
                                                                this.v = ki6.Z(2131748225, n6f.j(qzcVar), ki6.c0(tL_decryptedMessageActionSetMessageTTL.ttl_seconds));
                                                            }
                                                        } else if (a4()) {
                                                            this.v = ki6.L0(2131748222);
                                                        } else {
                                                            this.v = ki6.Z(2131748223, n6f.j(qzcVar));
                                                        }
                                                    }
                                                } else if (ibcVar6 instanceof udc) {
                                                    if (a4()) {
                                                        this.v = ki6.L0(2131754527);
                                                    } else {
                                                        this.v = S5(ki6.L0(2131754528), "un1", tLObject3);
                                                    }
                                                } else if (ibcVar6 instanceof TLRPC.TL_messageActionCreatedBroadcastList) {
                                                    this.v = ki6.L0(2131742184);
                                                } else if (ibcVar6 instanceof obc) {
                                                    cic cicVar21 = message12.peer_id;
                                                    if (cicVar21 != null) {
                                                        long j16 = cicVar21.channel_id;
                                                        if (j16 != 0) {
                                                            tubVar = x0(abstractMap2, xo6Var2, j16);
                                                            if (pe2.T(tubVar) || !tubVar.megagroup) {
                                                                this.v = ki6.L0(2131754650);
                                                            } else {
                                                                this.v = ki6.L0(2131754648);
                                                            }
                                                        }
                                                    }
                                                    tubVar = null;
                                                    if (pe2.T(tubVar)) {
                                                    }
                                                    this.v = ki6.L0(2131754650);
                                                } else if (ibcVar6 instanceof ecc) {
                                                    this.v = ki6.L0(2131754596);
                                                } else if (ibcVar6 instanceof pbc) {
                                                    this.v = ki6.L0(2131754596);
                                                } else if (ibcVar6 instanceof pdc) {
                                                    r0(qzcVar == null ? x0(abstractMap2, xo6Var2, message12.peer_id.channel_id) : null, qzcVar);
                                                } else if (ibcVar6 instanceof ycc) {
                                                    this.v = ki6.L0(2131748936);
                                                } else if (ibcVar6 instanceof yec) {
                                                    this.v = ki6.L0(2131743472);
                                                    yec yecVar = (yec) this.k.action;
                                                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                                                    tL_forumTopic.icon_emoji_id = yecVar.icon_emoji_id;
                                                    tL_forumTopic.title = yecVar.title;
                                                    tL_forumTopic.icon_color = yecVar.icon_color;
                                                    this.w = nm.L2(ki6.L0(2131743450), kt4.j(tL_forumTopic, null, null), "%s");
                                                } else if (ibcVar6 instanceof zec) {
                                                    zec zecVar = (zec) ibcVar6;
                                                    if (qzcVar != null) {
                                                        str3 = hx2.o(qzcVar.first_name, qzcVar.last_name);
                                                    } else if (tubVar10 != null) {
                                                        str3 = tubVar10.title;
                                                        qzcVar = tubVar10;
                                                    } else {
                                                        str3 = null;
                                                        qzcVar = null;
                                                    }
                                                    String trim = str3 != null ? str3.trim() : "DELETED";
                                                    ibc ibcVar8 = this.k.action;
                                                    int i19 = ibcVar8.flags;
                                                    if ((i19 & 8) > 0) {
                                                        if (((zec) ibcVar8).hidden) {
                                                            this.v = S5(ki6.L0(2131743468), "%s", qzcVar);
                                                            this.w = ki6.L0(2131743469);
                                                        } else {
                                                            this.v = S5(ki6.L0(2131743454), "%s", qzcVar);
                                                            this.w = ki6.L0(2131743455);
                                                        }
                                                    } else if ((i19 & 4) > 0) {
                                                        if (((zec) ibcVar8).closed) {
                                                            this.v = S5(ki6.L0(2131743475), "%s", qzcVar);
                                                            this.w = ki6.L0(2131743476);
                                                        } else {
                                                            this.v = S5(ki6.L0(2131743456), "%s", qzcVar);
                                                            this.w = ki6.L0(2131743457);
                                                        }
                                                    } else if ((i19 & 2) != 0) {
                                                        int i20 = i19 & 1;
                                                        Drawable[] drawableArr = this.j2;
                                                        if (i20 != 0) {
                                                            TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                                                            tL_forumTopic2.icon_emoji_id = zecVar.icon_emoji_id;
                                                            tL_forumTopic2.title = zecVar.title;
                                                            tL_forumTopic2.icon_color = ht4.k[0];
                                                            CharSequence j17 = kt4.j(tL_forumTopic2, null, drawableArr);
                                                            this.v = nm.L2(nm.L2(ki6.L0(2131743478), trim, "%1$s"), j17, "%2$s");
                                                            this.w = ki6.L0(2131743460);
                                                            this.x = nm.L2(ki6.L0(2131743477), j17, "%s");
                                                        } else {
                                                            TLRPC.TL_forumTopic tL_forumTopic3 = new TLRPC.TL_forumTopic();
                                                            tL_forumTopic3.icon_emoji_id = zecVar.icon_emoji_id;
                                                            str = "";
                                                            tL_forumTopic3.title = str;
                                                            tL_forumTopic3.icon_color = ht4.k[0];
                                                            CharSequence j18 = kt4.j(tL_forumTopic3, null, drawableArr);
                                                            this.v = nm.L2(nm.L2(ki6.L0(2131743466), trim, "%1$s"), j18, "%2$s");
                                                            this.w = ki6.L0(2131743467);
                                                            this.x = nm.L2(ki6.L0(2131743465), j18, "%s");
                                                        }
                                                    } else {
                                                        str = "";
                                                        if ((i19 & 1) != 0) {
                                                            this.v = nm.L2(nm.L2(ki6.L0(2131743459), trim, "%1$s"), zecVar.title, "%2$s");
                                                            this.w = ki6.L0(2131743460);
                                                            this.x = nm.L2(ki6.L0(2131743458), zecVar.title, "%s");
                                                        }
                                                    }
                                                } else {
                                                    str = "";
                                                    if (ibcVar6 instanceof kcc) {
                                                        n0(qzcVar);
                                                    } else if (ibcVar6 instanceof gcc) {
                                                        gcc gccVar = (gcc) ibcVar6;
                                                        if (b4()) {
                                                            this.v = ki6.L0(2131751749);
                                                        } else if (gccVar.missed) {
                                                            this.v = ki6.L0(2131751753);
                                                        } else {
                                                            this.v = ki6.L0(2131751754);
                                                        }
                                                        int i21 = gccVar.duration;
                                                        if (i21 > 0) {
                                                            String o = ki6.o(i21);
                                                            String Z = ki6.Z(2131752550, this.v, o);
                                                            this.v = Z;
                                                            String str14 = Z.toString();
                                                            int indexOf4 = str14.indexOf(o);
                                                            if (indexOf4 != -1) {
                                                                SpannableString spannableString4 = new SpannableString(this.v);
                                                                int length = o.length() + indexOf4;
                                                                if (indexOf4 > 0 && str14.charAt(indexOf4 - 1) == '(') {
                                                                    indexOf4--;
                                                                }
                                                                if (length < str14.length() && str14.charAt(length) == ')') {
                                                                    length++;
                                                                }
                                                                spannableString4.setSpan(new a3f(Typeface.DEFAULT), indexOf4, length, 0);
                                                                this.v = spannableString4;
                                                            }
                                                        }
                                                    } else if (ibcVar6 instanceof odc) {
                                                        odc odcVar = (odc) ibcVar6;
                                                        boolean z19 = odcVar.reason instanceof bjc;
                                                        if (C3() && this.k.from_id.user_id == b6f.h(i2).e()) {
                                                            boolean z20 = odcVar.video;
                                                            if (z19) {
                                                                if (z20) {
                                                                    this.v = ki6.L0(2131752551);
                                                                } else {
                                                                    this.v = ki6.L0(2131752558);
                                                                }
                                                            } else if (z20) {
                                                                this.v = ki6.L0(2131752552);
                                                            } else {
                                                                this.v = ki6.L0(2131752559);
                                                            }
                                                        } else if (!z19) {
                                                            boolean z21 = odcVar.reason instanceof yic;
                                                            boolean z22 = odcVar.video;
                                                            if (z21) {
                                                                if (z22) {
                                                                    this.v = ki6.L0(2131752554);
                                                                } else {
                                                                    this.v = ki6.L0(2131752561);
                                                                }
                                                            } else if (z22) {
                                                                this.v = ki6.L0(2131752556);
                                                            } else {
                                                                this.v = ki6.L0(2131752563);
                                                            }
                                                        } else if (odcVar.video) {
                                                            this.v = ki6.L0(2131752553);
                                                        } else {
                                                            this.v = ki6.L0(2131752560);
                                                        }
                                                        int i22 = odcVar.duration;
                                                        if (i22 > 0) {
                                                            String o2 = ki6.o(i22);
                                                            String Z2 = ki6.Z(2131752550, this.v, o2);
                                                            this.v = Z2;
                                                            String str15 = Z2.toString();
                                                            int indexOf5 = str15.indexOf(o2);
                                                            if (indexOf5 != -1) {
                                                                SpannableString spannableString5 = new SpannableString(this.v);
                                                                int length2 = o2.length() + indexOf5;
                                                                if (indexOf5 > 0 && str15.charAt(indexOf5 - 1) == '(') {
                                                                    indexOf5--;
                                                                }
                                                                if (length2 < str15.length() && str15.charAt(length2) == ')') {
                                                                    length2++;
                                                                }
                                                                spannableString5.setSpan(new a3f(Typeface.DEFAULT), indexOf5, length2, 0);
                                                                this.v = spannableString5;
                                                            }
                                                        }
                                                    } else if (ibcVar6 instanceof kdc) {
                                                        q0(l2(abstractMap, xo6Var, D0()), false);
                                                    } else if (ibcVar6 instanceof ldc) {
                                                        q0(l2(abstractMap, xo6Var, D0()), true);
                                                    } else {
                                                        boolean z23 = ibcVar6 instanceof kbc;
                                                        if (z23) {
                                                            kbc kbcVar = (kbc) ibcVar6;
                                                            String str16 = kbcVar.domain;
                                                            iqb iqbVar = kbcVar.app;
                                                            if (kbcVar.from_request) {
                                                                this.v = ki6.L0(2131754679);
                                                            } else if (iqbVar != null) {
                                                                String str17 = iqbVar.title;
                                                                if (str17 == null) {
                                                                    str17 = str;
                                                                }
                                                                String L05 = ki6.L0(2131754680);
                                                                int indexOf6 = L05.indexOf("%1$s");
                                                                SpannableString spannableString6 = new SpannableString(String.format(L05, str17));
                                                                qzc l221 = l2(abstractMap, xo6Var, D0());
                                                                if (indexOf6 >= 0 && l221 != null && (p2 = n6f.p(l221)) != null) {
                                                                    StringBuilder sb4 = new StringBuilder("https://");
                                                                    ss6.x(sb4, gj7.w1(i2).S2, "/", p2, "/");
                                                                    sb4.append(iqbVar.short_name);
                                                                    spannableString6.setSpan(new i3f(sb4.toString()), indexOf6, str17.length() + indexOf6, 33);
                                                                }
                                                                this.v = spannableString6;
                                                            } else {
                                                                if (str16 == null) {
                                                                    str16 = str;
                                                                }
                                                                String L06 = ki6.L0(2131754681);
                                                                int indexOf7 = L06.indexOf("%1$s");
                                                                SpannableString spannableString7 = new SpannableString(String.format(L06, str16));
                                                                if (indexOf7 >= 0 && !TextUtils.isEmpty(str16)) {
                                                                    spannableString7.setSpan(new i3f("http://".concat(str16)), indexOf7, str16.length() + indexOf7, 33);
                                                                }
                                                                this.v = spannableString7;
                                                            }
                                                        } else if ((ibcVar6 instanceof TLRPC.TL_messageActionAttachMenuBotAllowed) || (z23 && ((kbc) ibcVar6).attach_menu)) {
                                                            this.v = ki6.L0(2131754682);
                                                        } else if (ibcVar6 instanceof vdc) {
                                                            vdc vdcVar = (vdc) ibcVar6;
                                                            StringBuilder sb5 = new StringBuilder();
                                                            int size3 = vdcVar.types.size();
                                                            for (int i23 = 0; i23 < size3; i23++) {
                                                                rnc rncVar = vdcVar.types.get(i23);
                                                                if (sb5.length() > 0) {
                                                                    sb5.append(", ");
                                                                }
                                                                if (rncVar == rnc.s) {
                                                                    sb5.append(ki6.L0(2131754669));
                                                                } else if (rncVar == rnc.d) {
                                                                    sb5.append(ki6.L0(2131754675));
                                                                } else if (rncVar == rnc.a) {
                                                                    sb5.append(ki6.L0(2131754678));
                                                                } else if (rncVar == rnc.r) {
                                                                    sb5.append(ki6.L0(2131754674));
                                                                } else if (rncVar == rnc.h) {
                                                                    sb5.append(ki6.L0(2131754671));
                                                                } else if (rncVar == rnc.c) {
                                                                    sb5.append(ki6.L0(2131754676));
                                                                } else if (rncVar == rnc.e) {
                                                                    sb5.append(ki6.L0(2131754673));
                                                                } else if (rncVar == rnc.y) {
                                                                    sb5.append(ki6.L0(2131754666));
                                                                } else if (rncVar == rnc.b) {
                                                                    sb5.append(ki6.L0(2131754677));
                                                                } else if (rncVar == rnc.w) {
                                                                    sb5.append(ki6.L0(2131754668));
                                                                } else if (rncVar == rnc.f) {
                                                                    sb5.append(ki6.L0(2131754672));
                                                                } else if (rncVar == rnc.n) {
                                                                    sb5.append(ki6.L0(2131754670));
                                                                } else if (rncVar == rnc.x) {
                                                                    sb5.append(ki6.L0(2131754667));
                                                                }
                                                            }
                                                            cic cicVar22 = this.k.peer_id;
                                                            this.v = ki6.Z(2131754665, n6f.j(cicVar22 != null ? l2(abstractMap, xo6Var, cicVar22.user_id) : null), sb5.toString());
                                                        } else if (ibcVar6 instanceof cfc) {
                                                            this.v = ki6.Z(2131754662, ((cfc) ibcVar6).text);
                                                        } else if (ibcVar6 instanceof wdc) {
                                                            uwb uwbVar = ((wdc) ibcVar6).theme;
                                                            CharSequence f2 = goe.f(uwbVar);
                                                            if (f2 != null && (uwbVar instanceof wwb)) {
                                                                CharSequence spannableStringBuilder6 = new SpannableStringBuilder(f2);
                                                                goe.e(((wwb) uwbVar).gift);
                                                                f2 = spannableStringBuilder6;
                                                            }
                                                            String j19 = n6f.j(qzcVar);
                                                            boolean z24 = qzcVar == null && tubVar10 != null;
                                                            if (z24) {
                                                                j19 = tubVar10.title;
                                                            }
                                                            boolean D2 = n6f.D(qzcVar);
                                                            if (TextUtils.isEmpty(f2)) {
                                                                this.v = D2 ? ki6.U(2131752124, new Object[0]) : ki6.U(z24 ? 2131752211 : 2131752125, j19, f2);
                                                            } else {
                                                                this.v = D2 ? ki6.U(2131752127, f2) : ki6.U(z24 ? 2131752212 : 2131752128, j19, f2);
                                                            }
                                                        } else if (ibcVar6 instanceof ccc) {
                                                            if (n6f.D(qzcVar)) {
                                                                this.v = pe2.U(i2, this.k.peer_id.channel_id) ? ki6.L0(2131745735) : ki6.L0(2131745731);
                                                            } else {
                                                                this.v = S5(ki6.L0(2131743220), "un1", tLObject3);
                                                            }
                                                        } else if (ibcVar6 instanceof gdc) {
                                                            gdc gdcVar = (gdc) ibcVar6;
                                                            if (!pe2.T(tubVar10) || tubVar10 == null || !tubVar10.broadcast) {
                                                                boolean b4 = b4();
                                                                long j20 = gdcVar.stars;
                                                                if (b4) {
                                                                    this.v = ki6.I((int) j20, "PaidMessagesPriceUpdatedOut");
                                                                } else {
                                                                    this.v = S5(ki6.I((int) j20, "PaidMessagesPriceUpdated"), "un1", tLObject3);
                                                                }
                                                            } else if ((gdcVar.flags & 1) != 0) {
                                                                long j21 = gdcVar.stars;
                                                                if (j21 > 0) {
                                                                    this.v = S5(ki6.I((int) j21, "PostSuggestionsPriceUpdated"), "un1", tLObject3);
                                                                } else {
                                                                    this.v = S5(ki6.L0(2131746654), "un1", tLObject3);
                                                                }
                                                            } else {
                                                                this.v = S5(ki6.L0(2131746655), "un1", tLObject3);
                                                            }
                                                        } else if (ibcVar6 instanceof fdc) {
                                                            if (b4()) {
                                                                TLRPC.Message message13 = this.k;
                                                                cic cicVar23 = message13.saved_peer_id;
                                                                this.v = S5(ki6.L0(2131747751), "un1", cicVar23 != null ? l2(abstractMap, xo6Var, fj3.n(cicVar23)) : l2(abstractMap, xo6Var, fj3.n(message13.peer_id)));
                                                            } else {
                                                                this.v = S5(ki6.L0(2131747752), "un1", tLObject3);
                                                            }
                                                        } else if (ibcVar6 instanceof idc) {
                                                            idc idcVar = (idc) ibcVar6;
                                                            if (b4()) {
                                                                TLRPC.Message message14 = this.k;
                                                                cic cicVar24 = message14.saved_peer_id;
                                                                this.v = S5(ki6.I((int) idcVar.stars, "PaidMessagesRefundedOut"), "un1", cicVar24 != null ? l2(abstractMap, xo6Var, fj3.n(cicVar24)) : l2(abstractMap, xo6Var, fj3.n(message14.peer_id)));
                                                            } else {
                                                                this.v = S5(ki6.I((int) idcVar.stars, "PaidMessagesRefunded"), "un1", tLObject3);
                                                            }
                                                        } else if (ibcVar6 instanceof xec) {
                                                            xec xecVar = (xec) ibcVar6;
                                                            boolean isEmpty2 = xecVar.completed.isEmpty();
                                                            int intValue = !xecVar.completed.isEmpty() ? xecVar.completed.get(0).intValue() : !xecVar.incompleted.isEmpty() ? xecVar.incompleted.get(0).intValue() : 0;
                                                            xa7 xa7Var = this.C;
                                                            if (xa7Var != null && (s1(xa7Var.k) instanceof TLRPC.TL_messageMediaToDo)) {
                                                                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) s1(this.C.k);
                                                                for (int i24 = 0; i24 < tL_messageMediaToDo2.todo.list.size(); i24++) {
                                                                    nscVar = tL_messageMediaToDo2.todo.list.get(i24);
                                                                    if (nscVar.id == intValue) {
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                            nscVar = null;
                                                            if (nscVar != null) {
                                                                aje.M();
                                                                Spannable h0 = h0(nscVar);
                                                                if (b4()) {
                                                                    this.v = ki6.U(!isEmpty2 ? 2131743509 : 2131743505, h0);
                                                                } else {
                                                                    this.v = S5(ki6.U(!isEmpty2 ? 2131743510 : 2131743506, h0), "un1", tLObject3);
                                                                }
                                                            } else if (b4()) {
                                                                this.v = ki6.L0(!isEmpty2 ? 2131743508 : 2131743504);
                                                            } else {
                                                                this.v = S5(ki6.L0(!isEmpty2 ? 2131743507 : 2131743503), "un1", tLObject3);
                                                            }
                                                        } else if (ibcVar6 instanceof wec) {
                                                            wec wecVar = (wec) ibcVar6;
                                                            boolean b42 = b4();
                                                            ArrayList<nsc> arrayList7 = wecVar.list;
                                                            if (b42) {
                                                                int size4 = arrayList7.size();
                                                                ArrayList<nsc> arrayList8 = wecVar.list;
                                                                if (size4 == 1) {
                                                                    this.v = ki6.U(2131743545, h0(arrayList8.get(0)));
                                                                } else {
                                                                    int size5 = arrayList8.size();
                                                                    ArrayList<nsc> arrayList9 = wecVar.list;
                                                                    if (size5 == 2) {
                                                                        this.v = ki6.U(2131743541, h0(arrayList9.get(0)), h0(wecVar.list.get(1)));
                                                                    } else {
                                                                        int size6 = arrayList9.size();
                                                                        ArrayList<nsc> arrayList10 = wecVar.list;
                                                                        if (size6 == 3) {
                                                                            this.v = ki6.U(2131743543, h0(arrayList10.get(0)), h0(wecVar.list.get(1)), h0(wecVar.list.get(2)));
                                                                        } else if (arrayList10.size() >= 4) {
                                                                            this.v = ki6.F("TodoAddedMoreTasksOut", wecVar.list.size() - 3, h0(wecVar.list.get(0)), h0(wecVar.list.get(1)), h0(wecVar.list.get(2)));
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                int size7 = arrayList7.size();
                                                                ArrayList<nsc> arrayList11 = wecVar.list;
                                                                if (size7 == 1) {
                                                                    this.v = S5(ki6.U(2131743546, h0(arrayList11.get(0))), "un1", tLObject3);
                                                                } else {
                                                                    int size8 = arrayList11.size();
                                                                    ArrayList<nsc> arrayList12 = wecVar.list;
                                                                    if (size8 == 2) {
                                                                        this.v = S5(ki6.U(2131743542, h0(arrayList12.get(0)), h0(wecVar.list.get(1))), "un1", tLObject3);
                                                                    } else {
                                                                        int size9 = arrayList12.size();
                                                                        ArrayList<nsc> arrayList13 = wecVar.list;
                                                                        if (size9 == 3) {
                                                                            this.v = S5(ki6.U(2131743544, h0(arrayList13.get(0)), h0(wecVar.list.get(1)), h0(wecVar.list.get(2))), "un1", tLObject3);
                                                                        } else if (arrayList13.size() >= 4) {
                                                                            this.v = S5(ki6.F("TodoAddedMoreTasks", wecVar.list.size() - 3, h0(wecVar.list.get(0)), h0(wecVar.list.get(1)), h0(wecVar.list.get(2))), "un1", tLObject3);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else if (ibcVar6 instanceof tec) {
                                                            String h4 = kt4.h(i2, fj3.n(message12.peer_id));
                                                            if (h4 == null) {
                                                                tub x07 = x0(abstractMap2, xo6Var2, -fj3.n(this.k.peer_id));
                                                                if (x07 != null) {
                                                                    long j22 = x07.linked_monoforum_id;
                                                                    if (j22 != 0 && (x02 = x0(abstractMap2, xo6Var2, j22)) != null) {
                                                                        x07 = x02;
                                                                    }
                                                                }
                                                                h4 = fj3.G(null, null, x07);
                                                            }
                                                            this.v = t0(h4, fj3.l(l2(abstractMap, xo6Var, fj3.n(this.k.saved_peer_id))));
                                                        } else if (ibcVar6 instanceof dec) {
                                                            dec decVar = (dec) ibcVar6;
                                                            this.v = l18.o(message12) ? l18.q(decVar) : l18.t(decVar);
                                                        } else {
                                                            boolean z25 = ibcVar6 instanceof eec;
                                                            vk vkVar2 = vk.a;
                                                            if (z25) {
                                                                eec eecVar = (eec) ibcVar6;
                                                                uk n8 = uk.n(eecVar.price);
                                                                StringBuilder sb6 = new StringBuilder();
                                                                sb6.append(eecVar.gift.title);
                                                                sb6.append(" #");
                                                                String m = ss6.m(eecVar.gift.num, ',', sb6);
                                                                String t = fj3.t(l2(abstractMap, xo6Var, fj3.n(this.k.peer_id)));
                                                                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                                                                spannableStringBuilder7.append((CharSequence) nm.X2(ki6.Z(n8.a == vkVar2 ? a4() ? 2131749569 : 2131749572 : a4() ? 2131749563 : 2131749566, t, n8.d(), m)));
                                                                this.v = spannableStringBuilder7;
                                                            } else if (ibcVar6 instanceof mbc) {
                                                                mbc mbcVar = (mbc) ibcVar6;
                                                                long n9 = fj3.n(message12.peer_id);
                                                                long n10 = fj3.n(this.k.from_id);
                                                                boolean z26 = n9 < 0 && pe2.V(x0(abstractMap2, xo6Var2, -n9));
                                                                boolean z27 = n9 > 0;
                                                                String t2 = fj3.t(x0(abstractMap2, xo6Var2, mbcVar.community_id));
                                                                String t3 = n10 > 0 ? fj3.t(l2(abstractMap, xo6Var, n10)) : fj3.t(x0(abstractMap2, xo6Var2, -n10));
                                                                SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                                                                spannableStringBuilder8.append((CharSequence) cr2.a(this, t2, t3, z26, z27));
                                                                this.v = spannableStringBuilder8;
                                                            } else if (ibcVar6 instanceof fec) {
                                                                fec fecVar = (fec) ibcVar6;
                                                                uk n11 = uk.n(fecVar.price);
                                                                StringBuilder sb7 = new StringBuilder();
                                                                sb7.append(fecVar.gift.title);
                                                                sb7.append(" #");
                                                                String m2 = ss6.m(fecVar.gift.num, ',', sb7);
                                                                String t4 = fj3.t(l2(abstractMap, xo6Var, fj3.n(this.k.peer_id)));
                                                                String d = n11.d();
                                                                boolean z28 = fecVar.expired;
                                                                vk vkVar3 = n11.a;
                                                                this.v = nm.X2(ki6.Z(z28 ? vkVar3 == vkVar2 ? a4() ? 2131749570 : 2131749571 : a4() ? 2131749564 : 2131749565 : vkVar3 == vkVar2 ? a4() ? 2131749567 : 2131749568 : a4() ? 2131749561 : 2131749562, t4, d, m2));
                                                            } else if (ibcVar6 instanceof qdc) {
                                                                qdc qdcVar = (qdc) ibcVar6;
                                                                if (a4()) {
                                                                    this.v = ki6.U(2131746743, i0(qdcVar.answer.text, b4()));
                                                                } else {
                                                                    this.v = ki6.U(2131746744, fj3.t(l2(abstractMap, xo6Var, fj3.n(this.k.from_id))), i0(qdcVar.answer.text, b4()));
                                                                }
                                                            } else if (ibcVar6 instanceof rdc) {
                                                                rdc rdcVar = (rdc) ibcVar6;
                                                                if (a4()) {
                                                                    this.v = ki6.U(2131746726, i0(rdcVar.answer.text, b4()));
                                                                } else {
                                                                    this.v = ki6.U(2131746727, fj3.t(l2(abstractMap, xo6Var, fj3.n(this.k.from_id))), i0(rdcVar.answer.text, b4()));
                                                                }
                                                            } else if (ibcVar6 instanceof edc) {
                                                                edc edcVar = (edc) ibcVar6;
                                                                boolean z29 = edcVar.new_value;
                                                                if (z29 == edcVar.prev_value) {
                                                                    this.v = ki6.L0(z29 ? 2131751349 : 2131751348);
                                                                } else if (a4()) {
                                                                    this.v = ki6.L0(edcVar.new_value ? 2131751347 : 2131751071);
                                                                } else {
                                                                    this.v = ki6.Z(edcVar.new_value ? 2131751350 : 2131751072, fj3.t(l2(abstractMap, xo6Var, fj3.n(this.k.peer_id))));
                                                                }
                                                            } else if (ibcVar6 instanceof ddc) {
                                                                String t5 = fj3.t(l2(abstractMap, xo6Var, fj3.n(message12.peer_id)));
                                                                if (((ddc) ibcVar6).new_value) {
                                                                    this.v = a4() ? ki6.L0(2131744937) : nm.X2(ki6.Z(2131744938, t5));
                                                                } else {
                                                                    this.v = a4() ? ki6.L0(2131744926) : nm.X2(ki6.Z(2131744927, t5));
                                                                }
                                                            } else if (ibcVar6 instanceof ucc) {
                                                                ucc uccVar = (ucc) ibcVar6;
                                                                qzc l222 = l2(abstractMap, xo6Var, fj3.n(message12.peer_id));
                                                                if (a4()) {
                                                                    this.v = S5(nm.X2(ki6.Z(2131742653, c.x(uccVar.amount))), "un1", l222);
                                                                } else if (!n6f.C(fj3.n(this.k.peer_id)) || TextUtils.isEmpty(uccVar.onramp_provider_name)) {
                                                                    boolean C = n6f.C(fj3.n(this.k.peer_id));
                                                                    long j23 = uccVar.amount;
                                                                    if (C) {
                                                                        this.v = nm.X2(ki6.Z(2131742654, c.x(j23)));
                                                                    } else {
                                                                        this.v = S5(nm.X2(ki6.Z(2131742656, c.x(j23))), "un1", tLObject3);
                                                                    }
                                                                } else {
                                                                    this.v = nm.X2(ki6.Z(2131742655, c.x(uccVar.amount), p63.d(uccVar.onramp_provider_name, Locale.getDefault())));
                                                                }
                                                                if (a4()) {
                                                                    this.w = nm.X2(ki6.Z(2131742652, c.x(uccVar.amount)));
                                                                } else if (!n6f.C(fj3.n(this.k.peer_id)) || TextUtils.isEmpty(uccVar.onramp_provider_name)) {
                                                                    boolean C2 = n6f.C(fj3.n(this.k.peer_id));
                                                                    long j24 = uccVar.amount;
                                                                    if (C2) {
                                                                        this.w = nm.X2(ki6.Z(2131742654, c.x(j24)));
                                                                    } else {
                                                                        this.w = nm.X2(ki6.Z(2131742656, c.x(j24)).replace("un1", str).trim());
                                                                    }
                                                                } else {
                                                                    this.w = nm.X2(ki6.Z(2131742655, c.x(uccVar.amount), p63.d(uccVar.onramp_provider_name, Locale.getDefault())));
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (ibcVar6.ttl != 0) {
                                                if (a4()) {
                                                    this.v = ki6.Z(2131748224, ki6.c0(this.k.action.ttl));
                                                } else {
                                                    this.v = ki6.Z(2131748225, n6f.j(qzcVar), ki6.c0(this.k.action.ttl));
                                                }
                                            } else if (a4()) {
                                                this.v = ki6.L0(2131748222);
                                            } else {
                                                this.v = ki6.Z(2131748223, n6f.j(qzcVar));
                                            }
                                        }
                                    }
                                }
                            }
                            str = "";
                        }
                    }
                    str = "";
                }
                if (this.v == null) {
                    this.v = str;
                }
                this.W2 = null;
                this.s3 = null;
                this.t3 = null;
            }
            qzcVar = null;
        }
        x0 = null;
        if (qzcVar == null) {
        }
        this.t2 = false;
        this.h1 = false;
        TLRPC.Message message15 = this.k;
        z = message15 instanceof TLRPC.TL_messageService;
        int i25 = this.K1;
        if (z) {
        }
        if (this.v == null) {
        }
        this.W2 = null;
        this.s3 = null;
        this.t3 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [qzc] */
    /* JADX WARN: Type inference failed for: r10v1, types: [qzc] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    public final void r0(tub tubVar, qzc qzcVar) {
        boolean z;
        if (qzcVar == 0 && tubVar == null) {
            boolean C3 = C3();
            int i = this.K1;
            qzcVar = qzcVar;
            if (C3) {
                qzcVar = gj7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
            }
            if (qzcVar == 0) {
                cic cicVar = this.k.peer_id;
                if (cicVar instanceof pic) {
                    tubVar = gj7.w1(i).O0(Long.valueOf(this.k.peer_id.channel_id));
                } else if (cicVar instanceof ric) {
                    tubVar = gj7.w1(i).O0(Long.valueOf(this.k.peer_id.chat_id));
                }
            }
        }
        xa7 xa7Var = this.C;
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            if (!(message instanceof TLRPC.TL_messageEmpty) && !(message.action instanceof ycc)) {
                if (xa7Var.V3()) {
                    String M0 = ki6.M0(2131754587, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M0, "un1", tubVar);
                    return;
                }
                if (Y4(this.C.k)) {
                    String M02 = ki6.M0(2131754579, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M02, "un1", tubVar);
                    return;
                }
                if (G3(this.C.k)) {
                    String M03 = ki6.M0(2131754588, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M03, "un1", tubVar);
                    return;
                }
                if (e5(this.C.k)) {
                    String M04 = ki6.M0(2131754578, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M04, "un1", tubVar);
                    return;
                }
                if (this.C.t4()) {
                    String M05 = ki6.M0(2131754582, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M05, "un1", tubVar);
                    return;
                }
                if ((this.C.F4() || this.C.U2()) && !this.C.R2()) {
                    String M06 = ki6.M0(2131754581, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M06, "un1", tubVar);
                    return;
                }
                if (r1(this.C) instanceof TLRPC.TL_messageMediaDocument) {
                    String M07 = ki6.M0(2131754592, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M07, "un1", tubVar);
                    return;
                }
                if (r1(this.C) instanceof TLRPC.TL_messageMediaGeo) {
                    String M08 = ki6.M0(2131754590, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M08, "un1", tubVar);
                    return;
                }
                if (r1(this.C) instanceof TLRPC.TL_messageMediaGeoLive) {
                    String M09 = ki6.M0(2131754589, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M09, "un1", tubVar);
                    return;
                }
                if (r1(this.C) instanceof TLRPC.TL_messageMediaContact) {
                    String M010 = ki6.M0(2131754593, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M010, "un1", tubVar);
                    return;
                }
                boolean z2 = r1(this.C) instanceof TLRPC.TL_messageMediaPoll;
                xa7 xa7Var2 = this.C;
                if (z2) {
                    if (((TLRPC.TL_messageMediaPoll) r1(xa7Var2)).poll.quiz) {
                        String M011 = ki6.M0(2131754583, null);
                        if (qzcVar != 0) {
                            tubVar = qzcVar;
                        }
                        this.v = S5(M011, "un1", tubVar);
                        return;
                    }
                    String M012 = ki6.M0(2131754584, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M012, "un1", tubVar);
                    return;
                }
                if (r1(xa7Var2) instanceof TLRPC.TL_messageMediaPhoto) {
                    String M013 = ki6.M0(2131754585, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M013, "un1", tubVar);
                    return;
                }
                boolean z4 = r1(this.C) instanceof TLRPC.TL_messageMediaPaidMedia;
                xa7 xa7Var3 = this.C;
                if (z4) {
                    this.v = ki6.G((int) ((TLRPC.TL_messageMediaPaidMedia) r1(xa7Var3)).stars_amount, "NotificationPinnedPaidMedia", tubVar != null ? tubVar.title : n6f.r(qzcVar));
                    return;
                }
                boolean z5 = r1(xa7Var3) instanceof TLRPC.TL_messageMediaGame;
                xa7 xa7Var4 = this.C;
                if (z5) {
                    String a0 = ki6.a0("ActionPinnedGame", null, 2131754591, "🎮 " + r1(xa7Var4).game.title);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    CharSequence S5 = S5(a0, "un1", tubVar);
                    this.v = S5;
                    this.v = nz3.m(S5, aje.i2.getFontMetricsInt(), false, null, 0);
                    return;
                }
                CharSequence charSequence = xa7Var4.v;
                if (charSequence == null || charSequence.length() <= 0) {
                    String M014 = ki6.M0(2131754586, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M014, "un1", tubVar);
                    return;
                }
                CharSequence cloneSpans = nn.cloneSpans(this.C.v);
                if (cloneSpans.length() > 20) {
                    cloneSpans = cloneSpans.subSequence(0, 20);
                    z = true;
                } else {
                    z = false;
                }
                CharSequence m = nz3.m(cloneSpans, aje.i2.getFontMetricsInt(), true, null, 0);
                xa7 xa7Var5 = this.C;
                if (xa7Var5 != null && xa7Var5.k != null) {
                    m = xa7Var5.O5(m, aje.i2.getFontMetricsInt());
                }
                sy6.g(this.C, (Spannable) m);
                if (z) {
                    if (m instanceof SpannableStringBuilder) {
                        ((SpannableStringBuilder) m).append((CharSequence) "...");
                    } else if (m != null) {
                        m = new SpannableStringBuilder(m).append((CharSequence) "...");
                    }
                }
                SpannableStringBuilder n0 = nm.n0(ki6.M0(2131754580, null), m);
                if (qzcVar != 0) {
                    tubVar = qzcVar;
                }
                this.v = S5(n0, "un1", tubVar);
                return;
            }
        }
        String M015 = ki6.M0(2131754586, null);
        if (qzcVar != 0) {
            tubVar = qzcVar;
        }
        this.v = S5(M015, "un1", tubVar);
    }

    public final CharSequence r2() {
        String str;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message = this.k;
        if (message == null || (str = message.voiceTranscription) == null) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            String str2 = (!this.M2 || (tL_textWithEntities = this.k.translatedVoiceTranscription) == null) ? this.k.voiceTranscription : tL_textWithEntities.text;
            return !TextUtils.isEmpty(str2) ? nz3.m(str2, aje.i2.getFontMetricsInt(), false, null, 0) : str2;
        }
        SpannableString spannableString = new SpannableString(ki6.M0(2131747697, null));
        spannableString.setSpan(new yv4((byte) 2), 0, spannableString.length(), 33);
        return spannableString;
    }

    public final boolean r4() {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        xa7 xa7Var = this.C;
        return ((xa7Var != null && (xa7Var.k instanceof TLRPC.TL_messageEmpty)) || (messageReplyHeader = (message = this.k).reply_to) == null || messageReplyHeader.story_id == 0 || (message.flags & 8) == 0) ? false : true;
    }

    public final boolean r5() {
        return (s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && s1(this.k).webpage != null && !TextUtils.isEmpty(s1(this.k).webpage.embed_url) && "YouTube".equals(s1(this.k).webpage.site_name);
    }

    public boolean s(tub tubVar, boolean z) {
        TLRPC.Message message;
        boolean J4 = J4();
        int i = this.K1;
        if (J4 && (message = this.k) != null && message.dialog_id == b6f.h(i).e()) {
            return true;
        }
        return (this.T == 0 && this.R0 == null && r(i, z, this.k, tubVar)) || p3(this.k);
    }

    public final void s0(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ylc ylcVar;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        boolean A2 = A2();
        TLRPC.Message message = this.k;
        if (A2) {
            gfc gfcVar = (gfc) message.media.extended_media.get(0);
            if (z) {
                r6(this.p0, Collections.singletonList(gfcVar.thumb));
            } else {
                this.p0 = new ArrayList(Collections.singletonList(gfcVar.thumb));
            }
            this.n0 = this.k;
            if (this.I1 == null) {
                R();
                return;
            }
            return;
        }
        if (message instanceof TLRPC.TL_messageService) {
            ibc ibcVar = message.action;
            if (ibcVar instanceof ybc) {
                TLRPC.Photo photo = ibcVar.photo;
                if (z) {
                    ArrayList arrayList12 = this.p0;
                    if (arrayList12 != null && !arrayList12.isEmpty()) {
                        for (int i = 0; i < this.p0.size(); i++) {
                            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.p0.get(i);
                            int i2 = 0;
                            while (true) {
                                if (i2 < photo.sizes.size()) {
                                    TLRPC.PhotoSize photoSize2 = photo.sizes.get(i2);
                                    if (!(photoSize2 instanceof TLRPC.TL_photoSizeEmpty) && photoSize2.type.equals(photoSize.type)) {
                                        photoSize.location = photoSize2.location;
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        }
                    }
                } else {
                    this.p0 = new ArrayList(photo.sizes);
                }
                if (photo.dc_id != 0 && (arrayList11 = this.p0) != null) {
                    int size = arrayList11.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        TLRPC.FileLocation fileLocation = ((TLRPC.PhotoSize) this.p0.get(i3)).location;
                        if (fileLocation != null) {
                            fileLocation.dc_id = photo.dc_id;
                            fileLocation.file_reference = photo.file_reference;
                        }
                    }
                }
                this.n0 = this.k.action.photo;
                return;
            }
            return;
        }
        if (this.n != null || this.o != null) {
            if (TextUtils.isEmpty(this.u) && j3(this.n)) {
                if (!z || (arrayList = this.p0) == null) {
                    ArrayList arrayList13 = new ArrayList();
                    this.p0 = arrayList13;
                    arrayList13.addAll(this.n.thumbs);
                } else if (!arrayList.isEmpty()) {
                    r6(this.p0, this.n.thumbs);
                }
                this.n0 = this.n;
                return;
            }
            return;
        }
        if (s1(message) == null || (s1(this.k) instanceof TLRPC.TL_messageMediaEmpty)) {
            TLRPC.Message message2 = this.k;
            if (message2 != null && (ylcVar = message2.rich_message) != null) {
                TLRPC.Document b0 = b0(ylcVar, TL_iv.pageBlockGroup.unwrap(ylcVar.blocks));
                ylc ylcVar2 = this.k.rich_message;
                TLRPC.Photo X = ylcVar2 != null ? X(ylcVar2, TL_iv.pageBlockGroup.unwrap(ylcVar2.blocks)) : null;
                if (b0 != null) {
                    if (j3(b0)) {
                        if (z) {
                            ArrayList arrayList14 = this.p0;
                            if (arrayList14 != null && !arrayList14.isEmpty()) {
                                r6(this.p0, b0.thumbs);
                            }
                        } else {
                            ArrayList arrayList15 = new ArrayList();
                            this.p0 = arrayList15;
                            arrayList15.addAll(b0.thumbs);
                        }
                        this.n0 = b0;
                        return;
                    }
                    return;
                }
                if (X != null) {
                    if (!z || (arrayList4 = this.p0) == null) {
                        this.p0 = new ArrayList(X.sizes);
                    } else if (!arrayList4.isEmpty()) {
                        r6(this.p0, X.sizes);
                    }
                    this.n0 = X;
                    if (this.I1 == null) {
                        R();
                        return;
                    }
                    return;
                }
                return;
            }
            TLRPC.MessageMedia messageMedia = this.a1;
            if (messageMedia == null) {
                if (this.V0 != null) {
                    if (!z || (arrayList2 = this.p0) == null) {
                        this.p0 = new ArrayList(this.V0.sizes);
                    } else if (!arrayList2.isEmpty()) {
                        r6(this.p0, this.V0.sizes);
                    }
                    this.n0 = this.V0;
                    if (this.I1 == null) {
                        R();
                        return;
                    }
                    return;
                }
                return;
            }
            TLRPC.Photo photo2 = messageMedia.photo;
            TLRPC.Document document = messageMedia.document;
            if (photo2 != null) {
                if (!z || (arrayList3 = this.p0) == null) {
                    this.p0 = new ArrayList(photo2.sizes);
                } else if (!arrayList3.isEmpty()) {
                    r6(this.p0, photo2.sizes);
                }
                this.n0 = photo2;
                return;
            }
            if (document == null || !j3(document)) {
                return;
            }
            if (z) {
                ArrayList arrayList16 = this.p0;
                if (arrayList16 != null && !arrayList16.isEmpty()) {
                    r6(this.p0, document.thumbs);
                }
            } else {
                ArrayList arrayList17 = new ArrayList();
                this.p0 = arrayList17;
                arrayList17.addAll(document.thumbs);
            }
            this.n0 = document;
            return;
        }
        boolean z2 = s1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
        TLRPC.Message message3 = this.k;
        if (z2) {
            TLRPC.Photo photo3 = s1(message3).photo;
            if (z && ((arrayList10 = this.p0) == null || arrayList10.size() == photo3.sizes.size())) {
                ArrayList arrayList18 = this.p0;
                if (arrayList18 != null && !arrayList18.isEmpty()) {
                    for (int i4 = 0; i4 < this.p0.size(); i4++) {
                        TLRPC.PhotoSize photoSize3 = (TLRPC.PhotoSize) this.p0.get(i4);
                        if (photoSize3 != null) {
                            int i5 = 0;
                            while (true) {
                                if (i5 >= photo3.sizes.size()) {
                                    break;
                                }
                                TLRPC.PhotoSize photoSize4 = photo3.sizes.get(i5);
                                if (photoSize4 != null && !(photoSize4 instanceof TLRPC.TL_photoSizeEmpty)) {
                                    if (photoSize4.type.equals(photoSize3.type)) {
                                        photoSize3.location = photoSize4.location;
                                        break;
                                    } else if ("s".equals(photoSize3.type) && (photoSize4 instanceof TLRPC.TL_photoStrippedSize)) {
                                        this.p0.set(i4, photoSize4);
                                        break;
                                    }
                                }
                                i5++;
                            }
                        }
                    }
                }
            } else {
                this.p0 = new ArrayList(photo3.sizes);
            }
            this.n0 = s1(this.k).photo;
            return;
        }
        boolean z4 = s1(message3) instanceof TLRPC.TL_messageMediaDocument;
        TLRPC.Message message4 = this.k;
        if (z4) {
            TLRPC.Photo photo4 = ((TLRPC.TL_messageMediaDocument) s1(message4)).video_cover;
            if (photo4 == null) {
                TLRPC.Document L0 = L0();
                if (j3(L0)) {
                    if (!z || (arrayList8 = this.p0) == null) {
                        ArrayList arrayList19 = new ArrayList();
                        this.p0 = arrayList19;
                        arrayList19.addAll(L0.thumbs);
                    } else if (!arrayList8.isEmpty()) {
                        r6(this.p0, L0.thumbs);
                    }
                    this.n0 = L0;
                    return;
                }
                return;
            }
            if (z && ((arrayList9 = this.p0) == null || arrayList9.size() == photo4.sizes.size())) {
                ArrayList arrayList20 = this.p0;
                if (arrayList20 != null && !arrayList20.isEmpty()) {
                    for (int i6 = 0; i6 < this.p0.size(); i6++) {
                        TLRPC.PhotoSize photoSize5 = (TLRPC.PhotoSize) this.p0.get(i6);
                        if (photoSize5 != null) {
                            int i7 = 0;
                            while (true) {
                                if (i7 >= photo4.sizes.size()) {
                                    break;
                                }
                                TLRPC.PhotoSize photoSize6 = photo4.sizes.get(i7);
                                if (photoSize6 != null && !(photoSize6 instanceof TLRPC.TL_photoSizeEmpty)) {
                                    if (photoSize6.type.equals(photoSize5.type)) {
                                        photoSize5.location = photoSize6.location;
                                        break;
                                    } else if ("s".equals(photoSize5.type) && (photoSize6 instanceof TLRPC.TL_photoStrippedSize)) {
                                        this.p0.set(i6, photoSize6);
                                        break;
                                    }
                                }
                                i7++;
                            }
                        }
                    }
                }
            } else {
                this.p0 = new ArrayList(photo4.sizes);
            }
            this.n0 = photo4;
            return;
        }
        boolean z5 = s1(message4) instanceof TLRPC.TL_messageMediaGame;
        TLRPC.Message message5 = this.k;
        if (!z5) {
            if (s1(message5) instanceof TLRPC.TL_messageMediaWebPage) {
                TLRPC.Photo photo5 = s1(this.k).webpage.photo;
                TLRPC.Document document2 = s1(this.k).webpage.document;
                if (photo5 != null) {
                    if (!z || (arrayList5 = this.p0) == null) {
                        this.p0 = new ArrayList(photo5.sizes);
                    } else if (!arrayList5.isEmpty()) {
                        r6(this.p0, photo5.sizes);
                    }
                    this.n0 = photo5;
                    return;
                }
                if (document2 == null || !j3(document2)) {
                    return;
                }
                if (z) {
                    ArrayList arrayList21 = this.p0;
                    if (arrayList21 != null && !arrayList21.isEmpty()) {
                        r6(this.p0, document2.thumbs);
                    }
                } else {
                    ArrayList arrayList22 = new ArrayList();
                    this.p0 = arrayList22;
                    arrayList22.addAll(document2.thumbs);
                }
                this.n0 = document2;
                return;
            }
            return;
        }
        TLRPC.Document document3 = s1(message5).game.document;
        if (document3 != null && j3(document3)) {
            if (z) {
                ArrayList arrayList23 = this.p0;
                if (arrayList23 != null && !arrayList23.isEmpty()) {
                    r6(this.p0, document3.thumbs);
                }
            } else {
                ArrayList arrayList24 = new ArrayList();
                this.p0 = arrayList24;
                arrayList24.addAll(document3.thumbs);
            }
            this.n0 = document3;
        }
        TLRPC.Photo photo6 = s1(this.k).game.photo;
        if (photo6 != null) {
            if (!z || (arrayList7 = this.q0) == null) {
                this.q0 = new ArrayList(photo6.sizes);
            } else if (!arrayList7.isEmpty()) {
                r6(this.q0, photo6.sizes);
            }
            this.o0 = photo6;
        }
        if (this.p0 != null || (arrayList6 = this.q0) == null) {
            return;
        }
        this.p0 = arrayList6;
        this.q0 = null;
        this.n0 = this.o0;
        this.o0 = null;
    }

    public final boolean s4() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        return t4() && (message = this.k) != null && (messageMedia = message.media) != null && messageMedia.ttl_seconds == Integer.MAX_VALUE;
    }

    public final boolean t() {
        if (!x4() && !r3(this.k)) {
            if (s1(this.k) instanceof TLRPC.TL_messageMediaPhoto) {
                return true;
            }
            if (s1(this.k) instanceof TLRPC.TL_messageMediaDocument) {
                return (e5(this.k) || F4() || U2() || t4()) ? false : true;
            }
            if (S3()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SpannableStringBuilder t0(String str, String str2) {
        tec tecVar;
        boolean z;
        boolean z2;
        TLRPC.Message message;
        TLRPC.Message message2 = this.k;
        if (message2 != null) {
            ibc ibcVar = message2.action;
            if (ibcVar instanceof tec) {
                tecVar = (tec) ibcVar;
                if (tecVar != null) {
                    return null;
                }
                uk m = uk.m(tecVar.price);
                long n = fj3.n(this.k.peer_id);
                int i = this.K1;
                boolean z4 = pe2.z(i, 24, n);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                boolean z5 = false;
                if (tecVar.balance_too_low) {
                    ss6.v(null, null, 2131743816, new Object[]{str2}, spannableStringBuilder);
                    return spannableStringBuilder;
                }
                byte b = 2;
                if (tecVar.rejected) {
                    xa7 xa7Var = this.C;
                    if (xa7Var == null || (message = xa7Var.k) == null) {
                        z = false;
                        z2 = true;
                    } else {
                        long n2 = fj3.n(message.from_id);
                        z2 = n2 == fj3.n(this.C.k.saved_peer_id);
                        z = n2 == b6f.h(i).e();
                    }
                    ss6.v(null, null, TextUtils.isEmpty(tecVar.reject_comment) ? z ? 2131743818 : 2131743820 : z ? 2131743817 : 2131743819, new Object[]{z2 ? str : str2}, spannableStringBuilder);
                    if (!TextUtils.isEmpty(tecVar.reject_comment)) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.8f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        int length = spannableStringBuilder.length();
                        spannableStringBuilder.append('\"');
                        spannableStringBuilder.append((CharSequence) tecVar.reject_comment);
                        spannableStringBuilder.append('\"');
                        spannableStringBuilder.setSpan(new yl(b, yv7.t3, z5), length, spannableStringBuilder.length(), 33);
                        return spannableStringBuilder;
                    }
                } else {
                    int g = (int) gj7.w1(i).r4.h.g(TimeUnit.HOURS);
                    int i2 = tecVar.schedule_date;
                    if (i2 > 0) {
                        ss6.v(null, null, tecVar.schedule_date > ConnectionsManager.getInstance(i).getCurrentTime() ? z4 ? 2131743814 : 2131743806 : z4 ? 2131743813 : 2131743805, new Object[]{str, ki6.x(i2, true)}, spannableStringBuilder);
                    } else {
                        ss6.v(null, null, z4 ? 2131743812 : 2131743804, new Object[]{str}, spannableStringBuilder);
                    }
                    if (m != null) {
                        vk vkVar = m.a;
                        if (!m.l()) {
                            vk vkVar2 = vk.b;
                            boolean z6 = vkVar == vkVar2;
                            String a0 = z4 ? ki6.a0(null, null, 2131743811, str2, m.b()) : ki6.a0(null, null, 2131743803, m.b());
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) s7b.d1(nm.X2(a0), vkVar == vkVar2));
                            int i3 = z6 ? z4 ? 2131743809 : 2131743801 : z4 ? 2131743810 : 2131743802;
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            ss6.v(null, null, i3, new Object[]{str, Integer.valueOf(g)}, spannableStringBuilder);
                            int i4 = z6 ? z4 ? 2131743807 : 2131743799 : z4 ? 2131743808 : 2131743800;
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            ss6.v(null, null, i4, new Object[]{str, Integer.valueOf(g)}, spannableStringBuilder);
                        }
                    }
                }
                return spannableStringBuilder;
            }
        }
        tecVar = null;
        if (tecVar != null) {
        }
    }

    public final int t1() {
        boolean z = this.y0;
        return this.z0 ? (z ? 1 : 0) | 2 : z ? 1 : 0;
    }

    public final boolean t3() {
        int i = this.D;
        return (i == 23 || i == 24) && (this.k.media.storyItem instanceof TL_stories.TL_storyItemDeleted);
    }

    public final boolean t4() {
        byte b = this.S;
        if (b == 0) {
            b = (this.D == 5 || v4(this.k)) ? (byte) 1 : (byte) 2;
            this.S = b;
        }
        return b == 1;
    }

    public final void t5() {
        if (this.n != null || this.o == null || this.t) {
            return;
        }
        this.t = true;
        cn.g(this.K1).b(this.o.longValue(), new na7(this, (byte) 0));
    }

    public final void t6(boolean z) {
        ArrayList arrayList = this.m3;
        if (arrayList == null) {
            this.q3 = null;
            O2(z);
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((zbf) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                ((bcf) obj2).e(z);
            }
        }
        this.o3 = ccf.a0(this.m3);
        this.p3 = ccf.b0(this.m3);
        this.q3 = ccf.O(this.m3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x00b9, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.TLRPC.TL_messageMediaContact) == false) goto L175;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(tub tubVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        if (r3(this.k)) {
            return false;
        }
        TLRPC.Message message = this.k;
        boolean z = this.r1;
        int i = this.K1;
        if (z && message.date < ConnectionsManager.getInstance(i).getCurrentTime() - 60) {
            return false;
        }
        if ((tubVar != null && ((tubVar.left || tubVar.kicked) && (!tubVar.megagroup || !tubVar.has_link))) || message == null || message.peer_id == null) {
            return false;
        }
        ibc ibcVar = message.action;
        if ((ibcVar != null && !(ibcVar instanceof jcc)) || y3(message) || message.via_bot_id != 0 || message.id < 0) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(message);
        if ((s1 != null && message.rich_message == null && (u4(s1.document) || G4(s1.document) || V2(s1.document, true) || (s1(message) instanceof TLRPC.TL_messageMediaGeo) || (s1(message) instanceof TLRPC.TL_messageMediaGeoLive) || (s1(message) instanceof TLRPC.TL_messageMediaVenue))) || message.paid_suggested_post_stars || message.paid_suggested_post_ton) {
            return false;
        }
        cic cicVar = message.from_id;
        if (cicVar instanceof tic) {
            long j = cicVar.user_id;
            if (j == message.peer_id.user_id) {
                if (j == b6f.h(i).e()) {
                    if (!(s1(message) instanceof TLRPC.TL_messageMediaGeoLive)) {
                    }
                }
            }
        }
        if (tubVar == null && message.peer_id.channel_id != 0 && (tubVar = gj7.w1(i).O0(Long.valueOf(message.peer_id.channel_id))) == null) {
            return false;
        }
        if (s1 != null && message.rich_message == null && !(s1 instanceof TLRPC.TL_messageMediaEmpty) && !(s1 instanceof TLRPC.TL_messageMediaPhoto) && !(s1 instanceof TLRPC.TL_messageMediaDocument) && !(s1 instanceof TLRPC.TL_messageMediaWebPage) && !(s1 instanceof TLRPC.TL_messageMediaPaidMedia) && !(s1 instanceof TLRPC.TL_messageMediaToDo)) {
            return false;
        }
        if ((!pe2.T(tubVar) || tubVar.megagroup || (!tubVar.creator && ((tL_chatAdminRights2 = tubVar.admin_rights) == null || !tL_chatAdminRights2.edit_messages))) && (!message.out || tubVar == null || !tubVar.megagroup || (!tubVar.creator && (((tL_chatAdminRights = tubVar.admin_rights) == null || !tL_chatAdminRights.pin_messages) && ((tL_chatBannedRights = tubVar.default_banned_rights) == null || tL_chatBannedRights.pin_messages))))) {
            if (!z && Math.abs(message.date - ConnectionsManager.getInstance(i).getCurrentTime()) > gj7.w1(i).W2) {
                return false;
            }
            if (message.peer_id.channel_id == 0) {
                if (!message.out) {
                    cic cicVar2 = message.from_id;
                    if (!(cicVar2 instanceof tic) || cicVar2.user_id != b6f.h(i).e()) {
                        return false;
                    }
                }
                if (message.rich_message == null && !(s1 instanceof TLRPC.TL_messageMediaPhoto) && ((!(s1 instanceof TLRPC.TL_messageMediaDocument) || I4(message) || W2(message)) && !(s1 instanceof TLRPC.TL_messageMediaEmpty) && !(s1 instanceof TLRPC.TL_messageMediaWebPage) && !(s1 instanceof TLRPC.TL_messageMediaPaidMedia) && !(s1 instanceof TLRPC.TL_messageMediaToDo) && s1 != null)) {
                    return false;
                }
            } else {
                if (tubVar == null || !tubVar.megagroup || !message.out) {
                    if (tubVar == null || tubVar.megagroup) {
                        return false;
                    }
                    if (!tubVar.creator) {
                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = tubVar.admin_rights;
                        if (tL_chatAdminRights3 == null) {
                            return false;
                        }
                        if (!tL_chatAdminRights3.edit_messages && (!message.out || !tL_chatAdminRights3.post_messages)) {
                            return false;
                        }
                    }
                    if (!message.post) {
                        return false;
                    }
                }
                if (message.rich_message == null && !(s1 instanceof TLRPC.TL_messageMediaPhoto) && ((!(s1 instanceof TLRPC.TL_messageMediaDocument) || I4(message) || W2(message)) && !(s1 instanceof TLRPC.TL_messageMediaEmpty) && !(s1 instanceof TLRPC.TL_messageMediaWebPage) && !(s1 instanceof TLRPC.TL_messageMediaPaidMedia) && !(s1 instanceof TLRPC.TL_messageMediaToDo) && s1 != null)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final ArrayList u2() {
        j2d j2dVar;
        fhc fhcVar;
        ArrayList arrayList = new ArrayList();
        if (s1(this.k) != null && s1(this.k).webpage != null && (fhcVar = (j2dVar = s1(this.k).webpage).cached_page) != null) {
            ArrayList<TL_iv.PageBlock> arrayList2 = fhcVar.blocks;
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_iv.PageBlock pageBlock = arrayList2.get(i);
                if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                    TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                    for (int i2 = 0; i2 < pageblockslideshow.items.size(); i2++) {
                        arrayList.add(w1(j2dVar, pageblockslideshow.items.get(i2)));
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                    TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                    for (int i3 = 0; i3 < pageblockcollage.items.size(); i3++) {
                        arrayList.add(w1(j2dVar, pageblockcollage.items.get(i3)));
                    }
                }
            }
        }
        return arrayList;
    }

    public final boolean u3() {
        if (j1() < 0 || D4()) {
            return false;
        }
        int i = this.D;
        return i == 0 || i == 2 || i == 1 || i == 3 || i == 8 || i == 9;
    }

    public final boolean v(tub tubVar) {
        TLRPC.Message message = this.k;
        if (message.video_processing_pending) {
            return false;
        }
        if (tubVar == null && message.peer_id.channel_id != 0 && (tubVar = gj7.w1(this.K1).O0(Long.valueOf(message.peer_id.channel_id))) == null) {
            return false;
        }
        if (!pe2.T(tubVar) || tubVar.megagroup || tubVar.creator) {
            return true;
        }
        TLRPC.TL_chatAdminRights tL_chatAdminRights = tubVar.admin_rights;
        if (tL_chatAdminRights != null) {
            return tL_chatAdminRights.edit_messages || message.out;
        }
        return false;
    }

    public final String v0(boolean z) {
        return u0(L0(), z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x01ab, code lost:
    
        if (r0 != null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01af, code lost:
    
        if (r10.ttl_seconds == 0) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x011e, code lost:
    
        if (X4(r6.document) != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x012d, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x012b, code lost:
    
        if ((((gfc) r7).flags & 4) != 0) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence v1(TLRPC.MessageMedia messageMedia) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String p;
        String str = null;
        if (messageMedia instanceof TLRPC.TL_messageMediaGiveaway) {
            return ki6.M0(2131753447, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults) {
            return ki6.M0(2131753347, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaStory) {
            if (!messageMedia.via_mention) {
                return ki6.M0(2131750461, null);
            }
            int i = this.K1;
            qzc b2 = gj7.w1(i).b2(Long.valueOf(messageMedia.user_id));
            if (b2 != null && (p = n6f.p(b2)) != null) {
                StringBuilder sb = new StringBuilder();
                ss6.x(sb, gj7.w1(i).S2, "/", p, "/s/");
                sb.append(messageMedia.id);
                str = sb.toString();
            }
            if (str == null) {
                return "";
            }
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new j3f("https://".concat(str), new she()), 0, spannableString.length(), 33);
            return spannableString;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaDice) {
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) messageMedia;
            return TextUtils.isEmpty(tL_messageMediaDice.emoticon) ? "🎲" : tL_messageMediaDice.emoticon.replace("️", "");
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
            return ((TLRPC.TL_messageMediaPoll) messageMedia).poll.quiz ? ki6.M0(2131746009, null) : ki6.M0(2131746749, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            osc oscVar = tL_messageMediaToDo.todo;
            return (oscVar == null || (tL_textWithEntities = oscVar.title) == null || tL_textWithEntities.text.isEmpty()) ? ki6.M0(2131748103, null) : ki6.V(null, null, 2131748101, i0(tL_messageMediaToDo.todo.title, b4()));
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
            int size = tL_messageMediaPaidMedia.extended_media.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                efc efcVar = tL_messageMediaPaidMedia.extended_media.get(i2);
                if (efcVar instanceof ffc) {
                    TLRPC.MessageMedia messageMedia2 = ((ffc) efcVar).media;
                    if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                    }
                    z = false;
                } else if (efcVar instanceof gfc) {
                }
                if (z) {
                    break;
                }
            }
            return s7b.b1(ki6.a0(null, null, 2131753902, size == 1 ? ki6.M0(z ? 2131753886 : 2131753901, null) : ki6.G(size, z ? "Media" : "Photos", new Object[0])));
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            return (messageMedia.ttl_seconds == 0 || (this.k instanceof TLRPC.TL_message_secret)) ? h1() != 0 ? ki6.M0(2131754258, null) : Q3() ? ki6.M0(2131753915, null) : ki6.M0(2131753901, null) : ki6.M0(2131753930, null);
        }
        if (messageMedia != null) {
            if (!X4(messageMedia.document)) {
                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.Document document = messageMedia.document;
                    if (!(document instanceof TLRPC.TL_documentEmpty)) {
                    }
                }
            }
            return (messageMedia.ttl_seconds == 0 || (this.k instanceof TLRPC.TL_message_secret)) ? ki6.M0(2131753886, null) : messageMedia.voice ? ki6.M0(2131753882, null) : messageMedia.round ? ki6.M0(2131753893, null) : ki6.M0(2131753929, null);
        }
        if (messageMedia != null) {
            if (d5(messageMedia.document)) {
                return ki6.M0(2131753935, null);
            }
            if (u4(messageMedia.document)) {
                return ki6.M0(2131753894, null);
            }
        }
        if ((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) {
            return ki6.M0(2131753914, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaGeoLive) {
            return ki6.M0(2131753919, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaContact) {
            return ki6.M0(2131753932, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
            return this.k.message;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaInvoice) {
            return messageMedia.description;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaUnsupported) {
            return ki6.M0(2131743278, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaWidget) {
            return TextUtils.isEmpty(this.k.message) ? ki6.M0(2131753879, null) : this.k.message;
        }
        if (!(messageMedia instanceof TLRPC.TL_messageMediaDocument)) {
            return null;
        }
        if (G4(messageMedia.document) || V2(messageMedia.document, true)) {
            String c2 = c2();
            return (c2 == null || c2.length() <= 0) ? ki6.M0(2131753889, null) : ss6.o(c2, " ", ki6.M0(2131753889, null));
        }
        if (V3()) {
            return ki6.M0(2131753905, null);
        }
        if (G3(this.k)) {
            return ki6.M0(2131753924, null);
        }
        String D = og4.D(messageMedia.document);
        return !TextUtils.isEmpty(D) ? D : ki6.M0(2131753928, null);
    }

    public final boolean v3() {
        return this.a != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e5, code lost:
    
        if (r4.translatedRichMessage == null) goto L100;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean v6(boolean z) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        xa7 xa7Var = this.C;
        boolean z2 = (xa7Var == null || xa7Var == this || !xa7Var.v6(z)) ? false : true;
        i0f i0fVar = gj7.w1(this.K1).o4;
        TLRPC.Message message = this.k;
        TLRPC.TL_textWithEntities tL_textWithEntities2 = message != null ? message.voiceTranscriptionOpen ? message.translatedVoiceTranscription : message.translatedText : null;
        TLRPC.TL_textWithEntities tL_textWithEntities3 = (message == null || !message.summarizedOpen) ? null : message.summaryText;
        TLRPC.TL_textWithEntities tL_textWithEntities4 = (message == null || !message.summarizedOpen) ? null : message.translatedSummaryText;
        if (tL_textWithEntities4 == null || message == null || !message.summarizedOpen || !i0f.y(this) || !i0f.z(this) || !i0fVar.C(E0(this.k)) || i0fVar.A(E0(this.k)) || !TextUtils.equals(i0fVar.m(E0(this.k)), this.k.translatedSummaryLanguage)) {
            TLRPC.Message message2 = this.k;
            if (message2 == null || !message2.summarizedOpen || !i0f.y(this) || tL_textWithEntities3 == null) {
                if (this.k != null && i0f.z(this) && i0fVar.C(E0(this.k)) && !i0fVar.A(E0(this.k))) {
                    if (tL_textWithEntities2 == null) {
                        TLRPC.Message message3 = this.k;
                        if (message3.translatedPoll == null) {
                        }
                    }
                    if (TextUtils.equals(i0fVar.m(E0(this.k)), this.k.translatedToLanguage)) {
                        TLRPC.Message message4 = this.k;
                        TLRPC.TL_textWithEntities tL_textWithEntities5 = message4.translatedText;
                        if (tL_textWithEntities5 != null) {
                            synchronized (i0fVar.w) {
                                b0f b0fVar = (b0f) i0fVar.w.get(E0(message4) + "_" + message4.id);
                                tL_textWithEntities = b0fVar == null ? null : b0fVar.d;
                            }
                            if (tL_textWithEntities5 == tL_textWithEntities) {
                                Log.d("NEWSTR", "show " + E0(this.k) + "_" + j1() + " translated=" + this.M2 + " type=" + this.D + " obj=" + System.identityHashCode(this));
                            }
                        }
                        if (!this.M2 || this.N2) {
                            this.M2 = true;
                            this.N2 = false;
                            if (this.D == 36) {
                                o0(null);
                                return true;
                            }
                            if (tL_textWithEntities2 != null) {
                                k(tL_textWithEntities2.text);
                                l0();
                            }
                            return true;
                        }
                    }
                }
                TLRPC.Message message5 = this.k;
                if (message5 != null && (z || this.M2 || this.N2)) {
                    this.M2 = false;
                    this.N2 = false;
                    if (this.D == 36) {
                        o0(null);
                        return true;
                    }
                    k(message5.message);
                    l0();
                    return true;
                }
            } else if (!this.N2 || this.M2) {
                this.N2 = true;
                this.M2 = false;
                k(tL_textWithEntities3.text);
                l0();
                return true;
            }
        } else if (!this.N2 || !this.M2) {
            this.N2 = true;
            this.M2 = true;
            k(tL_textWithEntities4.text);
            l0();
            return true;
        }
        return z2;
    }

    public final boolean w() {
        int i;
        return (n4(this.k) || (i = this.D) == 30 || i == 31 || i == 32 || i == 33 || i == 35 || i == 37 || (this.k instanceof TLRPC.TL_message_secret) || B5() || P3() || this.D == 16 || D4() || this.k.noforwards) ? false : true;
    }

    public final xa7 w1(j2d j2dVar, TL_iv.PageBlock pageBlock) {
        TLRPC.TL_message tL_message = null;
        r2 = null;
        TLRPC.Photo photo = null;
        if (!(pageBlock instanceof TL_iv.pageBlockPhoto)) {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                if (O0(j2dVar, pageblockvideo.video_id) != j2dVar.document) {
                    tL_message = new TLRPC.TL_message();
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                    tL_message.media = tL_messageMediaDocument;
                    tL_messageMediaDocument.document = O0(j2dVar, pageblockvideo.video_id);
                }
                return this;
            }
            tL_message.message = "";
            tL_message.realId = j1();
            tL_message.id = Utilities.b.nextInt();
            TLRPC.Message message = this.k;
            tL_message.date = message.date;
            tL_message.peer_id = message.peer_id;
            tL_message.out = message.out;
            tL_message.from_id = message.from_id;
            return new xa7(this.K1, tL_message, false, true);
        }
        long j = ((TL_iv.pageBlockPhoto) pageBlock).photo_id;
        if (j2dVar.cached_page != null) {
            TLRPC.Photo photo2 = j2dVar.photo;
            if (photo2 == null || photo2.id != j) {
                int i = 0;
                while (true) {
                    if (i >= j2dVar.cached_page.photos.size()) {
                        break;
                    }
                    TLRPC.Photo photo3 = j2dVar.cached_page.photos.get(i);
                    if (photo3.id == j) {
                        photo = photo3;
                        break;
                    }
                    i++;
                }
            } else {
                photo = photo2;
            }
        }
        if (photo != j2dVar.photo) {
            TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
            TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = new TLRPC.TL_messageMediaPhoto();
            tL_message2.media = tL_messageMediaPhoto;
            tL_messageMediaPhoto.photo = photo;
            tL_message = tL_message2;
            tL_message.message = "";
            tL_message.realId = j1();
            tL_message.id = Utilities.b.nextInt();
            TLRPC.Message message2 = this.k;
            tL_message.date = message2.date;
            tL_message.peer_id = message2.peer_id;
            tL_message.out = message2.out;
            tL_message.from_id = message2.from_id;
            return new xa7(this.K1, tL_message, false, true);
        }
        return this;
    }

    public final void w2(ArrayList arrayList, String[] strArr, boolean z, boolean z2) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z4 = false;
        for (int i = 0; i < arrayList.size(); i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= strArr.length) {
                    break;
                }
                if (((String) arrayList.get(i)).contains(strArr[i2])) {
                    z4 = true;
                    break;
                }
                i2++;
            }
            if (z4) {
                break;
            }
        }
        if (z4) {
            int i3 = 0;
            while (i3 < arrayList.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= strArr.length) {
                        arrayList.remove(i3);
                        i3--;
                        break;
                    } else if (!((String) arrayList.get(i3)).contains(strArr[i4])) {
                        i4++;
                    }
                }
                i3++;
            }
            if (arrayList.size() > 0) {
                Collections.sort(arrayList, new uf6((byte) 14));
                String str = (String) arrayList.get(0);
                arrayList.clear();
                arrayList.add(str);
            }
        }
        this.b2 = arrayList;
        if (this.k.message != null) {
            j();
            CharSequence N2 = nm.N2(!TextUtils.isEmpty(this.z) ? this.z : J2(this.k) ? this.k.message : this.v, " ", "\n");
            if (z && (message = this.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.quote_text != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.k.reply_to.quote_text);
                b(spannableStringBuilder, this.k.reply_to.quote_entities, b4(), false, false, false, 0);
                SpannableString spannableString = new SpannableString("q ");
                so2 so2Var = new so2(R.drawable.mini_quote, 0);
                so2Var.y = aje.v0(null, aje.k6, false);
                spannableString.setSpan(so2Var, 0, 1, 33);
                N2 = new SpannableStringBuilder(spannableString).append((CharSequence) spannableStringBuilder).append('\n').append(N2);
            }
            String charSequence = N2.toString();
            int length = charSequence.length();
            int indexOf = charSequence.toLowerCase().indexOf((String) arrayList.get(0));
            if (indexOf < 0) {
                indexOf = 0;
            }
            if (length > 120 && z2) {
                int max = Math.max(0, indexOf - 12);
                int min = Math.min(length, (indexOf - max) + indexOf + yv7.s1);
                if (max > 0) {
                    while (max < indexOf && !Character.isWhitespace(charSequence.charAt(max))) {
                        max++;
                    }
                    while (max < indexOf && Character.isWhitespace(charSequence.charAt(max))) {
                        max++;
                    }
                }
                N2 = N2.subSequence(max, min);
                if (max > 0) {
                    N2 = new SpannableStringBuilder("…").append(N2);
                }
            }
            this.d2 = N2;
            this.c2 = z2;
        }
    }

    public final boolean w3() {
        return y3(this.k);
    }

    public final boolean w4() {
        cic cicVar;
        hfc hfcVar = this.k.fwd_from;
        if (hfcVar == null || (cicVar = hfcVar.saved_from_peer) == null || cicVar.channel_id == 0) {
            return false;
        }
        return pe2.n0(gj7.w1(this.K1).O0(Long.valueOf(this.k.fwd_from.saved_from_peer.channel_id)));
    }

    public final void w5() {
        qfc qfcVar = this.k.reactions;
        if (qfcVar == null || qfcVar.recent_reactions == null) {
            return;
        }
        boolean z = false;
        for (int i = 0; i < this.k.reactions.recent_reactions.size(); i++) {
            if (this.k.reactions.recent_reactions.get(i).unread) {
                this.k.reactions.recent_reactions.get(i).unread = false;
                z = true;
            }
        }
        if (z) {
            int i2 = this.K1;
            xl7 b0 = xl7.b0(i2);
            TLRPC.Message message = this.k;
            b0.K(new lk7(b0, message.dialog_id, j2(i2, message, false, false), this.k.id, (byte) 7));
        }
    }

    public final boolean x() {
        return y(I0());
    }

    public final tub x0(AbstractMap abstractMap, xo6 xo6Var, long j) {
        tub tubVar = abstractMap != null ? (tub) abstractMap.get(Long.valueOf(j)) : xo6Var != null ? (tub) xo6Var.f(j) : null;
        return tubVar == null ? gj7.w1(this.K1).O0(Long.valueOf(j)) : tubVar;
    }

    public final CharSequence x1(ra7 ra7Var, int[] iArr) {
        if (this.M2 || this.G0) {
            return null;
        }
        if (this.N2) {
            return this.v;
        }
        int i = this.D;
        if (i == 19 || i == 15 || i == 13) {
            return null;
        }
        CharSequence g7 = yv1.g7(this, ra7Var, iArr);
        if (g7 == null && f4()) {
            try {
                ojc ojcVar = ((TLRPC.TL_messageMediaPoll) this.k.media).poll;
                StringBuilder sb = new StringBuilder(ojcVar.question.text);
                sb.append("\n");
                ArrayList<TLRPC.PollAnswer> arrayList = ojcVar.answers;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    TLRPC.PollAnswer pollAnswer = arrayList.get(i2);
                    i2++;
                    sb.append("\n🔘 ");
                    TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                    sb.append(tL_textWithEntities == null ? "" : tL_textWithEntities.text);
                }
                g7 = sb.toString();
            } catch (Exception unused) {
            }
        }
        if (g7 == null && T3(this.k, true)) {
            g7 = yv1.i7(0L, this, false);
        }
        if (g7 == null || !nz3.d(g7)) {
            return g7;
        }
        return null;
    }

    public final boolean x2() {
        boolean z = s1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
        TLRPC.Message message = this.k;
        if (z) {
            return s1(message).photo != null && s1(this.k).photo.has_stickers;
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaDocument) {
            return i3(s1(this.k).document);
        }
        return false;
    }

    public final boolean x3() {
        hfc hfcVar;
        TLRPC.Message message = this.k;
        cic cicVar = message.from_id;
        if (!(cicVar instanceof pic) || (hfcVar = message.fwd_from) == null || hfcVar.channel_post == 0) {
            return false;
        }
        cic cicVar2 = hfcVar.saved_from_peer;
        return (cicVar2 instanceof pic) && cicVar.channel_id == cicVar2.channel_id;
    }

    public final boolean x4() {
        int i;
        TLRPC.Message message = this.k;
        return message instanceof TLRPC.TL_message_secret ? (((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || G3(this.k)) && (i = this.k.ttl) > 0 && i <= 60) || e5(this.k) || t4() || Y4(this.k) : (message instanceof TLRPC.TL_message) && s1(message) != null && s1(this.k).ttl_seconds != 0 && ((s1(this.k) instanceof TLRPC.TL_messageMediaPhoto) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument));
    }

    public final void x5() {
        int i;
        qfc qfcVar;
        CharSequence m;
        gsc gscVar;
        TLRPC.Message message;
        if (this.G0) {
            return;
        }
        this.x0 = 0;
        this.r2 = null;
        ArrayList arrayList = new ArrayList();
        boolean h6 = h6();
        this.O2 = h6;
        if (!h6 && (message = this.k) != null) {
            TLRPC.ReplyMarkup replyMarkup = message.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = (TLRPC.TL_replyInlineMarkup) replyMarkup;
                if (tL_replyInlineMarkup.rows != null) {
                    for (int i2 = 0; i2 < tL_replyInlineMarkup.rows.size(); i2++) {
                        ArrayList<TL_keyboard.KeyboardInlineButton> arrayList2 = tL_replyInlineMarkup.rows.get(i2).buttons;
                        ds0[] ds0VarArr = new ds0[arrayList2.size()];
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            ds0VarArr[i3] = new ds0(arrayList2.get(i3));
                        }
                        arrayList.add(ds0VarArr);
                    }
                }
            }
        }
        TLRPC.Message message2 = this.k;
        boolean z = (message2 == null || (gscVar = message2.suggested_post) == null || gscVar.rejected || gscVar.accepted || z4() || A4()) ? false : true;
        if (z) {
            long e = b6f.h(this.K1).e();
            long n = fj3.n(this.k.saved_peer_id);
            long n2 = fj3.n(this.k.from_id);
            boolean z2 = e == n;
            boolean z4 = n == n2;
            if (!z2 ? !z4 : z4) {
                z = false;
            }
        }
        byte b = 2;
        if (z) {
            i = !arrayList.isEmpty() ? 1 << (arrayList.size() - 1) : 0;
            arrayList.add(new cs0[]{new es0(1, 2131746652, R.drawable.filled_bot_decline_24), new es0(2, 2131746653, R.drawable.filled_bot_approve_24)});
            arrayList.add(new cs0[]{new es0(3, 2131746651, R.drawable.filled_bot_suggest_24)});
        } else {
            i = 0;
        }
        if (!arrayList.isEmpty()) {
            this.r2 = new ne((cs0[][]) arrayList.toArray(new cs0[arrayList.size()][]), i, b);
        }
        ne neVar = this.r2;
        if ((neVar != null && !z2()) || ((qfcVar = this.k.reactions) != null && !qfcVar.results.isEmpty())) {
            aje.N();
            StringBuilder sb = this.F0;
            if (sb == null) {
                this.F0 = new StringBuilder();
            } else {
                sb.setLength(0);
            }
        }
        if (neVar != null) {
            cs0[][] cs0VarArr = (cs0[][]) neVar.c;
            if (z2()) {
                return;
            }
            for (int i4 = 0; i4 < cs0VarArr.length; i4++) {
                int length = cs0VarArr[i4].length;
                int i5 = 0;
                for (int i6 = 0; i6 < length; i6++) {
                    cs0 cs0Var = cs0VarArr[i4][i6];
                    StringBuilder sb2 = this.F0;
                    sb2.append(i4);
                    sb2.append(i6);
                    if ((cs0Var instanceof ds0) && njd.c(((ds0) cs0Var).a, TL_keyboard.TL_inlineButtonTypeBuy.class) && (s1(this.k).flags & 4) != 0) {
                        m = ki6.M0(2131746947, null);
                    } else {
                        String d = cs0Var.d();
                        if (d == null) {
                            d = "";
                        }
                        m = nz3.m(d, aje.q2.getFontMetricsInt(), false, null, 0);
                    }
                    StaticLayout staticLayout = new StaticLayout(m, aje.q2, nm.M(2000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    if (staticLayout.getLineCount() > 0) {
                        float lineWidth = staticLayout.getLineWidth(0);
                        float lineLeft = staticLayout.getLineLeft(0);
                        if (lineLeft < lineWidth) {
                            lineWidth -= lineLeft;
                        }
                        if (cs0Var.c() != 0) {
                            lineWidth += nm.M(36.0f);
                        }
                        if (cs0Var.b() != 0) {
                            lineWidth += nm.M(36.0f);
                        }
                        i5 = ss6.e(4.0f, (int) Math.ceil(lineWidth), i5);
                    }
                }
                this.x0 = Math.max(this.x0, ((length - 1) * nm.M(5.0f)) + ((nm.M(12.0f) + i5) * length));
            }
        }
    }

    public final long y0() {
        cic cicVar = this.k.peer_id;
        if (cicVar instanceof ric) {
            return cicVar.chat_id;
        }
        if (cicVar instanceof pic) {
            return cicVar.channel_id;
        }
        return 0L;
    }

    public final String y1() {
        TLRPC.Document L0 = L0();
        if (L0 != null) {
            return L0.mime_type;
        }
        boolean z = s1(this.k) instanceof TLRPC.TL_messageMediaInvoice;
        TLRPC.Message message = this.k;
        if (!z) {
            return s1(message) instanceof TLRPC.TL_messageMediaPhoto ? "image/jpeg" : (!(s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) || s1(this.k).webpage.photo == null) ? "" : "image/jpeg";
        }
        f2d f2dVar = ((TLRPC.TL_messageMediaInvoice) s1(message)).webPhoto;
        return f2dVar != null ? f2dVar.mime_type : "";
    }

    public final boolean y2() {
        TLRPC.Message message;
        if (!fna.B0 || b4() || this.X2 || this.D == 27 || D4() || (message = this.k) == null || message.isThreadMessage) {
            return false;
        }
        byte b = this.a3;
        if (b == 0) {
            b = A5() ? (byte) 2 : (byte) 1;
            this.a3 = b;
        }
        if ((b == 2 || E0(this.k) > 0) && !c3()) {
            return (this.G == null && d1() == 0 && !this.k.post) ? false : true;
        }
        return false;
    }

    public final boolean y5() {
        bcf bcfVar;
        return (!O2(true) || (bcfVar = this.o3) == null) ? this.z0 : bcfVar.b();
    }

    public final boolean z() {
        if (p3(this.k)) {
            return false;
        }
        TLRPC.Message message = this.k;
        if (message instanceof TLRPC.TL_messageService) {
            return message.reactions_are_possible;
        }
        return true;
    }

    public final ArrayList z0() {
        ArrayList arrayList = new ArrayList();
        if (this.k.reactions != null) {
            for (int i = 0; i < this.k.reactions.results.size(); i++) {
                if (this.k.reactions.results.get(i).chosen) {
                    arrayList.add(id9.e(this.k.reactions.results.get(i).reaction));
                }
            }
        }
        return arrayList;
    }

    public final boolean z2() {
        TLRPC.MessageMedia messageMedia = this.k.media;
        return (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || messageMedia.extended_media.isEmpty()) ? false : true;
    }

    public final boolean z4() {
        TLRPC.Message message = this.k;
        if (message.send_state == 2 && message.id < 0) {
            return true;
        }
        if (!this.r1 || message.id <= 0) {
            return false;
        }
        return message.date < ConnectionsManager.getInstance(this.K1).getCurrentTime() - (this.k.video_processing_pending ? yv7.W4 : 60);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if (r0.signature_profiles != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x005d, code lost:
    
        if (E0(r9.k) == 489000) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean z5() {
        boolean z;
        hfc hfcVar;
        if (this.D != 27) {
            if (!this.k2 && !this.o2 && !this.m2 && this.n2 == null && this.q2 == 0) {
                if (E0(this.k) < 0) {
                    tub O0 = gj7.w1(this.K1).O0(Long.valueOf(-E0(this.k)));
                    if (!p3(this.k) || !pe2.V(O0)) {
                        if (O0 != null) {
                        }
                        z = false;
                    }
                }
                if (D4() || (!C3() && !B3() && !z && this.T == 0 && ((hfcVar = this.k.fwd_from) == null || hfcVar.saved_from_peer == null))) {
                }
            }
            return true;
        }
        return false;
    }

    public xa7(int i, TLRPC.Message message, String str, String str2, String str3, boolean z, boolean z2, boolean z4, boolean z5) {
        this.D = 1000;
        this.U = ub2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
        this.a = z ? (byte) 2 : (byte) 1;
        this.K1 = i;
        this.b = str2;
        this.c = str3;
        this.v = str;
        this.k = message;
        this.f = z2;
        this.g = z4;
        this.i = z5;
    }

    public xa7(int i, TLRPC.Message message, boolean z, boolean z2) {
        this(i, message, null, null, null, null, null, z, z2, 0L);
    }

    public xa7(int i, TLRPC.Message message, xa7 xa7Var, boolean z, boolean z2) {
        this(i, message, xa7Var, null, null, null, null, z, z2, 0L);
    }

    public xa7(int i, TLRPC.Message message, AbstractMap abstractMap, AbstractMap abstractMap2, boolean z, boolean z2) {
        this(i, message, abstractMap, abstractMap2, z, z2, 0L);
    }

    public xa7(int i, TLRPC.Message message, AbstractMap abstractMap, AbstractMap abstractMap2, boolean z, boolean z2, long j) {
        this(i, message, null, abstractMap, abstractMap2, null, null, z, z2, j);
    }

    public xa7(int i, TLRPC.Message message, xo6 xo6Var, xo6 xo6Var2, boolean z, boolean z2) {
        this(i, message, null, null, null, xo6Var, xo6Var2, z, z2, 0L, false, false, false, 0);
    }

    public xa7(int i, TLRPC.Message message, xa7 xa7Var, AbstractMap abstractMap, AbstractMap abstractMap2, xo6 xo6Var, xo6 xo6Var2, boolean z, boolean z2, long j) {
        this(i, message, xa7Var, abstractMap, abstractMap2, xo6Var, xo6Var2, z, z2, j, false, false, false, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    public xa7(int i, TLRPC.Message message, xa7 xa7Var, AbstractMap abstractMap, AbstractMap abstractMap2, xo6 xo6Var, xo6 xo6Var2, boolean z, boolean z2, long j, boolean z4, boolean z5, boolean z6, int i2) {
        AbstractMap abstractMap3;
        xo6 xo6Var3;
        ?? r15;
        TextPaint textPaint;
        this.D = 1000;
        this.U = ub2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
        aje.N();
        this.k2 = z4;
        this.l2 = z5;
        this.o2 = z6 || E0(message) == b6f.h(i).e();
        this.q2 = i2;
        this.K1 = i;
        this.k = message;
        this.C = xa7Var;
        this.T = j;
        this.n1 = !message.out && message.unread;
        TLRPC.Message message2 = message.replyMessage;
        if (message2 != null) {
            xo6Var3 = xo6Var;
            r15 = 0;
            abstractMap3 = abstractMap;
            this.C = new xa7(i, message2, null, abstractMap3, abstractMap2, xo6Var3, xo6Var2, false, z2, j);
        } else {
            abstractMap3 = abstractMap;
            xo6Var3 = xo6Var;
            r15 = 0;
        }
        cic cicVar = message.from_id;
        if (cicVar instanceof tic) {
            l2(abstractMap3, xo6Var3, cicVar.user_id);
        }
        if (!J2(message)) {
            if (message.voiceTranscription != null && !message.voiceTranscriptionLocal && message.voiceTranscriptionId == 0 && message.voiceTranscriptionFinal && message.voiceTranscriptionRated) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionOpen = r15;
                message.voiceTranscriptionFinal = r15;
                message.voiceTranscriptionRated = r15;
                message.voiceTranscriptionExpanded = r15;
            }
        } else if (!message.voiceTranscriptionLocal || message.voiceTranscription == null) {
            if (message.message.equals(message.voiceTranscription) && message.voiceTranscriptionFinal) {
                message.voiceTranscriptionWords = V5(message);
            } else {
                boolean z7 = message.voiceTranscription == null ? true : r15;
                message.voiceTranscription = message.message;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionRated = true;
                message.voiceTranscriptionId = 0L;
                message.voiceTranscriptionWords = V5(message);
                if (z7 && !message.voiceTranscriptionExpanded) {
                    message.voiceTranscriptionOpen = true;
                }
            }
        }
        q6(abstractMap3, abstractMap2, xo6Var3, xo6Var2);
        a6();
        if (z) {
            gj7.w1(i).o4.a(this.k);
            v6(r15);
        }
        x5();
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(this.k.date * 1000);
        int i3 = gregorianCalendar.get(6);
        int i4 = gregorianCalendar.get(1);
        int i5 = gregorianCalendar.get(2);
        Integer valueOf = Integer.valueOf(i4);
        Integer valueOf2 = Integer.valueOf(i5);
        Integer valueOf3 = Integer.valueOf(i3);
        Object[] objArr = new Object[3];
        objArr[r15] = valueOf;
        objArr[1] = valueOf2;
        objArr[2] = valueOf3;
        this.W = String.format("%d_%02d_%02d", objArr);
        this.X = (i3 * 1000000) + (i5 * 10000) + i4;
        Integer valueOf4 = Integer.valueOf(i4);
        Integer valueOf5 = Integer.valueOf(i5);
        Object[] objArr2 = new Object[2];
        objArr2[r15] = valueOf4;
        objArr2[1] = valueOf5;
        this.Y = String.format("%d_%02d", objArr2);
        Q(r15);
        l0();
        if (z) {
            if (s1(this.k) instanceof TLRPC.TL_messageMediaGame) {
                textPaint = aje.r2;
            } else {
                textPaint = aje.i2;
            }
            int[] iArr = i() ? new int[1] : null;
            CharSequence m = nz3.m(this.v, textPaint.getFontMetricsInt(), r15, iArr, r15);
            this.v = m;
            Spannable O5 = O5(m, textPaint.getFontMetricsInt());
            this.v = O5;
            if (iArr != null && iArr[r15] > 1) {
                R5(O5, iArr);
            }
            I(iArr);
            H();
            a6();
            TLRPC.Document L0 = L0();
            if (L0 != null) {
                this.H1 = at3.f(L0, aje.Wc, 1.0f, null);
            }
        }
        this.S1 = z;
        s0(r15);
        if (z2) {
            L(true);
        }
    }

    public xa7(int i, TL_stories.StoryItem storyItem) {
        this.D = 1000;
        this.U = ub2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
        this.K1 = i;
        this.l = storyItem;
        if (storyItem != null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            this.k = tL_message;
            tL_message.id = storyItem.messageId;
            tL_message.realId = storyItem.id;
            tL_message.date = storyItem.date;
            tL_message.dialog_id = storyItem.dialogId;
            tL_message.message = storyItem.caption;
            tL_message.entities = storyItem.entities;
            tL_message.media = storyItem.media;
            tL_message.attachPath = storyItem.attachPath;
        }
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
    }
}
