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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.x;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class z77 {
    public static CharSequence[] A3;
    public static SpannableStringBuilder B3;
    public static SpannableStringBuilder C3;
    public static Pattern v3;
    public static Pattern w3;
    public static Pattern x3;
    public static final String[] y3 = {" vs. ", " vs ", " versus ", " ft. ", " ft ", " featuring ", " feat. ", " feat ", " presents ", " pres. ", " pres ", " and ", " & ", " . "};
    public static Pattern z3;
    public CharSequence A;
    public ds6 A0;
    public boolean A1;
    public trc A2;
    public SpannableString B;
    public boolean B0;
    public ArrayList B1;
    public boolean B2;
    public z77 C;
    public boolean C0;
    public String C1;
    public ArrayList C2;
    public int D;
    public String D0;
    public mfc D1;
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
    public final ijb H1;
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
    public final snb L1;
    public boolean L2;
    public boolean M;
    public boolean M0;
    public boolean M1;
    public boolean M2;
    public boolean N;
    public boolean N0;
    public v77 N1;
    public boolean N2;
    public boolean O;
    public boolean O0;
    public boolean O1;
    public TLRPC.TL_textWithEntities O2;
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
    public na2 U;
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
    public boolean W2;
    public final int X;
    public String X0;
    public float X1;
    public Boolean X2;
    public final String Y;
    public String Y0;
    public boolean Y1;
    public boolean Y2;
    public boolean Z;
    public dnc Z0;
    public boolean Z1;
    public byte Z2;
    public byte a;
    public boolean a0;
    public mfc a1;
    public StringBuilder a2;
    public byte a3;
    public final String b;
    public float b0;
    public boolean b1;
    public ArrayList b2;
    public byte b3;
    public String c;
    public float c0;
    public boolean c1;
    public boolean c2;
    public Integer c3;
    public long d;
    public int d0;
    public boolean d1;
    public CharSequence d2;
    public Boolean d3;
    public long e;
    public long e0;
    public int e1;
    public int e2;
    public SpannableString e3;
    public final boolean f;
    public long f0;
    public long f1;
    public tq5 f2;
    public SpannableString f3;
    public final boolean g;
    public float g0;
    public gnc g1;
    public tq5 g2;
    public Integer g3;
    public Boolean h;
    public float h0;
    public boolean h1;
    public boolean h2;
    public st9 h3;
    public final boolean i;
    public int i0;
    public boolean i1;
    public bnc i2;
    public tad i3;
    public f8b j;
    public int j0;
    public fyb j1;
    public final Drawable[] j2;
    public int j3;
    public fac k;
    public double k0;
    public boolean k1;
    public final boolean k2;
    public edd k3;
    public final e0d l;
    public boolean l0;
    public boolean l1;
    public final boolean l2;
    public boolean l3;
    public s8b m;
    public boolean m0;
    public int m1;
    public boolean m2;
    public Boolean m3;
    public TLRPC.Document n;
    public TLObject n0;
    public boolean n1;
    public Drawable n2;
    public ArrayList n3;
    public Long o;
    public TLRPC.Photo o0;
    public boolean o1;
    public boolean o2;
    public TLRPC.Document o3;
    public boolean p;
    public ArrayList p0;
    public boolean p1;
    public boolean p2;
    public aof p3;
    public boolean q;
    public ArrayList q0;
    public boolean q1;
    public final int q2;
    public aof q3;
    public boolean r;
    public bmf r0;
    public boolean r1;
    public pe r2;
    public aof r3;
    public dbd s;
    public ArrayList s0;
    public boolean s1;
    public byte[] s2;
    public boolean s3;
    public boolean t;
    public boolean t0;
    public boolean t1;
    public boolean t2;
    public Integer t3;
    public String u;
    public boolean u0;
    public boolean u1;
    public Boolean u2;
    public Float u3;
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
    public fp9 z2;

    /* JADX WARN: Code restructure failed: missing block: B:416:0x046c, code lost:
    
        if (r10.until_date != r15.until_date) goto L205;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x1cbd  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x1d0c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x1d11  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x1da6  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x04e5 A[LOOP:0: B:421:0x04a3->B:435:0x04e5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:436:0x04fe A[EDGE_INSN: B:436:0x04fe->B:437:0x04fe BREAK  A[LOOP:0: B:421:0x04a3->B:435:0x04e5], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x1d9d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x1d0e  */
    /* JADX WARN: Removed duplicated region for block: B:744:0x0cd8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z77(int i, snb snbVar, ArrayList arrayList, HashMap hashMap, iqb iqbVar, int[] iArr, boolean z) {
        s8d s8dVar;
        String str;
        TLRPC.ChannelParticipant channelParticipant;
        TLRPC.ChannelParticipant channelParticipant2;
        iqb iqbVar2;
        StringBuilder sb;
        SpannableString spannableString;
        SpannableString spannableString2;
        SpannableString spannableString3;
        boolean z2;
        SpannableString spannableString4;
        int i2;
        CharSequence T5;
        fac facVar;
        char c;
        String G;
        CharSequence T52;
        ArrayList<fec> arrayList2;
        tcd tcdVar;
        fac facVar2;
        ArrayList<fec> arrayList3;
        int i3;
        boolean z4;
        boolean z5;
        mfc mfcVar;
        TLRPC.Photo photo;
        bnc bncVar;
        String str2;
        jfc jfcVar;
        s8d s8dVar2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        StringBuilder sb2;
        boolean z6;
        char c2;
        int i4;
        String G2;
        int i5;
        boolean z7;
        char c3;
        fac facVar3;
        fac facVar4;
        String str3;
        int[] iArr2;
        int i6;
        snb snbVar2 = snbVar;
        this.D = 1000;
        this.U = na2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
        this.L1 = snbVar2;
        this.K1 = i;
        s8d b2 = snbVar2.user_id > 0 ? gg7.w1(i).b2(Long.valueOf(snbVar2.user_id)) : null;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(snbVar2.date * 1000);
        int i7 = gregorianCalendar.get(6);
        int i8 = gregorianCalendar.get(1);
        int i9 = gregorianCalendar.get(2);
        this.W = String.format("%d_%02d_%02d", Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i7));
        this.X = (i7 * 100000) + (i9 * 1000) + i8;
        this.Y = String.format("%d_%02d", Integer.valueOf(i8), Integer.valueOf(i9));
        snc sncVar = new snc();
        sncVar.channel_id = iqbVar.id;
        tnb tnbVar = snbVar2.action;
        if (tnbVar instanceof hob) {
            String str4 = ((hob) tnbVar).new_value;
            if (iqbVar.megagroup) {
                this.v = T5(rf6.Y(2131750941, "EventLogEditedGroupTitle", str4), "un1", b2);
            } else {
                this.v = T5(rf6.Y(2131750946, "EventLogEditedChannelTitle", str4), "un1", b2);
            }
        } else if (tnbVar instanceof eob) {
            eob eobVar = (eob) tnbVar;
            whc whcVar = new whc();
            this.k = whcVar;
            if (eobVar.new_photo instanceof TLRPC.TL_photoEmpty) {
                whcVar.action = new vac();
                if (iqbVar.megagroup) {
                    this.v = T5(rf6.L0(2131750851), "un1", b2);
                } else {
                    this.v = T5(rf6.L0(2131750858), "un1", b2);
                }
            } else {
                whcVar.action = new yac();
                this.k.action.photo = eobVar.new_photo;
                if (iqbVar.megagroup) {
                    if (W4()) {
                        this.v = T5(rf6.L0(2131750940), "un1", b2);
                    } else {
                        this.v = T5(rf6.L0(2131750943), "un1", b2);
                    }
                } else if (W4()) {
                    this.v = T5(rf6.L0(2131750945), "un1", b2);
                } else {
                    this.v = T5(rf6.L0(2131750948), "un1", b2);
                }
            }
        } else if (tnbVar instanceof xob) {
            if (iqbVar.megagroup) {
                this.v = T5(rf6.L0(2131750901), "un1", b2);
            } else {
                this.v = T5(rf6.L0(2131750969), "un1", b2);
            }
        } else if (tnbVar instanceof apb) {
            whc whcVar2 = new whc();
            this.k = whcVar2;
            whcVar2.action = new wac();
            this.k.action.user_id = snbVar2.user_id;
            if (iqbVar.megagroup) {
                this.v = T5(rf6.L0(2131750896), "un1", b2);
            } else {
                this.v = T5(rf6.L0(2131750897), "un1", b2);
            }
        } else if (tnbVar instanceof wob) {
            whc whcVar3 = new whc();
            this.k = whcVar3;
            whcVar3.action = new rac();
            long G1 = G1(((wob) tnbVar).participant.peer);
            TLObject b22 = G1 > 0 ? gg7.w1(i).b2(Long.valueOf(G1)) : gg7.w1(i).O0(Long.valueOf(-G1));
            bnc bncVar2 = this.k.from_id;
            if (!(bncVar2 instanceof wnc) || G1 != bncVar2.user_id) {
                CharSequence T53 = T5(rf6.L0(2131751000), "un2", b22);
                this.v = T53;
                this.v = T5(T53, "un1", b2);
            } else if (iqbVar.megagroup) {
                this.v = T5(rf6.L0(2131750901), "un1", b2);
            } else {
                this.v = T5(rf6.L0(2131750969), "un1", b2);
            }
        } else {
            if (tnbVar instanceof dpb) {
                s8dVar = b2;
                str = "";
                dpb dpbVar = (dpb) tnbVar;
                channelParticipant = dpbVar.prev_participant;
                channelParticipant2 = dpbVar.new_participant;
            } else {
                boolean z8 = tnbVar instanceof epb;
                if (z8) {
                    epb epbVar = (epb) tnbVar;
                    if ((epbVar.prev_participant instanceof TLRPC.TL_channelParticipantAdmin) && (epbVar.new_participant instanceof TLRPC.TL_channelParticipant)) {
                        epb epbVar2 = (epb) tnbVar;
                        channelParticipant = epbVar2.prev_participant;
                        channelParticipant2 = epbVar2.new_participant;
                        s8dVar = b2;
                        str = "";
                    }
                }
                if (tnbVar instanceof mob) {
                    mob mobVar = (mob) tnbVar;
                    thc thcVar = new thc();
                    this.k = thcVar;
                    thcVar.realId = -1;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = mobVar.prev_banned_rights;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights3 = mobVar.new_banned_rights;
                    StringBuilder sb3 = new StringBuilder(rf6.L0(2131750963));
                    tL_chatBannedRights2 = tL_chatBannedRights2 == null ? new TLRPC.TL_chatBannedRights() : tL_chatBannedRights2;
                    tL_chatBannedRights3 = tL_chatBannedRights3 == null ? new TLRPC.TL_chatBannedRights() : tL_chatBannedRights3;
                    if (tL_chatBannedRights2.send_messages != tL_chatBannedRights3.send_messages) {
                        sb3.append("\n\n");
                        zo6.w(sb3, !tL_chatBannedRights3.send_messages ? '+' : '-', ' ', 2131750840);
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
                        zo6.w(sb3, !tL_chatBannedRights3.send_stickers ? '+' : '-', ' ', 2131750837);
                    }
                    if (tL_chatBannedRights2.send_media != tL_chatBannedRights3.send_media) {
                        if (!z7) {
                            sb3.append(c3);
                            z7 = true;
                        }
                        sb3.append(c3);
                        zo6.w(sb3, !tL_chatBannedRights3.send_media ? '+' : '-', ' ', 2131750841);
                    }
                    if (tL_chatBannedRights2.send_polls != tL_chatBannedRights3.send_polls) {
                        if (!z7) {
                            sb3.append('\n');
                            z7 = true;
                        }
                        sb3.append('\n');
                        zo6.w(sb3, !tL_chatBannedRights3.send_polls ? '+' : '-', ' ', 2131750839);
                    }
                    if (tL_chatBannedRights2.embed_links != tL_chatBannedRights3.embed_links) {
                        if (!z7) {
                            sb3.append('\n');
                            z7 = true;
                        }
                        sb3.append('\n');
                        zo6.w(sb3, !tL_chatBannedRights3.embed_links ? '+' : '-', ' ', 2131750842);
                    }
                    if (tL_chatBannedRights2.change_info != tL_chatBannedRights3.change_info) {
                        if (!z7) {
                            sb3.append('\n');
                            z7 = true;
                        }
                        sb3.append('\n');
                        zo6.w(sb3, !tL_chatBannedRights3.change_info ? '+' : '-', ' ', 2131750847);
                    }
                    if (tL_chatBannedRights2.invite_users != tL_chatBannedRights3.invite_users) {
                        if (!z7) {
                            sb3.append('\n');
                            z7 = true;
                        }
                        sb3.append('\n');
                        zo6.w(sb3, !tL_chatBannedRights3.invite_users ? '+' : '-', ' ', 2131750845);
                    }
                    if (tL_chatBannedRights2.pin_messages != tL_chatBannedRights3.pin_messages) {
                        if (!z7) {
                            sb3.append('\n');
                        }
                        sb3.append('\n');
                        zo6.w(sb3, !tL_chatBannedRights3.pin_messages ? '+' : '-', ' ', 2131750844);
                    }
                    if (tL_chatBannedRights2.edit_rank != tL_chatBannedRights3.edit_rank) {
                        if (!z7) {
                            sb3.append('\n');
                        }
                        sb3.append('\n');
                        zo6.w(sb3, !tL_chatBannedRights3.edit_rank ? '+' : '-', ' ', 2131750846);
                    }
                    if (tL_chatBannedRights2.send_reactions != tL_chatBannedRights3.send_reactions) {
                        if (!z7) {
                            sb3.append('\n');
                        }
                        sb3.append('\n');
                        zo6.w(sb3, !tL_chatBannedRights3.send_reactions ? '+' : '-', ' ', 2131750838);
                    }
                    this.v = sb3.toString();
                } else {
                    if (z8) {
                        epb epbVar3 = (epb) tnbVar;
                        thc thcVar2 = new thc();
                        this.k = thcVar2;
                        thcVar2.realId = -1;
                        long G12 = G1(epbVar3.prev_participant.peer);
                        TLObject b23 = G12 > 0 ? gg7.w1(i).b2(Long.valueOf(G12)) : gg7.w1(i).O0(Long.valueOf(-G12));
                        TLRPC.TL_chatBannedRights tL_chatBannedRights4 = epbVar3.prev_participant.banned_rights;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights5 = epbVar3.new_participant.banned_rights;
                        if (iqbVar.megagroup) {
                            if (tL_chatBannedRights5 != null && tL_chatBannedRights5.view_messages) {
                                if (tL_chatBannedRights4 != null) {
                                }
                            }
                            if (tL_chatBannedRights5 == null || pm.F1(tL_chatBannedRights5)) {
                                s8dVar2 = b2;
                                str = "";
                                tL_chatBannedRights = tL_chatBannedRights4;
                                sb2 = new StringBuilder(rf6.L0(2131743097));
                            } else {
                                sb2 = new StringBuilder();
                                int i10 = tL_chatBannedRights5.until_date - snbVar2.date;
                                int i11 = ((i10 / 60) / 60) / 24;
                                int i12 = i10 - (i11 * 86400);
                                tL_chatBannedRights = tL_chatBannedRights4;
                                int i13 = (i12 / 60) / 60;
                                str = "";
                                int i14 = (i12 - (i13 * 3600)) / 60;
                                int i15 = 0;
                                int i16 = 0;
                                while (true) {
                                    s8dVar2 = b2;
                                    if (i15 >= 3) {
                                        break;
                                    }
                                    if (i15 == 0) {
                                        if (i11 != 0) {
                                            G2 = rf6.G(i11, "Days", new Object[0]);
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
                                            b2 = s8dVar2;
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
                                                G2 = rf6.G(i13, "Hours", new Object[0]);
                                                i4 = i16 + 1;
                                                i5 = i4;
                                                if (G2 != null) {
                                                }
                                                if (i5 == 2) {
                                                }
                                            }
                                        } else if (i14 != 0) {
                                            i4 = i16 + 1;
                                            G2 = rf6.G(i14, "Minutes", new Object[0]);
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
                            String L0 = rf6.L0(2131750836);
                            StringBuilder sb4 = new StringBuilder(String.format(L0, n2(b23, this.k.entities, L0.indexOf("%1$s")), sb2.toString()));
                            TLRPC.TL_chatBannedRights tL_chatBannedRights6 = tL_chatBannedRights == null ? new TLRPC.TL_chatBannedRights() : tL_chatBannedRights;
                            tL_chatBannedRights5 = tL_chatBannedRights5 == null ? new TLRPC.TL_chatBannedRights() : tL_chatBannedRights5;
                            if (tL_chatBannedRights6.view_messages != tL_chatBannedRights5.view_messages) {
                                sb4.append("\n\n");
                                zo6.w(sb4, !tL_chatBannedRights5.view_messages ? '+' : '-', ' ', 2131750843);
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
                                zo6.w(sb4, !tL_chatBannedRights5.send_messages ? '+' : '-', ' ', 2131750840);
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
                                zo6.w(sb4, !tL_chatBannedRights5.send_stickers ? '+' : '-', ' ', 2131750837);
                            }
                            if (tL_chatBannedRights6.send_media != tL_chatBannedRights5.send_media) {
                                if (!z6) {
                                    sb4.append(c2);
                                    z6 = true;
                                }
                                sb4.append(c2);
                                zo6.w(sb4, !tL_chatBannedRights5.send_media ? '+' : '-', ' ', 2131750841);
                            }
                            if (tL_chatBannedRights6.send_polls != tL_chatBannedRights5.send_polls) {
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                zo6.w(sb4, !tL_chatBannedRights5.send_polls ? '+' : '-', ' ', 2131750839);
                            }
                            if (tL_chatBannedRights6.embed_links != tL_chatBannedRights5.embed_links) {
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                zo6.w(sb4, !tL_chatBannedRights5.embed_links ? '+' : '-', ' ', 2131750842);
                            }
                            if (tL_chatBannedRights6.change_info != tL_chatBannedRights5.change_info) {
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                zo6.w(sb4, !tL_chatBannedRights5.change_info ? '+' : '-', ' ', 2131750847);
                            }
                            if (tL_chatBannedRights6.invite_users != tL_chatBannedRights5.invite_users) {
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                zo6.w(sb4, !tL_chatBannedRights5.invite_users ? '+' : '-', ' ', 2131750845);
                            }
                            if (tL_chatBannedRights6.pin_messages != tL_chatBannedRights5.pin_messages) {
                                if (!z6) {
                                    sb4.append('\n');
                                }
                                sb4.append('\n');
                                zo6.w(sb4, !tL_chatBannedRights5.pin_messages ? '+' : '-', ' ', 2131750844);
                            }
                            if (tL_chatBannedRights6.edit_rank != tL_chatBannedRights5.edit_rank) {
                                if (!z6) {
                                    sb4.append('\n');
                                }
                                sb4.append('\n');
                                zo6.w(sb4, !tL_chatBannedRights5.edit_rank ? '+' : '-', ' ', 2131750846);
                            }
                            if (tL_chatBannedRights6.send_reactions != tL_chatBannedRights5.send_reactions) {
                                if (!z6) {
                                    sb4.append('\n');
                                }
                                sb4.append('\n');
                                zo6.w(sb4, !tL_chatBannedRights5.send_reactions ? '+' : '-', ' ', 2131750838);
                            }
                            this.v = sb4.toString();
                            snbVar2 = snbVar;
                            iqbVar2 = iqbVar;
                            s8dVar = s8dVar2;
                        }
                        s8dVar2 = b2;
                        str = "";
                        String L02 = (tL_chatBannedRights5 == null || !(tL_chatBannedRights4 == null || tL_chatBannedRights5.view_messages)) ? rf6.L0(2131750967) : rf6.L0(2131750968);
                        this.v = String.format(L02, n2(b23, this.k.entities, L02.indexOf("%1$s")));
                        snbVar2 = snbVar;
                        iqbVar2 = iqbVar;
                        s8dVar = s8dVar2;
                    } else {
                        s8d s8dVar3 = b2;
                        str = "";
                        if (tnbVar instanceof vpb) {
                            vpb vpbVar = (vpb) tnbVar;
                            facVar2 = vpbVar.message;
                            s8dVar = s8dVar3;
                            if (s8dVar3 != null && s8dVar.id == 136817688 && (jfcVar = facVar2.fwd_from) != null && (jfcVar.from_id instanceof snc)) {
                                iqb O0 = gg7.w1(i).O0(Long.valueOf(vpbVar.message.fwd_from.from_id.channel_id));
                                fac facVar5 = vpbVar.message;
                                if ((facVar5 instanceof uhc) || !facVar5.pinned) {
                                    this.v = T5(rf6.L0(2131750813), "un1", O0);
                                } else {
                                    this.v = T5(rf6.L0(2131750891), "un1", O0);
                                }
                            } else if ((facVar2 instanceof uhc) || !facVar2.pinned) {
                                this.v = T5(rf6.L0(2131750813), "un1", s8dVar);
                            } else {
                                this.v = T5(rf6.L0(2131750891), "un1", s8dVar);
                            }
                        } else {
                            s8dVar = s8dVar3;
                            if (tnbVar instanceof kpb) {
                                facVar2 = ((kpb) tnbVar).message;
                                if ((s1(facVar2) instanceof hgc) && ((hgc) s1(facVar2)).poll.quiz) {
                                    this.v = T5(rf6.L0(2131750830), "un1", s8dVar);
                                } else {
                                    this.v = T5(rf6.L0(2131750831), "un1", s8dVar);
                                }
                            } else {
                                if (tnbVar instanceof tpb) {
                                    if (((tpb) tnbVar).new_value) {
                                        this.v = T5(rf6.L0(2131750819), "un1", s8dVar);
                                    } else {
                                        this.v = T5(rf6.L0(2131750820), "un1", s8dVar);
                                    }
                                } else if (tnbVar instanceof cpb) {
                                    this.v = T5(rf6.L0(2131750829), "un1", s8dVar);
                                } else if (tnbVar instanceof spb) {
                                    if (((spb) tnbVar).value) {
                                        this.v = T5(rf6.L0(2131750817), "un1", s8dVar);
                                    } else {
                                        this.v = T5(rf6.L0(2131750818), "un1", s8dVar);
                                    }
                                } else if (tnbVar instanceof ppb) {
                                    if (((ppb) tnbVar).new_value) {
                                        this.v = T5(rf6.L0(2131750821), "un1", s8dVar);
                                    } else {
                                        this.v = T5(rf6.L0(2131750822), "un1", s8dVar);
                                    }
                                } else if (tnbVar instanceof nob) {
                                    facVar2 = ((nob) tnbVar).message;
                                    if (s8dVar == null || s8dVar.id != gg7.w1(i).R3) {
                                        this.v = T5(rf6.L0(2131750961), "un1", s8dVar);
                                    } else {
                                        this.v = rf6.L0(2131750961).replace("un1", iif.r(s8dVar));
                                    }
                                } else {
                                    if (tnbVar instanceof bob) {
                                        bob bobVar = (bob) tnbVar;
                                        long j = bobVar.new_value;
                                        long j2 = bobVar.prev_value;
                                        iqbVar2 = iqbVar;
                                        if (iqbVar2.megagroup) {
                                            if (j == 0) {
                                                iqb O02 = gg7.w1(i).O0(Long.valueOf(j2));
                                                CharSequence T54 = T5(rf6.L0(2131750855), "un1", s8dVar);
                                                this.v = T54;
                                                this.v = T5(T54, "un2", O02);
                                            } else {
                                                iqb O03 = gg7.w1(i).O0(Long.valueOf(j));
                                                CharSequence T55 = T5(rf6.L0(2131750980), "un1", s8dVar);
                                                this.v = T55;
                                                this.v = T5(T55, "un2", O03);
                                            }
                                        } else if (j == 0) {
                                            iqb O04 = gg7.w1(i).O0(Long.valueOf(j2));
                                            CharSequence T56 = T5(rf6.L0(2131750854), "un1", s8dVar);
                                            this.v = T56;
                                            this.v = T5(T56, "un2", O04);
                                        } else {
                                            iqb O05 = gg7.w1(i).O0(Long.valueOf(j));
                                            CharSequence T57 = T5(rf6.L0(2131750979), "un1", s8dVar);
                                            this.v = T57;
                                            this.v = T5(T57, "un2", O05);
                                        }
                                    } else {
                                        iqbVar2 = iqbVar;
                                        if (!(tnbVar instanceof rpb)) {
                                            if (tnbVar instanceof unb) {
                                                this.v = T5(rf6.L0(iqbVar2.megagroup ? 2131750944 : 2131750949), "un1", s8dVar);
                                                facVar2 = new thc();
                                                facVar2.out = false;
                                                facVar2.unread = false;
                                                wnc wncVar = new wnc();
                                                facVar2.from_id = wncVar;
                                                wncVar.user_id = snbVar.user_id;
                                                facVar2.peer_id = sncVar;
                                                facVar2.date = snbVar.date;
                                                unb unbVar = (unb) snbVar.action;
                                                facVar2.message = unbVar.new_value;
                                                if (TextUtils.isEmpty(unbVar.prev_value)) {
                                                    str2 = str;
                                                    facVar2.media = new vfc();
                                                } else {
                                                    ogc ogcVar = new ogc();
                                                    facVar2.media = ogcVar;
                                                    ogcVar.webpage = new edd();
                                                    tcd tcdVar2 = facVar2.media.webpage;
                                                    tcdVar2.flags = 10;
                                                    str2 = str;
                                                    tcdVar2.display_url = str2;
                                                    tcdVar2.url = str2;
                                                    tcdVar2.site_name = rf6.L0(2131750890);
                                                    facVar2.media.webpage.description = ((unb) snbVar.action).prev_value;
                                                }
                                                snbVar2 = snbVar;
                                                str = str2;
                                            } else {
                                                if (tnbVar instanceof TLRPC.TL_channelAdminLogEventActionChangeTheme) {
                                                    this.v = T5(rf6.L0(iqbVar2.megagroup ? 2131750942 : 2131750947), "un1", s8dVar);
                                                    facVar = new thc();
                                                    facVar.out = false;
                                                    facVar.unread = false;
                                                    wnc wncVar2 = new wnc();
                                                    facVar.from_id = wncVar2;
                                                    wncVar2.user_id = snbVar.user_id;
                                                    facVar.peer_id = sncVar;
                                                    facVar.date = snbVar.date;
                                                    TLRPC.TL_channelAdminLogEventActionChangeTheme tL_channelAdminLogEventActionChangeTheme = (TLRPC.TL_channelAdminLogEventActionChangeTheme) snbVar.action;
                                                    facVar.message = tL_channelAdminLogEventActionChangeTheme.new_value;
                                                    if (TextUtils.isEmpty(tL_channelAdminLogEventActionChangeTheme.prev_value)) {
                                                        facVar.media = new vfc();
                                                    } else {
                                                        ogc ogcVar2 = new ogc();
                                                        facVar.media = ogcVar2;
                                                        ogcVar2.webpage = new edd();
                                                        tcd tcdVar3 = facVar.media.webpage;
                                                        tcdVar3.flags = 10;
                                                        tcdVar3.display_url = str;
                                                        tcdVar3.url = str;
                                                        tcdVar3.site_name = rf6.L0(2131750889);
                                                        facVar.media.webpage.description = ((TLRPC.TL_channelAdminLogEventActionChangeTheme) snbVar.action).prev_value;
                                                    }
                                                } else if (tnbVar instanceof iob) {
                                                    String str5 = ((iob) tnbVar).new_value;
                                                    boolean isEmpty = TextUtils.isEmpty(str5);
                                                    boolean z9 = iqbVar2.megagroup;
                                                    if (isEmpty) {
                                                        this.v = T5(rf6.L0(z9 ? 2131750856 : 2131750859), "un1", s8dVar);
                                                    } else {
                                                        this.v = T5(rf6.L0(z9 ? 2131750981 : 2131750995), "un1", s8dVar);
                                                    }
                                                    fac thcVar3 = new thc();
                                                    thcVar3.out = false;
                                                    thcVar3.unread = false;
                                                    wnc wncVar3 = new wnc();
                                                    thcVar3.from_id = wncVar3;
                                                    wncVar3.user_id = snbVar.user_id;
                                                    thcVar3.peer_id = sncVar;
                                                    thcVar3.date = snbVar.date;
                                                    if (TextUtils.isEmpty(str5)) {
                                                        thcVar3.message = str;
                                                    } else {
                                                        thcVar3.message = zo6.q(gg7.w1(i).S2, "/", str5, new StringBuilder("https://"));
                                                    }
                                                    ffc ffcVar = new ffc();
                                                    ffcVar.offset = 0;
                                                    ffcVar.length = thcVar3.message.length();
                                                    thcVar3.entities.add(ffcVar);
                                                    if (TextUtils.isEmpty(((iob) snbVar.action).prev_value)) {
                                                        thcVar3.media = new vfc();
                                                    } else {
                                                        ogc ogcVar3 = new ogc();
                                                        thcVar3.media = ogcVar3;
                                                        ogcVar3.webpage = new edd();
                                                        tcd tcdVar4 = thcVar3.media.webpage;
                                                        tcdVar4.flags = 10;
                                                        tcdVar4.display_url = str;
                                                        tcdVar4.url = str;
                                                        tcdVar4.site_name = rf6.L0(2131750888);
                                                        thcVar3.media.webpage.description = "https://" + gg7.w1(i).S2 + "/" + ((iob) snbVar.action).prev_value;
                                                    }
                                                    str = str;
                                                    snbVar2 = snbVar;
                                                    facVar2 = thcVar3;
                                                } else {
                                                    if (tnbVar instanceof qob) {
                                                        fac thcVar4 = new thc();
                                                        thcVar4.out = false;
                                                        thcVar4.unread = false;
                                                        thcVar4.peer_id = sncVar;
                                                        thcVar4.date = snbVar.date;
                                                        qob qobVar = (qob) snbVar.action;
                                                        fac facVar6 = qobVar.new_message;
                                                        fac facVar7 = qobVar.prev_message;
                                                        if (facVar7 != null) {
                                                            thcVar4.reply_to = facVar7.reply_to;
                                                            thcVar4.id = facVar7.id;
                                                        } else if (facVar6 != null) {
                                                            thcVar4.reply_to = facVar6.reply_to;
                                                            thcVar4.id = facVar6.id;
                                                        }
                                                        if (facVar6 == null || (bncVar = facVar6.from_id) == null) {
                                                            wnc wncVar4 = new wnc();
                                                            thcVar4.from_id = wncVar4;
                                                            wncVar4.user_id = snbVar.user_id;
                                                        } else {
                                                            thcVar4.from_id = bncVar;
                                                        }
                                                        if (s1(facVar6) == null || (s1(facVar6) instanceof vfc) || (s1(facVar6) instanceof ogc)) {
                                                            this.v = T5(rf6.L0(2131750937), "un1", s8dVar);
                                                            if (facVar6.action instanceof zbc) {
                                                                facVar6.media = new vfc();
                                                                thcVar4 = facVar6;
                                                            } else {
                                                                thcVar4.message = facVar6.message;
                                                                thcVar4.entities = facVar6.entities;
                                                                ogc ogcVar4 = new ogc();
                                                                thcVar4.media = ogcVar4;
                                                                ogcVar4.webpage = new edd();
                                                                thcVar4.media.webpage.site_name = rf6.L0(2131750893);
                                                                boolean isEmpty2 = TextUtils.isEmpty(facVar7.message);
                                                                mfc mfcVar2 = thcVar4.media;
                                                                if (isEmpty2) {
                                                                    mfcVar2.webpage.description = rf6.L0(2131750894);
                                                                } else {
                                                                    mfcVar2.webpage.description = facVar7.message;
                                                                    arrayList2 = facVar7.entities;
                                                                    thcVar4.reply_markup = facVar6.reply_markup;
                                                                    tcdVar = thcVar4.media.webpage;
                                                                    if (tcdVar != null) {
                                                                        tcdVar.flags = 10;
                                                                        tcdVar.display_url = str;
                                                                        tcdVar.url = str;
                                                                    }
                                                                    str = str;
                                                                    facVar2 = thcVar4;
                                                                    snbVar2 = snbVar;
                                                                    arrayList3 = arrayList2;
                                                                }
                                                            }
                                                            arrayList2 = null;
                                                            thcVar4.reply_markup = facVar6.reply_markup;
                                                            tcdVar = thcVar4.media.webpage;
                                                            if (tcdVar != null) {
                                                            }
                                                            str = str;
                                                            facVar2 = thcVar4;
                                                            snbVar2 = snbVar;
                                                            arrayList3 = arrayList2;
                                                        } else {
                                                            boolean equals = TextUtils.equals(facVar6.message, facVar7.message);
                                                            mfc s1 = s1(facVar6);
                                                            mfc s12 = s1(facVar7);
                                                            if (s12 == null) {
                                                                i3 = 2131750894;
                                                                z4 = false;
                                                                z5 = true;
                                                            } else {
                                                                if (s1.getClass() == s12.getClass()) {
                                                                    TLRPC.Photo photo2 = s1.photo;
                                                                    if (photo2 == null || (photo = s12.photo) == null) {
                                                                        i3 = 2131750894;
                                                                        mfcVar = s1;
                                                                    } else {
                                                                        i3 = 2131750894;
                                                                        mfcVar = photo2.id == photo.id ? s1 : mfcVar;
                                                                    }
                                                                    if (mfcVar.document == null || s12.document == null || s1(facVar6).document.id == s12.document.id) {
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
                                                                this.v = T5(rf6.L0(2131750999), "un1", s8dVar);
                                                            } else if (z4 && !equals) {
                                                                this.v = T5(rf6.L0(2131750938), "un1", s8dVar);
                                                            } else if (equals) {
                                                                this.v = T5(rf6.L0(2131750939), "un1", s8dVar);
                                                            } else {
                                                                this.v = T5(rf6.L0(2131750950), "un1", s8dVar);
                                                            }
                                                            mfc s13 = s1(facVar6);
                                                            thcVar4.media = s13;
                                                            if (!equals) {
                                                                s13.webpage = new edd();
                                                                thcVar4.media.webpage.site_name = rf6.L0(2131750895);
                                                                boolean isEmpty3 = TextUtils.isEmpty(facVar7.message);
                                                                mfc mfcVar3 = thcVar4.media;
                                                                if (isEmpty3) {
                                                                    mfcVar3.webpage.description = rf6.L0(i3);
                                                                } else {
                                                                    mfcVar3.webpage.description = facVar7.message;
                                                                    arrayList2 = facVar7.entities;
                                                                    thcVar4.reply_markup = facVar6.reply_markup;
                                                                    tcdVar = thcVar4.media.webpage;
                                                                    if (tcdVar != null) {
                                                                    }
                                                                    str = str;
                                                                    facVar2 = thcVar4;
                                                                    snbVar2 = snbVar;
                                                                    arrayList3 = arrayList2;
                                                                }
                                                            }
                                                            arrayList2 = null;
                                                            thcVar4.reply_markup = facVar6.reply_markup;
                                                            tcdVar = thcVar4.media.webpage;
                                                            if (tcdVar != null) {
                                                            }
                                                            str = str;
                                                            facVar2 = thcVar4;
                                                            snbVar2 = snbVar;
                                                            arrayList3 = arrayList2;
                                                        }
                                                        facVar3 = this.k;
                                                        if (facVar3 == null) {
                                                            facVar3 = new whc();
                                                            this.k = facVar3;
                                                        }
                                                        facVar3.message = this.v.toString();
                                                        this.k.from_id = new wnc();
                                                        fac facVar8 = this.k;
                                                        facVar8.from_id.user_id = snbVar2.user_id;
                                                        facVar8.date = snbVar2.date;
                                                        int i17 = iArr[0];
                                                        iArr[0] = i17 + 1;
                                                        facVar8.id = i17;
                                                        this.T = snbVar2.id;
                                                        facVar8.out = false;
                                                        facVar8.peer_id = new snc();
                                                        fac facVar9 = this.k;
                                                        facVar9.peer_id.channel_id = iqbVar2.id;
                                                        facVar9.unread = false;
                                                        MediaController x = MediaController.x();
                                                        this.d3 = null;
                                                        facVar4 = !(facVar2 instanceof uhc) ? null : facVar2;
                                                        if (facVar4 == null) {
                                                            facVar4.out = false;
                                                            facVar4.realId = facVar4.id;
                                                            int i18 = iArr[0];
                                                            iArr[0] = i18 + 1;
                                                            facVar4.id = i18;
                                                            facVar4.flags &= -32769;
                                                            facVar4.dialog_id = -iqbVar2.id;
                                                            if (snbVar2.action instanceof nob) {
                                                                i6 = facVar4.date;
                                                                facVar4.date = snbVar2.date;
                                                            } else {
                                                                i6 = 0;
                                                            }
                                                            z77 z77Var = new z77(this.K1, facVar4, (AbstractMap) null, (AbstractMap) null, true, true, this.T);
                                                            z77Var.V = i6;
                                                            z77Var.L1 = snbVar2;
                                                            na2 na2Var = z77Var.U;
                                                            na2 na2Var2 = na2.y;
                                                            if (na2Var != na2Var2) {
                                                                if (x.H(z77Var)) {
                                                                    z77 z77Var2 = x.y0;
                                                                    z77Var.b0 = z77Var2.b0;
                                                                    z77Var.i0 = z77Var2.i0;
                                                                }
                                                                str3 = str;
                                                                P(this.K1, snbVar2, arrayList, hashMap, z);
                                                                if (z) {
                                                                    arrayList.add(0, z77Var);
                                                                } else {
                                                                    arrayList.add(arrayList.size() - 1, z77Var);
                                                                }
                                                            } else {
                                                                str3 = str;
                                                                this.U = na2Var2;
                                                            }
                                                            if (arrayList3 != null) {
                                                                z77Var.B1 = arrayList3;
                                                                iArr2 = null;
                                                                z77Var.y = null;
                                                                z77Var.p0();
                                                                if ((snbVar2.action instanceof nob) || this.U == na2.y) {
                                                                    return;
                                                                }
                                                                P(this.K1, snbVar2, arrayList, hashMap, z);
                                                                if (z) {
                                                                    arrayList.add(0, this);
                                                                } else {
                                                                    arrayList.add(arrayList.size() - 1, this);
                                                                }
                                                                if (this.v == null) {
                                                                    this.v = str3;
                                                                }
                                                                TextPaint textPaint = s1(this.k) instanceof wfc ? ave.r2 : ave.i2;
                                                                int[] iArr3 = i() ? new int[1] : iArr2;
                                                                CharSequence o = wx3.o(this.v, textPaint.getFontMetricsInt(), iArr3);
                                                                this.v = o;
                                                                Spannable P5 = P5(o, textPaint.getFontMetricsInt());
                                                                this.v = P5;
                                                                if (iArr3 != null && iArr3[0] > 1) {
                                                                    S5(P5, iArr3);
                                                                }
                                                                I(iArr3);
                                                                b6();
                                                                y5();
                                                                l0();
                                                                if (x.H(this)) {
                                                                    z77 z77Var3 = x.y0;
                                                                    this.b0 = z77Var3.b0;
                                                                    this.i0 = z77Var3.i0;
                                                                }
                                                                o0(s8dVar);
                                                                this.S1 = true;
                                                                s0(false);
                                                                K();
                                                                return;
                                                            }
                                                        } else {
                                                            str3 = str;
                                                        }
                                                        iArr2 = null;
                                                        if (snbVar2.action instanceof nob) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    if (tnbVar instanceof znb) {
                                                        q6c q6cVar = ((znb) tnbVar).new_stickerset;
                                                        if (q6cVar == null || (q6cVar instanceof z6c)) {
                                                            this.v = T5(rf6.L0(2131750857), "un1", s8dVar);
                                                        } else {
                                                            this.v = T5(rf6.L0(2131750990), "un1", s8dVar);
                                                        }
                                                    } else if (tnbVar instanceof gob) {
                                                        q6c q6cVar2 = ((gob) tnbVar).new_stickerset;
                                                        if (q6cVar2 == null || (q6cVar2 instanceof z6c)) {
                                                            this.v = T5(rf6.L0(2131750852), "un1", s8dVar);
                                                        } else {
                                                            this.v = T5(rf6.L0(2131750972), "un1", s8dVar);
                                                        }
                                                    } else if (tnbVar instanceof cob) {
                                                        xpb xpbVar = ((cob) tnbVar).new_value;
                                                        if (xpbVar instanceof zpb) {
                                                            this.v = T5(rf6.L0(2131750853), "un1", s8dVar);
                                                        } else {
                                                            this.v = T5(rf6.Y(2131750978, "EventLogChangedLocation", ((ypb) xpbVar).address), "un1", s8dVar);
                                                        }
                                                    } else if (tnbVar instanceof upb) {
                                                        int i19 = ((upb) tnbVar).new_value;
                                                        if (i19 == 0) {
                                                            this.v = T5(rf6.L0(2131750816), "un1", s8dVar);
                                                        } else {
                                                            this.v = T5(rf6.Z(2131750815, i19 < 60 ? rf6.G(i19, "Seconds", new Object[0]) : i19 < 3600 ? rf6.G(i19 / 60, "Minutes", new Object[0]) : rf6.G((i19 / 60) / 60, "Hours", new Object[0])), "un1", s8dVar);
                                                        }
                                                    } else if (tnbVar instanceof mpb) {
                                                        this.v = T5(rf6.L0(((mpb) tnbVar).new_value ? 2131750825 : 2131750826), "un1", s8dVar);
                                                    } else if (tnbVar instanceof jpb) {
                                                        if (!gd2.T(iqbVar2) || (iqbVar2.megagroup && !iqbVar2.gigagroup)) {
                                                            this.v = T5(rf6.L0(2131750832), "un1", s8dVar);
                                                        } else {
                                                            this.v = T5(rf6.L0(2131750833), "un1", s8dVar);
                                                        }
                                                    } else if (tnbVar instanceof pob) {
                                                        if (!gd2.T(iqbVar2) || (iqbVar2.megagroup && !iqbVar2.gigagroup)) {
                                                            this.v = T5(rf6.L0(2131750931), "un1", s8dVar);
                                                        } else {
                                                            this.v = T5(rf6.L0(2131750932), "un1", s8dVar);
                                                        }
                                                    } else if (tnbVar instanceof bpb) {
                                                        long G13 = G1(((bpb) tnbVar).participant.peer);
                                                        TLObject b24 = G13 > 0 ? gg7.w1(i).b2(Long.valueOf(G13)) : gg7.w1(i).O0(Long.valueOf(-G13));
                                                        CharSequence T58 = T5(rf6.L0(2131750811), "un1", s8dVar);
                                                        this.v = T58;
                                                        this.v = T5(T58, "un2", b24);
                                                    } else if (tnbVar instanceof fpb) {
                                                        long G14 = G1(((fpb) tnbVar).participant.peer);
                                                        TLObject b25 = G14 > 0 ? gg7.w1(i).b2(Long.valueOf(G14)) : gg7.w1(i).O0(Long.valueOf(-G14));
                                                        CharSequence T59 = T5(rf6.L0(2131750809), "un1", s8dVar);
                                                        this.v = T59;
                                                        this.v = T5(T59, "un2", b25);
                                                    } else if (tnbVar instanceof opb) {
                                                        if (((opb) tnbVar).join_muted) {
                                                            this.v = T5(rf6.L0(2131750810), "un1", s8dVar);
                                                        } else {
                                                            this.v = T5(rf6.L0(2131750812), "un1", s8dVar);
                                                        }
                                                    } else if (tnbVar instanceof yob) {
                                                        yob yobVar = (yob) tnbVar;
                                                        if (yobVar.via_chatlist) {
                                                            this.v = T5(rf6.L0(gd2.V(iqbVar2) ? 2131754607 : 2131754605), "un1", s8dVar);
                                                        } else {
                                                            this.v = T5(rf6.L0(gd2.V(iqbVar2) ? 2131754608 : 2131754606), "un1", s8dVar);
                                                        }
                                                        kxb kxbVar = yobVar.invite;
                                                        if (kxbVar != null && !TextUtils.isEmpty(kxbVar.link)) {
                                                            this.v = TextUtils.concat(this.v, " ", yobVar.invite.link);
                                                        }
                                                    } else if (tnbVar instanceof qpb) {
                                                        qpb qpbVar = (qpb) tnbVar;
                                                        boolean z10 = gd2.T(iqbVar2) && !iqbVar2.megagroup;
                                                        if (qpbVar.new_value) {
                                                            if (z10) {
                                                                this.v = T5(rf6.L0(2131754642), "un1", s8dVar);
                                                            } else {
                                                                this.v = T5(rf6.L0(2131754641), "un1", s8dVar);
                                                            }
                                                        } else if (z10) {
                                                            this.v = T5(rf6.L0(2131754644), "un1", s8dVar);
                                                        } else {
                                                            this.v = T5(rf6.L0(2131754643), "un1", s8dVar);
                                                        }
                                                    } else if (tnbVar instanceof sob) {
                                                        CharSequence T510 = T5(rf6.Z(2131754647, new Object[0]), "un1", s8dVar);
                                                        this.v = T510;
                                                        this.v = T5(T510, "un2", ((sob) tnbVar).invite);
                                                    } else if (tnbVar instanceof uob) {
                                                        uob uobVar = (uob) tnbVar;
                                                        CharSequence T511 = T5(rf6.Z(2131754561, uobVar.invite.link), "un1", s8dVar);
                                                        this.v = T511;
                                                        this.v = T5(T511, "un2", uobVar.invite);
                                                    } else if (tnbVar instanceof tob) {
                                                        tob tobVar = (tob) tnbVar;
                                                        String str6 = tobVar.prev_invite.link;
                                                        if (str6 == null || !str6.equals(tobVar.new_invite.link)) {
                                                            T52 = T5(rf6.Z(2131754646, new Object[0]), "un1", s8dVar);
                                                            this.v = T52;
                                                        } else {
                                                            T52 = T5(rf6.Z(2131754645, new Object[0]), "un1", s8dVar);
                                                            this.v = T52;
                                                        }
                                                        CharSequence T512 = T5(T52, "un2", tobVar.prev_invite);
                                                        this.v = T512;
                                                        this.v = T5(T512, "un3", tobVar.new_invite);
                                                    } else if (tnbVar instanceof gpb) {
                                                        long G15 = G1(((gpb) tnbVar).participant.peer);
                                                        TLObject b26 = G15 > 0 ? gg7.w1(i).b2(Long.valueOf(G15)) : gg7.w1(i).O0(Long.valueOf(-G15));
                                                        double H = gd2.H(r10.participant) / 100.0d;
                                                        CharSequence T513 = T5(rf6.Y(2131754494, "ActionVolumeChanged", Integer.valueOf((int) (H > 0.0d ? Math.max(H, 1.0d) : 0.0d))), "un1", s8dVar);
                                                        this.v = T513;
                                                        this.v = T5(T513, "un2", b26);
                                                    } else if (tnbVar instanceof aob) {
                                                        boolean z11 = iqbVar2.megagroup;
                                                        int i20 = ((aob) tnbVar).new_value;
                                                        if (z11) {
                                                            if (i20 == 0) {
                                                                this.v = T5(rf6.L0(2131754531), "un1", s8dVar);
                                                            } else {
                                                                if (i20 > 86400) {
                                                                    c = 0;
                                                                    G = rf6.G(i20 / 86400, "Days", new Object[0]);
                                                                } else {
                                                                    c = 0;
                                                                    G = i20 >= 3600 ? rf6.G(i20 / 3600, "Hours", new Object[0]) : i20 >= 60 ? rf6.G(i20 / 60, "Minutes", new Object[0]) : rf6.G(i20, "Seconds", new Object[0]);
                                                                }
                                                                Object[] objArr = new Object[1];
                                                                objArr[c] = G;
                                                                this.v = T5(rf6.Z(2131754534, objArr), "un1", s8dVar);
                                                            }
                                                        } else if (i20 != 0) {
                                                            this.v = rf6.Y(2131754533, "ActionTTLChannelChanged", rf6.c0(i20));
                                                        } else {
                                                            this.v = rf6.L0(2131754532);
                                                        }
                                                    } else if (tnbVar instanceof zob) {
                                                        zob zobVar = (zob) tnbVar;
                                                        kxb kxbVar2 = zobVar.invite;
                                                        if ((kxbVar2 == null || !"https://t.me/+PublicChat".equals(kxbVar2.link)) && !(zobVar.invite instanceof nxb)) {
                                                            CharSequence T514 = T5(rf6.L0(2131748710), "un1", s8dVar);
                                                            this.v = T514;
                                                            CharSequence T515 = T5(T514, "un2", zobVar.invite);
                                                            this.v = T515;
                                                            this.v = T5(T515, "un3", gg7.w1(i).b2(Long.valueOf(zobVar.approved_by)));
                                                        } else {
                                                            CharSequence T516 = T5(rf6.L0(2131748709), "un1", s8dVar);
                                                            this.v = T516;
                                                            this.v = T5(T516, "un2", gg7.w1(i).b2(Long.valueOf(zobVar.approved_by)));
                                                        }
                                                    } else if (tnbVar instanceof ipb) {
                                                        facVar = ((ipb) tnbVar).message;
                                                        this.v = T5(rf6.L0(2131750834), "un1", s8dVar);
                                                    } else if (tnbVar instanceof vob) {
                                                        vob vobVar = (vob) tnbVar;
                                                        if (vobVar.user_id != snbVar.user_id) {
                                                            s8d b27 = gg7.w1(i).b2(Long.valueOf(vobVar.user_id));
                                                            if (!TextUtils.isEmpty(vobVar.prev_rank) && !TextUtils.isEmpty(vobVar.new_rank)) {
                                                                String Z = rf6.Z(2131750864, vobVar.prev_rank, vobVar.new_rank);
                                                                this.v = Z;
                                                                CharSequence T517 = T5(Z, "un1", s8dVar);
                                                                this.v = T517;
                                                                this.v = T5(T517, "un2", b27);
                                                            } else if (!TextUtils.isEmpty(vobVar.prev_rank) || TextUtils.isEmpty(vobVar.new_rank)) {
                                                                String Z2 = rf6.Z(2131750863, vobVar.prev_rank);
                                                                this.v = Z2;
                                                                CharSequence T518 = T5(Z2, "un1", s8dVar);
                                                                this.v = T518;
                                                                this.v = T5(T518, "un2", b27);
                                                            } else {
                                                                String Z3 = rf6.Z(2131750865, vobVar.new_rank);
                                                                this.v = Z3;
                                                                CharSequence T519 = T5(Z3, "un1", s8dVar);
                                                                this.v = T519;
                                                                this.v = T5(T519, "un2", b27);
                                                            }
                                                        } else if (!TextUtils.isEmpty(vobVar.prev_rank) && !TextUtils.isEmpty(vobVar.new_rank)) {
                                                            String Z4 = rf6.Z(2131750861, vobVar.prev_rank, vobVar.new_rank);
                                                            this.v = Z4;
                                                            this.v = T5(Z4, "un1", s8dVar);
                                                        } else if (!TextUtils.isEmpty(vobVar.prev_rank) || TextUtils.isEmpty(vobVar.new_rank)) {
                                                            String Z5 = rf6.Z(2131750860, vobVar.prev_rank);
                                                            this.v = Z5;
                                                            this.v = T5(Z5, "un1", s8dVar);
                                                        } else {
                                                            String Z6 = rf6.Z(2131750862, vobVar.new_rank);
                                                            this.v = Z6;
                                                            this.v = T5(Z6, "un1", s8dVar);
                                                        }
                                                    } else if (tnbVar instanceof vnb) {
                                                        vnb vnbVar = (vnb) tnbVar;
                                                        boolean z12 = (vnbVar.prev_value instanceof ctb) && (vnbVar.new_value instanceof ctb);
                                                        CharSequence f2 = f2(vnbVar.new_value);
                                                        if (z12) {
                                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(T5(rf6.Z(2131754574, "**new**"), "un1", s8dVar));
                                                            int indexOf = spannableStringBuilder.toString().indexOf("**new**");
                                                            if (indexOf > 0) {
                                                                spannableStringBuilder.replace(indexOf, indexOf + 7, f2);
                                                            }
                                                            this.v = spannableStringBuilder;
                                                        } else {
                                                            CharSequence f22 = f2(vnbVar.prev_value);
                                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(T5(rf6.Z(2131754575, "**old**", "**new**"), "un1", s8dVar));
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
                                                    } else if (tnbVar instanceof job) {
                                                        job jobVar = (job) tnbVar;
                                                        ArrayList<String> arrayList4 = jobVar.prev_value;
                                                        ArrayList<String> arrayList5 = jobVar.new_value;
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
                                                                    this.v = T5(rf6.Y(2131750964, "EventLogDeactivatedUsername", "@".concat(str7)), "un1", s8dVar);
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
                                                                    this.v = T5(rf6.Y(2131751001, "EventLogActivatedUsername", "@".concat(str9)), "un1", s8dVar);
                                                                }
                                                            }
                                                        }
                                                        if (this.v == null) {
                                                            this.v = T5(rf6.Y(2131750996, "EventLogChangeUsernames", o2(arrayList4), o2(arrayList5)), "un1", s8dVar);
                                                        }
                                                    } else if (tnbVar instanceof npb) {
                                                        if (((npb) tnbVar).new_value) {
                                                            this.v = T5(rf6.Y(2131750828, "EventLogSwitchToForum", new Object[0]), "un1", s8dVar);
                                                        } else {
                                                            this.v = T5(rf6.Y(2131750827, "EventLogSwitchToGroup", new Object[0]), "un1", s8dVar);
                                                        }
                                                    } else if (tnbVar instanceof lob) {
                                                        CharSequence T520 = T5(rf6.Y(2131750965, "EventLogCreateTopic", new Object[0]), "un1", s8dVar);
                                                        this.v = T520;
                                                        this.v = T5(T520, "un2", ((lob) tnbVar).topic);
                                                    } else if (tnbVar instanceof rob) {
                                                        rob robVar = (rob) tnbVar;
                                                        if (zo6.x(robVar.prev_topic) && zo6.x(robVar.new_topic)) {
                                                            boolean z13 = robVar.prev_topic.hidden;
                                                            boolean z14 = robVar.new_topic.hidden;
                                                            if (z13 != z14) {
                                                                this.v = T5(rf6.L0(z14 ? 2131743432 : 2131743418), "%s", s8dVar);
                                                            }
                                                        }
                                                        if (zo6.x(robVar.prev_topic) && zo6.x(robVar.new_topic)) {
                                                            boolean z15 = robVar.prev_topic.closed;
                                                            boolean z16 = robVar.new_topic.closed;
                                                            if (z15 != z16) {
                                                                if (z16) {
                                                                    T5 = T5(rf6.L0(2131750966), "%s", s8dVar);
                                                                    this.v = T5;
                                                                } else {
                                                                    T5 = T5(rf6.L0(2131750848), "%s", s8dVar);
                                                                    this.v = T5;
                                                                }
                                                                this.v = T5(T5, "un2", robVar.new_topic);
                                                            }
                                                        }
                                                        CharSequence T521 = T5(rf6.L0(2131750951), "un1", s8dVar);
                                                        this.v = T521;
                                                        CharSequence T522 = T5(T521, "un2", robVar.prev_topic);
                                                        this.v = T522;
                                                        this.v = T5(T522, "un3", robVar.new_topic);
                                                    } else if (tnbVar instanceof oob) {
                                                        CharSequence T523 = T5(rf6.L0(2131750962), "un1", s8dVar);
                                                        this.v = T523;
                                                        this.v = T5(T523, "un2", ((oob) tnbVar).topic);
                                                    } else if (tnbVar instanceof hpb) {
                                                        hpb hpbVar = (hpb) tnbVar;
                                                        if (zo6.x(hpbVar.new_topic) && hpbVar.new_topic.pinned) {
                                                            CharSequence T524 = T5(rf6.Y(2131750892, "EventLogPinTopic", new Object[0]), "un1", s8dVar);
                                                            this.v = T524;
                                                            this.v = T5(T524, "un2", hpbVar.new_topic);
                                                        } else {
                                                            CharSequence T525 = T5(rf6.Y(2131750814, "EventLogUnpinTopic", new Object[0]), "un1", s8dVar);
                                                            this.v = T525;
                                                            this.v = T5(T525, "un2", hpbVar.new_topic);
                                                        }
                                                    } else if (tnbVar instanceof lpb) {
                                                        this.v = T5(((lpb) tnbVar).new_value ? rf6.L0(2131750933) : rf6.L0(2131750952), "un1", s8dVar);
                                                    } else if (tnbVar instanceof xnb) {
                                                        boolean V = gd2.V(iqbVar2);
                                                        xnb xnbVar = (xnb) snbVar.action;
                                                        int i23 = V ? 2131750994 : 2131750993;
                                                        int i24 = xnbVar.prev_value;
                                                        int[][] iArr4 = nd0.L;
                                                        this.v = T5(rf6.Z(i23, rf6.M0(new int[]{2131751935, 2131751940, 2131751931, 2131751941, 2131751942, 2131751943, 2131751936}[i24 % 7], null).toLowerCase(), rf6.M0(new int[]{2131751935, 2131751940, 2131751931, 2131751941, 2131751942, 2131751943, 2131751936}[xnbVar.new_value % 7], null).toLowerCase()), "un1", s8dVar);
                                                    } else if (tnbVar instanceof dob) {
                                                        boolean V2 = gd2.V(iqbVar2);
                                                        dob dobVar = (dob) snbVar.action;
                                                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(rf6.L0(V2 ? 2131750976 : 2131750975));
                                                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                                                        if ((dobVar.prev_value.flags & 1) != 0) {
                                                            spannableStringBuilder4.append((CharSequence) "c");
                                                            str = str;
                                                            i2 = i;
                                                            s98 s98Var = new s98(false, i2, dobVar.prev_value.color);
                                                            s98Var.a(pm.M(18.0f));
                                                            spannableStringBuilder4.setSpan(s98Var, spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                                                        } else {
                                                            str = str;
                                                            i2 = i;
                                                        }
                                                        if ((dobVar.prev_value.flags & 2) != 0) {
                                                            if (spannableStringBuilder4.length() > 0) {
                                                                spannableStringBuilder4.append((CharSequence) ", ");
                                                            }
                                                            spannableStringBuilder4.append((CharSequence) "e");
                                                            spannableStringBuilder4.setSpan(new pn(dobVar.prev_value.background_emoji_id, ave.m2.getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                                                        }
                                                        if (spannableStringBuilder4.length() == 0) {
                                                            spannableStringBuilder4.append((CharSequence) rf6.L0(2131750936));
                                                        }
                                                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                                                        if ((dobVar.new_value.flags & 1) != 0) {
                                                            spannableStringBuilder5.append((CharSequence) "c");
                                                            s98 s98Var2 = new s98(false, i2, dobVar.new_value.color);
                                                            s98Var2.a(pm.M(18.0f));
                                                            spannableStringBuilder5.setSpan(s98Var2, spannableStringBuilder5.length() - 1, spannableStringBuilder5.length(), 33);
                                                        }
                                                        if ((dobVar.new_value.flags & 2) != 0) {
                                                            if (spannableStringBuilder5.length() > 0) {
                                                                spannableStringBuilder5.append((CharSequence) ", ");
                                                            }
                                                            spannableStringBuilder5.append((CharSequence) "e");
                                                            spannableStringBuilder5.setSpan(new pn(dobVar.new_value.background_emoji_id, ave.m2.getFontMetricsInt()), spannableStringBuilder5.length() - 1, spannableStringBuilder5.length(), 33);
                                                        }
                                                        if (spannableStringBuilder5.length() == 0) {
                                                            spannableStringBuilder5.append((CharSequence) rf6.L0(2131750936));
                                                        }
                                                        this.v = T5(pm.L2(pm.L2(spannableStringBuilder3, spannableStringBuilder4, "%1$s"), spannableStringBuilder5, "%2$s"), "un1", s8dVar);
                                                    } else {
                                                        str = str;
                                                        if (tnbVar instanceof fob) {
                                                            boolean V3 = gd2.V(iqbVar);
                                                            fob fobVar = (fob) snbVar.action;
                                                            SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(rf6.L0(V3 ? 2131750974 : 2131750973));
                                                            SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                                                            if ((fobVar.prev_value.flags & 1) != 0) {
                                                                spannableStringBuilder7.append((CharSequence) "c");
                                                                s98 s98Var3 = new s98(true, i, fobVar.prev_value.color);
                                                                s98Var3.a(pm.M(18.0f));
                                                                spannableStringBuilder7.setSpan(s98Var3, spannableStringBuilder7.length() - 1, spannableStringBuilder7.length(), 33);
                                                            }
                                                            if ((fobVar.prev_value.flags & 2) != 0) {
                                                                if (spannableStringBuilder7.length() > 0) {
                                                                    spannableStringBuilder7.append((CharSequence) ", ");
                                                                }
                                                                spannableStringBuilder7.append((CharSequence) "e");
                                                                spannableStringBuilder7.setSpan(new pn(fobVar.prev_value.background_emoji_id, ave.m2.getFontMetricsInt()), spannableStringBuilder7.length() - 1, spannableStringBuilder7.length(), 33);
                                                            }
                                                            if (spannableStringBuilder7.length() == 0) {
                                                                spannableStringBuilder7.append((CharSequence) rf6.L0(2131750936));
                                                            }
                                                            SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                                                            if ((fobVar.new_value.flags & 1) != 0) {
                                                                spannableStringBuilder8.append((CharSequence) "c");
                                                                s98 s98Var4 = new s98(true, i, fobVar.new_value.color);
                                                                s98Var4.a(pm.M(18.0f));
                                                                spannableStringBuilder8.setSpan(s98Var4, spannableStringBuilder8.length() - 1, spannableStringBuilder8.length(), 33);
                                                            }
                                                            if ((fobVar.new_value.flags & 2) != 0) {
                                                                if (spannableStringBuilder8.length() > 0) {
                                                                    spannableStringBuilder8.append((CharSequence) ", ");
                                                                }
                                                                spannableStringBuilder8.append((CharSequence) "e");
                                                                spannableStringBuilder8.setSpan(new pn(fobVar.new_value.background_emoji_id, ave.m2.getFontMetricsInt()), spannableStringBuilder8.length() - 1, spannableStringBuilder8.length(), 33);
                                                            }
                                                            if (spannableStringBuilder8.length() == 0) {
                                                                spannableStringBuilder8.append((CharSequence) rf6.L0(2131750936));
                                                            }
                                                            this.v = T5(pm.L2(pm.L2(spannableStringBuilder6, spannableStringBuilder7, "%1$s"), spannableStringBuilder8, "%2$s"), "un1", s8dVar);
                                                        } else {
                                                            if (tnbVar instanceof ynb) {
                                                                boolean V4 = gd2.V(iqbVar);
                                                                snbVar2 = snbVar;
                                                                ynb ynbVar = (ynb) snbVar2.action;
                                                                if (ynbVar.prev_value instanceof uwb) {
                                                                    spannableString3 = new SpannableString(rf6.L0(2131750936));
                                                                    z2 = true;
                                                                } else {
                                                                    spannableString3 = new SpannableString("e");
                                                                    spannableString3.setSpan(new pn(nth.f(ynbVar.prev_value), ave.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    z2 = false;
                                                                }
                                                                int g = nth.g(ynbVar.new_value);
                                                                if (ynbVar.new_value instanceof uwb) {
                                                                    spannableString4 = new SpannableString(rf6.L0(2131750936));
                                                                } else {
                                                                    SpannableString spannableString5 = new SpannableString("e");
                                                                    spannableString5.setSpan(new pn(nth.f(ynbVar.new_value), ave.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    spannableString4 = spannableString5;
                                                                }
                                                                SpannableStringBuilder L2 = pm.L2(pm.L2(new SpannableStringBuilder(rf6.L0(z2 ? g != 0 ? V4 ? 2131750988 : 2131750987 : V4 ? 2131750989 : 2131750982 : g != 0 ? V4 ? 2131750985 : 2131750984 : V4 ? 2131750986 : 2131750983)), spannableString3, "%1$s"), spannableString4, "%2$s");
                                                                this.v = T5(g != 0 ? pm.L2(L2, rf6.c0((int) ((g - snbVar2.date) * 1.05f)), "%3$s") : L2, "un1", s8dVar);
                                                            } else {
                                                                snbVar2 = snbVar;
                                                                if (tnbVar instanceof kob) {
                                                                    kob kobVar = (kob) tnbVar;
                                                                    boolean V5 = gd2.V(iqbVar);
                                                                    ibd ibdVar = kobVar.new_value;
                                                                    if ((ibdVar instanceof nbd) && ibdVar.id == 0 && ibdVar.settings == null) {
                                                                        this.v = T5(rf6.L0(V5 ? 2131750850 : 2131750849), "un1", s8dVar);
                                                                    } else {
                                                                        ArrayList arrayList6 = new ArrayList();
                                                                        this.p0 = arrayList6;
                                                                        TLRPC.Document document = kobVar.new_value.document;
                                                                        if (document != null) {
                                                                            arrayList6.addAll(document.thumbs);
                                                                            this.n0 = kobVar.new_value.document;
                                                                        }
                                                                        this.v = T5(rf6.L0(V5 ? 2131750971 : 2131750970), "un1", s8dVar);
                                                                    }
                                                                } else if (tnbVar instanceof wnb) {
                                                                    boolean V6 = gd2.V(iqbVar);
                                                                    wnb wnbVar = (wnb) snbVar2.action;
                                                                    this.v = T5(rf6.L0(V6 ? 2131750992 : 2131750991), "un1", s8dVar);
                                                                    if (wnbVar.prev_value == 0) {
                                                                        spannableString = new SpannableString(rf6.L0(2131750936));
                                                                    } else {
                                                                        spannableString = new SpannableString("e");
                                                                        spannableString.setSpan(new pn(wnbVar.prev_value, ave.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    }
                                                                    this.v = pm.L2(this.v, spannableString, "%1$s");
                                                                    if (wnbVar.new_value == 0) {
                                                                        spannableString2 = new SpannableString(rf6.L0(2131750936));
                                                                    } else {
                                                                        spannableString2 = new SpannableString("e");
                                                                        spannableString2.setSpan(new pn(wnbVar.new_value, ave.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    }
                                                                    this.v = pm.L2(this.v, spannableString2, "%2$s");
                                                                } else {
                                                                    this.v = "unsupported " + snbVar2.action;
                                                                }
                                                            }
                                                            iqbVar2 = iqbVar;
                                                        }
                                                    }
                                                    str = str;
                                                    snbVar2 = snbVar;
                                                }
                                                str = str;
                                                facVar2 = facVar;
                                                snbVar2 = snbVar;
                                            }
                                            arrayList3 = null;
                                            facVar3 = this.k;
                                            if (facVar3 == null) {
                                            }
                                            facVar3.message = this.v.toString();
                                            this.k.from_id = new wnc();
                                            fac facVar82 = this.k;
                                            facVar82.from_id.user_id = snbVar2.user_id;
                                            facVar82.date = snbVar2.date;
                                            int i172 = iArr[0];
                                            iArr[0] = i172 + 1;
                                            facVar82.id = i172;
                                            this.T = snbVar2.id;
                                            facVar82.out = false;
                                            facVar82.peer_id = new snc();
                                            fac facVar92 = this.k;
                                            facVar92.peer_id.channel_id = iqbVar2.id;
                                            facVar92.unread = false;
                                            MediaController x2 = MediaController.x();
                                            this.d3 = null;
                                            if (!(facVar2 instanceof uhc)) {
                                            }
                                            if (facVar4 == null) {
                                            }
                                            iArr2 = null;
                                            if (snbVar2.action instanceof nob) {
                                            }
                                        } else if (((rpb) tnbVar).new_value) {
                                            this.v = T5(rf6.L0(2131750824), "un1", s8dVar);
                                        } else {
                                            this.v = T5(rf6.L0(2131750823), "un1", s8dVar);
                                        }
                                    }
                                    snbVar2 = snbVar;
                                }
                                snbVar2 = snbVar;
                                iqbVar2 = iqbVar;
                            }
                        }
                        snbVar2 = snbVar;
                        iqbVar2 = iqbVar;
                        arrayList3 = null;
                        facVar3 = this.k;
                        if (facVar3 == null) {
                        }
                        facVar3.message = this.v.toString();
                        this.k.from_id = new wnc();
                        fac facVar822 = this.k;
                        facVar822.from_id.user_id = snbVar2.user_id;
                        facVar822.date = snbVar2.date;
                        int i1722 = iArr[0];
                        iArr[0] = i1722 + 1;
                        facVar822.id = i1722;
                        this.T = snbVar2.id;
                        facVar822.out = false;
                        facVar822.peer_id = new snc();
                        fac facVar922 = this.k;
                        facVar922.peer_id.channel_id = iqbVar2.id;
                        facVar922.unread = false;
                        MediaController x22 = MediaController.x();
                        this.d3 = null;
                        if (!(facVar2 instanceof uhc)) {
                        }
                        if (facVar4 == null) {
                        }
                        iArr2 = null;
                        if (snbVar2.action instanceof nob) {
                        }
                    }
                    facVar2 = null;
                    arrayList3 = null;
                    facVar3 = this.k;
                    if (facVar3 == null) {
                    }
                    facVar3.message = this.v.toString();
                    this.k.from_id = new wnc();
                    fac facVar8222 = this.k;
                    facVar8222.from_id.user_id = snbVar2.user_id;
                    facVar8222.date = snbVar2.date;
                    int i17222 = iArr[0];
                    iArr[0] = i17222 + 1;
                    facVar8222.id = i17222;
                    this.T = snbVar2.id;
                    facVar8222.out = false;
                    facVar8222.peer_id = new snc();
                    fac facVar9222 = this.k;
                    facVar9222.peer_id.channel_id = iqbVar2.id;
                    facVar9222.unread = false;
                    MediaController x222 = MediaController.x();
                    this.d3 = null;
                    if (!(facVar2 instanceof uhc)) {
                    }
                    if (facVar4 == null) {
                    }
                    iArr2 = null;
                    if (snbVar2.action instanceof nob) {
                    }
                }
            }
            thc thcVar5 = new thc();
            this.k = thcVar5;
            thcVar5.realId = -1;
            long G16 = G1(channelParticipant.peer);
            s8d b28 = G16 > 0 ? gg7.w1(i).b2(Long.valueOf(G16)) : gg7.w1(i).b2(Long.valueOf(-G16));
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantCreator) || !(channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) {
                jqb jqbVar = channelParticipant.admin_rights;
                jqb jqbVar2 = channelParticipant2.admin_rights;
                jqbVar = jqbVar == null ? new jqb() : jqbVar;
                jqbVar2 = jqbVar2 == null ? new jqb() : jqbVar2;
                String L03 = jqbVar2.other ? rf6.L0(2131750872) : rf6.L0(2131750887);
                StringBuilder sb5 = new StringBuilder(String.format(L03, n2(b28, this.k.entities, L03.indexOf("%1$s"))));
                sb5.append("\n");
                if (!TextUtils.equals(channelParticipant.rank, channelParticipant2.rank)) {
                    if (TextUtils.isEmpty(channelParticipant2.rank)) {
                        sb5.append("\n- ");
                        sb5.append(rf6.L0(2131750868));
                    } else {
                        sb5.append("\n+ ");
                        sb5.append(rf6.Y(2131750866, "EventLogPromotedTitle", channelParticipant2.rank));
                    }
                }
                if (jqbVar.change_info != jqbVar2.change_info) {
                    sb5.append('\n');
                    sb5.append(jqbVar2.change_info ? '+' : '-');
                    sb5.append(' ');
                    iqbVar2 = iqbVar;
                    sb5.append(rf6.L0(iqbVar2.megagroup ? 2131750882 : 2131750883));
                } else {
                    iqbVar2 = iqbVar;
                }
                if (!iqbVar2.megagroup) {
                    if (jqbVar.post_messages != jqbVar2.post_messages) {
                        sb5.append('\n');
                        zo6.w(sb5, jqbVar2.post_messages ? '+' : '-', ' ', 2131750870);
                    }
                    if (jqbVar.edit_messages != jqbVar2.edit_messages) {
                        sb5.append('\n');
                        zo6.w(sb5, jqbVar2.edit_messages ? '+' : '-', ' ', 2131750879);
                    }
                }
                if (jqbVar.post_stories != jqbVar2.post_stories) {
                    sb5.append('\n');
                    zo6.w(sb5, jqbVar2.post_stories ? '+' : '-', ' ', 2131750869);
                }
                if (jqbVar.edit_stories != jqbVar2.edit_stories) {
                    sb5.append('\n');
                    zo6.w(sb5, jqbVar2.edit_stories ? '+' : '-', ' ', 2131750877);
                }
                if (jqbVar.delete_stories != jqbVar2.delete_stories) {
                    sb5.append('\n');
                    zo6.w(sb5, jqbVar2.delete_stories ? '+' : '-', ' ', 2131750880);
                }
                if (jqbVar.delete_messages != jqbVar2.delete_messages) {
                    sb5.append('\n');
                    zo6.w(sb5, jqbVar2.delete_messages ? '+' : '-', ' ', 2131750881);
                }
                if (jqbVar.add_admins != jqbVar2.add_admins) {
                    sb5.append('\n');
                    zo6.w(sb5, jqbVar2.add_admins ? '+' : '-', ' ', 2131750886);
                }
                if (jqbVar.anonymous != jqbVar2.anonymous) {
                    sb5.append('\n');
                    zo6.w(sb5, jqbVar2.anonymous ? '+' : '-', ' ', 2131750867);
                }
                if (iqbVar2.megagroup) {
                    if (jqbVar.ban_users != jqbVar2.ban_users) {
                        sb5.append('\n');
                        zo6.w(sb5, jqbVar2.ban_users ? '+' : '-', ' ', 2131750884);
                    }
                    if (jqbVar.manage_call != jqbVar2.manage_call) {
                        sb5.append('\n');
                        zo6.w(sb5, jqbVar2.manage_call ? '+' : '-', ' ', 2131750876);
                    }
                }
                if (jqbVar.invite_users != jqbVar2.invite_users) {
                    sb5.append('\n');
                    zo6.w(sb5, jqbVar2.invite_users ? '+' : '-', ' ', 2131750885);
                }
                if (iqbVar2.megagroup) {
                    if (jqbVar.pin_messages != jqbVar2.pin_messages) {
                        sb5.append('\n');
                        zo6.w(sb5, jqbVar2.pin_messages ? '+' : '-', ' ', 2131750871);
                    }
                    if (jqbVar.manage_ranks != jqbVar2.manage_ranks) {
                        sb5.append('\n');
                        zo6.w(sb5, jqbVar2.manage_ranks ? '+' : '-', ' ', 2131750878);
                    }
                    if (jqbVar.manage_topics != jqbVar2.manage_topics) {
                        sb5.append('\n');
                        zo6.w(sb5, jqbVar2.manage_topics ? '+' : '-', ' ', 2131750874);
                    }
                }
                if (jqbVar.manage_direct_messages != jqbVar2.manage_direct_messages) {
                    sb5.append('\n');
                    zo6.w(sb5, jqbVar2.manage_direct_messages ? '+' : '-', ' ', 2131750875);
                }
                if (jqbVar.manage_welcome_messages != jqbVar2.manage_welcome_messages) {
                    sb5.append('\n');
                    zo6.w(sb5, jqbVar2.manage_welcome_messages ? '+' : '-', ' ', 2131750873);
                }
                sb = sb5;
            } else {
                String L04 = rf6.L0(2131750977);
                sb = new StringBuilder(String.format(L04, n2(b28, this.k.entities, L04.indexOf("%1$s"))));
                iqbVar2 = iqbVar;
            }
            this.v = sb.toString();
            facVar2 = null;
            arrayList3 = null;
            facVar3 = this.k;
            if (facVar3 == null) {
            }
            facVar3.message = this.v.toString();
            this.k.from_id = new wnc();
            fac facVar82222 = this.k;
            facVar82222.from_id.user_id = snbVar2.user_id;
            facVar82222.date = snbVar2.date;
            int i172222 = iArr[0];
            iArr[0] = i172222 + 1;
            facVar82222.id = i172222;
            this.T = snbVar2.id;
            facVar82222.out = false;
            facVar82222.peer_id = new snc();
            fac facVar92222 = this.k;
            facVar92222.peer_id.channel_id = iqbVar2.id;
            facVar92222.unread = false;
            MediaController x2222 = MediaController.x();
            this.d3 = null;
            if (!(facVar2 instanceof uhc)) {
            }
            if (facVar4 == null) {
            }
            iArr2 = null;
            if (snbVar2.action instanceof nob) {
            }
        }
        s8dVar = b2;
        str = "";
        iqbVar2 = iqbVar;
        facVar2 = null;
        arrayList3 = null;
        facVar3 = this.k;
        if (facVar3 == null) {
        }
        facVar3.message = this.v.toString();
        this.k.from_id = new wnc();
        fac facVar822222 = this.k;
        facVar822222.from_id.user_id = snbVar2.user_id;
        facVar822222.date = snbVar2.date;
        int i1722222 = iArr[0];
        iArr[0] = i1722222 + 1;
        facVar822222.id = i1722222;
        this.T = snbVar2.id;
        facVar822222.out = false;
        facVar822222.peer_id = new snc();
        fac facVar922222 = this.k;
        facVar922222.peer_id.channel_id = iqbVar2.id;
        facVar922222.unread = false;
        MediaController x22222 = MediaController.x();
        this.d3 = null;
        if (!(facVar2 instanceof uhc)) {
        }
        if (facVar4 == null) {
        }
        iArr2 = null;
        if (snbVar2.action instanceof nob) {
        }
    }

    public static boolean A(hgc hgcVar) {
        apc apcVar = hgcVar.results;
        if (apcVar == null || apcVar.results.isEmpty()) {
            return false;
        }
        soc socVar = hgcVar.poll;
        if (!socVar.public_voters) {
            return false;
        }
        if (socVar.closed || socVar.creator) {
            return true;
        }
        return k5(hgcVar) && !hgcVar.poll.hide_results_until_close;
    }

    public static String A1(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                jvb jvbVar = document.attributes.get(i);
                if ((jvbVar instanceof TLRPC.TL_documentAttributeAudio) && !jvbVar.voice) {
                    String str = jvbVar.performer;
                    return TextUtils.isEmpty(str) ? rf6.M0(2131753854, null) : str;
                }
            }
        }
        return rf6.M0(2131753854, null);
    }

    public static boolean A3(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            jvb jvbVar = document.attributes.get(i);
            if (jvbVar instanceof lvb) {
                return ((lvb) jvbVar).free;
            }
        }
        return false;
    }

    public static int C0(kgc kgcVar) {
        q1d q1dVar = kgcVar.todo;
        if (q1dVar == null || q1dVar.list == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < kgcVar.completions.size(); i2++) {
            m1d m1dVar = kgcVar.completions.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 >= kgcVar.todo.list.size()) {
                    break;
                }
                if (kgcVar.todo.list.get(i3).id == m1dVar.id) {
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
            return rf6.M0(2131753853, null);
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            jvb jvbVar = document.attributes.get(i);
            if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                String str = jvbVar.title;
                if (str != null && !str.isEmpty()) {
                    return str;
                }
                String D = le4.D(document);
                return TextUtils.isEmpty(D) ? rf6.M0(2131753853, null) : D;
            }
        }
        String D2 = le4.D(document);
        return !TextUtils.isEmpty(D2) ? D2 : rf6.M0(2131753853, null);
    }

    public static boolean E(hgc hgcVar) {
        apc apcVar = hgcVar.results;
        if (apcVar != null && !apcVar.results.isEmpty() && !hgcVar.poll.revoting_disabled) {
            int size = hgcVar.results.results.size();
            for (int i = 0; i < size; i++) {
                if (hgcVar.results.results.get(i).chosen) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long E0(fac facVar) {
        bnc bncVar;
        long j = facVar.dialog_id;
        if (j != 0 || (bncVar = facVar.peer_id) == null) {
            return j;
        }
        long j2 = bncVar.chat_id;
        if (j2 != 0) {
            long j3 = -j2;
            facVar.dialog_id = j3;
            return j3;
        }
        long j4 = bncVar.channel_id;
        if (j4 != 0) {
            long j5 = -j4;
            facVar.dialog_id = j5;
            return j5;
        }
        bnc bncVar2 = facVar.from_id;
        if (bncVar2 == null || facVar.out || facVar.guestchat_via_from != null) {
            long j6 = bncVar.user_id;
            facVar.dialog_id = j6;
            return j6;
        }
        long j7 = bncVar2.user_id;
        facVar.dialog_id = j7;
        return j7;
    }

    public static boolean F3(o6g o6gVar) {
        if (o6gVar != null) {
            if (o6gVar.e.equals("image/gif")) {
                return true;
            }
            if ("video/mp4".equals(o6gVar.e)) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < o6gVar.c.size(); i3++) {
                    jvb jvbVar = (jvb) o6gVar.c.get(i3);
                    if (!(jvbVar instanceof kvb) && (jvbVar instanceof qvb)) {
                        i = jvbVar.w;
                        i2 = jvbVar.h;
                    }
                }
                if (i <= 1280 && i2 <= 1280) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence G() {
        if (C3 == null) {
            C3 = new SpannableStringBuilder("c");
            fn2 fn2Var = new fn2(R.drawable.msg_folders_channels, 0);
            fn2Var.L = 0.7f;
            fn2Var.M = 0.7f;
            C3.setSpan(fn2Var, 0, 1, 33);
        }
        return C3;
    }

    public static long G1(bnc bncVar) {
        long j;
        if (bncVar == null) {
            return 0L;
        }
        if (bncVar instanceof unc) {
            j = bncVar.chat_id;
        } else {
            if (!(bncVar instanceof snc)) {
                return bncVar.user_id;
            }
            j = bncVar.channel_id;
        }
        return -j;
    }

    public static boolean G3(TLRPC.Document document, boolean z) {
        String str;
        if (document == null || (str = document.mime_type) == null) {
            return false;
        }
        return (str.equals("image/gif") && !z) || a4(document);
    }

    public static void G5(fac facVar) {
        bnc bncVar = facVar.from_id;
        if (bncVar == null) {
            facVar.flags &= -257;
        }
        if (bncVar == null) {
            facVar.flags &= -5;
        }
        if (facVar.reply_to == null) {
            facVar.flags &= -9;
        }
        if (facVar.media == null) {
            facVar.flags &= -513;
        }
        if (facVar.reply_markup == null) {
            facVar.flags &= -65;
        }
        if (facVar.replies == null) {
            facVar.flags &= -8388609;
        }
        if (facVar.reactions == null) {
            facVar.flags &= -1048577;
        }
    }

    public static TLRPC.Photo H1(fac facVar) {
        trc trcVar;
        if (facVar != null && (trcVar = facVar.rich_message) != null) {
            return X(trcVar, qbi.b(trcVar.blocks));
        }
        if (s1(facVar) instanceof ogc) {
            return s1(facVar).webpage.photo;
        }
        if (s1(facVar) != null) {
            return s1(facVar).photo;
        }
        return null;
    }

    public static boolean H3(fac facVar) {
        if (s1(facVar) instanceof ogc) {
            return G3(s1(facVar).webpage.document, false);
        }
        if (s1(facVar) != null) {
            if (G3(s1(facVar).document, facVar.grouped_id != 0)) {
                return true;
            }
        }
        return false;
    }

    public static boolean H4(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof pvb) {
                    return "image/webp".equals(document.mime_type) || "video/webm".equals(document.mime_type);
                }
            }
        }
        return false;
    }

    public static boolean I4(TLRPC.Document document) {
        q6c q6cVar;
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                jvb jvbVar = document.attributes.get(i);
                if ((jvbVar instanceof pvb) && (q6cVar = jvbVar.stickerset) != null && !(q6cVar instanceof z6c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence I5(int i, long j) {
        if (j >= 0) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
            return b2 != null ? pm.E2(iif.r(b2)) : "";
        }
        iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            return new SpannableStringBuilder(gd2.V(O0) ? G() : w2()).append((CharSequence) " ").append((CharSequence) pm.E2(O0.title));
        }
        return "";
    }

    public static TLRPC.Document J0(fac facVar) {
        mfc mfcVar;
        TLRPC.Document document;
        trc trcVar;
        if (facVar != null && (trcVar = facVar.rich_message) != null) {
            return b0(trcVar, qbi.b(trcVar.blocks));
        }
        if (s1(facVar) instanceof ogc) {
            return s1(facVar).webpage.document;
        }
        if (s1(facVar) instanceof wfc) {
            return s1(facVar).game.document;
        }
        if (s1(facVar) instanceof jgc) {
            e0d e0dVar = ((jgc) s1(facVar)).storyItem;
            if (e0dVar != null && (mfcVar = e0dVar.media) != null && (document = mfcVar.document) != null) {
                return document;
            }
        } else if (s1(facVar) instanceof egc) {
            egc egcVar = (egc) s1(facVar);
            if (egcVar.extended_media.size() == 1 && (egcVar.extended_media.get(0) instanceof hfc)) {
                return ((hfc) egcVar.extended_media.get(0)).media.document;
            }
        }
        if (s1(facVar) != null) {
            return s1(facVar).document;
        }
        return null;
    }

    public static uoc J1(hgc hgcVar, byte[] bArr) {
        apc apcVar = hgcVar.results;
        if (apcVar == null || apcVar.results.isEmpty()) {
            return null;
        }
        int size = hgcVar.results.results.size();
        for (int i = 0; i < size; i++) {
            uoc uocVar = hgcVar.results.results.get(i);
            if (Arrays.equals(uocVar.option, bArr)) {
                return uocVar;
            }
        }
        return null;
    }

    public static boolean J4(fac facVar) {
        return s1(facVar) != null && H4(s1(facVar).document);
    }

    public static CharSequence J5(int i, bnc bncVar, boolean z) {
        iqb O0;
        if (bncVar instanceof wnc) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(bncVar.user_id));
            return b2 != null ? z ? new SpannableStringBuilder(x6()).append((CharSequence) " ").append((CharSequence) iif.r(b2)) : iif.r(b2) : "";
        }
        if (bncVar instanceof unc) {
            iqb O02 = gg7.w1(i).O0(Long.valueOf(bncVar.chat_id));
            if (O02 == null) {
                return "";
            }
            if (z) {
                return new SpannableStringBuilder(gd2.V(O02) ? G() : w2()).append((CharSequence) " ").append((CharSequence) O02.title);
            }
            return O02.title;
        }
        if (!(bncVar instanceof snc) || (O0 = gg7.w1(i).O0(Long.valueOf(bncVar.channel_id))) == null) {
            return "";
        }
        if (z) {
            return new SpannableStringBuilder(gd2.V(O0) ? G() : w2()).append((CharSequence) " ").append((CharSequence) O0.title);
        }
        return O0.title;
    }

    public static double K0(TLRPC.Document document) {
        if (document == null) {
            return 0.0d;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            jvb jvbVar = document.attributes.get(i);
            if (jvbVar instanceof qvb) {
                return jvbVar.duration;
            }
            if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                return jvbVar.duration;
            }
        }
        return 0.0d;
    }

    public static dbd K1(TLRPC.Document document) {
        if (document != null && document.thumbs != null) {
            for (int i = 0; i < document.video_thumbs.size(); i++) {
                if ("f".equals(document.video_thumbs.get(i).type)) {
                    return document.video_thumbs.get(i);
                }
            }
        }
        return null;
    }

    public static boolean K2(fac facVar) {
        if (facVar == null || !facVar.transcribed || TextUtils.isEmpty(facVar.message)) {
            return false;
        }
        return f5(facVar) || w4(facVar);
    }

    public static boolean K5(h4c h4cVar, h4c h4cVar2) {
        if (h4cVar == null) {
            if (h4cVar2 == null) {
                return true;
            }
        } else if (h4cVar2 != null) {
            return ((h4cVar instanceof n4c) && (h4cVar2 instanceof n4c)) ? h4cVar.chat_id == h4cVar2.chat_id : ((h4cVar instanceof j4c) && (h4cVar2 instanceof j4c)) ? h4cVar.channel_id == h4cVar2.channel_id : ((h4cVar instanceof r4c) && (h4cVar2 instanceof r4c)) ? h4cVar.user_id == h4cVar2.user_id : (h4cVar instanceof q4c) && (h4cVar2 instanceof q4c);
        }
        return false;
    }

    public static boolean L5(bnc bncVar, bnc bncVar2) {
        if (bncVar == null) {
            if (bncVar2 == null) {
                return true;
            }
        } else if (bncVar2 != null) {
            return ((bncVar instanceof unc) && (bncVar2 instanceof unc)) ? bncVar.chat_id == bncVar2.chat_id : ((bncVar instanceof snc) && (bncVar2 instanceof snc)) ? bncVar.channel_id == bncVar2.channel_id : (bncVar instanceof wnc) && (bncVar2 instanceof wnc) && bncVar.user_id == bncVar2.user_id;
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
        return j6(i, str);
    }

    public static int M1(int i, fac facVar) {
        b69 d;
        if (facVar == null) {
            return 0;
        }
        if ((facVar.flags & TLObject.FLAG_30) != 0) {
            return facVar.quick_reply_shortcut_id;
        }
        i5c i5cVar = facVar.quick_reply_shortcut;
        if (i5cVar instanceof k5c) {
            return ((k5c) i5cVar).shortcut_id;
        }
        String O1 = O1(facVar);
        if (O1 == null || (d = c69.f(i).d(O1)) == null) {
            return 0;
        }
        return d.a;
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

    public static dbd N0(TLRPC.Document document) {
        if (document == null || document.video_thumbs.isEmpty()) {
            return null;
        }
        return document.video_thumbs.get(0);
    }

    public static int N1(fac facVar) {
        if (facVar == null) {
            return 0;
        }
        if ((facVar.flags & TLObject.FLAG_30) != 0) {
            return facVar.quick_reply_shortcut_id;
        }
        i5c i5cVar = facVar.quick_reply_shortcut;
        if (i5cVar instanceof k5c) {
            return ((k5c) i5cVar).shortcut_id;
        }
        return 0;
    }

    public static TLRPC.TL_textWithEntities N5(TLRPC.TL_textWithEntities tL_textWithEntities) {
        if (tL_textWithEntities == null) {
            return null;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
        tL_textWithEntities2.text = tL_textWithEntities.text;
        for (int i = 0; i < tL_textWithEntities.entities.size(); i++) {
            fec fecVar = tL_textWithEntities.entities.get(i);
            if (!(fecVar instanceof ffc) && !(fecVar instanceof bfc)) {
                tL_textWithEntities2.entities.add(fecVar);
            }
        }
        return tL_textWithEntities2;
    }

    public static TLRPC.Document O0(tcd tcdVar, long j) {
        if (tcdVar.cached_page == null) {
            return null;
        }
        TLRPC.Document document = tcdVar.document;
        if (document != null && document.id == j) {
            return document;
        }
        for (int i = 0; i < tcdVar.cached_page.documents.size(); i++) {
            TLRPC.Document document2 = tcdVar.cached_page.documents.get(i);
            if (document2.id == j) {
                return document2;
            }
        }
        return null;
    }

    public static String O1(fac facVar) {
        if (facVar == null) {
            return null;
        }
        i5c i5cVar = facVar.quick_reply_shortcut;
        if (i5cVar instanceof j5c) {
            return ((j5c) i5cVar).shortcut;
        }
        return null;
    }

    public static boolean O4(z77 z77Var) {
        if (z77Var == null) {
            return false;
        }
        fac facVar = z77Var.k;
        return (facVar instanceof whc) && (((whc) facVar).action instanceof hbc);
    }

    public static void O5(CharSequence charSequence) {
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            for (URLSpan uRLSpan : (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class)) {
                if (!(uRLSpan instanceof tq4)) {
                    spannable.removeSpan(uRLSpan);
                }
            }
        }
    }

    public static boolean P4(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        o1(document);
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            jvb jvbVar = document.attributes.get(i);
            if (jvbVar instanceof lvb) {
                q6c q6cVar = jvbVar.stickerset;
                if ((q6cVar instanceof a7c) && q6cVar.id == 1269403972611866647L) {
                    return true;
                }
                return ((lvb) jvbVar).text_color;
            }
        }
        return false;
    }

    public static Spannable Q5(CharSequence charSequence, ArrayList arrayList, Paint.FontMetricsInt fontMetricsInt, boolean z) {
        return R5(charSequence, arrayList, fontMetricsInt, z, 1.2f, 0);
    }

    public static boolean R4(z77 z77Var) {
        fac facVar;
        if (z77Var == null || (facVar = z77Var.k) == null) {
            return false;
        }
        gac gacVar = facVar.action;
        return (gacVar instanceof zdc) || (gacVar instanceof aec);
    }

    public static Spannable R5(CharSequence charSequence, ArrayList arrayList, Paint.FontMetricsInt fontMetricsInt, boolean z, float f, int i) {
        tx3 tx3Var;
        tx3 tx3Var2;
        tx3 tx3Var3 = null;
        if (charSequence == null) {
            return null;
        }
        Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
        if (arrayList != null) {
            int i2 = (oia.o() >= 2 ? 100 : 50) - i;
            tx3[] tx3VarArr = (tx3[]) spannableString.getSpans(0, spannableString.length(), tx3.class);
            int i3 = 0;
            while (i3 < arrayList.size() && i2 > 0) {
                fec fecVar = (fec) arrayList.get(i3);
                if (fecVar instanceof nec) {
                    nec necVar = (nec) fecVar;
                    int i4 = 0;
                    while (i4 < tx3VarArr.length) {
                        tx3 tx3Var4 = tx3VarArr[i4];
                        if (tx3Var4 != null) {
                            int spanStart = spannableString.getSpanStart(tx3Var4);
                            int spanEnd = spannableString.getSpanEnd(tx3Var4);
                            int i5 = necVar.offset;
                            tx3Var2 = tx3Var3;
                            if (pm.D1(i5, necVar.length + i5, spanStart, spanEnd)) {
                                spannableString.removeSpan(tx3Var4);
                                tx3VarArr[i4] = tx3Var2;
                            }
                        } else {
                            tx3Var2 = tx3Var3;
                        }
                        i4++;
                        tx3Var3 = tx3Var2;
                    }
                    tx3Var = tx3Var3;
                    if (fecVar.offset + fecVar.length <= spannableString.length()) {
                        int i6 = fecVar.offset;
                        pn[] pnVarArr = (pn[]) spannableString.getSpans(i6, fecVar.length + i6, pn.class);
                        if (pnVarArr != null && pnVarArr.length > 0) {
                            for (pn pnVar : pnVarArr) {
                                spannableString.removeSpan(pnVar);
                            }
                        }
                        pn pnVar2 = necVar.document != null ? new pn(necVar.document, f, fontMetricsInt) : new pn(necVar.document_id, f, fontMetricsInt);
                        pnVar2.top = z;
                        int i7 = fecVar.offset;
                        spannableString.setSpan(pnVar2, i7, fecVar.length + i7, 33);
                        i2--;
                    }
                } else {
                    tx3Var = tx3Var3;
                }
                i3++;
                tx3Var3 = tx3Var;
            }
        }
        return spannableString;
    }

    public static void S(Spanned spanned, ArrayList arrayList) {
        String str;
        int i;
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        p69[] p69VarArr = (p69[]) spanned.getSpans(0, spanned.length(), p69.class);
        int i2 = 0;
        while (true) {
            if (i2 >= p69VarArr.length) {
                break;
            }
            p69 p69Var = p69VarArr[i2];
            p69Var.a.b = false;
            int spanStart = spanned.getSpanStart(p69Var);
            int spanEnd = spanned.getSpanEnd(p69VarArr[i2]);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (p69VarArr[i2].a.e ? 16 : 1)));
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
        qk2[] qk2VarArr = (qk2[]) spanned.getSpans(0, spanned.length(), qk2.class);
        for (int i3 = 0; i3 < qk2VarArr.length; i3++) {
            int spanStart2 = spanned.getSpanStart(qk2VarArr[i3]);
            int spanEnd2 = spanned.getSpanEnd(qk2VarArr[i3]);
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
                if ((intValue4 & 8) == 0 || i5 >= qk2VarArr.length) {
                    str = null;
                } else {
                    str = qk2VarArr[i5].a;
                    i5++;
                }
                int i10 = i5;
                arrayList.add(new y77(i6, i9, i4 > 0, i7 > 0, z, str));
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
            arrayList.add(new y77(i6, spanned.length(), i4 > 0, i7 > 0, z, null));
        }
    }

    public static boolean S3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                jvb jvbVar = document.attributes.get(i);
                if ((jvbVar instanceof pvb) && jvbVar.mask) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int T(int i) {
        return t3(i) ? i & (-1879048193) : i;
    }

    public static boolean T2(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            if (document.attributes.get(i) instanceof lvb) {
                return true;
            }
        }
        return false;
    }

    public static CharSequence T5(CharSequence charSequence, String str, TLObject tLObject) {
        CharSequence charSequence2;
        String str2;
        String str3;
        TLObject tLObject2;
        int indexOf = TextUtils.indexOf(charSequence, str);
        if (indexOf < 0) {
            return charSequence;
        }
        TLObject tLObject3 = null;
        if (tLObject instanceof s8d) {
            s8d s8dVar = (s8d) tLObject;
            charSequence2 = iif.r(s8dVar).replace('\n', ' ');
            str2 = String.valueOf(s8dVar.id);
        } else if (tLObject instanceof iqb) {
            iqb iqbVar = (iqb) tLObject;
            charSequence2 = iqbVar.title.replace('\n', ' ');
            str2 = String.valueOf(-iqbVar.id);
        } else if (tLObject instanceof kyb) {
            charSequence2 = ((kyb) tLObject).title.replace('\n', ' ');
            str2 = "game";
        } else {
            if (tLObject instanceof kxb) {
                kxb kxbVar = (kxb) tLObject;
                charSequence2 = kxbVar.link.replace('\n', ' ');
                str3 = "invite";
                tLObject2 = kxbVar;
            } else if (tLObject instanceof fyb) {
                charSequence2 = xq4.j((fyb) tLObject, null, null);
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
        fff fffVar = new fff(str2);
        fffVar.c = tLObject3;
        spannableStringBuilder.setSpan(fffVar, indexOf, charSequence2.length() + indexOf, 33);
        return spannableStringBuilder;
    }

    public static boolean U3(fac facVar, boolean z) {
        if (facVar == null || s1(facVar) == null || (s1(facVar) instanceof vfc)) {
            return true;
        }
        return z && (s1(facVar) instanceof ogc);
    }

    public static String V(TLRPC.Document document) {
        return W(document, "😀", null);
    }

    public static qvb V1(TLRPC.Document document) {
        if (document != null && document.attributes != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                jvb jvbVar = document.attributes.get(i);
                if ((jvbVar instanceof qvb) && jvbVar.round_message) {
                    return (qvb) jvbVar;
                }
            }
        }
        return null;
    }

    public static String W(TLRPC.Document document, String str, Integer num) {
        if (document != null) {
            int size = document.attributes.size();
            for (int i = 0; i < size; i++) {
                jvb jvbVar = document.attributes.get(i);
                if ((jvbVar instanceof lvb) || (jvbVar instanceof pvb)) {
                    if (num != null) {
                        dpd o0 = cw6.e0(num.intValue()).o0(jvbVar.stickerset, true);
                        StringBuilder sb = new StringBuilder("");
                        if (o0 != null && o0.packs != null) {
                            for (int i2 = 0; i2 < o0.packs.size(); i2++) {
                                qzc qzcVar = o0.packs.get(i2);
                                if (qzcVar.documents.contains(Long.valueOf(document.id))) {
                                    sb.append(qzcVar.emoticon);
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(sb)) {
                            return sb.toString();
                        }
                    }
                    return jvbVar.alt;
                }
            }
        }
        return str;
    }

    public static boolean W2(TLRPC.Document document, boolean z) {
        if (document != null && (("application/x-tgsticker".equals(document.mime_type) && !document.thumbs.isEmpty()) || "application/x-tgsdice".equals(document.mime_type))) {
            if (z) {
                return true;
            }
            int size = document.attributes.size();
            for (int i = 0; i < size; i++) {
                jvb jvbVar = document.attributes.get(i);
                if (jvbVar instanceof pvb) {
                    return jvbVar.stickerset instanceof c7c;
                }
                if (jvbVar instanceof lvb) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int[] W5(fac facVar) {
        int i;
        int i2;
        ArrayList<z1d> arrayList = facVar.transcription_timestamps;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        String str = facVar.message;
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
            z1d z1dVar = arrayList.get(i6);
            if (z1dVar != null && (i = z1dVar.offset) >= 0 && (i2 = z1dVar.time_ms) >= i3 && i2 >= 0) {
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
                        iArr[i5 - 1] = z1dVar.time_ms;
                    }
                    iArr[i5] = i;
                    iArr[i5 + 1] = length;
                    int i8 = i5 + 3;
                    int i9 = z1dVar.time_ms;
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

    public static TLRPC.Photo X(trc trcVar, ArrayList arrayList) {
        if (arrayList != null && trcVar != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                wjc wjcVar = (wjc) obj;
                if (wjcVar instanceof jlc) {
                    ArrayList<TLRPC.Photo> arrayList2 = trcVar.photos;
                    long j = ((jlc) wjcVar).photo_id;
                    Typeface typeface = pm.a;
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
                if (wjcVar instanceof jkc) {
                    return X(trcVar, ((jkc) wjcVar).items);
                }
                if (wjcVar instanceof olc) {
                    return X(trcVar, ((olc) wjcVar).items);
                }
            }
        }
        return null;
    }

    public static String X0(fac facVar) {
        TLRPC.PhotoSize y;
        if (s1(facVar) instanceof rfc) {
            return le4.t(null, J0(facVar));
        }
        if (!(s1(facVar) instanceof fgc)) {
            return (!(s1(facVar) instanceof ogc) || s1(facVar).webpage == null) ? "" : le4.t(null, s1(facVar).webpage.document);
        }
        ArrayList<TLRPC.PhotoSize> arrayList = s1(facVar).photo.sizes;
        return (arrayList.size() <= 0 || (y = le4.y(arrayList, pm.b1(false), false, null, false)) == null) ? "" : le4.t(null, y);
    }

    public static boolean X2(fac facVar) {
        boolean B = nth.B(facVar.dialog_id);
        if ((!B || facVar.stickerVerified == 1) && s1(facVar) != null) {
            if (W2(s1(facVar).document, !B || facVar.out)) {
                return true;
            }
        }
        return false;
    }

    public static boolean X3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeAudio) {
                    return !r2.voice;
                }
            }
            if (!TextUtils.isEmpty(document.mime_type)) {
                String lowerCase = document.mime_type.toLowerCase();
                if (lowerCase.equals("audio/flac") || lowerCase.equals("audio/ogg") || lowerCase.equals("audio/opus") || lowerCase.equals("audio/x-opus+ogg") || (lowerCase.equals("application/octet-stream") && le4.D(document).endsWith(".opus"))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static toc Y(z77 z77Var, byte[] bArr) {
        hgc hgcVar;
        soc socVar;
        mfc r1 = r1(z77Var);
        if ((r1 instanceof hgc) && (socVar = (hgcVar = (hgc) r1).poll) != null && socVar.answers != null) {
            for (int i = 0; i < hgcVar.poll.answers.size(); i++) {
                toc tocVar = hgcVar.poll.answers.get(i);
                if (Arrays.equals(tocVar.option, bArr)) {
                    return tocVar;
                }
            }
        }
        return null;
    }

    public static String Y0(mfc mfcVar) {
        tcd tcdVar;
        TLRPC.PhotoSize y;
        if (mfcVar instanceof rfc) {
            return le4.t(null, mfcVar.document);
        }
        if (!(mfcVar instanceof fgc)) {
            return (!(mfcVar instanceof ogc) || (tcdVar = mfcVar.webpage) == null) ? "" : le4.t(null, tcdVar.document);
        }
        ArrayList<TLRPC.PhotoSize> arrayList = mfcVar.photo.sizes;
        return (arrayList.size() <= 0 || (y = le4.y(arrayList, pm.b1(false), false, null, false)) == null) ? "" : le4.t(null, y);
    }

    public static long Y1(long j, fac facVar) {
        bnc bncVar;
        bnc bncVar2 = facVar.saved_peer_id;
        if (bncVar2 != null) {
            long j2 = bncVar2.chat_id;
            if (j2 == 0) {
                j2 = bncVar2.channel_id;
                if (j2 == 0) {
                    return bncVar2.user_id;
                }
            }
            return -j2;
        }
        if (facVar.from_id.user_id != j) {
            return 0L;
        }
        jfc jfcVar = facVar.fwd_from;
        if (jfcVar != null && (bncVar = jfcVar.saved_from_peer) != null) {
            return nth.n(bncVar);
        }
        if ((jfcVar == null || jfcVar.from_id == null) && jfcVar != null) {
            return 2666000L;
        }
        return j;
    }

    public static boolean Y3(fac facVar) {
        return s1(facVar) instanceof ogc ? X3(s1(facVar).webpage.document) : s1(facVar) != null && X3(s1(facVar).document);
    }

    public static boolean Y4(TLRPC.Document document) {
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
                    if (oia.x0 && !z2 && "video/x-matroska".equals(document.mime_type)) {
                        z2 = true;
                    }
                    if (!z2 || z) {
                        break;
                    }
                    return true;
                }
                jvb jvbVar = document.attributes.get(i);
                if (jvbVar instanceof qvb) {
                    if (jvbVar.round_message) {
                        break;
                    }
                    i2 = jvbVar.w;
                    i3 = jvbVar.h;
                    z2 = true;
                } else if (jvbVar instanceof kvb) {
                    z = true;
                } else if (jvbVar instanceof mvb) {
                    str = jvbVar.file_name;
                }
                i++;
            }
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

    public static boolean Z2(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            jvb jvbVar = document.attributes.get(i);
            if ((jvbVar instanceof pvb) || (jvbVar instanceof lvb)) {
                return true;
            }
        }
        return false;
    }

    public static boolean Z4(fac facVar) {
        trc trcVar;
        if (facVar != null && (trcVar = facVar.rich_message) != null) {
            return Y4(b0(trcVar, qbi.b(trcVar.blocks)));
        }
        if (s1(facVar) == null || !b5(s1(facVar).document)) {
            return s1(facVar) instanceof ogc ? Y4(s1(facVar).webpage.document) : s1(facVar) != null && Y4(s1(facVar).document);
        }
        return false;
    }

    public static void a(Spannable spannable, ArrayList arrayList, boolean z) {
        b(spannable, arrayList, z, false, false, false, 0);
    }

    public static p1d a0(int i, z77 z77Var) {
        kgc kgcVar;
        q1d q1dVar;
        mfc r1 = r1(z77Var);
        if ((r1 instanceof kgc) && (q1dVar = (kgcVar = (kgc) r1).todo) != null && q1dVar.list != null) {
            for (int i2 = 0; i2 < kgcVar.todo.list.size(); i2++) {
                p1d p1dVar = kgcVar.todo.list.get(i2);
                if (p1dVar.id == i) {
                    return p1dVar;
                }
            }
        }
        return null;
    }

    public static boolean a3(wjc wjcVar) {
        return (wjcVar instanceof slc) || (wjcVar instanceof flc) || (wjcVar instanceof zjc) || (wjcVar instanceof okc) || (wjcVar instanceof elc) || (wjcVar instanceof jlc) || (wjcVar instanceof wlc) || (wjcVar instanceof jkc) || (wjcVar instanceof olc);
    }

    public static boolean a4(TLRPC.Document document) {
        if (document != null && "video/mp4".equals(document.mime_type)) {
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                jvb jvbVar = document.attributes.get(i3);
                if (jvbVar instanceof kvb) {
                    z = true;
                } else if (jvbVar instanceof qvb) {
                    i = jvbVar.w;
                    i2 = jvbVar.h;
                }
            }
            if (z && i <= 1280 && i2 <= 1280) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:167:0x01bc, code lost:
    
        if (r14.contains("domain=telegrampassport") == false) goto L146;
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
        CharSequence a = tq4.a(charSequence, false);
        Spannable spannable2 = (Spannable) a;
        URLSpan[] uRLSpanArr = (URLSpan[]) spannable2.getSpans(0, a.length(), URLSpan.class);
        boolean z7 = uRLSpanArr != null && uRLSpanArr.length > 0;
        if (arrayList != null && !arrayList.isEmpty()) {
            byte b2 = z4 ? (byte) 2 : z ? (byte) 1 : (byte) 0;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList(arrayList);
            Collections.sort(arrayList3, new ic6((byte) 16));
            int size = arrayList3.size();
            int i8 = 0;
            while (i8 < size) {
                fec fecVar = (fec) arrayList3.get(i8);
                if (fecVar.length > 0 && (i6 = fecVar.offset) >= 0 && i6 < a.length()) {
                    if (fecVar.offset + fecVar.length > a.length()) {
                        fecVar.length = a.length() - fecVar.offset;
                    }
                    if ((!z5 || (fecVar instanceof jec) || (fecVar instanceof uec) || (fecVar instanceof afc) || (fecVar instanceof dfc) || (fecVar instanceof iec) || (fecVar instanceof sec) || (fecVar instanceof mec) || (fecVar instanceof yec) || (fecVar instanceof wec) || (fecVar instanceof gec) || (fecVar instanceof bfc) || (fecVar instanceof zec) || (fecVar instanceof nec) || (fecVar instanceof pec) || (fecVar instanceof qec) || (fecVar instanceof oec)) && uRLSpanArr != null && uRLSpanArr.length > 0) {
                        for (int i9 = 0; i9 < uRLSpanArr.length; i9++) {
                            URLSpan uRLSpan = uRLSpanArr[i9];
                            if (uRLSpan != null) {
                                int spanStart = spannable2.getSpanStart(uRLSpan);
                                int spanEnd = spannable2.getSpanEnd(uRLSpanArr[i9]);
                                int i10 = fecVar.offset;
                                if ((i10 <= spanStart && fecVar.length + i10 >= spanStart) || (i10 <= spanEnd && i10 + fecVar.length >= spanEnd)) {
                                    spannable2.removeSpan(uRLSpanArr[i9]);
                                    uRLSpanArr[i9] = null;
                                }
                            }
                        }
                    }
                    if ((i != 1 || (fecVar instanceof tec)) && !(fecVar instanceof nec) && !(fecVar instanceof iec) && !(fecVar instanceof yec) && !(fecVar instanceof qec)) {
                        qte qteVar = new qte();
                        int i11 = fecVar.offset;
                        qteVar.b = i11;
                        qteVar.c = i11 + fecVar.length;
                        if (fecVar instanceof zec) {
                            qteVar.a = 256;
                        } else if (fecVar instanceof afc) {
                            qteVar.a = 8;
                        } else if (fecVar instanceof oec) {
                            qteVar.a = TLObject.FLAG_13;
                        } else if (fecVar instanceof dfc) {
                            qteVar.a = 16;
                        } else if (fecVar instanceof jec) {
                            qteVar.a = 1;
                        } else if (fecVar instanceof uec) {
                            qteVar.a = 2;
                        } else if (fecVar instanceof mec) {
                            qteVar.a = 4;
                        } else if (fecVar instanceof pec) {
                            qteVar.a = TLObject.FLAG_12;
                        } else {
                            if (fecVar instanceof wec) {
                                if (z2) {
                                    qteVar.a = 64;
                                    qteVar.d = fecVar;
                                }
                            } else if (fecVar instanceof gec) {
                                if (z2) {
                                    qteVar.a = 64;
                                    qteVar.d = fecVar;
                                }
                            } else if (!z5 || (fecVar instanceof bfc) || (fecVar instanceof sec)) {
                                if (((fecVar instanceof ffc) || (fecVar instanceof bfc)) && (str2 = fecVar.url) != null) {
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
                                if (!(fecVar instanceof vec) || z2) {
                                    qteVar.a = 128;
                                    qteVar.d = fecVar;
                                    if (fecVar instanceof bfc) {
                                        qteVar.a = 1152;
                                    }
                                }
                            }
                            i8++;
                            size = i5;
                        }
                        int size2 = arrayList2.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            qte qteVar2 = (qte) arrayList2.get(i12);
                            if ((qteVar2.a & 256) == 0 || qteVar.b < qteVar2.b || qteVar.c > qteVar2.c) {
                                int i13 = qteVar.b;
                                int i14 = qteVar2.b;
                                if (i13 > i14) {
                                    int i15 = qteVar2.c;
                                    if (i13 < i15) {
                                        if (qteVar.c < i15) {
                                            qte qteVar3 = new qte(qteVar);
                                            qteVar3.c(qteVar2);
                                            arrayList2.add(i12 + 1, qteVar3);
                                            qte qteVar4 = new qte(qteVar2);
                                            qteVar4.b = qteVar.c;
                                            i12 += 2;
                                            size2 += 2;
                                            arrayList2.add(i12, qteVar4);
                                        } else {
                                            qte qteVar5 = new qte(qteVar);
                                            qteVar5.c(qteVar2);
                                            qteVar5.c = qteVar2.c;
                                            i12++;
                                            size2++;
                                            arrayList2.add(i12, qteVar5);
                                        }
                                        int i16 = qteVar.b;
                                        qteVar.b = qteVar2.c;
                                        qteVar2.c = i16;
                                    }
                                } else {
                                    int i17 = qteVar.c;
                                    if (i14 < i17) {
                                        i7 = size;
                                        int i18 = qteVar2.c;
                                        if (i17 == i18) {
                                            qteVar2.c(qteVar);
                                        } else if (i17 < i18) {
                                            qte qteVar6 = new qte(qteVar2);
                                            qteVar6.c(qteVar);
                                            qteVar6.c = qteVar.c;
                                            i12++;
                                            size2++;
                                            arrayList2.add(i12, qteVar6);
                                            qteVar2.b = qteVar.c;
                                        } else {
                                            qte qteVar7 = new qte(qteVar);
                                            qteVar7.b = qteVar2.c;
                                            i12++;
                                            size2++;
                                            arrayList2.add(i12, qteVar7);
                                            qteVar2.c(qteVar);
                                        }
                                        qteVar.c = i14;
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
                        if (qteVar.b < qteVar.c) {
                            arrayList2.add(qteVar);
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
                qte qteVar8 = (qte) arrayList2.get(i19);
                int i22 = qteVar8.b;
                if (i22 >= 0 && i22 < (i3 = qteVar8.c) && i3 <= a.length() && (i != 1 || (qteVar8.d instanceof tec))) {
                    fec fecVar2 = qteVar8.d;
                    if (fecVar2 != null) {
                        int i23 = fecVar2.offset;
                        str = TextUtils.substring(a, i23, fecVar2.length + i23);
                    } else {
                        str = null;
                    }
                    fec fecVar3 = qteVar8.d;
                    if (!(fecVar3 instanceof kec)) {
                        if ((fecVar3 instanceof tec) || (fecVar3 instanceof vec)) {
                            charSequence2 = a;
                            spannable = spannable2;
                            b = b2;
                            i4 = ws7.Y3;
                        } else if (fecVar3 instanceof lec) {
                            charSequence2 = a;
                            spannable = spannable2;
                            i4 = 250;
                            b = b2;
                        } else if (!(fecVar3 instanceof rec)) {
                            charSequence2 = a;
                            if (fecVar3 instanceof ffc) {
                                if (i20 < 250) {
                                    i20++;
                                    if (!str.toLowerCase().contains("://")) {
                                        boolean z8 = ww0.U0;
                                        str = (ww0.n(Uri.parse(str)) ? "tonsite://" : "http://").concat(str);
                                    }
                                    String replaceAll = str.replaceAll("∕|⁄|%E2%81%84|%E2%88%95", "/");
                                    if (j4h.l(replaceAll)) {
                                        spannable = spannable2;
                                        b = b2;
                                        z7 = true;
                                        i19++;
                                        spannable2 = spannable;
                                        b2 = b;
                                        a = charSequence2;
                                    } else {
                                        spannable2.setSpan(new cff(replaceAll, qteVar8), qteVar8.b, qteVar8.c, 33);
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
                            } else if (fecVar3 instanceof sec) {
                                if (i20 < 250) {
                                    i20++;
                                    spannable2.setSpan(new tq4(str, qteVar8, (sec) qteVar8.d), qteVar8.b, qteVar8.c, 33);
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
                                if (fecVar3 instanceof cfc) {
                                    spannable2.setSpan(new eff(c50.i("tonaddress:", str), qteVar8), qteVar8.b, qteVar8.c, 33);
                                } else if (fecVar3 instanceof hec) {
                                    spannable2.setSpan(new eff(c50.i("card:", str), qteVar8), qteVar8.b, qteVar8.c, 33);
                                } else if (fecVar3 instanceof xec) {
                                    String i24 = oc8.i(str, false);
                                    if (str.startsWith("+")) {
                                        i24 = c50.i("+", i24);
                                    }
                                    spannable2.setSpan(new eff(c50.i("tel:", i24), qteVar8), qteVar8.b, qteVar8.c, 33);
                                } else {
                                    if (fecVar3 instanceof bfc) {
                                        if (i20 < 250) {
                                            i20++;
                                            String str3 = fecVar3.url;
                                            if (str3 != null) {
                                                str3 = str3.replaceAll("∕|⁄|%E2%81%84|%E2%88%95", "/");
                                            }
                                            if (!j4h.l(str3)) {
                                                spannable2.setSpan(new gff(str3, qteVar8), qteVar8.b, qteVar8.c, 33);
                                            }
                                        }
                                        spannable = spannable2;
                                        b = b2;
                                        i19++;
                                        spannable2 = spannable;
                                        b2 = b;
                                        a = charSequence2;
                                    } else if (fecVar3 instanceof wec) {
                                        spannable2.setSpan(new hff(String.valueOf(((wec) qteVar8.d).user_id), b2, qteVar8), qteVar8.b, qteVar8.c, 33);
                                    } else if (fecVar3 instanceof gec) {
                                        spannable2.setSpan(new hff(String.valueOf(((gec) qteVar8.d).user_id.user_id), b2, qteVar8), qteVar8.b, qteVar8.c, 33);
                                    } else if ((qteVar8.a & 4) != 0) {
                                        Spannable spannable3 = spannable2;
                                        byte b3 = b2;
                                        spannable = spannable3;
                                        b = b3;
                                        spannable.setSpan(new dff(spannable3, qteVar8.b, qteVar8.c, b3, qteVar8), qteVar8.b, qteVar8.c, 33);
                                        z6 = false;
                                    } else {
                                        spannable = spannable2;
                                        b = b2;
                                        spannable.setSpan(new rte(qteVar8, 0), qteVar8.b, qteVar8.c, 33);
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
                            spannable2.setSpan(new gff(c50.i("mailto:", str), qteVar8), qteVar8.b, qteVar8.c, 33);
                            charSequence2 = a;
                            spannable = spannable2;
                            b = b2;
                            z6 = false;
                        }
                        if (i20 < i4) {
                            i20++;
                            spannable.setSpan(new eff(str, qteVar8), qteVar8.b, qteVar8.c, 33);
                            z6 = false;
                        } else {
                            i19++;
                            spannable2 = spannable;
                            b2 = b;
                            a = charSequence2;
                        }
                    } else if (i20 < 250) {
                        i20++;
                        spannable2.setSpan(new bff(str, b2, qteVar8), qteVar8.b, qteVar8.c, 33);
                        charSequence2 = a;
                        spannable = spannable2;
                        b = b2;
                        z6 = false;
                    }
                    if (!z6 && (qteVar8.a & 256) != 0 && i21 < 100) {
                        i21++;
                        spannable.setSpan(new rte(qteVar8, 0), qteVar8.b, qteVar8.c, 33);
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
                fec fecVar4 = (fec) arrayList3.get(i26);
                if (fecVar4.length > 0 && (i2 = fecVar4.offset) >= 0 && i2 < charSequence3.length()) {
                    if (fecVar4.offset + fecVar4.length > charSequence3.length()) {
                        fecVar4.length = charSequence3.length() - fecVar4.offset;
                    }
                    if (fecVar4 instanceof iec) {
                        int i27 = fecVar4.offset;
                        q69.d(spannable4, i27, fecVar4.length + i27, fecVar4.collapsed);
                    } else if (fecVar4 instanceof yec) {
                        if (i25 < 50) {
                            i25++;
                            int i28 = fecVar4.offset;
                            int i29 = fecVar4.length + i28;
                            spannable4.setSpan(new qk2(fecVar4.language, spannable4.subSequence(i28, i29).toString(), true), i28, i29, 33);
                        }
                    } else if (fecVar4 instanceof qec) {
                        int i30 = fecVar4.offset;
                        spannable4.setSpan(new cta(), i30, fecVar4.length + i30, 33);
                    }
                }
            }
        }
        return z7;
    }

    public static TLRPC.Document b0(trc trcVar, ArrayList arrayList) {
        if (arrayList != null && trcVar != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                wjc wjcVar = (wjc) obj;
                if (wjcVar instanceof wlc) {
                    return pm.a0(((wlc) wjcVar).video_id, trcVar.documents);
                }
                if (wjcVar instanceof jkc) {
                    return b0(trcVar, ((jkc) wjcVar).items);
                }
                if (wjcVar instanceof olc) {
                    return b0(trcVar, ((olc) wjcVar).items);
                }
            }
        }
        return null;
    }

    public static boolean b5(TLRPC.Document document) {
        return document != null && c5(document);
    }

    public static void c0(ArrayList arrayList, long j) {
        if (arrayList == null || arrayList.isEmpty() || j == 0) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            fac facVar = (fac) arrayList.get(i);
            if (facVar instanceof uhc) {
                snc sncVar = new snc();
                facVar.peer_id = sncVar;
                sncVar.channel_id = j;
            }
        }
    }

    public static boolean c5(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                jvb jvbVar = document.attributes.get(i);
                if ((jvbVar instanceof pvb) || (jvbVar instanceof lvb)) {
                    return "video/webm".equals(document.mime_type);
                }
            }
        }
        return false;
    }

    public static void c6(int i, fac facVar) {
        facVar.unread = (i & 1) == 0;
        facVar.media_unread = (i & 2) == 0;
    }

    public static void d(CharSequence charSequence, boolean z) {
        e(z, charSequence, true, false, false);
    }

    public static void d0(wjc wjcVar, int i, SpannableStringBuilder spannableStringBuilder, trc trcVar) {
        if ((wjcVar instanceof ulc) || (wjcVar instanceof vkc) || (wjcVar instanceof qlc) || (wjcVar instanceof wkc) || (wjcVar instanceof xkc) || (wjcVar instanceof ykc) || (wjcVar instanceof zkc) || (wjcVar instanceof alc) || (wjcVar instanceof blc) || (wjcVar instanceof dkc) || (wjcVar instanceof mlc)) {
            g0(wjcVar.text, i, spannableStringBuilder, 1);
            return;
        }
        int i2 = 0;
        if ((wjcVar instanceof ilc) || (wjcVar instanceof tkc) || (wjcVar instanceof clc)) {
            g0(wjcVar.text, i, spannableStringBuilder, 0);
            return;
        }
        if (wjcVar instanceof ekc) {
            ekc ekcVar = (ekc) wjcVar;
            while (i2 < ekcVar.blocks.size()) {
                if (i2 > 0) {
                    spannableStringBuilder.append("  ");
                }
                d0(ekcVar.blocks.get(i2), i, spannableStringBuilder, trcVar);
                if (spannableStringBuilder.length() >= i) {
                    spannableStringBuilder.delete(i, spannableStringBuilder.length());
                    spannableStringBuilder.append("…");
                    return;
                }
                i2++;
            }
            return;
        }
        if (wjcVar instanceof mkc) {
            g0(((mkc) wjcVar).title, i, spannableStringBuilder, 0);
            return;
        }
        if (wjcVar instanceof bkc) {
            g0(((bkc) wjcVar).author, i, spannableStringBuilder, 0);
            return;
        }
        TLRPC.Document document = null;
        if (wjcVar instanceof flc) {
            spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_formula, "fx")).append(" ").append((CharSequence) rf6.M0(2131754859, null));
            return;
        }
        if (wjcVar instanceof elc) {
            spannableStringBuilder.append((CharSequence) rf6.M0(2131748296, null));
            ylc ylcVar = wjcVar.caption;
            if (ylcVar == null || (ylcVar.text instanceof isc)) {
                return;
            }
            spannableStringBuilder.append("  ");
            g0(wjcVar.caption.text, i, spannableStringBuilder, 0);
            return;
        }
        if (wjcVar instanceof llc) {
            g0(wjcVar.text, i, spannableStringBuilder, 4);
            return;
        }
        if (wjcVar instanceof dlc) {
            dlc dlcVar = (dlc) wjcVar;
            for (int i3 = 0; i3 < dlcVar.items.size(); i3++) {
                if (i3 > 0) {
                    spannableStringBuilder.append("  ");
                }
                zlc zlcVar = dlcVar.items.get(i3);
                if (zlcVar instanceof cmc) {
                    cmc cmcVar = (cmc) zlcVar;
                    if (cmcVar.checkbox) {
                        spannableStringBuilder.append((CharSequence) M(cmcVar.checked)).append(" ");
                    } else {
                        spannableStringBuilder.append("• ");
                    }
                    g0(cmcVar.text, i, spannableStringBuilder, 0);
                } else if (zlcVar instanceof amc) {
                    amc amcVar = (amc) zlcVar;
                    if (amcVar.checkbox) {
                        spannableStringBuilder.append((CharSequence) M(amcVar.checked)).append(" ");
                    } else {
                        spannableStringBuilder.append("• ");
                    }
                    for (int i4 = 0; i4 < amcVar.blocks.size(); i4++) {
                        if (i4 > 0) {
                            spannableStringBuilder.append("  ");
                        }
                        d0(amcVar.blocks.get(i4), i, spannableStringBuilder, trcVar);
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
        if (wjcVar instanceof glc) {
            glc glcVar = (glc) wjcVar;
            for (int i5 = 0; i5 < glcVar.items.size(); i5++) {
                if (i5 > 0) {
                    spannableStringBuilder.append("  ");
                }
                emc emcVar = glcVar.items.get(i5);
                if (emcVar instanceof hmc) {
                    hmc hmcVar = (hmc) emcVar;
                    spannableStringBuilder.append((CharSequence) hmcVar.num);
                    spannableStringBuilder.append(". ");
                    if (hmcVar.checkbox) {
                        spannableStringBuilder.append((CharSequence) M(hmcVar.checked)).append(" ");
                    }
                    g0(hmcVar.text, i, spannableStringBuilder, 0);
                } else if (emcVar instanceof fmc) {
                    fmc fmcVar = (fmc) emcVar;
                    spannableStringBuilder.append((CharSequence) fmcVar.num);
                    spannableStringBuilder.append(". ");
                    if (fmcVar.checkbox) {
                        spannableStringBuilder.append((CharSequence) M(fmcVar.checked)).append(" ");
                    }
                    for (int i6 = 0; i6 < fmcVar.blocks.size(); i6++) {
                        if (i6 > 0) {
                            spannableStringBuilder.append("  ");
                        }
                        d0(fmcVar.blocks.get(i6), i, spannableStringBuilder, trcVar);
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
        if (wjcVar instanceof slc) {
            spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_preview_table, "⊞")).append(" ");
            urc urcVar = ((slc) wjcVar).title;
            if (urcVar == null || (urcVar instanceof isc)) {
                spannableStringBuilder.append((CharSequence) rf6.M0(2131754850, null));
                return;
            } else {
                g0(urcVar, i, spannableStringBuilder, 0);
                return;
            }
        }
        if (wjcVar instanceof zjc) {
            zjc zjcVar = (zjc) wjcVar;
            while (true) {
                if (i2 >= trcVar.documents.size()) {
                    break;
                }
                if (trcVar.documents.get(i2).id == zjcVar.audio_id) {
                    document = trcVar.documents.get(i2);
                    break;
                }
                i2++;
            }
            if (document != null) {
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) pm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes);
                mvb mvbVar = (mvb) pm.W(mvb.class, document.attributes);
                if (tL_documentAttributeAudio == null) {
                    if (mvbVar == null || mvbVar.file_name == null) {
                        return;
                    }
                    spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) mvbVar.file_name);
                    return;
                }
                if (!TextUtils.isEmpty(tL_documentAttributeAudio.title) && !TextUtils.isEmpty(tL_documentAttributeAudio.performer)) {
                    spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) tL_documentAttributeAudio.performer).append(" – ").append((CharSequence) tL_documentAttributeAudio.title);
                    return;
                }
                if (!TextUtils.isEmpty(tL_documentAttributeAudio.title)) {
                    spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) tL_documentAttributeAudio.title);
                    return;
                } else {
                    if (mvbVar == null || mvbVar.file_name == null) {
                        return;
                    }
                    spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) mvbVar.file_name);
                    return;
                }
            }
            return;
        }
        if (wjcVar instanceof okc) {
            TLRPC.Document a0 = pm.a0(((okc) wjcVar).document_id, trcVar.documents);
            if (a0 != null) {
                String D = le4.D(a0);
                SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) j6(R.drawable.msg_filled_data_files, "📎")).append(" ");
                if (TextUtils.isEmpty(D)) {
                    D = rf6.M0(2131753928, null);
                }
                append.append((CharSequence) D);
                return;
            }
            return;
        }
        if (wjcVar instanceof lkc) {
            d0(((lkc) wjcVar).cover, i, spannableStringBuilder, trcVar);
            return;
        }
        if (wjcVar instanceof jlc) {
            spannableStringBuilder.append((CharSequence) rf6.M0(2131753901, null));
            return;
        }
        if (wjcVar instanceof wlc) {
            spannableStringBuilder.append((CharSequence) rf6.M0(2131753886, null));
            return;
        }
        if (wjcVar instanceof jkc) {
            spannableStringBuilder.append((CharSequence) rf6.M0(2131754891, null));
            return;
        }
        if (wjcVar instanceof olc) {
            spannableStringBuilder.append((CharSequence) rf6.M0(2131754851, null));
            return;
        }
        if (wjcVar instanceof vlc) {
            spannableStringBuilder.append((CharSequence) rf6.M0(2131743246, null));
            return;
        }
        if (wjcVar instanceof hkc) {
            hkc hkcVar = (hkc) wjcVar;
            for (int i7 = 0; i7 < hkcVar.buttons.size(); i7++) {
                if (i7 > 0) {
                    spannableStringBuilder.append("  ");
                }
                g0(hkcVar.buttons.get(i7).text, i, spannableStringBuilder, 0);
            }
        }
    }

    public static void e(boolean z, CharSequence charSequence, boolean z2, boolean z4, boolean z5) {
        if ((charSequence instanceof Spannable) && N(charSequence)) {
            try {
                pm.c((Spannable) charSequence, 1, z5, false);
            } catch (Exception e) {
                qe4.g(e, true);
            }
            h(z, charSequence, z2, 0, 0, z4);
        }
    }

    public static SpannableStringBuilder e0(trc trcVar) {
        return f0(trcVar, 1024);
    }

    public static long e1(fac facVar) {
        return G1(facVar.from_id);
    }

    public static boolean e3(int i, z77 z77Var) {
        kgc kgcVar;
        q1d q1dVar;
        mfc r1 = r1(z77Var);
        if ((r1 instanceof kgc) && (q1dVar = (kgcVar = (kgc) r1).todo) != null && q1dVar.list != null) {
            for (int i2 = 0; i2 < kgcVar.completions.size(); i2++) {
                if (kgcVar.completions.get(i2).id == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e5(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                jvb jvbVar = document.attributes.get(i);
                if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                    return jvbVar.voice;
                }
            }
        }
        return false;
    }

    public static SpannableStringBuilder f0(trc trcVar, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (trcVar != null) {
            ArrayList b = qbi.b(trcVar.blocks);
            for (int i2 = 0; i2 < b.size(); i2++) {
                wjc wjcVar = (wjc) b.get(i2);
                if (i2 > 0) {
                    spannableStringBuilder.append((CharSequence) "  ");
                }
                d0(wjcVar, i, spannableStringBuilder, trcVar);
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
    public static CharSequence f2(zsb zsbVar) {
        String str;
        if (zsbVar instanceof atb) {
            return rf6.M0(2131754244, null);
        }
        if (!(zsbVar instanceof ctb)) {
            return rf6.M0(2131747711, null);
        }
        ctb ctbVar = (ctb) zsbVar;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < ctbVar.reactions.size(); i++) {
            if (i != 0) {
                spannableStringBuilder.append((CharSequence) " ");
            }
            qqc qqcVar = ctbVar.reactions.get(i);
            if (qqcVar instanceof vqc) {
                str = ((vqc) qqcVar).emoticon;
            } else if (qqcVar instanceof uqc) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d");
                spannableStringBuilder2.setSpan(new pn(((uqc) qqcVar).document_id, (Paint.FontMetricsInt) null), 0, 1, 0);
                str = spannableStringBuilder2;
            } else {
                str = "";
            }
            spannableStringBuilder.append(wx3.m(str, null, false, null, 0));
        }
        return spannableStringBuilder;
    }

    public static boolean f4(fac facVar) {
        TLRPC.Photo photo;
        trc trcVar;
        if (facVar != null && (trcVar = facVar.rich_message) != null) {
            return X(trcVar, qbi.b(trcVar.blocks)) != null;
        }
        if (s1(facVar) instanceof ogc) {
            return (s1(facVar).webpage.photo instanceof TLRPC.TL_photo) && !(s1(facVar).webpage.document instanceof TLRPC.TL_document);
        }
        gac gacVar = facVar.action;
        return (gacVar == null || (photo = gacVar.photo) == null) ? s1(facVar) instanceof fgc : photo instanceof TLRPC.TL_photo;
    }

    public static boolean f5(fac facVar) {
        return s1(facVar) instanceof ogc ? e5(s1(facVar).webpage.document) : s1(facVar) != null && e5(s1(facVar).document);
    }

    public static void g(int i, ygc ygcVar, int i2, long j, boolean z) {
        dhc dhcVar = null;
        rqc rqcVar = null;
        for (int i3 = 0; i3 < ygcVar.results.size(); i3++) {
            if (ygcVar.results.get(i3).reaction instanceof xqc) {
                rqcVar = ygcVar.results.get(i3);
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 >= ygcVar.top_reactors.size()) {
                break;
            }
            if (ygcVar.top_reactors.get(i4).my) {
                dhcVar = ygcVar.top_reactors.get(i4);
                break;
            }
            i4++;
        }
        if (rqcVar == null && i2 > 0) {
            rqcVar = new sqc();
            rqcVar.reaction = new xqc();
            ygcVar.results.add(0, rqcVar);
        }
        if (rqcVar != null) {
            rqcVar.chosen = z;
            int max = Math.max(0, rqcVar.count + i2);
            rqcVar.count = max;
            if (max <= 0) {
                ygcVar.results.remove(rqcVar);
            }
        }
        if (dhcVar == null && i2 > 0) {
            dhcVar = new ehc();
            dhcVar.my = true;
            ygcVar.top_reactors.add(dhcVar);
        }
        if (dhcVar != null) {
            dhcVar.count = Math.max(0, dhcVar.count + i2);
            dhcVar.anonymous = j == 2666000;
            if (j == 0 || j == 2666000) {
                dhcVar.peer_id = gg7.w1(i).C1(zhf.h(i).e());
            } else {
                dhcVar.peer_id = gg7.w1(i).C1(j);
            }
            if (dhcVar.count <= 0) {
                ygcVar.top_reactors.remove(dhcVar);
            }
        }
    }

    public static void g0(urc urcVar, int i, SpannableStringBuilder spannableStringBuilder, int i2) {
        if (urcVar != null) {
            int length = spannableStringBuilder.length();
            if (urcVar instanceof ssc) {
                spannableStringBuilder.append((CharSequence) ((ssc) urcVar).text_plain);
            } else if (urcVar instanceof TL_iv.textButton) {
                g0(urcVar.text, i, spannableStringBuilder, i2);
            } else if (urcVar instanceof asc) {
                g0(urcVar.text, i, spannableStringBuilder, i2 | 1);
            } else if (urcVar instanceof msc) {
                g0(urcVar.text, i, spannableStringBuilder, i2 | 2);
            } else if (urcVar instanceof ysc) {
                g0(urcVar.text, i, spannableStringBuilder, i2 | 16);
            } else if (urcVar instanceof usc) {
                g0(urcVar.text, i, spannableStringBuilder, i2 | 8);
            } else if (urcVar instanceof jsc) {
                g0(urcVar.text, i, spannableStringBuilder, i2 | 4);
            } else if (urcVar instanceof tsc) {
                g0(urcVar.text, i, spannableStringBuilder, i2 | 256);
            } else if (urcVar instanceof zsc) {
                g0(urcVar.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    qte qteVar = new qte();
                    qteVar.a = i2;
                    spannableStringBuilder.setSpan(new cff(urcVar.url, qteVar), length, spannableStringBuilder.length(), 33);
                }
            } else if (urcVar instanceof hsc) {
                g0(urcVar.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    qte qteVar2 = new qte();
                    qteVar2.a = i2;
                    spannableStringBuilder.setSpan(new gff("mailto:" + urcVar.email, qteVar2), length, spannableStringBuilder.length(), 33);
                }
            } else if (urcVar instanceof osc) {
                spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_formula, "fx")).append(" ").append((CharSequence) rf6.M0(2131754859, null));
            } else if (urcVar instanceof rsc) {
                g0(urcVar.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    rsc rscVar = (rsc) urcVar;
                    String i3 = oc8.i(rscVar.phone, false);
                    if (rscVar.phone.startsWith("+")) {
                        i3 = c50.i("+", i3);
                    }
                    qte qteVar3 = new qte();
                    qteVar3.a = i2;
                    spannableStringBuilder.setSpan(new eff(c50.i("tel:", i3), qteVar3), length, spannableStringBuilder.length(), 33);
                }
            } else if (urcVar instanceof dsc) {
                ArrayList<urc> arrayList = ((dsc) urcVar).texts;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    urc urcVar2 = arrayList.get(i4);
                    i4++;
                    g0(urcVar2, i, spannableStringBuilder, i2);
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
            qte qteVar4 = new qte();
            qteVar4.a = i2;
            spannableStringBuilder.setSpan(new rte(qteVar4, 0), length, spannableStringBuilder.length(), 33);
        }
    }

    public static int g1(gac gacVar) {
        return Math.round(gacVar.days / 30.0f);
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
        eff effVar;
        Object[] objArr;
        eff bffVar;
        if (charSequence == null) {
            return;
        }
        int i6 = 3;
        int i7 = 1;
        try {
            if (i == 3 || i == 4) {
                try {
                    Pattern pattern = x3;
                    if (pattern == null) {
                        pattern = Pattern.compile("\\b(?:(\\d{1,2}):)?(\\d{1,3}):([0-5][0-9])\\b(?: - |)([^\\n]*)");
                        x3 = pattern;
                    }
                    matcher = pattern.matcher(charSequence);
                } catch (Exception e) {
                    e = e;
                    z5 = 1;
                    qe4.g(e, z5);
                    return;
                }
            } else if (i == 1) {
                Pattern pattern2 = w3;
                if (pattern2 == null) {
                    pattern2 = Pattern.compile("(^|\\s|\\()@[a-zA-Z\\d_.]{1,32}|(^|\\s|\\()#[\\w.]+");
                    w3 = pattern2;
                }
                matcher = pattern2.matcher(charSequence);
            } else {
                Pattern pattern3 = v3;
                if (pattern3 == null) {
                    pattern3 = Pattern.compile("(^|\\s)/[a-zA-Z@\\d_]{1,255}|(^|\\s|\\()@[a-zA-Z\\d_]{1,32}|(^|\\s|\\()#[^0-9][\\w.]+(@[^0-9][\\w.]+)?|(^|\\s|\\()\\$[^0-9][\\w.]+(@[^0-9][\\w.]+)?|(^|\\s)\\$[A-Z]{3,8}([ ,.]|$)");
                    v3 = pattern3;
                }
                matcher = pattern3.matcher(charSequence);
            }
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                int i8 = 0;
                while (matcher.find() && i8 < 100) {
                    int start = matcher.start();
                    int end = matcher.end();
                    eff effVar2 = null;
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
                                    effVar = new eff("video?" + i9, (qte) null);
                                } else {
                                    effVar = new eff("audio?" + i9, (qte) null);
                                }
                                effVar2 = effVar;
                                effVar2.d = charSequence2;
                                if (effVar2 == null) {
                                    if (z4 && (objArr = (ClickableSpan[]) spannable.getSpans(start, end, ClickableSpan.class)) != null && objArr.length > 0) {
                                        spannable.removeSpan(objArr[i3]);
                                    }
                                    spannable.setSpan(effVar2, start, end, i3);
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
                                bffVar = new eff("https://instagram.com/" + charSequence.subSequence(start + 1, end).toString(), (qte) null);
                            } else {
                                bffVar = new eff("https://www.instagram.com/explore/tags/" + charSequence.subSequence(start + 1, end).toString(), (qte) null);
                            }
                        } else if (i == 2) {
                            if (charAt == '@') {
                                bffVar = new eff("https://twitter.com/" + charSequence.subSequence(start + 1, end).toString(), (qte) null);
                            } else {
                                bffVar = new eff("https://twitter.com/hashtag/" + charSequence.subSequence(start + 1, end).toString(), (qte) null);
                            }
                        } else if (charSequence.charAt(start) != '/') {
                            String charSequence3 = charSequence.subSequence(start, end).toString();
                            if (charSequence3 != null) {
                                charSequence3 = charSequence3.replaceAll("∕|⁄|%E2%81%84|%E2%88%95", "/");
                            }
                            i5 = i6;
                            i4 = i8;
                            effVar2 = new eff(charSequence3, (qte) null);
                            if (effVar2 == null) {
                            }
                            i6 = i5;
                        } else if (z2) {
                            bffVar = new bff(charSequence.subSequence(start, end).toString(), z ? 1 : 0, null);
                        } else {
                            i5 = i6;
                            i4 = i8;
                            if (effVar2 == null) {
                            }
                            i6 = i5;
                        }
                        i5 = i6;
                        effVar2 = bffVar;
                        i4 = i8;
                        if (effVar2 == null) {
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

    public static long h2(int i, fac facVar, int i2) {
        long j2 = j2(i, facVar, o3h.a(i2, 1), o3h.a(i2, 4));
        if (j2 == 0 && o3h.a(i2, 8)) {
            return -1L;
        }
        return j2;
    }

    public static boolean h4(szc szcVar) {
        rzc rzcVar;
        if (szcVar != null && (rzcVar = szcVar.set) != null && !rzcVar.emojis) {
            return false;
        }
        ArrayList<TLRPC.Document> arrayList = szcVar instanceof uzc ? ((uzc) szcVar).documents : szcVar.covers;
        if (szcVar != null && arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (!A3(arrayList.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean h6(fac facVar) {
        int i;
        if ((facVar == null || facVar.media == null || !((e5(J0(facVar)) || w4(facVar)) && facVar.media.ttl_seconds == Integer.MAX_VALUE)) && !(s1(facVar) instanceof egc)) {
            return facVar instanceof TLRPC.TL_message_secret ? ((s1(facVar) instanceof fgc) || Z4(facVar)) && (i = facVar.ttl) > 0 && i <= 60 : ((s1(facVar) instanceof fgc) || (s1(facVar) instanceof rfc)) && s1(facVar).ttl_seconds != 0;
        }
        return true;
    }

    public static CharSequence i0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        ave.M();
        TextPaint textPaint = ave.m2;
        if (textPaint == null) {
            textPaint = new TextPaint(1);
            textPaint.setTypeface(pm.o());
            textPaint.setTextSize(pm.M(Math.max(16, oia.S0) - 2));
        }
        return k0(tL_textWithEntities, z, false, textPaint);
    }

    public static long i2(int i, fac facVar, boolean z) {
        return j2(i, facVar, z, false);
    }

    public static boolean i4(dpd dpdVar) {
        rzc rzcVar;
        if ((dpdVar == null || (rzcVar = dpdVar.set) == null || rzcVar.emojis) && dpdVar != null && dpdVar.documents != null) {
            for (int i = 0; i < dpdVar.documents.size(); i++) {
                if (!A3(dpdVar.documents.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean i5(hgc hgcVar) {
        apc apcVar;
        if (hgcVar != null && (apcVar = hgcVar.results) != null && !apcVar.results.isEmpty()) {
            int size = hgcVar.results.results.size();
            for (int i = 0; i < size; i++) {
                if (hgcVar.results.results.get(i).voters > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence j0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, TextPaint textPaint) {
        return k0(tL_textWithEntities, z, false, textPaint);
    }

    public static long j2(int i, fac facVar, boolean z, boolean z2) {
        int i2;
        long e = zhf.h(i).e();
        if (z2) {
            return z1(facVar);
        }
        if ((facVar.flags & TLObject.FLAG_30) != 0 && nth.n(facVar.peer_id) == e) {
            i2 = facVar.quick_reply_shortcut_id;
        } else {
            if (!z && i >= 0 && nth.n(facVar.peer_id) == e) {
                return Y1(e, facVar);
            }
            gac gacVar = facVar.action;
            if (gacVar instanceof zdc) {
                i2 = facVar.id;
            } else {
                ihc ihcVar = facVar.reply_to;
                if (ihcVar == null || !ihcVar.forum_topic) {
                    return z ? 1L : 0L;
                }
                if (!(facVar instanceof whc) || (gacVar instanceof scc)) {
                    i2 = ihcVar.reply_to_top_id;
                    if (i2 == 0) {
                        i2 = ihcVar.reply_to_msg_id;
                    }
                } else {
                    i2 = ihcVar.reply_to_msg_id;
                    if (i2 == 0) {
                        i2 = ihcVar.reply_to_top_id;
                    }
                }
            }
        }
        return i2;
    }

    public static boolean j3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof nvb) {
                    return true;
                }
            }
        }
        return false;
    }

    public static SpannableStringBuilder j6(int i, String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new fn2(i, 0), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static CharSequence k0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, boolean z2, TextPaint textPaint) {
        if (tL_textWithEntities == null || tL_textWithEntities.text == null) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
        b(spannableStringBuilder, tL_textWithEntities.entities, z, false, z2, false, 0);
        return Q5(wx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
    }

    public static int k1(pmb pmbVar) {
        int t2 = (int) t2(pmbVar.content);
        return t2 == 0 ? (int) t2(pmbVar.thumb) : t2;
    }

    public static int k2(fac facVar) {
        int i = !facVar.unread ? 1 : 0;
        return !facVar.media_unread ? i | 2 : i;
    }

    public static boolean k3(TLRPC.Document document) {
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

    public static boolean k4(TLRPC.Document document) {
        if (document != null && document.thumbs != null) {
            for (int i = 0; i < document.video_thumbs.size(); i++) {
                if ("f".equals(document.video_thumbs.get(i).type)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean k5(hgc hgcVar) {
        apc apcVar;
        if (hgcVar != null && (apcVar = hgcVar.results) != null && !apcVar.results.isEmpty()) {
            int size = hgcVar.results.results.size();
            for (int i = 0; i < size; i++) {
                if (hgcVar.results.results.get(i).chosen) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int[] l1(pmb pmbVar) {
        int[] u2 = u2(pmbVar.content);
        if (u2 != null) {
            return u2;
        }
        int[] u22 = u2(pmbVar.thumb);
        return u22 == null ? new int[]{0, 0} : u22;
    }

    public static q6c n1(fac facVar) {
        TLRPC.Document J0 = J0(facVar);
        if (J0 != null) {
            return o1(J0);
        }
        return null;
    }

    public static String n2(TLObject tLObject, ArrayList arrayList, int i) {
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
            if (tLObject instanceof s8d) {
                s8d s8dVar = (s8d) tLObject;
                str = s8dVar.deleted ? rf6.M0(2131748970, null) : uv2.m(0, s8dVar.first_name, s8dVar.last_name);
                K = iif.p(s8dVar);
                j = s8dVar.id;
            } else {
                iqb iqbVar = (iqb) tLObject;
                str = iqbVar.title;
                K = gd2.K(false, iqbVar);
                j = -iqbVar.id;
            }
            str2 = str;
            str3 = K;
            j2 = j;
        }
        if (i >= 0) {
            wec wecVar = new wec();
            wecVar.user_id = j2;
            wecVar.offset = i;
            wecVar.length = str2.length();
            arrayList.add(wecVar);
        }
        if (TextUtils.isEmpty(str3)) {
            return str2;
        }
        if (i >= 0) {
            wec wecVar2 = new wec();
            wecVar2.user_id = j2;
            wecVar2.offset = str2.length() + i + 2;
            wecVar2.length = str3.length() + 1;
            arrayList.add(wecVar2);
        }
        return String.format("%1$s (@%2$s)", str2, str3);
    }

    public static q6c o1(TLRPC.Document document) {
        if (document == null) {
            return null;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            jvb jvbVar = document.attributes.get(i);
            if ((jvbVar instanceof pvb) || (jvbVar instanceof lvb)) {
                q6c q6cVar = jvbVar.stickerset;
                if (q6cVar instanceof z6c) {
                    return null;
                }
                return q6cVar;
            }
        }
        return null;
    }

    public static String o2(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return rf6.M0(2131743074, null).toLowerCase();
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

    public static boolean o4(fac facVar) {
        if (facVar != null) {
            return ((facVar.flags & TLObject.FLAG_30) == 0 && facVar.quick_reply_shortcut == null) ? false : true;
        }
        return false;
    }

    public static boolean p(TLRPC.Document document) {
        return (W2(document, true) || c5(document)) && a3i.e(1);
    }

    public static void p6(int i, long j, kgc kgcVar, int i2, boolean z, int i3) {
        int i4 = 0;
        while (i4 < kgcVar.completions.size()) {
            if (kgcVar.completions.get(i4).id == i2) {
                kgcVar.completions.remove(i4);
                if (kgcVar.completions.isEmpty()) {
                    kgcVar.flags &= -2;
                }
                i4--;
            }
            i4++;
        }
        if (z) {
            n1d n1dVar = new n1d();
            n1dVar.id = i2;
            n1dVar.completed_by = gg7.w1(i).C1(j);
            n1dVar.date = i3;
            kgcVar.flags |= 1;
            kgcVar.completions.add(n1dVar);
        }
    }

    public static boolean q3(fac facVar) {
        if (facVar != null) {
            return t3(facVar.id) || facVar.ephemeralReceiverBotId != 0;
        }
        return false;
    }

    public static boolean r(int i, boolean z, fac facVar, iqb iqbVar) {
        jqb jqbVar;
        bnc bncVar;
        if (facVar == null) {
            return false;
        }
        if (gd2.V(iqbVar) && (facVar.action instanceof cbc)) {
            return false;
        }
        if (facVar.id >= 0) {
            if (iqbVar == null && (bncVar = facVar.peer_id) != null && bncVar.channel_id != 0) {
                iqbVar = gg7.w1(i).O0(Long.valueOf(facVar.peer_id.channel_id));
            }
            if (gd2.T(iqbVar)) {
                if (!z || iqbVar.megagroup) {
                    boolean z2 = facVar.out;
                    if (z2 && (facVar instanceof whc)) {
                        if (facVar.id == 1 || !gd2.y(13, iqbVar)) {
                            return false;
                        }
                    } else if (!z) {
                        if (facVar.id == 1) {
                            return false;
                        }
                        if (!iqbVar.creator && (((jqbVar = iqbVar.admin_rights) == null || (!jqbVar.delete_messages && (!z2 || (!iqbVar.megagroup && !jqbVar.post_messages)))) && (!iqbVar.megagroup || !z2))) {
                            return false;
                        }
                    }
                } else if (!iqbVar.creator) {
                    jqb jqbVar2 = iqbVar.admin_rights;
                    if (jqbVar2 == null) {
                        return false;
                    }
                    if (!jqbVar2.delete_messages && !facVar.out) {
                        return false;
                    }
                }
            } else if (!z && !facVar.out && gd2.T(iqbVar)) {
                return false;
            }
        }
        return true;
    }

    public static mfc r1(z77 z77Var) {
        fac facVar;
        if (z77Var == null || (facVar = z77Var.k) == null) {
            return null;
        }
        mfc mfcVar = z77Var.a1;
        return mfcVar != null ? mfcVar : s1(facVar);
    }

    public static int r2(TLRPC.TL_document tL_document) {
        if (tL_document != null) {
            int size = tL_document.attributes.size();
            for (int i = 0; i < size; i++) {
                jvb jvbVar = tL_document.attributes.get(i);
                if (jvbVar instanceof qvb) {
                    return jvbVar.w;
                }
            }
        }
        return 0;
    }

    public static boolean r5(fac facVar) {
        if (q3(facVar)) {
            return facVar.ephemeralReceiverBotId == -1 || facVar.ephemeralAnchorMsgId != 0;
        }
        return false;
    }

    public static mfc s1(fac facVar) {
        mfc mfcVar = facVar.media;
        return (mfcVar == null || (mfcVar instanceof egc) || mfcVar.extended_media.isEmpty() || !(facVar.media.extended_media.get(0) instanceof hfc)) ? facVar.media : ((hfc) facVar.media.extended_media.get(0)).media;
    }

    public static boolean s3(fac facVar) {
        return q3(facVar) && !r5(facVar);
    }

    public static void s6(ArrayList arrayList, List list) {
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

    public static double t2(ocd ocdVar) {
        if (ocdVar == null) {
            return 0.0d;
        }
        int size = ocdVar.attributes.size();
        for (int i = 0; i < size; i++) {
            jvb jvbVar = ocdVar.attributes.get(i);
            if (jvbVar instanceof qvb) {
                return jvbVar.duration;
            }
            if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                return jvbVar.duration;
            }
        }
        return 0.0d;
    }

    public static boolean t3(int i) {
        return (i & 1879048192) == 1610612736;
    }

    public static void t5(fac facVar, fac facVar2) {
        if (facVar == null || facVar2 == null) {
            return;
        }
        facVar2.via_bot_id = facVar.via_bot_id;
        facVar2.via_bot_name = facVar.via_bot_name;
        int i = facVar.flags & 2048;
        int i2 = facVar2.flags;
        if (i != 0) {
            facVar2.flags = i2 | 2048;
        } else {
            facVar2.flags = i2 & (-2049);
        }
    }

    public static void t6(hgc hgcVar, apc apcVar) {
        soc socVar;
        ArrayList<uoc> arrayList;
        ArrayList arrayList2;
        byte[] bArr;
        ArrayList<uoc> arrayList3;
        if (hgcVar == null || apcVar == null) {
            return;
        }
        int i = apcVar.flags & 2;
        boolean z = apcVar.min;
        if (i != 0) {
            if (!z || (arrayList3 = hgcVar.results.results) == null) {
                arrayList2 = null;
                bArr = null;
            } else {
                int size = arrayList3.size();
                arrayList2 = null;
                bArr = null;
                for (int i2 = 0; i2 < size; i2++) {
                    uoc uocVar = hgcVar.results.results.get(i2);
                    if (uocVar.chosen) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(uocVar.option);
                    }
                    if (uocVar.correct) {
                        bArr = uocVar.option;
                    }
                }
            }
            apc apcVar2 = hgcVar.results;
            ArrayList<uoc> arrayList4 = apcVar.results;
            apcVar2.results = arrayList4;
            if (arrayList2 != null || bArr != null) {
                int size2 = arrayList4.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    uoc uocVar2 = hgcVar.results.results.get(i3);
                    if (arrayList2 != null) {
                        int size3 = arrayList2.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size3) {
                                break;
                            }
                            if (Arrays.equals(uocVar2.option, (byte[]) arrayList2.get(i4))) {
                                uocVar2.chosen = true;
                                arrayList2.remove(i4);
                                break;
                            }
                            i4++;
                        }
                        if (arrayList2.isEmpty()) {
                            arrayList2 = null;
                        }
                    }
                    if (bArr != null && Arrays.equals(uocVar2.option, bArr)) {
                        uocVar2.correct = true;
                        bArr = null;
                    }
                    if (arrayList2 == null && bArr == null) {
                        break;
                    }
                }
            }
            hgcVar.results.flags |= 2;
        } else if (!z && (socVar = hgcVar.poll) != null && socVar.hide_results_until_close && ((arrayList = apcVar.results) == null || arrayList.isEmpty())) {
            hgcVar.results.results = new ArrayList<>();
            apc apcVar3 = hgcVar.results;
            apcVar3.flags = o3h.b(apcVar3.flags, 2, false);
        }
        if ((apcVar.flags & 4) != 0) {
            apc apcVar4 = hgcVar.results;
            apcVar4.total_voters = apcVar.total_voters;
            apcVar4.flags |= 4;
        }
        if ((apcVar.flags & 8) != 0) {
            apc apcVar5 = hgcVar.results;
            apcVar5.recent_voters = apcVar.recent_voters;
            apcVar5.flags |= 8;
        }
        if ((apcVar.flags & 16) != 0) {
            apc apcVar6 = hgcVar.results;
            apcVar6.solution = apcVar.solution;
            apcVar6.solution_entities = apcVar.solution_entities;
            apcVar6.flags |= 16;
        }
        if (apcVar.min) {
            return;
        }
        apc apcVar7 = hgcVar.results;
        apcVar7.has_unread_votes = apcVar.has_unread_votes;
        apcVar7.can_view_stats = apcVar.can_view_stats;
    }

    public static String u0(TLRPC.Document document, boolean z) {
        if (document == null || "audio/ogg".equals(document.mime_type)) {
            return null;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            jvb jvbVar = document.attributes.get(i);
            if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                if (jvbVar.voice) {
                    return null;
                }
                String str = jvbVar.performer;
                String str2 = jvbVar.title;
                if (!TextUtils.isEmpty(str)) {
                    for (int i2 = 0; i2 < 14; i2++) {
                        str = str.replace(y3[i2], " ");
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

    public static long u1(mfc mfcVar) {
        tcd tcdVar;
        TLRPC.Document document = (!(mfcVar instanceof ogc) || (tcdVar = mfcVar.webpage) == null) ? mfcVar instanceof wfc ? mfcVar.game.document : mfcVar != null ? mfcVar.document : null : tcdVar.document;
        if (document != null) {
            return document.size;
        }
        return 0L;
    }

    public static int[] u2(ocd ocdVar) {
        if (ocdVar == null) {
            return null;
        }
        int size = ocdVar.attributes.size();
        for (int i = 0; i < size; i++) {
            jvb jvbVar = ocdVar.attributes.get(i);
            if (jvbVar instanceof ovb) {
                return new int[]{jvbVar.w, jvbVar.h};
            }
            if (jvbVar instanceof qvb) {
                return new int[]{jvbVar.w, jvbVar.h};
            }
        }
        return null;
    }

    public static boolean v4(TLRPC.Document document) {
        if (document != null && "video/mp4".equals(document.mime_type)) {
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                jvb jvbVar = document.attributes.get(i3);
                if (jvbVar instanceof qvb) {
                    i = jvbVar.w;
                    i2 = jvbVar.h;
                    z = jvbVar.round_message;
                }
            }
            if (z && i <= 1280 && i2 <= 1280) {
                return true;
            }
        }
        return false;
    }

    public static StaticLayout v5(CharSequence charSequence, TextPaint textPaint, int i, float f, float f2, boolean z, Layout.Alignment alignment, boolean z2) {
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

    public static void v6(fac facVar, ygc ygcVar) {
        if (facVar == null || ygcVar == null) {
            return;
        }
        ygc ygcVar2 = facVar.reactions;
        if (ygcVar2 != null) {
            int size = ygcVar2.results.size();
            boolean z = false;
            for (int i = 0; i < size; i++) {
                rqc rqcVar = facVar.reactions.results.get(i);
                int size2 = ygcVar.results.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    rqc rqcVar2 = ygcVar.results.get(i2);
                    if (q99.g(rqcVar.reaction, rqcVar2.reaction)) {
                        if (!z && ygcVar.min && rqcVar.chosen) {
                            rqcVar2.chosen = true;
                            z = true;
                        }
                        rqcVar2.lastDrawnPosition = rqcVar.lastDrawnPosition;
                    }
                }
                if (rqcVar.chosen) {
                    z = true;
                }
            }
        }
        facVar.reactions = ygcVar;
        facVar.flags |= TLObject.FLAG_20;
    }

    public static long w0(fac facVar) {
        bnc bncVar = facVar.peer_id;
        if (bncVar != null) {
            return bncVar.channel_id;
        }
        return 0L;
    }

    public static CharSequence w2() {
        if (B3 == null) {
            B3 = new SpannableStringBuilder("g");
            fn2 fn2Var = new fn2(R.drawable.msg_folders_groups, 0);
            fn2Var.L = 0.7f;
            fn2Var.M = 0.7f;
            B3.setSpan(fn2Var, 0, 1, 33);
        }
        return B3;
    }

    public static boolean w4(fac facVar) {
        return (!(s1(facVar) instanceof ogc) || s1(facVar).webpage == null) ? s1(facVar) != null && v4(s1(facVar).document) : v4(s1(facVar).webpage.document);
    }

    public static StaticLayout w5(CharSequence charSequence, TextPaint textPaint, int i, float f, boolean z) {
        return v5(charSequence, textPaint, i, 1.0f, f, z, Layout.Alignment.ALIGN_NORMAL, false);
    }

    public static CharSequence x6() {
        CharSequence[] charSequenceArr = A3;
        if (charSequenceArr == null) {
            charSequenceArr = new CharSequence[2];
            A3 = charSequenceArr;
        }
        if (charSequenceArr[0] == null) {
            charSequenceArr[0] = new SpannableStringBuilder("u");
            fn2 fn2Var = new fn2(R.drawable.mini_reply_user, 0);
            fn2Var.K = 0.9f;
            float M = pm.M(1.0f);
            fn2Var.r = 0.0f;
            fn2Var.s = M;
            ((SpannableStringBuilder) A3[0]).setSpan(fn2Var, 0, 1, 33);
        }
        return A3[0];
    }

    public static boolean y(TLRPC.Document document) {
        String str;
        if (document != null && (str = document.mime_type) != null) {
            if (!(k3(document) && (str.equalsIgnoreCase("image/png") || str.equalsIgnoreCase("image/jpg") || str.equalsIgnoreCase("image/jpeg"))) && (Build.VERSION.SDK_INT < 26 || !str.equalsIgnoreCase("image/heic"))) {
                boolean z = n21.a;
            } else {
                for (int i = 0; i < document.attributes.size(); i++) {
                    jvb jvbVar = document.attributes.get(i);
                    if (jvbVar instanceof ovb) {
                        ovb ovbVar = (ovb) jvbVar;
                        return ovbVar.w < 6000 && ovbVar.h < 6000;
                    }
                }
            }
        }
        return false;
    }

    public static long z1(fac facVar) {
        bnc bncVar;
        if (facVar == null || (bncVar = facVar.saved_peer_id) == null) {
            return 0L;
        }
        long j = bncVar.chat_id;
        if (j == 0) {
            j = bncVar.channel_id;
            if (j == 0) {
                return bncVar.user_id;
            }
        }
        return -j;
    }

    public static boolean z3(fac facVar) {
        return ((facVar.flags & 4) == 0 || facVar.fwd_from == null) ? false : true;
    }

    public static boolean z4(fac facVar) {
        if (facVar instanceof TLRPC.TL_message_secret) {
            return ((s1(facVar) instanceof fgc) || w4(facVar) || Z4(facVar)) && s1(facVar).ttl_seconds != 0;
        }
        if (facVar instanceof thc) {
            return ((s1(facVar) instanceof fgc) || (s1(facVar) instanceof rfc)) && s1(facVar).ttl_seconds != 0;
        }
        return false;
    }

    public final int A0() {
        if (z2()) {
            return pm.M(52.0f);
        }
        return 0;
    }

    public final boolean A2() {
        mfc mfcVar = this.k.media;
        return (mfcVar == null || (mfcVar instanceof egc) || mfcVar.extended_media.isEmpty()) ? false : true;
    }

    public final boolean A4() {
        fac facVar = this.k;
        if (facVar.send_state == 2 && facVar.id < 0) {
            return true;
        }
        if (!this.r1 || facVar.id <= 0) {
            return false;
        }
        return facVar.date < ConnectionsManager.getInstance(this.K1).getCurrentTime() - (this.k.video_processing_pending ? ws7.W4 : 60);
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
    public boolean A5() {
        boolean z;
        jfc jfcVar;
        if (this.D != 27) {
            if (!this.k2 && !this.o2 && !this.m2 && this.n2 == null && this.q2 == 0) {
                if (E0(this.k) < 0) {
                    iqb O0 = gg7.w1(this.K1).O0(Long.valueOf(-E0(this.k)));
                    if (!q3(this.k) || !gd2.V(O0)) {
                        if (O0 != null) {
                        }
                        z = false;
                    }
                }
                if (E4() || (!D3() && !C3() && !z && this.T == 0 && ((jfcVar = this.k.fwd_from) == null || jfcVar.saved_from_peer == null))) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean B() {
        if (P2(true)) {
            return true;
        }
        TLRPC.Document I0 = I0();
        if (I0 != null && !(I0 instanceof TLRPC.TL_documentEncrypted)) {
            if (oia.w0) {
                return true;
            }
            for (int i = 0; i < I0.attributes.size(); i++) {
                jvb jvbVar = I0.attributes.get(i);
                if (jvbVar instanceof qvb) {
                    return jvbVar.supports_streaming;
                }
            }
            if (oia.x0 && "video/x-matroska".equals(I0.mime_type)) {
                return true;
            }
        }
        return false;
    }

    public final int B0() {
        if (oia.B0 && !c4() && d3()) {
            return pm.M(3.0f);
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
        s8d b2;
        iqb O0;
        iqb iqbVar;
        TLRPC.Document L0 = L0();
        if (L0 != null) {
            boolean z2 = false;
            for (int i = 0; i < L0.attributes.size(); i++) {
                jvb jvbVar = L0.attributes.get(i);
                if (!(jvbVar instanceof TLRPC.TL_documentAttributeAudio)) {
                    if (jvbVar instanceof qvb) {
                    }
                    if (z2) {
                        if (!z) {
                            return null;
                        }
                        if (!c4()) {
                            jfc jfcVar = this.k.fwd_from;
                            int i2 = this.K1;
                            if (jfcVar != null) {
                                bnc bncVar = jfcVar.from_id;
                                if ((bncVar instanceof wnc) && bncVar.user_id == zhf.h(i2).e()) {
                                }
                            }
                            fac facVar = this.k;
                            jfc jfcVar2 = facVar.fwd_from;
                            if (jfcVar2 != null) {
                                bnc bncVar2 = jfcVar2.from_id;
                                if (bncVar2 instanceof snc) {
                                    O0 = gg7.w1(i2).O0(Long.valueOf(this.k.fwd_from.from_id.channel_id));
                                } else if (bncVar2 instanceof unc) {
                                    O0 = gg7.w1(i2).O0(Long.valueOf(this.k.fwd_from.from_id.chat_id));
                                } else if (bncVar2 instanceof wnc) {
                                    b2 = gg7.w1(i2).b2(Long.valueOf(this.k.fwd_from.from_id.user_id));
                                    iqbVar = null;
                                    if (b2 == null) {
                                        return iif.r(b2);
                                    }
                                    if (iqbVar != null) {
                                        return iqbVar.title;
                                    }
                                } else {
                                    String str = jfcVar2.from_name;
                                    if (str != null) {
                                        return str;
                                    }
                                }
                                iqbVar = O0;
                                b2 = null;
                                if (b2 == null) {
                                }
                            }
                            bnc bncVar3 = facVar.from_id;
                            if (bncVar3 instanceof unc) {
                                O0 = gg7.w1(i2).O0(Long.valueOf(this.k.from_id.chat_id));
                            } else if (bncVar3 instanceof snc) {
                                O0 = gg7.w1(i2).O0(Long.valueOf(this.k.from_id.channel_id));
                            } else if (bncVar3 != null || facVar.peer_id.channel_id == 0) {
                                b2 = gg7.w1(i2).b2(Long.valueOf(this.k.from_id.user_id));
                                iqbVar = null;
                                if (b2 == null) {
                                }
                            } else {
                                O0 = gg7.w1(i2).O0(Long.valueOf(this.k.peer_id.channel_id));
                            }
                            iqbVar = O0;
                            b2 = null;
                            if (b2 == null) {
                            }
                        }
                        return rf6.M0(2131750383, null);
                    }
                } else if (!jvbVar.voice) {
                    String str2 = jvbVar.performer;
                    return (TextUtils.isEmpty(str2) && z) ? rf6.M0(2131753854, null) : str2;
                }
                z2 = true;
                if (z2) {
                }
            }
        }
        return rf6.M0(2131753854, null);
    }

    public final boolean B2() {
        mfc mfcVar = this.k.media;
        return (mfcVar == null || (mfcVar instanceof egc) || mfcVar.extended_media.isEmpty() || !(this.k.media.extended_media.get(0) instanceof ifc)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean B3() {
        iqb iqbVar;
        bnc bncVar;
        bnc bncVar2 = this.k.peer_id;
        iqb iqbVar2 = null;
        if (bncVar2 != null) {
            long j = bncVar2.channel_id;
            if (j != 0) {
                iqbVar = x0(null, null, j);
                if (!(this.k.peer_id instanceof snc) && gd2.V(iqbVar)) {
                    return true;
                }
                bncVar = this.k.from_id;
                if (bncVar != null) {
                    long j2 = bncVar.channel_id;
                    if (j2 != 0) {
                        iqbVar2 = x0(null, null, j2);
                    }
                }
                return (this.k.from_id instanceof snc) && gd2.V(iqbVar2);
            }
        }
        iqbVar = null;
        if (!(this.k.peer_id instanceof snc)) {
        }
        bncVar = this.k.from_id;
        if (bncVar != null) {
        }
        if (this.k.from_id instanceof snc) {
            return false;
        }
    }

    public final boolean B4() {
        fac facVar = this.k;
        return facVar.send_state == 1 && facVar.id < 0;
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
    
        if (D3() == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x005d, code lost:
    
        if (E0(r10.k) == 489000) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean B5() {
        fac facVar;
        boolean z;
        jfc jfcVar;
        if (!this.k2 && !this.o2 && !this.m2 && this.n2 == null && (((facVar = this.k) == null || facVar.guestchat_via_from == null) && this.q2 == 0)) {
            long E0 = E0(facVar);
            int i = this.K1;
            if (E0 < 0) {
                iqb O0 = gg7.w1(i).O0(Long.valueOf(-E0(this.k)));
                if (!q3(this.k) || !gd2.V(O0)) {
                    if (O0 != null) {
                    }
                    z = false;
                }
                return false;
            }
            if (!E4()) {
                if (E0(this.k) != zhf.h(i).n) {
                    bnc bncVar = this.k.peer_id;
                    iqb iqbVar = null;
                    if (bncVar != null) {
                        long j = bncVar.channel_id;
                        if (j != 0) {
                            iqbVar = x0(null, null, j);
                        }
                    }
                    if (gd2.T(iqbVar)) {
                    }
                    bnc bncVar2 = this.k.peer_id;
                    if (bncVar2 != null) {
                        if (bncVar2.chat_id == 0) {
                            if (bncVar2.channel_id != 0) {
                                if (iqbVar != null) {
                                }
                            }
                        }
                    }
                    if (C3() || z || this.T != 0 || ((jfcVar = this.k.fwd_from) != null && jfcVar.saved_from_peer != null)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean C() {
        if (this.k == null || this.R2 || this.M2 || !h5()) {
            return false;
        }
        fac facVar = this.k;
        return facVar.voiceTranscriptionFinal && !TextUtils.isEmpty(facVar.voiceTranscription);
    }

    public final boolean C2() {
        ArrayList arrayList = this.b2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public final boolean C3() {
        fac facVar = this.k;
        if (facVar == null) {
            return false;
        }
        bnc bncVar = facVar.peer_id;
        iqb iqbVar = null;
        if (bncVar != null) {
            long j = bncVar.channel_id;
            if (j != 0) {
                iqbVar = x0(null, null, j);
            }
        }
        return (this.k.from_id instanceof snc) && gd2.T(iqbVar) && iqbVar.megagroup;
    }

    public final boolean C4() {
        int i;
        iqb O0;
        Boolean bool = this.u2;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.k != null && (((i = this.D) == 1 || i == 3 || i == 9 || i == 8 || i == 5) && !this.B0 && !this.k2 && !c4())) {
            fac facVar = this.k;
            if (facVar.send_state == 0) {
                if (!facVar.restriction_reason.isEmpty()) {
                    for (int i2 = 0; i2 < this.k.restriction_reason.size(); i2++) {
                        rrc rrcVar = this.k.restriction_reason.get(i2);
                        if ("sensitive".equals(rrcVar.reason)) {
                            if (!"all".equals(rrcVar.platform)) {
                                if ("android".equals(rrcVar.platform) || "android-ios".equals(rrcVar.platform) || "ios-android".equals(rrcVar.platform)) {
                                    a.t();
                                    if (!n21.a()) {
                                    }
                                }
                                if ("android-all".equals(rrcVar.platform)) {
                                }
                            }
                            this.u2 = Boolean.TRUE;
                            return true;
                        }
                    }
                }
                if (E0(this.k) < 0 && (O0 = gg7.w1(this.K1).O0(Long.valueOf(-E0(this.k)))) != null && O0.restriction_reason != null) {
                    for (int i3 = 0; i3 < O0.restriction_reason.size(); i3++) {
                        rrc rrcVar2 = O0.restriction_reason.get(i3);
                        if ("sensitive".equals(rrcVar2.reason)) {
                            if (!"all".equals(rrcVar2.platform)) {
                                if ("android".equals(rrcVar2.platform) || "android-ios".equals(rrcVar2.platform) || "ios-android".equals(rrcVar2.platform)) {
                                    a.t();
                                    if (!n21.a()) {
                                    }
                                }
                                if ("android-all".equals(rrcVar2.platform)) {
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

    public final boolean C5() {
        if (this.k2) {
            return false;
        }
        if (B2()) {
            return true;
        }
        fac facVar = this.k;
        if (facVar instanceof TLRPC.TL_message_secret) {
            int max = Math.max(facVar.ttl, s1(facVar).ttl_seconds);
            if (max > 0) {
                return (((s1(this.k) instanceof fgc) || Z4(this.k) || H3(this.k)) && max <= 60) || u4();
            }
            return false;
        }
        if (!(facVar instanceof thc) || s1(facVar) == null || s1(this.k).ttl_seconds == 0) {
            return false;
        }
        return (s1(this.k) instanceof fgc) || (s1(this.k) instanceof rfc);
    }

    public final boolean D() {
        if (this.D != 17) {
            return false;
        }
        mfc s1 = s1(this.k);
        if (s1 instanceof hgc) {
            return E((hgc) s1);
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
                jvb jvbVar = L0.attributes.get(i);
                if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                    if (jvbVar.voice) {
                        if (z) {
                            return rf6.s(this.k.date, true);
                        }
                        return null;
                    }
                    String str = jvbVar.title;
                    if (str != null && str.length() != 0) {
                        return str;
                    }
                    String D = le4.D(L0);
                    return (TextUtils.isEmpty(D) && z) ? rf6.M0(2131753853, null) : D;
                }
                if ((jvbVar instanceof qvb) && jvbVar.round_message) {
                    boolean o4 = o4(this.k);
                    fac facVar = this.k;
                    if (!o4) {
                        return rf6.s(facVar.date, true);
                    }
                    StringBuilder sb = new StringBuilder("/");
                    String O1 = O1(facVar);
                    if (O1 == null) {
                        b69 c = c69.f(this.K1).c(N1(this.k));
                        O1 = c != null ? c.b : "";
                    }
                    sb.append(O1);
                    return rf6.a0(null, null, 2131752669, sb.toString());
                }
            }
            String D2 = le4.D(L0);
            if (!TextUtils.isEmpty(D2)) {
                return D2;
            }
        }
        return rf6.M0(2131753853, null);
    }

    public final boolean D2() {
        fac facVar;
        if (this.G0 || this.k2 || (facVar = this.k) == null) {
            return false;
        }
        if (!this.P2) {
            TLRPC.ReplyMarkup replyMarkup = facVar.reply_markup;
            if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                return true;
            }
        }
        return this.r2 != null;
    }

    public final boolean D3() {
        fac facVar = this.k;
        return (facVar.from_id instanceof wnc) && !facVar.post;
    }

    public final boolean D4() {
        fac facVar = this.k;
        return facVar.send_state == 0 || facVar.id > 0;
    }

    public boolean D5() {
        jfc jfcVar;
        if (this.D == 23 && !u3()) {
            return true;
        }
        if (E0(this.k) == 489000) {
            return false;
        }
        boolean z = this.o2;
        fac facVar = this.k;
        int i = this.K1;
        if (z) {
            if (facVar == null || facVar.fwd_from == null) {
                return false;
            }
            long e = zhf.h(i).e();
            long Y1 = Y1(e, this.k);
            long n = nth.n(this.k.fwd_from.saved_from_peer);
            if (n >= 0) {
                n = nth.n(this.k.fwd_from.from_id);
            }
            return n == 0 ? Y1 >= 0 && Y1 != 2666000 : (Y1 == n || n == e) ? false : true;
        }
        if (((facVar.flags & 4) == 0 && !(r1(this) instanceof egc)) || (jfcVar = this.k.fwd_from) == null || jfcVar.imported) {
            return false;
        }
        bnc bncVar = jfcVar.saved_from_peer;
        if (bncVar != null) {
            bnc bncVar2 = jfcVar.from_id;
            if ((bncVar2 instanceof snc) && bncVar.channel_id == bncVar2.channel_id) {
                return false;
            }
        }
        return zhf.h(i).e() != E0(this.k);
    }

    public final Long E1() {
        ygc ygcVar;
        ArrayList<dhc> arrayList;
        fac facVar = this.k;
        if (facVar == null || (ygcVar = facVar.reactions) == null || (arrayList = ygcVar.top_reactors) == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            dhc dhcVar = arrayList.get(i);
            i++;
            dhc dhcVar2 = dhcVar;
            if (dhcVar2 != null && dhcVar2.my) {
                if (dhcVar2.anonymous) {
                    return 2666000L;
                }
                bnc bncVar = dhcVar2.peer_id;
                if (bncVar != null) {
                    return Long.valueOf(nth.n(bncVar));
                }
            }
        }
        return null;
    }

    public final boolean E2() {
        mfc mfcVar;
        return (!this.k2 && (((mfcVar = this.k.media) != null && mfcVar.spoiler) || C5())) || L3();
    }

    public final boolean E3() {
        return H3(this.k);
    }

    public final boolean E4() {
        return this.R0 != null;
    }

    public boolean E5() {
        fac facVar;
        jfc jfcVar;
        if (this.k2 || this.Y2 || E0(this.k) == 489000) {
            return false;
        }
        boolean z = this.o2;
        int i = this.K1;
        if (z) {
            long j = zhf.h(i).n;
            long Y1 = Y1(j, this.k);
            if (Y1 == j || Y1 == 2666000 || (facVar = this.k) == null || (jfcVar = facVar.fwd_from) == null) {
                return false;
            }
            return (jfcVar.from_id == null && jfcVar.saved_from_id == null) ? false : true;
        }
        if (this.D == 27 || E4() || this.D2 || this.t1 || this.r1 || this.T != 0) {
            return false;
        }
        if (this.q2 == 2) {
            return true;
        }
        fac facVar2 = this.k;
        if (facVar2.noforwards) {
            return false;
        }
        if (facVar2.fwd_from != null && !c4()) {
            fac facVar3 = this.k;
            if (facVar3.fwd_from.saved_from_peer != null && E0(facVar3) == zhf.h(i).e()) {
                return true;
            }
        }
        int i2 = this.D;
        if (i2 == 13 || i2 == 15 || i2 == 19) {
            return false;
        }
        jfc jfcVar2 = this.k.fwd_from;
        if (jfcVar2 != null && (jfcVar2.from_id instanceof snc) && !c4()) {
            return true;
        }
        if (!D3()) {
            fac facVar4 = this.k;
            if (!(facVar4.from_id instanceof snc) && !facVar4.post) {
                return false;
            }
            if ((s1(facVar4) instanceof ogc) && !c4()) {
                return true;
            }
            if (N4()) {
                return false;
            }
            fac facVar5 = this.k;
            if (facVar5.peer_id.channel_id == 0) {
                return false;
            }
            if (facVar5.via_bot_id == 0 && facVar5.reply_to == null) {
                return true;
            }
            int i3 = this.D;
            return (i3 == 13 || i3 == 15) ? false : true;
        }
        s8d b2 = gg7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
        if (b2 != null && b2.bot && ("reviews_bot".equals(iif.p(b2)) || "ReviewInsightsBot".equals(iif.p(b2)))) {
            return true;
        }
        if ((s1(this.k) instanceof vfc) || s1(this.k) == null) {
            return false;
        }
        if ((s1(this.k) instanceof ogc) && !(s1(this.k).webpage instanceof edd)) {
            return false;
        }
        if (b2 != null && b2.bot && !A2()) {
            return true;
        }
        if (b4()) {
            return false;
        }
        if (s1(this.k) instanceof wfc) {
            return true;
        }
        if (((s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) && !A2()) || (s1(this.k) instanceof ogc)) {
            return true;
        }
        bnc bncVar = this.k.peer_id;
        iqb iqbVar = null;
        if (bncVar != null) {
            long j2 = bncVar.channel_id;
            if (j2 != 0) {
                iqbVar = x0(null, null, j2);
            }
        }
        return gd2.T(iqbVar) && iqbVar.megagroup && gd2.t0(iqbVar) && !(s1(this.k) instanceof nfc) && !(s1(this.k) instanceof xfc);
    }

    public final boolean F() {
        if (this.k.action == null) {
            if (I2()) {
                return true;
            }
            z77 z77Var = this.C;
            if (z77Var != null && z77Var.k.replies != null) {
                return true;
            }
            ihc ihcVar = this.k.reply_to;
            if ((ihcVar != null ? ihcVar.reply_to_top_id : 0) != 0) {
                return true;
            }
        }
        return false;
    }

    public final String F0() {
        if (!h3()) {
            return null;
        }
        pfc pfcVar = (pfc) s1(this.k);
        return TextUtils.isEmpty(pfcVar.emoticon) ? "🎲" : pfcVar.emoticon.replace("️", "");
    }

    public final int F1() {
        int i;
        int M;
        int i2;
        if (this.t1 && (i2 = this.e2) > 0) {
            return i2;
        }
        if (!pm.S1()) {
            Point point = pm.q;
            i = point.x;
            if (i <= point.y) {
                return i;
            }
            M = pm.M(50.0f);
        } else {
            if (this.D != 36) {
                return pm.S0();
            }
            Point point2 = pm.q;
            i = point2.x;
            if (pm.E) {
                return i;
            }
            if (pm.R1() && i <= point2.y) {
                return i;
            }
            M = pm.o1(i, 0, 0);
        }
        return i - M;
    }

    public final boolean F2() {
        fac facVar = this.k;
        if (facVar != null && facVar.entities != null) {
            for (int i = 0; i < this.k.entities.size(); i++) {
                if (!(this.k.entities.get(i) instanceof nec)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean F4() {
        fac facVar = this.k;
        if (facVar == null) {
            return false;
        }
        gac gacVar = facVar.action;
        return (gacVar instanceof hdc) || (gacVar instanceof ldc);
    }

    public final boolean F5() {
        long E0 = E0(this.k);
        int i = this.K1;
        return (!gd2.o0(i, E0) || d1() == zhf.h(i).e() || c4()) ? false : true;
    }

    public final int G0() {
        if (s1(this.k) instanceof pfc) {
            return ((pfc) s1(this.k)).value;
        }
        return -1;
    }

    public final boolean G2(p99 p99Var) {
        if (H2() && p99Var != null) {
            for (int i = 0; i < this.k.reactions.results.size(); i++) {
                if (p99Var.f(this.k.reactions.results.get(i).reaction)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean G4() {
        int i = this.D;
        if (i != 1000) {
            return i == 13;
        }
        TLRPC.Document L0 = L0();
        return H4(L0) || b5(L0);
    }

    public final void H() {
        pn[] pnVarArr;
        int i;
        this.n = null;
        this.o = null;
        if (this.P1 == 1 && !(s1(this.k) instanceof ogc) && !(s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) && ((s1(this.k) instanceof vfc) || s1(this.k) == null)) {
            fac facVar = this.k;
            if (facVar.grouped_id == 0) {
                boolean isEmpty = facVar.entities.isEmpty();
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
                    if (TextUtils.isEmpty(this.u) || pz3.k.contains(charSequence.toString())) {
                        this.n = cw6.e0(i2).W(charSequence);
                    }
                } else if (this.k.entities.size() == 1 && (this.k.entities.get(0) instanceof nec)) {
                    try {
                        Long valueOf = Long.valueOf(((nec) this.k.entities.get(0)).document_id);
                        this.o = valueOf;
                        TLRPC.Document e = en.e(i2, valueOf.longValue());
                        this.n = e;
                        if (e == null) {
                            CharSequence charSequence3 = this.v;
                            if ((charSequence3 instanceof Spanned) && (pnVarArr = (pn[]) ((Spanned) charSequence3).getSpans(0, charSequence3.length(), pn.class)) != null && pnVarArr.length == 1) {
                                this.n = pnVarArr[0].document;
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
        if (G4()) {
            this.D = 13;
        } else if (V2()) {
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
    public trc H0() {
        n9g n9gVar;
        long j;
        trc trcVar;
        fac facVar = this.k;
        if (facVar == null) {
            return null;
        }
        if (this.M2 && (trcVar = facVar.translatedRichMessage) != null) {
            return trcVar;
        }
        if (facVar.rich_message != null || !(s1(facVar) instanceof qgc)) {
            return this.k.rich_message;
        }
        trc trcVar2 = this.A2;
        if (trcVar2 != null) {
            return trcVar2;
        }
        qgc qgcVar = (qgc) s1(this.k);
        ConcurrentHashMap concurrentHashMap = q9g.a;
        String str = "tg-widget:" + this.K1 + "/" + E0(this.k) + "/" + this.k.id + "/" + Arrays.hashCode(qgcVar.payload);
        ConcurrentHashMap concurrentHashMap2 = q9g.a;
        n9g n9gVar2 = (n9g) concurrentHashMap2.get(str);
        if (n9gVar2 == null) {
            int i = this.K1;
            long E0 = E0(this.k);
            fac facVar2 = this.k;
            int i2 = facVar2.id;
            long j2 = facVar2.via_bot_id;
            if (j2 == 0) {
                jfc jfcVar = facVar2.fwd_from;
                if (jfcVar != null) {
                    bnc bncVar = jfcVar.from_id;
                    if (bncVar instanceof wnc) {
                        j2 = bncVar.user_id;
                    }
                    j = 0;
                } else {
                    j2 = d1();
                }
                n9gVar = new n9g(str, i, E0, i2, j, qgcVar, false);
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
                if (((n9g) concurrentHashMap2.putIfAbsent(str, n9gVar)) == null) {
                    wi7 c0 = wi7.c0(n9gVar.b);
                    c0.a.b(new d5g(c0, n9gVar, (byte) 15));
                }
            }
            j = j2;
            n9gVar = new n9g(str, i, E0, i2, j, qgcVar, false);
            if (!z.a()) {
            }
            if (((n9g) concurrentHashMap2.putIfAbsent(str, n9gVar)) == null) {
            }
        } else if (n9gVar2.t != qgcVar) {
            pm.h3(new d5g(n9gVar2, qgcVar, (byte) 14));
        }
        trc n = q9g.n(str);
        this.A2 = n;
        return n;
    }

    public final boolean H2() {
        ygc ygcVar = this.k.reactions;
        return (ygcVar == null || ygcVar.results.isEmpty()) ? false : true;
    }

    public final ha7 H5() {
        fac facVar;
        z77 z77Var = this.C;
        if (z77Var != null && (facVar = z77Var.k) != null) {
            b1d b1dVar = facVar.suggested_post;
            if (b1dVar != null) {
                return ha7.b(b1dVar);
            }
            gac gacVar = facVar.action;
            if (gacVar instanceof udc) {
                return new ha7(wk.m(((udc) gacVar).price), r3.schedule_date);
            }
        }
        return null;
    }

    public final void I(int[] iArr) {
        TextPaint textPaint;
        Integer valueOf = iArr == null ? null : Integer.valueOf(iArr[0]);
        if (valueOf == null || valueOf.intValue() < 1 || this.k == null || F2()) {
            CharSequence charSequence = this.v;
            pn[] pnVarArr = (pn[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), pn.class);
            if (pnVarArr == null || pnVarArr.length <= 0) {
                this.R1 = 0;
                return;
            }
            this.R1 = pnVarArr.length;
            for (int i = 0; i < pnVarArr.length; i++) {
                pnVarArr[i].replaceFontMetrics(ave.i2.getFontMetricsInt(), (int) (ave.i2.getTextSize() + pm.M(4.0f)), -1);
                pnVarArr[i].full = false;
            }
            return;
        }
        CharSequence charSequence2 = this.v;
        tx3[] tx3VarArr = (tx3[]) ((Spannable) charSequence2).getSpans(0, charSequence2.length(), tx3.class);
        CharSequence charSequence3 = this.v;
        pn[] pnVarArr2 = (pn[]) ((Spannable) charSequence3).getSpans(0, charSequence3.length(), pn.class);
        this.P1 = Math.max(valueOf.intValue(), (tx3VarArr == null ? 0 : tx3VarArr.length) + (pnVarArr2 == null ? 0 : pnVarArr2.length));
        this.R1 = pnVarArr2 == null ? 0 : pnVarArr2.length;
        this.Q1 = 0;
        if (pnVarArr2 != null) {
            for (pn pnVar : pnVarArr2) {
                if (!pnVar.standard) {
                    this.Q1++;
                }
            }
        }
        int i2 = this.P1;
        boolean z = (i2 - (tx3VarArr == null ? 0 : tx3VarArr.length)) - (pnVarArr2 == null ? 0 : pnVarArr2.length) > 0;
        this.O1 = z;
        if (i2 == 0 || z) {
            if (pnVarArr2 == null || pnVarArr2.length <= 0) {
                return;
            }
            for (int i3 = 0; i3 < pnVarArr2.length; i3++) {
                pnVarArr2[i3].replaceFontMetrics(ave.i2.getFontMetricsInt(), (int) (ave.i2.getTextSize() + pm.M(4.0f)), -1);
                pnVarArr2[i3].full = false;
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
                TextPaint[] textPaintArr = ave.s2;
                textPaint = z2 ? textPaintArr[0] : textPaintArr[2];
                i5 = 1;
                break;
            case 3:
                TextPaint[] textPaintArr2 = ave.s2;
                textPaint = z2 ? textPaintArr2[1] : textPaintArr2[3];
                i5 = 1;
                break;
            case 4:
                TextPaint[] textPaintArr3 = ave.s2;
                textPaint = z2 ? textPaintArr3[2] : textPaintArr3[4];
                i5 = 1;
                break;
            case 5:
                TextPaint[] textPaintArr4 = ave.s2;
                if (z2) {
                    textPaint = textPaintArr4[3];
                    break;
                } else {
                    textPaint = textPaintArr4[5];
                    break;
                }
            case 6:
                TextPaint[] textPaintArr5 = ave.s2;
                if (z2) {
                    textPaint = textPaintArr5[4];
                    break;
                } else {
                    textPaint = textPaintArr5[5];
                    break;
                }
            default:
                int i6 = this.P1 > 9 ? 0 : -1;
                textPaint = ave.s2[5];
                i5 = i6;
                break;
        }
        int textSize = (int) (textPaint.getTextSize() + pm.M(4.0f));
        if (tx3VarArr != null && tx3VarArr.length > 0) {
            for (tx3 tx3Var : tx3VarArr) {
                tx3Var.a = textPaint.getFontMetricsInt();
                tx3Var.c = textSize;
            }
        }
        if (pnVarArr2 == null || pnVarArr2.length <= 0) {
            return;
        }
        for (int i7 = 0; i7 < pnVarArr2.length; i7++) {
            pnVarArr2[i7].replaceFontMetrics(textPaint.getFontMetricsInt(), textSize, i5);
            pnVarArr2[i7].full = true;
        }
    }

    public final TLRPC.Document I0() {
        aof aofVar;
        TLRPC.Document document = this.n;
        return document != null ? document : (!P2(true) || (aofVar = this.p3) == null) ? J0(this.k) : aofVar.g;
    }

    public final long I1() {
        if (this.D != 17) {
            return 0L;
        }
        mfc s1 = s1(this.k);
        if (s1 instanceof hgc) {
            return ((hgc) s1).poll.id;
        }
        return 0L;
    }

    public final boolean I2() {
        fhc fhcVar = this.k.replies;
        return fhcVar != null && fhcVar.replies > 0;
    }

    public final boolean I3() {
        return this.D == 26;
    }

    public final boolean J() {
        CharSequence charSequence;
        int i = this.D;
        if ((i == 0 || i == 19 || i == 36) && this.k.peer_id != null && (charSequence = this.v) != null && (charSequence.length() != 0 || this.Z1)) {
            if (this.S1) {
                int F1 = (!pm.S1() || this.T == 0) ? F1() : pm.M(530.0f);
                TextPaint textPaint = ave.i2;
                float textSize = textPaint != null ? textPaint.getTextSize() : 0.0f;
                if (Math.abs(this.T1 - F1) > (this.D == 36 ? 0 : pm.M(52.0f)) || this.U1 != pm.p || this.X1 != textSize || this.V1 != oia.B0 || this.W1 != A0()) {
                    this.S1 = false;
                }
            }
            if (!this.S1) {
                this.S1 = true;
                s8d b2 = D3() ? gg7.w1(this.K1).b2(Long.valueOf(this.k.from_id.user_id)) : null;
                TextPaint textPaint2 = s1(this.k) instanceof wfc ? ave.r2 : ave.i2;
                int[] iArr = i() ? new int[1] : null;
                CharSequence m = wx3.m(this.v, textPaint2.getFontMetricsInt(), false, iArr, 0);
                this.v = m;
                Spannable P5 = P5(m, textPaint2.getFontMetricsInt());
                this.v = P5;
                if (iArr != null && iArr[0] > 1) {
                    S5(P5, iArr);
                }
                I(iArr);
                H();
                b6();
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

    public final boolean J2() {
        mfc mfcVar = this.k.media;
        return (mfcVar == null || (mfcVar instanceof egc) || mfcVar.extended_media.isEmpty() || !(this.k.media.extended_media.get(0) instanceof hfc)) ? false : true;
    }

    public final boolean J3() {
        return I3() || K3();
    }

    public final void K() {
        L(true);
    }

    public final boolean K3() {
        return this.D == 28;
    }

    public final boolean K4() {
        return this.l != null;
    }

    public final void L(boolean z) {
        int i;
        aof aofVar;
        File P;
        this.y0 = false;
        this.z0 = false;
        int i2 = this.D;
        int i3 = this.K1;
        if (i2 == 20) {
            ifc ifcVar = (ifc) this.k.media.extended_media.get(0);
            if (ifcVar.thumb != null) {
                le4.I(i3);
                File M = le4.M(ifcVar.thumb, null, z, true);
                if (!this.z0) {
                    this.z0 = ye4.e(M) || (ifcVar.thumb instanceof TLRPC.TL_photoStrippedSize);
                }
            }
        } else if (i2 == 1 && le4.y(this.p0, pm.b1(true), false, null, false) != null) {
            le4.I(i3);
            File P2 = le4.P(this.k, false, z);
            if (C5()) {
                this.z0 = ye4.e(new File(P2.getAbsolutePath() + ".enc"));
            }
            if (!this.z0) {
                this.z0 = ye4.e(P2);
            }
        }
        if ((!this.z0 && this.D == 8) || (i = this.D) == 3 || i == 9 || i == 2 || i == 14 || i == 5) {
            String str = this.k.attachPath;
            if (str != null && str.length() > 0) {
                this.y0 = ye4.e(new File(this.k.attachPath));
            }
            if (!this.y0) {
                if (this.D == 3 && C5() && R3() && L0() != null) {
                    le4.I(i3);
                    P = le4.M(L0(), null, true, z);
                } else {
                    le4.I(i3);
                    P = le4.P(this.k, false, z);
                }
                if ((this.D == 3 && C5()) || g5() || t4()) {
                    this.z0 = ye4.e(new File(P.getAbsolutePath() + ".enc"));
                }
                if (!this.z0) {
                    this.z0 = ye4.e(P);
                }
            }
        }
        if (!this.z0) {
            TLRPC.Document L0 = L0();
            if (L0 == null) {
                int i4 = this.D;
                if (i4 == 0) {
                    TLRPC.PhotoSize y = le4.y(this.p0, pm.b1(false), false, null, false);
                    if (y == null) {
                        return;
                    }
                    le4.I(i3);
                    this.z0 = ye4.e(le4.M(y, null, true, z));
                } else if (i4 == 11) {
                    TLRPC.Photo photo = this.k.action.photo;
                    if (photo == null || photo.video_sizes.isEmpty()) {
                        return;
                    }
                    le4.I(i3);
                    this.z0 = ye4.e(le4.M(photo.video_sizes.get(0), null, true, z));
                }
            } else if ((s1(this.k) instanceof ogc) && s1(this.k).webpage != null && "telegram_background".equals(s1(this.k).webpage.type)) {
                le4.I(i3);
                this.z0 = ye4.e(le4.M(L0, null, true, z));
            } else {
                le4.I(i3);
                this.z0 = ye4.e(le4.M(L0, null, false, z));
            }
        }
        u6(z);
        if (this.z0 || !Boolean.TRUE.equals(this.m3) || (aofVar = this.p3) == null) {
            return;
        }
        this.z0 = aofVar.b();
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
        return !(arrayList == null || arrayList.isEmpty()) || (i = this.D) == 3 || i == 1 || W3() || i3();
    }

    public final boolean L3() {
        return C4() && !gg7.w1(this.K1).l5();
    }

    public final boolean L4() {
        fac facVar = this.k;
        return facVar != null && (facVar.media instanceof jgc);
    }

    public final String M0() {
        return le4.D(L0());
    }

    public final boolean M2() {
        int i;
        if (h1() == 0) {
            return false;
        }
        ArrayList arrayList = this.p0;
        return !(arrayList == null || arrayList.isEmpty()) || (i = this.D) == 3 || i == 1 || i == 14 || i == 9;
    }

    public final boolean M3() {
        jfc jfcVar = this.k.fwd_from;
        return jfcVar != null && jfcVar.imported;
    }

    public final boolean M4() {
        return this.D == 24 && !u3();
    }

    public final boolean M5() {
        if (!g5() && I0() != null && pq9.i.contains(I0().mime_type) && I0().size < (gg7.w1(this.K1).r4.j1.f() << 1)) {
            for (int i = 0; i < I0().attributes.size(); i++) {
                jvb jvbVar = I0().attributes.get(i);
                if ((jvbVar instanceof TLRPC.TL_documentAttributeAudio) && jvbVar.duration < 5.0d) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean N2() {
        z77 z77Var;
        ihc ihcVar;
        fac facVar = this.k;
        if ((facVar == null || (ihcVar = facVar.reply_to) == null || !ihcVar.forum_topic || ihcVar.reply_to_msg_id != ihcVar.reply_to_top_id) && (z77Var = this.C) != null) {
            fac facVar2 = z77Var.k;
            if (!(facVar2 instanceof uhc)) {
                gac gacVar = facVar2.action;
                if (!(gacVar instanceof bcc) && !(gacVar instanceof zdc)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean N3() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaInvoice;
    }

    public final boolean N4() {
        if (this.g) {
            return true;
        }
        Boolean bool = this.h;
        if (bool != null) {
            return bool.booleanValue();
        }
        bnc bncVar = this.k.peer_id;
        if (bncVar != null) {
            long j = bncVar.channel_id;
            if (j != 0) {
                iqb x0 = x0(null, null, j);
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

    public final void O(z77 z77Var) {
        ArrayList arrayList;
        mfc mfcVar;
        ArrayList<rqc> arrayList2;
        ygc ygcVar;
        this.m1 = z77Var.m1;
        fac facVar = this.k;
        facVar.premiumEffectWasPlayed = z77Var.k.premiumEffectWasPlayed;
        this.R = z77Var.R;
        this.Y1 = z77Var.Y1;
        ygc ygcVar2 = facVar.reactions;
        int i = 0;
        if (ygcVar2 != null && (arrayList2 = ygcVar2.results) != null && !arrayList2.isEmpty() && (ygcVar = z77Var.k.reactions) != null && ygcVar.results != null) {
            for (int i2 = 0; i2 < this.k.reactions.results.size(); i2++) {
                rqc rqcVar = this.k.reactions.results.get(i2);
                for (int i3 = 0; i3 < z77Var.k.reactions.results.size(); i3++) {
                    rqc rqcVar2 = z77Var.k.reactions.results.get(i3);
                    if (q99.g(rqcVar.reaction, rqcVar2.reaction)) {
                        rqcVar.lastDrawnPosition = rqcVar2.lastDrawnPosition;
                    }
                }
            }
        }
        boolean z = z77Var.N0;
        this.N0 = z;
        fac facVar2 = this.k;
        fac facVar3 = z77Var.k;
        facVar2.replyStory = facVar3.replyStory;
        mfc mfcVar2 = facVar2.media;
        if (mfcVar2 != null && (mfcVar = facVar3.media) != null) {
            mfcVar2.storyItem = mfcVar.storyItem;
        }
        if (!z || (arrayList = this.C2) == null) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((w77) obj).y.clear();
        }
    }

    public final boolean O2() {
        return P2(true);
    }

    public final boolean O3() {
        tcd tcdVar = (this.G0 || this.P2 || !(s1(this.k) instanceof ogc) || !(s1(this.k).webpage instanceof edd)) ? null : s1(this.k).webpage;
        String str = tcdVar != null ? tcdVar.type : null;
        if (tcdVar != null && TextUtils.isEmpty(tcdVar.description) && TextUtils.isEmpty(tcdVar.title)) {
            return false;
        }
        return "app".equals(str) || "profile".equals(str) || "article".equals(str) || "telegram_bot".equals(str) || "telegram_botinvite".equals(str) || "telegram_user".equals(str) || "telegram_channel".equals(str) || "telegram_megagroup".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str);
    }

    public final void P(int i, snb snbVar, ArrayList arrayList, HashMap hashMap, boolean z) {
        String str = this.W;
        if (((ArrayList) hashMap.get(str)) == null) {
            hashMap.put(str, new ArrayList());
            thc thcVar = new thc();
            thcVar.message = rf6.u(snbVar.date, false);
            thcVar.id = 0;
            thcVar.date = snbVar.date;
            z77 z77Var = new z77(i, thcVar, false, false);
            z77Var.D = 10;
            z77Var.U = na2.b;
            z77Var.l0 = true;
            if (z) {
                arrayList.add(0, z77Var);
            } else {
                arrayList.add(z77Var);
            }
        }
    }

    public final double P0() {
        e0d e0dVar;
        mfc mfcVar;
        double d = this.k0;
        if (d > 0.0d) {
            return d;
        }
        TLRPC.Document L0 = L0();
        if (L0 == null && this.D == 23 && (e0dVar = s1(this.k).storyItem) != null && (mfcVar = e0dVar.media) != null) {
            L0 = mfcVar.document;
        }
        if (L0 == null) {
            return 0.0d;
        }
        int i = this.j0;
        if (i > 0) {
            return i;
        }
        for (int i2 = 0; i2 < L0.attributes.size(); i2++) {
            jvb jvbVar = L0.attributes.get(i2);
            if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                double d2 = jvbVar.duration;
                this.k0 = d2;
                return d2;
            }
            if (jvbVar instanceof qvb) {
                double d3 = jvbVar.duration;
                this.k0 = d3;
                return d3;
            }
        }
        return this.j0;
    }

    public final rgc P1() {
        ArrayList<rgc> arrayList;
        ygc ygcVar = this.k.reactions;
        if (ygcVar == null || (arrayList = ygcVar.recent_reactions) == null || arrayList.isEmpty()) {
            return null;
        }
        return this.k.reactions.recent_reactions.get(0);
    }

    public final boolean P2(boolean z) {
        mfc mfcVar;
        ArrayList X;
        if (this.m3 == null) {
            try {
                fac facVar = this.k;
                if (facVar == null || (mfcVar = facVar.media) == null || mfcVar.document == null || mfcVar.alt_documents.isEmpty()) {
                    this.m3 = Boolean.FALSE;
                    return false;
                }
                int i = this.K1;
                fac facVar2 = this.k;
                mfc mfcVar2 = facVar2 != null ? facVar2.media : null;
                if (mfcVar2 instanceof rfc) {
                    X = bof.X(i, mfcVar2.document, mfcVar2.alt_documents, 0, z);
                } else {
                    int i2 = bof.s0;
                    X = new ArrayList();
                }
                this.n3 = X;
                this.m3 = Boolean.valueOf(X.size() > 1);
                this.p3 = bof.a0(this.n3);
                this.q3 = bof.b0(this.n3);
                this.r3 = bof.O(this.n3);
            } catch (Exception e) {
                qe4.g(e, true);
                this.m3 = Boolean.FALSE;
            }
        }
        return this.m3.booleanValue();
    }

    public final boolean P3(long j) {
        fhc fhcVar = this.k.replies;
        if (fhcVar != null) {
            return j == 0 || fhcVar.channel_id == j;
        }
        return false;
    }

    public final Spannable P5(CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt) {
        return Q5(charSequence, S0(), fontMetricsInt, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006c, code lost:
    
        if (Y4(r6.document) != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0078, code lost:
    
        if ((((ifc) r6).flags & 4) != 0) goto L42;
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
        fac facVar;
        String str2;
        String str3;
        int i;
        String str4;
        String str5;
        int parseInt;
        mfc f;
        bmf bmfVar = this.r0;
        boolean z4 = bmfVar != null && bmfVar.P;
        fac facVar2 = this.k;
        if (facVar2.message == null) {
            return;
        }
        if ((facVar2.id >= 0 && !m3()) || this.k.params == null) {
            return;
        }
        mfc r1 = r1(this);
        if (!z && !Z4(this.k) && !Z3() && !u4() && !a5()) {
            if ((r1 instanceof egc) && r1.extended_media.size() == 1) {
                gfc gfcVar = r1.extended_media.get(0);
                if (gfcVar instanceof hfc) {
                    mfc mfcVar = ((hfc) gfcVar).media;
                    if (mfcVar instanceof rfc) {
                    }
                } else if (gfcVar instanceof ifc) {
                }
                if (!z2 && (r1 instanceof hgc)) {
                    str5 = this.k.params.get("pollMediaIndex");
                    if (str5 != null) {
                        try {
                            parseInt = Integer.parseInt(str5);
                        } catch (Throwable unused) {
                        }
                        f = sm8.f((hgc) r1, parseInt);
                        if (f != null && Y4(f.document)) {
                            z2 = true;
                        }
                    }
                    parseInt = -1;
                    f = sm8.f((hgc) r1, parseInt);
                    if (f != null) {
                        z2 = true;
                    }
                }
                str = this.k.params.get("ve");
                if (str != null && z2) {
                    bmf bmfVar2 = new bmf();
                    this.r0 = bmfVar2;
                    if (str.length() >= 6) {
                        try {
                            String[] split = str.split("_");
                            if (split.length >= 12) {
                                bmfVar2.a = Long.parseLong(split[1]);
                                bmfVar2.b = Long.parseLong(split[2]);
                                bmfVar2.g = Integer.parseInt(split[3]);
                                bmfVar2.h = Integer.parseInt(split[4]);
                                bmfVar2.i = Integer.parseInt(split[5]);
                                bmfVar2.m = Integer.parseInt(split[6]);
                                bmfVar2.k = Integer.parseInt(split[7]);
                                bmfVar2.l = Integer.parseInt(split[8]);
                                bmfVar2.w = Long.parseLong(split[9]);
                                bmfVar2.n = Integer.parseInt(split[10]);
                                bmfVar2.p = Long.parseLong(split[11]);
                                bmfVar2.u = bmfVar2.m == -1;
                                if (split[12].startsWith("-")) {
                                    String substring = split[12].substring(1);
                                    if (substring.length() > 0) {
                                        SerializedData serializedData = new SerializedData(Utilities.w(substring));
                                        int readInt32 = serializedData.readInt32(false);
                                        if (readInt32 >= 3) {
                                            str3 = "_";
                                            bmfVar2.c = serializedData.readInt64(false);
                                            bmfVar2.j = serializedData.readInt32(false);
                                        } else {
                                            str3 = "_";
                                        }
                                        if (serializedData.readByte(false) != 0) {
                                            fs6 fs6Var = new fs6();
                                            bmfVar2.B = fs6Var;
                                            fs6Var.a = serializedData.readFloat(false);
                                            if (readInt32 >= 5) {
                                                bmfVar2.B.b = serializedData.readFloat(false);
                                            }
                                            bmfVar2.B.c = serializedData.readFloat(false);
                                            bmfVar2.B.d = serializedData.readFloat(false);
                                            bmfVar2.B.e = serializedData.readFloat(false);
                                            bmfVar2.B.f = serializedData.readFloat(false);
                                            bmfVar2.B.g = serializedData.readFloat(false);
                                            bmfVar2.B.h = serializedData.readInt32(false);
                                            bmfVar2.B.i = serializedData.readInt32(false);
                                            bmfVar2.B.j = serializedData.readFloat(false);
                                            bmfVar2.B.k = serializedData.readFloat(false);
                                            bmfVar2.B.l = serializedData.readFloat(false);
                                            bmfVar2.B.m = serializedData.readFloat(false);
                                            bmfVar2.B.n = serializedData.readInt32(false);
                                            bmfVar2.B.o = serializedData.readFloat(false);
                                            bmfVar2.B.q = serializedData.readFloat(false);
                                            bmfVar2.B.r = new PointF(serializedData.readFloat(false), serializedData.readFloat(false));
                                            bmfVar2.B.s = serializedData.readFloat(false);
                                            bmfVar2.B.t = serializedData.readFloat(false);
                                            int i2 = 0;
                                            while (i2 < 4) {
                                                fs6 fs6Var2 = bmfVar2.B;
                                                de8 de8Var = i2 == 0 ? (de8) fs6Var2.p.b : i2 == 1 ? (de8) fs6Var2.p.c : i2 == 2 ? (de8) fs6Var2.p.d : (de8) fs6Var2.p.e;
                                                de8Var.a = serializedData.readFloat(false);
                                                de8Var.b = serializedData.readFloat(false);
                                                de8Var.c = serializedData.readFloat(false);
                                                de8Var.d = serializedData.readFloat(false);
                                                de8Var.e = serializedData.readFloat(false);
                                                i2++;
                                            }
                                        }
                                        if (serializedData.readByte(false) != 0) {
                                            bmfVar2.C = new String(serializedData.readByteArray(false));
                                        }
                                        if (serializedData.readByte(false) != 0) {
                                            int readInt322 = serializedData.readInt32(false);
                                            bmfVar2.H = new ArrayList(readInt322);
                                            for (int i3 = 0; i3 < readInt322; i3++) {
                                                bmfVar2.H.add(new zlf(serializedData, false, false));
                                            }
                                            bmfVar2.J = serializedData.readByte(false) == 1;
                                        }
                                        if (readInt32 >= 2 && serializedData.readByte(false) != 0) {
                                            wr6 wr6Var = new wr6();
                                            bmfVar2.I = wr6Var;
                                            wr6Var.a = serializedData.readFloat(false);
                                            bmfVar2.I.b = serializedData.readFloat(false);
                                            bmfVar2.I.e = serializedData.readFloat(false);
                                            bmfVar2.I.f = serializedData.readFloat(false);
                                            bmfVar2.I.c = serializedData.readFloat(false);
                                            bmfVar2.I.d = serializedData.readFloat(false);
                                            bmfVar2.I.i = serializedData.readInt32(false);
                                            bmfVar2.I.j = serializedData.readInt32(false);
                                            bmfVar2.I.k = serializedData.readInt32(false);
                                            if (readInt32 >= 4) {
                                                bmfVar2.I.l = serializedData.readBool(false);
                                            }
                                        }
                                        if (readInt32 >= 6) {
                                            serializedData.readInt32(false);
                                        }
                                        if (readInt32 >= 7) {
                                            bmfVar2.K = serializedData.readBool(false);
                                            bmfVar2.a0 = serializedData.readBool(false);
                                        }
                                        if (readInt32 >= 8 && serializedData.readByte(false) != 0) {
                                            bmfVar2.D = new String(serializedData.readByteArray(false));
                                        }
                                        if (readInt32 >= 9) {
                                            bmfVar2.v = serializedData.readFloat(false);
                                        }
                                        if (readInt32 >= 10) {
                                            bmfVar2.O = serializedData.readBool(false);
                                        }
                                        if (readInt32 >= 11 && serializedData.readInt32(false) == -559038737) {
                                            bmfVar2.M = new il2(serializedData.readString(false));
                                            bmfVar2.N = new ArrayList();
                                            for (int i4 = 0; i4 < bmfVar2.M.e.size(); i4++) {
                                                amf amfVar = new amf();
                                                amfVar.r = (hl2) bmfVar2.M.e.get(i4);
                                                amfVar.readParams(serializedData, false);
                                                bmfVar2.N.add(amfVar);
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
                                    if (bmfVar2.o == null) {
                                        bmfVar2.o = split[i];
                                        str4 = str3;
                                    } else {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(bmfVar2.o);
                                        str4 = str3;
                                        sb.append(str4);
                                        sb.append(split[i]);
                                        bmfVar2.o = sb.toString();
                                    }
                                    i++;
                                    str3 = str4;
                                }
                            }
                            this.r0.s = u4();
                            this.r0.P = z4;
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                    }
                    this.r0 = null;
                }
                facVar = this.k;
                if (facVar.send_state != 3 || (str2 = facVar.params.get("prevMedia")) == null) {
                    return;
                }
                SerializedData serializedData2 = new SerializedData(Base64.decode(str2, 0));
                this.D1 = mfc.TLdeserialize(serializedData2, serializedData2.readInt32(false), false);
                this.C1 = serializedData2.readString(false);
                this.G1 = serializedData2.readString(false);
                int readInt323 = serializedData2.readInt32(false);
                this.F1 = new ArrayList(readInt323);
                for (int i5 = 0; i5 < readInt323; i5++) {
                    this.F1.add(fec.TLdeserialize(serializedData2, serializedData2.readInt32(false), false));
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
                f = sm8.f((hgc) r1, parseInt);
                if (f != null) {
                }
            }
            str = this.k.params.get("ve");
            if (str != null) {
                bmf bmfVar22 = new bmf();
                this.r0 = bmfVar22;
                if (str.length() >= 6) {
                }
                this.r0 = null;
            }
            facVar = this.k;
            if (facVar.send_state != 3) {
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
        facVar = this.k;
        if (facVar.send_state != 3) {
        }
    }

    public final alb Q0() {
        fac facVar = this.k;
        if (facVar == null || (facVar.flags2 & 4) == 0) {
            return null;
        }
        return gg7.w1(this.K1).b1(this.k.effect);
    }

    public final int Q1() {
        fac facVar = this.k;
        int i = facVar.realId;
        return i != 0 ? i : facVar.id;
    }

    public final boolean Q2() {
        if (this.D != 17) {
            return false;
        }
        mfc s1 = s1(this.k);
        if (s1 instanceof hgc) {
            return i5((hgc) s1);
        }
        return false;
    }

    public final boolean Q3() {
        return s1(this.k) instanceof yfc;
    }

    public final boolean Q4() {
        return this.D == 17 && (s1(this.k) instanceof kgc);
    }

    public final void R() {
        if (this.p0 != null) {
            if ((oia.o() == 2 || B2()) && this.I1 == null) {
                try {
                    String str = u4() ? "br" : "b";
                    int size = this.p0.size();
                    for (int i = 0; i < size; i++) {
                        TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.p0.get(i);
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            this.I1 = new BitmapDrawable(a.b.getResources(), sq5.B(str, photoSize.bytes));
                            return;
                        }
                    }
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
            }
        }
    }

    public final long R0() {
        fac facVar = this.k;
        if (facVar == null || (facVar.flags2 & 4) == 0) {
            return 0L;
        }
        return facVar.effect;
    }

    public final int R1() {
        fhc fhcVar = this.k.replies;
        if (fhcVar != null) {
            return fhcVar.replies;
        }
        return 0;
    }

    public final boolean R2() {
        return S2() && T2(I0());
    }

    public final boolean R3() {
        mfc r1 = r1(this);
        return r1 != null && r1.live_photo;
    }

    public final ArrayList S0() {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        fac facVar = this.k;
        if (facVar == null) {
            return null;
        }
        boolean z = this.N2;
        boolean z2 = this.M2;
        if (z) {
            if (z2 && (tL_textWithEntities = facVar.translatedSummaryText) != null) {
                return tL_textWithEntities.entities;
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = facVar.summaryText;
            if (tL_textWithEntities2 != null) {
                return tL_textWithEntities2.entities;
            }
            return null;
        }
        if (!z2) {
            return facVar.entities;
        }
        if (facVar.voiceTranscriptionOpen) {
            TLRPC.TL_textWithEntities tL_textWithEntities3 = facVar.translatedVoiceTranscription;
            if (tL_textWithEntities3 != null) {
                return tL_textWithEntities3.entities;
            }
            return null;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities4 = facVar.translatedText;
        if (tL_textWithEntities4 != null) {
            return tL_textWithEntities4.entities;
        }
        return null;
    }

    public final int S1() {
        ihc ihcVar = this.k.reply_to;
        if (ihcVar != null) {
            return ihcVar.reply_to_msg_id;
        }
        return 0;
    }

    public final boolean S2() {
        return (this.n == null && this.o == null) ? false : true;
    }

    public final boolean S4() {
        return C() && !this.k.voiceTranscriptionExpanded;
    }

    public final void S5(Spannable spannable, int[] iArr) {
        boolean z;
        CharSequence charSequence;
        if (qp8.B(spannable)) {
            tx3[] tx3VarArr = (tx3[]) spannable.getSpans(0, spannable.length(), tx3.class);
            pn[] pnVarArr = (pn[]) spannable.getSpans(0, spannable.length(), pn.class);
            if (tx3VarArr != null) {
                if ((iArr[0] - tx3VarArr.length) - (pnVarArr == null ? 0 : pnVarArr.length) <= 0) {
                    for (int i = 0; i < tx3VarArr.length; i++) {
                        String str = tx3VarArr[i].d;
                        if (wx3.b(str)) {
                            z = true;
                            charSequence = str.subSequence(0, str.length() - 2);
                        } else {
                            z = false;
                            charSequence = str;
                        }
                        TLRPC.Document W = cw6.e0(this.K1).W(charSequence);
                        if (W != null) {
                            int spanStart = spannable.getSpanStart(tx3VarArr[i]);
                            int spanEnd = spannable.getSpanEnd(tx3VarArr[i]);
                            spannable.removeSpan(tx3VarArr[i]);
                            pn pnVar = new pn(W, tx3VarArr[i].a);
                            pnVar.standard = true;
                            pnVar.invert = z;
                            spannable.setSpan(pnVar, spanStart, spanEnd, 33);
                        }
                    }
                }
            }
        }
    }

    public final int T0() {
        if (q3(this.k)) {
            return T(this.k.id);
        }
        return 0;
    }

    public final CharSequence T1() {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence J5;
        fac facVar = this.k;
        if (facVar == null) {
            return "";
        }
        ihc ihcVar = facVar.reply_to;
        int i = this.K1;
        if (ihcVar == null) {
            boolean y = nth.y(E0(facVar));
            fac facVar2 = this.k;
            if (y) {
                J5 = I5(i, E0(facVar2));
                charSequence2 = J5;
                charSequence = null;
            } else {
                charSequence = I5(i, E0(facVar2));
                charSequence2 = null;
            }
        } else {
            if (ihcVar.reply_from != null) {
                bnc bncVar = ihcVar.reply_to_peer_id;
                boolean z = bncVar == null || nth.n(bncVar) != E0(this.k);
                jfc jfcVar = this.k.reply_to.reply_from;
                bnc bncVar2 = jfcVar.from_id;
                if (bncVar2 == null) {
                    bnc bncVar3 = jfcVar.saved_from_peer;
                    if (bncVar3 != null) {
                        if (bncVar3 instanceof wnc) {
                            charSequence = J5(i, bncVar3, z);
                        } else {
                            J5 = J5(i, bncVar3, z);
                            charSequence2 = J5;
                            charSequence = null;
                        }
                    } else if (!TextUtils.isEmpty(jfcVar.from_name)) {
                        charSequence = z ? new SpannableStringBuilder(x6()).append((CharSequence) " ").append((CharSequence) this.k.reply_to.reply_from.from_name) : new SpannableStringBuilder(this.k.reply_to.reply_from.from_name);
                    }
                    charSequence2 = null;
                } else if (bncVar2 instanceof wnc) {
                    charSequence = J5(i, bncVar2, z);
                    charSequence2 = null;
                } else {
                    J5 = J5(i, bncVar2, z);
                    charSequence2 = J5;
                    charSequence = null;
                }
            }
            charSequence = null;
            charSequence2 = null;
        }
        bnc bncVar4 = this.k.reply_to.reply_to_peer_id;
        if (bncVar4 != null && nth.n(bncVar4) != E0(this.k)) {
            bnc bncVar5 = this.k.reply_to.reply_to_peer_id;
            boolean z2 = bncVar5 instanceof wnc;
            if (z2) {
                charSequence = J5(i, bncVar5, true);
            } else {
                charSequence2 = J5(i, bncVar5, !z2);
            }
        }
        z77 z77Var = this.C;
        if (z77Var != null) {
            if (nth.y(z77Var.Z1())) {
                if (charSequence2 == null) {
                    charSequence2 = I5(i, this.C.Z1());
                }
            } else if (charSequence == null) {
                charSequence = I5(i, this.C.Z1());
            }
        }
        return charSequence2 != null ? charSequence != null ? new SpannableStringBuilder(charSequence).append((CharSequence) " ").append(charSequence2) : charSequence2 : charSequence != null ? charSequence : rf6.M0(2131748415, null);
    }

    public final boolean T3() {
        return U3(this.k, true);
    }

    public final boolean T4() {
        fac facVar = this.k;
        return facVar != null && facVar.unread;
    }

    public final boolean U(z77 z77Var) {
        return z77Var != null && j1() == z77Var.j1() && E0(this.k) == E0(z77Var.k);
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
        ihc ihcVar = this.k.reply_to;
        if (ihcVar == null) {
            return 0;
        }
        if (z && (ihcVar.flags & 2) > 0 && ihcVar.reply_to_top_id == 0) {
            return 1;
        }
        return ihcVar.reply_to_top_id;
    }

    public final boolean U2() {
        return this.D == 19;
    }

    public final boolean U4() {
        return s1(this.k) instanceof lgc;
    }

    public final CharSequence U5(String str, ArrayList arrayList, AbstractMap abstractMap, bm6 bm6Var) {
        if (TextUtils.indexOf(str, "un2") < 0) {
            return str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        for (int i = 0; i < arrayList.size(); i++) {
            s8d s8dVar = abstractMap != null ? (s8d) abstractMap.get(arrayList.get(i)) : bm6Var != null ? (s8d) bm6Var.f(((Long) arrayList.get(i)).longValue()) : null;
            if (s8dVar == null) {
                s8dVar = gg7.w1(this.K1).b2((Long) arrayList.get(i));
            }
            if (s8dVar != null) {
                String r = iif.r(s8dVar);
                int length = spannableStringBuilder.length();
                if (spannableStringBuilder.length() != 0) {
                    spannableStringBuilder.append((CharSequence) ", ");
                }
                spannableStringBuilder.append((CharSequence) r);
                spannableStringBuilder.setSpan(new fff(String.valueOf(s8dVar.id)), length, r.length() + length, 33);
            }
        }
        return TextUtils.replace(str, new String[]{"un2"}, new CharSequence[]{spannableStringBuilder});
    }

    public final uxb V0() {
        uxb uxbVar;
        ia4 b = ia4.b(this.K1);
        LongSparseArray longSparseArray = b.c;
        LongSparseArray longSparseArray2 = b.b;
        fac facVar = this.k;
        if (facVar == null || (uxbVar = facVar.factcheck) == null) {
            return null;
        }
        if (!uxbVar.need_check) {
            if (longSparseArray2.get(uxbVar.hash) == null) {
                uxb uxbVar2 = this.k.factcheck;
                longSparseArray2.put(uxbVar2.hash, uxbVar2);
                uxb uxbVar3 = this.k.factcheck;
                int i = b.a;
                if (uxbVar3 != null) {
                    wi7 c0 = wi7.c0(i);
                    c0.a.b(new ly3(c0, uxbVar3, (byte) 14));
                    if (!b.f) {
                        b.f = true;
                        wi7 c02 = wi7.c0(i);
                        c02.a.b(new sg7(c02, (byte) 9));
                    }
                }
            }
            return this.k.factcheck;
        }
        long E0 = E0(facVar);
        int j1 = j1();
        long j = this.k.factcheck.hash;
        ha4 ha4Var = new ha4(E0, j1, j);
        if (j1 < 0) {
            return null;
        }
        uxb uxbVar4 = (uxb) longSparseArray2.get(j);
        if (uxbVar4 != null) {
            this.k.factcheck = uxbVar4;
            return uxbVar4;
        }
        if (b.d.contains(ha4Var)) {
            return this.k.factcheck;
        }
        HashMap hashMap = (HashMap) longSparseArray.get(E0);
        if (hashMap == null) {
            hashMap = new HashMap();
            longSparseArray.put(E0, hashMap);
        }
        if (!hashMap.containsKey(ha4Var)) {
            hashMap.put(ha4Var, new se7(b, ha4Var, this, (byte) 19));
            xx3 xx3Var = b.e;
            pm.r(xx3Var);
            pm.i3(xx3Var, 80L);
        }
        return this.k.factcheck;
    }

    public final boolean V2() {
        int i = this.D;
        if (i != 1000) {
            return i == 15;
        }
        boolean B = nth.B(E0(this.k));
        if (B && this.k.stickerVerified != 1) {
            return false;
        }
        if (this.o == null || this.n != null) {
            return W2(L0(), (this.n == null && B && !b4()) ? false : true);
        }
        return true;
    }

    public final boolean V3() {
        fac facVar = this.k;
        return facVar == null || s1(facVar) == null || (s1(facVar) instanceof vfc);
    }

    public final boolean V4() {
        return Z4(this.k);
    }

    public final void V5() {
        this.b0 = 0.0f;
        this.i0 = 0;
        this.g0 = 0.0f;
    }

    public final String W0() {
        return I0() != null ? le4.t(null, I0()) : X0(this.k);
    }

    public final st9 W1(int i) {
        tad p2 = p2();
        if (p2 == null) {
            return null;
        }
        if (i <= 0) {
            i = 30;
        }
        if (this.i3 != p2 || this.j3 != i) {
            this.i3 = p2;
            this.j3 = i;
            qvb V1 = V1(I0());
            this.h3 = V1 != null ? st9.c(p2, V1.w, V1.h, i) : null;
        }
        return this.h3;
    }

    public final boolean W3() {
        return (!Y3(this.k) || Z4(this.k) || u4()) ? false : true;
    }

    public final boolean W4() {
        TLRPC.Photo photo;
        gac gacVar = this.k.action;
        return (gacVar == null || (photo = gacVar.photo) == null || photo.video_sizes.isEmpty()) ? false : true;
    }

    public final long X1() {
        return Y1(zhf.h(this.K1).e(), this.k);
    }

    public final boolean X4() {
        gac gacVar = this.k.action;
        if ((gacVar instanceof rcc) && gacVar.video) {
            return true;
        }
        return (gacVar instanceof gbc) && gacVar.video;
    }

    public final boolean X5(p99 p99Var, boolean z) {
        bnc wncVar;
        bnc wncVar2;
        int i;
        ygc ygcVar;
        fac facVar = this.k;
        ygc ygcVar2 = facVar.reactions;
        int i2 = this.K1;
        if (ygcVar2 == null) {
            facVar.reactions = new ahc();
            fac facVar2 = this.k;
            facVar2.reactions.reactions_as_tags = E0(facVar2) == zhf.h(i2).e();
            this.k.reactions.can_see_list = C3() || D3();
        }
        ArrayList arrayList = new ArrayList();
        rqc rqcVar = null;
        int i3 = 0;
        for (int i4 = 0; i4 < this.k.reactions.results.size(); i4++) {
            rqc rqcVar2 = this.k.reactions.results.get(i4);
            if (rqcVar2.chosen && !(rqcVar2.reaction instanceof xqc)) {
                arrayList.add(rqcVar2);
                int i5 = rqcVar2.chosen_order;
                if (i5 > i3) {
                    i3 = i5;
                }
            }
            qqc qqcVar = this.k.reactions.results.get(i4).reaction;
            if (qqcVar instanceof vqc) {
                String str = p99Var.f;
                if (str != null) {
                    if (((vqc) qqcVar).emoticon.equals(str)) {
                        rqcVar = this.k.reactions.results.get(i4);
                    }
                }
            }
            if (qqcVar instanceof uqc) {
                long j = p99Var.g;
                if (j != 0 && ((uqc) qqcVar).document_id == j) {
                    rqcVar = this.k.reactions.results.get(i4);
                }
            }
        }
        if (!arrayList.isEmpty() && arrayList.contains(rqcVar) && z) {
            return true;
        }
        gg7 w1 = gg7.w1(i2);
        boolean p = w1.getUserConfig().p();
        us usVar = w1.r4;
        int f = (p ? usVar.F1 : usVar.E1).f();
        if (!arrayList.isEmpty() && arrayList.contains(rqcVar)) {
            if (rqcVar != null) {
                rqcVar.chosen = false;
                int i6 = rqcVar.count - 1;
                rqcVar.count = i6;
                if (i6 <= 0) {
                    this.k.reactions.results.remove(rqcVar);
                }
            }
            if (this.k.reactions.can_see_list) {
                int i7 = 0;
                while (i7 < this.k.reactions.recent_reactions.size()) {
                    if (G1(this.k.reactions.recent_reactions.get(i7).peer_id) == zhf.h(i2).e() && s99.c(this.k.reactions.recent_reactions.get(i7).reaction, p99Var)) {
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
                if (!(((rqc) arrayList.get(i9)).reaction instanceof xqc) && ((rqc) arrayList.get(i9)).chosen_order < ((rqc) arrayList.get(i8)).chosen_order) {
                    i8 = i9;
                }
            }
            rqc rqcVar3 = (rqc) arrayList.get(i8);
            rqcVar3.chosen = false;
            int i10 = rqcVar3.count - 1;
            rqcVar3.count = i10;
            if (i10 <= 0) {
                this.k.reactions.results.remove(rqcVar3);
            }
            arrayList.remove(rqcVar3);
            if (this.k.reactions.can_see_list) {
                int i11 = 0;
                while (i11 < this.k.reactions.recent_reactions.size()) {
                    if (G1(this.k.reactions.recent_reactions.get(i11).peer_id) == zhf.h(i2).e() && s99.c(this.k.reactions.recent_reactions.get(i11).reaction, p99Var)) {
                        this.k.reactions.recent_reactions.remove(i11);
                        i11--;
                    }
                    i11++;
                }
            }
        }
        if (rqcVar == null) {
            int Q0 = gg7.w1(i2).Q0(E0(this.k));
            fac facVar3 = this.k;
            if (facVar3 == null || (ygcVar = facVar3.reactions) == null) {
                i = 0;
            } else {
                ArrayList<rqc> arrayList2 = ygcVar.results;
                int size = arrayList2.size();
                i = 0;
                int i12 = 0;
                while (i12 < size) {
                    rqc rqcVar4 = arrayList2.get(i12);
                    i12++;
                    if (!(rqcVar4.reaction instanceof xqc)) {
                        i++;
                    }
                }
            }
            if (i + 1 > Q0) {
                return false;
            }
            rqcVar = new sqc();
            rqcVar.reaction = p99Var.g();
            this.k.reactions.results.add(rqcVar);
        }
        rqcVar.chosen = true;
        rqcVar.count++;
        rqcVar.chosen_order = i3 + 1;
        fac facVar4 = this.k;
        if (facVar4.reactions.can_see_list || (facVar4.dialog_id > 0 && f > 1)) {
            sgc sgcVar = new sgc();
            fac facVar5 = this.k;
            if (!facVar5.isThreadMessage || facVar5.fwd_from == null) {
                gg7 w12 = gg7.w1(i2);
                lqb P0 = w12.P0(-E0(this.k));
                if (P0 == null || (wncVar = P0.default_send_as) == null) {
                    wncVar = new wnc();
                    wncVar.user_id = zhf.h(w12.getAccountInstance().a).n;
                }
                sgcVar.peer_id = wncVar;
            } else {
                gg7 w13 = gg7.w1(i2);
                lqb P02 = w13.P0(-d1());
                if (P02 == null || (wncVar2 = P02.default_send_as) == null) {
                    wncVar2 = new wnc();
                    wncVar2.user_id = zhf.h(w13.getAccountInstance().a).n;
                }
                sgcVar.peer_id = wncVar2;
            }
            this.k.reactions.recent_reactions.add(0, sgcVar);
            if (p99Var.f != null) {
                vqc vqcVar = new vqc();
                sgcVar.reaction = vqcVar;
                vqcVar.emoticon = p99Var.f;
            } else {
                uqc uqcVar = new uqc();
                sgcVar.reaction = uqcVar;
                uqcVar.document_id = p99Var.g;
            }
        }
        this.H = true;
        return true;
    }

    public final boolean Y2() {
        int i = this.D;
        return i == 13 || i == 15 || i == 19;
    }

    public final void Y5() {
        this.k.unread = false;
    }

    public final String Z0() {
        return L0() != null ? le4.t(null, L0()) : X0(this.k);
    }

    public final long Z1() {
        bnc bncVar;
        fac facVar = this.k;
        jfc jfcVar = facVar.fwd_from;
        if (jfcVar == null || (bncVar = jfcVar.saved_from_peer) == null) {
            bnc bncVar2 = facVar.from_id;
            if (bncVar2 instanceof wnc) {
                return bncVar2.user_id;
            }
            if (bncVar2 instanceof snc) {
                return -bncVar2.channel_id;
            }
            if (bncVar2 instanceof unc) {
                return -bncVar2.chat_id;
            }
            if (facVar.post) {
                return facVar.peer_id.channel_id;
            }
        } else {
            long j = bncVar.user_id;
            if (j != 0) {
                bnc bncVar3 = jfcVar.from_id;
                return bncVar3 instanceof wnc ? bncVar3.user_id : j;
            }
            if (bncVar.channel_id != 0) {
                if (x4()) {
                    bnc bncVar4 = this.k.fwd_from.from_id;
                    if (bncVar4 instanceof wnc) {
                        return bncVar4.user_id;
                    }
                }
                jfc jfcVar2 = this.k.fwd_from;
                bnc bncVar5 = jfcVar2.from_id;
                return bncVar5 instanceof snc ? -bncVar5.channel_id : bncVar5 instanceof unc ? -bncVar5.chat_id : -jfcVar2.saved_from_peer.channel_id;
            }
            long j2 = bncVar.chat_id;
            if (j2 != 0) {
                bnc bncVar6 = jfcVar.from_id;
                return bncVar6 instanceof wnc ? bncVar6.user_id : bncVar6 instanceof snc ? -bncVar6.channel_id : bncVar6 instanceof unc ? -bncVar6.chat_id : -j2;
            }
        }
        return 0L;
    }

    public final boolean Z3() {
        return s1(this.k) != null && a4(L0());
    }

    public final void Z5(long j) {
        ygc ygcVar;
        ArrayList<dhc> arrayList;
        fac facVar = this.k;
        if (facVar == null || (ygcVar = facVar.reactions) == null || (arrayList = ygcVar.top_reactors) == null) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            dhc dhcVar = arrayList.get(i);
            i++;
            dhc dhcVar2 = dhcVar;
            if (dhcVar2 != null && dhcVar2.my) {
                boolean z = j == 2666000;
                dhcVar2.anonymous = z;
                int i2 = dhcVar2.flags;
                if (z) {
                    dhcVar2.flags = i2 & (-9);
                    dhcVar2.peer_id = null;
                } else {
                    dhcVar2.flags = i2 | 8;
                    dhcVar2.peer_id = gg7.w1(this.K1).C1(j);
                }
            }
        }
    }

    public final Long a1() {
        jfc jfcVar;
        bnc bncVar;
        fac facVar = this.k;
        if (facVar == null || (jfcVar = facVar.fwd_from) == null || (bncVar = jfcVar.from_id) == null) {
            return null;
        }
        return Long.valueOf(nth.n(bncVar));
    }

    public final long a2() {
        aof aofVar = this.p3;
        if (aofVar != null) {
            return aofVar.g.size;
        }
        aof aofVar2 = this.q3;
        if (aofVar2 != null) {
            return aofVar2.g.size;
        }
        aof aofVar3 = this.r3;
        return aofVar3 != null ? aofVar3.g.size : u1(s1(this.k));
    }

    public final boolean a5() {
        return I0() != null && c5(I0());
    }

    public final void a6(String str, boolean z) {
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
        ihc ihcVar = this.k.reply_to;
        if (ihcVar != null && !TextUtils.isEmpty(ihcVar.quote_text)) {
            String lowerCase2 = this.k.reply_to.quote_text.trim().toLowerCase();
            if (lowerCase2.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
                x2(arrayList, split, true, z);
                return;
            }
            arrayList2.addAll(Arrays.asList(lowerCase2.split("[^\\p{L}#$]+")));
        }
        if (!TextUtils.isEmpty(this.k.message)) {
            String lowerCase3 = this.k.message.trim().toLowerCase();
            if (lowerCase3.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
                x2(arrayList, split, false, z);
                return;
            }
            arrayList2.addAll(Arrays.asList(lowerCase3.split("[^\\p{L}#$]+")));
        }
        if (I0() != null) {
            String lowerCase4 = le4.D(I0()).toLowerCase();
            if (lowerCase4.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
            }
            arrayList2.addAll(Arrays.asList(lowerCase4.split("[^\\p{L}#$]+")));
        }
        if ((s1(this.k) instanceof ogc) && (s1(this.k).webpage instanceof edd)) {
            tcd tcdVar = s1(this.k).webpage;
            String str3 = tcdVar.title;
            if (str3 == null) {
                str3 = tcdVar.site_name;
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
        x2(arrayList, split, false, z);
    }

    public final TLObject b1() {
        Long a1 = a1();
        if (a1 == null) {
            return null;
        }
        return gg7.w1(this.K1).f2(a1.longValue());
    }

    public final long b2() {
        nmd nmdVar;
        mfc s1 = s1(this.k);
        if (!(s1 instanceof pfc) || (nmdVar = ((pfc) s1).game_outcome) == null) {
            return 0L;
        }
        long j = nmdVar.ton_amount;
        return j > 0 ? j : -nmdVar.stake_ton_amount;
    }

    public final boolean b3() {
        byte b = this.Z2;
        if (b == 0) {
            s8d b2 = E0(this.k) > 0 ? gg7.w1(this.K1).b2(Long.valueOf(E0(this.k))) : null;
            b = (b2 == null || !b2.bot) ? (byte) 1 : (byte) 2;
            this.Z2 = b;
        }
        return b == 2;
    }

    public boolean b4() {
        return this.k.out;
    }

    public final void b6() {
        int i;
        int i2 = this.D;
        this.D = 1000;
        this.S = (byte) 0;
        boolean E4 = E4();
        int i3 = this.K1;
        if (E4) {
            this.D = 0;
        } else {
            if (this.h1) {
                this.U = na2.a;
                this.D = 27;
                this.i1 = gg7.w1(i3).d4.getBoolean("c" + E0(this.k) + "_rec", true);
            } else {
                fac facVar = this.k;
                if (!(facVar instanceof thc) && !(facVar instanceof TLRPC.TL_messageForwarded_old2)) {
                    snb snbVar = this.L1;
                    if (snbVar != null) {
                        tnb tnbVar = snbVar.action;
                        if (tnbVar instanceof kob) {
                            kob kobVar = (kob) tnbVar;
                            this.U = na2.b;
                            ibd ibdVar = kobVar.new_value;
                            if ((ibdVar instanceof nbd) && ibdVar.id == 0 && ibdVar.settings == null) {
                                this.D = 10;
                            } else {
                                this.D = 22;
                                ArrayList arrayList = new ArrayList();
                                this.p0 = arrayList;
                                TLRPC.Document document = kobVar.new_value.document;
                                if (document != null) {
                                    arrayList.addAll(document.thumbs);
                                    this.n0 = kobVar.new_value.document;
                                }
                            }
                        }
                    }
                    if (facVar instanceof whc) {
                        gac gacVar = facVar.action;
                        if ((gacVar instanceof nac) || (gacVar instanceof fcc) || (gacVar instanceof ecc)) {
                            this.U = na2.b;
                            this.D = 10;
                        } else if (gacVar instanceof gdc) {
                            this.U = na2.b;
                            this.D = 10;
                        } else if (gacVar instanceof cdc) {
                            this.U = na2.b;
                            this.D = 22;
                            cdc cdcVar = (cdc) gacVar;
                            ArrayList arrayList2 = new ArrayList();
                            this.p0 = arrayList2;
                            TLRPC.Document document2 = cdcVar.wallpaper.document;
                            if (document2 != null) {
                                arrayList2.addAll(document2.thumbs);
                                this.n0 = cdcVar.wallpaper.document;
                            }
                        } else if (gacVar instanceof tdc) {
                            this.U = na2.b;
                            this.D = 21;
                            ArrayList arrayList3 = new ArrayList();
                            this.p0 = arrayList3;
                            arrayList3.addAll(this.k.action.photo.sizes);
                            this.n0 = this.k.action.photo;
                        } else if (gacVar instanceof TLRPC.TL_messageActionLoginUnknownLocation) {
                            this.D = 0;
                        } else {
                            boolean z = gacVar instanceof mbc;
                            if (z && ((mbc) gacVar).boost_peer != null) {
                                this.U = na2.b;
                                this.D = 25;
                            } else if ((gacVar instanceof obc) || z) {
                                this.U = na2.b;
                                this.D = 18;
                            } else if ((gacVar instanceof rbc) || (gacVar instanceof hdc) || (gacVar instanceof vcc) || (((gacVar instanceof ldc) && ((ldc) gacVar).refunded) || (gacVar instanceof sbc))) {
                                this.U = na2.b;
                                this.D = 30;
                            } else if ((gacVar instanceof yac) || (gacVar instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                                this.U = na2.b;
                                this.D = 11;
                            } else if (gacVar instanceof TLRPC.TL_messageEncryptedAction) {
                                TLRPC.DecryptedMessageAction decryptedMessageAction = gacVar.encryptedAction;
                                if ((decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) || (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                                    this.U = na2.b;
                                    this.D = 10;
                                } else {
                                    this.U = na2.y;
                                    this.D = -1;
                                }
                            } else if (gacVar instanceof bcc) {
                                this.U = na2.y;
                                this.D = -1;
                            } else if ((gacVar instanceof rcc) || (gacVar instanceof gbc)) {
                                this.D = 16;
                            } else if ((gacVar instanceof adc) && (((adc) gacVar).theme instanceof ftb)) {
                                this.D = 31;
                                this.U = na2.b;
                            } else if (uy7.o(facVar)) {
                                this.D = 10;
                                this.U = na2.b;
                            } else {
                                gac gacVar2 = this.k.action;
                                if ((gacVar2 instanceof jdc) || (gacVar2 instanceof idc)) {
                                    this.D = 33;
                                    this.U = na2.b;
                                } else if ((gacVar2 instanceof mac) && ((mac) gacVar2).community_id != 0) {
                                    this.D = 37;
                                    this.U = na2.b;
                                } else if (gacVar2 instanceof kdc) {
                                    this.D = 34;
                                    this.U = na2.b;
                                } else if (gacVar2 instanceof sdc) {
                                    this.D = 32;
                                    this.U = na2.b;
                                } else if (gacVar2 instanceof gcc) {
                                    this.D = 35;
                                    this.U = na2.b;
                                } else {
                                    this.U = na2.b;
                                    this.D = 10;
                                }
                            }
                        }
                    }
                } else if (s1(facVar) instanceof lgc) {
                    this.U = na2.s;
                    this.D = 38;
                } else if (this.G0) {
                    this.D = 0;
                } else {
                    fac facVar2 = this.k;
                    if (facVar2.rich_message != null || (s1(facVar2) instanceof qgc)) {
                        this.D = 36;
                    } else if (this.n == null && this.o == null) {
                        fac facVar3 = this.k;
                        if (facVar3.media instanceof egc) {
                            this.D = 29;
                        } else if (U3(facVar3, false) && !h3() && !E4() && this.P1 >= 1 && !this.O1 && this.k != null && !F2()) {
                            this.D = 19;
                        } else if (T3()) {
                            this.D = 0;
                            if (TextUtils.isEmpty(this.v) && this.T == 0) {
                                this.v = "";
                            }
                        } else if (B2()) {
                            this.D = 20;
                        } else if (s1(this.k).ttl_seconds != 0 && ((s1(this.k).photo instanceof TLRPC.TL_photoEmpty) || (L0() instanceof TLRPC.TL_documentEmpty) || (((s1(this.k) instanceof rfc) && L0() == null) || this.I0))) {
                            this.U = na2.b;
                            this.D = 10;
                        } else if (s1(this.k) instanceof agc) {
                            this.D = 26;
                        } else if (s1(this.k) instanceof bgc) {
                            this.D = 28;
                        } else if (s1(this.k) instanceof pfc) {
                            this.D = 15;
                            if (s1(this.k).document == null) {
                                s1(this.k).document = new TLRPC.TL_document();
                                s1(this.k).document.file_reference = new byte[0];
                                s1(this.k).document.mime_type = "application/x-tgsdice";
                                s1(this.k).document.dc_id = TLObject.FLAG_31;
                                s1(this.k).document.id = -2147483648L;
                                ovb ovbVar = new ovb();
                                ovbVar.w = 512;
                                ovbVar.h = 512;
                                s1(this.k).document.attributes.add(ovbVar);
                            }
                        } else {
                            boolean z2 = s1(this.k) instanceof fgc;
                            fac facVar4 = this.k;
                            if (z2) {
                                this.D = Z4(facVar4) ? 3 : 1;
                            } else if ((s1(facVar4) instanceof xfc) || (s1(this.k) instanceof mgc) || (s1(this.k) instanceof yfc)) {
                                this.D = 4;
                            } else if (u4()) {
                                this.D = 5;
                            } else if (Z4(this.k)) {
                                this.D = 3;
                            } else if (f5(this.k)) {
                                this.D = 2;
                            } else if (W3()) {
                                this.D = 14;
                            } else if (s1(this.k) instanceof nfc) {
                                this.D = 12;
                            } else if ((s1(this.k) instanceof hgc) || (s1(this.k) instanceof kgc)) {
                                this.D = 17;
                                this.x1 = new ArrayList();
                            } else if (s1(this.k) instanceof lgc) {
                                this.D = 0;
                            } else if (s1(this.k) instanceof rfc) {
                                TLRPC.Document L0 = L0();
                                if (L0 == null || L0.mime_type == null) {
                                    this.D = 9;
                                } else if (G3(L0, L2())) {
                                    this.D = 8;
                                } else if (G4()) {
                                    this.D = 13;
                                } else if (V2()) {
                                    this.D = 15;
                                } else {
                                    this.D = 9;
                                }
                            } else if (s1(this.k) instanceof wfc) {
                                this.D = 0;
                            } else if (s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                this.D = 0;
                            } else if (s1(this.k) instanceof jgc) {
                                int i4 = s1(this.k).via_mention ? 24 : 23;
                                this.D = i4;
                                if (i4 == 24) {
                                    this.U = na2.b;
                                }
                            }
                        }
                    } else if (G4()) {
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
        r6(gg7.w1(i3).d, gg7.w1(i3).b, null, null);
        s0(false);
    }

    public final boolean c(CharSequence charSequence, boolean z, boolean z2) {
        if (charSequence == null) {
            return false;
        }
        if (!this.G0 && !(s1(this.k) instanceof lgc)) {
            return b(charSequence, S0(), c4(), true, z, z2, 0);
        }
        ArrayList arrayList = new ArrayList();
        uec uecVar = new uec();
        uecVar.offset = 0;
        uecVar.length = charSequence.length();
        arrayList.add(uecVar);
        return b(charSequence, arrayList, c4(), true, z, z2, 0);
    }

    public final String c1() {
        jfc jfcVar = this.k.fwd_from;
        if (jfcVar == null) {
            return null;
        }
        bnc bncVar = jfcVar.from_id;
        boolean z = bncVar instanceof snc;
        int i = this.K1;
        if (z) {
            iqb O0 = gg7.w1(i).O0(Long.valueOf(this.k.fwd_from.from_id.channel_id));
            if (O0 != null) {
                return O0.title;
            }
            return null;
        }
        if (bncVar instanceof unc) {
            iqb O02 = gg7.w1(i).O0(Long.valueOf(this.k.fwd_from.from_id.chat_id));
            if (O02 != null) {
                return O02.title;
            }
            return null;
        }
        if (bncVar instanceof wnc) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(this.k.fwd_from.from_id.user_id));
            if (b2 != null) {
                return iif.r(b2);
            }
            return null;
        }
        String str = jfcVar.from_name;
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
        ArrayList<jvb> arrayList = L0.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            jvb jvbVar = arrayList.get(i);
            i++;
            jvb jvbVar2 = jvbVar;
            if (jvbVar2 instanceof pvb) {
                return jvbVar2.alt;
            }
        }
        return null;
    }

    public final boolean c3() {
        byte b = this.a3;
        if (b == 0) {
            b = (E0(this.k) >= 0 || !gd2.V(gg7.w1(this.K1).O0(Long.valueOf(-E0(this.k))))) ? (byte) 1 : (byte) 2;
            this.a3 = b;
        }
        return b == 2;
    }

    public boolean c4() {
        boolean z = true;
        if (this.u1) {
            return true;
        }
        Boolean bool = this.d3;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (r5(this.k) && !p5()) {
            this.d3 = Boolean.FALSE;
            return false;
        }
        long e = zhf.h(this.K1).e();
        if (this.o2 || E0(this.k) == e) {
            jfc jfcVar = this.k.fwd_from;
            if (jfcVar == null) {
                this.d3 = Boolean.TRUE;
                return true;
            }
            bnc bncVar = jfcVar.from_id;
            if ((bncVar == null || bncVar.user_id != e) && !jfcVar.saved_out) {
                z = false;
            }
            this.d3 = Boolean.valueOf(z);
            return z;
        }
        bnc bncVar2 = this.k.peer_id;
        iqb iqbVar = null;
        if (bncVar2 != null) {
            long j = bncVar2.channel_id;
            if (j != 0) {
                iqbVar = x0(null, null, j);
            }
        }
        fac facVar = this.k;
        if (facVar.out) {
            bnc bncVar3 = facVar.from_id;
            if ((bncVar3 instanceof wnc) || ((bncVar3 instanceof snc) && !gd2.V(iqbVar))) {
                fac facVar2 = this.k;
                if (!facVar2.post) {
                    jfc jfcVar2 = facVar2.fwd_from;
                    if (jfcVar2 == null) {
                        this.d3 = Boolean.TRUE;
                        return true;
                    }
                    bnc bncVar4 = jfcVar2.saved_from_peer;
                    if (bncVar4 != null && bncVar4.user_id != e) {
                        z = false;
                    }
                    this.d3 = Boolean.valueOf(z);
                    return z;
                }
            }
        }
        this.d3 = Boolean.FALSE;
        return false;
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
            jvb jvbVar = I0.attributes.get(i);
            if ((jvbVar instanceof pvb) || (jvbVar instanceof lvb)) {
                String str = jvbVar.alt;
                if (str != null && str.length() > 0) {
                    return jvbVar.alt;
                }
                return null;
            }
        }
        return null;
    }

    public final boolean d3() {
        if (c3()) {
            return true;
        }
        return b3() && !c4();
    }

    public final boolean d4() {
        fac facVar = this.k;
        if (facVar == null) {
            return false;
        }
        if (!facVar.paid_suggested_post_stars && !facVar.paid_suggested_post_ton) {
            return false;
        }
        int i = this.K1;
        return ((long) (ConnectionsManager.getInstance(i).getCurrentTime() - this.k.date)) < gg7.w1(i).r4.h.g(TimeUnit.SECONDS);
    }

    public final boolean d5() {
        return f5(this.k);
    }

    public final boolean d6() {
        if (!this.Y1) {
            return false;
        }
        if (this.D == 5 || f5(this.k)) {
            return true;
        }
        if (!Y2() || this.N1 == null) {
            return (this.v == null || this.N1 == null) ? false : true;
        }
        return true;
    }

    public final tcd e2() {
        if (!M4()) {
            return null;
        }
        edd eddVar = this.k3;
        if (eddVar != null) {
            return eddVar;
        }
        edd eddVar2 = new edd();
        eddVar2.type = "telegram_story";
        zcd zcdVar = new zcd();
        zcdVar.id = this.k.media.id;
        zcdVar.peer = gg7.w1(this.K1).C1(this.k.media.user_id);
        e0d e0dVar = this.k.media.storyItem;
        if (e0dVar != null) {
            zcdVar.flags |= 1;
            zcdVar.storyItem = e0dVar;
        }
        eddVar2.attributes.add(zcdVar);
        this.k3 = eddVar2;
        return eddVar2;
    }

    public final boolean e4() {
        return f4(this.k);
    }

    public final boolean e6() {
        return !this.k2;
    }

    public final void f(int i, long j, boolean z) {
        fac facVar = this.k;
        if (facVar.reactions == null) {
            facVar.reactions = new ahc();
            fac facVar2 = this.k;
            facVar2.reactions.reactions_as_tags = E0(facVar2) == zhf.h(this.K1).e();
            this.k.reactions.can_see_list = C3() || D3();
        }
        g(this.K1, this.k.reactions, i, j, z);
    }

    public final TLObject f1() {
        fac facVar = this.k;
        if (facVar == null) {
            return null;
        }
        bnc bncVar = facVar.from_id;
        boolean z = bncVar instanceof snc;
        int i = this.K1;
        if (z) {
            return gg7.w1(i).O0(Long.valueOf(this.k.from_id.channel_id));
        }
        if (bncVar instanceof wnc) {
            return gg7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
        }
        if (bncVar instanceof unc) {
            return gg7.w1(i).O0(Long.valueOf(this.k.from_id.chat_id));
        }
        return null;
    }

    public final boolean f3() {
        return this.k.media_unread;
    }

    public final boolean f6() {
        if (E4()) {
            return false;
        }
        int i = this.D;
        return i == 13 || i == 15 || i == 5 || i == 19 || u3();
    }

    public final long g2() {
        int i = this.K1;
        iqb O0 = gg7.w1(i).O0(Long.valueOf(-E0(this.k)));
        return h2(i, this.k, o3h.b(o3h.b(o3h.b(0, 1, gd2.c0(O0)), 4, gd2.p0(O0)), 8, iif.w(gg7.w1(i).b2(Long.valueOf(E0(this.k))))));
    }

    public final boolean g3() {
        fac facVar;
        gac gacVar;
        t8d c2;
        ibd ibdVar;
        return (!l5() || (facVar = this.k) == null || (gacVar = facVar.action) == null || gacVar.wallpaper == null || (c2 = gg7.w1(this.K1).c2(E0(this.k))) == null || (ibdVar = c2.wallpaper) == null || !c2.wallpaper_overridden || this.k.action.wallpaper.id != ibdVar.id) ? false : true;
    }

    public final boolean g4() {
        return this.D == 17 && (s1(this.k) instanceof hgc);
    }

    public final boolean g5() {
        fac facVar;
        mfc mfcVar;
        return f5(this.k) && (facVar = this.k) != null && (mfcVar = facVar.media) != null && mfcVar.ttl_seconds == Integer.MAX_VALUE;
    }

    public final boolean g6() {
        return h6(this.k);
    }

    public final Spannable h0(p1d p1dVar) {
        CharSequence i0 = i0(p1dVar.title, c4());
        if (!(i0 instanceof Spannable)) {
            i0 = new SpannableStringBuilder(i0);
        }
        Spannable spannable = (Spannable) i0;
        spannable.setSpan(new eff("task?" + p1dVar.id, 0), 0, i0.length(), 33);
        return spannable;
    }

    public final long h1() {
        long j = this.d;
        return j != 0 ? j : i1();
    }

    public final boolean h3() {
        return s1(this.k) instanceof pfc;
    }

    public final boolean h5() {
        fac facVar = this.k;
        if (facVar == null) {
            return false;
        }
        if (!f5(facVar) && (!u4() || !k9f.p(this))) {
            return false;
        }
        fac facVar2 = this.k;
        if (!facVar2.voiceTranscriptionOpen || facVar2.voiceTranscription == null) {
            return false;
        }
        return facVar2.voiceTranscriptionFinal || k9f.o(this);
    }

    public final boolean i() {
        bnc bncVar;
        if (!oia.P0) {
            return false;
        }
        fac facVar = this.k;
        if (facVar != null && (bncVar = facVar.peer_id) != null && (bncVar.channel_id != 0 || bncVar.chat_id != 0)) {
            gg7 w1 = gg7.w1(this.K1);
            bnc bncVar2 = this.k.peer_id;
            long j = bncVar2.channel_id;
            if (j == 0) {
                j = bncVar2.chat_id;
            }
            iqb O0 = w1.O0(Long.valueOf(j));
            if ((O0 == null || !O0.gigagroup) && O0 != null && ((gd2.C(O0.banned_rights, 8) || gd2.C(O0.default_banned_rights, 8)) && !gd2.N(O0))) {
                return false;
            }
        }
        return true;
    }

    public final long i1() {
        long j = this.e;
        return j != 0 ? j : this.k.grouped_id;
    }

    public final boolean i3() {
        return (L0() == null || Z4(this.k) || W3() || f5(this.k) || Y2()) ? false : true;
    }

    public final boolean i6() {
        fac facVar = this.k;
        return (facVar == null || facVar.peer_id == null || b4() || E4() || !gg7.w1(this.K1).Q2(E0(this.k))) ? false : true;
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
        boolean i6;
        p0();
        k6();
        if (!(this.k.send_state != 0 ? false : !S0().isEmpty())) {
            if (this.T == 0) {
                fac facVar = this.k;
                if (!(facVar instanceof TLRPC.TL_message_old)) {
                    if (!(facVar instanceof TLRPC.TL_message_old2)) {
                        if (!(facVar instanceof TLRPC.TL_message_old3)) {
                            if (!(facVar instanceof TLRPC.TL_message_old4)) {
                                if (!(facVar instanceof TLRPC.TL_messageForwarded_old)) {
                                    if (!(facVar instanceof TLRPC.TL_messageForwarded_old2)) {
                                        if (!(facVar instanceof TLRPC.TL_message_secret)) {
                                            if (!(s1(facVar) instanceof TLRPC.TL_messageMediaInvoice)) {
                                                if (b4()) {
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
                e(c4(), this.v, true, true, false);
            }
            if (s5()) {
                m();
            } else {
                h(c4(), this.v, false, 3, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
            }
            if (!(this.v instanceof Spannable)) {
                this.v = new SpannableStringBuilder(this.v);
            }
            c(this.v, false, z);
            i6 = i6();
            this.Q2 = i6;
            if (i6) {
                return;
            }
            O5(this.v);
            return;
        }
        z = false;
        if (z) {
        }
        if (s5()) {
        }
        if (!(this.v instanceof Spannable)) {
        }
        c(this.v, false, z);
        i6 = i6();
        this.Q2 = i6;
        if (i6) {
        }
    }

    public final int j1() {
        fac facVar = this.k;
        int i = facVar.ephemeralAnchorMsgId;
        return i != 0 ? i : facVar.id;
    }

    public final boolean j4() {
        if (s1(this.k) == null || !s1(this.k).nopremium) {
            return k4(I0());
        }
        return false;
    }

    public final boolean j5() {
        if (this.D != 17) {
            return false;
        }
        mfc s1 = s1(this.k);
        if (s1 instanceof hgc) {
            return k5((hgc) s1);
        }
        return false;
    }

    public final void k(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        s8d b2 = D3() ? gg7.w1(this.K1).b2(Long.valueOf(this.k.from_id.user_id)) : null;
        this.v = charSequence;
        ArrayList S0 = S0();
        TextPaint textPaint = s1(this.k) instanceof wfc ? ave.r2 : ave.i2;
        int[] iArr = i() ? new int[1] : null;
        CharSequence m = wx3.m(this.v, textPaint.getFontMetricsInt(), false, iArr, 0);
        this.v = m;
        Spannable Q5 = Q5(m, S0, textPaint.getFontMetricsInt(), false);
        this.v = Q5;
        if (iArr != null && iArr[0] > 1) {
            S5(Q5, iArr);
        }
        I(iArr);
        o0(b2);
        b6();
    }

    public final void k6() {
        fac facVar;
        if (this.L2 || this.v == null || (facVar = this.k) == null || facVar.entities == null) {
            return;
        }
        bnc bncVar = facVar.from_id;
        if (bncVar instanceof wnc) {
            long j = bncVar.user_id;
            if (j == 777000 || j == 489000) {
                Pattern pattern = z3;
                if (pattern == null) {
                    pattern = Pattern.compile("[\\d\\-]{5,8}");
                    z3 = pattern;
                }
                try {
                    Matcher matcher = pattern.matcher(this.v);
                    if (matcher.find()) {
                        zec zecVar = new zec();
                        zecVar.offset = matcher.start();
                        zecVar.length = matcher.end() - zecVar.offset;
                        this.k.entities.add(zecVar);
                    }
                } catch (Exception e) {
                    qe4.g(e, false);
                }
                this.L2 = true;
            }
        }
    }

    public final void l(int i, String str) {
        fac facVar = this.k;
        if (facVar == null) {
            return;
        }
        if (i != 0) {
            facVar.flags |= TLObject.FLAG_30;
            facVar.quick_reply_shortcut_id = i;
            k5c k5cVar = new k5c();
            k5cVar.shortcut_id = i;
            this.k.quick_reply_shortcut = k5cVar;
            return;
        }
        if (str != null) {
            j5c j5cVar = new j5c();
            j5cVar.shortcut = str;
            this.k.quick_reply_shortcut = j5cVar;
        } else {
            facVar.flags &= -1073741825;
            facVar.quick_reply_shortcut_id = 0;
            facVar.quick_reply_shortcut = null;
        }
    }

    public final void l0() {
        boolean z;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        e0d e0dVar;
        boolean z2;
        if (u4()) {
            return;
        }
        if (K2(this.k)) {
            this.z = null;
            return;
        }
        boolean i6 = i6();
        if (this.z != null) {
            if (this.M2) {
                fac facVar = this.k;
                if (facVar.translatedText != null || (this.N2 && facVar.translatedSummaryText != null)) {
                    z2 = true;
                    if (z2 == this.T2 && this.N2 == this.V2 && i6 == this.U2) {
                        return;
                    }
                }
            }
            z2 = false;
            if (z2 == this.T2) {
                return;
            }
        }
        this.U2 = i6;
        fac facVar2 = this.k;
        String str = facVar2.message;
        ArrayList<fec> arrayList = facVar2.entities;
        if (this.D == 23) {
            mfc mfcVar = facVar2.media;
            if (mfcVar != null && (e0dVar = mfcVar.storyItem) != null) {
                str = e0dVar.caption;
                arrayList = e0dVar.entities;
                z = true;
                fac facVar3 = this.k;
                tL_textWithEntities = facVar3.translatedSummaryText;
                if (tL_textWithEntities == null && this.N2 && this.M2) {
                    this.V2 = true;
                    this.T2 = true;
                    str = tL_textWithEntities.text;
                    arrayList = tL_textWithEntities.entities;
                } else {
                    tL_textWithEntities2 = facVar3.summaryText;
                    if (tL_textWithEntities2 == null && this.N2) {
                        this.V2 = true;
                        this.T2 = false;
                        str = tL_textWithEntities2.text;
                        arrayList = tL_textWithEntities2.entities;
                    } else {
                        tL_textWithEntities3 = facVar3.translatedText;
                        if (tL_textWithEntities3 == null && this.M2) {
                            this.V2 = false;
                            this.T2 = true;
                            str = tL_textWithEntities3.text;
                            arrayList = tL_textWithEntities3.entities;
                        } else {
                            this.V2 = false;
                            this.T2 = false;
                        }
                    }
                }
                if (!T3() || (s1(this.k) instanceof wfc) || TextUtils.isEmpty(str)) {
                    return;
                }
                CharSequence m = wx3.m(str, ave.i2.getFontMetricsInt(), false, null, 0);
                this.z = m;
                this.z = Q5(m, arrayList, ave.i2.getFontMetricsInt(), false);
                boolean z4 = z || (!(this.k.send_state != 0 ? false : arrayList.isEmpty() ^ true) && (this.T != 0 || (s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_old) || (s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_layer68) || (s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_layer74) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument_old) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument_layer68) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument_layer74) || ((b4() && this.k.send_state != 0) || this.k.id < 0)));
                if (z4) {
                    if (N(this.z)) {
                        try {
                            pm.c((Spannable) this.z, 5, false, true);
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                    }
                    h(c4(), this.z, true, 0, 0, true);
                }
                c(this.z, false, z4);
                this.z = tq4.a(this.z, true);
                if (Z4(this.k)) {
                    h(c4(), this.z, true, 3, (int) P0(), false);
                } else if (W3() || f5(this.k)) {
                    h(c4(), this.z, true, 4, (int) P0(), false);
                }
                n(this.z);
                if (this.U2) {
                    O5(this.z);
                    return;
                }
                return;
            }
            arrayList = new ArrayList<>();
            str = "";
        } else if (A2()) {
            fac facVar4 = this.k;
            str = facVar4.media.description;
            facVar4.message = str;
        }
        z = false;
        fac facVar32 = this.k;
        tL_textWithEntities = facVar32.translatedSummaryText;
        if (tL_textWithEntities == null) {
        }
        tL_textWithEntities2 = facVar32.summaryText;
        if (tL_textWithEntities2 == null) {
        }
        tL_textWithEntities3 = facVar32.translatedText;
        if (tL_textWithEntities3 == null) {
        }
        this.V2 = false;
        this.T2 = false;
        if (T3()) {
        }
    }

    public final int l2() {
        fac facVar;
        if (!this.M2 || this.N2 || (facVar = this.k) == null || facVar.voiceTranscriptionOpen || facVar.translatedText == null) {
            return -1;
        }
        return facVar.translatedUntranslatedStart;
    }

    public final boolean l3() {
        fac facVar = this.k;
        return (facVar == null || (facVar.flags & 32768) == 0 || facVar.edit_date == 0 || facVar.edit_hide) ? false : true;
    }

    public final boolean l4() {
        jfc jfcVar = this.k.fwd_from;
        return (jfcVar == null || TextUtils.isEmpty(jfcVar.from_name)) ? false : true;
    }

    public final boolean l5() {
        if (this.D == 22) {
            return true;
        }
        fac facVar = this.k;
        return facVar != null && (facVar.action instanceof gdc);
    }

    public final int l6() {
        fp9 fp9Var = this.z2;
        if (fp9Var != null) {
            return fp9Var.t();
        }
        if (this.C2 == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.C2.size(); i2++) {
            int i3 = ((w77) this.C2.get(i2)).f;
            w77 w77Var = (w77) this.C2.get(i2);
            i += ((w77Var.N && w77Var.h()) ? w77Var.J : w77Var.w) + i3 + ((w77) this.C2.get(i2)).h;
        }
        return i;
    }

    public final void m() {
        n(this.v);
    }

    public final void m0() {
        String str;
        ArrayList<fec> arrayList;
        apc apcVar;
        if (this.D != 17) {
            return;
        }
        mfc s1 = s1(this.k);
        if (!(s1 instanceof hgc) || (apcVar = ((hgc) s1).results) == null) {
            str = null;
            arrayList = null;
        } else {
            str = apcVar.solution;
            arrayList = apcVar.solution_entities;
        }
        if (str == null) {
            this.A = null;
            return;
        }
        CharSequence m = wx3.m(str, ave.V2.getFontMetricsInt(), false, null, 0);
        this.A = m;
        Spannable Q5 = Q5(m, arrayList, ave.V2.getFontMetricsInt(), false);
        this.A = Q5;
        b(Q5, arrayList, c4(), true, false, false, 0);
    }

    public final q6c m1() {
        return n1(this.k);
    }

    public final s8d m2(AbstractMap abstractMap, bm6 bm6Var, long j) {
        s8d s8dVar = abstractMap != null ? (s8d) abstractMap.get(Long.valueOf(j)) : bm6Var != null ? (s8d) bm6Var.f(j) : null;
        return s8dVar == null ? gg7.w1(this.K1).b2(Long.valueOf(j)) : s8dVar;
    }

    public final boolean m3() {
        fac facVar = this.k;
        return facVar.send_state == 3 && facVar.id > 0;
    }

    public final boolean m4() {
        if (this.D != 17) {
            return false;
        }
        mfc s1 = s1(this.k);
        if (s1 instanceof hgc) {
            return ((hgc) s1).poll.public_voters;
        }
        return false;
    }

    public final boolean m5() {
        fac facVar;
        if (!l5() || (facVar = this.k) == null) {
            return false;
        }
        gac gacVar = facVar.action;
        return (gacVar instanceof cdc) && ((cdc) gacVar).for_both;
    }

    public final int m6(nc2 nc2Var) {
        if (this.C2 == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.C2.size(); i2++) {
            i += ((w77) this.C2.get(i2)).n(nc2Var) + ((w77) this.C2.get(i2)).f + ((w77) this.C2.get(i2)).h;
        }
        return i;
    }

    public final void n(CharSequence charSequence) {
        fac facVar;
        z77 z77Var = this.C;
        if (z77Var != null) {
            if (z77Var.s5()) {
                h(c4(), charSequence, false, 3, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                return;
            }
            if (Z4(z77Var.k)) {
                h(c4(), charSequence, false, 3, (int) z77Var.P0(), false);
                return;
            }
            if (z77Var.W3() || f5(z77Var.k)) {
                h(c4(), charSequence, false, 4, (int) z77Var.P0(), false);
            }
            if (charSequence != this.v || (facVar = this.k) == null) {
                return;
            }
            gac gacVar = facVar.action;
            if ((gacVar instanceof ydc) || (gacVar instanceof xdc)) {
                q6();
            }
        }
    }

    public final void n0(s8d s8dVar) {
        int i = this.K1;
        if (s8dVar == null && D3()) {
            s8dVar = gg7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
        }
        z77 z77Var = this.C;
        kyb kybVar = (z77Var == null || r1(z77Var) == null || r1(this.C).game == null) ? null : r1(this.C).game;
        if (kybVar == null) {
            if (s8dVar == null || s8dVar.id != zhf.h(i).e()) {
                this.v = T5(rf6.a0("ActionUserScored", null, 2131754499, rf6.G(this.k.action.score, "Points", new Object[0])), "un1", s8dVar);
                return;
            } else {
                this.v = rf6.a0("ActionYouScored", null, 2131754485, rf6.G(this.k.action.score, "Points", new Object[0]));
                return;
            }
        }
        if (s8dVar == null || s8dVar.id != zhf.h(i).e()) {
            this.v = T5(rf6.a0("ActionUserScoredInGame", null, 2131754498, rf6.G(this.k.action.score, "Points", new Object[0])), "un1", s8dVar);
        } else {
            this.v = rf6.a0("ActionYouScoredInGame", null, 2131754484, rf6.G(this.k.action.score, "Points", new Object[0]));
        }
        this.v = T5(this.v, "un2", kybVar);
    }

    public final boolean n3() {
        boolean z = s1(this.k) instanceof fgc;
        fac facVar = this.k;
        return z ? s1(facVar).photo.id == 0 : (s1(facVar) instanceof rfc) && s1(this.k).document.dc_id == 0;
    }

    public final boolean n4() {
        return o4(this.k);
    }

    public final boolean n5() {
        return s1(this.k) instanceof ogc;
    }

    public final int n6() {
        fp9 fp9Var = this.z2;
        if (fp9Var != null) {
            return fp9Var.t();
        }
        Integer num = this.c3;
        if (num != null) {
            return num.intValue();
        }
        if (this.C2 == null) {
            this.c3 = 0;
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.C2.size(); i2++) {
            int i3 = ((w77) this.C2.get(i2)).f;
            w77 w77Var = (w77) this.C2.get(i2);
            i += i3 + (w77Var.N ? w77Var.J : w77Var.w) + ((w77) this.C2.get(i2)).h;
        }
        this.c3 = Integer.valueOf(i);
        return i;
    }

    public final boolean o() {
        mfc s1 = s1(this.k);
        if (!(s1 instanceof kgc) || z3(this.k)) {
            return false;
        }
        kgc kgcVar = (kgc) s1;
        if (kgcVar.todo.list.size() >= gg7.w1(this.K1).r4.P3.f()) {
            return false;
        }
        if (c4()) {
            return true;
        }
        q1d q1dVar = kgcVar.todo;
        return q1dVar.others_can_complete && q1dVar.others_can_append;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:314|(3:315|316|317)|318|(1:320)(12:351|(1:353)|322|323|324|(1:326)(1:348)|327|328|(2:330|(3:332|(5:335|336|(1:341)|338|339)|340))(1:347)|346|(1:345)(5:335|336|(0)|338|339)|340)|321|322|323|324|(0)(0)|327|328|(0)(0)|346|(0)(0)|340) */
    /* JADX WARN: Can't wrap try/catch for region: R(49:198|(1:200)|201|(1:203)(1:485)|204|(1:206)(1:484)|207|(1:209)|(1:211)|(1:483)(1:216)|217|(1:482)(1:224)|225|(4:227|(1:(2:230|231))(1:456)|455|231)(2:457|(1:(5:460|(1:462)(1:468)|463|(1:465)(1:467)|466)(7:469|(1:471)(1:481)|472|(1:474)(1:480)|475|(1:477)(1:479)|478)))|232|(2:234|(1:236)(2:450|(1:452)(1:453)))(1:454)|237|(1:239)(2:446|(1:448)(30:449|241|(6:243|(1:423)(7:249|(1:251)(1:422)|252|(1:254)(1:421)|255|(1:257)(1:420)|258)|259|260|(2:262|(2:264|(2:266|(1:268))(1:269))(1:270))|271)(3:424|(2:426|427)(8:428|429|430|(1:441)(1:434)|435|(1:437)(1:440)|438|439)|385)|272|273|274|(1:278)|279|280|281|282|(1:284)(19:409|(1:411)|286|(1:288)|289|(1:291)|292|(3:294|(7:296|297|298|299|300|302|303)|309)|310|(6:312|(17:314|315|316|317|318|(1:320)(12:351|(1:353)|322|323|324|(1:326)(1:348)|327|328|(2:330|(3:332|(5:335|336|(1:341)|338|339)|340))(1:347)|346|(1:345)(5:335|336|(0)|338|339)|340)|321|322|323|324|(0)(0)|327|328|(0)(0)|346|(0)(0)|340)|356|357|(1:(1:360))(2:(1:394)|395)|361)(3:396|(5:398|(1:400)(1:407)|401|(1:403)(1:406)|404)(1:408)|405)|362|(1:364)(2:386|(3:388|(1:390)(1:392)|391))|365|(1:369)|370|(5:374|(1:376)(4:380|(1:382)|378|379)|377|378|379)|383|384|385)|285|286|(0)|289|(0)|292|(0)|310|(0)(0)|362|(0)(0)|365|(2:367|369)|370|(6:372|374|(0)(0)|377|378|379)|383|384|385))|240|241|(0)(0)|272|273|274|(2:276|278)|279|280|281|282|(0)(0)|285|286|(0)|289|(0)|292|(0)|310|(0)(0)|362|(0)(0)|365|(0)|370|(0)|383|384|385|196) */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01fa, code lost:
    
        if (r6.contains(ecf.I(r34)) != false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x06fe, code lost:
    
        r2 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x065e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x065f, code lost:
    
        qe4.g(r0, true);
        r0 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x0649, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x064a, code lost:
    
        if (r3 == 0) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x064c, code lost:
    
        r34.y2 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x0650, code lost:
    
        qe4.g(r0, true);
        r8 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x013a, code lost:
    
        if (r9.length <= 0) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x034a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0747 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0753 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0753 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0732  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x07e8  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0817  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0832  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x07ef  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0876  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x03c7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:528:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void o0(s8d s8dVar) {
        boolean z;
        int M;
        boolean z2;
        float f;
        CharSequence charSequence;
        int i;
        int M2;
        boolean z4;
        boolean z5;
        int ceil;
        ArrayList arrayList;
        StaticLayout staticLayout;
        int i2;
        int i3;
        int i4;
        boolean z6;
        boolean z7;
        TextPaint textPaint;
        int i5;
        int c;
        ArrayList arrayList2;
        CharSequence charSequence2;
        TextPaint textPaint2;
        boolean z8;
        int lineCount;
        int c2;
        int ceil2;
        int i6;
        int ceil3;
        int i7;
        int i8;
        int max;
        int c3;
        float f2;
        int c4;
        float f3;
        TextPaint textPaint3;
        float f4;
        boolean z9;
        int i9;
        int i10;
        float lineLeft;
        boolean z10;
        CharSequence charSequence3;
        View view;
        int i11 = this.D;
        if (i11 == 36) {
            int q1 = q1();
            fp9 fp9Var = this.z2;
            if (fp9Var == null || (this.k != null && fp9Var.K(H0(), q1))) {
                fp9 fp9Var2 = this.z2;
                this.z2 = new fp9(this, q1, fp9Var2);
                if (fp9Var2 == null || (view = fp9Var2.Q) == null) {
                    return;
                }
                fp9Var2.f(view);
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
        fac facVar = this.k;
        boolean z11 = false;
        boolean z12 = facVar != null && facVar.noforwards;
        int i12 = this.K1;
        if (!z12) {
            z12 = gg7.w1(i12).I2(E0(facVar));
        }
        this.C2 = new ArrayList();
        this.w2 = 0;
        CharSequence charSequence4 = this.v;
        this.D2 = (charSequence4 instanceof Spanned) && ((qk2[]) ((Spanned) charSequence4).getSpans(0, charSequence4.length(), qk2.class)).length > 0;
        CharSequence charSequence5 = this.v;
        this.H2 = (charSequence5 instanceof Spanned) && ((p69[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), p69.class)).length > 0;
        this.I2 = false;
        this.J2 = false;
        CharSequence a = tq4.a(this.v, true);
        this.v = a;
        if (a instanceof Spanned) {
            Spanned spanned = (Spanned) a;
            q69[] q69VarArr = (q69[]) spanned.getSpans(0, spanned.length(), q69.class);
            for (q69 q69Var : q69VarArr) {
                q69Var.b = false;
            }
            this.I2 = q69VarArr.length == 1 && spanned.getSpanStart(q69VarArr[0]) == 0 && spanned.getSpanEnd(q69VarArr[0]) == spanned.length();
            qk2[] qk2VarArr = (qk2[]) spanned.getSpans(0, spanned.length(), qk2.class);
            this.J2 = qk2VarArr.length == 1 && spanned.getSpanStart(qk2VarArr[0]) == 0 && spanned.getSpanEnd(qk2VarArr[0]) == spanned.length();
        }
        if (this.Z1) {
            CharSequence charSequence6 = this.v;
            if ((charSequence6 instanceof Spannable) && (r9 = (jr0[]) ((Spannable) charSequence6).getSpans(0, charSequence6.length(), jr0.class)) != null) {
                charSequence3 = charSequence6;
            }
            SpannableStringBuilder spannableStringBuilder = charSequence6 instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence6 : new SpannableStringBuilder(charSequence6);
            yef yefVar = new yef(true);
            yefVar.b(-1);
            yefVar.d();
            jr0 jr0Var = new jr0(1, yefVar);
            jr0Var.a(ave.Pc);
            jr0Var.n = -pm.M(10.0f);
            spannableStringBuilder.append((CharSequence) " _");
            spannableStringBuilder.setSpan(jr0Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            charSequence3 = spannableStringBuilder;
            this.v = charSequence3;
        }
        if (l2() >= 0 && !(this.v instanceof Spannable)) {
            this.v = new SpannableStringBuilder(this.v);
        }
        CharSequence charSequence7 = this.v;
        int l2 = l2();
        int i13 = ihf.b;
        if (charSequence7 instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence7;
            for (ihf ihfVar : (ihf[]) spannable.getSpans(0, spannable.length(), ihf.class)) {
                spannable.removeSpan(ihfVar);
            }
            if (l2 >= 0 && l2 < spannable.length()) {
                spannable.setSpan(new ihf(), l2, spannable.length(), 33);
            }
        }
        int q12 = q1();
        boolean z13 = oia.B0 && !c4();
        try {
            if (l2() < 0) {
                if (this.M2) {
                    HashSet hashSet = gg7.w1(i12).o4.O;
                    if (!hashSet.isEmpty()) {
                    }
                }
                z = false;
                if (this.I2) {
                    if (this.J2) {
                        M = pm.M(15.0f);
                    }
                    int i14 = q12;
                    TextPaint textPaint4 = s1(this.k) instanceof wfc ? ave.r2 : ave.i2;
                    CharSequence charSequence8 = this.v;
                    byte b = 4;
                    StaticLayout v5 = v5(charSequence8, textPaint4, i14, 1.0f, this.R1 >= 4 ? -1.0f : 0.0f, this.P1 > 0, Layout.Alignment.ALIGN_NORMAL, z);
                    if (this.k2) {
                        int i15 = this.D != 0 ? L2() ? 7 : 12 : 22;
                        if (n5()) {
                            i15 -= 8;
                        }
                        if (v5.getLineCount() > i15) {
                            String M0 = rf6.M0(2131745902, null);
                            f = 0.0f;
                            boolean z14 = true;
                            z2 = z12;
                            int ceil4 = (int) Math.ceil(textPaint4.measureText("… ".concat(M0)) + pm.M(1.0f));
                            int i16 = 0;
                            float f5 = 0.0f;
                            while (true) {
                                z10 = z14;
                                if (i16 >= i15) {
                                    break;
                                }
                                f5 = Math.max(f5, v5.getLineRight(i16));
                                i16++;
                                z14 = z10;
                            }
                            int i17 = i15 - 1;
                            int lineStart = v5.getLineStart(i17);
                            int lineEnd = v5.getLineEnd(i17) - 1;
                            while (lineEnd >= lineStart && v5.getPrimaryHorizontal(lineEnd) >= f5 - ceil4) {
                                lineEnd--;
                            }
                            while (lineEnd >= lineStart && !Character.isWhitespace(charSequence8.charAt(lineEnd))) {
                                lineEnd--;
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(charSequence8.subSequence(0, lineEnd)).append((CharSequence) "… ").append((CharSequence) M0);
                            append.setSpan(new ul2(b), append.length() - M0.length(), append.length(), 33);
                            try {
                                v5 = v5(append, textPaint4, i14, 1.0f, this.R1 >= 4 ? -1.0f : 0.0f, this.P1 > 0 ? z10 : false, Layout.Alignment.ALIGN_NORMAL, z);
                                charSequence = append;
                                if (!this.I2) {
                                    M2 = pm.M(32.0f);
                                } else {
                                    if (!this.J2) {
                                        i = i14;
                                        int lineCount2 = v5.getLineCount();
                                        int i18 = this.R1;
                                        int i19 = i18 >= 50 ? 5 : 10;
                                        z4 = Build.VERSION.SDK_INT < 24 && i18 < 50;
                                        if (z4) {
                                            z5 = z13;
                                            ceil = 1;
                                        } else {
                                            z5 = z13;
                                            ceil = (int) Math.ceil(lineCount2 / i19);
                                        }
                                        arrayList = new ArrayList();
                                        if (!(charSequence instanceof Spanned) && (this.H2 || this.D2)) {
                                            S((Spanned) charSequence, arrayList);
                                        } else {
                                            if (!z4 || ceil == 1) {
                                                staticLayout = v5;
                                                z11 = false;
                                                arrayList.add(new y77(0, staticLayout.getText().length()));
                                                int size = arrayList.size();
                                                this.F2 = z11;
                                                this.G2 = z11;
                                                this.K2 = z11;
                                                this.I2 = z11;
                                                this.J2 = z11;
                                                i4 = 0;
                                                CharSequence charSequence9 = charSequence;
                                                while (i4 < arrayList.size()) {
                                                    w77 w77Var = new w77();
                                                    y77 y77Var = (y77) arrayList.get(i4);
                                                    boolean z15 = y77Var.d;
                                                    int i20 = y77Var.a;
                                                    int i21 = y77Var.b;
                                                    String str = y77Var.f;
                                                    w77Var.L = z15;
                                                    w77Var.M = y77Var.c;
                                                    boolean z16 = y77Var.e;
                                                    w77Var.N = z16;
                                                    if (z16) {
                                                        w77Var.I = this;
                                                    }
                                                    w77Var.c = i4;
                                                    w77Var.a = i4 == 0;
                                                    boolean z17 = i4 == arrayList.size() - 1;
                                                    w77Var.b = z17;
                                                    boolean z18 = w77Var.a;
                                                    if (z18) {
                                                        this.F2 = w77Var.L;
                                                    }
                                                    if (z17) {
                                                        this.K2 = w77Var.M;
                                                        this.G2 = w77Var.L;
                                                    }
                                                    this.I2 = z18 && z17 && w77Var.M;
                                                    this.J2 = z18 && z17 && !w77Var.M && w77Var.L;
                                                    float f6 = 8.0f;
                                                    if (w77Var.M) {
                                                        if (!z18) {
                                                            f6 = 6.0f;
                                                        } else if (z17) {
                                                            int M3 = pm.M(6.0f);
                                                            w77Var.h = M3;
                                                            w77Var.f = M3;
                                                            z7 = z2;
                                                        }
                                                        w77Var.f = pm.M(f6);
                                                        w77Var.h = pm.M(7.0f);
                                                        z7 = z2;
                                                    } else {
                                                        z7 = z2;
                                                        if (w77Var.L) {
                                                            if (z5) {
                                                                w77Var.r(str, z7);
                                                                w77Var.f = w77Var.i() + (w77Var.a ? 0 : pm.M(8.0f));
                                                                w77Var.h = pm.M(12.0f) + (w77Var.b ? 0 : pm.M(8.0f));
                                                            } else {
                                                                w77Var.q(i21 - i20, str, z7);
                                                                w77Var.f = pm.M(4.0f) + w77Var.Q + (w77Var.a ? 0 : pm.M(5.0f));
                                                                w77Var.h = pm.M(4.0f) + (w77Var.b ? 0 : pm.M(7.0f)) + (w77Var.R ? pm.M(38.0f) : 0);
                                                            }
                                                        }
                                                    }
                                                    if (w77Var.L) {
                                                        int i22 = i21 - i20;
                                                        textPaint = i22 > 220 ? ave.l2 : i22 > 80 ? ave.k2 : ave.j2;
                                                    } else {
                                                        textPaint = textPaint4;
                                                    }
                                                    CharSequence subSequence = charSequence9.subSequence(i20, i21);
                                                    if (w77Var.M) {
                                                        c = pm.M(24.0f);
                                                    } else if (w77Var.L) {
                                                        c = w77Var.c();
                                                    } else {
                                                        i5 = i;
                                                        int i23 = i5;
                                                        if (size != 1) {
                                                            if (w77Var.L && !w77Var.M && (staticLayout.getText() instanceof Spannable)) {
                                                                SpannableString b2 = !TextUtils.isEmpty(str) ? tk2.b(subSequence.toString(), str) : new SpannableString(subSequence.toString());
                                                                w77Var.s = i23;
                                                                staticLayout = w5(b2, textPaint, i23, this.R1 >= 4 ? -1.0f : f, this.P1 > 0);
                                                                i14 = i23;
                                                            } else {
                                                                w77Var.s = i14;
                                                            }
                                                            StaticLayout staticLayout2 = staticLayout;
                                                            w77Var.e = staticLayout2;
                                                            w77Var.n = 0;
                                                            w77Var.r = staticLayout2.getText().length();
                                                            w77Var.w = staticLayout2.getHeight();
                                                            w77Var.J = (int) Math.min(textPaint4.getTextSize() * 1.4f * 3.0f, w77Var.w);
                                                            int i24 = this.P1;
                                                            if (i24 != 0) {
                                                                if (i24 == 1) {
                                                                    w77Var.f -= pm.M(5.3f);
                                                                } else if (i24 == 2) {
                                                                    w77Var.f -= pm.M(4.5f);
                                                                } else if (i24 == 3) {
                                                                    w77Var.f -= pm.M(4.2f);
                                                                }
                                                            }
                                                            staticLayout = staticLayout2;
                                                        } else {
                                                            if (i21 < i20) {
                                                                z2 = z7;
                                                                arrayList2 = arrayList;
                                                                charSequence2 = charSequence9;
                                                                textPaint2 = textPaint4;
                                                                z8 = z5;
                                                            } else {
                                                                w77Var.n = i20;
                                                                w77Var.r = i21;
                                                                try {
                                                                    SpannableString valueOf = (!w77Var.L || w77Var.M) ? SpannableString.valueOf(subSequence) : tk2.b(subSequence.toString(), str);
                                                                    w77Var.s = i23;
                                                                    StaticLayout w5 = w5(valueOf, textPaint, i23, this.R1 >= 4 ? -1.0f : f, false);
                                                                    w77Var.e = w5;
                                                                    w77Var.w = w5.getHeight();
                                                                    w77Var.J = (int) Math.min(textPaint4.getTextSize() * 1.4f * 3.0f, w77Var.w);
                                                                } catch (Exception e) {
                                                                    z2 = z7;
                                                                    arrayList2 = arrayList;
                                                                    charSequence2 = charSequence9;
                                                                    textPaint2 = textPaint4;
                                                                    z8 = z5;
                                                                    qe4.g(e, true);
                                                                }
                                                            }
                                                            i4++;
                                                            charSequence9 = charSequence2;
                                                            arrayList = arrayList2;
                                                            textPaint4 = textPaint2;
                                                            z5 = z8;
                                                        }
                                                        this.C2.add(w77Var);
                                                        lineCount = w77Var.e.getLineCount();
                                                        lineLeft = w77Var.e.getLineLeft(lineCount - 1);
                                                        if (i4 == 0 && lineLeft >= f) {
                                                            this.y2 = lineLeft;
                                                        }
                                                        float f7 = lineLeft;
                                                        float f8 = w77Var.e.getLineWidth(lineCount - 1);
                                                        if (w77Var.M) {
                                                            if (w77Var.L) {
                                                                c2 = w77Var.c();
                                                            }
                                                            ceil2 = (int) Math.ceil(f8);
                                                            if (ceil2 > i + 80) {
                                                                ceil2 = i;
                                                            }
                                                            i6 = size - 1;
                                                            if (i4 == i6) {
                                                                this.v2 = ceil2;
                                                            }
                                                            float f9 = ceil2;
                                                            z2 = z7;
                                                            arrayList2 = arrayList;
                                                            charSequence2 = charSequence9;
                                                            ceil3 = (int) Math.ceil(Math.max(0.0f, f7) + f9);
                                                            if (w77Var.M) {
                                                                w77Var.H = 0.0f;
                                                                int i25 = 0;
                                                                while (i25 < lineCount) {
                                                                    try {
                                                                        i10 = ceil2;
                                                                        try {
                                                                            w77Var.H = Math.max(w77Var.H, w77Var.e.getLineRight(i25));
                                                                        } catch (Exception unused) {
                                                                            w77Var.H = this.w2;
                                                                            i25++;
                                                                            ceil2 = i10;
                                                                        }
                                                                    } catch (Exception unused2) {
                                                                        i10 = ceil2;
                                                                    }
                                                                    i25++;
                                                                    ceil2 = i10;
                                                                }
                                                            }
                                                            int i26 = ceil2;
                                                            if (lineCount > 1) {
                                                                int i27 = ceil3;
                                                                int i28 = i26;
                                                                int i29 = 0;
                                                                float f10 = 0.0f;
                                                                float f11 = 0.0f;
                                                                boolean z19 = false;
                                                                while (i29 < lineCount) {
                                                                    int i30 = lineCount;
                                                                    try {
                                                                        f2 = w77Var.e.getLineWidth(i29);
                                                                    } catch (Exception unused3) {
                                                                        f2 = 0.0f;
                                                                    }
                                                                    if (w77Var.M) {
                                                                        c4 = pm.M(32.0f);
                                                                    } else {
                                                                        if (w77Var.L) {
                                                                            c4 = w77Var.c();
                                                                        }
                                                                        float f12 = w77Var.e.getLineLeft(i29);
                                                                        float f13 = f12;
                                                                        if (f2 <= i + 20) {
                                                                            f3 = i;
                                                                            textPaint3 = textPaint4;
                                                                            f4 = 0.0f;
                                                                        } else {
                                                                            f3 = f2;
                                                                            textPaint3 = textPaint4;
                                                                            f4 = f13;
                                                                        }
                                                                        int i31 = i14;
                                                                        if (f4 > 0.0f) {
                                                                            z9 = z5;
                                                                            if (w77Var.e.getParagraphDirection(i29) != -1) {
                                                                                w77Var.x = (byte) (w77Var.x | 2);
                                                                                i9 = 1;
                                                                                if (z19 && f4 == 0.0f) {
                                                                                    try {
                                                                                        if (w77Var.e.getParagraphDirection(i29) != i9) {
                                                                                        }
                                                                                    } catch (Exception unused4) {
                                                                                    }
                                                                                    z19 = true;
                                                                                }
                                                                                f11 = Math.max(f11, f3);
                                                                                float f14 = f4 + f3;
                                                                                f10 = Math.max(f10, f14);
                                                                                i28 = Math.max(i28, (int) Math.ceil(f3));
                                                                                i27 = Math.max(i27, (int) Math.ceil(f14));
                                                                                i29++;
                                                                                lineCount = i30;
                                                                                textPaint4 = textPaint3;
                                                                                i14 = i31;
                                                                                z5 = z9;
                                                                            }
                                                                        } else {
                                                                            z9 = z5;
                                                                        }
                                                                        this.y2 = Math.min(this.y2, f4);
                                                                        i9 = 1;
                                                                        w77Var.x = (byte) (w77Var.x | 1);
                                                                        this.x2 = true;
                                                                        if (z19) {
                                                                            if (w77Var.e.getParagraphDirection(i29) != i9) {
                                                                            }
                                                                            z19 = true;
                                                                        }
                                                                        f11 = Math.max(f11, f3);
                                                                        float f142 = f4 + f3;
                                                                        f10 = Math.max(f10, f142);
                                                                        i28 = Math.max(i28, (int) Math.ceil(f3));
                                                                        i27 = Math.max(i27, (int) Math.ceil(f142));
                                                                        i29++;
                                                                        lineCount = i30;
                                                                        textPaint4 = textPaint3;
                                                                        i14 = i31;
                                                                        z5 = z9;
                                                                    }
                                                                    f2 += c4;
                                                                    float f122 = w77Var.e.getLineLeft(i29);
                                                                    float f132 = f122;
                                                                    if (f2 <= i + 20) {
                                                                    }
                                                                    int i312 = i14;
                                                                    if (f4 > 0.0f) {
                                                                    }
                                                                    this.y2 = Math.min(this.y2, f4);
                                                                    i9 = 1;
                                                                    w77Var.x = (byte) (w77Var.x | 1);
                                                                    this.x2 = true;
                                                                    if (z19) {
                                                                    }
                                                                    f11 = Math.max(f11, f3);
                                                                    float f1422 = f4 + f3;
                                                                    f10 = Math.max(f10, f1422);
                                                                    i28 = Math.max(i28, (int) Math.ceil(f3));
                                                                    i27 = Math.max(i27, (int) Math.ceil(f1422));
                                                                    i29++;
                                                                    lineCount = i30;
                                                                    textPaint4 = textPaint3;
                                                                    i14 = i312;
                                                                    z5 = z9;
                                                                }
                                                                textPaint2 = textPaint4;
                                                                i7 = i14;
                                                                z8 = z5;
                                                                if (!z19) {
                                                                    if (i4 == i6) {
                                                                        this.v2 = i28;
                                                                    }
                                                                    f10 = f11;
                                                                } else if (i4 == i6) {
                                                                    this.v2 = ceil3;
                                                                }
                                                                max = Math.max(this.w2, (int) Math.ceil(f10));
                                                                this.w2 = max;
                                                                ceil3 = i27;
                                                                f = 0.0f;
                                                            } else {
                                                                textPaint2 = textPaint4;
                                                                i7 = i14;
                                                                z8 = z5;
                                                                f = 0.0f;
                                                                if (f7 > 0.0f) {
                                                                    float min = Math.min(this.y2, f7);
                                                                    this.y2 = min;
                                                                    i8 = min == 0.0f ? (int) (f9 + f7) : i26;
                                                                    this.x2 = size != 1;
                                                                    w77Var.x = (byte) (w77Var.x | 1);
                                                                } else {
                                                                    w77Var.x = (byte) (w77Var.x | 2);
                                                                    i8 = i26;
                                                                }
                                                                max = Math.max(this.w2, Math.min(i, i8));
                                                                this.w2 = max;
                                                            }
                                                            if (w77Var.Y) {
                                                                max = Math.max(max, i);
                                                                this.w2 = max;
                                                            } else {
                                                                ore oreVar = w77Var.P;
                                                                if (oreVar != null) {
                                                                    max = (int) Math.max(max, Math.min(oreVar.c + pm.M(15.0f), w77Var.e == null ? f : r9.getWidth()));
                                                                    this.w2 = max;
                                                                }
                                                            }
                                                            if (!w77Var.Y && w77Var.R) {
                                                                this.w2 = Math.max(max, Math.min(i, w77Var.k()));
                                                            }
                                                            w77Var.y.clear();
                                                            if (!this.N0 && !this.L2) {
                                                                if (w77Var.M) {
                                                                    if (w77Var.L) {
                                                                        c3 = w77Var.c();
                                                                    }
                                                                    ssa.b(null, w77Var.e, -1, ceil3, null, w77Var.y);
                                                                } else {
                                                                    c3 = pm.M(32.0f);
                                                                }
                                                                ceil3 -= c3;
                                                                ssa.b(null, w77Var.e, -1, ceil3, null, w77Var.y);
                                                            }
                                                            i14 = i7;
                                                            i4++;
                                                            charSequence9 = charSequence2;
                                                            arrayList = arrayList2;
                                                            textPaint4 = textPaint2;
                                                            z5 = z8;
                                                        } else {
                                                            c2 = pm.M(32.0f);
                                                        }
                                                        f8 += c2;
                                                        ceil2 = (int) Math.ceil(f8);
                                                        if (ceil2 > i + 80) {
                                                        }
                                                        i6 = size - 1;
                                                        if (i4 == i6) {
                                                        }
                                                        float f92 = ceil2;
                                                        z2 = z7;
                                                        arrayList2 = arrayList;
                                                        charSequence2 = charSequence9;
                                                        ceil3 = (int) Math.ceil(Math.max(0.0f, f7) + f92);
                                                        if (w77Var.M) {
                                                        }
                                                        int i262 = ceil2;
                                                        if (lineCount > 1) {
                                                        }
                                                        if (w77Var.Y) {
                                                        }
                                                        if (!w77Var.Y) {
                                                            this.w2 = Math.max(max, Math.min(i, w77Var.k()));
                                                        }
                                                        w77Var.y.clear();
                                                        if (!this.N0) {
                                                            if (w77Var.M) {
                                                            }
                                                            ceil3 -= c3;
                                                            ssa.b(null, w77Var.e, -1, ceil3, null, w77Var.y);
                                                        }
                                                        i14 = i7;
                                                        i4++;
                                                        charSequence9 = charSequence2;
                                                        arrayList = arrayList2;
                                                        textPaint4 = textPaint2;
                                                        z5 = z8;
                                                    }
                                                    i5 = i - c;
                                                    int i232 = i5;
                                                    if (size != 1) {
                                                    }
                                                    this.C2.add(w77Var);
                                                    lineCount = w77Var.e.getLineCount();
                                                    lineLeft = w77Var.e.getLineLeft(lineCount - 1);
                                                    if (i4 == 0) {
                                                        this.y2 = lineLeft;
                                                    }
                                                    float f72 = lineLeft;
                                                    float f82 = w77Var.e.getLineWidth(lineCount - 1);
                                                    if (w77Var.M) {
                                                    }
                                                    f82 += c2;
                                                    ceil2 = (int) Math.ceil(f82);
                                                    if (ceil2 > i + 80) {
                                                    }
                                                    i6 = size - 1;
                                                    if (i4 == i6) {
                                                    }
                                                    float f922 = ceil2;
                                                    z2 = z7;
                                                    arrayList2 = arrayList;
                                                    charSequence2 = charSequence9;
                                                    ceil3 = (int) Math.ceil(Math.max(0.0f, f72) + f922);
                                                    if (w77Var.M) {
                                                    }
                                                    int i2622 = ceil2;
                                                    if (lineCount > 1) {
                                                    }
                                                    if (w77Var.Y) {
                                                    }
                                                    if (!w77Var.Y) {
                                                    }
                                                    w77Var.y.clear();
                                                    if (!this.N0) {
                                                    }
                                                    i14 = i7;
                                                    i4++;
                                                    charSequence9 = charSequence2;
                                                    arrayList = arrayList2;
                                                    textPaint4 = textPaint2;
                                                    z5 = z8;
                                                }
                                                if (this.D2) {
                                                    if (this.w2 > this.T1 - pm.M(80 + ((!B5() || c4() || this.k.isThreadMessage) ? 0 : 52))) {
                                                        z6 = true;
                                                        this.E2 = z6;
                                                        return;
                                                    }
                                                }
                                                z6 = false;
                                                this.E2 = z6;
                                                return;
                                            }
                                            int i32 = 0;
                                            int i33 = 0;
                                            while (i32 < ceil) {
                                                int min2 = z4 ? lineCount2 : Math.min(i19, lineCount2 - i33);
                                                int lineStart2 = v5.getLineStart(i33);
                                                int i34 = min2 + i33;
                                                int i35 = i32;
                                                int lineEnd2 = v5.getLineEnd(i34 - 1);
                                                StaticLayout staticLayout3 = v5;
                                                int i36 = lineEnd2 - 1;
                                                if (i36 >= 0) {
                                                    i2 = lineEnd2;
                                                    if (i36 < staticLayout3.getText().length() && staticLayout3.getText().charAt(i36) == '\n') {
                                                        i3 = i2 - 1;
                                                        if (i3 < lineStart2) {
                                                            arrayList.add(new y77(lineStart2, i3));
                                                            i33 = i34;
                                                        }
                                                        i32 = i35 + 1;
                                                        v5 = staticLayout3;
                                                        z11 = false;
                                                    }
                                                } else {
                                                    i2 = lineEnd2;
                                                }
                                                i3 = i2;
                                                if (i3 < lineStart2) {
                                                }
                                                i32 = i35 + 1;
                                                v5 = staticLayout3;
                                                z11 = false;
                                            }
                                        }
                                        staticLayout = v5;
                                        int size2 = arrayList.size();
                                        this.F2 = z11;
                                        this.G2 = z11;
                                        this.K2 = z11;
                                        this.I2 = z11;
                                        this.J2 = z11;
                                        i4 = 0;
                                        CharSequence charSequence92 = charSequence;
                                        while (i4 < arrayList.size()) {
                                        }
                                        if (this.D2) {
                                        }
                                        z6 = false;
                                        this.E2 = z6;
                                        return;
                                    }
                                    M2 = pm.M(15.0f);
                                }
                                i = M2 + i14;
                                int lineCount22 = v5.getLineCount();
                                int i182 = this.R1;
                                if (i182 >= 50) {
                                }
                                if (Build.VERSION.SDK_INT < 24) {
                                }
                                if (z4) {
                                }
                                arrayList = new ArrayList();
                                if (!(charSequence instanceof Spanned)) {
                                }
                                if (z4) {
                                }
                                staticLayout = v5;
                                z11 = false;
                                arrayList.add(new y77(0, staticLayout.getText().length()));
                                int size22 = arrayList.size();
                                this.F2 = z11;
                                this.G2 = z11;
                                this.K2 = z11;
                                this.I2 = z11;
                                this.J2 = z11;
                                i4 = 0;
                                CharSequence charSequence922 = charSequence;
                                while (i4 < arrayList.size()) {
                                }
                                if (this.D2) {
                                }
                                z6 = false;
                                this.E2 = z6;
                                return;
                            } catch (Exception e2) {
                                qe4.g(e2, z10);
                                return;
                            }
                        }
                    }
                    z2 = z12;
                    f = 0.0f;
                    charSequence = charSequence8;
                    if (!this.I2) {
                    }
                    i = M2 + i14;
                    int lineCount222 = v5.getLineCount();
                    int i1822 = this.R1;
                    if (i1822 >= 50) {
                    }
                    if (Build.VERSION.SDK_INT < 24) {
                    }
                    if (z4) {
                    }
                    arrayList = new ArrayList();
                    if (!(charSequence instanceof Spanned)) {
                    }
                    if (z4) {
                    }
                    staticLayout = v5;
                    z11 = false;
                    arrayList.add(new y77(0, staticLayout.getText().length()));
                    int size222 = arrayList.size();
                    this.F2 = z11;
                    this.G2 = z11;
                    this.K2 = z11;
                    this.I2 = z11;
                    this.J2 = z11;
                    i4 = 0;
                    CharSequence charSequence9222 = charSequence;
                    while (i4 < arrayList.size()) {
                    }
                    if (this.D2) {
                    }
                    z6 = false;
                    this.E2 = z6;
                    return;
                }
                M = pm.M(32.0f);
                q12 -= M;
                int i142 = q12;
                TextPaint textPaint42 = s1(this.k) instanceof wfc ? ave.r2 : ave.i2;
                CharSequence charSequence82 = this.v;
                byte b3 = 4;
                StaticLayout v52 = v5(charSequence82, textPaint42, i142, 1.0f, this.R1 >= 4 ? -1.0f : 0.0f, this.P1 > 0, Layout.Alignment.ALIGN_NORMAL, z);
                if (this.k2) {
                }
                z2 = z12;
                f = 0.0f;
                charSequence = charSequence82;
                if (!this.I2) {
                }
                i = M2 + i142;
                int lineCount2222 = v52.getLineCount();
                int i18222 = this.R1;
                if (i18222 >= 50) {
                }
                if (Build.VERSION.SDK_INT < 24) {
                }
                if (z4) {
                }
                arrayList = new ArrayList();
                if (!(charSequence instanceof Spanned)) {
                }
                if (z4) {
                }
                staticLayout = v52;
                z11 = false;
                arrayList.add(new y77(0, staticLayout.getText().length()));
                int size2222 = arrayList.size();
                this.F2 = z11;
                this.G2 = z11;
                this.K2 = z11;
                this.I2 = z11;
                this.J2 = z11;
                i4 = 0;
                CharSequence charSequence92222 = charSequence;
                while (i4 < arrayList.size()) {
                }
                if (this.D2) {
                }
                z6 = false;
                this.E2 = z6;
                return;
            }
            byte b32 = 4;
            StaticLayout v522 = v5(charSequence82, textPaint42, i142, 1.0f, this.R1 >= 4 ? -1.0f : 0.0f, this.P1 > 0, Layout.Alignment.ALIGN_NORMAL, z);
            if (this.k2) {
            }
            z2 = z12;
            f = 0.0f;
            charSequence = charSequence82;
            if (!this.I2) {
            }
            i = M2 + i142;
            int lineCount22222 = v522.getLineCount();
            int i182222 = this.R1;
            if (i182222 >= 50) {
            }
            if (Build.VERSION.SDK_INT < 24) {
            }
            if (z4) {
            }
            arrayList = new ArrayList();
            if (!(charSequence instanceof Spanned)) {
            }
            if (z4) {
            }
            staticLayout = v522;
            z11 = false;
            arrayList.add(new y77(0, staticLayout.getText().length()));
            int size22222 = arrayList.size();
            this.F2 = z11;
            this.G2 = z11;
            this.K2 = z11;
            this.I2 = z11;
            this.J2 = z11;
            i4 = 0;
            CharSequence charSequence922222 = charSequence;
            while (i4 < arrayList.size()) {
            }
            if (this.D2) {
            }
            z6 = false;
            this.E2 = z6;
            return;
        } catch (Exception e3) {
            qe4.g(e3, true);
            return;
        }
        z = true;
        if (this.I2) {
        }
        q12 -= M;
        int i1422 = q12;
        TextPaint textPaint422 = s1(this.k) instanceof wfc ? ave.r2 : ave.i2;
        CharSequence charSequence822 = this.v;
    }

    public final boolean o3() {
        mfc mfcVar;
        tcd tcdVar;
        mfc mfcVar2;
        Boolean bool = this.X2;
        fac facVar = this.k;
        boolean z = false;
        if (bool != null) {
            return (facVar == null || (mfcVar2 = facVar.media) == null || mfcVar2.webpage == null || !bool.booleanValue()) ? false : true;
        }
        if (facVar != null && (mfcVar = facVar.media) != null && (tcdVar = mfcVar.webpage) != null && !TextUtils.isEmpty(n7g.e(tcdVar.url))) {
            z = true;
        }
        this.X2 = Boolean.valueOf(z);
        return z;
    }

    public final boolean o5() {
        return (!(s1(this.k) instanceof ogc) || s1(this.k).webpage.document == null || G3(s1(this.k).webpage.document, false)) ? false : true;
    }

    public final void o6() {
        boolean z = !this.i1;
        SharedPreferences.Editor edit = gg7.w1(this.K1).d4.edit();
        String str = "c" + E0(this.k) + "_rec";
        this.i1 = z;
        edit.putBoolean(str, z).apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0() {
        boolean z;
        int i;
        zcd zcdVar;
        e0d e0dVar;
        if (this.y != null) {
            return;
        }
        tcd tcdVar = this.k3;
        if (tcdVar == null) {
            tcdVar = s1(this.k) instanceof ogc ? ((ogc) s1(this.k)).webpage : null;
        }
        if (tcdVar != null) {
            for (int i2 = 0; i2 < tcdVar.attributes.size(); i2++) {
                ucd ucdVar = tcdVar.attributes.get(i2);
                if ((ucdVar instanceof zcd) && (e0dVar = (zcdVar = (zcd) ucdVar).storyItem) != null && e0dVar.caption != null) {
                    this.y = new SpannableStringBuilder(zcdVar.storyItem.caption);
                    this.B1 = zcdVar.storyItem.entities;
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (this.y == null) {
            if ((s1(this.k) instanceof ogc) && (s1(this.k).webpage instanceof edd) && s1(this.k).webpage.description != null) {
                this.y = Spannable.Factory.getInstance().newSpannable(s1(this.k).webpage.description);
                String str = s1(this.k).webpage.site_name;
                if (str != null) {
                    str = str.toLowerCase();
                }
                i = "instagram".equals(str) ? 1 : "twitter".equals(str) ? 2 : 0;
                if (TextUtils.isEmpty(this.y)) {
                    if (N(this.y)) {
                        try {
                            pm.c((Spannable) this.y, 1, false, true);
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                    }
                    CharSequence m = wx3.m(this.y, ave.i2.getFontMetricsInt(), false, null, 0);
                    this.y = m;
                    ArrayList arrayList = this.B1;
                    if (arrayList != null) {
                        b(m, arrayList, b4(), z, false, !z, 0);
                        Q5(this.y, this.B1, ave.i2.getFontMetricsInt(), false);
                    }
                    if (i != 0) {
                        if (!(this.y instanceof Spannable)) {
                            this.y = new SpannableStringBuilder(this.y);
                        }
                        h(c4(), this.y, false, i, 0, false);
                        return;
                    }
                    return;
                }
                return;
            }
            if ((s1(this.k) instanceof wfc) && s1(this.k).game.description != null) {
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
        fp9 fp9Var = this.z2;
        if (fp9Var == null) {
            return this.v2;
        }
        ArrayList arrayList = fp9Var.h;
        ArrayList arrayList2 = fp9Var.g;
        if (arrayList2.isEmpty() || fp9Var.d || fp9Var.H()) {
            return fp9Var.C;
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((yn9) obj).b >= arrayList2.size() - 1) {
                    return fp9Var.C;
                }
            }
        }
        bo9 bo9Var = (bo9) c50.g(1, arrayList2);
        return bo9Var.w() ? fp9Var.C : bo9Var.K();
    }

    public final tad p2() {
        qvb V1;
        if (u4() && (V1 = V1(I0())) != null) {
            return V1.display_metadata;
        }
        return null;
    }

    public final boolean p3() {
        return q3(this.k);
    }

    public final boolean p4() {
        if (this.D != 17) {
            return false;
        }
        mfc s1 = s1(this.k);
        if (s1 instanceof hgc) {
            return ((hgc) s1).poll.quiz;
        }
        return false;
    }

    public final boolean p5() {
        fac facVar = this.k;
        return q3(facVar) && facVar.ephemeralAnchorMsgId != 0;
    }

    public final boolean q() {
        mfc s1 = s1(this.k);
        if ((s1 instanceof kgc) && !z3(this.k)) {
            return c4() || ((kgc) s1).todo.others_can_complete;
        }
        return false;
    }

    public final void q0(s8d s8dVar, boolean z) {
        String str;
        String a0;
        if (s8dVar == null) {
            s8dVar = gg7.w1(this.K1).b2(Long.valueOf(E0(this.k)));
        }
        String k = s8dVar != null ? iif.k(s8dVar, true) : "";
        try {
            if ("XTR".equals(this.k.action.currency)) {
                str = "XTR " + this.k.action.total_amount;
            } else {
                rf6 D0 = rf6.D0();
                gac gacVar = this.k.action;
                str = D0.p(gacVar.total_amount, gacVar.currency);
            }
        } catch (Exception e) {
            qe4.g(e, true);
            str = "<error>";
        }
        z77 z77Var = this.C;
        if (z77Var == null || !(r1(z77Var) instanceof TLRPC.TL_messageMediaInvoice)) {
            gac gacVar2 = this.k.action;
            int i = gacVar2.subscription_until_date;
            if (i != 0) {
                long j = i;
                if (z) {
                    a0 = rf6.a0(null, null, 2131746897, k, str, rf6.x(j, false));
                    this.v = a0;
                } else {
                    a0 = rf6.a0(null, null, 2131746891, str, k, rf6.x(j, false));
                    this.v = a0;
                }
            } else if (!gacVar2.recurring_init || z) {
                a0 = rf6.a0(null, null, 2131746895, str, k);
                this.v = a0;
            } else {
                a0 = rf6.a0(null, null, 2131746894, str, k);
                this.v = a0;
            }
        } else {
            gac gacVar3 = this.k.action;
            if (gacVar3.subscription_until_date != 0) {
                z77 z77Var2 = this.C;
                if (z) {
                    a0 = rf6.a0(null, null, 2131746896, k, str, r1(z77Var2).title, rf6.x(this.k.action.subscription_until_date, false));
                    this.v = a0;
                } else {
                    a0 = rf6.a0(null, null, 2131746892, str, k, r1(z77Var2).title, rf6.x(this.k.action.subscription_until_date, false));
                    this.v = a0;
                }
            } else if (!gacVar3.recurring_init || z) {
                a0 = rf6.a0(null, null, 2131746898, str, k, r1(this.C).title);
                this.v = a0;
            } else {
                a0 = rf6.a0(null, null, 2131746893, str, k, r1(this.C).title);
                this.v = a0;
            }
        }
        this.v = n2b.c1(a0);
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
        if (!pm.S1() || this.T == 0) {
            this.T1 = F1();
        } else {
            this.T1 = pm.M(530.0f);
        }
        this.U1 = pm.p;
        TextPaint textPaint = ave.i2;
        this.X1 = textPaint != null ? textPaint.getTextSize() : 0.0f;
        this.V1 = oia.B0;
        this.W1 = A0();
        boolean z = this.V1 && !c4();
        int M4 = this.Y2 ? pm.M(71.0f) : 0;
        if (this.D2 && !this.o2) {
            M = this.T1 - pm.M(60.0f);
            if (z) {
                M = zo6.A(24.0f, this.T1, M4) - A0();
                M3 = B0() << 1;
            } else if (this.Y2) {
                M3 = pm.M(64.0f);
            } else if (B5() && !c4() && !this.k.isThreadMessage) {
                M3 = pm.M(52.0f);
            }
            M -= M3;
        } else if ((s1(this.k) instanceof ogc) && s1(this.k).webpage != null && "telegram_background".equals(s1(this.k).webpage.type)) {
            try {
                parse = Uri.parse(s1(this.k).webpage.url);
                lastPathSegment = parse.getLastPathSegment();
            } catch (Exception unused) {
            }
            if (parse.getQueryParameter("bg_color") != null) {
                M = pm.M(220.0f);
            } else {
                if (lastPathSegment.length() == 6 || (lastPathSegment.length() == 13 && lastPathSegment.charAt(6) == '-')) {
                    M = pm.M(200.0f);
                }
                M = 0;
            }
        } else {
            if (s1(this.k) != null && s1(this.k).webpage != null && !s1(this.k).webpage.attributes.isEmpty()) {
                int size = s1(this.k).webpage.attributes.size();
                loop0: for (int i = 0; i < size; i++) {
                    ucd ucdVar = s1(this.k).webpage.attributes.get(i);
                    if (ucdVar instanceof bdd) {
                        bdd bddVar = (bdd) ucdVar;
                        ArrayList<TLRPC.Document> arrayList = bddVar.documents;
                        int size2 = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size2) {
                                if ("application/x-tgtheme-android".equals(arrayList.get(i2).mime_type)) {
                                    break loop0;
                                }
                                i2++;
                            } else if (bddVar.settings != null) {
                            }
                        }
                        M = pm.M(200.0f);
                        break loop0;
                    }
                }
            }
            M = 0;
        }
        if (M == 0) {
            if (z) {
                int A = (zo6.A(24.0f, this.T1, M4) - A0()) - (B0() << 1);
                M = s1(this.k) instanceof wfc ? A - pm.M(10.0f) : A;
            } else {
                boolean B5 = B5();
                int M5 = this.T1 - pm.M(this.D == 36 ? 40.0f : 80.0f);
                if (this.Y2) {
                    M2 = pm.M(this.D == 36 ? 75.0f : 64.0f);
                } else {
                    if (B5 && !c4() && !this.k.isThreadMessage) {
                        M2 = pm.M(52.0f);
                    }
                    if (E5() && (this.o2 || !c4())) {
                        M5 -= pm.M((this.o2 || !c4()) ? 14.0f : 40.0f);
                    }
                    M = !(s1(this.k) instanceof wfc) ? M5 - pm.M(10.0f) : M5;
                }
                M5 -= M2;
                if (E5()) {
                    M5 -= pm.M((this.o2 || !c4()) ? 14.0f : 40.0f);
                }
                if (!(s1(this.k) instanceof wfc)) {
                }
            }
        }
        int i3 = this.P1;
        if (i3 < 1) {
            return M;
        }
        int i4 = this.R1;
        if (i4 <= 100) {
            return i3 - i4 < (oia.o() < 2 ? 50 : 100) ? (N2() || z3(this.k)) ? Math.min(M, (int) (this.T1 * 0.65f)) : M : M;
        }
        return M;
    }

    public final int q2() {
        String str;
        Integer num = this.t3;
        if (num != null) {
            return num.intValue();
        }
        if (!Z4(this.k)) {
            this.t3 = -1;
            return -1;
        }
        mfc r1 = r1(this);
        int i = r1.video_timestamp;
        if (i != 0) {
            return i;
        }
        tcd tcdVar = r1.webpage;
        if (tcdVar != null && (str = tcdVar.url) != null) {
            try {
                int V = LaunchActivity.V(Uri.parse(str));
                this.t3 = Integer.valueOf(V);
                return V;
            } catch (Exception unused) {
            }
        }
        this.t3 = -1;
        return -1;
    }

    public final boolean q4() {
        return (m3() || E4() || !D4() || q3(this.k) || u3() || !z()) ? false : true;
    }

    public final boolean q5() {
        return r5(this.k);
    }

    public final void q6() {
        int i = this.K1;
        r6(gg7.w1(i).d, gg7.w1(i).b, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [s8d] */
    /* JADX WARN: Type inference failed for: r10v1, types: [s8d] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    public final void r0(iqb iqbVar, s8d s8dVar) {
        boolean z;
        if (s8dVar == 0 && iqbVar == null) {
            boolean D3 = D3();
            int i = this.K1;
            s8dVar = s8dVar;
            if (D3) {
                s8dVar = gg7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
            }
            if (s8dVar == 0) {
                bnc bncVar = this.k.peer_id;
                if (bncVar instanceof snc) {
                    iqbVar = gg7.w1(i).O0(Long.valueOf(this.k.peer_id.channel_id));
                } else if (bncVar instanceof unc) {
                    iqbVar = gg7.w1(i).O0(Long.valueOf(this.k.peer_id.chat_id));
                }
            }
        }
        z77 z77Var = this.C;
        if (z77Var != null) {
            fac facVar = z77Var.k;
            if (!(facVar instanceof uhc) && !(facVar.action instanceof bcc)) {
                if (z77Var.W3()) {
                    String M0 = rf6.M0(2131754587, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M0, "un1", iqbVar);
                    return;
                }
                if (Z4(this.C.k)) {
                    String M02 = rf6.M0(2131754579, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M02, "un1", iqbVar);
                    return;
                }
                if (H3(this.C.k)) {
                    String M03 = rf6.M0(2131754588, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M03, "un1", iqbVar);
                    return;
                }
                if (f5(this.C.k)) {
                    String M04 = rf6.M0(2131754578, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M04, "un1", iqbVar);
                    return;
                }
                if (this.C.u4()) {
                    String M05 = rf6.M0(2131754582, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M05, "un1", iqbVar);
                    return;
                }
                if ((this.C.G4() || this.C.V2()) && !this.C.S2()) {
                    String M06 = rf6.M0(2131754581, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M06, "un1", iqbVar);
                    return;
                }
                if (r1(this.C) instanceof rfc) {
                    String M07 = rf6.M0(2131754592, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M07, "un1", iqbVar);
                    return;
                }
                if (r1(this.C) instanceof xfc) {
                    String M08 = rf6.M0(2131754590, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M08, "un1", iqbVar);
                    return;
                }
                if (r1(this.C) instanceof yfc) {
                    String M09 = rf6.M0(2131754589, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M09, "un1", iqbVar);
                    return;
                }
                if (r1(this.C) instanceof nfc) {
                    String M010 = rf6.M0(2131754593, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M010, "un1", iqbVar);
                    return;
                }
                boolean z2 = r1(this.C) instanceof hgc;
                z77 z77Var2 = this.C;
                if (z2) {
                    if (((hgc) r1(z77Var2)).poll.quiz) {
                        String M011 = rf6.M0(2131754583, null);
                        if (s8dVar != 0) {
                            iqbVar = s8dVar;
                        }
                        this.v = T5(M011, "un1", iqbVar);
                        return;
                    }
                    String M012 = rf6.M0(2131754584, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M012, "un1", iqbVar);
                    return;
                }
                if (r1(z77Var2) instanceof fgc) {
                    String M013 = rf6.M0(2131754585, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M013, "un1", iqbVar);
                    return;
                }
                boolean z4 = r1(this.C) instanceof egc;
                z77 z77Var3 = this.C;
                if (z4) {
                    this.v = rf6.G((int) ((egc) r1(z77Var3)).stars_amount, "NotificationPinnedPaidMedia", iqbVar != null ? iqbVar.title : iif.r(s8dVar));
                    return;
                }
                boolean z5 = r1(z77Var3) instanceof wfc;
                z77 z77Var4 = this.C;
                if (z5) {
                    String a0 = rf6.a0("ActionPinnedGame", null, 2131754591, "🎮 " + r1(z77Var4).game.title);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    CharSequence T5 = T5(a0, "un1", iqbVar);
                    this.v = T5;
                    this.v = wx3.m(T5, ave.i2.getFontMetricsInt(), false, null, 0);
                    return;
                }
                CharSequence charSequence = z77Var4.v;
                if (charSequence == null || charSequence.length() <= 0) {
                    String M014 = rf6.M0(2131754586, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M014, "un1", iqbVar);
                    return;
                }
                CharSequence cloneSpans = pn.cloneSpans(this.C.v);
                if (cloneSpans.length() > 20) {
                    cloneSpans = cloneSpans.subSequence(0, 20);
                    z = true;
                } else {
                    z = false;
                }
                CharSequence m = wx3.m(cloneSpans, ave.i2.getFontMetricsInt(), true, null, 0);
                z77 z77Var5 = this.C;
                if (z77Var5 != null && z77Var5.k != null) {
                    m = z77Var5.P5(m, ave.i2.getFontMetricsInt());
                }
                cw6.g(this.C, (Spannable) m);
                if (z) {
                    if (m instanceof SpannableStringBuilder) {
                        ((SpannableStringBuilder) m).append((CharSequence) "...");
                    } else if (m != null) {
                        m = new SpannableStringBuilder(m).append((CharSequence) "...");
                    }
                }
                SpannableStringBuilder n0 = pm.n0(rf6.M0(2131754580, null), m);
                if (s8dVar != 0) {
                    iqbVar = s8dVar;
                }
                this.v = T5(n0, "un1", iqbVar);
                return;
            }
        }
        String M015 = rf6.M0(2131754586, null);
        if (s8dVar != 0) {
            iqbVar = s8dVar;
        }
        this.v = T5(M015, "un1", iqbVar);
    }

    public final boolean r3() {
        return s3(this.k);
    }

    public final boolean r4() {
        fac facVar;
        ihc ihcVar;
        z77 z77Var = this.C;
        if ((z77Var == null || !(z77Var.k instanceof uhc)) && (ihcVar = (facVar = this.k).reply_to) != null) {
            return ((ihcVar.reply_to_msg_id == 0 && ihcVar.reply_to_random_id == 0) || (facVar.flags & 8) == 0) ? false : true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:1507:0x279f, code lost:
    
        if (Y4(r4.document) != false) goto L1490;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1508:0x27b0, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1528:0x27ae, code lost:
    
        if ((((ifc) r5).flags & 4) != 0) goto L1490;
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
    public final void r6(AbstractMap abstractMap, AbstractMap abstractMap2, bm6 bm6Var, bm6 bm6Var2) {
        s8d s8dVar;
        iqb x0;
        boolean z;
        String str;
        char c;
        String G;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String str2;
        String p;
        boolean V;
        iqb x02;
        p1d p1dVar;
        String p2;
        String str3;
        iqb iqbVar;
        iqb iqbVar2;
        long j;
        String str4;
        String str5;
        TLObject tLObject;
        iqb iqbVar3;
        iqb iqbVar4;
        iqb iqbVar5;
        ArrayList<dbd> arrayList;
        CharSequence T5;
        int indexOf;
        SpannableStringBuilder X2;
        int i;
        TLObject tLObject2;
        bnc bncVar;
        iqb iqbVar6;
        boolean z2;
        iqb iqbVar7;
        String str6;
        boolean z4;
        iqb iqbVar8;
        wk wkVar;
        wk wkVar2;
        iqb x03;
        char c2;
        String G2;
        String L0;
        bnc bncVar2 = this.k.from_id;
        if (bncVar2 instanceof wnc) {
            s8dVar = m2(abstractMap, bm6Var, bncVar2.user_id);
        } else {
            if (bncVar2 instanceof snc) {
                x0 = x0(abstractMap2, bm6Var2, bncVar2.channel_id);
                s8dVar = null;
                TLObject tLObject3 = s8dVar == null ? s8dVar : x0;
                this.t2 = false;
                this.h1 = false;
                fac facVar = this.k;
                z = facVar instanceof whc;
                int i2 = this.K1;
                if (z) {
                    iqb iqbVar9 = x0;
                    str = "";
                    this.G0 = false;
                    String I1 = gg7.w1(i2).I1(this.k.restriction_reason);
                    if (TextUtils.isEmpty(I1)) {
                        trc trcVar = this.k.rich_message;
                        if (trcVar != null) {
                            c4();
                            SpannableStringBuilder e0 = e0(trcVar);
                            this.v = e0;
                            this.v = pm.O2(e0);
                        } else if (T3() || E4()) {
                            String str7 = this.k.message;
                            if (str7 != null) {
                                try {
                                    if (str7.length() > 200) {
                                        this.v = pm.V.matcher(this.k.message).replaceAll("\u200c");
                                    } else {
                                        this.v = pm.U.matcher(this.k.message).replaceAll("\u200c");
                                    }
                                } catch (Throwable unused) {
                                    this.v = this.k.message;
                                }
                            } else {
                                this.v = str7;
                            }
                        } else {
                            boolean z5 = s1(this.k) instanceof agc;
                            fac facVar2 = this.k;
                            if (z5) {
                                jfc jfcVar = facVar2.fwd_from;
                                if (jfcVar != null) {
                                    bnc bncVar3 = jfcVar.from_id;
                                    if (bncVar3 instanceof snc) {
                                        V = gd2.V(x0(abstractMap2, bm6Var2, bncVar3.channel_id));
                                        this.v = rf6.L0(!V ? 2131753437 : 2131753431);
                                    }
                                }
                                V = gd2.V(iqbVar9);
                                this.v = rf6.L0(!V ? 2131753437 : 2131753431);
                            } else if (s1(facVar2) instanceof bgc) {
                                this.v = rf6.L0(2131753347);
                            } else {
                                boolean z6 = s1(this.k) instanceof jgc;
                                fac facVar3 = this.k;
                                if (z6) {
                                    if (s1(facVar3).via_mention) {
                                        s8d b2 = gg7.w1(i2).b2(Long.valueOf(s1(this.k).user_id));
                                        if (b2 == null || (p = iif.p(b2)) == null) {
                                            str2 = null;
                                        } else {
                                            StringBuilder sb = new StringBuilder();
                                            dd8.r(sb, gg7.w1(i2).S2, "/", p, "/s/");
                                            sb.append(s1(this.k).id);
                                            str2 = sb.toString();
                                        }
                                        if (str2 != null) {
                                            SpannableString spannableString = new SpannableString(str2);
                                            this.v = spannableString;
                                            spannableString.setSpan(new gff("https://".concat(str2), new qte()), 0, this.v.length(), 33);
                                        } else {
                                            this.v = str;
                                        }
                                    } else {
                                        this.v = rf6.L0(2131750461);
                                    }
                                } else if (s1(facVar3) instanceof pfc) {
                                    this.v = F0();
                                } else {
                                    boolean z7 = s1(this.k) instanceof hgc;
                                    fac facVar4 = this.k;
                                    if (z7) {
                                        if (((hgc) s1(facVar4)).poll.quiz) {
                                            this.v = rf6.L0(2131745976);
                                        } else {
                                            this.v = rf6.L0(2131746716);
                                        }
                                    } else if (s1(facVar4) instanceof kgc) {
                                        kgc kgcVar = (kgc) s1(this.k);
                                        q1d q1dVar = kgcVar.todo;
                                        if (q1dVar == null || (tL_textWithEntities = q1dVar.title) == null || tL_textWithEntities.text.isEmpty()) {
                                            this.v = rf6.L0(2131748070);
                                        } else {
                                            this.v = rf6.U(2131748068, i0(kgcVar.todo.title, c4()));
                                        }
                                    } else if (g5()) {
                                        this.v = rf6.L0(2131753904);
                                    } else if (t4()) {
                                        this.v = rf6.L0(2131753903);
                                    } else {
                                        boolean z8 = s1(this.k) instanceof egc;
                                        fac facVar5 = this.k;
                                        if (z8) {
                                            egc egcVar = (egc) s1(facVar5);
                                            int size = egcVar.extended_media.size();
                                            boolean z9 = false;
                                            for (int i3 = 0; i3 < size; i3++) {
                                                gfc gfcVar = egcVar.extended_media.get(i3);
                                                if (gfcVar instanceof hfc) {
                                                    mfc mfcVar = ((hfc) gfcVar).media;
                                                    if (mfcVar instanceof rfc) {
                                                    }
                                                    z9 = false;
                                                } else if (gfcVar instanceof ifc) {
                                                }
                                                if (z9) {
                                                    break;
                                                }
                                            }
                                            if (size == 1) {
                                                G = rf6.L0(z9 ? 2131753886 : 2131753901);
                                                c = 0;
                                            } else {
                                                c = 0;
                                                G = rf6.G(size, z9 ? "Media" : "Photos", new Object[0]);
                                            }
                                            this.v = G;
                                            Object[] objArr = new Object[1];
                                            objArr[c] = G;
                                            this.v = n2b.c1(rf6.Z(2131753902, objArr));
                                        } else if (s1(facVar5) instanceof fgc) {
                                            if (s1(this.k).ttl_seconds != 0 && !(this.k instanceof TLRPC.TL_message_secret)) {
                                                this.v = rf6.L0(2131753930);
                                            } else if (h1() != 0) {
                                                this.v = rf6.L0(2131754258);
                                            } else if (R3()) {
                                                this.v = rf6.L0(2131753915);
                                            } else {
                                                this.v = rf6.L0(2131753901);
                                            }
                                        } else if (V4() || ((s1(this.k) instanceof rfc) && (((L0() instanceof TLRPC.TL_documentEmpty) || L0() == null) && s1(this.k).ttl_seconds != 0))) {
                                            if (s1(this.k).ttl_seconds != 0) {
                                                fac facVar6 = this.k;
                                                if (!(facVar6 instanceof TLRPC.TL_message_secret)) {
                                                    if (s1(facVar6).voice) {
                                                        this.v = rf6.L0(2131753882);
                                                    } else if (s1(this.k).round) {
                                                        this.v = rf6.L0(2131753893);
                                                    } else {
                                                        this.v = rf6.L0(2131753929);
                                                    }
                                                }
                                            }
                                            this.v = rf6.L0(2131753886);
                                        } else if (d5()) {
                                            this.v = rf6.L0(2131753935);
                                        } else if (u4()) {
                                            this.v = rf6.L0(2131753894);
                                        } else if ((s1(this.k) instanceof xfc) || (s1(this.k) instanceof mgc)) {
                                            this.v = rf6.L0(2131753914);
                                        } else if (s1(this.k) instanceof yfc) {
                                            this.v = rf6.L0(2131753919);
                                        } else if (s1(this.k) instanceof nfc) {
                                            this.v = rf6.L0(2131753932);
                                            if (!TextUtils.isEmpty(s1(this.k).vcard)) {
                                                this.a2 = c27.J(s1(this.k).vcard);
                                            }
                                        } else {
                                            boolean z10 = s1(this.k) instanceof wfc;
                                            fac facVar7 = this.k;
                                            if (z10) {
                                                this.v = facVar7.message;
                                            } else {
                                                boolean z11 = s1(facVar7) instanceof TLRPC.TL_messageMediaInvoice;
                                                fac facVar8 = this.k;
                                                if (z11) {
                                                    this.v = s1(facVar8).description;
                                                } else if (s1(facVar8) instanceof lgc) {
                                                    this.v = rf6.L0(2131743242);
                                                } else {
                                                    boolean z12 = s1(this.k) instanceof qgc;
                                                    fac facVar9 = this.k;
                                                    if (z12) {
                                                        this.v = TextUtils.isEmpty(facVar9.message) ? rf6.L0(2131753879) : this.k.message;
                                                    } else if (s1(facVar9) instanceof rfc) {
                                                        if (G4() || W2(L0(), true)) {
                                                            String c22 = c2();
                                                            if (c22 == null || c22.length() <= 0) {
                                                                this.v = rf6.L0(2131753889);
                                                            } else {
                                                                this.v = zo6.o(c22, " ", rf6.L0(2131753889));
                                                            }
                                                        } else if (W3()) {
                                                            this.v = rf6.L0(2131753905);
                                                        } else if (E3()) {
                                                            this.v = rf6.L0(2131753924);
                                                        } else {
                                                            String D = le4.D(L0());
                                                            if (TextUtils.isEmpty(D)) {
                                                                this.v = rf6.L0(2131753928);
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
                    gac gacVar = facVar.action;
                    if (gacVar != null) {
                        String str8 = "un1";
                        if (gacVar instanceof fcc) {
                            s8d m2 = m2(abstractMap, bm6Var, ((fcc) gacVar).new_creator_id);
                            String L02 = rf6.L0(2131754594);
                            this.v = L02;
                            CharSequence T52 = T5(L02, "un1", m2);
                            this.v = T52;
                            this.v = T5(T52, "un2", tLObject3);
                        } else if (gacVar instanceof nac) {
                            s8d m22 = m2(abstractMap, bm6Var, ((nac) gacVar).new_creator_id);
                            String L03 = rf6.L0(2131754661);
                            this.v = L03;
                            CharSequence T53 = T5(L03, "un1", tLObject3);
                            this.v = T53;
                            this.v = T5(T53, "un2", m22);
                        } else if (gacVar instanceof ecc) {
                            s8d m23 = m2(abstractMap, bm6Var, ((ecc) gacVar).bot_id);
                            s8d m24 = m2(abstractMap, bm6Var, this.k.peer_id.user_id);
                            String L04 = rf6.L0(2131754597);
                            this.v = L04;
                            CharSequence T54 = T5(L04, "un1", m23);
                            this.v = T54;
                            this.v = T5(T54, "un2", m24);
                        } else if (gacVar instanceof lac) {
                            long j2 = ((lac) gacVar).inviter_id;
                            s8d m25 = j2 != 0 ? m2(abstractMap, bm6Var, j2) : null;
                            if (m25 == null || iif.D(m25)) {
                                this.v = rf6.L0(2131754663);
                            } else {
                                this.v = T5(rf6.L0(2131754664), "un1", m25);
                            }
                        } else if (gacVar instanceof gdc) {
                            this.U = na2.b;
                            this.D = 10;
                            gdc gdcVar = (gdc) gacVar;
                            s8d m26 = m2(abstractMap, bm6Var, c4() ? 0L : D0());
                            ArrayList arrayList2 = new ArrayList();
                            this.p0 = arrayList2;
                            TLRPC.Document document = gdcVar.wallpaper.document;
                            if (document != null) {
                                arrayList2.addAll(document.thumbs);
                                this.n0 = gdcVar.wallpaper.document;
                            }
                            if (m26 != null) {
                                if (m26.id == zhf.h(i2).n) {
                                    this.v = rf6.Z(2131754559, new Object[0]);
                                } else {
                                    this.v = rf6.Z(2131754560, m26.first_name);
                                }
                            } else if (x0 != null) {
                                this.v = rf6.L0(gd2.V(x0) ? 2131754558 : 2131754553);
                            } else if (s8dVar != null) {
                                this.v = rf6.Z(2131754552, iif.j(s8dVar));
                            }
                        } else if (gacVar instanceof cdc) {
                            this.U = na2.b;
                            cdc cdcVar = (cdc) gacVar;
                            this.D = 22;
                            ArrayList arrayList3 = new ArrayList();
                            this.p0 = arrayList3;
                            TLRPC.Document document2 = cdcVar.wallpaper.document;
                            if (document2 != null) {
                                arrayList3.addAll(document2.thumbs);
                                this.n0 = cdcVar.wallpaper.document;
                            }
                            s8d m27 = m2(abstractMap, bm6Var, c4() ? 0L : D0());
                            s8d m28 = m2(abstractMap, bm6Var, D0());
                            if (m27 != null) {
                                if (m27.id != zhf.h(i2).n) {
                                    SpannableString spannableString2 = new SpannableString(iif.j(m27));
                                    spannableString2.setSpan(new xef(pm.o()), 0, spannableString2.length(), 33);
                                    if (cdcVar.same) {
                                        this.D = 10;
                                        L0 = rf6.L0(2131754560);
                                        this.v = L0;
                                    } else if (cdcVar.for_both) {
                                        L0 = rf6.L0(2131754556);
                                        this.v = L0;
                                    } else {
                                        L0 = rf6.L0(2131754557);
                                        this.v = L0;
                                    }
                                    this.v = pm.L2(L0, spannableString2, "%s");
                                } else if (cdcVar.same) {
                                    this.D = 10;
                                    this.v = rf6.Z(2131754559, new Object[0]);
                                } else if (!cdcVar.for_both || m28 == null) {
                                    this.v = rf6.L0(2131754555);
                                } else {
                                    this.v = rf6.L0(2131754554);
                                    SpannableString spannableString3 = new SpannableString(iif.j(m28));
                                    spannableString3.setSpan(new xef(pm.o()), 0, spannableString3.length(), 33);
                                    this.v = pm.L2(this.v, spannableString3, "%s");
                                }
                            } else if (x0 != null) {
                                this.v = rf6.L0(gd2.V(x0) ? 2131754558 : 2131754553);
                            } else if (s8dVar != null) {
                                this.v = rf6.Z(2131754552, iif.j(s8dVar));
                            }
                        } else {
                            if (gacVar instanceof acc) {
                                acc accVar = (acc) gacVar;
                                if ((facVar.peer_id instanceof unc) || N4()) {
                                    this.v = rf6.Z(2131754612, rf6.W(3, accVar.schedule_date, false));
                                } else {
                                    this.v = rf6.Z(2131754655, rf6.W(3, accVar.schedule_date, false));
                                }
                            } else if (gacVar instanceof zbc) {
                                int i4 = gacVar.duration;
                                if (i4 != 0) {
                                    int i5 = i4 / 86400;
                                    if (i5 > 0) {
                                        c2 = 0;
                                        G2 = rf6.G(i5, "Days", new Object[0]);
                                    } else {
                                        c2 = 0;
                                        int i6 = i4 / 3600;
                                        if (i6 > 0) {
                                            G2 = rf6.G(i6, "Hours", new Object[0]);
                                        } else {
                                            int i7 = i4 / 60;
                                            G2 = i7 > 0 ? rf6.G(i7, "Minutes", new Object[0]) : rf6.G(i4, "Seconds", new Object[0]);
                                        }
                                    }
                                    if (!(this.k.peer_id instanceof unc) && !N4()) {
                                        Object[] objArr2 = new Object[1];
                                        objArr2[c2] = G2;
                                        this.v = rf6.Z(2131754657, objArr2);
                                    } else if (b4()) {
                                        Object[] objArr3 = new Object[1];
                                        objArr3[c2] = G2;
                                        this.v = rf6.Z(2131754615, objArr3);
                                    } else {
                                        Object[] objArr4 = new Object[1];
                                        objArr4[c2] = G2;
                                        this.v = T5(rf6.Z(2131754616, objArr4), "un1", tLObject3);
                                    }
                                } else if (!(facVar.peer_id instanceof unc) && !N4()) {
                                    this.v = rf6.L0(2131754656);
                                } else if (b4()) {
                                    this.v = rf6.L0(2131754610);
                                } else {
                                    this.v = T5(rf6.L0(2131754611), "un1", tLObject3);
                                }
                            } else if (gacVar instanceof ccc) {
                                long j3 = gacVar.user_id;
                                if (j3 == 0 && gacVar.users.size() == 1) {
                                    j3 = this.k.action.users.get(0).longValue();
                                }
                                if (j3 != 0) {
                                    s8d m29 = m2(abstractMap, bm6Var, j3);
                                    if (b4()) {
                                        this.v = T5(rf6.L0(2131754609), "un2", m29);
                                    } else if (j3 == zhf.h(i2).e()) {
                                        this.v = T5(rf6.L0(2131754613), "un1", tLObject3);
                                    } else {
                                        CharSequence T55 = T5(rf6.L0(2131754614), "un2", m29);
                                        this.v = T55;
                                        this.v = T5(T55, "un1", tLObject3);
                                    }
                                } else if (b4()) {
                                    this.v = U5(rf6.L0(2131754609), this.k.action.users, abstractMap, bm6Var);
                                } else {
                                    CharSequence U5 = U5(rf6.L0(2131754614), this.k.action.users, abstractMap, bm6Var);
                                    this.v = U5;
                                    this.v = T5(U5, "un1", tLObject3);
                                }
                            } else if (gacVar instanceof lbc) {
                                lbc lbcVar = (lbc) gacVar;
                                long G1 = G1(lbcVar.from_id);
                                TLObject m210 = G1 > 0 ? m2(abstractMap, bm6Var, G1) : x0(abstractMap2, bm6Var2, -G1);
                                long G12 = G1(lbcVar.to_id);
                                long e = zhf.h(i2).e();
                                if (G12 == e) {
                                    this.v = T5(rf6.Z(2131754496, rf6.y(lbcVar.distance, 2, null)), "un1", m210);
                                } else {
                                    TLObject m211 = G12 > 0 ? m2(abstractMap, bm6Var, G12) : x0(abstractMap2, bm6Var2, -G12);
                                    int i8 = lbcVar.distance;
                                    if (G1 == e) {
                                        this.v = T5(rf6.Z(2131754495, rf6.y(i8, 2, null)), "un1", m211);
                                    } else {
                                        CharSequence T56 = T5(rf6.Z(2131754497, rf6.y(i8, 2, null)), "un2", m211);
                                        this.v = T56;
                                        this.v = T5(T56, "un1", m210);
                                    }
                                }
                            } else if (gacVar instanceof ibc) {
                                this.v = ((ibc) gacVar).message;
                            } else if (gacVar instanceof tac) {
                                if (b4()) {
                                    this.v = rf6.L0(2131754489);
                                } else {
                                    this.v = T5(rf6.L0(2131754649), "un1", tLObject3);
                                }
                            } else if (gacVar instanceof wac) {
                                if (D3()) {
                                    fac facVar10 = this.k;
                                    if (facVar10.action.user_id == facVar10.from_id.user_id) {
                                        if (b4()) {
                                            this.v = rf6.L0(2131754487);
                                        } else {
                                            this.v = T5(rf6.L0(2131754598), "un1", tLObject3);
                                        }
                                    }
                                }
                                s8d m212 = m2(abstractMap, bm6Var, this.k.action.user_id);
                                if (b4()) {
                                    this.v = T5(rf6.L0(2131754488), "un2", m212);
                                } else if (this.k.action.user_id == zhf.h(i2).e()) {
                                    this.v = T5(rf6.L0(2131754599), "un1", tLObject3);
                                } else {
                                    CharSequence T57 = T5(rf6.L0(2131754600), "un2", m212);
                                    this.v = T57;
                                    this.v = T5(T57, "un1", tLObject3);
                                }
                            } else if (gacVar instanceof mcc) {
                                mcc mccVar = (mcc) gacVar;
                                long n = nth.n(mccVar.peer);
                                TLObject m213 = n >= 0 ? m2(abstractMap, bm6Var, n) : x0(abstractMap2, bm6Var2, -n);
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(mccVar.currency);
                                sb2.append(" ");
                                this.v = n2b.c1(T5(rf6.Z(2131754573, zo6.m(mccVar.total_amount, ',', sb2)), "un1", m213));
                            } else {
                                boolean g = d0f.g(gacVar, vdc.class, wdc.class);
                                fac facVar11 = this.k;
                                xk xkVar = xk.b;
                                if (g) {
                                    String h = xq4.h(i2, nth.n(facVar11.peer_id));
                                    if (h == null) {
                                        iqb x04 = x0(abstractMap2, bm6Var2, -nth.n(this.k.peer_id));
                                        if (x04 != null) {
                                            long j4 = x04.linked_monoforum_id;
                                            if (j4 != 0 && (x03 = x0(abstractMap2, bm6Var2, j4)) != null) {
                                                x04 = x03;
                                            }
                                        }
                                        h = nth.G(null, null, x04);
                                    }
                                    String l = nth.l(m2(abstractMap, bm6Var, nth.n(this.k.saved_peer_id)));
                                    ha7 H5 = H5();
                                    gac gacVar2 = this.k.action;
                                    if (gacVar2 instanceof vdc) {
                                        boolean z13 = ((vdc) gacVar2).payer_initiated;
                                        if (H5 == null || (wkVar2 = H5.a) == null) {
                                            this.v = rf6.Z(z13 ? 2131743791 : 2131743793, l, h);
                                        } else {
                                            this.v = n2b.e1(rf6.Z(z13 ? 2131743792 : 2131743794, l, h, wkVar2.b()), wkVar2.a == xkVar);
                                        }
                                    } else if (gacVar2 instanceof wdc) {
                                        if (H5 == null || (wkVar = H5.a) == null) {
                                            this.v = rf6.Z(2131743796, h);
                                        } else {
                                            this.v = n2b.e1(rf6.Z(2131743797, h, wkVar.b()), wkVar.a == xkVar);
                                        }
                                    }
                                } else {
                                    gac gacVar3 = facVar11.action;
                                    if (gacVar3 instanceof rac) {
                                        long j5 = gacVar3.user_id;
                                        if (j5 == 0 && gacVar3.users.size() == 1) {
                                            j5 = this.k.action.users.get(0).longValue();
                                        }
                                        if (j5 != 0) {
                                            s8d m214 = m2(abstractMap, bm6Var, j5);
                                            long j6 = this.k.peer_id.channel_id;
                                            iqb x05 = j6 != 0 ? x0(abstractMap2, bm6Var2, j6) : null;
                                            bnc bncVar4 = this.k.from_id;
                                            if (bncVar4 == null || j5 != bncVar4.user_id) {
                                                if (b4()) {
                                                    this.v = T5(rf6.L0(2131754493), "un2", m214);
                                                } else if (j5 != zhf.h(i2).e()) {
                                                    CharSequence T58 = T5(rf6.L0(2131754687), "un2", m214);
                                                    this.v = T58;
                                                    this.v = T5(T58, "un1", tLObject3);
                                                } else if (this.k.peer_id.channel_id == 0) {
                                                    this.v = T5(rf6.L0(2131754683), "un1", tLObject3);
                                                } else if (x05 == null || !x05.megagroup) {
                                                    this.v = T5(rf6.L0(2131752463), "un1", tLObject3);
                                                } else {
                                                    this.v = T5(rf6.L0(2131748252), "un1", tLObject3);
                                                }
                                            } else if (gd2.T(x05) && !x05.megagroup) {
                                                this.h1 = true;
                                                this.v = rf6.L0(2131752322);
                                            } else if (this.k.peer_id.channel_id != 0) {
                                                if (j5 == zhf.h(i2).e()) {
                                                    this.v = rf6.L0(2131752311);
                                                } else {
                                                    this.v = T5(rf6.L0(2131754685), "un1", tLObject3);
                                                }
                                            } else if (b4()) {
                                                this.v = rf6.L0(2131754684);
                                            } else {
                                                this.v = T5(rf6.L0(2131754686), "un1", tLObject3);
                                            }
                                        } else if (b4()) {
                                            this.v = U5(rf6.L0(2131754493), this.k.action.users, abstractMap, bm6Var);
                                        } else {
                                            CharSequence U52 = U5(rf6.L0(2131754687), this.k.action.users, abstractMap, bm6Var);
                                            this.v = U52;
                                            this.v = T5(U52, "un1", tLObject3);
                                        }
                                    } else if (gacVar3 instanceof dbc) {
                                        iqb x06 = x0(abstractMap2, bm6Var2, ((dbc) gacVar3).community_id);
                                        boolean V2 = gd2.V(x0(abstractMap2, bm6Var2, -nth.n(this.k.peer_id)));
                                        if (b4()) {
                                            this.v = T5(rf6.L0(V2 ? 2131754601 : 2131754602), "un1", x06);
                                        } else {
                                            CharSequence T59 = T5(rf6.L0(2131754603), "un1", x06);
                                            this.v = T59;
                                            this.v = T5(T59, "un2", tLObject3);
                                        }
                                    } else if (gacVar3 instanceof abc) {
                                        if (b4()) {
                                            this.v = rf6.L0(2131754604);
                                        } else {
                                            this.v = T5(rf6.L0(2131754606), "un1", tLObject3);
                                        }
                                    } else if (gacVar3 instanceof tbc) {
                                        tbc tbcVar = (tbc) gacVar3;
                                        bnc bncVar5 = facVar11.peer_id;
                                        if (bncVar5 != null) {
                                            long j7 = bncVar5.channel_id;
                                            if (j7 != 0) {
                                                iqbVar8 = x0(abstractMap2, bm6Var2, j7);
                                                boolean V3 = gd2.V(iqbVar8);
                                                if ((tbcVar.flags & 1) == 0) {
                                                    this.v = rf6.J((int) tbcVar.stars, V3 ? "BoostingStarsGiveawayJustStarted" : "BoostingStarsGiveawayJustStartedGroup", iqbVar8 != null ? iqbVar8.title : "");
                                                } else {
                                                    this.v = rf6.Z(V3 ? 2131753385 : 2131753384, iqbVar8 != null ? iqbVar8.title : "");
                                                }
                                            }
                                        }
                                        iqbVar8 = null;
                                        boolean V32 = gd2.V(iqbVar8);
                                        if ((tbcVar.flags & 1) == 0) {
                                        }
                                    } else if (gacVar3 instanceof cec) {
                                        cec cecVar = (cec) gacVar3;
                                        boolean isEmpty = TextUtils.isEmpty(cecVar.dapp_name);
                                        boolean z14 = cecVar.declined;
                                        if (isEmpty) {
                                            this.v = rf6.L0(z14 ? 2131742320 : cecVar.accepted ? 2131742317 : cecVar.expires <= ConnectionsManager.getInstance(i2).getCurrentTime() ? 2131742319 : 2131742318);
                                        } else {
                                            this.v = rf6.Z(z14 ? 2131742324 : cecVar.accepted ? 2131742321 : cecVar.expires <= ConnectionsManager.getInstance(i2).getCurrentTime() ? 2131742323 : 2131742322, cecVar.dapp_name);
                                        }
                                    } else if (gacVar3 instanceof iac) {
                                        bnc bncVar6 = facVar11.peer_id;
                                        if (bncVar6 != null) {
                                            long j8 = bncVar6.channel_id;
                                            if (j8 != 0) {
                                                iqbVar7 = x0(abstractMap2, bm6Var2, j8);
                                                boolean V4 = gd2.V(iqbVar7);
                                                iac iacVar = (iac) this.k.action;
                                                if (tLObject3 instanceof s8d) {
                                                    str6 = tLObject3 instanceof iqb ? ((iqb) tLObject3).title : "";
                                                    z4 = false;
                                                } else {
                                                    s8d s8dVar2 = (s8d) tLObject3;
                                                    z4 = iif.D(s8dVar2);
                                                    str6 = iif.j(s8dVar2);
                                                }
                                                if (z4) {
                                                    int i9 = iacVar.boosts;
                                                    if (i9 <= 1) {
                                                        this.v = rf6.Z(V4 ? 2131753535 : 2131753523, str6);
                                                    } else {
                                                        this.v = rf6.G(i9, V4 ? "BoostingBoostsChannelByUserServiceMsgCount" : "BoostingBoostsGroupByUserServiceMsgCount", str6);
                                                    }
                                                } else {
                                                    int i10 = iacVar.boosts;
                                                    if (i10 <= 1) {
                                                        this.v = rf6.L0(V4 ? 2131753532 : 2131753520);
                                                    } else {
                                                        this.v = rf6.G(i10, V4 ? "BoostingBoostsChannelByYouServiceMsgCount" : "BoostingBoostsGroupByYouServiceMsgCount", new Object[0]);
                                                    }
                                                }
                                            }
                                        }
                                        iqbVar7 = null;
                                        boolean V42 = gd2.V(iqbVar7);
                                        iac iacVar2 = (iac) this.k.action;
                                        if (tLObject3 instanceof s8d) {
                                        }
                                        if (z4) {
                                        }
                                    } else if (gacVar3 instanceof vbc) {
                                        bnc bncVar7 = facVar11.peer_id;
                                        if (bncVar7 != null) {
                                            long j9 = bncVar7.channel_id;
                                            if (j9 != 0) {
                                                iqbVar6 = x0(abstractMap2, bm6Var2, j9);
                                                boolean V5 = gd2.V(iqbVar6);
                                                vbc vbcVar = (vbc) this.k.action;
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                                z2 = vbcVar.stars;
                                                int i11 = vbcVar.winners_count;
                                                if (z2) {
                                                    spannableStringBuilder.append((CharSequence) rf6.G(i11, "BoostingGiveawayServiceWinnersSelected", new Object[0]));
                                                    if (vbcVar.unclaimed_count > 0) {
                                                        spannableStringBuilder.append((CharSequence) "\n");
                                                        spannableStringBuilder.append((CharSequence) rf6.G(vbcVar.unclaimed_count, V5 ? "BoostingGiveawayServiceUndistributed" : "BoostingGiveawayServiceUndistributedGroup", new Object[0]));
                                                    }
                                                } else {
                                                    spannableStringBuilder.append((CharSequence) rf6.I(i11, "BoostingStarsGiveawayServiceWinnersSelected"));
                                                    if (vbcVar.unclaimed_count > 0) {
                                                        spannableStringBuilder.append((CharSequence) "\n");
                                                        spannableStringBuilder.append((CharSequence) rf6.G(vbcVar.unclaimed_count, V5 ? "BoostingStarsGiveawayServiceUndistributed" : "BoostingStarsGiveawayServiceUndistributedGroup", new Object[0]));
                                                    }
                                                }
                                                this.v = spannableStringBuilder;
                                            }
                                        }
                                        iqbVar6 = null;
                                        boolean V52 = gd2.V(iqbVar6);
                                        vbc vbcVar2 = (vbc) this.k.action;
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                        z2 = vbcVar2.stars;
                                        int i112 = vbcVar2.winners_count;
                                        if (z2) {
                                        }
                                        this.v = spannableStringBuilder2;
                                    } else if (gacVar3 instanceof vcc) {
                                        vcc vccVar = (vcc) gacVar3;
                                        this.v = T5(pm.X2(rf6.I((int) vccVar.stars, "ActionStarGiveawayPrize")), "un1", x0(abstractMap2, bm6Var2, -nth.n(vccVar.boost_peer)));
                                    } else if (gacVar3 instanceof hdc) {
                                        hdc hdcVar = (hdc) gacVar3;
                                        if (hdcVar.prepaid_upgrade) {
                                            i = (int) hdcVar.upgrade_stars;
                                        } else {
                                            fwc fwcVar = hdcVar.gift;
                                            i = fwcVar != null ? (int) fwcVar.stars : 0;
                                            if (!hdcVar.upgrade_separate) {
                                                i += (int) hdcVar.upgrade_stars;
                                            }
                                        }
                                        bnc bncVar8 = hdcVar.peer;
                                        boolean z15 = bncVar8 != null && nth.n(bncVar8) < 0;
                                        s8d m215 = m2(abstractMap, bm6Var, this.k.peer_id.user_id);
                                        if (!hdcVar.prepaid_upgrade && (bncVar = hdcVar.from_id) != null) {
                                            long n2 = nth.n(bncVar);
                                            tLObject3 = n2 >= 0 ? m2(abstractMap, bm6Var, n2) : x0(abstractMap2, bm6Var2, -n2);
                                        }
                                        bnc bncVar9 = hdcVar.peer;
                                        if (bncVar9 != null) {
                                            long n3 = nth.n(bncVar9);
                                            tLObject2 = n3 >= 0 ? m2(abstractMap, bm6Var, n3) : x0(abstractMap2, bm6Var2, -n3);
                                        } else {
                                            tLObject2 = null;
                                        }
                                        if (!hdcVar.prepaid_upgrade) {
                                            if (iif.C(D0()) && hdcVar.from_id == null) {
                                                this.v = pm.X2(rf6.L0(hdcVar.auction_acquired ? 2131754640 : 2131754625));
                                                this.w = rf6.L0(2131754549);
                                            } else if (z15) {
                                                SpannableStringBuilder X22 = pm.X2(rf6.I(i, "ActionGiftChannel"));
                                                this.v = X22;
                                                CharSequence T510 = T5(X22, "un1", tLObject3);
                                                this.v = T510;
                                                this.v = T5(T510, "un2", tLObject2);
                                                this.w = rf6.L0(2131754549);
                                            } else if (iif.D(m215)) {
                                                this.v = pm.X2(rf6.L0(hdcVar.auction_acquired ? 2131754640 : 2131754626));
                                                this.w = rf6.L0(2131754549);
                                            } else {
                                                boolean z16 = tLObject3 instanceof s8d;
                                                if (z16 && ((s8d) tLObject3).self && !hdcVar.forceIn) {
                                                    this.v = T5(pm.X2(rf6.L0(2131754635)), "un1", m215);
                                                    TLRPC.TL_textWithEntities tL_textWithEntities2 = hdcVar.message;
                                                    if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                                        this.w = rf6.L0(2131754549);
                                                    } else {
                                                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(hdcVar.message.text);
                                                        a(spannableStringBuilder3, hdcVar.message.entities, c4());
                                                        this.w = spannableStringBuilder3;
                                                    }
                                                } else if (z16 && iif.C(((s8d) tLObject3).id)) {
                                                    this.v = TextUtils.replace(pm.X2(rf6.L0(2131754636)), new String[]{"un1"}, new CharSequence[]{rf6.L0(2131744343)});
                                                } else {
                                                    this.v = T5(pm.X2(rf6.L0(2131754636)), "un1", tLObject3);
                                                    TLRPC.TL_textWithEntities tL_textWithEntities3 = hdcVar.message;
                                                    if (tL_textWithEntities3 == null || TextUtils.isEmpty(tL_textWithEntities3.text)) {
                                                        this.w = rf6.L0(2131754549);
                                                    } else {
                                                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(hdcVar.message.text);
                                                        a(spannableStringBuilder4, hdcVar.message.entities, c4());
                                                        this.w = spannableStringBuilder4;
                                                    }
                                                }
                                            }
                                        } else if ((tLObject3 instanceof s8d) && ((s8d) tLObject3).self && !hdcVar.forceIn) {
                                            this.v = T5(pm.X2(rf6.L0(2131754576)), "un1", m215);
                                        } else {
                                            this.v = T5(pm.X2(rf6.L0(2131754577)), "un1", tLObject3);
                                        }
                                        int indexOf2 = this.v.toString().indexOf("un2");
                                        if (indexOf2 != -1) {
                                            this.v = SpannableStringBuilder.valueOf(this.v).replace(indexOf2, indexOf2 + 3, (CharSequence) rf6.I(i, "Gift2StarsCount"));
                                        }
                                    } else if (gacVar3 instanceof ldc) {
                                        ldc ldcVar = (ldc) gacVar3;
                                        s8d m216 = m2(abstractMap, bm6Var, D0());
                                        xxc xxcVar = ldcVar.resale_amount;
                                        if (xxcVar != null) {
                                            wk n4 = wk.n(xxcVar);
                                            long D0 = D0();
                                            bnc bncVar10 = ldcVar.from_id;
                                            if (bncVar10 != null) {
                                                D0 = nth.n(bncVar10);
                                            }
                                            TLObject m217 = D0 >= 0 ? m2(abstractMap, bm6Var, D0) : x0(abstractMap2, bm6Var2, -D0);
                                            if (ldcVar.craft) {
                                                this.v = pm.X2(rf6.L0(2131754526));
                                            } else {
                                                bnc bncVar11 = ldcVar.peer;
                                                if (bncVar11 != null) {
                                                    long n5 = nth.n(bncVar11);
                                                    TLObject m218 = n5 >= 0 ? m2(abstractMap, bm6Var, n5) : x0(abstractMap2, bm6Var2, -n5);
                                                    if (n4.a == xkVar) {
                                                        X2 = pm.X2(rf6.Z(2131754516, n4.d()));
                                                        this.v = X2;
                                                    } else {
                                                        X2 = pm.X2(rf6.I((int) n4.a(), "ActionUniqueGiftResaleService"));
                                                        this.v = X2;
                                                    }
                                                    CharSequence T511 = T5(X2, "un1", m217);
                                                    this.v = T511;
                                                    this.v = T5(T511, "un2", m218);
                                                } else {
                                                    if (ldcVar.from_offer) {
                                                        boolean z17 = c4() && D0() != zhf.h(i2).e();
                                                        if (n4.a == xkVar) {
                                                            this.v = pm.X2(rf6.Z(z17 ? 2131754512 : 2131754520, n4.d()));
                                                        } else {
                                                            this.v = pm.X2(rf6.I((int) n4.a(), z17 ? "ActionUniqueGiftResaleSoldOutbound" : "ActionUniqueGiftResaleOutbound"));
                                                        }
                                                    } else if (n4.a == xkVar) {
                                                        this.v = T5(pm.X2(rf6.Z(c4() ? 2131754520 : 2131754524, n4.d())), "un1", m217);
                                                    } else {
                                                        this.v = T5(pm.X2(rf6.I((int) n4.a(), c4() ? "ActionUniqueGiftResaleOutbound" : "ActionUniqueGiftResaleInbound")), "un1", m217);
                                                    }
                                                }
                                            }
                                        } else if (ldcVar.upgrade) {
                                            bnc bncVar12 = ldcVar.peer;
                                            if (bncVar12 != null) {
                                                long n6 = nth.n(bncVar12);
                                                this.v = T5(pm.X2(rf6.L0(2131754504)), "un1", n6 >= 0 ? m2(abstractMap, bm6Var, n6) : x0(abstractMap2, bm6Var2, -n6));
                                            } else if (iif.D(m216)) {
                                                this.v = pm.X2(rf6.L0(2131754502));
                                            } else {
                                                this.v = T5(pm.X2(rf6.L0(c4() ? 2131754503 : 2131754505)), "un1", m216);
                                            }
                                        } else {
                                            long D02 = D0();
                                            bnc bncVar13 = ldcVar.from_id;
                                            if (bncVar13 != null) {
                                                D02 = nth.n(bncVar13);
                                            }
                                            TLObject m219 = D02 >= 0 ? m2(abstractMap, bm6Var, D02) : x0(abstractMap2, bm6Var2, -D02);
                                            if (ldcVar.craft) {
                                                this.v = pm.X2(rf6.L0(2131754526));
                                            } else {
                                                bnc bncVar14 = ldcVar.peer;
                                                if (bncVar14 != null) {
                                                    long n7 = nth.n(bncVar14);
                                                    TLObject m220 = n7 >= 0 ? m2(abstractMap, bm6Var, n7) : x0(abstractMap2, bm6Var2, -n7);
                                                    SpannableStringBuilder X23 = pm.X2(rf6.L0(2131754506));
                                                    this.v = X23;
                                                    CharSequence T512 = T5(X23, "un1", m219);
                                                    this.v = T512;
                                                    this.v = T5(T512, "un2", m220);
                                                } else if (ldcVar.assigned) {
                                                    StringBuilder sb3 = new StringBuilder();
                                                    sb3.append(ldcVar.gift.title);
                                                    sb3.append(" #");
                                                    this.v = T5(pm.X2(rf6.Z(2131754507, zo6.m(ldcVar.gift.num, ',', sb3))), "un1", m219);
                                                } else {
                                                    this.v = T5(pm.X2(rf6.L0(c4() ? 2131754508 : 2131754509)), "un1", m219);
                                                }
                                            }
                                        }
                                    } else {
                                        iqb iqbVar10 = x0;
                                        if (gacVar3 instanceof rbc) {
                                            if (tLObject3 instanceof s8d) {
                                                s8d s8dVar3 = (s8d) tLObject3;
                                                if (s8dVar3.self) {
                                                    T5 = T5(pm.X2(rf6.L0(2131754635)), "un1", m2(abstractMap, bm6Var, facVar11.peer_id.user_id));
                                                    this.v = T5;
                                                } else if (iif.C(s8dVar3.id)) {
                                                    T5 = TextUtils.replace(pm.X2(rf6.L0(2131754636)), new String[]{"un1"}, new CharSequence[]{rf6.L0(2131744343)});
                                                    this.v = T5;
                                                }
                                                indexOf = T5.toString().indexOf("un2");
                                                if (indexOf != -1) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(this.v);
                                                    wj0 h2 = wj0.h();
                                                    gac gacVar4 = this.k.action;
                                                    String e2 = h2.e(gacVar4.amount, gacVar4.currency);
                                                    if ((this.k.action.flags & 1) != 0) {
                                                        e2 = String.format("%.2f", Double.valueOf(r4.cryptoAmount * 1.0E-9d)) + " " + this.k.action.cryptoCurrency + " (~ " + ((Object) e2) + ")";
                                                    }
                                                    this.v = valueOf.replace(indexOf, indexOf + 3, (CharSequence) e2);
                                                }
                                            }
                                            T5 = T5(pm.X2(rf6.L0(2131754636)), "un1", tLObject3);
                                            this.v = T5;
                                            indexOf = T5.toString().indexOf("un2");
                                            if (indexOf != -1) {
                                            }
                                        } else if ((gacVar3 instanceof mbc) && ((mbc) gacVar3).boost_peer != null) {
                                            this.v = rf6.L0(2131753265);
                                        } else if (d0f.g(gacVar3, obc.class, mbc.class, sbc.class)) {
                                            if ((tLObject3 instanceof s8d) && ((s8d) tLObject3).self) {
                                                this.v = T5(pm.X2(rf6.L0(2131754635)), "un1", m2(abstractMap, bm6Var, this.k.peer_id.user_id));
                                            } else if (this.k.action instanceof sbc) {
                                                this.v = pm.X2(rf6.L0(2131754618));
                                            } else {
                                                this.v = T5(pm.X2(rf6.L0(2131754636)), "un1", tLObject3);
                                            }
                                            int indexOf3 = this.v.toString().indexOf("un2");
                                            if (indexOf3 != -1) {
                                                SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(this.v);
                                                wj0 h3 = wj0.h();
                                                gac gacVar5 = this.k.action;
                                                String e3 = h3.e(gacVar5.amount, gacVar5.currency);
                                                if ((this.k.action.flags & 1) != 0) {
                                                    e3 = String.format("%.2f", Double.valueOf(r4.cryptoAmount * 1.0E-9d)) + " " + this.k.action.cryptoCurrency + " (~ " + ((Object) e3) + ")";
                                                }
                                                this.v = valueOf2.replace(indexOf3, indexOf3 + 3, (CharSequence) e3);
                                            }
                                            this.v = n2b.c1(this.v);
                                        } else {
                                            fac facVar12 = this.k;
                                            gac gacVar6 = facVar12.action;
                                            if (gacVar6 instanceof sdc) {
                                                if (c4()) {
                                                    this.v = rf6.L0(2131754483);
                                                } else {
                                                    this.v = T5(pm.X2(rf6.L0(2131754543)), "un1", tLObject3);
                                                }
                                            } else if (gacVar6 instanceof tdc) {
                                                TLRPC.Photo photo = gacVar6.photo;
                                                if (photo == null || (arrayList = photo.video_sizes) == null || arrayList.isEmpty()) {
                                                    this.v = rf6.L0(2131754540);
                                                } else {
                                                    this.v = rf6.L0(2131754536);
                                                }
                                            } else if (gacVar6 instanceof yac) {
                                                bnc bncVar15 = facVar12.peer_id;
                                                if (bncVar15 != null) {
                                                    long j10 = bncVar15.channel_id;
                                                    if (j10 != 0) {
                                                        iqbVar5 = x0(abstractMap2, bm6Var2, j10);
                                                        if (gd2.T(iqbVar5) || iqbVar5.megagroup) {
                                                            if (b4()) {
                                                                if (W4()) {
                                                                    this.v = T5(rf6.L0(2131754658), "un1", tLObject3);
                                                                } else {
                                                                    this.v = T5(rf6.L0(2131754660), "un1", tLObject3);
                                                                }
                                                            } else if (W4()) {
                                                                this.v = rf6.L0(2131754490);
                                                            } else {
                                                                this.v = rf6.L0(2131754492);
                                                            }
                                                        } else if (W4()) {
                                                            this.v = rf6.L0(2131754652);
                                                        } else {
                                                            this.v = rf6.L0(2131754654);
                                                        }
                                                    }
                                                }
                                                iqbVar5 = null;
                                                if (gd2.T(iqbVar5)) {
                                                }
                                                if (b4()) {
                                                }
                                            } else if (gacVar6 instanceof zac) {
                                                bnc bncVar16 = facVar12.peer_id;
                                                if (bncVar16 != null) {
                                                    long j11 = bncVar16.channel_id;
                                                    if (j11 != 0) {
                                                        iqbVar4 = x0(abstractMap2, bm6Var2, j11);
                                                        if (!gd2.T(iqbVar4) && !iqbVar4.megagroup) {
                                                            this.v = rf6.L0(2131754653).replace("un2", this.k.action.title);
                                                        } else if (b4()) {
                                                            this.v = T5(rf6.L0(2131754659).replace("un2", this.k.action.title), "un1", tLObject3);
                                                        } else {
                                                            this.v = rf6.L0(2131754491).replace("un2", this.k.action.title);
                                                        }
                                                    }
                                                }
                                                iqbVar4 = null;
                                                if (!gd2.T(iqbVar4)) {
                                                }
                                                if (b4()) {
                                                }
                                            } else if (gacVar6 instanceof vac) {
                                                bnc bncVar17 = facVar12.peer_id;
                                                if (bncVar17 != null) {
                                                    long j12 = bncVar17.channel_id;
                                                    if (j12 != 0) {
                                                        iqbVar3 = x0(abstractMap2, bm6Var2, j12);
                                                        if (!gd2.T(iqbVar3) && !iqbVar3.megagroup) {
                                                            this.v = rf6.L0(2131754651);
                                                        } else if (b4()) {
                                                            this.v = T5(rf6.L0(2131754572), "un1", tLObject3);
                                                        } else {
                                                            this.v = rf6.L0(2131754486);
                                                        }
                                                    }
                                                }
                                                iqbVar3 = null;
                                                if (!gd2.T(iqbVar3)) {
                                                }
                                                if (b4()) {
                                                }
                                            } else if (!(gacVar6 instanceof TLRPC.TL_messageActionTTLChange)) {
                                                String str9 = ", ";
                                                if (gacVar6 instanceof wcc) {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    ArrayList<bnc> arrayList5 = ((wcc) this.k.action).peers;
                                                    int size2 = arrayList5.size();
                                                    int i12 = 0;
                                                    int i13 = 0;
                                                    int i14 = 0;
                                                    int i15 = 0;
                                                    while (i15 < size2) {
                                                        bnc bncVar18 = arrayList5.get(i15);
                                                        i15++;
                                                        bnc bncVar19 = bncVar18;
                                                        ArrayList<bnc> arrayList6 = arrayList5;
                                                        boolean z18 = bncVar19 instanceof wnc;
                                                        if (z18) {
                                                            str4 = str9;
                                                            str5 = str8;
                                                            tLObject = gg7.w1(i2).b2(Long.valueOf(bncVar19.user_id));
                                                            if (tLObject == null) {
                                                                tLObject = m2(abstractMap, bm6Var, bncVar19.user_id);
                                                            }
                                                        } else {
                                                            str4 = str9;
                                                            str5 = str8;
                                                            if (bncVar19 instanceof unc) {
                                                                tLObject = gg7.w1(i2).O0(Long.valueOf(bncVar19.chat_id));
                                                                if (tLObject == null) {
                                                                    tLObject = x0(abstractMap2, bm6Var2, bncVar19.chat_id);
                                                                }
                                                            } else if (bncVar19 instanceof snc) {
                                                                tLObject = gg7.w1(i2).O0(Long.valueOf(bncVar19.channel_id));
                                                                if (tLObject == null) {
                                                                    tLObject = x0(abstractMap2, bm6Var2, bncVar19.channel_id);
                                                                }
                                                            } else {
                                                                tLObject = null;
                                                            }
                                                        }
                                                        if (z18) {
                                                            i12++;
                                                        } else if (bncVar19 instanceof unc) {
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
                                                        this.v = rf6.J0(i12, "ActionRequestedPeerUserPlural");
                                                    } else if (i13 > 0 && i13 != arrayList4.size()) {
                                                        this.v = rf6.J0(i13, "ActionRequestedPeerChannelPlural");
                                                    } else if (i14 <= 0 || i14 == arrayList4.size()) {
                                                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                                                        int i16 = 0;
                                                        while (i16 < arrayList4.size()) {
                                                            String str12 = str11;
                                                            spannableStringBuilder5.append(T5(str12, str12, (TLObject) arrayList4.get(i16)));
                                                            String str13 = str10;
                                                            if (i16 < arrayList4.size() - 1) {
                                                                spannableStringBuilder5.append((CharSequence) str13);
                                                            }
                                                            i16++;
                                                            str11 = str12;
                                                            str10 = str13;
                                                        }
                                                        this.v = pm.L2(rf6.L0(2131754571), spannableStringBuilder5, str11);
                                                    } else {
                                                        this.v = rf6.J0(i14, "ActionRequestedPeerChatPlural");
                                                    }
                                                    s8d b22 = gg7.w1(i2).b2(Long.valueOf(D0()));
                                                    if (b22 == null) {
                                                        b22 = m2(abstractMap, bm6Var, D0());
                                                    }
                                                    this.v = T5(this.v, "un2", b22);
                                                } else if (gacVar6 instanceof edc) {
                                                    edc edcVar = (edc) gacVar6;
                                                    bnc bncVar20 = facVar12.peer_id;
                                                    if (bncVar20 != null) {
                                                        long j13 = bncVar20.channel_id;
                                                        if (j13 != 0) {
                                                            iqbVar2 = x0(abstractMap2, bm6Var2, j13);
                                                            if (iqbVar2 != null || iqbVar2.megagroup) {
                                                                j = edcVar.auto_setting_from;
                                                                if (j == 0) {
                                                                    this.t2 = true;
                                                                    if (j == zhf.h(i2).n) {
                                                                        this.v = pm.X2(rf6.Z(2131753813, rf6.c0(edcVar.period)));
                                                                    } else {
                                                                        TLObject tLObject4 = bm6Var != null ? (TLObject) bm6Var.f(edcVar.auto_setting_from) : null;
                                                                        if (tLObject4 == null && abstractMap != null) {
                                                                            tLObject4 = (TLObject) abstractMap.get(Long.valueOf(edcVar.auto_setting_from));
                                                                        }
                                                                        if (tLObject4 == null && abstractMap2 != null) {
                                                                            tLObject4 = (TLObject) abstractMap2.get(Long.valueOf(edcVar.auto_setting_from));
                                                                        }
                                                                        if (tLObject4 == null) {
                                                                            tLObject4 = edcVar.auto_setting_from > 0 ? gg7.w1(i2).b2(Long.valueOf(edcVar.auto_setting_from)) : gg7.w1(i2).O0(Long.valueOf(-edcVar.auto_setting_from));
                                                                        }
                                                                        if (tLObject4 != null) {
                                                                            tLObject3 = tLObject4;
                                                                        }
                                                                        this.v = T5(pm.X2(rf6.Z(2131753814, rf6.c0(edcVar.period))), "un1", tLObject3);
                                                                    }
                                                                } else if (edcVar.period != 0) {
                                                                    boolean b4 = b4();
                                                                    int i17 = edcVar.period;
                                                                    if (b4) {
                                                                        this.v = rf6.Z(2131754530, rf6.c0(i17));
                                                                    } else {
                                                                        this.v = T5(rf6.Z(2131754534, rf6.c0(i17)), "un1", tLObject3);
                                                                    }
                                                                } else if (b4()) {
                                                                    this.v = rf6.L0(2131754529);
                                                                } else {
                                                                    this.v = T5(rf6.L0(2131754531), "un1", tLObject3);
                                                                }
                                                            } else {
                                                                int i18 = edcVar.period;
                                                                if (i18 != 0) {
                                                                    this.v = rf6.Z(2131754533, rf6.c0(i18));
                                                                } else {
                                                                    this.v = rf6.L0(2131754532);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    iqbVar2 = null;
                                                    if (iqbVar2 != null) {
                                                    }
                                                    j = edcVar.auto_setting_from;
                                                    if (j == 0) {
                                                    }
                                                } else if (gacVar6 instanceof TLRPC.TL_messageActionLoginUnknownLocation) {
                                                    long j14 = facVar12.date * 1000;
                                                    String valueOf3 = (rf6.D0().o0() == null || rf6.D0().B0() == null) ? String.valueOf(this.k.date) : rf6.Z(2131742092, rf6.D0().B0().format(j14), rf6.D0().o0().format(j14));
                                                    s8d f = zhf.h(i2).f();
                                                    if (f == null) {
                                                        f = m2(abstractMap, bm6Var, this.k.peer_id.user_id);
                                                    }
                                                    String j15 = f != null ? iif.j(f) : "";
                                                    gac gacVar7 = this.k.action;
                                                    this.v = rf6.Z(2131747459, j15, valueOf3, gacVar7.title, gacVar7.address);
                                                } else if ((gacVar6 instanceof TLRPC.TL_messageActionUserJoined) || (gacVar6 instanceof hbc)) {
                                                    str = "";
                                                    this.v = rf6.Z(2131747579, iif.r(s8dVar));
                                                } else if (gacVar6 instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                                                    this.v = rf6.Z(2131747578, iif.r(s8dVar));
                                                } else if (gacVar6 instanceof TLRPC.TL_messageEncryptedAction) {
                                                    TLRPC.DecryptedMessageAction decryptedMessageAction = gacVar6.encryptedAction;
                                                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) {
                                                        if (b4()) {
                                                            this.v = rf6.L0(2131754527);
                                                        } else {
                                                            this.v = T5(rf6.L0(2131754528), "un1", tLObject3);
                                                        }
                                                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) {
                                                        TLRPC.TL_decryptedMessageActionSetMessageTTL tL_decryptedMessageActionSetMessageTTL = (TLRPC.TL_decryptedMessageActionSetMessageTTL) decryptedMessageAction;
                                                        if (tL_decryptedMessageActionSetMessageTTL.ttl_seconds != 0) {
                                                            if (b4()) {
                                                                this.v = rf6.Z(2131748191, rf6.c0(tL_decryptedMessageActionSetMessageTTL.ttl_seconds));
                                                            } else {
                                                                this.v = rf6.Z(2131748192, iif.j(s8dVar), rf6.c0(tL_decryptedMessageActionSetMessageTTL.ttl_seconds));
                                                            }
                                                        } else if (b4()) {
                                                            this.v = rf6.L0(2131748189);
                                                        } else {
                                                            this.v = rf6.Z(2131748190, iif.j(s8dVar));
                                                        }
                                                    }
                                                } else if (gacVar6 instanceof ycc) {
                                                    if (b4()) {
                                                        this.v = rf6.L0(2131754527);
                                                    } else {
                                                        this.v = T5(rf6.L0(2131754528), "un1", tLObject3);
                                                    }
                                                } else if (gacVar6 instanceof TLRPC.TL_messageActionCreatedBroadcastList) {
                                                    this.v = rf6.L0(2131742147);
                                                } else if (gacVar6 instanceof oac) {
                                                    bnc bncVar21 = facVar12.peer_id;
                                                    if (bncVar21 != null) {
                                                        long j16 = bncVar21.channel_id;
                                                        if (j16 != 0) {
                                                            iqbVar = x0(abstractMap2, bm6Var2, j16);
                                                            if (gd2.T(iqbVar) || !iqbVar.megagroup) {
                                                                this.v = rf6.L0(2131754650);
                                                            } else {
                                                                this.v = rf6.L0(2131754648);
                                                            }
                                                        }
                                                    }
                                                    iqbVar = null;
                                                    if (gd2.T(iqbVar)) {
                                                    }
                                                    this.v = rf6.L0(2131754650);
                                                } else if (gacVar6 instanceof ebc) {
                                                    this.v = rf6.L0(2131754596);
                                                } else if (gacVar6 instanceof pac) {
                                                    this.v = rf6.L0(2131754596);
                                                } else if (gacVar6 instanceof scc) {
                                                    r0(s8dVar == null ? x0(abstractMap2, bm6Var2, facVar12.peer_id.channel_id) : null, s8dVar);
                                                } else if (gacVar6 instanceof bcc) {
                                                    this.v = rf6.L0(2131748936);
                                                } else if (gacVar6 instanceof zdc) {
                                                    this.v = rf6.L0(2131743436);
                                                    zdc zdcVar = (zdc) this.k.action;
                                                    gyb gybVar = new gyb();
                                                    gybVar.icon_emoji_id = zdcVar.icon_emoji_id;
                                                    gybVar.title = zdcVar.title;
                                                    gybVar.icon_color = zdcVar.icon_color;
                                                    this.w = pm.L2(rf6.L0(2131743414), xq4.j(gybVar, null, null), "%s");
                                                } else if (gacVar6 instanceof aec) {
                                                    aec aecVar = (aec) gacVar6;
                                                    if (s8dVar != null) {
                                                        str3 = uv2.o(s8dVar.first_name, s8dVar.last_name);
                                                    } else if (iqbVar10 != null) {
                                                        str3 = iqbVar10.title;
                                                        s8dVar = iqbVar10;
                                                    } else {
                                                        str3 = null;
                                                        s8dVar = null;
                                                    }
                                                    String trim = str3 != null ? str3.trim() : "DELETED";
                                                    gac gacVar8 = this.k.action;
                                                    int i19 = gacVar8.flags;
                                                    if ((i19 & 8) > 0) {
                                                        if (((aec) gacVar8).hidden) {
                                                            this.v = T5(rf6.L0(2131743432), "%s", s8dVar);
                                                            this.w = rf6.L0(2131743433);
                                                        } else {
                                                            this.v = T5(rf6.L0(2131743418), "%s", s8dVar);
                                                            this.w = rf6.L0(2131743419);
                                                        }
                                                    } else if ((i19 & 4) > 0) {
                                                        if (((aec) gacVar8).closed) {
                                                            this.v = T5(rf6.L0(2131743439), "%s", s8dVar);
                                                            this.w = rf6.L0(2131743440);
                                                        } else {
                                                            this.v = T5(rf6.L0(2131743420), "%s", s8dVar);
                                                            this.w = rf6.L0(2131743421);
                                                        }
                                                    } else if ((i19 & 2) != 0) {
                                                        int i20 = i19 & 1;
                                                        Drawable[] drawableArr = this.j2;
                                                        if (i20 != 0) {
                                                            gyb gybVar2 = new gyb();
                                                            gybVar2.icon_emoji_id = aecVar.icon_emoji_id;
                                                            gybVar2.title = aecVar.title;
                                                            gybVar2.icon_color = uq4.k[0];
                                                            CharSequence j17 = xq4.j(gybVar2, null, drawableArr);
                                                            this.v = pm.L2(pm.L2(rf6.L0(2131743442), trim, "%1$s"), j17, "%2$s");
                                                            this.w = rf6.L0(2131743424);
                                                            this.x = pm.L2(rf6.L0(2131743441), j17, "%s");
                                                        } else {
                                                            gyb gybVar3 = new gyb();
                                                            gybVar3.icon_emoji_id = aecVar.icon_emoji_id;
                                                            str = "";
                                                            gybVar3.title = str;
                                                            gybVar3.icon_color = uq4.k[0];
                                                            CharSequence j18 = xq4.j(gybVar3, null, drawableArr);
                                                            this.v = pm.L2(pm.L2(rf6.L0(2131743430), trim, "%1$s"), j18, "%2$s");
                                                            this.w = rf6.L0(2131743431);
                                                            this.x = pm.L2(rf6.L0(2131743429), j18, "%s");
                                                        }
                                                    } else {
                                                        str = "";
                                                        if ((i19 & 1) != 0) {
                                                            this.v = pm.L2(pm.L2(rf6.L0(2131743423), trim, "%1$s"), aecVar.title, "%2$s");
                                                            this.w = rf6.L0(2131743424);
                                                            this.x = pm.L2(rf6.L0(2131743422), aecVar.title, "%s");
                                                        }
                                                    }
                                                } else {
                                                    str = "";
                                                    if (gacVar6 instanceof kbc) {
                                                        n0(s8dVar);
                                                    } else if (gacVar6 instanceof gbc) {
                                                        gbc gbcVar = (gbc) gacVar6;
                                                        if (c4()) {
                                                            this.v = rf6.L0(2131751749);
                                                        } else if (gbcVar.missed) {
                                                            this.v = rf6.L0(2131751753);
                                                        } else {
                                                            this.v = rf6.L0(2131751754);
                                                        }
                                                        int i21 = gbcVar.duration;
                                                        if (i21 > 0) {
                                                            String o = rf6.o(i21);
                                                            String Z = rf6.Z(2131752550, this.v, o);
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
                                                                spannableString4.setSpan(new xef(Typeface.DEFAULT), indexOf4, length, 0);
                                                                this.v = spannableString4;
                                                            }
                                                        }
                                                    } else if (gacVar6 instanceof rcc) {
                                                        rcc rccVar = (rcc) gacVar6;
                                                        boolean z19 = rccVar.reason instanceof eoc;
                                                        if (D3() && this.k.from_id.user_id == zhf.h(i2).e()) {
                                                            boolean z20 = rccVar.video;
                                                            if (z19) {
                                                                if (z20) {
                                                                    this.v = rf6.L0(2131752551);
                                                                } else {
                                                                    this.v = rf6.L0(2131752558);
                                                                }
                                                            } else if (z20) {
                                                                this.v = rf6.L0(2131752552);
                                                            } else {
                                                                this.v = rf6.L0(2131752559);
                                                            }
                                                        } else if (!z19) {
                                                            boolean z21 = rccVar.reason instanceof boc;
                                                            boolean z22 = rccVar.video;
                                                            if (z21) {
                                                                if (z22) {
                                                                    this.v = rf6.L0(2131752554);
                                                                } else {
                                                                    this.v = rf6.L0(2131752561);
                                                                }
                                                            } else if (z22) {
                                                                this.v = rf6.L0(2131752556);
                                                            } else {
                                                                this.v = rf6.L0(2131752563);
                                                            }
                                                        } else if (rccVar.video) {
                                                            this.v = rf6.L0(2131752553);
                                                        } else {
                                                            this.v = rf6.L0(2131752560);
                                                        }
                                                        int i22 = rccVar.duration;
                                                        if (i22 > 0) {
                                                            String o2 = rf6.o(i22);
                                                            String Z2 = rf6.Z(2131752550, this.v, o2);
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
                                                                spannableString5.setSpan(new xef(Typeface.DEFAULT), indexOf5, length2, 0);
                                                                this.v = spannableString5;
                                                            }
                                                        }
                                                    } else if (gacVar6 instanceof ncc) {
                                                        q0(m2(abstractMap, bm6Var, D0()), false);
                                                    } else if (gacVar6 instanceof occ) {
                                                        q0(m2(abstractMap, bm6Var, D0()), true);
                                                    } else {
                                                        boolean z23 = gacVar6 instanceof jac;
                                                        if (z23) {
                                                            jac jacVar = (jac) gacVar6;
                                                            String str16 = jacVar.domain;
                                                            jlb jlbVar = jacVar.app;
                                                            if (jacVar.from_request) {
                                                                this.v = rf6.L0(2131754679);
                                                            } else if (jlbVar != null) {
                                                                String str17 = jlbVar.title;
                                                                if (str17 == null) {
                                                                    str17 = str;
                                                                }
                                                                String L05 = rf6.L0(2131754680);
                                                                int indexOf6 = L05.indexOf("%1$s");
                                                                SpannableString spannableString6 = new SpannableString(String.format(L05, str17));
                                                                s8d m221 = m2(abstractMap, bm6Var, D0());
                                                                if (indexOf6 >= 0 && m221 != null && (p2 = iif.p(m221)) != null) {
                                                                    StringBuilder sb4 = new StringBuilder("https://");
                                                                    dd8.r(sb4, gg7.w1(i2).S2, "/", p2, "/");
                                                                    sb4.append(jlbVar.short_name);
                                                                    spannableString6.setSpan(new fff(sb4.toString()), indexOf6, str17.length() + indexOf6, 33);
                                                                }
                                                                this.v = spannableString6;
                                                            } else {
                                                                if (str16 == null) {
                                                                    str16 = str;
                                                                }
                                                                String L06 = rf6.L0(2131754681);
                                                                int indexOf7 = L06.indexOf("%1$s");
                                                                SpannableString spannableString7 = new SpannableString(String.format(L06, str16));
                                                                if (indexOf7 >= 0 && !TextUtils.isEmpty(str16)) {
                                                                    spannableString7.setSpan(new fff("http://".concat(str16)), indexOf7, str16.length() + indexOf7, 33);
                                                                }
                                                                this.v = spannableString7;
                                                            }
                                                        } else if ((gacVar6 instanceof hac) || (z23 && ((jac) gacVar6).attach_menu)) {
                                                            this.v = rf6.L0(2131754682);
                                                        } else if (gacVar6 instanceof zcc) {
                                                            zcc zccVar = (zcc) gacVar6;
                                                            StringBuilder sb5 = new StringBuilder();
                                                            int size3 = zccVar.types.size();
                                                            for (int i23 = 0; i23 < size3; i23++) {
                                                                suc sucVar = zccVar.types.get(i23);
                                                                if (sb5.length() > 0) {
                                                                    sb5.append(", ");
                                                                }
                                                                if (sucVar == suc.s) {
                                                                    sb5.append(rf6.L0(2131754669));
                                                                } else if (sucVar == suc.d) {
                                                                    sb5.append(rf6.L0(2131754675));
                                                                } else if (sucVar == suc.a) {
                                                                    sb5.append(rf6.L0(2131754678));
                                                                } else if (sucVar == suc.r) {
                                                                    sb5.append(rf6.L0(2131754674));
                                                                } else if (sucVar == suc.h) {
                                                                    sb5.append(rf6.L0(2131754671));
                                                                } else if (sucVar == suc.c) {
                                                                    sb5.append(rf6.L0(2131754676));
                                                                } else if (sucVar == suc.e) {
                                                                    sb5.append(rf6.L0(2131754673));
                                                                } else if (sucVar == suc.y) {
                                                                    sb5.append(rf6.L0(2131754666));
                                                                } else if (sucVar == suc.b) {
                                                                    sb5.append(rf6.L0(2131754677));
                                                                } else if (sucVar == suc.w) {
                                                                    sb5.append(rf6.L0(2131754668));
                                                                } else if (sucVar == suc.f) {
                                                                    sb5.append(rf6.L0(2131754672));
                                                                } else if (sucVar == suc.n) {
                                                                    sb5.append(rf6.L0(2131754670));
                                                                } else if (sucVar == suc.x) {
                                                                    sb5.append(rf6.L0(2131754667));
                                                                }
                                                            }
                                                            bnc bncVar22 = this.k.peer_id;
                                                            this.v = rf6.Z(2131754665, iif.j(bncVar22 != null ? m2(abstractMap, bm6Var, bncVar22.user_id) : null), sb5.toString());
                                                        } else if (gacVar6 instanceof dec) {
                                                            this.v = rf6.Z(2131754662, ((dec) gacVar6).text);
                                                        } else if (gacVar6 instanceof adc) {
                                                            dtb dtbVar = ((adc) gacVar6).theme;
                                                            CharSequence f2 = d0f.f(dtbVar);
                                                            if (f2 != null && (dtbVar instanceof ftb)) {
                                                                CharSequence spannableStringBuilder6 = new SpannableStringBuilder(f2);
                                                                d0f.e(((ftb) dtbVar).gift);
                                                                f2 = spannableStringBuilder6;
                                                            }
                                                            String j19 = iif.j(s8dVar);
                                                            boolean z24 = s8dVar == null && iqbVar10 != null;
                                                            if (z24) {
                                                                j19 = iqbVar10.title;
                                                            }
                                                            boolean D2 = iif.D(s8dVar);
                                                            if (TextUtils.isEmpty(f2)) {
                                                                this.v = D2 ? rf6.U(2131752124, new Object[0]) : rf6.U(z24 ? 2131752211 : 2131752125, j19, f2);
                                                            } else {
                                                                this.v = D2 ? rf6.U(2131752127, f2) : rf6.U(z24 ? 2131752212 : 2131752128, j19, f2);
                                                            }
                                                        } else if (gacVar6 instanceof cbc) {
                                                            if (iif.D(s8dVar)) {
                                                                this.v = gd2.U(i2, this.k.peer_id.channel_id) ? rf6.L0(2131745702) : rf6.L0(2131745698);
                                                            } else {
                                                                this.v = T5(rf6.L0(2131743184), "un1", tLObject3);
                                                            }
                                                        } else if (gacVar6 instanceof jcc) {
                                                            jcc jccVar = (jcc) gacVar6;
                                                            if (!gd2.T(iqbVar10) || iqbVar10 == null || !iqbVar10.broadcast) {
                                                                boolean c4 = c4();
                                                                long j20 = jccVar.stars;
                                                                if (c4) {
                                                                    this.v = rf6.I((int) j20, "PaidMessagesPriceUpdatedOut");
                                                                } else {
                                                                    this.v = T5(rf6.I((int) j20, "PaidMessagesPriceUpdated"), "un1", tLObject3);
                                                                }
                                                            } else if ((jccVar.flags & 1) != 0) {
                                                                long j21 = jccVar.stars;
                                                                if (j21 > 0) {
                                                                    this.v = T5(rf6.I((int) j21, "PostSuggestionsPriceUpdated"), "un1", tLObject3);
                                                                } else {
                                                                    this.v = T5(rf6.L0(2131746621), "un1", tLObject3);
                                                                }
                                                            } else {
                                                                this.v = T5(rf6.L0(2131746622), "un1", tLObject3);
                                                            }
                                                        } else if (gacVar6 instanceof icc) {
                                                            if (c4()) {
                                                                fac facVar13 = this.k;
                                                                bnc bncVar23 = facVar13.saved_peer_id;
                                                                this.v = T5(rf6.L0(2131747718), "un1", bncVar23 != null ? m2(abstractMap, bm6Var, nth.n(bncVar23)) : m2(abstractMap, bm6Var, nth.n(facVar13.peer_id)));
                                                            } else {
                                                                this.v = T5(rf6.L0(2131747719), "un1", tLObject3);
                                                            }
                                                        } else if (gacVar6 instanceof lcc) {
                                                            lcc lccVar = (lcc) gacVar6;
                                                            if (c4()) {
                                                                fac facVar14 = this.k;
                                                                bnc bncVar24 = facVar14.saved_peer_id;
                                                                this.v = T5(rf6.I((int) lccVar.stars, "PaidMessagesRefundedOut"), "un1", bncVar24 != null ? m2(abstractMap, bm6Var, nth.n(bncVar24)) : m2(abstractMap, bm6Var, nth.n(facVar14.peer_id)));
                                                            } else {
                                                                this.v = T5(rf6.I((int) lccVar.stars, "PaidMessagesRefunded"), "un1", tLObject3);
                                                            }
                                                        } else if (gacVar6 instanceof ydc) {
                                                            ydc ydcVar = (ydc) gacVar6;
                                                            boolean isEmpty2 = ydcVar.completed.isEmpty();
                                                            int intValue = !ydcVar.completed.isEmpty() ? ydcVar.completed.get(0).intValue() : !ydcVar.incompleted.isEmpty() ? ydcVar.incompleted.get(0).intValue() : 0;
                                                            z77 z77Var = this.C;
                                                            if (z77Var != null && (s1(z77Var.k) instanceof kgc)) {
                                                                kgc kgcVar2 = (kgc) s1(this.C.k);
                                                                for (int i24 = 0; i24 < kgcVar2.todo.list.size(); i24++) {
                                                                    p1dVar = kgcVar2.todo.list.get(i24);
                                                                    if (p1dVar.id == intValue) {
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                            p1dVar = null;
                                                            if (p1dVar != null) {
                                                                ave.M();
                                                                Spannable h0 = h0(p1dVar);
                                                                if (c4()) {
                                                                    this.v = rf6.U(!isEmpty2 ? 2131743473 : 2131743469, h0);
                                                                } else {
                                                                    this.v = T5(rf6.U(!isEmpty2 ? 2131743474 : 2131743470, h0), "un1", tLObject3);
                                                                }
                                                            } else if (c4()) {
                                                                this.v = rf6.L0(!isEmpty2 ? 2131743472 : 2131743468);
                                                            } else {
                                                                this.v = T5(rf6.L0(!isEmpty2 ? 2131743471 : 2131743467), "un1", tLObject3);
                                                            }
                                                        } else if (gacVar6 instanceof xdc) {
                                                            xdc xdcVar = (xdc) gacVar6;
                                                            boolean c42 = c4();
                                                            ArrayList<p1d> arrayList7 = xdcVar.list;
                                                            if (c42) {
                                                                int size4 = arrayList7.size();
                                                                ArrayList<p1d> arrayList8 = xdcVar.list;
                                                                if (size4 == 1) {
                                                                    this.v = rf6.U(2131743509, h0(arrayList8.get(0)));
                                                                } else {
                                                                    int size5 = arrayList8.size();
                                                                    ArrayList<p1d> arrayList9 = xdcVar.list;
                                                                    if (size5 == 2) {
                                                                        this.v = rf6.U(2131743505, h0(arrayList9.get(0)), h0(xdcVar.list.get(1)));
                                                                    } else {
                                                                        int size6 = arrayList9.size();
                                                                        ArrayList<p1d> arrayList10 = xdcVar.list;
                                                                        if (size6 == 3) {
                                                                            this.v = rf6.U(2131743507, h0(arrayList10.get(0)), h0(xdcVar.list.get(1)), h0(xdcVar.list.get(2)));
                                                                        } else if (arrayList10.size() >= 4) {
                                                                            this.v = rf6.F("TodoAddedMoreTasksOut", xdcVar.list.size() - 3, h0(xdcVar.list.get(0)), h0(xdcVar.list.get(1)), h0(xdcVar.list.get(2)));
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                int size7 = arrayList7.size();
                                                                ArrayList<p1d> arrayList11 = xdcVar.list;
                                                                if (size7 == 1) {
                                                                    this.v = T5(rf6.U(2131743510, h0(arrayList11.get(0))), "un1", tLObject3);
                                                                } else {
                                                                    int size8 = arrayList11.size();
                                                                    ArrayList<p1d> arrayList12 = xdcVar.list;
                                                                    if (size8 == 2) {
                                                                        this.v = T5(rf6.U(2131743506, h0(arrayList12.get(0)), h0(xdcVar.list.get(1))), "un1", tLObject3);
                                                                    } else {
                                                                        int size9 = arrayList12.size();
                                                                        ArrayList<p1d> arrayList13 = xdcVar.list;
                                                                        if (size9 == 3) {
                                                                            this.v = T5(rf6.U(2131743508, h0(arrayList13.get(0)), h0(xdcVar.list.get(1)), h0(xdcVar.list.get(2))), "un1", tLObject3);
                                                                        } else if (arrayList13.size() >= 4) {
                                                                            this.v = T5(rf6.F("TodoAddedMoreTasks", xdcVar.list.size() - 3, h0(xdcVar.list.get(0)), h0(xdcVar.list.get(1)), h0(xdcVar.list.get(2))), "un1", tLObject3);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else if (gacVar6 instanceof udc) {
                                                            String h4 = xq4.h(i2, nth.n(facVar12.peer_id));
                                                            if (h4 == null) {
                                                                iqb x07 = x0(abstractMap2, bm6Var2, -nth.n(this.k.peer_id));
                                                                if (x07 != null) {
                                                                    long j22 = x07.linked_monoforum_id;
                                                                    if (j22 != 0 && (x02 = x0(abstractMap2, bm6Var2, j22)) != null) {
                                                                        x07 = x02;
                                                                    }
                                                                }
                                                                h4 = nth.G(null, null, x07);
                                                            }
                                                            this.v = t0(h4, nth.l(m2(abstractMap, bm6Var, nth.n(this.k.saved_peer_id))));
                                                        } else if (gacVar6 instanceof idc) {
                                                            idc idcVar = (idc) gacVar6;
                                                            this.v = uy7.o(facVar12) ? uy7.q(idcVar) : uy7.t(idcVar);
                                                        } else {
                                                            boolean z25 = gacVar6 instanceof jdc;
                                                            xk xkVar2 = xk.a;
                                                            if (z25) {
                                                                jdc jdcVar = (jdc) gacVar6;
                                                                wk n8 = wk.n(jdcVar.price);
                                                                StringBuilder sb6 = new StringBuilder();
                                                                sb6.append(jdcVar.gift.title);
                                                                sb6.append(" #");
                                                                String m = zo6.m(jdcVar.gift.num, ',', sb6);
                                                                String t = nth.t(m2(abstractMap, bm6Var, nth.n(this.k.peer_id)));
                                                                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                                                                spannableStringBuilder7.append((CharSequence) pm.X2(rf6.Z(n8.a == xkVar2 ? b4() ? 2131749569 : 2131749572 : b4() ? 2131749563 : 2131749566, t, n8.d(), m)));
                                                                this.v = spannableStringBuilder7;
                                                            } else if (gacVar6 instanceof mac) {
                                                                mac macVar = (mac) gacVar6;
                                                                long n9 = nth.n(facVar12.peer_id);
                                                                long n10 = nth.n(this.k.from_id);
                                                                boolean z26 = n9 < 0 && gd2.V(x0(abstractMap2, bm6Var2, -n9));
                                                                boolean z27 = n9 > 0;
                                                                String t2 = nth.t(x0(abstractMap2, bm6Var2, macVar.community_id));
                                                                String t3 = n10 > 0 ? nth.t(m2(abstractMap, bm6Var, n10)) : nth.t(x0(abstractMap2, bm6Var2, -n10));
                                                                SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                                                                spannableStringBuilder8.append((CharSequence) qoh.a(this, t2, t3, z26, z27));
                                                                this.v = spannableStringBuilder8;
                                                            } else if (gacVar6 instanceof kdc) {
                                                                kdc kdcVar = (kdc) gacVar6;
                                                                wk n11 = wk.n(kdcVar.price);
                                                                StringBuilder sb7 = new StringBuilder();
                                                                sb7.append(kdcVar.gift.title);
                                                                sb7.append(" #");
                                                                String m3 = zo6.m(kdcVar.gift.num, ',', sb7);
                                                                String t4 = nth.t(m2(abstractMap, bm6Var, nth.n(this.k.peer_id)));
                                                                String d = n11.d();
                                                                boolean z28 = kdcVar.expired;
                                                                xk xkVar3 = n11.a;
                                                                this.v = pm.X2(rf6.Z(z28 ? xkVar3 == xkVar2 ? b4() ? 2131749570 : 2131749571 : b4() ? 2131749564 : 2131749565 : xkVar3 == xkVar2 ? b4() ? 2131749567 : 2131749568 : b4() ? 2131749561 : 2131749562, t4, d, m3));
                                                            } else if (gacVar6 instanceof tcc) {
                                                                tcc tccVar = (tcc) gacVar6;
                                                                if (b4()) {
                                                                    this.v = rf6.U(2131746710, i0(tccVar.answer.text, c4()));
                                                                } else {
                                                                    this.v = rf6.U(2131746711, nth.t(m2(abstractMap, bm6Var, nth.n(this.k.from_id))), i0(tccVar.answer.text, c4()));
                                                                }
                                                            } else if (gacVar6 instanceof ucc) {
                                                                ucc uccVar = (ucc) gacVar6;
                                                                if (b4()) {
                                                                    this.v = rf6.U(2131746693, i0(uccVar.answer.text, c4()));
                                                                } else {
                                                                    this.v = rf6.U(2131746694, nth.t(m2(abstractMap, bm6Var, nth.n(this.k.from_id))), i0(uccVar.answer.text, c4()));
                                                                }
                                                            } else if (gacVar6 instanceof hcc) {
                                                                hcc hccVar = (hcc) gacVar6;
                                                                boolean z29 = hccVar.new_value;
                                                                if (z29 == hccVar.prev_value) {
                                                                    this.v = rf6.L0(z29 ? 2131751349 : 2131751348);
                                                                } else if (b4()) {
                                                                    this.v = rf6.L0(hccVar.new_value ? 2131751347 : 2131751071);
                                                                } else {
                                                                    this.v = rf6.Z(hccVar.new_value ? 2131751350 : 2131751072, nth.t(m2(abstractMap, bm6Var, nth.n(this.k.peer_id))));
                                                                }
                                                            } else if (gacVar6 instanceof gcc) {
                                                                String t5 = nth.t(m2(abstractMap, bm6Var, nth.n(facVar12.peer_id)));
                                                                if (((gcc) gacVar6).new_value) {
                                                                    this.v = b4() ? rf6.L0(2131744904) : pm.X2(rf6.Z(2131744905, t5));
                                                                } else {
                                                                    this.v = b4() ? rf6.L0(2131744893) : pm.X2(rf6.Z(2131744894, t5));
                                                                }
                                                            } else if (gacVar6 instanceof xbc) {
                                                                xbc xbcVar = (xbc) gacVar6;
                                                                s8d m222 = m2(abstractMap, bm6Var, nth.n(facVar12.peer_id));
                                                                if (b4()) {
                                                                    this.v = T5(pm.X2(rf6.Z(2131742616, c.x(xbcVar.amount))), "un1", m222);
                                                                } else if (!iif.C(nth.n(this.k.peer_id)) || TextUtils.isEmpty(xbcVar.onramp_provider_name)) {
                                                                    boolean C = iif.C(nth.n(this.k.peer_id));
                                                                    long j23 = xbcVar.amount;
                                                                    if (C) {
                                                                        this.v = pm.X2(rf6.Z(2131742617, c.x(j23)));
                                                                    } else {
                                                                        this.v = T5(pm.X2(rf6.Z(2131742619, c.x(j23))), "un1", tLObject3);
                                                                    }
                                                                } else {
                                                                    this.v = pm.X2(rf6.Z(2131742618, c.x(xbcVar.amount), b53.d(xbcVar.onramp_provider_name, Locale.getDefault())));
                                                                }
                                                                if (b4()) {
                                                                    this.w = pm.X2(rf6.Z(2131742615, c.x(xbcVar.amount)));
                                                                } else if (!iif.C(nth.n(this.k.peer_id)) || TextUtils.isEmpty(xbcVar.onramp_provider_name)) {
                                                                    boolean C2 = iif.C(nth.n(this.k.peer_id));
                                                                    long j24 = xbcVar.amount;
                                                                    if (C2) {
                                                                        this.w = pm.X2(rf6.Z(2131742617, c.x(j24)));
                                                                    } else {
                                                                        this.w = pm.X2(rf6.Z(2131742619, c.x(j24)).replace("un1", str).trim());
                                                                    }
                                                                } else {
                                                                    this.w = pm.X2(rf6.Z(2131742618, c.x(xbcVar.amount), b53.d(xbcVar.onramp_provider_name, Locale.getDefault())));
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (gacVar6.ttl != 0) {
                                                if (b4()) {
                                                    this.v = rf6.Z(2131748191, rf6.c0(this.k.action.ttl));
                                                } else {
                                                    this.v = rf6.Z(2131748192, iif.j(s8dVar), rf6.c0(this.k.action.ttl));
                                                }
                                            } else if (b4()) {
                                                this.v = rf6.L0(2131748189);
                                            } else {
                                                this.v = rf6.Z(2131748190, iif.j(s8dVar));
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
                this.X2 = null;
                this.t3 = null;
                this.u3 = null;
            }
            s8dVar = null;
        }
        x0 = null;
        if (s8dVar == null) {
        }
        this.t2 = false;
        this.h1 = false;
        fac facVar15 = this.k;
        z = facVar15 instanceof whc;
        int i25 = this.K1;
        if (z) {
        }
        if (this.v == null) {
        }
        this.X2 = null;
        this.t3 = null;
        this.u3 = null;
    }

    public boolean s(boolean z, iqb iqbVar) {
        fac facVar;
        boolean K4 = K4();
        int i = this.K1;
        if (K4 && (facVar = this.k) != null && facVar.dialog_id == zhf.h(i).e()) {
            return true;
        }
        return (this.T == 0 && this.R0 == null && r(i, z, this.k, iqbVar)) || q3(this.k);
    }

    public final void s0(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        trc trcVar;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        boolean B2 = B2();
        fac facVar = this.k;
        if (B2) {
            ifc ifcVar = (ifc) facVar.media.extended_media.get(0);
            if (z) {
                s6(this.p0, Collections.singletonList(ifcVar.thumb));
            } else {
                this.p0 = new ArrayList(Collections.singletonList(ifcVar.thumb));
            }
            this.n0 = this.k;
            if (this.I1 == null) {
                R();
                return;
            }
            return;
        }
        if (facVar instanceof whc) {
            gac gacVar = facVar.action;
            if (gacVar instanceof yac) {
                TLRPC.Photo photo = gacVar.photo;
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
            if (TextUtils.isEmpty(this.u) && k3(this.n)) {
                if (!z || (arrayList = this.p0) == null) {
                    ArrayList arrayList13 = new ArrayList();
                    this.p0 = arrayList13;
                    arrayList13.addAll(this.n.thumbs);
                } else if (!arrayList.isEmpty()) {
                    s6(this.p0, this.n.thumbs);
                }
                this.n0 = this.n;
                return;
            }
            return;
        }
        if (s1(facVar) == null || (s1(this.k) instanceof vfc)) {
            fac facVar2 = this.k;
            if (facVar2 != null && (trcVar = facVar2.rich_message) != null) {
                TLRPC.Document b0 = b0(trcVar, qbi.b(trcVar.blocks));
                trc trcVar2 = this.k.rich_message;
                TLRPC.Photo X = trcVar2 != null ? X(trcVar2, qbi.b(trcVar2.blocks)) : null;
                if (b0 != null) {
                    if (k3(b0)) {
                        if (z) {
                            ArrayList arrayList14 = this.p0;
                            if (arrayList14 != null && !arrayList14.isEmpty()) {
                                s6(this.p0, b0.thumbs);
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
                        s6(this.p0, X.sizes);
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
            mfc mfcVar = this.a1;
            if (mfcVar == null) {
                if (this.V0 != null) {
                    if (!z || (arrayList2 = this.p0) == null) {
                        this.p0 = new ArrayList(this.V0.sizes);
                    } else if (!arrayList2.isEmpty()) {
                        s6(this.p0, this.V0.sizes);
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
            TLRPC.Photo photo2 = mfcVar.photo;
            TLRPC.Document document = mfcVar.document;
            if (photo2 != null) {
                if (!z || (arrayList3 = this.p0) == null) {
                    this.p0 = new ArrayList(photo2.sizes);
                } else if (!arrayList3.isEmpty()) {
                    s6(this.p0, photo2.sizes);
                }
                this.n0 = photo2;
                return;
            }
            if (document == null || !k3(document)) {
                return;
            }
            if (z) {
                ArrayList arrayList16 = this.p0;
                if (arrayList16 != null && !arrayList16.isEmpty()) {
                    s6(this.p0, document.thumbs);
                }
            } else {
                ArrayList arrayList17 = new ArrayList();
                this.p0 = arrayList17;
                arrayList17.addAll(document.thumbs);
            }
            this.n0 = document;
            return;
        }
        boolean z2 = s1(this.k) instanceof fgc;
        fac facVar3 = this.k;
        if (z2) {
            TLRPC.Photo photo3 = s1(facVar3).photo;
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
        boolean z4 = s1(facVar3) instanceof rfc;
        fac facVar4 = this.k;
        if (z4) {
            TLRPC.Photo photo4 = ((rfc) s1(facVar4)).video_cover;
            if (photo4 == null) {
                TLRPC.Document L0 = L0();
                if (k3(L0)) {
                    if (!z || (arrayList8 = this.p0) == null) {
                        ArrayList arrayList19 = new ArrayList();
                        this.p0 = arrayList19;
                        arrayList19.addAll(L0.thumbs);
                    } else if (!arrayList8.isEmpty()) {
                        s6(this.p0, L0.thumbs);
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
        boolean z5 = s1(facVar4) instanceof wfc;
        fac facVar5 = this.k;
        if (!z5) {
            if (s1(facVar5) instanceof ogc) {
                TLRPC.Photo photo5 = s1(this.k).webpage.photo;
                TLRPC.Document document2 = s1(this.k).webpage.document;
                if (photo5 != null) {
                    if (!z || (arrayList5 = this.p0) == null) {
                        this.p0 = new ArrayList(photo5.sizes);
                    } else if (!arrayList5.isEmpty()) {
                        s6(this.p0, photo5.sizes);
                    }
                    this.n0 = photo5;
                    return;
                }
                if (document2 == null || !k3(document2)) {
                    return;
                }
                if (z) {
                    ArrayList arrayList21 = this.p0;
                    if (arrayList21 != null && !arrayList21.isEmpty()) {
                        s6(this.p0, document2.thumbs);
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
        TLRPC.Document document3 = s1(facVar5).game.document;
        if (document3 != null && k3(document3)) {
            if (z) {
                ArrayList arrayList23 = this.p0;
                if (arrayList23 != null && !arrayList23.isEmpty()) {
                    s6(this.p0, document3.thumbs);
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
                s6(this.q0, photo6.sizes);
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

    public final CharSequence s2() {
        String str;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        fac facVar = this.k;
        if (facVar == null || (str = facVar.voiceTranscription) == null) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            String str2 = (!this.M2 || (tL_textWithEntities = this.k.translatedVoiceTranscription) == null) ? this.k.voiceTranscription : tL_textWithEntities.text;
            return !TextUtils.isEmpty(str2) ? wx3.m(str2, ave.i2.getFontMetricsInt(), false, null, 0) : str2;
        }
        SpannableString spannableString = new SpannableString(rf6.M0(2131747664, null));
        spannableString.setSpan(new ul2((byte) 3), 0, spannableString.length(), 33);
        return spannableString;
    }

    public final boolean s4() {
        fac facVar;
        ihc ihcVar;
        z77 z77Var = this.C;
        return ((z77Var != null && (z77Var.k instanceof uhc)) || (ihcVar = (facVar = this.k).reply_to) == null || ihcVar.story_id == 0 || (facVar.flags & 8) == 0) ? false : true;
    }

    public final boolean s5() {
        return (s1(this.k) instanceof ogc) && s1(this.k).webpage != null && !TextUtils.isEmpty(s1(this.k).webpage.embed_url) && "YouTube".equals(s1(this.k).webpage.site_name);
    }

    public final boolean t() {
        if (!y4() && !s3(this.k)) {
            if (s1(this.k) instanceof fgc) {
                return true;
            }
            if (s1(this.k) instanceof rfc) {
                return (f5(this.k) || G4() || V2() || u4()) ? false : true;
            }
            if (T3()) {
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
        udc udcVar;
        boolean z;
        boolean z2;
        fac facVar;
        fac facVar2 = this.k;
        if (facVar2 != null) {
            gac gacVar = facVar2.action;
            if (gacVar instanceof udc) {
                udcVar = (udc) gacVar;
                if (udcVar != null) {
                    return null;
                }
                wk m = wk.m(udcVar.price);
                long n = nth.n(this.k.peer_id);
                int i = this.K1;
                boolean z4 = gd2.z(i, 24, n);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                boolean z5 = false;
                if (udcVar.balance_too_low) {
                    zo6.v(null, null, 2131743780, new Object[]{str2}, spannableStringBuilder);
                    return spannableStringBuilder;
                }
                byte b = 2;
                if (udcVar.rejected) {
                    z77 z77Var = this.C;
                    if (z77Var == null || (facVar = z77Var.k) == null) {
                        z = false;
                        z2 = true;
                    } else {
                        long n2 = nth.n(facVar.from_id);
                        z2 = n2 == nth.n(this.C.k.saved_peer_id);
                        z = n2 == zhf.h(i).e();
                    }
                    zo6.v(null, null, TextUtils.isEmpty(udcVar.reject_comment) ? z ? 2131743782 : 2131743784 : z ? 2131743781 : 2131743783, new Object[]{z2 ? str : str2}, spannableStringBuilder);
                    if (!TextUtils.isEmpty(udcVar.reject_comment)) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.8f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        int length = spannableStringBuilder.length();
                        spannableStringBuilder.append('\"');
                        spannableStringBuilder.append((CharSequence) udcVar.reject_comment);
                        spannableStringBuilder.append('\"');
                        spannableStringBuilder.setSpan(new am(b, ws7.t3, z5), length, spannableStringBuilder.length(), 33);
                        return spannableStringBuilder;
                    }
                } else {
                    int g = (int) gg7.w1(i).r4.h.g(TimeUnit.HOURS);
                    int i2 = udcVar.schedule_date;
                    if (i2 > 0) {
                        zo6.v(null, null, udcVar.schedule_date > ConnectionsManager.getInstance(i).getCurrentTime() ? z4 ? 2131743778 : 2131743770 : z4 ? 2131743777 : 2131743769, new Object[]{str, rf6.x(i2, true)}, spannableStringBuilder);
                    } else {
                        zo6.v(null, null, z4 ? 2131743776 : 2131743768, new Object[]{str}, spannableStringBuilder);
                    }
                    if (m != null) {
                        xk xkVar = m.a;
                        if (!m.l()) {
                            xk xkVar2 = xk.b;
                            boolean z6 = xkVar == xkVar2;
                            String a0 = z4 ? rf6.a0(null, null, 2131743775, str2, m.b()) : rf6.a0(null, null, 2131743767, m.b());
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) n2b.e1(pm.X2(a0), xkVar == xkVar2));
                            int i3 = z6 ? z4 ? 2131743773 : 2131743765 : z4 ? 2131743774 : 2131743766;
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            zo6.v(null, null, i3, new Object[]{str, Integer.valueOf(g)}, spannableStringBuilder);
                            int i4 = z6 ? z4 ? 2131743771 : 2131743763 : z4 ? 2131743772 : 2131743764;
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            zo6.v(null, null, i4, new Object[]{str, Integer.valueOf(g)}, spannableStringBuilder);
                        }
                    }
                }
                return spannableStringBuilder;
            }
        }
        udcVar = null;
        if (udcVar != null) {
        }
    }

    public final int t1() {
        boolean z = this.y0;
        return this.z0 ? (z ? 1 : 0) | 2 : z ? 1 : 0;
    }

    public final boolean t4() {
        fac facVar;
        mfc mfcVar;
        return u4() && (facVar = this.k) != null && (mfcVar = facVar.media) != null && mfcVar.ttl_seconds == Integer.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x00b9, code lost:
    
        if ((r2 instanceof nfc) == false) goto L175;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(iqb iqbVar) {
        jqb jqbVar;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        jqb jqbVar2;
        if (s3(this.k)) {
            return false;
        }
        fac facVar = this.k;
        boolean z = this.r1;
        int i = this.K1;
        if (z && facVar.date < ConnectionsManager.getInstance(i).getCurrentTime() - 60) {
            return false;
        }
        if ((iqbVar != null && ((iqbVar.left || iqbVar.kicked) && (!iqbVar.megagroup || !iqbVar.has_link))) || facVar == null || facVar.peer_id == null) {
            return false;
        }
        gac gacVar = facVar.action;
        if ((gacVar != null && !(gacVar instanceof jbc)) || z3(facVar) || facVar.via_bot_id != 0 || facVar.id < 0) {
            return false;
        }
        mfc s1 = s1(facVar);
        if ((s1 != null && facVar.rich_message == null && (v4(s1.document) || H4(s1.document) || W2(s1.document, true) || (s1(facVar) instanceof xfc) || (s1(facVar) instanceof yfc) || (s1(facVar) instanceof mgc))) || facVar.paid_suggested_post_stars || facVar.paid_suggested_post_ton) {
            return false;
        }
        bnc bncVar = facVar.from_id;
        if (bncVar instanceof wnc) {
            long j = bncVar.user_id;
            if (j == facVar.peer_id.user_id) {
                if (j == zhf.h(i).e()) {
                    if (!(s1(facVar) instanceof yfc)) {
                    }
                }
            }
        }
        if (iqbVar == null && facVar.peer_id.channel_id != 0 && (iqbVar = gg7.w1(i).O0(Long.valueOf(facVar.peer_id.channel_id))) == null) {
            return false;
        }
        if (s1 != null && facVar.rich_message == null && !(s1 instanceof vfc) && !(s1 instanceof fgc) && !(s1 instanceof rfc) && !(s1 instanceof ogc) && !(s1 instanceof egc) && !(s1 instanceof kgc)) {
            return false;
        }
        if ((!gd2.T(iqbVar) || iqbVar.megagroup || (!iqbVar.creator && ((jqbVar2 = iqbVar.admin_rights) == null || !jqbVar2.edit_messages))) && (!facVar.out || iqbVar == null || !iqbVar.megagroup || (!iqbVar.creator && (((jqbVar = iqbVar.admin_rights) == null || !jqbVar.pin_messages) && ((tL_chatBannedRights = iqbVar.default_banned_rights) == null || tL_chatBannedRights.pin_messages))))) {
            if (!z && Math.abs(facVar.date - ConnectionsManager.getInstance(i).getCurrentTime()) > gg7.w1(i).W2) {
                return false;
            }
            if (facVar.peer_id.channel_id == 0) {
                if (!facVar.out) {
                    bnc bncVar2 = facVar.from_id;
                    if (!(bncVar2 instanceof wnc) || bncVar2.user_id != zhf.h(i).e()) {
                        return false;
                    }
                }
                if (facVar.rich_message == null && !(s1 instanceof fgc) && ((!(s1 instanceof rfc) || J4(facVar) || X2(facVar)) && !(s1 instanceof vfc) && !(s1 instanceof ogc) && !(s1 instanceof egc) && !(s1 instanceof kgc) && s1 != null)) {
                    return false;
                }
            } else {
                if (iqbVar == null || !iqbVar.megagroup || !facVar.out) {
                    if (iqbVar == null || iqbVar.megagroup) {
                        return false;
                    }
                    if (!iqbVar.creator) {
                        jqb jqbVar3 = iqbVar.admin_rights;
                        if (jqbVar3 == null) {
                            return false;
                        }
                        if (!jqbVar3.edit_messages && (!facVar.out || !jqbVar3.post_messages)) {
                            return false;
                        }
                    }
                    if (!facVar.post) {
                        return false;
                    }
                }
                if (facVar.rich_message == null && !(s1 instanceof fgc) && ((!(s1 instanceof rfc) || J4(facVar) || X2(facVar)) && !(s1 instanceof vfc) && !(s1 instanceof ogc) && !(s1 instanceof egc) && !(s1 instanceof kgc) && s1 != null)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean u3() {
        int i = this.D;
        return (i == 23 || i == 24) && (this.k.media.storyItem instanceof g0d);
    }

    public final boolean u4() {
        byte b = this.S;
        if (b == 0) {
            b = (this.D == 5 || w4(this.k)) ? (byte) 1 : (byte) 2;
            this.S = b;
        }
        return b == 1;
    }

    public final void u5() {
        if (this.n != null || this.o == null || this.t) {
            return;
        }
        this.t = true;
        en.g(this.K1).b(this.o.longValue(), new q77(this, (byte) 0));
    }

    public final void u6(boolean z) {
        ArrayList arrayList = this.n3;
        if (arrayList == null) {
            this.r3 = null;
            P2(z);
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((ynf) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                ((aof) obj2).e(z);
            }
        }
        this.p3 = bof.a0(this.n3);
        this.q3 = bof.b0(this.n3);
        this.r3 = bof.O(this.n3);
    }

    public final boolean v(iqb iqbVar) {
        fac facVar = this.k;
        if (facVar.video_processing_pending) {
            return false;
        }
        if (iqbVar == null && facVar.peer_id.channel_id != 0 && (iqbVar = gg7.w1(this.K1).O0(Long.valueOf(facVar.peer_id.channel_id))) == null) {
            return false;
        }
        if (!gd2.T(iqbVar) || iqbVar.megagroup || iqbVar.creator) {
            return true;
        }
        jqb jqbVar = iqbVar.admin_rights;
        if (jqbVar != null) {
            return jqbVar.edit_messages || facVar.out;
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
    
        if (Y4(r6.document) != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x012d, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x012b, code lost:
    
        if ((((ifc) r7).flags & 4) != 0) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence v1(mfc mfcVar) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String p;
        String str = null;
        if (mfcVar instanceof agc) {
            return rf6.M0(2131753447, null);
        }
        if (mfcVar instanceof bgc) {
            return rf6.M0(2131753347, null);
        }
        if (mfcVar instanceof jgc) {
            if (!mfcVar.via_mention) {
                return rf6.M0(2131750461, null);
            }
            int i = this.K1;
            s8d b2 = gg7.w1(i).b2(Long.valueOf(mfcVar.user_id));
            if (b2 != null && (p = iif.p(b2)) != null) {
                StringBuilder sb = new StringBuilder();
                dd8.r(sb, gg7.w1(i).S2, "/", p, "/s/");
                sb.append(mfcVar.id);
                str = sb.toString();
            }
            if (str == null) {
                return "";
            }
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new gff("https://".concat(str), new qte()), 0, spannableString.length(), 33);
            return spannableString;
        }
        if (mfcVar instanceof pfc) {
            pfc pfcVar = (pfc) mfcVar;
            return TextUtils.isEmpty(pfcVar.emoticon) ? "🎲" : pfcVar.emoticon.replace("️", "");
        }
        if (mfcVar instanceof hgc) {
            return ((hgc) mfcVar).poll.quiz ? rf6.M0(2131745976, null) : rf6.M0(2131746716, null);
        }
        if (mfcVar instanceof kgc) {
            kgc kgcVar = (kgc) mfcVar;
            q1d q1dVar = kgcVar.todo;
            return (q1dVar == null || (tL_textWithEntities = q1dVar.title) == null || tL_textWithEntities.text.isEmpty()) ? rf6.M0(2131748070, null) : rf6.V(null, null, 2131748068, i0(kgcVar.todo.title, c4()));
        }
        if (mfcVar instanceof egc) {
            egc egcVar = (egc) mfcVar;
            int size = egcVar.extended_media.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                gfc gfcVar = egcVar.extended_media.get(i2);
                if (gfcVar instanceof hfc) {
                    mfc mfcVar2 = ((hfc) gfcVar).media;
                    if (mfcVar2 instanceof rfc) {
                    }
                    z = false;
                } else if (gfcVar instanceof ifc) {
                }
                if (z) {
                    break;
                }
            }
            return n2b.c1(rf6.a0(null, null, 2131753902, size == 1 ? rf6.M0(z ? 2131753886 : 2131753901, null) : rf6.G(size, z ? "Media" : "Photos", new Object[0])));
        }
        if (mfcVar instanceof fgc) {
            return (mfcVar.ttl_seconds == 0 || (this.k instanceof TLRPC.TL_message_secret)) ? h1() != 0 ? rf6.M0(2131754258, null) : R3() ? rf6.M0(2131753915, null) : rf6.M0(2131753901, null) : rf6.M0(2131753930, null);
        }
        if (mfcVar != null) {
            if (!Y4(mfcVar.document)) {
                if (mfcVar instanceof rfc) {
                    TLRPC.Document document = mfcVar.document;
                    if (!(document instanceof TLRPC.TL_documentEmpty)) {
                    }
                }
            }
            return (mfcVar.ttl_seconds == 0 || (this.k instanceof TLRPC.TL_message_secret)) ? rf6.M0(2131753886, null) : mfcVar.voice ? rf6.M0(2131753882, null) : mfcVar.round ? rf6.M0(2131753893, null) : rf6.M0(2131753929, null);
        }
        if (mfcVar != null) {
            if (e5(mfcVar.document)) {
                return rf6.M0(2131753935, null);
            }
            if (v4(mfcVar.document)) {
                return rf6.M0(2131753894, null);
            }
        }
        if ((mfcVar instanceof xfc) || (mfcVar instanceof mgc)) {
            return rf6.M0(2131753914, null);
        }
        if (mfcVar instanceof yfc) {
            return rf6.M0(2131753919, null);
        }
        if (mfcVar instanceof nfc) {
            return rf6.M0(2131753932, null);
        }
        if (mfcVar instanceof wfc) {
            return this.k.message;
        }
        if (mfcVar instanceof TLRPC.TL_messageMediaInvoice) {
            return mfcVar.description;
        }
        if (mfcVar instanceof lgc) {
            return rf6.M0(2131743242, null);
        }
        if (mfcVar instanceof qgc) {
            return TextUtils.isEmpty(this.k.message) ? rf6.M0(2131753879, null) : this.k.message;
        }
        if (!(mfcVar instanceof rfc)) {
            return null;
        }
        if (H4(mfcVar.document) || W2(mfcVar.document, true)) {
            String c2 = c2();
            return (c2 == null || c2.length() <= 0) ? rf6.M0(2131753889, null) : zo6.o(c2, " ", rf6.M0(2131753889, null));
        }
        if (W3()) {
            return rf6.M0(2131753905, null);
        }
        if (H3(this.k)) {
            return rf6.M0(2131753924, null);
        }
        String D = le4.D(mfcVar.document);
        return !TextUtils.isEmpty(D) ? D : rf6.M0(2131753928, null);
    }

    public final ArrayList v2() {
        tcd tcdVar;
        vjc vjcVar;
        ArrayList arrayList = new ArrayList();
        if (s1(this.k) != null && s1(this.k).webpage != null && (vjcVar = (tcdVar = s1(this.k).webpage).cached_page) != null) {
            ArrayList<wjc> arrayList2 = vjcVar.blocks;
            for (int i = 0; i < arrayList2.size(); i++) {
                wjc wjcVar = arrayList2.get(i);
                if (wjcVar instanceof olc) {
                    olc olcVar = (olc) wjcVar;
                    for (int i2 = 0; i2 < olcVar.items.size(); i2++) {
                        arrayList.add(w1(tcdVar, olcVar.items.get(i2)));
                    }
                } else if (wjcVar instanceof jkc) {
                    jkc jkcVar = (jkc) wjcVar;
                    for (int i3 = 0; i3 < jkcVar.items.size(); i3++) {
                        arrayList.add(w1(tcdVar, jkcVar.items.get(i3)));
                    }
                }
            }
        }
        return arrayList;
    }

    public final boolean v3() {
        if (j1() < 0 || E4()) {
            return false;
        }
        int i = this.D;
        return i == 0 || i == 2 || i == 1 || i == 3 || i == 8 || i == 9;
    }

    public final boolean w() {
        int i;
        return (o4(this.k) || (i = this.D) == 30 || i == 31 || i == 32 || i == 33 || i == 35 || i == 37 || (this.k instanceof TLRPC.TL_message_secret) || C5() || Q3() || this.D == 16 || E4() || this.k.noforwards) ? false : true;
    }

    public final z77 w1(tcd tcdVar, wjc wjcVar) {
        thc thcVar = null;
        r2 = null;
        TLRPC.Photo photo = null;
        if (!(wjcVar instanceof jlc)) {
            if (wjcVar instanceof wlc) {
                wlc wlcVar = (wlc) wjcVar;
                if (O0(tcdVar, wlcVar.video_id) != tcdVar.document) {
                    thcVar = new thc();
                    rfc rfcVar = new rfc();
                    thcVar.media = rfcVar;
                    rfcVar.document = O0(tcdVar, wlcVar.video_id);
                }
                return this;
            }
            thcVar.message = "";
            thcVar.realId = j1();
            thcVar.id = Utilities.b.nextInt();
            fac facVar = this.k;
            thcVar.date = facVar.date;
            thcVar.peer_id = facVar.peer_id;
            thcVar.out = facVar.out;
            thcVar.from_id = facVar.from_id;
            return new z77(this.K1, thcVar, false, true);
        }
        long j = ((jlc) wjcVar).photo_id;
        if (tcdVar.cached_page != null) {
            TLRPC.Photo photo2 = tcdVar.photo;
            if (photo2 == null || photo2.id != j) {
                int i = 0;
                while (true) {
                    if (i >= tcdVar.cached_page.photos.size()) {
                        break;
                    }
                    TLRPC.Photo photo3 = tcdVar.cached_page.photos.get(i);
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
        if (photo != tcdVar.photo) {
            thc thcVar2 = new thc();
            fgc fgcVar = new fgc();
            thcVar2.media = fgcVar;
            fgcVar.photo = photo;
            thcVar = thcVar2;
            thcVar.message = "";
            thcVar.realId = j1();
            thcVar.id = Utilities.b.nextInt();
            fac facVar2 = this.k;
            thcVar.date = facVar2.date;
            thcVar.peer_id = facVar2.peer_id;
            thcVar.out = facVar2.out;
            thcVar.from_id = facVar2.from_id;
            return new z77(this.K1, thcVar, false, true);
        }
        return this;
    }

    public final boolean w3() {
        return this.a != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e5, code lost:
    
        if (r4.translatedRichMessage == null) goto L102;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w6(boolean z) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        z77 z77Var = this.C;
        boolean z2 = (z77Var == null || z77Var == this || !z77Var.w6(z)) ? false : true;
        ecf ecfVar = gg7.w1(this.K1).o4;
        fac facVar = this.k;
        TLRPC.TL_textWithEntities tL_textWithEntities2 = facVar != null ? facVar.voiceTranscriptionOpen ? facVar.translatedVoiceTranscription : facVar.translatedText : null;
        TLRPC.TL_textWithEntities tL_textWithEntities3 = (facVar == null || !facVar.summarizedOpen) ? null : facVar.summaryText;
        TLRPC.TL_textWithEntities tL_textWithEntities4 = (facVar == null || !facVar.summarizedOpen) ? null : facVar.translatedSummaryText;
        if (tL_textWithEntities4 == null || facVar == null || !facVar.summarizedOpen || !ecf.B(this) || !ecf.C(this) || !ecfVar.F(E0(this.k)) || ecfVar.D(E0(this.k)) || !TextUtils.equals(ecfVar.o(E0(this.k)), this.k.translatedSummaryLanguage)) {
            fac facVar2 = this.k;
            if (facVar2 == null || !facVar2.summarizedOpen || !ecf.B(this) || tL_textWithEntities3 == null) {
                if (this.k != null && ecf.C(this) && ecfVar.F(E0(this.k)) && !ecfVar.D(E0(this.k))) {
                    if (tL_textWithEntities2 == null) {
                        fac facVar3 = this.k;
                        if (facVar3.translatedPoll == null) {
                        }
                    }
                    if (TextUtils.equals(ecfVar.o(E0(this.k)), this.k.translatedToLanguage)) {
                        fac facVar4 = this.k;
                        TLRPC.TL_textWithEntities tL_textWithEntities5 = facVar4.translatedText;
                        if (tL_textWithEntities5 != null) {
                            synchronized (ecfVar.w) {
                                ybf ybfVar = (ybf) ecfVar.w.get(E0(facVar4) + "_" + facVar4.id);
                                tL_textWithEntities = ybfVar == null ? null : ybfVar.d;
                            }
                            if (tL_textWithEntities5 == tL_textWithEntities) {
                                Log.d("NEWSTR", "show " + E0(this.k) + "_" + j1() + " translated=" + this.M2 + " type=" + this.D + " obj=" + System.identityHashCode(this));
                            }
                        }
                        if (!this.M2 || this.N2 || this.O2 != tL_textWithEntities2) {
                            this.M2 = true;
                            this.N2 = false;
                            this.O2 = tL_textWithEntities2;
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
                fac facVar5 = this.k;
                if (facVar5 != null && (z || this.M2 || this.N2)) {
                    this.M2 = false;
                    this.N2 = false;
                    this.O2 = null;
                    if (this.D == 36) {
                        o0(null);
                        return true;
                    }
                    k(facVar5.message);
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

    public final boolean x() {
        return y(I0());
    }

    public final iqb x0(AbstractMap abstractMap, bm6 bm6Var, long j) {
        iqb iqbVar = abstractMap != null ? (iqb) abstractMap.get(Long.valueOf(j)) : bm6Var != null ? (iqb) bm6Var.f(j) : null;
        return iqbVar == null ? gg7.w1(this.K1).O0(Long.valueOf(j)) : iqbVar;
    }

    public final CharSequence x1(u77 u77Var, int[] iArr) {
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
        CharSequence g7 = wu1.g7(this, u77Var, iArr);
        if (g7 == null && g4()) {
            try {
                soc socVar = ((hgc) this.k.media).poll;
                StringBuilder sb = new StringBuilder(socVar.question.text);
                sb.append("\n");
                ArrayList<toc> arrayList = socVar.answers;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    toc tocVar = arrayList.get(i2);
                    i2++;
                    sb.append("\n🔘 ");
                    TLRPC.TL_textWithEntities tL_textWithEntities = tocVar.text;
                    sb.append(tL_textWithEntities == null ? "" : tL_textWithEntities.text);
                }
                g7 = sb.toString();
            } catch (Exception unused) {
            }
        }
        if (g7 == null && U3(this.k, true)) {
            g7 = wu1.i7(0L, this, false);
        }
        if (g7 == null || !wx3.d(g7)) {
            return g7;
        }
        return null;
    }

    public final void x2(ArrayList arrayList, String[] strArr, boolean z, boolean z2) {
        fac facVar;
        ihc ihcVar;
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
                Collections.sort(arrayList, new ic6((byte) 17));
                String str = (String) arrayList.get(0);
                arrayList.clear();
                arrayList.add(str);
            }
        }
        this.b2 = arrayList;
        if (this.k.message != null) {
            j();
            CharSequence N2 = pm.N2(!TextUtils.isEmpty(this.z) ? this.z : K2(this.k) ? this.k.message : this.v, " ", "\n");
            if (z && (facVar = this.k) != null && (ihcVar = facVar.reply_to) != null && ihcVar.quote_text != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.k.reply_to.quote_text);
                b(spannableStringBuilder, this.k.reply_to.quote_entities, c4(), false, false, false, 0);
                SpannableString spannableString = new SpannableString("q ");
                fn2 fn2Var = new fn2(R.drawable.mini_quote, 0);
                fn2Var.y = ave.v0(null, ave.k6, false);
                spannableString.setSpan(fn2Var, 0, 1, 33);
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
                int min = Math.min(length, (indexOf - max) + indexOf + ws7.s1);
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

    public final boolean x3() {
        return z3(this.k);
    }

    public final boolean x4() {
        bnc bncVar;
        jfc jfcVar = this.k.fwd_from;
        if (jfcVar == null || (bncVar = jfcVar.saved_from_peer) == null || bncVar.channel_id == 0) {
            return false;
        }
        return gd2.n0(gg7.w1(this.K1).O0(Long.valueOf(this.k.fwd_from.saved_from_peer.channel_id)));
    }

    public final void x5() {
        ygc ygcVar = this.k.reactions;
        if (ygcVar == null || ygcVar.recent_reactions == null) {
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
            wi7 c0 = wi7.c0(i2);
            fac facVar = this.k;
            c0.L(new mh7(c0, facVar.dialog_id, j2(i2, facVar, false, false), this.k.id, (byte) 7));
        }
    }

    public final long y0() {
        bnc bncVar = this.k.peer_id;
        if (bncVar instanceof unc) {
            return bncVar.chat_id;
        }
        if (bncVar instanceof snc) {
            return bncVar.channel_id;
        }
        return 0L;
    }

    public final String y1() {
        TLRPC.Document L0 = L0();
        if (L0 != null) {
            return L0.mime_type;
        }
        boolean z = s1(this.k) instanceof TLRPC.TL_messageMediaInvoice;
        fac facVar = this.k;
        if (!z) {
            return s1(facVar) instanceof fgc ? "image/jpeg" : (!(s1(this.k) instanceof ogc) || s1(this.k).webpage.photo == null) ? "" : "image/jpeg";
        }
        ocd ocdVar = ((TLRPC.TL_messageMediaInvoice) s1(facVar)).webPhoto;
        return ocdVar != null ? ocdVar.mime_type : "";
    }

    public final boolean y2() {
        boolean z = s1(this.k) instanceof fgc;
        fac facVar = this.k;
        if (z) {
            return s1(facVar).photo != null && s1(this.k).photo.has_stickers;
        }
        if (s1(facVar) instanceof rfc) {
            return j3(s1(this.k).document);
        }
        return false;
    }

    public final boolean y3() {
        jfc jfcVar;
        fac facVar = this.k;
        bnc bncVar = facVar.from_id;
        if (!(bncVar instanceof snc) || (jfcVar = facVar.fwd_from) == null || jfcVar.channel_post == 0) {
            return false;
        }
        bnc bncVar2 = jfcVar.saved_from_peer;
        return (bncVar2 instanceof snc) && bncVar.channel_id == bncVar2.channel_id;
    }

    public final boolean y4() {
        int i;
        fac facVar = this.k;
        return facVar instanceof TLRPC.TL_message_secret ? (((s1(facVar) instanceof fgc) || H3(this.k)) && (i = this.k.ttl) > 0 && i <= 60) || f5(this.k) || u4() || Z4(this.k) : (facVar instanceof thc) && s1(facVar) != null && s1(this.k).ttl_seconds != 0 && ((s1(this.k) instanceof fgc) || (s1(this.k) instanceof rfc));
    }

    public final void y5() {
        int i;
        ygc ygcVar;
        CharSequence m;
        b1d b1dVar;
        fac facVar;
        if (this.G0) {
            return;
        }
        this.x0 = 0;
        this.r2 = null;
        ArrayList arrayList = new ArrayList();
        boolean i6 = i6();
        this.P2 = i6;
        if (!i6 && (facVar = this.k) != null) {
            TLRPC.ReplyMarkup replyMarkup = facVar.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = (TLRPC.TL_replyInlineMarkup) replyMarkup;
                if (tL_replyInlineMarkup.rows != null) {
                    for (int i2 = 0; i2 < tL_replyInlineMarkup.rows.size(); i2++) {
                        ArrayList<TL_keyboard.KeyboardInlineButton> arrayList2 = tL_replyInlineMarkup.rows.get(i2).buttons;
                        vr0[] vr0VarArr = new vr0[arrayList2.size()];
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            vr0VarArr[i3] = new vr0(arrayList2.get(i3));
                        }
                        arrayList.add(vr0VarArr);
                    }
                }
            }
        }
        fac facVar2 = this.k;
        boolean z = (facVar2 == null || (b1dVar = facVar2.suggested_post) == null || b1dVar.rejected || b1dVar.accepted || A4() || B4()) ? false : true;
        if (z) {
            long e = zhf.h(this.K1).e();
            long n = nth.n(this.k.saved_peer_id);
            long n2 = nth.n(this.k.from_id);
            boolean z2 = e == n;
            boolean z4 = n == n2;
            if (!z2 ? !z4 : z4) {
                z = false;
            }
        }
        byte b = 2;
        if (z) {
            i = !arrayList.isEmpty() ? 1 << (arrayList.size() - 1) : 0;
            arrayList.add(new ur0[]{new wr0(1, 2131746619, R.drawable.filled_bot_decline_24), new wr0(2, 2131746620, R.drawable.filled_bot_approve_24)});
            arrayList.add(new ur0[]{new wr0(3, 2131746618, R.drawable.filled_bot_suggest_24)});
        } else {
            i = 0;
        }
        if (!arrayList.isEmpty()) {
            this.r2 = new pe((ur0[][]) arrayList.toArray(new ur0[arrayList.size()][]), i, b);
        }
        pe peVar = this.r2;
        if ((peVar != null && !A2()) || ((ygcVar = this.k.reactions) != null && !ygcVar.results.isEmpty())) {
            ave.N();
            StringBuilder sb = this.F0;
            if (sb == null) {
                this.F0 = new StringBuilder();
            } else {
                sb.setLength(0);
            }
        }
        if (peVar != null) {
            ur0[][] ur0VarArr = (ur0[][]) peVar.c;
            if (A2()) {
                return;
            }
            for (int i4 = 0; i4 < ur0VarArr.length; i4++) {
                int length = ur0VarArr[i4].length;
                int i5 = 0;
                for (int i7 = 0; i7 < length; i7++) {
                    ur0 ur0Var = ur0VarArr[i4][i7];
                    StringBuilder sb2 = this.F0;
                    sb2.append(i4);
                    sb2.append(i7);
                    if ((ur0Var instanceof vr0) && jvd.c(((vr0) ur0Var).a, TL_keyboard.TL_inlineButtonTypeBuy.class) && (s1(this.k).flags & 4) != 0) {
                        m = rf6.M0(2131746914, null);
                    } else {
                        String d = ur0Var.d();
                        if (d == null) {
                            d = "";
                        }
                        m = wx3.m(d, ave.q2.getFontMetricsInt(), false, null, 0);
                    }
                    StaticLayout staticLayout = new StaticLayout(m, ave.q2, pm.M(2000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    if (staticLayout.getLineCount() > 0) {
                        float lineWidth = staticLayout.getLineWidth(0);
                        float lineLeft = staticLayout.getLineLeft(0);
                        if (lineLeft < lineWidth) {
                            lineWidth -= lineLeft;
                        }
                        if (ur0Var.c() != 0) {
                            lineWidth += pm.M(36.0f);
                        }
                        if (ur0Var.b() != 0) {
                            lineWidth += pm.M(36.0f);
                        }
                        i5 = zo6.f(4.0f, (int) Math.ceil(lineWidth), i5);
                    }
                }
                this.x0 = Math.max(this.x0, ((length - 1) * pm.M(5.0f)) + ((pm.M(12.0f) + i5) * length));
            }
        }
    }

    public final boolean z() {
        if (q3(this.k)) {
            return false;
        }
        fac facVar = this.k;
        if (facVar instanceof whc) {
            return facVar.reactions_are_possible;
        }
        return true;
    }

    public final ArrayList z0() {
        ArrayList arrayList = new ArrayList();
        if (this.k.reactions != null) {
            for (int i = 0; i < this.k.reactions.results.size(); i++) {
                if (this.k.reactions.results.get(i).chosen) {
                    arrayList.add(p99.e(this.k.reactions.results.get(i).reaction));
                }
            }
        }
        return arrayList;
    }

    public final boolean z2() {
        fac facVar;
        if (!oia.B0 || c4() || this.Y2 || this.D == 27 || E4() || (facVar = this.k) == null || facVar.isThreadMessage) {
            return false;
        }
        byte b = this.b3;
        if (b == 0) {
            b = B5() ? (byte) 2 : (byte) 1;
            this.b3 = b;
        }
        if ((b == 2 || E0(this.k) > 0) && !d3()) {
            return (this.G == null && d1() == 0 && !this.k.post) ? false : true;
        }
        return false;
    }

    public final boolean z5() {
        aof aofVar;
        return (!P2(true) || (aofVar = this.p3) == null) ? this.z0 : aofVar.b();
    }

    public z77(int i, fac facVar, String str, String str2, String str3, boolean z, boolean z2, boolean z4, boolean z5) {
        this.D = 1000;
        this.U = na2.a;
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
        this.k = facVar;
        this.f = z2;
        this.g = z4;
        this.i = z5;
    }

    public z77(int i, fac facVar, boolean z, boolean z2) {
        this(i, facVar, null, null, null, null, null, z, z2, 0L);
    }

    public z77(int i, fac facVar, z77 z77Var, boolean z, boolean z2) {
        this(i, facVar, z77Var, null, null, null, null, z, z2, 0L);
    }

    public z77(int i, fac facVar, AbstractMap abstractMap, AbstractMap abstractMap2, boolean z, boolean z2) {
        this(i, facVar, abstractMap, abstractMap2, z, z2, 0L);
    }

    public z77(int i, fac facVar, AbstractMap abstractMap, AbstractMap abstractMap2, boolean z, boolean z2, long j) {
        this(i, facVar, null, abstractMap, abstractMap2, null, null, z, z2, j);
    }

    public z77(int i, fac facVar, bm6 bm6Var, bm6 bm6Var2, boolean z, boolean z2) {
        this(i, facVar, null, null, null, bm6Var, bm6Var2, z, z2, 0L, false, false, false, 0);
    }

    public z77(int i, fac facVar, z77 z77Var, AbstractMap abstractMap, AbstractMap abstractMap2, bm6 bm6Var, bm6 bm6Var2, boolean z, boolean z2, long j) {
        this(i, facVar, z77Var, abstractMap, abstractMap2, bm6Var, bm6Var2, z, z2, j, false, false, false, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    public z77(int i, fac facVar, z77 z77Var, AbstractMap abstractMap, AbstractMap abstractMap2, bm6 bm6Var, bm6 bm6Var2, boolean z, boolean z2, long j, boolean z4, boolean z5, boolean z6, int i2) {
        AbstractMap abstractMap3;
        bm6 bm6Var3;
        ?? r15;
        TextPaint textPaint;
        this.D = 1000;
        this.U = na2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
        ave.N();
        this.k2 = z4;
        this.l2 = z5;
        this.o2 = z6 || E0(facVar) == zhf.h(i).e();
        this.q2 = i2;
        this.K1 = i;
        this.k = facVar;
        this.C = z77Var;
        this.T = j;
        this.n1 = !facVar.out && facVar.unread;
        fac facVar2 = facVar.replyMessage;
        if (facVar2 != null) {
            bm6Var3 = bm6Var;
            r15 = 0;
            abstractMap3 = abstractMap;
            this.C = new z77(i, facVar2, null, abstractMap3, abstractMap2, bm6Var3, bm6Var2, false, z2, j);
        } else {
            abstractMap3 = abstractMap;
            bm6Var3 = bm6Var;
            r15 = 0;
        }
        bnc bncVar = facVar.from_id;
        if (bncVar instanceof wnc) {
            m2(abstractMap3, bm6Var3, bncVar.user_id);
        }
        if (!K2(facVar)) {
            if (facVar.voiceTranscription != null && !facVar.voiceTranscriptionLocal && facVar.voiceTranscriptionId == 0 && facVar.voiceTranscriptionFinal && facVar.voiceTranscriptionRated) {
                facVar.voiceTranscription = null;
                facVar.voiceTranscriptionWords = null;
                facVar.voiceTranscriptionOpen = r15;
                facVar.voiceTranscriptionFinal = r15;
                facVar.voiceTranscriptionRated = r15;
                facVar.voiceTranscriptionExpanded = r15;
            }
        } else if (!facVar.voiceTranscriptionLocal || facVar.voiceTranscription == null) {
            if (facVar.message.equals(facVar.voiceTranscription) && facVar.voiceTranscriptionFinal) {
                facVar.voiceTranscriptionWords = W5(facVar);
            } else {
                boolean z7 = facVar.voiceTranscription == null ? true : r15;
                facVar.voiceTranscription = facVar.message;
                facVar.voiceTranscriptionFinal = true;
                facVar.voiceTranscriptionRated = true;
                facVar.voiceTranscriptionId = 0L;
                facVar.voiceTranscriptionWords = W5(facVar);
                if (z7 && !facVar.voiceTranscriptionExpanded) {
                    facVar.voiceTranscriptionOpen = true;
                }
            }
        }
        r6(abstractMap3, abstractMap2, bm6Var3, bm6Var2);
        b6();
        if (z) {
            gg7.w1(i).o4.b(this.k);
            w6(r15);
        }
        y5();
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
            if (s1(this.k) instanceof wfc) {
                textPaint = ave.r2;
            } else {
                textPaint = ave.i2;
            }
            int[] iArr = i() ? new int[1] : null;
            CharSequence m = wx3.m(this.v, textPaint.getFontMetricsInt(), r15, iArr, r15);
            this.v = m;
            Spannable P5 = P5(m, textPaint.getFontMetricsInt());
            this.v = P5;
            if (iArr != null && iArr[r15] > 1) {
                S5(P5, iArr);
            }
            I(iArr);
            H();
            b6();
            TLRPC.Document L0 = L0();
            if (L0 != null) {
                this.H1 = lr3.f(L0, ave.Wc, 1.0f, null);
            }
        }
        this.S1 = z;
        s0(r15);
        if (z2) {
            L(true);
        }
    }

    public z77(int i, e0d e0dVar) {
        this.D = 1000;
        this.U = na2.a;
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
        this.l = e0dVar;
        if (e0dVar != null) {
            thc thcVar = new thc();
            this.k = thcVar;
            thcVar.id = e0dVar.messageId;
            thcVar.realId = e0dVar.id;
            thcVar.date = e0dVar.date;
            thcVar.dialog_id = e0dVar.dialogId;
            thcVar.message = e0dVar.caption;
            thcVar.entities = e0dVar.entities;
            thcVar.media = e0dVar.media;
            thcVar.attachPath = e0dVar.attachPath;
        }
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
    }
}
