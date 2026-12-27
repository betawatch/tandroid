// default package

import android.accounts.Account;
import android.accounts.AccountManager;
import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import android.util.LruCache;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import j$.util.Collection;
import j$.util.DesugarArrays;
import j$.util.DesugarCollections;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.stream.Collectors;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ChatsWidgetProvider;
import org.telegram.messenger.ContactsWidgetProvider;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wp7 extends ii0 implements m28 {
    public static final int A5 = 1050111;
    public static final int B5 = 31;
    public static volatile wp7[] C5 = new wp7[4];
    public static final Object[] D5 = new Object[4];
    public static volatile long y5;
    public static volatile long z5;
    public final dv6 A0;
    public final dv6 A1;
    public String A2;
    public Set A3;
    public final fm7 A4;
    public boolean B0;
    public final HashMap B1;
    public String B2;
    public Set B3;
    public final am6 B4;
    public final LongSparseIntArray C0;
    public final dv6 C1;
    public boolean C2;
    public p5c C3;
    public e91 C4;
    public int D0;
    public final HashMap D1;
    public int D2;
    public ArrayList D3;
    public int D4;
    public boolean E0;
    public final dv6 E1;
    public int E2;
    public HashSet E3;
    public int E4;
    public final dv6 F0;
    public final HashMap F1;
    public final i07 F2;
    public String F3;
    public final dl7 F4;
    public final dv6 G0;
    public final dv6 G1;
    public final dl7 G2;
    public HashMap G3;
    public final dl7 G4;
    public final ArrayList H;
    public int H0;
    public final dv6 H1;
    public long H2;
    public HashMap H3;
    public final dv6 H4;
    public final ArrayList I;
    public long I0;
    public final dv6 I1;
    public int I2;
    public boolean I3;
    public final dv6 I4;
    public final ArrayList J;
    public final SparseIntArray J0;
    public final dv6 J1;
    public byte J2;
    public boolean J3;
    public long J4;
    public final ArrayList K;
    public final SparseIntArray K0;
    public final dv6 K1;
    public boolean K2;
    public np7 K3;
    public final Set K4;
    public final ArrayList L;
    public ArrayList L0;
    public final dv6 L1;
    public String L2;
    public np7 L3;
    public final boolean L4;
    public final ArrayList M;
    public ArrayList M0;
    public final dv6 M1;
    public final dv6 M2;
    public int M3;
    public final byte M4;
    public final ArrayList N;
    public final ArrayList N0;
    public final ArrayList N1;
    public final HashMap N2;
    public int N3;
    public final byte N4;
    public final ArrayList O;
    public final SparseArray O0;
    public final dv6 O1;
    public String O2;
    public int O3;
    public ArrayList O4;
    public final ArrayList P;
    public boolean P0;
    public final ArrayList P1;
    public aqd P2;
    public Set P3;
    public final LongSparseIntArray P4;
    public final cp7[] Q;
    public boolean Q0;
    public final HashMap Q1;
    public mee Q2;
    public Set Q3;
    public final LongSparseIntArray Q4;
    public int R;
    public final ArrayList R0;
    public boolean R1;
    public final to7 R2;
    public long R3;
    public final LongSparseIntArray R4;
    public boolean S;
    public final dv6 S0;
    public int S1;
    public String S2;
    public Set S3;
    public final dv6 S4;
    public final SparseArray T;
    public final LongSparseLongArray T0;
    public dv6 T1;
    public int T2;
    public long T3;
    public final HashSet T4;
    public final ConcurrentHashMap U;
    public final LongSparseIntArray U0;
    public dv6 U1;
    public final byte U2;
    public Long U3;
    public boolean U4;
    public final ConcurrentHashMap V;
    public final dv6 V0;
    public in7 V1;
    public int V2;
    public boolean V3;
    public t1c V4;
    public final dv6 W;
    public final dv6 W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public HashMap W4;
    public final dv6 X;
    public final dv6 X0;
    public final SparseIntArray X1;
    public int X2;
    public String X3;
    public HashSet X4;
    public final dv6 Y;
    public final dv6 Y0;
    public final SparseBooleanArray Y1;
    public int Y2;
    public HashSet Y3;
    public dv6 Y4;
    public final LongSparseIntArray Z;
    public final dv6 Z0;
    public final SparseBooleanArray Z1;
    public int Z2;
    public int[] Z3;
    public boolean Z4;
    public int a;
    public final SparseArray a0;
    public final ArrayList a1;
    public final SparseBooleanArray a2;
    public boolean a3;
    public long[] a4;
    public boolean a5;
    public final ConcurrentHashMap b;
    public final ConcurrentHashMap b0;
    public final ArrayList b1;
    public boolean b2;
    public int b3;
    public int[][] b4;
    public final dv6 b5;
    public final ConcurrentHashMap c;
    public dv6 c0;
    public final ArrayList c1;
    public boolean c2;
    public final int c3;
    public final SharedPreferences c4;
    public final HashSet c5;
    public final ConcurrentHashMap d;
    public dv6 d0;
    public long d1;
    public boolean d2;
    public final int d3;
    public final SharedPreferences d4;
    public final dl7 d5;
    public final ConcurrentHashMap e;
    public final dv6[] e0;
    public long e1;
    public boolean e2;
    public int e3;
    public final SharedPreferences e4;
    public boolean e5;
    public final ConcurrentHashMap f;
    public final ConcurrentHashMap f0;
    public long f1;
    public boolean f2;
    public int f3;
    public volatile boolean f4;
    public TLRPC.messages_AvailableEffects f5;
    public final LongSparseIntArray g0;
    public final dv6 g1;
    public boolean g2;
    public int g3;
    public int g4;
    public final vo7 g5;
    public final HashMap h;
    public int h0;
    public final dv6 h1;
    public boolean h2;
    public int h3;
    public vy2 h4;
    public boolean h5;
    public final SparseArray i0;
    public final dv6 i1;
    public long i2;
    public final int i3;
    public long i4;
    public ArrayList i5;
    public nob j0;
    public final dv6 j1;
    public boolean j2;
    public final int j3;
    public long j4;
    public long j5;
    public jaa k0;
    public VoIPDebugToSend k1;
    public TLRPC.TL_messages_peerDialogs k2;
    public int k3;
    public dl7 k4;
    public sfc k5;
    public sbe l0;
    public final dv6 l1;
    public TLRPC.messages_Dialogs l2;
    public int l3;
    public final ConcurrentHashMap l4;
    public boolean l5;
    public boolean m0;
    public final HashSet m1;
    public final SparseIntArray m2;
    public int m3;
    public final h1e m4;
    public final HashSet m5;
    public final ArrayList n;
    public uj1 n0;
    public final LongSparseLongArray n1;
    public ArrayList n2;
    public String n3;
    public final s81 n4;
    public final HashSet n5;
    public boolean o0;
    public final ConcurrentHashMap o1;
    public TLRPC.WebPage o2;
    public int o3;
    public final z7e o4;
    public final dl7 o5;
    public final dv6 p0;
    public final int p1;
    public int p2;
    public int p3;
    public vd p4;
    public final LongSparseArray p5;
    public final ArrayList q0;
    public final HashSet q1;
    public boolean q2;
    public boolean q3;
    public qc q4;
    public final HashMap q5;
    public final dv6 r;
    public final ArrayList r0;
    public final HashSet r1;
    public int r2;
    public boolean r3;
    public final ft r4;
    public qp7 r5;
    public final ArrayList s;
    public final ArrayList s0;
    public final HashSet s1;
    public boolean s2;
    public boolean s3;
    public boolean s4;
    public boolean s5;
    public final ArrayList t0;
    public final HashSet t1;
    public int t2;
    public volatile boolean t3;
    public final SparseArray t4;
    public ArrayList t5;
    public final ArrayList u0;
    public final LongSparseLongArray u1;
    public int u2;
    public String u3;
    public final HashSet u4;
    public TLRPC.EmojiGameInfo u5;
    public final LongSparseIntArray v0;
    public final dv6 v1;
    public TLRPC.Dialog v2;
    public String v3;
    public final HashMap v4;
    public final dl7 v5;
    public final SparseArray w;
    public final dv6 w0;
    public final LongSparseIntArray w1;
    public boolean w2;
    public String w3;
    public final ArrayList w4;
    public TL_account.TL_webBrowserSettings w5;
    public final dv6 x;
    public final LongSparseIntArray x0;
    public final SparseIntArray x1;
    public long x2;
    public int x3;
    public cp7 x4;
    public final wo7 x5;
    public final ArrayList y;
    public final dv6 y0;
    public final dv6 y1;
    public int y2;
    public String y3;
    public final fm7 y4;
    public final dv6 z0;
    public final dv6 z1;
    public String z2;
    public String z3;
    public final fm7 z4;

    static {
        for (int i = 0; i < 4; i++) {
            D5[i] = new Object();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public wp7(int i) {
        super(i);
        SharedPreferences l;
        int[] a;
        byte b = 2;
        this.b = new ConcurrentHashMap(100, 1.0f, 2);
        this.c = new ConcurrentHashMap(10, 1.0f, 2);
        byte b2 = 3;
        this.d = new ConcurrentHashMap(100, 1.0f, 3);
        this.e = new ConcurrentHashMap(100, 1.0f, 2);
        this.f = new ConcurrentHashMap(3, 1.0f, 2);
        this.h = new HashMap();
        this.n = new ArrayList();
        this.r = new dv6();
        this.s = new ArrayList();
        this.w = new SparseArray();
        this.x = new dv6();
        this.y = new ArrayList();
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new cp7[2];
        this.R = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.T = new SparseArray();
        this.U = new ConcurrentHashMap(100, 1.0f, 2);
        this.V = new ConcurrentHashMap(100, 1.0f, 2);
        this.W = new dv6();
        this.X = new dv6();
        this.Y = new dv6();
        this.Z = new LongSparseIntArray();
        this.a0 = new SparseArray();
        this.b0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.c0 = new dv6();
        this.d0 = new dv6();
        this.e0 = new dv6[12];
        this.f0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.g0 = new LongSparseIntArray();
        this.i0 = new SparseArray();
        this.p0 = new dv6();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new ArrayList();
        this.v0 = new LongSparseIntArray();
        this.w0 = new dv6();
        this.x0 = new LongSparseIntArray();
        this.y0 = new dv6();
        this.z0 = new dv6();
        this.A0 = new dv6();
        Object[] objArr = 0;
        this.B0 = false;
        this.C0 = new LongSparseIntArray();
        this.D0 = -1;
        this.F0 = new dv6();
        this.G0 = new dv6();
        this.J0 = new SparseIntArray();
        this.K0 = new SparseIntArray();
        this.L0 = new ArrayList();
        this.M0 = null;
        this.N0 = new ArrayList();
        this.O0 = new SparseArray();
        this.R0 = new ArrayList();
        this.S0 = new dv6();
        this.T0 = new LongSparseLongArray();
        this.U0 = new LongSparseIntArray();
        this.V0 = new dv6();
        this.W0 = new dv6();
        this.X0 = new dv6();
        this.Y0 = new dv6();
        this.Z0 = new dv6();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.g1 = new dv6();
        this.h1 = new dv6();
        this.i1 = new dv6();
        this.j1 = new dv6();
        this.l1 = new dv6();
        this.m1 = new HashSet();
        this.n1 = new LongSparseLongArray();
        this.o1 = new ConcurrentHashMap();
        this.p1 = ConnectionsManager.generateClassGuid();
        this.q1 = new HashSet();
        this.r1 = new HashSet();
        this.s1 = new HashSet();
        this.t1 = new HashSet();
        this.u1 = new LongSparseLongArray();
        this.v1 = new dv6();
        this.w1 = new LongSparseIntArray();
        this.x1 = new SparseIntArray();
        this.y1 = new dv6();
        this.z1 = new dv6();
        this.A1 = new dv6();
        this.B1 = new HashMap();
        this.C1 = new dv6();
        this.D1 = new HashMap();
        this.E1 = new dv6();
        this.F1 = new HashMap();
        this.G1 = new dv6();
        this.H1 = new dv6();
        this.I1 = new dv6();
        this.J1 = new dv6();
        this.K1 = new dv6();
        this.L1 = new dv6();
        this.M1 = new dv6();
        this.N1 = new ArrayList();
        this.O1 = new dv6();
        this.P1 = new ArrayList();
        this.Q1 = new HashMap();
        this.X1 = new SparseIntArray();
        this.Y1 = new SparseBooleanArray();
        this.Z1 = new SparseBooleanArray();
        this.a2 = new SparseBooleanArray();
        byte b3 = 1;
        this.e2 = true;
        this.m2 = new SparseIntArray();
        this.n2 = new ArrayList();
        this.F2 = new i07(b);
        this.G2 = new dl7(this, (byte) 12);
        this.M2 = new dv6();
        this.N2 = new HashMap();
        this.R2 = new to7(this);
        this.U2 = (byte) 100;
        this.t3 = true;
        this.D3 = new ArrayList();
        this.G3 = new HashMap();
        this.H3 = new HashMap();
        this.S3 = new HashSet();
        this.l4 = new ConcurrentHashMap();
        this.r4 = new ft(this.currentAccount);
        this.t4 = new SparseArray();
        HashSet hashSet = new HashSet();
        this.u4 = hashSet;
        this.v4 = new HashMap();
        this.w4 = new ArrayList();
        this.y4 = new fm7(this, 0 == true ? 1 : 0);
        this.z4 = new fm7(this, b3);
        this.A4 = new fm7(this, b);
        this.B4 = new am6(this, (byte) 19);
        this.F4 = new dl7(this, (byte) 15);
        this.G4 = new dl7(this, (byte) 22);
        this.H4 = new dv6();
        this.I4 = new dv6();
        this.K4 = DesugarCollections.synchronizedSet(new HashSet());
        this.L4 = true;
        this.M4 = (byte) 2;
        this.N4 = (byte) 3;
        this.O4 = new ArrayList();
        this.P4 = new LongSparseIntArray();
        this.Q4 = new LongSparseIntArray();
        this.R4 = new LongSparseIntArray();
        this.S4 = new dv6();
        this.T4 = new HashSet();
        this.b5 = new dv6();
        this.c5 = new HashSet();
        this.d5 = new dl7(this, (byte) 25);
        this.g5 = new vo7(this);
        this.m5 = new HashSet();
        this.n5 = new HashSet();
        this.o5 = new dl7(this, (byte) 27);
        this.p5 = new LongSparseArray();
        this.q5 = new HashMap();
        this.v5 = new dl7(this, (byte) 7);
        this.x5 = new wo7(this);
        lz5.z();
        getMessagesStorage();
        getLocationController();
        byte b4 = 8;
        an.h3(new dl7(this, b4));
        h();
        if (this.currentAccount == 0) {
            this.c4 = a.b.getSharedPreferences("Notifications", 0);
            l = a.b.getSharedPreferences("mainconfig", 0);
            this.d4 = l;
            this.e4 = a.b.getSharedPreferences("emoji", 0);
        } else {
            this.c4 = wr1.l(new StringBuilder("Notifications"), this.currentAccount, a.b, 0);
            l = wr1.l(new StringBuilder("mainconfig"), this.currentAccount, a.b, 0);
            this.d4 = l;
            this.e4 = wr1.l(new StringBuilder("emoji"), this.currentAccount, a.b, 0);
        }
        System.currentTimeMillis();
        this.I3 = l.getBoolean("remoteConfigLoaded", false);
        this.J3 = l.getBoolean("fpnvAllowed", false);
        this.E2 = l.getInt("secretWebpage2", 2);
        this.T2 = l.getInt("maxGroupCount", q28.d3);
        this.V2 = l.getInt("maxMegagroupCount", 10000);
        this.d3 = l.getInt("maxRecentGifsCount", q28.d3);
        this.b3 = l.getInt("maxRecentStickersCount", 30);
        this.c3 = l.getInt("maxFaveStickersCount", 5);
        this.W2 = l.getInt("maxEditTime", 3600);
        this.X2 = l.getInt("ratingDecay", 2419200);
        this.S2 = l.getString("linkPrefix", "t.me");
        hashSet.clear();
        String string = l.getString("unreadOnlyFilters", null);
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split(",")) {
                try {
                    hashSet.add(Integer.valueOf(Integer.parseInt(str)));
                } catch (NumberFormatException unused) {
                }
            }
        }
        this.e3 = this.d4.getInt("callReceiveTimeout", 20000);
        this.f3 = this.d4.getInt("callRingTimeout", 90000);
        this.g3 = this.d4.getInt("callConnectTimeout", 30000);
        this.h3 = this.d4.getInt("callPacketTimeout", 10000);
        this.m3 = this.d4.getInt("updateCheckDelay", 86400);
        this.i3 = this.d4.getInt("maxFolderPinnedDialogsCountDefault", 100);
        this.j3 = this.d4.getInt("maxFolderPinnedDialogsCountPremium", 100);
        this.o3 = this.d4.getInt("maxMessageLength", TLObject.FLAG_12);
        this.p3 = this.d4.getInt("maxCaptionLength", 1024);
        this.k3 = this.d4.getInt("mapProvider", 0);
        this.l3 = this.d4.getInt("availableMapProviders", 3);
        this.n3 = this.d4.getString("pk", null);
        this.z3 = this.d4.getString("installReferer", null);
        this.Y2 = this.d4.getInt("revokeTimeLimit", ConnectionsManager.DEFAULT_DATACENTER_ID);
        this.Z2 = this.d4.getInt("revokeTimePmLimit", ConnectionsManager.DEFAULT_DATACENTER_ID);
        this.a3 = this.d4.getBoolean("canRevokePmInbox", this.a3);
        this.r3 = this.d4.getBoolean("preloadFeaturedStickers", false);
        this.x2 = this.d4.getLong("proxy_dialog", 0L);
        this.r2 = this.d4.getInt("nextPromoInfoCheckTime", 0);
        this.y2 = this.d4.getInt("promo_dialog_type", 0);
        this.z2 = this.d4.getString("promo_psa_message", null);
        this.A2 = this.d4.getString("promo_psa_type", null);
        this.B2 = this.d4.getString("proxyDialogAddress", null);
        this.u3 = this.d4.getString("gifSearchBot", "gif");
        this.v3 = this.d4.getString("imageSearchBot", "pic");
        this.q3 = this.d4.getBoolean("blockedCountry", false);
        this.y3 = this.d4.getString("suggestedLangCode", "en");
        this.s3 = this.d4.getBoolean("showFiltersTooltip", false);
        this.t3 = this.d4.getBoolean("databaseMigrationEnabled", true);
        this.A3 = this.d4.getStringSet("pendingSuggestions", null);
        this.B3 = this.d4.getStringSet("dismissedSuggestions", null);
        this.g4 = this.d4.getInt("transcribeButtonPressed", 0);
        this.R3 = this.d4.getLong("telegramAntispamUserId", -1L);
        Object[] objArr2 = ConnectionsManager.native_isTestBackend(this.currentAccount) != 0;
        byte b5 = 11;
        this.Y3 = (HashSet) Collection.-EL.stream(this.d4.getStringSet("whitelistedBots", new HashSet())).map(new k20(b5)).collect(Collectors.toCollection(new uo1((byte) 1)));
        String string2 = this.d4.getString("starsGroupcallMessageLimits", null);
        if (string2 == null || string2.length() == 0) {
            a = es5.a();
        } else {
            try {
                a = DesugarArrays.stream(string2.split(",")).mapToInt(new ho(b4)).toArray();
            } catch (Exception e) {
                lk4.g(e, true);
                a = es5.a();
            }
        }
        this.Z3 = a;
        this.X3 = this.d4.getString("storiesPosting", "enabled");
        this.K3 = np7.b(0, this.d4.getString("peerColors", ""));
        this.L3 = np7.b(1, this.d4.getString("profilePeerColors", ""));
        SharedPreferences sharedPreferences = this.d4;
        boolean z = z31.a;
        int i2 = sharedPreferences.getInt("transcribeAudioTrialWeeklyNumber", 0);
        this.M3 = i2;
        this.O3 = this.d4.getInt("transcribeAudioTrialCurrentNumber", i2);
        this.N3 = this.d4.getInt("transcribeAudioTrialCooldownUntil", 0);
        this.W3 = this.d4.getBoolean("storyQualityFull", true);
        this.V3 = this.d4.getBoolean("savedViewAsChats", false);
        this.s4 = this.d4.getBoolean("folderTags", false);
        this.P3 = this.d4.getStringSet("webAppAllowedProtocols", new HashSet(Arrays.asList("http", "https")));
        this.Q3 = this.d4.getStringSet("ignoreRestrictionReasons", new HashSet(Arrays.asList(new String[0])));
        this.S3 = this.d4.getStringSet("starrefStartParamPrefixes", new HashSet(Arrays.asList("_tgr_")));
        this.T3 = this.d4.getLong("paidReactionsAnonymousTime", 0L);
        this.a4 = DesugarArrays.stream(this.d4.getString("tonStakediceStakeSuggestedAmounts", "100000000,1000000000,2000000000,5000000000,10000000000,20000000000").split(",")).mapToLong(new zi(b3)).toArray();
        this.b4 = (int[][]) DesugarArrays.stream(this.d4.getString("stargiftsCraftAttributesPermilles", "90,,80,200,,70,190,460,,60,180,450,1000").split(",,")).map(new k20((byte) 12)).toArray(new yk7((byte) 0));
        ft ftVar = this.r4;
        SharedPreferences sharedPreferences2 = this.d4;
        ftVar.getClass();
        String[] strArr = ft.W3;
        SharedPreferences.Editor editor = null;
        for (int i3 = 0; i3 < 5; i3++) {
            String str2 = strArr[i3];
            if (sharedPreferences2.contains(str2)) {
                editor = editor == null ? sharedPreferences2.edit() : editor;
                editor.remove(str2);
            }
        }
        if (editor != null) {
            editor.apply();
        }
        Iterator it = ftVar.a.a.values().iterator();
        while (it.hasNext()) {
            ((ow2) it.next()).d(sharedPreferences2);
        }
        this.r4.R0.a(new dl7(this, objArr == true ? 1 : 0));
        this.r4.J1.a(new dl7(this, b3));
        dl7 dl7Var = new dl7(this, b5);
        this.r4.O3.a(dl7Var);
        this.r4.P3.a(dl7Var);
        this.r4.Q3.a(new i07(b2));
        this.r4.I0.a(new dl7(this, (byte) 13));
        System.currentTimeMillis();
        this.U3 = null;
        if (System.currentTimeMillis() - this.T3 < 7200000) {
            boolean contains = this.d4.contains("paidReactionsDialogId");
            SharedPreferences sharedPreferences3 = this.d4;
            if (contains) {
                this.U3 = Long.valueOf(sharedPreferences3.getLong("paidReactionsDialogId", 0L));
            } else {
                this.U3 = Long.valueOf(sharedPreferences3.getBoolean("paidReactionsAnonymous", false) ? 2666000L : 0L);
            }
        }
        an.h3(new dl7(this, (byte) 9));
        z31.h = this.d4.getString("googleAuthClientId", z31.h);
        if (this.d4.contains("dcDomainName2")) {
            this.w3 = this.d4.getString("dcDomainName2", "apv3.stel.com");
        } else {
            this.w3 = objArr2 == true ? "tapv3.stel.com" : "apv3.stel.com";
        }
        if (this.d4.contains("webFileDatacenterId")) {
            this.x3 = this.d4.getInt("webFileDatacenterId", 4);
        } else {
            this.x3 = objArr2 != false ? 2 : 4;
        }
        SparseIntArray sparseIntArray = this.J0;
        String string3 = this.d4.getString("premiumFeaturesTypesToPosition", null);
        sparseIntArray.clear();
        if (string3 != null) {
            String[] split = string3.split("_");
            for (int i4 = 0; i4 < split.length; i4++) {
                sparseIntArray.put(Integer.parseInt(split[i4]), i4);
            }
        }
        SparseIntArray sparseIntArray2 = this.K0;
        String string4 = this.d4.getString("businessFeaturesTypesToPosition", null);
        sparseIntArray2.clear();
        if (string4 != null) {
            String[] split2 = string4.split("_");
            for (int i5 = 0; i5 < split2.length; i5++) {
                sparseIntArray2.put(Integer.parseInt(split2[i5]), i5);
            }
        }
        if (this.A3 != null) {
            this.A3 = new HashSet(this.A3);
        } else {
            this.A3 = new HashSet();
        }
        if (this.B3 != null) {
            this.B3 = new HashSet(this.B3);
        } else {
            this.B3 = new HashSet();
        }
        this.F3 = this.d4.getString("autologinToken", null);
        Set<String> stringSet = this.d4.getStringSet("diceEmojies", null);
        if (stringSet == null) {
            HashSet hashSet2 = new HashSet();
            this.E3 = hashSet2;
            hashSet2.add("🎲");
            this.E3.add("🎯");
        } else {
            this.E3 = new HashSet(stringSet);
        }
        String string5 = this.d4.getString("diceSuccess", null);
        if (string5 == null) {
            this.G3.put("🎯", new gp7(62, 6));
        } else {
            try {
                byte[] decode = Base64.decode(string5, 0);
                if (decode != null) {
                    SerializedData serializedData = new SerializedData(decode);
                    int readInt32 = serializedData.readInt32(true);
                    for (int i6 = 0; i6 < readInt32; i6++) {
                        this.G3.put(serializedData.readString(true), new gp7(serializedData.readInt32(true), serializedData.readInt32(true)));
                    }
                    serializedData.cleanup();
                }
            } catch (Exception e2) {
                lk4.g(e2, true);
            }
        }
        String string6 = this.d4.getString("emojiSounds", null);
        if (string6 != null) {
            try {
                byte[] decode2 = Base64.decode(string6, 0);
                if (decode2 != null) {
                    SerializedData serializedData2 = new SerializedData(decode2);
                    int readInt322 = serializedData2.readInt32(true);
                    for (int i7 = 0; i7 < readInt322; i7++) {
                        HashMap hashMap = this.H3;
                        String readString = serializedData2.readString(true);
                        long readInt64 = serializedData2.readInt64(true);
                        long readInt642 = serializedData2.readInt64(true);
                        byte[] readByteArray = serializedData2.readByteArray(true);
                        hp7 hp7Var = new hp7();
                        hp7Var.a = readInt64;
                        hp7Var.b = readInt642;
                        hp7Var.c = readByteArray;
                        hashMap.put(readString, hp7Var);
                    }
                    serializedData2.cleanup();
                }
            } catch (Exception e3) {
                lk4.g(e3, true);
            }
        }
        String string7 = this.d4.getString("gifSearchEmojies", null);
        if (string7 == null) {
            this.D3.add("👍");
            this.D3.add("👎");
            this.D3.add("😍");
            this.D3.add("😂");
            this.D3.add("😮");
            this.D3.add("🙄");
            this.D3.add("😥");
            this.D3.add("😡");
            this.D3.add("🥳");
            this.D3.add("😎");
        } else {
            try {
                byte[] decode3 = Base64.decode(string7, 0);
                if (decode3 != null) {
                    SerializedData serializedData3 = new SerializedData(decode3);
                    int readInt323 = serializedData3.readInt32(true);
                    for (int i8 = 0; i8 < readInt323; i8++) {
                        this.D3.add(serializedData3.readString(true));
                    }
                    serializedData3.cleanup();
                }
            } catch (Exception e4) {
                lk4.g(e4, true);
            }
        }
        an.i3(new dl7(this, (byte) 15), 2000L);
        an.i3(new dl7(this, (byte) 7), 2000L);
        an.i3(new dl7(this, (byte) 16), 400L);
        h1e h1eVar = new h1e(i);
        h1eVar.a = new dv6();
        h1eVar.b = new dv6();
        h1eVar.c = new LongSparseIntArray();
        h1eVar.d = new LongSparseIntArray();
        h1eVar.e = new dv6();
        h1eVar.f = new dv6();
        h1eVar.h = new LongSparseLongArray();
        h1eVar.n = new LongSparseIntArray();
        new LongSparseIntArray();
        h1eVar.r = new LongSparseIntArray();
        h1eVar.s = new dv6();
        this.m4 = h1eVar;
        this.n4 = new s81(i);
        this.o4 = new z7e(this);
        Utilities.e.b(new dl7(this, (byte) 17));
    }

    public static ArrayList A0(TLRPC.Updates updates, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (updates != null) {
            if (cls.isInstance(updates.update)) {
                p8c p8cVar = updates.update;
                updates.update = null;
                arrayList.add((p8c) cls.cast(p8cVar));
            }
            if (updates.updates != null) {
                int i = 0;
                while (i < updates.updates.size()) {
                    if (cls.isInstance(updates.updates.get(i))) {
                        arrayList.add((p8c) cls.cast(updates.updates.remove(i)));
                        i--;
                    }
                    i++;
                }
            }
        }
        return arrayList;
    }

    public static SharedPreferences A1(int i) {
        return w1(i).c4;
    }

    public static boolean J2(TLRPC.User user) {
        return (user == null || !user.premium || O2(user)) ? false : true;
    }

    public static int J3(ArrayList arrayList) {
        TLRPC.Message message;
        int i;
        int i2 = TLObject.FLAG_31;
        for (int i3 = 0; arrayList != null && i3 < arrayList.size(); i3++) {
            hh7 hh7Var = (hh7) arrayList.get(i3);
            if (hh7Var != null && (message = hh7Var.k) != null && (i = message.date) > i2) {
                i2 = i;
            }
        }
        return i2;
    }

    public static boolean O2(TLRPC.User user) {
        if (user == null) {
            return false;
        }
        if (user.support) {
            return true;
        }
        long j = user.id;
        return j == 777000 || j == 333000 || j == 4240000 || j == 4244000 || j == 4245000 || j == 4246000 || j == 410000 || j == 420000 || j == 431000 || j == 431415000 || j == 434000 || j == 4243000 || j == 439000 || j == 449000 || j == 450000 || j == 452000 || j == 454000 || j == 4254000 || j == 455000 || j == 460000 || j == 470000 || j == 479000 || j == 796000 || j == 482000 || j == 490000 || j == 496000 || j == 497000 || j == 498000 || j == 4298000;
    }

    public static long T1(TLRPC.Reaction reaction) {
        if (reaction == null) {
            return 0L;
        }
        long j = reaction.tag_long_id;
        if (j != 0) {
            return j;
        }
        if (!(reaction instanceof TLRPC.TL_reactionEmoji)) {
            if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji)) {
                return 0L;
            }
            long j2 = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            reaction.tag_long_id = j2;
            return j2;
        }
        int i = 0;
        String substring = Utilities.a(((TLRPC.TL_reactionEmoji) reaction).emoticon).substring(0, 16);
        int length = substring.length();
        if (length == 0) {
            throw new NumberFormatException("empty string");
        }
        if (substring.charAt(0) == '+' && length > 1) {
            i = 1;
        }
        long j3 = 0;
        while (i < length) {
            int digit = Character.digit(substring.charAt(i), 16);
            if (digit == -1) {
                throw new NumberFormatException(substring.toString());
            }
            if (j3 < 0 || j3 > 1152921504606846975L || (j3 == 1152921504606846975L && digit > 15)) {
                throw new NumberFormatException("Too large for unsigned long: ".concat(substring.toString()));
            }
            j3 = (j3 << 4) + digit;
            i++;
        }
        reaction.tag_long_id = j3;
        return j3;
    }

    public static boolean U2(TLRPC.UserFull userFull) {
        if (userFull != null) {
            return userFull.noforwards_peer_enabled || userFull.noforwards_my_enabled;
        }
        return false;
    }

    public static long W1(p8c p8cVar) {
        if (p8cVar instanceof tbc) {
            return ((tbc) p8cVar).message.peer_id.channel_id;
        }
        if (p8cVar instanceof kac) {
            return ((kac) p8cVar).message.peer_id.channel_id;
        }
        if (p8cVar instanceof xcc) {
            return ((xcc) p8cVar).channel_id;
        }
        if (p8cVar instanceof e9c) {
            return ((e9c) p8cVar).channel_id;
        }
        if (p8cVar instanceof d9c) {
            return ((d9c) p8cVar).channel_id;
        }
        if (p8cVar instanceof h9c) {
            return ((h9c) p8cVar).channel_id;
        }
        if (p8cVar instanceof g9c) {
            return ((g9c) p8cVar).channel_id;
        }
        if (p8cVar instanceof c9c) {
            return ((c9c) p8cVar).channel_id;
        }
        if (p8cVar instanceof b9c) {
            return ((b9c) p8cVar).channel_id;
        }
        if (p8cVar instanceof k9c) {
            return ((k9c) p8cVar).channel_id;
        }
        if (p8cVar instanceof w9c) {
            return ((w9c) p8cVar).channel_id;
        }
        if (p8cVar instanceof aac) {
            return ((aac) p8cVar).peer.channel_id;
        }
        if (p8cVar instanceof wcc) {
            return ((wcc) p8cVar).channel_id;
        }
        if (p8cVar instanceof ncc) {
            return ((ncc) p8cVar).peer.channel_id;
        }
        if (p8cVar instanceof occ) {
            return ((occ) p8cVar).peer.channel_id;
        }
        if (p8cVar instanceof ucc) {
            return ((ucc) p8cVar).channel_id;
        }
        if (p8cVar instanceof vcc) {
            return ((vcc) p8cVar).channel_id;
        }
        if (p8cVar instanceof i9c) {
            return ((i9c) p8cVar).channel_id;
        }
        if (p8cVar instanceof lcc) {
            return ((lcc) p8cVar).channel_id;
        }
        if (p8cVar instanceof j9c) {
            return ((j9c) p8cVar).channel_id;
        }
        if (!z31.a) {
            return 0L;
        }
        lk4.d("trying to get unknown update channel_id for " + p8cVar);
        return 0L;
    }

    public static int X1(p8c p8cVar) {
        if (p8cVar instanceof z9c) {
            return ((z9c) p8cVar).pts;
        }
        if (p8cVar instanceof aac) {
            return ((aac) p8cVar).pts;
        }
        if (p8cVar instanceof tbc) {
            return ((tbc) p8cVar).pts;
        }
        if (p8cVar instanceof cdc) {
            return ((cdc) p8cVar).pts;
        }
        if (p8cVar instanceof wbc) {
            return ((wbc) p8cVar).pts;
        }
        if (p8cVar instanceof nac) {
            return ((nac) p8cVar).pts;
        }
        if (p8cVar instanceof sec) {
            return ((sec) p8cVar).pts;
        }
        if (p8cVar instanceof bdc) {
            return ((bdc) p8cVar).pts;
        }
        if (p8cVar instanceof k9c) {
            return ((k9c) p8cVar).pts;
        }
        if (p8cVar instanceof w9c) {
            return ((w9c) p8cVar).pts;
        }
        if (p8cVar instanceof kac) {
            return ((kac) p8cVar).pts;
        }
        if (p8cVar instanceof ddc) {
            return ((ddc) p8cVar).pts;
        }
        if (p8cVar instanceof h9c) {
            return ((h9c) p8cVar).pts;
        }
        if (p8cVar instanceof uac) {
            return ((uac) p8cVar).pts;
        }
        if (p8cVar instanceof lcc) {
            return ((lcc) p8cVar).pts;
        }
        if (p8cVar instanceof pcc) {
            return ((pcc) p8cVar).pts;
        }
        if (p8cVar instanceof obc) {
            return ((obc) p8cVar).pts;
        }
        return 0;
    }

    public static int Y1(p8c p8cVar) {
        if (p8cVar instanceof z9c) {
            return ((z9c) p8cVar).pts_count;
        }
        if (p8cVar instanceof aac) {
            return ((aac) p8cVar).pts_count;
        }
        if (p8cVar instanceof tbc) {
            return ((tbc) p8cVar).pts_count;
        }
        if (p8cVar instanceof cdc) {
            return ((cdc) p8cVar).pts_count;
        }
        if (p8cVar instanceof wbc) {
            return ((wbc) p8cVar).pts_count;
        }
        if (p8cVar instanceof nac) {
            return ((nac) p8cVar).pts_count;
        }
        if (p8cVar instanceof sec) {
            return ((sec) p8cVar).pts_count;
        }
        if (p8cVar instanceof bdc) {
            return ((bdc) p8cVar).pts_count;
        }
        if (p8cVar instanceof k9c) {
            return ((k9c) p8cVar).pts_count;
        }
        if (p8cVar instanceof w9c) {
            return ((w9c) p8cVar).pts_count;
        }
        if (p8cVar instanceof kac) {
            return ((kac) p8cVar).pts_count;
        }
        if (p8cVar instanceof ddc) {
            return ((ddc) p8cVar).pts_count;
        }
        if (p8cVar instanceof uac) {
            return ((uac) p8cVar).pts_count;
        }
        if (p8cVar instanceof lcc) {
            return ((lcc) p8cVar).pts_count;
        }
        if (p8cVar instanceof pcc) {
            return ((pcc) p8cVar).pts_count;
        }
        if (p8cVar instanceof obc) {
            return ((obc) p8cVar).pts_count;
        }
        return 0;
    }

    public static int Z1(p8c p8cVar) {
        if ((p8cVar instanceof wbc) || (p8cVar instanceof ddc) || (p8cVar instanceof bdc) || (p8cVar instanceof cdc) || (p8cVar instanceof z9c) || (p8cVar instanceof sec) || (p8cVar instanceof nac) || (p8cVar instanceof uac) || (p8cVar instanceof pcc) || (p8cVar instanceof obc)) {
            return 0;
        }
        if (p8cVar instanceof ubc) {
            return 1;
        }
        if ((p8cVar instanceof tbc) || (p8cVar instanceof w9c) || (p8cVar instanceof kac) || (p8cVar instanceof k9c) || (p8cVar instanceof lcc)) {
            return 2;
        }
        if (p8cVar instanceof aac) {
            return ((aac) p8cVar).peer instanceof TLRPC.TL_peerChannel ? 2 : 0;
        }
        return 3;
    }

    public static /* synthetic */ String Z2(int[] iArr) {
        return (String) DesugarArrays.stream(iArr).mapToObj(new yk7((byte) 1)).collect(Collectors.joining(","));
    }

    public static String d2(TLRPC.User user) {
        String str = user.first_name;
        if (str != null && str.length() > 0) {
            return an.E2(user.first_name);
        }
        String str2 = user.last_name;
        return (str2 == null || str2.length() <= 0) ? "" : an.E2(user.last_name);
    }

    public static SharedPreferences f1() {
        return w1(0).e4;
    }

    public static SharedPreferences g1() {
        return w1(0).d4;
    }

    public static SharedPreferences h1() {
        return w1(0).c4;
    }

    public static TLRPC.TL_wallPaperSettings h2(aqd aqdVar) {
        TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
        tL_wallPaperSettings.blur = aqdVar.i;
        tL_wallPaperSettings.motion = aqdVar.j;
        int i = aqdVar.d;
        if (i != 0) {
            tL_wallPaperSettings.background_color = i & 16777215;
            int i2 = tL_wallPaperSettings.flags;
            tL_wallPaperSettings.intensity = (int) (aqdVar.k * 100.0f);
            tL_wallPaperSettings.flags = i2 | 9;
        } else {
            float f = aqdVar.k;
            if (f > 0.0f) {
                tL_wallPaperSettings.intensity = (int) (f * 100.0f);
                tL_wallPaperSettings.flags |= 8;
            }
        }
        int i3 = aqdVar.e;
        if (i3 != 0) {
            tL_wallPaperSettings.second_background_color = i3 & 16777215;
            tL_wallPaperSettings.rotation = an.u1(aqdVar.h, true);
            tL_wallPaperSettings.flags |= 16;
        }
        int i4 = aqdVar.f;
        if (i4 != 0) {
            tL_wallPaperSettings.third_background_color = i4 & 16777215;
            tL_wallPaperSettings.flags |= 32;
        }
        int i5 = aqdVar.g;
        if (i5 != 0) {
            tL_wallPaperSettings.fourth_background_color = i5 & 16777215;
            tL_wallPaperSettings.flags |= 64;
        }
        return tL_wallPaperSettings;
    }

    public static boolean i2(String str, ArrayList arrayList) {
        String lowerCase = str.toLowerCase();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            String lowerCase2 = ((TL_account.WebDomainException) arrayList.get(i)).domain.toLowerCase();
            if (TextUtils.equals(lowerCase2, lowerCase)) {
                return true;
            }
            if (lowerCase.endsWith("." + lowerCase2)) {
                return true;
            }
        }
        return false;
    }

    public static TLRPC.InputChannel k1(TLRPC.Chat chat) {
        if (!xg2.T(chat)) {
            return new TLRPC.TL_inputChannelEmpty();
        }
        if (chat.access_hash != 0 || chat.fromMessageDialogId == 0 || chat.fromMessageId == 0) {
            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
            tL_inputChannel.channel_id = chat.id;
            tL_inputChannel.access_hash = chat.access_hash;
            return tL_inputChannel;
        }
        TLRPC.TL_inputChannelFromMessage tL_inputChannelFromMessage = new TLRPC.TL_inputChannelFromMessage();
        tL_inputChannelFromMessage.channel_id = chat.id;
        tL_inputChannelFromMessage.peer = w1(aee.w0).n1(chat.fromMessageDialogId);
        tL_inputChannelFromMessage.msg_id = chat.fromMessageId;
        return tL_inputChannelFromMessage;
    }

    public static void l0(ArrayList arrayList, TL_account.WebDomainException webDomainException) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            if (TL_account.WebDomainException.equalsByDomain((TL_account.WebDomainException) arrayList.get(i), webDomainException)) {
                arrayList.remove(i);
                i--;
                size--;
            }
            i++;
        }
    }

    public static g3c l1(int i) {
        g3c g3cVar = new g3c();
        g3cVar.id = i;
        return g3cVar;
    }

    public static ArrayList m1(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(l1(((Integer) arrayList.get(i)).intValue()));
        }
        return arrayList2;
    }

    public static void m5(String str, e eVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getParentActivity());
        String M0 = oo6.M0(2131751377, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        HashMap hashMap = new HashMap();
        int i = fqd.F5;
        hashMap.put("info1", Integer.valueOf(eVar.getThemedColor(i)));
        hashMap.put("info2", Integer.valueOf(eVar.getThemedColor(i)));
        alertDialog$Builder.l(R.raw.not_available, 52, eVar.getThemedColor(i), hashMap);
        dfVar.a0 = true;
        alertDialog$Builder.j(oo6.M0(2131751964, null), null);
        dfVar.X = str;
        eVar.showDialog(dfVar);
    }

    public static TLRPC.InputPeer o1(TLObject tLObject) {
        if (tLObject instanceof TLRPC.User) {
            return r1((TLRPC.User) tLObject);
        }
        if (tLObject instanceof TLRPC.Chat) {
            return p1((TLRPC.Chat) tLObject);
        }
        return null;
    }

    public static TLRPC.InputPeer p1(TLRPC.Chat chat) {
        if (!xg2.T(chat)) {
            TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
            tL_inputPeerChat.chat_id = chat.id;
            return tL_inputPeerChat;
        }
        if (chat == null || chat.access_hash != 0 || chat.fromMessageDialogId == 0 || chat.fromMessageId == 0) {
            TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
            tL_inputPeerChannel.channel_id = chat.id;
            tL_inputPeerChannel.access_hash = chat.access_hash;
            return tL_inputPeerChannel;
        }
        TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
        tL_inputPeerChannelFromMessage.channel_id = chat.id;
        tL_inputPeerChannelFromMessage.peer = w1(aee.w0).n1(chat.fromMessageDialogId);
        tL_inputPeerChannelFromMessage.msg_id = chat.fromMessageId;
        return tL_inputPeerChannelFromMessage;
    }

    public static TLRPC.TL_emojiStatusCollectible q0(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = new TLRPC.TL_emojiStatusCollectible();
        tL_emojiStatusCollectible.collectible_id = tL_starGiftUnique.id;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        tL_emojiStatusCollectible.title = tL_starGiftUnique.title + " #" + tL_starGiftUnique.num;
        if (stargiftattributemodel != null) {
            tL_emojiStatusCollectible.document_id = stargiftattributemodel.document.id;
        }
        if (stargiftattributepattern != null) {
            tL_emojiStatusCollectible.pattern_document_id = stargiftattributepattern.document.id;
        }
        if (stargiftattributebackdrop != null) {
            tL_emojiStatusCollectible.center_color = stargiftattributebackdrop.center_color;
            tL_emojiStatusCollectible.edge_color = stargiftattributebackdrop.edge_color;
            tL_emojiStatusCollectible.text_color = stargiftattributebackdrop.text_color;
            tL_emojiStatusCollectible.pattern_color = stargiftattributebackdrop.pattern_color;
        }
        return tL_emojiStatusCollectible;
    }

    public static TLRPC.InputPeer r1(TLRPC.User user) {
        if (user == null || user.access_hash != 0 || user.fromMessageDialogId == 0 || user.fromMessageId == 0) {
            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
            tL_inputPeerUser.user_id = user.id;
            tL_inputPeerUser.access_hash = user.access_hash;
            return tL_inputPeerUser;
        }
        TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
        tL_inputPeerUserFromMessage.user_id = user.id;
        tL_inputPeerUserFromMessage.peer = w1(aee.w0).n1(user.fromMessageDialogId);
        tL_inputPeerUserFromMessage.msg_id = user.fromMessageId;
        return tL_inputPeerUserFromMessage;
    }

    public static boolean t0(TLRPC.MessageMedia messageMedia, TLRPC.MessageMedia messageMedia2) {
        return messageMedia instanceof TLRPC.TL_messageMediaDocument ? (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) && messageMedia.document.id == messageMedia2.document.id : (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo.id == messageMedia2.photo.id;
    }

    public static void u0(long j, TLObject tLObject, ArrayList arrayList) {
        int i = 0;
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            if (user.access_hash == 0 && user.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                    if (cm3.n(message.from_id) == user.id) {
                        user.fromMessageDialogId = j;
                        user.fromMessageId = message.id;
                        return;
                    }
                    i++;
                }
                return;
            }
            return;
        }
        if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            if (chat.access_hash == 0 && chat.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    TLRPC.Message message2 = (TLRPC.Message) arrayList.get(i);
                    if (cm3.n(message2.from_id) == (-chat.id)) {
                        chat.fromMessageDialogId = j;
                        chat.fromMessageId = message2.id;
                        return;
                    }
                    i++;
                }
            }
        }
    }

    public static TLRPC.InputMedia u5(TLRPC.MessageMedia messageMedia) {
        if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputMediaDocument.id = tL_inputDocument;
            TLRPC.Document document = messageMedia.document;
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            return tL_inputMediaDocument;
        }
        if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
            return null;
        }
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
        tL_inputMediaPhoto.id = tL_inputPhoto;
        TLRPC.Photo photo = messageMedia.photo;
        tL_inputPhoto.id = photo.id;
        tL_inputPhoto.access_hash = photo.access_hash;
        tL_inputPhoto.file_reference = photo.file_reference;
        return tL_inputMediaPhoto;
    }

    public static TLRPC.InputWallPaper v1(aqd aqdVar) {
        if (aqdVar.l <= 0) {
            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
            tL_inputWallPaperSlug.slug = aqdVar.c;
            return tL_inputWallPaperSlug;
        }
        TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
        tL_inputWallPaper.id = aqdVar.l;
        tL_inputWallPaper.access_hash = aqdVar.m;
        return tL_inputWallPaper;
    }

    public static wp7 w1(int i) {
        wp7 wp7Var;
        wp7 wp7Var2 = C5[i];
        if (wp7Var2 != null) {
            return wp7Var2;
        }
        synchronized (D5[i]) {
            wp7Var = C5[i];
            if (wp7Var == null) {
                wp7[] wp7VarArr = C5;
                wp7 wp7Var3 = new wp7(i);
                wp7VarArr[i] = wp7Var3;
                wp7Var = wp7Var3;
            }
        }
        return wp7Var;
    }

    public static ArrayList z0(TLRPC.Updates updates, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (updates != null) {
            if (cls.isInstance(updates.update)) {
                arrayList.add((p8c) cls.cast(updates.update));
            }
            if (updates.updates != null) {
                for (int i = 0; i < updates.updates.size(); i++) {
                    p8c p8cVar = updates.updates.get(i);
                    if (cls.isInstance(p8cVar)) {
                        arrayList.add((p8c) cls.cast(p8cVar));
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(long j, String str, cs2 cs2Var) {
        o3d o3dVar;
        if (xg2.S(this.currentAccount, j)) {
            exc excVar = new exc();
            excVar.channel = j1(j);
            excVar.title = str;
            o3dVar = excVar;
        } else {
            o3d o3dVar2 = new o3d();
            o3dVar2.chat_id = j;
            o3dVar2.title = str;
            o3dVar = o3dVar2;
        }
        getConnectionsManager().sendRequest(o3dVar, new tn7(this, cs2Var, (byte) 0), 64);
    }

    public final boolean A2(hh7 hh7Var) {
        return hh7Var != null && z2(hh7.E0(hh7Var.k));
    }

    public final void A3(long j, int i, long j2) {
        ms7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new cr7(messagesStorage, i, -j, j2, (byte) 0));
        if (j == 0) {
            a8d a8dVar = new a8d();
            a8dVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(a8dVar, new ak7(this, (byte) 13));
        } else {
            uxc uxcVar = new uxc();
            uxcVar.channel = j1(j);
            uxcVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(uxcVar, new bj2((byte) 0));
        }
    }

    public final void A4(int i) {
        long j = i | 2305843009213693952L;
        dv6 dv6Var = this.W;
        TLRPC.Dialog dialog = (TLRPC.Dialog) dv6Var.f(j);
        if (dialog == null) {
            return;
        }
        dv6Var.l(j);
        this.y.remove(dialog);
        o5(null);
        getNotificationCenter().k(q28.r, new Object[0]);
        getNotificationCenter().k(q28.f0, Integer.valueOf(i));
    }

    public final void A5(Runnable runnable, long j) {
        TLRPC.Chat O0;
        j0d j0dVar = new j0d();
        TLRPC.User user = null;
        if (j > 0) {
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 == null) {
                return;
            }
            user = b2;
            O0 = null;
        } else {
            O0 = O0(Long.valueOf(-j));
            if (O0 == null) {
                return;
            }
        }
        this.D0--;
        this.C0.delete(j);
        if (user != null) {
            j0dVar.id = r1(user);
        } else {
            j0dVar.id = p1(O0);
        }
        getNotificationCenter().k(q28.i0, new Object[0]);
        getConnectionsManager().sendRequest(j0dVar, new jk5(runnable, (byte) 10));
    }

    public final void B() {
        if (this.m0 || !S1().h.isEmpty()) {
            boolean[] zArr = {false};
            r0(1, zArr);
            if (zArr[0]) {
                o5(null);
                getNotificationCenter().k(q28.r, new Object[0]);
            }
        } else {
            A4(1);
        }
        getNotificationCenter().k(2, 0);
    }

    public final void B0() {
        ms7 messagesStorage = getMessagesStorage();
        messagesStorage.J();
        int i = messagesStorage.w;
        ms7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.J();
        int i2 = messagesStorage2.r;
        ms7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.J();
        int i3 = messagesStorage3.n;
        ms7 messagesStorage4 = getMessagesStorage();
        messagesStorage4.J();
        H4(true, i, i2, i3, messagesStorage4.s);
        o48 notificationsController = getNotificationsController();
        notificationsController.getClass();
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        o48.o0.b(new c48(notificationsController, (byte) 7));
    }

    public final Long B1() {
        if (this.U3 == null && !this.l5) {
            this.l5 = true;
            getConnectionsManager().sendRequest(new z5d(), null);
        }
        return this.U3;
    }

    public final boolean B2() {
        ft ftVar = this.r4;
        return (ftVar.n3.f() == 0 || ftVar.o3.f() == 0) ? false : true;
    }

    public final void B3(long j, long j2) {
        if (cm3.B(j) || j == getUserConfig().e()) {
            return;
        }
        ms7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new cr7(messagesStorage, j2, j, 0, (byte) 1));
        z7d z7dVar = new z7d();
        z7dVar.peer = n1(j);
        if (j2 != 0) {
            z7dVar.top_msg_id = (int) j2;
            z7dVar.flags |= 1;
        }
        getConnectionsManager().sendRequest(z7dVar, null);
    }

    public final void B4() {
        TLRPC.Dialog dialog = this.v2;
        if (dialog == null) {
            return;
        }
        long j = dialog.id;
        if (j < 0) {
            TLRPC.Chat O0 = O0(Long.valueOf(-j));
            if (xg2.r0(O0) || O0.restricted) {
                x4(this.v2);
            }
        } else {
            x4(dialog);
        }
        this.v2 = null;
        o5(null);
        getNotificationCenter().k(q28.r, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B5(long j, TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique, n18 n18Var) {
        ryc rycVar;
        boolean z = j == 0 || j == getUserConfig().e();
        if (z) {
            this.D4++;
            this.E4++;
        }
        TLRPC.EmojiStatus q0 = ((emojiStatus instanceof TLRPC.TL_inputEmojiStatusCollectible) && g09.B(tL_starGiftUnique)) ? q0(tL_starGiftUnique) : emojiStatus;
        if (z) {
            ttc ttcVar = new ttc();
            ttcVar.emoji_status = emojiStatus;
            TLRPC.User f = getUserConfig().f();
            rycVar = ttcVar;
            if (f != null) {
                f.emoji_status = q0;
                getNotificationCenter().k(q28.v5, f);
                rycVar = ttcVar;
            }
        } else {
            ryc rycVar2 = new ryc();
            long j2 = -j;
            rycVar2.channel = j1(j2);
            rycVar2.emoji_status = emojiStatus;
            TLRPC.Chat O0 = O0(Long.valueOf(j2));
            rycVar = rycVar2;
            if (O0 != null) {
                O0.flags |= 512;
                O0.emoji_status = q0;
                h4(O0, true);
                rycVar = rycVar2;
            }
        }
        getMessagesController().E5(j, q0);
        getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_19));
        getConnectionsManager().sendRequest(rycVar, new vl1((Object) this, z, (Object) n18Var, (byte) 9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean C(Bundle bundle, e eVar, hh7 hh7Var, ws1 ws1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        df dfVar;
        s5d s5dVar;
        if (eVar == null) {
            return true;
        }
        long j = bundle.getLong("user_id", 0L);
        long j2 = bundle.getLong("chat_id", 0L);
        int i = bundle.getInt("message_id", 0);
        if (j != 0) {
            user = b2(Long.valueOf(j));
            chat = null;
        } else if (j2 != 0) {
            chat = O0(Long.valueOf(j2));
            user = null;
        } else {
            user = null;
            chat = null;
        }
        if (user == null && chat == null) {
            return true;
        }
        String I1 = chat != null ? I1(chat.restriction_reason) : I1(user.restriction_reason);
        if (I1 != null) {
            m5(I1, eVar);
            return false;
        }
        if (i == 0 || hh7Var == null || chat == null || chat.access_hash != 0) {
            if (i == 0 || hh7Var == null || ws1Var == null) {
                return true;
            }
            ws1Var.d();
            ws1Var.b = s0(-j2, i, new s63((Object) ws1Var, (Object) eVar, (Object) bundle, (byte) 27));
            return false;
        }
        long E0 = hh7.E0(hh7Var.k);
        if (cm3.B(E0)) {
            return true;
        }
        if (ws1Var != null) {
            ws1Var.d();
            dfVar = null;
        } else {
            dfVar = new df(3, null, eVar.getParentActivity());
        }
        if (E0 < 0) {
            chat = O0(Long.valueOf(-E0));
        }
        if (E0 > 0 || !xg2.T(chat)) {
            s5d s5dVar2 = new s5d();
            s5dVar2.id.add(l1(hh7Var.i1()));
            s5dVar = s5dVar2;
        } else {
            TLRPC.Chat O0 = O0(Long.valueOf(-E0));
            mxc mxcVar = new mxc();
            mxcVar.channel = k1(O0);
            mxcVar.id.add(l1(hh7Var.i1()));
            s5dVar = mxcVar;
        }
        int sendRequest = getConnectionsManager().sendRequest(s5dVar, new dq0(this, (Object) dfVar, (Object) ws1Var, (Object) eVar, (Object) bundle, (byte) 10));
        if (dfVar == null) {
            ws1Var.b = new nf5((Object) this, sendRequest, (Object) eVar, (byte) 14);
            ws1Var.d();
            return false;
        }
        dfVar.setOnCancelListener(new zg(this, sendRequest, eVar, (byte) 2));
        eVar.setVisibleDialog(dfVar);
        dfVar.show();
        return false;
    }

    public final void C0(long j, boolean z) {
        TLRPC.Chat O0 = O0(Long.valueOf(j));
        if (O0 == null || !xg2.S(this.currentAccount, j)) {
            return;
        }
        if ((xg2.r0(O0) && !z) || O0.creator || xg2.p0(O0)) {
            return;
        }
        TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
        tL_messageService.flags = 256;
        int i = getUserConfig().i();
        tL_messageService.id = i;
        tL_messageService.local_id = i;
        if (!(O0 instanceof TLRPC.TL_channel) || z) {
            tL_messageService.date = getConnectionsManager().getCurrentTime();
        } else {
            tL_messageService.date = O0.date;
        }
        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
        tL_messageService.from_id = tL_peerUser;
        tL_peerUser.user_id = getUserConfig().e();
        TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
        tL_messageService.peer_id = tL_peerChannel;
        tL_peerChannel.channel_id = j;
        tL_messageService.dialog_id = -j;
        tL_messageService.post = true;
        TLRPC.TL_messageActionChatAddUser tL_messageActionChatAddUser = new TLRPC.TL_messageActionChatAddUser();
        tL_messageService.action = tL_messageActionChatAddUser;
        tL_messageActionChatAddUser.users.add(Long.valueOf(getUserConfig().e()));
        getUserConfig().u(false);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(tL_messageService);
        arrayList.add(new hh7(this.currentAccount, tL_messageService, true, false));
        getMessagesStorage().o1(arrayList2, true, true, false, 0, false, 0, 0L);
        an.h3(new ik7(this, j, arrayList, (byte) 4));
    }

    public final TLRPC.Peer C1(long j) {
        if (j >= 0) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = j;
            return tL_peerUser;
        }
        long j2 = -j;
        if (xg2.T(O0(Long.valueOf(j2)))) {
            TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
            tL_peerChannel.channel_id = j2;
            return tL_peerChannel;
        }
        TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
        tL_peerChat.chat_id = j2;
        return tL_peerChat;
    }

    public final boolean C2(long j) {
        ArrayList arrayList = this.N0;
        return !arrayList.isEmpty() && arrayList.contains(Long.valueOf(j));
    }

    public final void C3(long j, int i, long j2) {
        TLRPC.EncryptedChat c1;
        if (j2 == 0 || j == 0) {
            return;
        }
        if ((i > 0 || i == Integer.MIN_VALUE) && cm3.B(j) && (c1 = c1(Integer.valueOf((int) (j & 4294967295L)))) != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(j2));
            getSecretChatHelper().u(c1, arrayList, null);
            if (i > 0) {
                int currentTime = getConnectionsManager().getCurrentTime();
                ms7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new jq7(messagesStorage, c1.id, arrayList, 0, currentTime, currentTime));
            }
        }
    }

    public final void C4(long j, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        byte b = 0;
        if (j == 0) {
            p5c p5cVar = this.C3;
            int i = q28.u1;
            if (p5cVar != null && TextUtils.equals(str, p5cVar.suggestion)) {
                this.C3 = null;
                getNotificationCenter().k(i, new Object[0]);
            } else {
                if (!this.A3.remove(str) && this.B3.contains(str)) {
                    return;
                }
                this.B3.add(str);
                SharedPreferences.Editor edit = this.d4.edit();
                edit.putStringSet("pendingSuggestions", this.A3);
                edit.putStringSet("dismissedSuggestions", this.B3);
                edit.commit();
                getNotificationCenter().k(i, new Object[0]);
            }
        }
        i1d i1dVar = new i1d();
        i1dVar.suggestion = str;
        if (j == 0) {
            i1dVar.peer = new TLRPC.TL_inputPeerEmpty();
        } else {
            i1dVar.peer = n1(j);
        }
        getConnectionsManager().sendRequest(i1dVar, new bj2(b));
    }

    public final void C5(TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        B5(0L, emojiStatus, tL_starGiftUnique, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void D(long j, String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1809401834:
                if (str.equals("USER_BANNED_IN_CHANNEL")) {
                    c = 0;
                    break;
                }
                break;
            case -795226617:
                if (str.equals("CHANNEL_PRIVATE")) {
                    c = 1;
                    break;
                }
                break;
            case -471086771:
                if (str.equals("CHANNEL_PUBLIC_GROUP_NA")) {
                    c = 2;
                    break;
                }
                break;
        }
        int i = q28.W;
        switch (c) {
            case 0:
                getNotificationCenter().k(i, Long.valueOf(j), 2);
                break;
            case 1:
                getNotificationCenter().k(i, Long.valueOf(j), 0);
                break;
            case 2:
                getNotificationCenter().k(i, Long.valueOf(j), 1);
                break;
        }
    }

    public final String D0(long j, long j2) {
        TLRPC.ChannelParticipant channelParticipant;
        TLRPC.ChannelParticipant channelParticipant2;
        if (j == j2) {
            return "";
        }
        dv6 dv6Var = (dv6) this.v1.f(j);
        if (dv6Var != null && (channelParticipant2 = (TLRPC.ChannelParticipant) dv6Var.f(j2)) != null) {
            String str = channelParticipant2.rank;
            if (str != null) {
                return str;
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                return oo6.M0(2131752130, null);
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                return oo6.M0(2131752131, null);
            }
        }
        TLRPC.ChatFull P0 = P0(j);
        if (P0 != null && P0.participants != null) {
            int i = 0;
            while (true) {
                if (i >= P0.participants.participants.size()) {
                    break;
                }
                TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    String str2 = chatParticipant.rank;
                    if (str2 != null) {
                        return str2;
                    }
                    if ((chatParticipant instanceof TLRPC.TL_chatChannelParticipant) && (channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant) != null) {
                        return channelParticipant.rank;
                    }
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantCreator) {
                        return oo6.M0(2131752130, null);
                    }
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                        return oo6.M0(2131752131, null);
                    }
                } else {
                    i++;
                }
            }
        }
        return null;
    }

    public final String D1(long j) {
        return E1(j, false);
    }

    public final boolean D2(TLRPC.Chat chat, TLRPC.User user) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (chat != null && user != null) {
            if (nee.D(user)) {
                return !xg2.r0(chat);
            }
            TLRPC.ChatFull P0 = P0(chat.id);
            if (P0 != null && (chatParticipants = P0.participants) != null && (arrayList = chatParticipants.participants) != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = arrayList.get(i);
                    if (chatParticipant != null && chatParticipant.user_id == user.id) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D3(long j, int i, TLRPC.InputChannel inputChannel, int i2, long j2, boolean z) {
        long j3;
        NativeByteBuffer nativeByteBuffer;
        if (i == 0 || i2 < 0) {
            return;
        }
        TLRPC.InputChannel j1 = (cm3.y(j) && inputChannel == null) ? j1(j) : inputChannel;
        if (j2 == 0) {
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(20 + (j1 != null ? j1.getObjectSize() : 0));
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(z ? 23 : 101);
                nativeByteBuffer.writeInt64(j);
                nativeByteBuffer.writeInt32(i);
                nativeByteBuffer.writeInt32(i2);
                if (j1 != null) {
                    j1.serializeToStream(nativeByteBuffer);
                }
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                lk4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j3 = getMessagesStorage().B(nativeByteBuffer);
                int currentTime = getConnectionsManager().getCurrentTime();
                if (z) {
                }
                if (j1 != null) {
                }
            }
            j3 = getMessagesStorage().B(nativeByteBuffer);
        } else {
            j3 = j2;
        }
        int currentTime2 = getConnectionsManager().getCurrentTime();
        if (z) {
            ms7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new cq7(messagesStorage, currentTime2, currentTime2, i2, i, j));
        }
        if (j1 != null) {
            a8d a8dVar = new a8d();
            a8dVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(a8dVar, new pk7(this, j3, (byte) 4));
        } else {
            uxc uxcVar = new uxc();
            uxcVar.channel = j1;
            uxcVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(uxcVar, new pk7(this, j3, (byte) 3));
        }
    }

    public final void D4(kl9 kl9Var, String str) {
        int i;
        kl9 kl9Var2;
        boolean z;
        boolean z2;
        long j;
        int i2;
        long s;
        String str2;
        dv6 dv6Var = this.Y4;
        if (dv6Var != null) {
            long j2 = 0;
            TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) dv6Var.f(0L);
            if (tL_messages_savedReactionsTags == null) {
                dv6 dv6Var2 = this.Y4;
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                dv6Var2.k(0L, tL_messages_savedReactionsTags2);
                tL_messages_savedReactionsTags = tL_messages_savedReactionsTags2;
            }
            int i3 = 0;
            int i4 = 0;
            while (true) {
                i = 1;
                if (i4 >= tL_messages_savedReactionsTags.tags.size()) {
                    kl9Var2 = kl9Var;
                    z = false;
                    z2 = false;
                    break;
                }
                TLRPC.TL_savedReactionTag tL_savedReactionTag = tL_messages_savedReactionsTags.tags.get(i4);
                kl9Var2 = kl9Var;
                if (kl9Var2.f(tL_savedReactionTag.reaction)) {
                    boolean isEmpty = TextUtils.isEmpty(str);
                    String str3 = tL_savedReactionTag.title;
                    if (isEmpty) {
                        z = str3 != null;
                        tL_savedReactionTag.flags &= -2;
                        tL_savedReactionTag.title = null;
                    } else {
                        z = !TextUtils.equals(str3, str);
                        tL_savedReactionTag.flags |= 1;
                        tL_savedReactionTag.title = str;
                    }
                    z2 = true;
                } else {
                    i4++;
                }
            }
            if (!z2) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag2 = new TLRPC.TL_savedReactionTag();
                tL_savedReactionTag2.reaction = kl9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    tL_savedReactionTag2.title = str;
                }
                tL_savedReactionTag2.count = 1;
                tL_messages_savedReactionsTags.tags.add(tL_savedReactionTag2);
                z = true;
            }
            if (z) {
                bbd bbdVar = new bbd();
                bbdVar.reaction = kl9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    bbdVar.title = str;
                }
                getConnectionsManager().sendRequest(bbdVar, null);
                Collections.sort(tL_messages_savedReactionsTags.tags, new am6(this, (byte) 20));
                long j3 = 0;
                int i5 = 0;
                while (i5 < tL_messages_savedReactionsTags.tags.size()) {
                    TLRPC.TL_savedReactionTag tL_savedReactionTag3 = tL_messages_savedReactionsTags.tags.get(i5);
                    if (tL_savedReactionTag3.count <= 0) {
                        j = j2;
                    } else {
                        TLRPC.Reaction reaction = tL_savedReactionTag3.reaction;
                        int i6 = -1;
                        j = j2;
                        int i7 = 16;
                        if (reaction instanceof TLRPC.TL_reactionEmoji) {
                            String substring = Utilities.a(((TLRPC.TL_reactionEmoji) reaction).emoticon).substring(i3, 16);
                            int length = substring.length();
                            if (length == 0) {
                                throw new NumberFormatException("empty string");
                            }
                            int i8 = (substring.charAt(i3) != '+' || length <= i) ? i3 : i;
                            long j4 = j3;
                            long j5 = j;
                            while (i8 < length) {
                                int digit = Character.digit(substring.charAt(i8), 16);
                                if (digit == i6) {
                                    throw new NumberFormatException(substring.toString());
                                }
                                if (j5 < j || j5 > 1152921504606846975L || (j5 == 1152921504606846975L && digit > 15)) {
                                    throw new NumberFormatException("Too large for unsigned long: ".concat(substring.toString()));
                                }
                                j5 = (j5 << 4) + digit;
                                i8++;
                                i = i;
                                substring = substring;
                                i6 = -1;
                            }
                            i2 = i;
                            s = c57.s(j4, j5);
                        } else {
                            long j6 = j3;
                            i2 = i;
                            s = reaction instanceof TLRPC.TL_reactionCustomEmoji ? c57.s(j6, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id) : j6;
                        }
                        if ((tL_savedReactionTag3.flags & i2) != 0 && (str2 = tL_savedReactionTag3.title) != null) {
                            String substring2 = Utilities.a(str2).substring(0, 16);
                            int length2 = substring2.length();
                            if (length2 == 0) {
                                throw new NumberFormatException("empty string");
                            }
                            int i9 = (substring2.charAt(0) != '+' || length2 <= i2) ? 0 : 1;
                            long j7 = j;
                            while (i9 < length2) {
                                int digit2 = Character.digit(substring2.charAt(i9), i7);
                                if (digit2 == -1) {
                                    throw new NumberFormatException(substring2.toString());
                                }
                                if (j7 < j || j7 > 1152921504606846975L || (j7 == 1152921504606846975L && digit2 > 15)) {
                                    throw new NumberFormatException("Too large for unsigned long: ".concat(substring2.toString()));
                                }
                                j7 = (j7 << 4) + digit2;
                                i9++;
                                substring2 = substring2;
                                i7 = 16;
                            }
                            s = c57.s(s, j7);
                        }
                        j3 = c57.s(s, tL_savedReactionTag3.count);
                    }
                    i5++;
                    j2 = j;
                    i3 = 0;
                    i = 1;
                }
                tL_messages_savedReactionsTags.hash = j3;
                O4(j2, tL_messages_savedReactionsTags);
                getNotificationCenter().k(q28.n3, Long.valueOf(j2));
            }
        }
    }

    public final void D5() {
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        ConcurrentHashMap concurrentHashMap = this.l4;
        Iterator it = concurrentHashMap.keySet().iterator();
        Long l = null;
        while (it.hasNext()) {
            if (((Integer) concurrentHashMap.get(it.next())).intValue() > currentTimeMillis) {
                l = Long.valueOf(Math.min(l == null ? Long.MAX_VALUE : l.longValue(), r6 - currentTimeMillis));
            } else {
                it.remove();
            }
        }
        if (l == null) {
            dl7 dl7Var = this.k4;
            if (dl7Var != null) {
                this.j4 = -1L;
                this.i4 = -1L;
                an.r(dl7Var);
                return;
            }
            return;
        }
        long longValue = l.longValue() + 2;
        long j = currentTimeMillis;
        if (j + longValue != this.j4 + this.i4) {
            an.r(this.k4);
            this.j4 = j;
            this.i4 = longValue;
            dl7 dl7Var2 = new dl7(this, (byte) 10);
            this.k4 = dl7Var2;
            an.i3(dl7Var2, longValue * 1000);
        }
    }

    public final void E(long j, boolean z) {
        TLRPC.Chat O0 = O0(Long.valueOf(j));
        if (!xg2.T(O0) || O0.creator) {
            return;
        }
        dv6 dv6Var = this.W0;
        if (dv6Var.h(j) < 0) {
            if (xg2.p0(O0)) {
                z = false;
            }
            boolean z2 = z;
            dv6Var.k(j, Boolean.TRUE);
            nxc nxcVar = new nxc();
            nxcVar.channel = j1(j);
            nxcVar.participant = n1(getUserConfig().e());
            getConnectionsManager().sendRequest(nxcVar, new xk7((byte) 0, j, this, O0, z2));
        }
    }

    public final qc E0() {
        qc qcVar = this.q4;
        if (qcVar != null) {
            return qcVar;
        }
        qc qcVar2 = new qc(this.currentAccount);
        this.q4 = qcVar2;
        return qcVar2;
    }

    public final String E1(long j, boolean z) {
        if (j >= 0) {
            TLRPC.User b2 = b2(Long.valueOf(j));
            return z ? an.G2(an.E2(nee.k(b2, true))) : an.G2(an.E2(nee.r(b2)));
        }
        TLRPC.Chat O0 = O0(Long.valueOf(-j));
        return an.G2(an.E2(O0 == null ? "" : O0.title));
    }

    public final boolean E2(TLRPC.Dialog dialog, long j) {
        long j2;
        HashMap hashMap = this.v4;
        if (hashMap.isEmpty()) {
            return false;
        }
        if (hashMap.containsKey(Long.valueOf(dialog.id)) || hashMap.containsKey(Long.valueOf(j))) {
            return true;
        }
        if (!(dialog instanceof TLRPC.TL_dialogCommunity)) {
            return false;
        }
        for (Long l : hashMap.keySet()) {
            if (l.longValue() > 0) {
                TLRPC.User b2 = b2(l);
                if (b2 != null) {
                    j2 = b2.linked_community_id;
                }
                j2 = 0;
            } else {
                TLRPC.Chat O0 = O0(Long.valueOf(-l.longValue()));
                if (O0 != null) {
                    j2 = O0.linked_community_id;
                }
                j2 = 0;
            }
            if (j2 != 0 && (-j2) == dialog.id) {
                return true;
            }
        }
        return false;
    }

    public final void E3(hh7 hh7Var) {
        if (hh7Var.r1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (hh7Var.k.mentioned) {
            ms7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new cr7(messagesStorage, hh7Var.i1(), -hh7Var.k.peer_id.channel_id, hh7.E0(hh7Var.k), (byte) 0));
        }
        arrayList.add(Integer.valueOf(hh7Var.i1()));
        long E0 = hh7.E0(hh7Var.k);
        byte b = 0;
        getMessagesStorage().W0(0, 0, E0, arrayList);
        byte b2 = 1;
        getNotificationCenter().k(q28.E0, Long.valueOf(E0), arrayList);
        int i1 = hh7Var.i1();
        TLRPC.Message message = hh7Var.k;
        if (i1 < 0) {
            C3(hh7.E0(message), TLObject.FLAG_31, hh7Var.k.random_id);
            return;
        }
        if (message.peer_id.channel_id == 0) {
            a8d a8dVar = new a8d();
            a8dVar.id.add(Integer.valueOf(hh7Var.i1()));
            getConnectionsManager().sendRequest(a8dVar, new ak7(this, b2));
        } else {
            uxc uxcVar = new uxc();
            uxcVar.channel = j1(hh7Var.k.peer_id.channel_id);
            uxcVar.id.add(Integer.valueOf(hh7Var.i1()));
            getConnectionsManager().sendRequest(uxcVar, new bj2(b));
        }
    }

    public final void E4(int i, long j, ArrayList arrayList) {
        NativeByteBuffer nativeByteBuffer;
        int objectSize;
        f8d f8dVar = new f8d();
        f8dVar.order = new ArrayList<>();
        f8dVar.folder_id = i;
        byte b = 1;
        f8dVar.force = true;
        if (j == 0) {
            ArrayList Y0 = Y0(i);
            if (Y0.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int size = Y0.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) Y0.get(i3);
                if (!(dialog instanceof TLRPC.TL_dialogFolder)) {
                    boolean z = dialog.pinned;
                    long j2 = dialog.id;
                    if (!z) {
                        if (j2 != this.x2) {
                            break;
                        }
                    } else {
                        arrayList2.add(Long.valueOf(j2));
                        arrayList3.add(Integer.valueOf(dialog.pinnedNum));
                        if (!cm3.B(dialog.id)) {
                            TLRPC.InputPeer n1 = n1(dialog.id);
                            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-dialog.id));
                            if (xg2.Y(O0)) {
                                c3c c3cVar = new c3c();
                                c3cVar.community = getMessagesController().j1(O0.id);
                                f8dVar.order.add(c3cVar);
                                objectSize = c3cVar.getObjectSize();
                            } else {
                                b3c b3cVar = new b3c();
                                b3cVar.peer = n1;
                                f8dVar.order.add(b3cVar);
                                objectSize = b3cVar.getObjectSize();
                            }
                            i2 += objectSize;
                        }
                    }
                }
            }
            ms7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new tq7(messagesStorage, arrayList2, arrayList3, b));
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(i2 + 12);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(16);
                nativeByteBuffer.writeInt32(i);
                nativeByteBuffer.writeInt32(f8dVar.order.size());
                int size2 = f8dVar.order.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    f8dVar.order.get(i4).serializeToStream(nativeByteBuffer);
                }
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                lk4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j = getMessagesStorage().B(nativeByteBuffer);
                getConnectionsManager().sendRequest(f8dVar, new pk7(this, j, (byte) 6));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        } else {
            f8dVar.order = arrayList;
        }
        getConnectionsManager().sendRequest(f8dVar, new pk7(this, j, (byte) 6));
    }

    public final void E5(long j, TLRPC.EmojiStatus emojiStatus) {
        int g = cm3.g(emojiStatus);
        ConcurrentHashMap concurrentHashMap = this.l4;
        if (g != 0) {
            concurrentHashMap.put(Long.valueOf(j), Integer.valueOf(g));
        } else if (!concurrentHashMap.containsKey(Long.valueOf(j))) {
            return;
        } else {
            concurrentHashMap.remove(Long.valueOf(j));
        }
        D5();
    }

    public final void F(int i, boolean z) {
        if (i >= 0) {
            SparseArray sparseArray = this.i0;
            yo7 yo7Var = (yo7) sparseArray.get(i);
            if (yo7Var != null) {
                if (yo7Var.a) {
                    return;
                }
                if (System.currentTimeMillis() - yo7Var.b <= this.r4.I1.f() * 1000 && !z) {
                    return;
                }
            }
            if (yo7Var == null) {
                yo7Var = new yo7();
                yo7Var.a = true;
                sparseArray.put(i, yo7Var);
            }
            yo7Var.a = false;
            yyc yycVar = new yyc();
            t2c t2cVar = new t2c();
            yycVar.chatlist = t2cVar;
            t2cVar.filter_id = i;
            getConnectionsManager().sendRequest(yycVar, new io7((Object) this, i, (Object) yo7Var, (byte) 10));
        }
    }

    public final int F0() {
        int i = 0;
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.w;
            if (i >= sparseArray.size()) {
                return i2;
            }
            List list = (List) sparseArray.get(sparseArray.keyAt(i));
            if (list != null) {
                i2 = list.size() + i2;
            }
            i++;
        }
    }

    public final TLRPC.PeerSettings F1(long j) {
        TLRPC.PeerSettings peerSettings;
        TLRPC.UserFull c2 = c2(j);
        return (c2 == null || (peerSettings = c2.settings) == null) ? (TLRPC.PeerSettings) this.l1.f(j) : peerSettings;
    }

    public final boolean F2(long j) {
        TLRPC.Chat O0 = O0(Long.valueOf(-j));
        return O0 != null && O0.monoforum;
    }

    public final void F3(long j, long j2) {
        long j3;
        ArrayList m;
        h1e h1eVar = this.m4;
        byte b = 0;
        if (j2 == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j);
            if (dialog != null) {
                dialog.unread_poll_votes_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = h1eVar.m((j3 = -j))) != null) {
                for (int i = 0; i < m.size(); i++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_poll_votes_count = 0;
                    }
                }
                h1eVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic g = h1eVar.g(j4, j2);
            if (g != null && g.unread_poll_votes_count > 0) {
                g.unread_poll_votes_count = 0;
                h1eVar.z(j4, true);
            }
        }
        getMessagesStorage().o2(0, j, j2, false);
        b8d b8dVar = new b8d();
        b8dVar.peer = n1(j);
        if (j2 != 0 && !F2(j)) {
            b8dVar.top_msg_id = (int) j2;
            b8dVar.flags |= 1;
        }
        getConnectionsManager().sendRequest(b8dVar, new bj2(b));
        q28.f(this.currentAccount).k(2, Integer.valueOf(TLObject.FLAG_20));
    }

    public final void F4(int i, long j, boolean z) {
        mfb mfbVar = new mfb(j, i);
        HashSet hashSet = this.m5;
        if (hashSet.contains(mfbVar)) {
            return;
        }
        hashSet.add(mfbVar);
        this.n5.add(new Pair(mfbVar, new AtomicBoolean(z)));
        dl7 dl7Var = this.o5;
        an.r(dl7Var);
        an.h3(dl7Var);
    }

    public final void F5(cp7 cp7Var) {
        cp7 cp7Var2;
        TLRPC.EncryptedChat c1;
        TLRPC.Chat O0;
        ArrayList arrayList = this.y;
        if (cp7Var != null) {
            ArrayList arrayList2 = cp7Var.k;
            ArrayList arrayList3 = cp7Var.l;
            arrayList2.clear();
            arrayList3.clear();
            this.x4 = cp7Var;
            try {
                Collections.sort(arrayList, this.y4);
            } catch (Exception e) {
                lk4.g(e, true);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
                boolean z = dialog instanceof TLRPC.TL_dialogCommunity;
                if ((dialog instanceof TLRPC.TL_dialog) || z) {
                    long j = dialog.id;
                    if (!z || (O0 = O0(Long.valueOf(-j))) == null || O0.collapsed_in_dialogs) {
                        if (cm3.B(j) && (c1 = c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = c1.user_id;
                        }
                        long j2 = j;
                        cp7Var2 = cp7Var;
                        if (cp7Var2.b(getAccountInstance(), j2, dialog, false)) {
                            if (x(dialog)) {
                                arrayList3.add(dialog);
                            }
                            arrayList2.add(dialog);
                        }
                        i++;
                        cp7Var = cp7Var2;
                    }
                }
                cp7Var2 = cp7Var;
                i++;
                cp7Var = cp7Var2;
            }
            I3(cp7Var, arrayList2);
            try {
                Collections.sort(arrayList, this.z4);
            } catch (Exception unused) {
            }
        }
    }

    public final boolean G(boolean z) {
        int i;
        int currentTime = getConnectionsManager().getCurrentTime();
        byte b = 0;
        if ((this.T1 == null && this.U1 == null) || (!z && ((i = this.S1) == 0 || i > currentTime))) {
            return false;
        }
        this.S1 = 0;
        if (this.V1 != null && !z) {
            Utilities.d.a(this.V1);
        }
        this.V1 = null;
        dv6 dv6Var = this.T1;
        dv6 clone = dv6Var != null ? dv6Var.clone() : null;
        dv6 dv6Var2 = this.U1;
        an.h3(new qo7(this, clone, dv6Var2 != null ? dv6Var2.clone() : null, b));
        return true;
    }

    public final TLRPC.messages_AvailableEffects G0() {
        if (!this.e5) {
            this.e5 = true;
            this.g5.c(this.currentAccount, 0, new no7(this, (byte) 0));
        }
        return this.f5;
    }

    public final CharSequence G1(long j, long j2, boolean z) {
        dv6 dv6Var;
        TLRPC.User b2;
        TLRPC.UserStatus userStatus;
        if ((!z || !cm3.D(j) || (b2 = b2(Long.valueOf(j))) == null || (userStatus = b2.status) == null || userStatus.expires >= 0) && (dv6Var = (dv6) this.c0.f(j)) != null) {
            return (CharSequence) dv6Var.f(j2);
        }
        return null;
    }

    public final boolean G2(long j) {
        TLRPC.Chat O0 = O0(Long.valueOf(-j));
        return xg2.p0(O0) && xg2.A(this.currentAccount, O0, 24);
    }

    public final void G3(long j, long j2) {
        long j3;
        ArrayList m;
        h1e h1eVar = this.m4;
        byte b = 0;
        if (j2 == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j);
            if (dialog != null) {
                dialog.unread_reactions_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = h1eVar.m((j3 = -j))) != null) {
                for (int i = 0; i < m.size(); i++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_reactions_count = 0;
                    }
                }
                h1eVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic g = h1eVar.g(j4, j2);
            if (g != null && g.unread_reactions_count > 0) {
                g.unread_reactions_count = 0;
                h1eVar.z(j4, true);
            }
        }
        getMessagesStorage().p2(0, j, j2, false);
        c8d c8dVar = new c8d();
        c8dVar.peer = n1(j);
        if (j2 != 0) {
            if (F2(j)) {
                c8dVar.saved_peer_id = n1(j2);
                c8dVar.flags |= 2;
            } else {
                c8dVar.top_msg_id = (int) j2;
                c8dVar.flags |= 1;
            }
        }
        getConnectionsManager().sendRequest(c8dVar, new bj2(b));
        q28.f(this.currentAccount).k(2, Integer.valueOf(TLObject.FLAG_20));
    }

    public final void G4(long j, TLRPC.User user, TLRPC.Chat chat, TLRPC.EncryptedChat encryptedChat, boolean z) {
        if (user == null && chat == null && encryptedChat == null) {
            return;
        }
        SharedPreferences.Editor edit = this.c4.edit();
        edit.putInt("dialog_bar_vis3" + j, 3);
        edit.commit();
        byte b = 0;
        if (cm3.B(j)) {
            if (encryptedChat == null || encryptedChat.access_hash == 0) {
                return;
            }
            l8d l8dVar = new l8d();
            e3c e3cVar = new e3c();
            l8dVar.peer = e3cVar;
            e3cVar.chat_id = encryptedChat.id;
            e3cVar.access_hash = encryptedChat.access_hash;
            getConnectionsManager().sendRequest(l8dVar, new bj2(b), 2);
            return;
        }
        if (!z) {
            s8d s8dVar = new s8d();
            if (chat != null) {
                s8dVar.peer = n1(-chat.id);
            } else if (user != null) {
                s8dVar.peer = n1(user.id);
            }
            getConnectionsManager().sendRequest(s8dVar, new bj2(b), 2);
            return;
        }
        bsc bscVar = new bsc();
        if (chat != null) {
            bscVar.peer = n1(-chat.id);
        } else if (user != null) {
            bscVar.peer = n1(user.id);
        }
        bscVar.message = "";
        bscVar.reason = e6c.b;
        getConnectionsManager().sendRequest(bscVar, new bj2(b), 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x00a1, code lost:
    
        if (r15.i1() >= r6.i1()) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0097, code lost:
    
        if (r6.i1() < 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ab, code lost:
    
        if (r11.date > r6.k.date) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:240:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean G5(int i, long j, ArrayList arrayList) {
        long j2;
        hh7 hh7Var;
        boolean z;
        wp7 wp7Var;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        TLRPC.Chat O0;
        ph9 ph9Var;
        TLRPC.Message message;
        hh7 hh7Var2;
        TLRPC.ChatFull P0;
        TLRPC.InputGroupCall inputGroupCall;
        TLRPC.Message message2;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        boolean z6 = i == 1;
        Object[] objArr = i == 5;
        Object[] objArr2 = i == 9;
        boolean B = cm3.B(j);
        if (z6 || objArr == true || objArr2 == true) {
            j2 = 0;
            hh7Var = null;
            z = false;
        } else {
            if (!cz6.x("dialog_bar_replied", j, this.c4, false)) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    }
                    hh7 hh7Var3 = (hh7) arrayList.get(i3);
                    if (hh7Var3 != null && !hh7Var3.r1 && (message2 = hh7Var3.k) != null && message2.out && !(message2 instanceof TLRPC.TL_messageService) && message2.peer_id != null && hh7.E0(message2) == j) {
                        z3(j);
                        break;
                    }
                    i3++;
                }
            }
            boolean z7 = false;
            z = false;
            long j3 = 0;
            hh7 hh7Var4 = null;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                hh7 hh7Var5 = (hh7) arrayList.get(i4);
                if (hh7Var4 != null) {
                    if (!B) {
                        if (hh7Var5.i1() <= hh7Var4.i1()) {
                            if (hh7Var5.i1() < 0) {
                            }
                            message = hh7Var5.k;
                        }
                    }
                }
                message = hh7Var5.k;
                long j4 = message.peer_id.channel_id;
                if (j4 != 0) {
                    j3 = j4;
                }
                hh7Var4 = hh7Var5;
                if ((message.action instanceof TLRPC.TL_messageActionGroupCall) && (P0 = P0(message.peer_id.channel_id)) != null && ((inputGroupCall = P0.call) == null || inputGroupCall.id != hh7Var5.k.action.call.id)) {
                    j3(0, hh7Var5.k.peer_id.channel_id, true);
                }
                if (!z7 && !hh7Var5.Z3()) {
                    z7 = true;
                }
                if (hh7Var5.Z3() && !hh7Var5.z4() && !hh7.x3(hh7Var5.k)) {
                    if (hh7Var5.X3()) {
                        if (hh7.h3(hh7Var5.k.media.document) ? getMessagesController().r4.a1.f : true) {
                            c57 mediaDataController = getMediaDataController();
                            TLRPC.Message message3 = hh7Var5.k;
                            mediaDataController.c(message3.media.document, message3.date, hh7Var5.Y1);
                        }
                    } else if (!hh7Var5.Q2() && (hh7Var5.E4() || hh7Var5.T2())) {
                        c57 mediaDataController2 = getMediaDataController();
                        TLRPC.Message message4 = hh7Var5.k;
                        hh7Var2 = hh7Var5;
                        mediaDataController2.d(0, hh7Var2, message4.media.document, message4.date, false);
                        if (hh7Var2.Z3() && hh7Var2.B4()) {
                            z = true;
                        }
                    }
                }
                hh7Var2 = hh7Var5;
                if (hh7Var2.Z3()) {
                    z = true;
                }
            }
            hh7Var = hh7Var4;
            j2 = j3;
        }
        getMediaDataController().a1(arrayList, j, i, 0L, null, 0, null);
        final long j5 = j;
        if (i == 5) {
            qh9 f = qh9.f(this.currentAccount);
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                hh7 hh7Var6 = (hh7) obj;
                if (hh7Var6.z4() && f.c(hh7.M1(hh7Var6.k)) == null && hh7.N1(hh7Var6.k) != null && f.d(hh7.N1(hh7Var6.k)) == null) {
                    String N1 = hh7.N1(hh7Var6.k);
                    ArrayList arrayList2 = f.c;
                    int size2 = arrayList2.size();
                    int i6 = size;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size2) {
                            ph9Var = null;
                            break;
                        }
                        Object obj2 = arrayList2.get(i7);
                        int i8 = i7 + 1;
                        ph9Var = (ph9) obj2;
                        if (TextUtils.equals(N1, ph9Var.b)) {
                            break;
                        }
                        i7 = i8;
                    }
                    if (ph9Var == null) {
                        ph9Var = new ph9();
                        ph9Var.g = true;
                        ph9Var.b = hh7.N1(hh7Var6.k);
                        ph9Var.a = -1;
                        ph9Var.e = hh7Var6;
                        ph9Var.d = hh7Var6.i1();
                        f.c.add(ph9Var);
                    }
                    ph9Var.h.add(Integer.valueOf(hh7Var6.i1()));
                    an.h3(new e89(f, (byte) 12));
                    size = i6;
                }
            }
        }
        if (i == 0) {
            int size3 = arrayList.size();
            ArrayList arrayList3 = null;
            int i9 = 0;
            while (i9 < size3) {
                Object obj3 = arrayList.get(i9);
                i9++;
                hh7 hh7Var7 = (hh7) obj3;
                if (hh7Var7.i1() > 0 && (hh7Var7.k.action instanceof TLRPC.TL_messageActionGramTransfer)) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(hh7Var7);
                }
            }
            if (arrayList3 != null) {
                getNotificationCenter().k(q28.o0, Long.valueOf(j5), arrayList3);
            }
        }
        getNotificationCenter().k(1, Long.valueOf(j5), arrayList, Boolean.valueOf(z6), Integer.valueOf(i));
        if (hh7Var != null && !z6) {
            TLRPC.TL_dialog tL_dialog = (TLRPC.TL_dialog) this.W.f(j5);
            if (!(hh7Var.k.action instanceof TLRPC.TL_messageActionChatMigrateTo)) {
                if (tL_dialog == null) {
                    TLRPC.Chat O02 = O0(Long.valueOf(j2));
                    if ((j2 == 0 || O02 != null) && (O02 == null || (!xg2.r0(O02) && !O02.min))) {
                        if (z31.a) {
                            StringBuilder o = g09.o(j5, "not found dialog with id ", " dictCount = ");
                            o.append(this.W.m());
                            o.append(" allCount = ");
                            o.append(this.y.size());
                            lk4.b(o.toString());
                        }
                        final TLRPC.TL_dialog tL_dialog2 = new TLRPC.TL_dialog();
                        tL_dialog2.id = j5;
                        final int i1 = hh7Var.i1();
                        tL_dialog2.top_message = i1;
                        tL_dialog2.last_message_date = hh7Var.k.date;
                        tL_dialog2.flags = xg2.T(O02) ? 1 : 0;
                        if (this.g0.get(j5, 0) > 0) {
                            tL_dialog2.unread_count = this.g0.get(j5);
                            this.g0.delete(j5);
                            t2(j5, 0L, null);
                            if (m0()) {
                                z3 = true;
                                this.W.k(j5, tL_dialog2);
                                this.y.add(tL_dialog2);
                                ArrayList arrayList4 = new ArrayList();
                                for (i2 = 0; i2 < arrayList.size(); i2++) {
                                    hh7 hh7Var8 = (hh7) arrayList.get(i2);
                                    if (hh7Var8 != null && (hh7Var8.i1() == hh7Var.i1() || (hh7Var8.J2() && hh7Var.J2() && hh7Var8.h1() == hh7Var.h1()))) {
                                        arrayList4.add(hh7Var8);
                                        if (hh7Var8.k.peer_id.channel_id == 0) {
                                            this.a0.put(hh7Var8.i1(), hh7Var8);
                                            long j6 = hh7Var8.k.random_id;
                                            if (j6 != 0) {
                                                this.Y.k(j6, hh7Var8);
                                            }
                                        }
                                    }
                                }
                                this.X.k(j5, arrayList4);
                                this.o4.d(j5);
                                if (z3) {
                                    o5(null);
                                    getNotificationCenter().k(q28.r, new Object[0]);
                                }
                                ms7 messagesStorage = getMessagesStorage();
                                fs7 fs7Var = new fs7() { // from class: po7
                                    @Override // fs7
                                    public final void a(int i10) {
                                        wp7 wp7Var2 = wp7.this;
                                        if (i10 != -1) {
                                            if (i10 != 0) {
                                                tL_dialog2.folder_id = i10;
                                                wp7Var2.o5(null);
                                                wp7Var2.getNotificationCenter().k(q28.r, Boolean.TRUE);
                                                return;
                                            }
                                            return;
                                        }
                                        if (i1 > 0) {
                                            long j7 = j5;
                                            if (cm3.B(j7)) {
                                                return;
                                            }
                                            wp7Var2.s3(wp7Var2.n1(j7), 0L);
                                        }
                                    }
                                };
                                wp7Var = this;
                                j5 = j;
                                messagesStorage.a.b(new mr7(messagesStorage, j, fs7Var, (byte) 1));
                                z2 = true;
                            }
                        }
                        z3 = false;
                        this.W.k(j5, tL_dialog2);
                        this.y.add(tL_dialog2);
                        ArrayList arrayList42 = new ArrayList();
                        while (i2 < arrayList.size()) {
                        }
                        this.X.k(j5, arrayList42);
                        this.o4.d(j5);
                        if (z3) {
                        }
                        ms7 messagesStorage2 = getMessagesStorage();
                        fs7 fs7Var2 = new fs7() { // from class: po7
                            @Override // fs7
                            public final void a(int i10) {
                                wp7 wp7Var2 = wp7.this;
                                if (i10 != -1) {
                                    if (i10 != 0) {
                                        tL_dialog2.folder_id = i10;
                                        wp7Var2.o5(null);
                                        wp7Var2.getNotificationCenter().k(q28.r, Boolean.TRUE);
                                        return;
                                    }
                                    return;
                                }
                                if (i1 > 0) {
                                    long j7 = j5;
                                    if (cm3.B(j7)) {
                                        return;
                                    }
                                    wp7Var2.s3(wp7Var2.n1(j7), 0L);
                                }
                            }
                        };
                        wp7Var = this;
                        j5 = j;
                        messagesStorage2.a.b(new mr7(messagesStorage2, j, fs7Var2, (byte) 1));
                        z2 = true;
                    }
                } else {
                    wp7Var = this;
                    if ((tL_dialog.top_message <= 0 || hh7Var.i1() <= 0 || hh7Var.i1() <= tL_dialog.top_message) && ((tL_dialog.top_message >= 0 || hh7Var.i1() >= 0 || hh7Var.i1() >= tL_dialog.top_message) && wp7Var.X.h(j5) >= 0 && tL_dialog.top_message >= 0 && tL_dialog.last_message_date > hh7Var.k.date)) {
                        z2 = false;
                    } else {
                        hh7 hh7Var9 = (hh7) wp7Var.a0.get(tL_dialog.top_message);
                        if (hh7Var9 != null && hh7Var9.k.peer_id.channel_id == 0) {
                            wp7Var.a0.remove(tL_dialog.top_message);
                        }
                        if (hh7Var9 != null) {
                            long j7 = hh7Var9.k.random_id;
                            if (j7 != 0) {
                                wp7Var.Y.l(j7);
                            }
                        }
                        tL_dialog.top_message = hh7Var.i1();
                        tL_dialog.last_message_date = hh7Var.k.date;
                        ArrayList arrayList5 = new ArrayList(1);
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            hh7 hh7Var10 = (hh7) arrayList.get(i10);
                            if (hh7Var10 != null && (hh7Var10.i1() == hh7Var.i1() || (hh7Var10.J2() && hh7Var.J2() && hh7Var10.h1() == hh7Var.h1()))) {
                                arrayList5.add(hh7Var10);
                            }
                        }
                        wp7Var.X.k(j5, arrayList5);
                        wp7Var.o4.d(j5);
                        if (hh7Var.k.peer_id.channel_id == 0) {
                            wp7Var.a0.put(hh7Var.i1(), hh7Var);
                            long j8 = hh7Var.k.random_id;
                            if (j8 != 0) {
                                wp7Var.Y.k(j8, hh7Var);
                            }
                        }
                        z2 = true;
                    }
                }
                if (z2) {
                    wp7Var.o5(null);
                }
                if (z) {
                    wp7Var.getMediaDataController().y0(j5);
                }
                return z2;
            }
            if (tL_dialog != null) {
                this.y.remove(tL_dialog);
                this.I.remove(tL_dialog);
                this.J.remove(tL_dialog);
                this.L.remove(tL_dialog);
                this.K.remove(tL_dialog);
                this.M.remove(tL_dialog);
                this.P.remove(tL_dialog);
                int i11 = 0;
                while (true) {
                    cp7[] cp7VarArr = this.Q;
                    if (i11 >= cp7VarArr.length) {
                        break;
                    }
                    cp7 cp7Var = cp7VarArr[i11];
                    if (cp7Var != null) {
                        cp7Var.k.remove(tL_dialog);
                        this.Q[i11].l.remove(tL_dialog);
                    }
                    i11++;
                }
                this.w4.remove(tL_dialog);
                this.N.remove(tL_dialog);
                this.O.remove(tL_dialog);
                this.H.remove(tL_dialog);
                this.W.l(tL_dialog.id);
                this.U.remove(Long.valueOf(tL_dialog.id));
                this.V.remove(Long.valueOf(tL_dialog.id));
                int i12 = this.X1.get(tL_dialog.folder_id, 0);
                if (i12 > 0) {
                    this.X1.put(tL_dialog.folder_id, i12 - 1);
                }
                this.X.l(tL_dialog.id);
                ArrayList arrayList6 = (ArrayList) this.w.get(tL_dialog.folder_id);
                if (arrayList6 != null) {
                    arrayList6.remove(tL_dialog);
                }
                y4(tL_dialog);
                hh7 hh7Var11 = (hh7) this.a0.get(tL_dialog.top_message);
                if (hh7Var11 != null && hh7Var11.k.peer_id.channel_id == 0) {
                    this.a0.remove(tL_dialog.top_message);
                }
                if (hh7Var11 != null) {
                    long j9 = hh7Var11.k.random_id;
                    if (j9 != 0) {
                        this.Y.l(j9);
                    }
                }
                z4 = false;
                tL_dialog.top_message = 0;
                getNotificationsController().N(tL_dialog.id);
                getNotificationCenter().k(q28.R0, new Object[0]);
            } else {
                z4 = false;
            }
            if (!cm3.y(j5)) {
                return z4;
            }
            vg2 i13 = i1(-j5, z4, null);
            if (i13 != null && (O0 = O0(Long.valueOf(hh7Var.k.action.channel_id))) != null) {
                i13.c = O0.id;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null && sharedInstance.getAccount() == i13.C.a && sharedInstance.getChat() != null && sharedInstance.getChat().id == (-i13.c)) {
                    sharedInstance.migrateToChat(O0);
                    return false;
                }
            }
        }
        return false;
    }

    public final void H(int i) {
        if (i == 0) {
            return;
        }
        ms7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new dq7(messagesStorage, i, (byte) 0));
    }

    public final void H0(boolean z) {
        if (!getUserConfig().o() || this.B0) {
            return;
        }
        this.B0 = true;
        uzc uzcVar = new uzc();
        uzcVar.offset = z ? 0 : this.C0.size();
        uzcVar.limit = z ? 20 : 100;
        getConnectionsManager().sendRequest(uzcVar, new vl1((Object) this, z, (Object) uzcVar, (byte) 8));
    }

    public final Integer H1(long j, long j2) {
        dv6 dv6Var = (dv6) this.d0.f(j);
        if (dv6Var == null) {
            return null;
        }
        return (Integer) dv6Var.f(j2);
    }

    public final boolean H2(long j) {
        TLRPC.Chat O0 = j < 0 ? O0(Long.valueOf(-j)) : null;
        return xg2.V(O0) && O0.in_news;
    }

    public final boolean H3(TLRPC.Chat chat, TLRPC.User user, TLRPC.TL_chatAdminRights tL_chatAdminRights) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        TLRPC.ChannelParticipant channelParticipant;
        if (tL_chatAdminRights == null) {
            return true;
        }
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = null;
        if (chat != null && user != null) {
            if (nee.D(user)) {
                tL_chatAdminRights2 = chat.admin_rights;
            } else {
                TLRPC.ChatFull P0 = P0(chat.id);
                if (P0 != null && (chatParticipants = P0.participants) != null && (arrayList = chatParticipants.participants) != null) {
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        }
                        TLRPC.ChatParticipant chatParticipant = arrayList.get(i);
                        if (chatParticipant == null || chatParticipant.user_id != user.id) {
                            i++;
                        } else if ((chatParticipant instanceof TLRPC.TL_chatChannelParticipant) && (channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant) != null) {
                            tL_chatAdminRights2 = channelParticipant.admin_rights;
                        }
                    }
                }
            }
        }
        if ((!tL_chatAdminRights.change_info || (tL_chatAdminRights2 != null && tL_chatAdminRights2.change_info)) && ((!tL_chatAdminRights.post_messages || (tL_chatAdminRights2 != null && tL_chatAdminRights2.post_messages)) && ((!tL_chatAdminRights.edit_messages || (tL_chatAdminRights2 != null && tL_chatAdminRights2.edit_messages)) && ((!tL_chatAdminRights.delete_messages || (tL_chatAdminRights2 != null && tL_chatAdminRights2.delete_messages)) && ((!tL_chatAdminRights.ban_users || (tL_chatAdminRights2 != null && tL_chatAdminRights2.ban_users)) && ((!tL_chatAdminRights.invite_users || (tL_chatAdminRights2 != null && tL_chatAdminRights2.invite_users)) && ((!tL_chatAdminRights.pin_messages || (tL_chatAdminRights2 != null && tL_chatAdminRights2.pin_messages)) && ((!tL_chatAdminRights.add_admins || (tL_chatAdminRights2 != null && tL_chatAdminRights2.add_admins)) && ((!tL_chatAdminRights.anonymous || (tL_chatAdminRights2 != null && tL_chatAdminRights2.anonymous)) && ((!tL_chatAdminRights.manage_call || (tL_chatAdminRights2 != null && tL_chatAdminRights2.manage_call)) && ((!tL_chatAdminRights.other || (tL_chatAdminRights2 != null && tL_chatAdminRights2.other)) && (!tL_chatAdminRights.manage_linked_peers || (tL_chatAdminRights2 != null && tL_chatAdminRights2.manage_linked_peers))))))))))))) {
            if (!tL_chatAdminRights.manage_topics) {
                return true;
            }
            if (tL_chatAdminRights2 != null && tL_chatAdminRights2.manage_topics) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H4(boolean z, final int i, final int i2, final int i3, final int i4) {
        TLRPC.messages_Dialogs messages_dialogs;
        TLRPC.messages_Dialogs messages_dialogs2;
        ConcurrentHashMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2;
        int i5;
        dv6 dv6Var;
        TLRPC.User user;
        wp7 wp7Var;
        Integer num;
        TLRPC.Chat chat;
        ArrayList arrayList;
        TLRPC.Message message;
        int i6;
        TLRPC.Chat chat2;
        ArrayList arrayList2;
        final wp7 wp7Var2 = this;
        Integer num2 = 0;
        if (z) {
            if (wp7Var2.j2) {
                return;
            }
            wp7Var2.getUserConfig().x(1, false);
            wp7Var2.j2 = true;
            final byte b = 0;
            wp7Var2.getConnectionsManager().sendRequest(new c6d(), new RequestDelegate(wp7Var2) { // from class: rl7
                public final /* synthetic */ wp7 b;

                {
                    this.b = wp7Var2;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b) {
                        case 0:
                            if (tLObject != null) {
                                wp7 wp7Var3 = this.b;
                                wp7Var3.k2 = (TLRPC.TL_messages_peerDialogs) tLObject;
                                for (int i7 = 0; i7 < wp7Var3.k2.dialogs.size(); i7++) {
                                    wp7Var3.k2.dialogs.get(i7).pinned = true;
                                }
                                wp7Var3.H4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                        default:
                            if (tL_error == null) {
                                wp7 wp7Var4 = this.b;
                                wp7Var4.l2 = (TLRPC.messages_Dialogs) tLObject;
                                wp7Var4.H4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                    }
                }
            });
            q4d q4dVar = new q4d();
            q4dVar.limit = 100;
            q4dVar.exclude_pinned = true;
            q4dVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
            final byte b2 = 1;
            getConnectionsManager().sendRequest(q4dVar, new RequestDelegate(this) { // from class: rl7
                public final /* synthetic */ wp7 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b2) {
                        case 0:
                            if (tLObject != null) {
                                wp7 wp7Var3 = this.b;
                                wp7Var3.k2 = (TLRPC.TL_messages_peerDialogs) tLObject;
                                for (int i7 = 0; i7 < wp7Var3.k2.dialogs.size(); i7++) {
                                    wp7Var3.k2.dialogs.get(i7).pinned = true;
                                }
                                wp7Var3.H4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                        default:
                            if (tL_error == null) {
                                wp7 wp7Var4 = this.b;
                                wp7Var4.l2 = (TLRPC.messages_Dialogs) tLObject;
                                wp7Var4.H4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (wp7Var2.k2 == null || (messages_dialogs = wp7Var2.l2) == null) {
            return;
        }
        int size = messages_dialogs.messages.size();
        final int size2 = wp7Var2.l2.dialogs.size();
        wp7Var2.v0(wp7Var2.k2);
        wp7Var2.l2.dialogs.addAll(wp7Var2.k2.dialogs);
        wp7Var2.l2.messages.addAll(wp7Var2.k2.messages);
        wp7Var2.l2.users.addAll(wp7Var2.k2.users);
        wp7Var2.l2.chats.addAll(wp7Var2.k2.chats);
        dv6 dv6Var2 = new dv6();
        final dv6 dv6Var3 = new dv6();
        dv6 dv6Var4 = new dv6();
        dv6 dv6Var5 = new dv6();
        for (int i7 = 0; i7 < wp7Var2.l2.users.size(); i7++) {
            TLRPC.User user2 = wp7Var2.l2.users.get(i7);
            dv6Var4.k(user2.id, user2);
        }
        for (int i8 = 0; i8 < wp7Var2.l2.chats.size(); i8++) {
            TLRPC.Chat chat3 = wp7Var2.l2.chats.get(i8);
            dv6Var5.k(chat3.id, chat3);
        }
        int i9 = 0;
        TLRPC.Message message2 = null;
        while (i9 < wp7Var2.l2.messages.size()) {
            TLRPC.Message message3 = wp7Var2.l2.messages.get(i9);
            if (i9 < size && (message2 == null || message3.date < message2.date)) {
                message2 = message3;
            }
            TLRPC.Peer peer = message3.peer_id;
            int i10 = i9;
            long j = peer.channel_id;
            if (j != 0) {
                TLRPC.Chat chat4 = (TLRPC.Chat) dv6Var5.f(j);
                if (chat4 != null && chat4.left) {
                }
                hh7 hh7Var = new hh7(wp7Var2.currentAccount, message3, dv6Var4, dv6Var5, false, true);
                long E0 = hh7.E0(hh7Var.k);
                arrayList2 = (ArrayList) dv6Var3.f(E0);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(1);
                }
                arrayList2.add(hh7Var);
                dv6Var3.k(E0, arrayList2);
            } else {
                long j2 = peer.chat_id;
                if (j2 != 0 && (chat2 = (TLRPC.Chat) dv6Var5.f(j2)) != null && chat2.migrated_to != null) {
                }
                hh7 hh7Var2 = new hh7(wp7Var2.currentAccount, message3, dv6Var4, dv6Var5, false, true);
                long E02 = hh7.E0(hh7Var2.k);
                arrayList2 = (ArrayList) dv6Var3.f(E02);
                if (arrayList2 == null) {
                }
                arrayList2.add(hh7Var2);
                dv6Var3.k(E02, arrayList2);
            }
            i9 = i10 + 1;
        }
        int i11 = 0;
        while (true) {
            int size3 = wp7Var2.l2.dialogs.size();
            messages_dialogs2 = wp7Var2.l2;
            concurrentHashMap = wp7Var2.V;
            concurrentHashMap2 = wp7Var2.U;
            if (i11 >= size3) {
                break;
            }
            TLRPC.Dialog dialog = messages_dialogs2.dialogs.get(i11);
            cm3.w(dialog);
            long j3 = dialog.id;
            if (j3 != 0) {
                if (dialog.last_message_date == 0 && (arrayList = (ArrayList) dv6Var3.f(j3)) != null) {
                    int i12 = TLObject.FLAG_31;
                    for (int i13 = 0; i13 < arrayList.size(); i13++) {
                        hh7 hh7Var3 = (hh7) arrayList.get(i13);
                        if (hh7Var3 != null && (message = hh7Var3.k) != null && (i6 = message.date) > i12) {
                            i12 = i6;
                        }
                    }
                    if (i12 > Integer.MIN_VALUE) {
                        dialog.last_message_date = i12;
                    }
                }
                boolean x = cm3.x(dialog);
                long j4 = dialog.id;
                if (x) {
                    TLRPC.Chat chat5 = (TLRPC.Chat) dv6Var5.f(-j4);
                    if (chat5 == null || !chat5.left) {
                        wp7Var = this;
                        num = num2;
                        wp7Var.U0.put(-dialog.id, dialog.pts);
                    }
                } else {
                    wp7Var = this;
                    num = num2;
                    if (cm3.y(j4) && (chat = (TLRPC.Chat) dv6Var5.f(-dialog.id)) != null && chat.migrated_to != null) {
                        i11++;
                        wp7Var2 = wp7Var;
                        num2 = num;
                    }
                }
                dv6Var2.k(dialog.id, dialog);
                Integer num3 = (Integer) concurrentHashMap2.get(Long.valueOf(dialog.id));
                if (num3 == null) {
                    num3 = num;
                }
                concurrentHashMap2.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(num3.intValue(), dialog.read_inbox_max_id)));
                Integer num4 = (Integer) concurrentHashMap.get(Long.valueOf(dialog.id));
                if (num4 == null) {
                    num4 = num;
                }
                concurrentHashMap.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(num4.intValue(), dialog.read_outbox_max_id)));
                i11++;
                wp7Var2 = wp7Var;
                num2 = num;
            }
            wp7Var = this;
            num = num2;
            i11++;
            wp7Var2 = wp7Var;
            num2 = num;
        }
        lz5.T(messages_dialogs2.messages);
        int i14 = 0;
        while (i14 < wp7Var2.l2.messages.size()) {
            TLRPC.Message message4 = wp7Var2.l2.messages.get(i14);
            TLRPC.MessageAction messageAction = message4.action;
            if ((messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) && (user = (TLRPC.User) dv6Var4.f(messageAction.user_id)) != null && user.bot) {
                message4.reply_markup = new TLRPC.TL_replyKeyboardHide();
                message4.flags |= 64;
            }
            TLRPC.MessageAction messageAction2 = message4.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionChatMigrateTo) || (messageAction2 instanceof TLRPC.TL_messageActionChannelCreate)) {
                i5 = size;
                dv6Var = dv6Var2;
                message4.unread = false;
                message4.media_unread = false;
            } else {
                ConcurrentHashMap concurrentHashMap3 = message4.out ? concurrentHashMap : concurrentHashMap2;
                Integer num5 = (Integer) concurrentHashMap3.get(Long.valueOf(message4.dialog_id));
                if (num5 == null) {
                    i5 = size;
                    dv6Var = dv6Var2;
                    num5 = Integer.valueOf(wp7Var2.getMessagesStorage().V(message4.dialog_id, message4.out));
                    concurrentHashMap3.put(Long.valueOf(message4.dialog_id), num5);
                } else {
                    i5 = size;
                    dv6Var = dv6Var2;
                }
                message4.unread = num5.intValue() < message4.id;
            }
            i14++;
            size = i5;
            dv6Var2 = dv6Var;
        }
        final int i15 = size;
        final dv6 dv6Var6 = dv6Var2;
        final ms7 messagesStorage = wp7Var2.getMessagesStorage();
        final TLRPC.messages_Dialogs messages_dialogs3 = wp7Var2.l2;
        final TLRPC.Message message5 = message2;
        messagesStorage.a.b(new Runnable(messages_dialogs3, size2, i, i2, i3, i4, message5, i15, dv6Var6, dv6Var3) { // from class: mq7
            public final /* synthetic */ TLRPC.messages_Dialogs b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;
            public final /* synthetic */ int f;
            public final /* synthetic */ int h;
            public final /* synthetic */ TLRPC.Message n;
            public final /* synthetic */ dv6 r;
            public final /* synthetic */ dv6 s;

            {
                this.r = dv6Var6;
                this.s = dv6Var3;
            }

            /* JADX WARN: Removed duplicated region for block: B:123:0x03c6  */
            /* JADX WARN: Removed duplicated region for block: B:125:0x03cb  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                SQLiteCursor sQLiteCursor;
                boolean z2;
                SQLiteDatabase sQLiteDatabase;
                long j5;
                long j6;
                long j7;
                long j8;
                long j9;
                long j10;
                ArrayList arrayList3;
                ms7 ms7Var = ms7.this;
                final TLRPC.messages_Dialogs messages_dialogs4 = this.b;
                int i16 = this.c;
                int i17 = this.d;
                final int i18 = this.e;
                final int i19 = this.f;
                final int i20 = this.h;
                TLRPC.Message message6 = this.n;
                dv6 dv6Var7 = this.r;
                final dv6 dv6Var8 = this.s;
                try {
                    ArrayList arrayList4 = new ArrayList();
                    int size4 = messages_dialogs4.dialogs.size() - i16;
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    int i21 = i16;
                    while (i21 < messages_dialogs4.dialogs.size()) {
                        arrayList6.add(Long.valueOf(messages_dialogs4.dialogs.get(i21).id));
                        i21++;
                        dv6Var7 = dv6Var7;
                    }
                    final dv6 dv6Var9 = dv6Var7;
                    int i22 = 0;
                    SQLiteCursor queryFinalized = ms7Var.b.queryFinalized("SELECT did, pinned FROM dialogs WHERE 1", new Object[0]);
                    int i23 = 0;
                    while (queryFinalized.next()) {
                        try {
                            TLRPC.Message message7 = message6;
                            long longValue = queryFinalized.longValue(i22);
                            int i24 = i17;
                            int intValue = queryFinalized.intValue(1);
                            if (!cm3.B(longValue)) {
                                arrayList4.add(Long.valueOf(longValue));
                                if (intValue > 0) {
                                    i23 = Math.max(intValue, i23);
                                    longSparseIntArray.put(longValue, intValue);
                                    arrayList5.add(Long.valueOf(longValue));
                                }
                            }
                            message6 = message7;
                            i17 = i24;
                            i22 = 0;
                        } catch (Exception e) {
                            e = e;
                            sQLiteCursor = queryFinalized;
                            z2 = true;
                            try {
                                ms7Var.p(e, z2);
                                SQLiteDatabase sQLiteDatabase2 = ms7Var.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                sQLiteDatabase = ms7Var.b;
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.commitTransaction();
                                }
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLiteCursor = queryFinalized;
                            sQLiteDatabase = ms7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            throw th;
                        }
                    }
                    int i25 = i17;
                    TLRPC.Message message8 = message6;
                    Collections.sort(arrayList5, new xm4(longSparseIntArray, (byte) 2));
                    while (arrayList5.size() < size4) {
                        arrayList5.add(0, 0L);
                    }
                    queryFinalized.dispose();
                    String str = "(" + TextUtils.join(",", arrayList4) + ")";
                    ms7Var.b.beginTransaction();
                    ms7Var.b.executeFast("DELETE FROM chat_pinned_count WHERE uid IN " + str).stepThis().dispose();
                    ms7Var.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid IN " + str).stepThis().dispose();
                    ms7Var.b.executeFast("DELETE FROM dialogs WHERE did IN " + str).stepThis().dispose();
                    ms7Var.b.executeFast("DELETE FROM messages_v2 WHERE uid IN " + str).stepThis().dispose();
                    ms7Var.b.executeFast("DELETE FROM polls_v2 WHERE 1").stepThis().dispose();
                    ms7Var.b.executeFast("DELETE FROM widget_state WHERE uid IN " + str).stepThis().dispose();
                    ms7Var.b.executeFast("DELETE FROM widget_heights WHERE uid IN " + str).stepThis().dispose();
                    ms7Var.b.executeFast("DELETE FROM bot_keyboard WHERE uid IN " + str).stepThis().dispose();
                    ms7Var.b.executeFast("DELETE FROM bot_keyboard_topics WHERE uid IN " + str).stepThis().dispose();
                    ms7Var.b.executeFast("DELETE FROM media_v4 WHERE uid IN " + str).stepThis().dispose();
                    ms7Var.b.executeFast("DELETE FROM messages_holes WHERE uid IN " + str).stepThis().dispose();
                    ms7Var.b.executeFast("DELETE FROM media_holes_v2 WHERE uid IN " + str).stepThis().dispose();
                    ms7Var.b.commitTransaction();
                    int i26 = 0;
                    while (i26 < size4) {
                        TLRPC.Dialog dialog2 = messages_dialogs4.dialogs.get(i16 + i26);
                        if (!(dialog2 instanceof TLRPC.TL_dialog) || dialog2.pinned) {
                            int indexOf = arrayList5.indexOf(Long.valueOf(dialog2.id));
                            int indexOf2 = arrayList6.indexOf(Long.valueOf(dialog2.id));
                            if (indexOf == -1 || indexOf2 == -1) {
                                arrayList3 = arrayList6;
                            } else if (indexOf == indexOf2) {
                                arrayList3 = arrayList6;
                                int i27 = longSparseIntArray.get(dialog2.id, -1);
                                if (i27 != -1) {
                                    dialog2.pinnedNum = i27;
                                }
                            } else {
                                arrayList3 = arrayList6;
                                int i28 = longSparseIntArray.get(((Long) arrayList5.get(indexOf2)).longValue(), -1);
                                if (i28 != -1) {
                                    dialog2.pinnedNum = i28;
                                }
                            }
                            if (dialog2.pinnedNum == 0) {
                                dialog2.pinnedNum = (size4 - i26) + i23;
                            }
                        } else {
                            arrayList3 = arrayList6;
                        }
                        i26++;
                        arrayList6 = arrayList3;
                    }
                    ms7Var.j1(messages_dialogs4, 0);
                    ms7Var.G1(i25, i18, i19, i20);
                    int m = ms7Var.getUserConfig().m(0) + messages_dialogs4.dialogs.size();
                    int i29 = message8.id;
                    int i30 = message8.date;
                    TLRPC.Peer peer2 = message8.peer_id;
                    long j11 = peer2.channel_id;
                    if (j11 != 0) {
                        int i31 = 0;
                        while (true) {
                            if (i31 >= messages_dialogs4.chats.size()) {
                                j10 = 0;
                                break;
                            }
                            TLRPC.Chat chat6 = messages_dialogs4.chats.get(i31);
                            if (chat6.id == j11) {
                                j10 = chat6.access_hash;
                                break;
                            }
                            i31++;
                        }
                        j7 = j11;
                        j8 = j10;
                        j5 = 0;
                        j6 = 0;
                    } else {
                        long j12 = peer2.chat_id;
                        if (j12 != 0) {
                            int i32 = 0;
                            while (true) {
                                if (i32 >= messages_dialogs4.chats.size()) {
                                    j9 = 0;
                                    break;
                                }
                                TLRPC.Chat chat7 = messages_dialogs4.chats.get(i32);
                                if (chat7.id == j12) {
                                    j9 = chat7.access_hash;
                                    break;
                                }
                                i32++;
                            }
                            j6 = j12;
                            j8 = j9;
                            j5 = 0;
                            j7 = 0;
                        } else {
                            long j13 = peer2.user_id;
                            if (j13 != 0) {
                                for (int i33 = 0; i33 < messages_dialogs4.users.size(); i33++) {
                                    TLRPC.User user3 = messages_dialogs4.users.get(i33);
                                    if (user3.id == j13) {
                                        j5 = j13;
                                        j8 = user3.access_hash;
                                        j6 = 0;
                                        j7 = 0;
                                        break;
                                    }
                                }
                                j5 = j13;
                                j6 = 0;
                            } else {
                                j5 = 0;
                                j6 = 0;
                            }
                            j7 = j6;
                            j8 = j7;
                        }
                    }
                    int i34 = 0;
                    while (i34 < 2) {
                        int i35 = i29;
                        int i36 = i30;
                        int i37 = i34;
                        ms7Var.getUserConfig().w(i37, i35, i36, j5, j6, j7, j8);
                        ms7Var.getUserConfig().y(i37, m);
                        i34 = i37 + 1;
                        i29 = i35;
                        i30 = i36;
                    }
                    ms7Var.getUserConfig().w = false;
                    ms7Var.getUserConfig().u(false);
                    final wp7 messagesController = ms7Var.getMessagesController();
                    messagesController.getClass();
                    Utilities.d.b(new Runnable() { // from class: go7
                        @Override // java.lang.Runnable
                        public final void run() {
                            wp7 wp7Var3 = wp7.this;
                            wp7Var3.d2 = false;
                            wp7Var3.getMessagesStorage().O1(i18);
                            wp7Var3.getMessagesStorage().N1(i19);
                            wp7Var3.getMessagesStorage().P1(i20);
                            wp7Var3.Z0();
                            an.h3(new cb7(wp7Var3, messages_dialogs4, dv6Var9, dv6Var8, (byte) 7));
                        }
                    });
                    SQLiteDatabase sQLiteDatabase3 = ms7Var.b;
                    if (sQLiteDatabase3 != null) {
                        sQLiteDatabase3.commitTransaction();
                    }
                } catch (Exception e2) {
                    e = e2;
                    z2 = true;
                    sQLiteCursor = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = null;
                }
            }
        });
        wp7Var2.k2 = null;
        wp7Var2.l2 = null;
    }

    public final void H5(boolean z) {
        if (this.L0.isEmpty()) {
            return;
        }
        if (z) {
            for (int i = 0; i < this.L0.size(); i++) {
                ((cp7) this.L0.get(i)).p = false;
            }
        } else {
            if (!((cp7) this.L0.get(0)).d()) {
                int i2 = 1;
                while (true) {
                    if (i2 >= this.L0.size()) {
                        break;
                    }
                    if (((cp7) this.L0.get(i2)).d()) {
                        this.L0.add(0, (cp7) this.L0.remove(i2));
                        break;
                    }
                    i2++;
                }
            }
            v3();
        }
        getMessagesStorage().D1();
        getNotificationCenter().k(q28.P2, new Object[0]);
        S1().x.b();
    }

    public final void I(TLRPC.Chat chat, TLRPC.User user, kp7 kp7Var) {
        TLRPC.ChatParticipant chatParticipant;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (chat.megagroup || xg2.T(chat)) {
            nxc nxcVar = new nxc();
            nxcVar.channel = j1(chat.id);
            nxcVar.participant = r1(user);
            getConnectionsManager().sendRequest(nxcVar, new jk5(kp7Var, (byte) 11));
            return;
        }
        TLRPC.ChatFull P0 = P0(chat.id);
        if (P0 == null) {
            kp7Var.a(false, null, null);
            return;
        }
        TLRPC.ChatParticipants chatParticipants = P0.participants;
        if (chatParticipants != null && (arrayList = chatParticipants.participants) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant != null && chatParticipant.user_id == user.id) {
                    break;
                }
            }
        }
        chatParticipant = null;
        boolean z = chatParticipant != null;
        TLRPC.ChatParticipants chatParticipants2 = P0.participants;
        kp7Var.a(z, (chatParticipants2 == null || chatParticipants2.admin_id != user.id) ? null : th2.m0(true), null);
    }

    public final uj1 I0() {
        uj1 uj1Var = this.n0;
        if (uj1Var != null) {
            return uj1Var;
        }
        synchronized (D5[this.currentAccount]) {
            uj1 uj1Var2 = this.n0;
            if (uj1Var2 != null) {
                return uj1Var2;
            }
            uj1 uj1Var3 = new uj1(this.currentAccount);
            this.n0 = uj1Var3;
            return uj1Var3;
        }
    }

    public final String I1(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.RestrictionReason restrictionReason = (TLRPC.RestrictionReason) arrayList.get(i);
            Set set = this.Q3;
            if ((set == null || !set.contains(restrictionReason.reason)) && !"sensitive".equals(restrictionReason.reason)) {
                if (!"all".equals(restrictionReason.platform)) {
                    if ("android".equals(restrictionReason.platform) || "android-ios".equals(restrictionReason.platform) || "ios-android".equals(restrictionReason.platform)) {
                        a.t();
                        if (!z31.a()) {
                        }
                    }
                    if (!"android-all".equals(restrictionReason.platform)) {
                    }
                }
                return restrictionReason.text;
            }
        }
        return null;
    }

    public final boolean I2(long j) {
        return j > 0 ? U2(c2(j)) : q2(O0(Long.valueOf(-j)));
    }

    public final void I3(cp7 cp7Var, ArrayList arrayList) {
        if (!this.S || cp7Var == null || cp7Var.d() || arrayList.isEmpty()) {
            return;
        }
        int min = Math.min(50, arrayList.size());
        long j = 1;
        for (int i = 0; i < min; i++) {
            j = (j * 31) + ((TLRPC.Dialog) arrayList.get(i)).id;
        }
        int i2 = cp7Var.a;
        SparseArray sparseArray = this.T;
        Long l = (Long) sparseArray.get(i2);
        if (l == null || l.longValue() != j) {
            sparseArray.put(cp7Var.a, Long.valueOf(j));
            ArrayList arrayList2 = new ArrayList(min);
            for (int i3 = 0; i3 < min; i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i3);
                arrayList2.add(new Pair(Long.valueOf(dialog.id), Integer.valueOf(dialog.last_message_date)));
            }
            ms7 messagesStorage = getMessagesStorage();
            int i4 = cp7Var.a;
            messagesStorage.getClass();
            if (arrayList2.isEmpty()) {
                return;
            }
            messagesStorage.a.b(new vq7(messagesStorage, i4, arrayList2, (byte) 3));
        }
    }

    public final boolean I4(long j) {
        if (j == 0 || !an.S1()) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.v4;
        Integer num = (Integer) hashMap.get(valueOf);
        if (num != null) {
            hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() + 1));
            return true;
        }
        if (!w2((TLRPC.Dialog) this.W.f(j))) {
            return false;
        }
        hashMap.put(Long.valueOf(j), 1);
        return true;
    }

    public final void I5() {
        Iterator it;
        Iterator it2;
        String a0;
        String a02;
        String str;
        int i;
        String a03;
        int i2;
        int i3;
        String a04;
        dv6 dv6Var = new dv6();
        dv6 dv6Var2 = new dv6();
        Iterator it3 = this.b0.entrySet().iterator();
        while (true) {
            int i4 = 1;
            if (!it3.hasNext()) {
                this.h0 = dv6Var.m();
                an.h3(new qo7(this, dv6Var, dv6Var2, (byte) 1));
                return;
            }
            Map.Entry entry = (Map.Entry) it3.next();
            Long l = (Long) entry.getKey();
            boolean B = cm3.B(l.longValue());
            Iterator it4 = ((ConcurrentHashMap) entry.getValue()).entrySet().iterator();
            while (it4.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it4.next();
                Integer num = (Integer) entry2.getKey();
                ArrayList arrayList = (ArrayList) entry2.getValue();
                dv6 dv6Var3 = new dv6();
                dv6 dv6Var4 = new dv6();
                dv6Var.k(l.longValue(), dv6Var3);
                dv6Var2.k(l.longValue(), dv6Var4);
                if (l.longValue() > 0 || B || arrayList.size() == i4) {
                    it = it3;
                    it2 = it4;
                    op7 op7Var = (op7) arrayList.get(0);
                    TLRPC.User b2 = b2(Long.valueOf(op7Var.b));
                    if (b2 == null) {
                        it3 = it;
                        it4 = it2;
                        i4 = 1;
                    } else {
                        boolean z = l.longValue() < 0 && !B;
                        TLRPC.SendMessageAction sendMessageAction = op7Var.c;
                        if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordAudioAction) {
                            str = z ? oo6.a0("IsRecordingAudio", null, 2131748741, d2(b2)) : oo6.M0(2131745915, null);
                            i = 1;
                        } else {
                            if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordRoundAction) {
                                str = z ? oo6.a0("IsRecordingRound", null, 2131748740, d2(b2)) : oo6.M0(2131745914, null);
                            } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadRoundAction) {
                                str = z ? oo6.a0("IsSendingVideo", null, 2131748732, d2(b2)) : oo6.M0(2131745131, null);
                            } else {
                                if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadAudioAction) {
                                    a03 = z ? oo6.a0("IsSendingAudio", null, 2131748736, d2(b2)) : oo6.M0(2131745138, null);
                                } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadVideoAction) {
                                    a03 = z ? oo6.a0("IsSendingVideo", null, 2131748732, d2(b2)) : oo6.M0(2131745131, null);
                                } else if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordVideoAction) {
                                    a03 = z ? oo6.a0("IsRecordingVideo", null, 2131748739, d2(b2)) : oo6.M0(2131745911, null);
                                } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadDocumentAction) {
                                    a03 = z ? oo6.a0("IsSendingFile", null, 2131748735, d2(b2)) : oo6.M0(2131745137, null);
                                } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadPhotoAction) {
                                    a03 = z ? oo6.a0("IsSendingPhoto", null, 2131748733, d2(b2)) : oo6.M0(2131745134, null);
                                } else if (sendMessageAction instanceof TLRPC.TL_sendMessageGamePlayAction) {
                                    i = 3;
                                    str = z ? oo6.a0("IsSendingGame", null, 2131748734, d2(b2)) : oo6.M0(2131745136, null);
                                } else {
                                    if (sendMessageAction instanceof TLRPC.TL_sendMessageGeoLocationAction) {
                                        a0 = z ? oo6.a0("IsSelectingLocation", null, 2131748737, d2(b2)) : oo6.M0(2131745202, null);
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageChooseContactAction) {
                                        a0 = z ? oo6.a0("IsSelectingContact", null, 2131748738, d2(b2)) : oo6.M0(2131745203, null);
                                    } else {
                                        if (sendMessageAction instanceof TLRPC.TL_sendMessageEmojiInteractionSeen) {
                                            String str2 = ((TLRPC.TL_sendMessageEmojiInteractionSeen) sendMessageAction).emoticon;
                                            a02 = z ? oo6.a0("IsEnjoyngAnimations", null, 2131748742, d2(b2), str2) : oo6.a0("EnjoyngAnimations", null, 2131751048, str2);
                                        } else if (sendMessageAction instanceof TLRPC.TL_sendMessageChooseStickerAction) {
                                            a02 = z ? oo6.a0("IsChoosingSticker", null, 2131748743, d2(b2)) : oo6.M0(2131752029, null);
                                        } else {
                                            a0 = z ? oo6.a0("IsTypingGroup", null, 2131748730, d2(b2)) : oo6.M0(2131743367, null);
                                        }
                                        str = a02;
                                        i = 5;
                                    }
                                    str = a0;
                                    i = 0;
                                }
                                str = a03;
                                i = 2;
                            }
                            i = 4;
                        }
                        i2 = i;
                    }
                } else {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i5 = 0;
                    int i6 = 0;
                    while (true) {
                        if (i5 >= size) {
                            it = it3;
                            it2 = it4;
                            i3 = i6;
                            break;
                        }
                        Object obj = arrayList.get(i5);
                        i5++;
                        it = it3;
                        it2 = it4;
                        TLRPC.User b22 = b2(Long.valueOf(((op7) obj).b));
                        if (b22 != null) {
                            if (sb.length() != 0) {
                                sb.append(", ");
                            }
                            sb.append(d2(b22));
                            i6++;
                        }
                        i3 = i6;
                        if (i3 == 2) {
                            break;
                        }
                        i6 = i3;
                        it3 = it;
                        it4 = it2;
                    }
                    if (sb.length() != 0) {
                        if (i3 == 1) {
                            a04 = oo6.a0("IsTypingGroup", null, 2131748730, sb.toString());
                        } else if (arrayList.size() > 2) {
                            try {
                                a04 = String.format(oo6.J0(arrayList.size() - 2, "AndMoreTypingGroup"), sb.toString(), Integer.valueOf(arrayList.size() - 2));
                            } catch (Exception unused) {
                                a04 = "LOC_ERR: AndMoreTypingGroup";
                            }
                        } else {
                            a04 = oo6.a0("AreTypingGroup", null, 2131754074, sb.toString());
                        }
                        str = a04;
                        i2 = 0;
                    } else {
                        i2 = 0;
                        str = null;
                    }
                }
                if (str != null) {
                    Paint paint = fqd.D0;
                    if (paint == null) {
                        paint = new Paint();
                        paint.setTypeface(an.o());
                        paint.setTextSize(an.M(14.0f));
                    }
                    dv6Var3.k(num.intValue(), o24.m(str, paint.getFontMetricsInt(), false, null, 0));
                    dv6Var4.k(num.intValue(), Integer.valueOf(i2));
                }
                it3 = it;
                it4 = it2;
                i4 = 1;
            }
        }
    }

    public final void J(TLRPC.Dialog dialog, TLRPC.InputPeer inputPeer, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (cm3.B(dialog.id)) {
            return;
        }
        long j2 = dialog.id;
        dv6 dv6Var = this.Z0;
        if (dv6Var.h(j2) < 0) {
            m5d m5dVar = new m5d();
            if (inputPeer == null) {
                inputPeer = n1(dialog.id);
            }
            m5dVar.peer = inputPeer;
            m5dVar.limit = 1;
            dv6Var.k(dialog.id, Boolean.TRUE);
            if (z31.a) {
                g09.r(dialog.id, new StringBuilder("checkLastDialogMessage for "));
            }
            if (j == 0) {
                try {
                    nativeByteBuffer = new NativeByteBuffer(m5dVar.peer.getObjectSize() + 60);
                } catch (Exception e) {
                    nativeByteBuffer = null;
                    exc = e;
                }
                try {
                    nativeByteBuffer.writeInt32(14);
                    nativeByteBuffer.writeInt64(dialog.id);
                    nativeByteBuffer.writeInt32(dialog.top_message);
                    nativeByteBuffer.writeInt32(dialog.read_inbox_max_id);
                    nativeByteBuffer.writeInt32(dialog.read_outbox_max_id);
                    nativeByteBuffer.writeInt32(dialog.unread_count);
                    nativeByteBuffer.writeInt32(dialog.last_message_date);
                    nativeByteBuffer.writeInt32(dialog.pts);
                    nativeByteBuffer.writeInt32(dialog.flags);
                    nativeByteBuffer.writeBool(dialog.pinned);
                    nativeByteBuffer.writeInt32(dialog.pinnedNum);
                    nativeByteBuffer.writeInt32(dialog.unread_mentions_count);
                    nativeByteBuffer.writeBool(dialog.unread_mark);
                    nativeByteBuffer.writeInt32(dialog.folder_id);
                    m5dVar.peer.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    exc = e2;
                    lk4.g(exc, true);
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(m5dVar, new kl7((Object) this, (Object) dialog, j, (byte) 12));
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(m5dVar, new kl7((Object) this, (Object) dialog, j, (byte) 12));
        }
    }

    public final int J0() {
        boolean p = getUserConfig().p();
        ft ftVar = this.r4;
        return (p ? ftVar.x1 : ftVar.w1).f();
    }

    public final jaa J1() {
        jaa jaaVar = this.k0;
        if (jaaVar != null) {
            return jaaVar;
        }
        synchronized (D5[this.currentAccount]) {
            jaa jaaVar2 = this.k0;
            if (jaaVar2 != null) {
                return jaaVar2;
            }
            jaa jaaVar3 = new jaa(this.currentAccount);
            this.k0 = jaaVar3;
            return jaaVar3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J4(hh7 hh7Var) {
        if (hh7Var == null) {
            return;
        }
        ms7 messagesStorage = getMessagesStorage();
        long E0 = hh7.E0(hh7Var.k);
        int T0 = hh7Var.T0();
        messagesStorage.getClass();
        dv6 dv6Var = new dv6(1);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(T0));
        dv6Var.k(E0, arrayList);
        Object[] objArr = 0;
        messagesStorage.K(new an7((Object) messagesStorage, (Object) dv6Var, false, (byte) 2));
        l0d l0dVar = new l0d();
        l0dVar.peer = n1(hh7.E0(hh7Var.k));
        TLRPC.Message message = hh7Var.k;
        l0dVar.receiver_id = s1(message != null ? message.ephemeralReceiverBotId : 0L);
        l0dVar.id = hh7Var.T0();
        getConnectionsManager().sendRequestTyped(l0dVar, new js0(objArr == true ? 1 : 0));
    }

    public final boolean J5(ArrayList arrayList, long j) {
        boolean z;
        ConcurrentHashMap concurrentHashMap = this.b0;
        if (j > 0) {
            if (((ConcurrentHashMap) concurrentHashMap.get(Long.valueOf(j))) != null) {
                concurrentHashMap.remove(Long.valueOf(j));
                return true;
            }
        } else if (j < 0) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                hh7 hh7Var = (hh7) obj;
                if (hh7Var.B3() && !arrayList2.contains(Long.valueOf(hh7Var.k.from_id.user_id))) {
                    arrayList2.add(Long.valueOf(hh7Var.k.from_id.user_id));
                }
            }
            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(Long.valueOf(j));
            if (concurrentHashMap2 != null) {
                ArrayList arrayList3 = null;
                z = false;
                for (Map.Entry entry : concurrentHashMap2.entrySet()) {
                    Integer num = (Integer) entry.getKey();
                    ArrayList arrayList4 = (ArrayList) entry.getValue();
                    int i2 = 0;
                    while (i2 < arrayList4.size()) {
                        if (arrayList2.contains(Long.valueOf(((op7) arrayList4.get(i2)).b))) {
                            arrayList4.remove(i2);
                            i2--;
                            if (arrayList4.isEmpty()) {
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList3.add(num);
                            }
                            z = true;
                        }
                        i2++;
                    }
                }
                if (arrayList3 != null) {
                    int size2 = arrayList3.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        concurrentHashMap2.remove(arrayList3.get(i3));
                    }
                    if (concurrentHashMap2.isEmpty()) {
                        concurrentHashMap.remove(Long.valueOf(j));
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final void K(boolean z) {
        np7 np7Var;
        if (getUserConfig().f() != null) {
            if (!this.Z4 && ((np7Var = this.K3) == null || np7Var.g() || z)) {
                this.Z4 = true;
                o1d o1dVar = new o1d();
                np7 np7Var2 = this.K3;
                o1dVar.hash = np7Var2 != null ? np7Var2.b : 0;
                if (np7Var2 != null && np7Var2.g()) {
                    o1dVar.hash = 0;
                }
                getConnectionsManager().sendRequest(o1dVar, new ak7(this, (byte) 19));
            }
            if (this.a5) {
                return;
            }
            np7 np7Var3 = this.L3;
            if (np7Var3 == null || np7Var3.g() || z) {
                this.a5 = true;
                p1d p1dVar = new p1d();
                np7 np7Var4 = this.L3;
                p1dVar.hash = np7Var4 != null ? np7Var4.b : 0;
                if (np7Var4 != null && np7Var4.g()) {
                    p1dVar.hash = 0;
                }
                getConnectionsManager().sendRequest(p1dVar, new ak7(this, (byte) 20));
            }
        }
    }

    public final void K0(long j) {
        L0(j, 0, 0L, null);
    }

    public final qp7 K1() {
        qp7 qp7Var = this.r5;
        if (qp7Var != null) {
            return qp7Var;
        }
        qp7 qp7Var2 = new qp7(this.currentAccount);
        this.r5 = qp7Var2;
        return qp7Var2;
    }

    public final boolean K2(long j, boolean z) {
        TLRPC.Dialog dialog = this.v2;
        if (dialog == null || dialog.id != j) {
            return false;
        }
        return !z || this.w2;
    }

    public final boolean K3() {
        String str = this.r4.t0.f;
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1609594047) {
                if (hashCode != -318452137) {
                    if (hashCode == 270940796) {
                        str.equals("disabled");
                        return false;
                    }
                } else if (str.equals("premium")) {
                    return getUserConfig().p();
                }
            } else if (str.equals("enabled")) {
                return true;
            }
        }
        return false;
    }

    public final boolean K4() {
        String str = this.r4.r0.f;
        int hashCode = str.hashCode();
        if (hashCode == -1609594047) {
            return str.equals("enabled");
        }
        if (hashCode == -318452137) {
            if (str.equals("premium")) {
                return getUserConfig().p();
            }
            return false;
        }
        if (hashCode != 270940796) {
            return false;
        }
        str.equals("disabled");
        return false;
    }

    public final void K5(long j, long j2, String str) {
        TLRPC.ChannelParticipant channelParticipant;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        String str2 = str;
        O0(Long.valueOf(j));
        dv6 dv6Var = (dv6) this.v1.f(j);
        if (dv6Var != null && (channelParticipant = (TLRPC.ChannelParticipant) dv6Var.f(j2)) != null) {
            channelParticipant.rank = str2;
        }
        TLRPC.ChatFull P0 = P0(j);
        if (P0 != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                chatParticipant.setRank(j2, str2);
                if (chatParticipant.user_id == j2) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant2 = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        if (channelParticipant2 != null) {
                            channelParticipant2.rank = str2;
                        }
                    } else {
                        chatParticipant.rank = str2;
                    }
                }
            }
        }
        q28.f(this.currentAccount).k(2, 0);
        q28.f(this.currentAccount).k(q28.d4, Long.valueOf(j), Long.valueOf(j2), str2);
        ms7 b0 = ms7.b0(this.currentAccount);
        b0.a.b(new oq7(b0, -j, j2, str2, (byte) 0));
    }

    public final void L(boolean z) {
        String str;
        boolean z2 = false;
        if (z && this.s2) {
            this.s2 = false;
        }
        if ((z || this.r2 <= getConnectionsManager().getCurrentTime()) && !this.s2) {
            if (this.t2 != 0) {
                getConnectionsManager().cancelRequest(this.t2, true);
                this.t2 = 0;
            }
            SharedPreferences g1 = g1();
            g1.getBoolean("proxy_enabled", false);
            String string = g1.getString("proxy_ip", "");
            String string2 = g1.getString("proxy_secret", "");
            if (this.x2 != 0 && this.y2 == 0 && (str = this.B2) != null) {
                if (!str.equals(string + string2)) {
                    z2 = true;
                }
            }
            int i = this.u2 + 1;
            this.u2 = i;
            this.s2 = true;
            this.t2 = getConnectionsManager().sendRequest(new r1d(), new fj((Object) this, i, (Object) string, (Object) string2, (byte) 6));
            if (z2) {
                this.x2 = 0L;
                this.B2 = null;
                this.r2 = getConnectionsManager().getCurrentTime() + 3600;
                g1().edit().putLong("proxy_dialog", this.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", this.r2).commit();
                an.h3(new in7(this, (byte) 18));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(final long j, final int i, long j2, TLRPC.InputChannel inputChannel) {
        int i2;
        int i3;
        TLRPC.InputChannel inputChannel2;
        NativeByteBuffer nativeByteBuffer;
        final long j3 = j2;
        if (d3b.n(this.currentAccount).a || ((Boolean) this.V0.g(j, Boolean.FALSE)).booleanValue()) {
            return;
        }
        LongSparseIntArray longSparseIntArray = this.U0;
        Object[] objArr = 0;
        byte b = 3;
        byte b2 = 1;
        if (i != 1) {
            int i4 = longSparseIntArray.get(j);
            byte b3 = 2;
            if (i4 == 0) {
                i4 = getMessagesStorage().P(j);
                if (i4 != 0) {
                    this.U0.put(j, i4);
                } else if (i == 2 || i == 3) {
                    an.h3(new mk7(this, j, b2));
                    return;
                }
            }
            if (i4 == 0) {
                an.h3(new mk7(this, j, b3));
                return;
            } else {
                i2 = 100;
                i3 = i4;
            }
        } else if (longSparseIntArray.get(j) != 0) {
            an.h3(new mk7(this, j, objArr == true ? 1 : 0));
            return;
        } else {
            i3 = 1;
            i2 = 1;
        }
        if (inputChannel == null) {
            TLRPC.Chat O0 = O0(Long.valueOf(j));
            if (O0 == null && (O0 = getMessagesStorage().R(j)) != null) {
                h4(O0, true);
            }
            inputChannel2 = k1(O0);
        } else {
            inputChannel2 = inputChannel;
        }
        if (inputChannel2.access_hash == 0) {
            if (j3 != 0) {
                getMessagesStorage().v1(j3);
            }
            an.h3(new mk7(this, j, b));
            return;
        }
        if (j3 == 0) {
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(inputChannel2.getObjectSize() + 16);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(25);
                nativeByteBuffer.writeInt64(j);
                nativeByteBuffer.writeInt32(i);
                inputChannel2.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                lk4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j3 = getMessagesStorage().B(nativeByteBuffer);
                this.V0.k(j, Boolean.TRUE);
                xhd xhdVar = new xhd();
                xhdVar.channel = inputChannel2;
                xhdVar.filter = new TLRPC.TL_channelMessagesFilterEmpty();
                xhdVar.pts = i3;
                xhdVar.limit = i2;
                xhdVar.force = i != 3;
                if (z31.a) {
                }
                getConnectionsManager().sendRequest(xhdVar, new RequestDelegate() { // from class: nk7
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        TLRPC.Chat chat;
                        wp7 wp7Var = wp7.this;
                        long j4 = j;
                        long j5 = j3;
                        if (tLObject == null) {
                            if (tL_error != null) {
                                an.h3(new yl7(wp7Var, tL_error, j4, (byte) 0));
                                wp7Var.V0.e(j4);
                                if (j5 != 0) {
                                    wp7Var.getMessagesStorage().v1(j5);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) tLObject;
                        dv6 dv6Var = new dv6();
                        int i5 = 0;
                        for (int i6 = 0; i6 < updates_channeldifference.users.size(); i6++) {
                            TLRPC.User user = updates_channeldifference.users.get(i6);
                            dv6Var.k(user.id, user);
                        }
                        int i7 = 0;
                        while (true) {
                            if (i7 >= updates_channeldifference.chats.size()) {
                                chat = null;
                                break;
                            }
                            chat = updates_channeldifference.chats.get(i7);
                            if (chat.id == j4) {
                                break;
                            } else {
                                i7++;
                            }
                        }
                        TLRPC.Chat chat2 = chat;
                        ArrayList arrayList = new ArrayList();
                        if (!updates_channeldifference.other_updates.isEmpty()) {
                            while (i5 < updates_channeldifference.other_updates.size()) {
                                p8c p8cVar = updates_channeldifference.other_updates.get(i5);
                                if (p8cVar instanceof kbc) {
                                    arrayList.add((kbc) p8cVar);
                                    updates_channeldifference.other_updates.remove(i5);
                                    i5--;
                                }
                                i5++;
                            }
                        }
                        wp7Var.getMessagesStorage().r1(updates_channeldifference.users, updates_channeldifference.chats, true, true);
                        an.h3(new md7(wp7Var, updates_channeldifference, (byte) 12));
                        wp7Var.getMessagesStorage().a.b(new rk7(wp7Var, arrayList, j4, updates_channeldifference, chat2, dv6Var, i, j5));
                    }
                });
            }
            j3 = getMessagesStorage().B(nativeByteBuffer);
        }
        this.V0.k(j, Boolean.TRUE);
        xhd xhdVar2 = new xhd();
        xhdVar2.channel = inputChannel2;
        xhdVar2.filter = new TLRPC.TL_channelMessagesFilterEmpty();
        xhdVar2.pts = i3;
        xhdVar2.limit = i2;
        xhdVar2.force = i != 3;
        if (z31.a) {
            lk4.b("start getChannelDifference with pts = " + i3 + " channelId = " + j);
        }
        getConnectionsManager().sendRequest(xhdVar2, new RequestDelegate() { // from class: nk7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                TLRPC.Chat chat;
                wp7 wp7Var = wp7.this;
                long j4 = j;
                long j5 = j3;
                if (tLObject == null) {
                    if (tL_error != null) {
                        an.h3(new yl7(wp7Var, tL_error, j4, (byte) 0));
                        wp7Var.V0.e(j4);
                        if (j5 != 0) {
                            wp7Var.getMessagesStorage().v1(j5);
                            return;
                        }
                        return;
                    }
                    return;
                }
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) tLObject;
                dv6 dv6Var = new dv6();
                int i5 = 0;
                for (int i6 = 0; i6 < updates_channeldifference.users.size(); i6++) {
                    TLRPC.User user = updates_channeldifference.users.get(i6);
                    dv6Var.k(user.id, user);
                }
                int i7 = 0;
                while (true) {
                    if (i7 >= updates_channeldifference.chats.size()) {
                        chat = null;
                        break;
                    }
                    chat = updates_channeldifference.chats.get(i7);
                    if (chat.id == j4) {
                        break;
                    } else {
                        i7++;
                    }
                }
                TLRPC.Chat chat2 = chat;
                ArrayList arrayList = new ArrayList();
                if (!updates_channeldifference.other_updates.isEmpty()) {
                    while (i5 < updates_channeldifference.other_updates.size()) {
                        p8c p8cVar = updates_channeldifference.other_updates.get(i5);
                        if (p8cVar instanceof kbc) {
                            arrayList.add((kbc) p8cVar);
                            updates_channeldifference.other_updates.remove(i5);
                            i5--;
                        }
                        i5++;
                    }
                }
                wp7Var.getMessagesStorage().r1(updates_channeldifference.users, updates_channeldifference.chats, true, true);
                an.h3(new md7(wp7Var, updates_channeldifference, (byte) 12));
                wp7Var.getMessagesStorage().a.b(new rk7(wp7Var, arrayList, j4, updates_channeldifference, chat2, dv6Var, i, j5));
            }
        });
    }

    public final TLRPC.TL_messages_savedReactionsTags L1(long j, boolean z) {
        HashSet hashSet = this.X4;
        if (hashSet != null && hashSet.contains(Long.valueOf(j)) && !z) {
            dv6 dv6Var = this.Y4;
            if (dv6Var == null) {
                return null;
            }
            return (TLRPC.TL_messages_savedReactionsTags) dv6Var.f(j);
        }
        HashSet hashSet2 = this.X4;
        if (hashSet2 == null) {
            hashSet2 = new HashSet();
            this.X4 = hashSet2;
        }
        hashSet2.add(Long.valueOf(j));
        getMessagesStorage().a.b(new mk7(this, j, (byte) 9));
        return null;
    }

    public final boolean L2(int i, long j, boolean z) {
        Boolean bool = (Boolean) this.q5.get(j + "_" + i);
        return bool != null && bool.booleanValue() == z;
    }

    public final boolean L3() {
        return getUserConfig().p() || this.r4.u0.f;
    }

    public final void L4(Object obj, TLRPC.Document document) {
        if (obj == null || !hh7.E3(document, false)) {
            return;
        }
        d9d d9dVar = new d9d();
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        d9dVar.id = tL_inputDocument;
        tL_inputDocument.id = document.id;
        tL_inputDocument.access_hash = document.access_hash;
        byte[] bArr = document.file_reference;
        tL_inputDocument.file_reference = bArr;
        if (bArr == null) {
            tL_inputDocument.file_reference = new byte[0];
        }
        d9dVar.unsave = false;
        getConnectionsManager().sendRequest(d9dVar, new oi5(this, obj, d9dVar, (byte) 18));
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bc, code lost:
    
        throw new java.lang.NumberFormatException("Too large for unsigned long: ".concat(r12.toString()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0143, code lost:
    
        throw new java.lang.NumberFormatException("Too large for unsigned long: ".concat(r4.toString()));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L5(long j) {
        long j2;
        int i;
        int i2;
        String str;
        dv6 dv6Var = this.Y4;
        if (dv6Var == null) {
            return;
        }
        TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) dv6Var.f(j);
        long j3 = 0;
        if (tL_messages_savedReactionsTags == null) {
            if (j == 0) {
                return;
            }
            dv6 dv6Var2 = this.Y4;
            TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
            dv6Var2.k(j, tL_messages_savedReactionsTags2);
            tL_messages_savedReactionsTags = tL_messages_savedReactionsTags2;
        }
        Collections.sort(tL_messages_savedReactionsTags.tags, new am6(this, (byte) 21));
        int i3 = 0;
        long j4 = 0;
        int i4 = 0;
        loop0: while (true) {
            int i5 = 1;
            if (i4 >= tL_messages_savedReactionsTags.tags.size()) {
                tL_messages_savedReactionsTags.hash = j4;
                O4(j, tL_messages_savedReactionsTags);
                getNotificationCenter().k(q28.n3, Long.valueOf(j));
                return;
            }
            TLRPC.TL_savedReactionTag tL_savedReactionTag = tL_messages_savedReactionsTags.tags.get(i4);
            if (tL_savedReactionTag.count <= 0) {
                j2 = j3;
                i = i4;
            } else {
                TLRPC.Reaction reaction = tL_savedReactionTag.reaction;
                j2 = j3;
                if (reaction instanceof TLRPC.TL_reactionEmoji) {
                    String substring = Utilities.a(((TLRPC.TL_reactionEmoji) reaction).emoticon).substring(i3, 16);
                    int length = substring.length();
                    if (length == 0) {
                        throw new NumberFormatException("empty string");
                    }
                    int i6 = (substring.charAt(i3) != '+' || length <= 1) ? i3 : 1;
                    i = i4;
                    long j5 = j2;
                    while (true) {
                        i2 = i5;
                        if (i6 >= length) {
                            j4 = c57.s(j4, j5);
                            break;
                        }
                        int digit = Character.digit(substring.charAt(i6), 16);
                        if (digit == -1) {
                            throw new NumberFormatException(substring.toString());
                        }
                        if (j5 < j2 || j5 > 1152921504606846975L || (j5 == 1152921504606846975L && digit > 15)) {
                            break loop0;
                        }
                        j5 = (j5 << 4) + digit;
                        i6++;
                        i5 = i2;
                    }
                } else {
                    i = i4;
                    i2 = 1;
                    if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                        j4 = c57.s(j4, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                    }
                }
                if (j == j2 && (tL_savedReactionTag.flags & 1) != 0 && (str = tL_savedReactionTag.title) != null) {
                    String substring2 = Utilities.a(str).substring(0, 16);
                    int length2 = substring2.length();
                    if (length2 == 0) {
                        throw new NumberFormatException("empty string");
                    }
                    long j6 = j2;
                    for (int i7 = (substring2.charAt(0) != '+' || length2 <= i2) ? 0 : 1; i7 < length2; i7++) {
                        int digit2 = Character.digit(substring2.charAt(i7), 16);
                        if (digit2 == -1) {
                            throw new NumberFormatException(substring2.toString());
                        }
                        if (j6 < j2 || j6 > 1152921504606846975L || (j6 == 1152921504606846975L && digit2 > 15)) {
                            break loop0;
                        }
                        j6 = (j6 << 4) + digit2;
                    }
                    j4 = c57.s(j4, j6);
                }
                j4 = c57.s(j4, tL_savedReactionTag.count);
            }
            i4 = i + 1;
            j3 = j2;
            i3 = 0;
        }
    }

    public final void M(long j, long j2, SparseBooleanArray sparseBooleanArray) {
        N(j, j2, sparseBooleanArray, false);
    }

    public final void M0(TLRPC.Chat chat, TLRPC.User user, ege egeVar) {
        if (chat == null) {
            egeVar.a(null);
            return;
        }
        nxc nxcVar = new nxc();
        nxcVar.channel = j1(chat.id);
        nxcVar.participant = r1(user);
        getConnectionsManager().sendRequest(nxcVar, new rj1(egeVar, (byte) 1));
    }

    public final void M1() {
        L1(0L, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
    
        if (z31.a() != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M2(ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TLRPC.RestrictionReason restrictionReason = (TLRPC.RestrictionReason) arrayList.get(i);
                Set set = this.Q3;
                if (set == null || !set.contains(restrictionReason.reason)) {
                    if (!"all".equals(restrictionReason.platform)) {
                        if ("android".equals(restrictionReason.platform) || "android-ios".equals(restrictionReason.platform) || "ios-android".equals(restrictionReason.platform)) {
                            a.t();
                        }
                        if (!"android-all".equals(restrictionReason.platform)) {
                            continue;
                        }
                    }
                    if ("sensitive".equals(restrictionReason.reason)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void M3(cp7 cp7Var) {
        for (int i = 0; i < 2; i++) {
            if (this.Q[i] == cp7Var) {
                o5(null);
                getNotificationCenter().k(q28.r, Boolean.TRUE);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M4(long j, TLRPC.PeerSettings peerSettings) {
        if (peerSettings == null) {
            return;
        }
        SharedPreferences sharedPreferences = this.c4;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        if (peerSettings.business_bot_id != 0) {
            edit.putLong(cz6.m(j, "dialog_botid"), peerSettings.business_bot_id);
            edit.putString("dialog_boturl" + j, peerSettings.business_bot_manage_url);
            edit.putInt("dialog_botflags" + j, (peerSettings.business_bot_paused ? 1 : 0) + (peerSettings.business_bot_can_reply ? 2 : 0));
        } else {
            edit.remove("dialog_botid" + j).remove("dialog_boturl" + j).remove("dialog_botflags" + j);
        }
        edit.putLong(cz6.m(j, "dialog_bar_paying_"), peerSettings.charge_paid_message_stars);
        Object[] objArr = peerSettings.spam && j > 0 && !v2(j);
        boolean k4 = k4(edit, j, peerSettings.spam);
        int i = q28.S0;
        int i2 = q28.r;
        if (objArr == false) {
            if (sharedPreferences.getInt("dialog_bar_vis3" + j, 0) == 3) {
                edit.apply();
                if (k4) {
                    getNotificationCenter().k(i2, new Object[0]);
                }
                getNotificationCenter().k(i, Long.valueOf(j));
                return;
            }
        }
        boolean z = peerSettings.flags == 0;
        if (z31.a) {
            StringBuilder o = g09.o(j, "peer settings loaded for ", " add = ");
            o.append(peerSettings.add_contact);
            o.append(" block = ");
            o.append(peerSettings.block_contact);
            o.append(" spam = ");
            o.append(peerSettings.report_spam);
            o.append(" share = ");
            o.append(peerSettings.share_contact);
            o.append(" geo = ");
            o.append(peerSettings.report_geo);
            o.append(" hide = ");
            o.append(z);
            o.append(" distance = ");
            o.append(peerSettings.geo_distance);
            o.append(" invite = ");
            o.append(peerSettings.invite_members);
            lk4.b(o.toString());
        }
        edit.putInt(cz6.m(j, "dialog_bar_vis3"), z ? 1 : 2);
        edit.putBoolean("dialog_bar_share" + j, peerSettings.share_contact);
        edit.putBoolean("dialog_bar_report" + j, peerSettings.report_spam);
        edit.putBoolean("dialog_bar_add" + j, peerSettings.add_contact);
        edit.putBoolean("dialog_bar_block" + j, peerSettings.block_contact);
        edit.putBoolean("dialog_bar_exception" + j, peerSettings.need_contacts_exception);
        edit.putBoolean("dialog_bar_location" + j, peerSettings.report_geo);
        edit.putBoolean("dialog_bar_archived" + j, peerSettings.autoarchived);
        edit.putBoolean("dialog_bar_invite" + j, peerSettings.invite_members);
        edit.putString("dialog_bar_chat_with_admin_title" + j, peerSettings.request_chat_title);
        edit.putBoolean("dialog_bar_chat_with_channel" + j, peerSettings.request_chat_broadcast);
        edit.putInt("dialog_bar_chat_with_date" + j, peerSettings.request_chat_date);
        if (sharedPreferences.getInt("dialog_bar_distance" + j, -1) != -2) {
            if ((peerSettings.flags & 64) != 0) {
                edit.putInt(cz6.m(j, "dialog_bar_distance"), peerSettings.geo_distance);
            } else {
                edit.remove("dialog_bar_distance" + j);
            }
        }
        if (j == getUserConfig().e()) {
            peerSettings.business_bot_id = 1271266957L;
            peerSettings.business_bot_manage_url = "https://telegram.org/";
        }
        edit.apply();
        this.l1.k(j, peerSettings);
        if (k4) {
            getNotificationCenter().k(i2, new Object[0]);
        }
        getNotificationCenter().k(i, Long.valueOf(j));
    }

    public final void M5(HashSet hashSet) {
        L5(0L);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            L5(((Long) it.next()).longValue());
        }
    }

    public final void N(final long j, final long j2, final SparseBooleanArray sparseBooleanArray, final boolean z) {
        String str;
        String str2;
        if (z) {
            str = "reaction_mentions";
            str2 = "reaction_mentions_topics";
        } else {
            str = "poll_votes_mentions";
            str2 = "poll_votes_mentions_topics";
        }
        final String str3 = str;
        final String str4 = str2;
        final boolean z2 = !z;
        getMessagesStorage().a.b(new Runnable() { // from class: zj7
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00db  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x0197  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x025f  */
            /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:95:0x0256  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                SparseBooleanArray sparseBooleanArray2;
                wp7 wp7Var;
                int i;
                final long j3;
                long j4;
                int i2;
                final wp7 wp7Var2;
                long j5;
                int i3;
                int i4;
                SparseBooleanArray sparseBooleanArray3;
                SQLiteCursor queryFinalized;
                final ArrayList arrayList = new ArrayList();
                StringBuilder sb = new StringBuilder();
                int i5 = 0;
                while (true) {
                    sparseBooleanArray2 = sparseBooleanArray;
                    if (i5 >= sparseBooleanArray2.size()) {
                        break;
                    }
                    int keyAt = sparseBooleanArray2.keyAt(i5);
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(keyAt);
                    i5++;
                }
                SparseBooleanArray sparseBooleanArray4 = new SparseBooleanArray();
                final long j6 = j2;
                wp7 wp7Var3 = wp7.this;
                String str5 = str3;
                final long j7 = j;
                String str6 = str4;
                try {
                    if (j6 == 0) {
                        try {
                            SQLiteDatabase sQLiteDatabase = wp7Var3.getMessagesStorage().b;
                            Locale locale = Locale.US;
                            wp7Var = wp7Var3;
                            queryFinalized = sQLiteDatabase.queryFinalized("SELECT message_id, state FROM " + str5 + " WHERE message_id IN (" + ((Object) sb) + ") AND dialog_id = " + j7, new Object[0]);
                            i = 0;
                        } catch (SQLiteException e) {
                            e = e;
                            wp7Var = wp7Var3;
                            i = 0;
                            e.printStackTrace();
                            int i6 = i;
                            int i7 = i6;
                            int i8 = i7;
                            SparseBooleanArray sparseBooleanArray5 = sparseBooleanArray4;
                            while (i < sparseBooleanArray2.size()) {
                            }
                            int i9 = i6;
                            if (z) {
                            }
                            if (z2) {
                            }
                        }
                    } else {
                        wp7Var = wp7Var3;
                        SQLiteDatabase sQLiteDatabase2 = wp7Var.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        i = 0;
                        try {
                            queryFinalized = sQLiteDatabase2.queryFinalized("SELECT message_id, state FROM " + str6 + " WHERE message_id IN (" + ((Object) sb) + ") AND dialog_id = " + j7 + " AND topic_id = " + j6, new Object[0]);
                        } catch (SQLiteException e2) {
                            e = e2;
                            e.printStackTrace();
                            int i62 = i;
                            int i72 = i62;
                            int i82 = i72;
                            SparseBooleanArray sparseBooleanArray52 = sparseBooleanArray4;
                            while (i < sparseBooleanArray2.size()) {
                            }
                            int i92 = i62;
                            if (z) {
                            }
                            if (z2) {
                            }
                        }
                    }
                    while (queryFinalized.next()) {
                        sparseBooleanArray4.put(queryFinalized.intValue(i), queryFinalized.intValue(1) == 1 ? 1 : i);
                    }
                    queryFinalized.dispose();
                } catch (SQLiteException e3) {
                    e = e3;
                }
                int i622 = i;
                int i722 = i622;
                int i822 = i722;
                SparseBooleanArray sparseBooleanArray522 = sparseBooleanArray4;
                while (i < sparseBooleanArray2.size()) {
                    int keyAt2 = sparseBooleanArray2.keyAt(i);
                    boolean valueAt = sparseBooleanArray2.valueAt(i);
                    if (sparseBooleanArray522.indexOfKey(keyAt2) >= 0) {
                        i3 = i622;
                        if (sparseBooleanArray522.get(keyAt2) != valueAt) {
                            i822 += valueAt ? 1 : -1;
                            i722 = 1;
                        }
                    } else {
                        i3 = 1;
                    }
                    if (valueAt) {
                        arrayList.add(Integer.valueOf(keyAt2));
                    }
                    if (j6 == 0) {
                        i4 = i;
                        try {
                            SQLiteDatabase sQLiteDatabase3 = wp7Var.getMessagesStorage().b;
                            Locale locale3 = Locale.US;
                            sparseBooleanArray3 = sparseBooleanArray522;
                            try {
                                SQLitePreparedStatement executeFast = sQLiteDatabase3.executeFast("REPLACE INTO " + str5 + " VALUES(?, ?, ?)");
                                executeFast.requery();
                                executeFast.bindInteger(1, keyAt2);
                                executeFast.bindInteger(2, valueAt ? 1 : 0);
                                executeFast.bindLong(3, j7);
                                executeFast.step();
                                executeFast.dispose();
                            } catch (SQLiteException e4) {
                                e = e4;
                                e.printStackTrace();
                                i = i4 + 1;
                                i622 = i3;
                                sparseBooleanArray522 = sparseBooleanArray3;
                            }
                        } catch (SQLiteException e5) {
                            e = e5;
                            sparseBooleanArray3 = sparseBooleanArray522;
                        }
                    } else {
                        i4 = i;
                        sparseBooleanArray3 = sparseBooleanArray522;
                        SQLiteDatabase sQLiteDatabase4 = wp7Var.getMessagesStorage().b;
                        Locale locale4 = Locale.US;
                        SQLitePreparedStatement executeFast2 = sQLiteDatabase4.executeFast("REPLACE INTO " + str6 + " VALUES(?, ?, ?, ?)");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, keyAt2);
                        executeFast2.bindInteger(2, valueAt ? 1 : 0);
                        executeFast2.bindLong(3, j7);
                        executeFast2.bindLong(4, j6);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    i = i4 + 1;
                    i622 = i3;
                    sparseBooleanArray522 = sparseBooleanArray3;
                }
                int i922 = i622;
                if (z) {
                    if (i922 == 0) {
                        j3 = j6;
                        j5 = j7;
                        wp7Var2 = wp7Var;
                        if (i722 != 0) {
                            i2 = i822;
                            tl7 tl7Var = new tl7(wp7Var2, j3, j5, i2, arrayList, (byte) 1);
                            arrayList = arrayList;
                            j4 = j5;
                            an.h3(tl7Var);
                        }
                    } else if (j6 == 0) {
                        a6d a6dVar = new a6d();
                        b3c b3cVar = new b3c();
                        wp7Var2 = wp7Var;
                        b3cVar.peer = wp7Var2.n1(j7);
                        a6dVar.peers.add(b3cVar);
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(wp7Var2.currentAccount);
                        final byte b = 3;
                        RequestDelegate requestDelegate = new RequestDelegate() { // from class: sl7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b) {
                                    case 0:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                                            an.h3(new tl7(wp7Var2, j7, tL_messages_peerDialogs.dialogs.size() != 0 ? tL_messages_peerDialogs.dialogs.get(0).unread_poll_votes_count : 0, j6, arrayList, (byte) 3));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tLObject != null) {
                                            an.h3(new jk7(wp7Var2, j7, j6, arrayList));
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
                                            an.h3(new tl7(wp7Var2, j7, j6, tL_messages_forumTopics.topics.size() != 0 ? tL_messages_forumTopics.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs2 = (TLRPC.TL_messages_peerDialogs) tLObject;
                                            an.h3(new tl7(wp7Var2, j7, tL_messages_peerDialogs2.dialogs.size() != 0 ? tL_messages_peerDialogs2.dialogs.get(0).unread_reactions_count : 0, j6, arrayList, (byte) 2));
                                            break;
                                        }
                                        break;
                                    case 4:
                                        if (tLObject != null) {
                                            slc slcVar = (slc) tLObject;
                                            an.h3(new tl7(wp7Var2, j7, j6, slcVar.dialogs.size() != 0 ? slcVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject;
                                            an.h3(new tl7(wp7Var2, j7, j6, tL_messages_forumTopics2.topics.size() != 0 ? tL_messages_forumTopics2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        arrayList = arrayList;
                        j5 = j7;
                        j3 = j6;
                        connectionsManager.sendRequest(a6dVar, requestDelegate);
                    } else {
                        wp7Var2 = wp7Var;
                        if (wp7Var2.F2(j7)) {
                            o6d o6dVar = new o6d();
                            o6dVar.ids.add(wp7Var2.n1(j6));
                            o6dVar.parent_peer = wp7Var2.n1(j7);
                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(wp7Var2.currentAccount);
                            final byte b2 = 4;
                            RequestDelegate requestDelegate2 = new RequestDelegate() { // from class: sl7
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                    switch (b2) {
                                        case 0:
                                            if (tLObject != null) {
                                                TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                                                an.h3(new tl7(wp7Var2, j7, tL_messages_peerDialogs.dialogs.size() != 0 ? tL_messages_peerDialogs.dialogs.get(0).unread_poll_votes_count : 0, j6, arrayList, (byte) 3));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (tLObject != null) {
                                                an.h3(new jk7(wp7Var2, j7, j6, arrayList));
                                                break;
                                            }
                                            break;
                                        case 2:
                                            if (tLObject != null) {
                                                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
                                                an.h3(new tl7(wp7Var2, j7, j6, tL_messages_forumTopics.topics.size() != 0 ? tL_messages_forumTopics.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                                break;
                                            }
                                            break;
                                        case 3:
                                            if (tLObject != null) {
                                                TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs2 = (TLRPC.TL_messages_peerDialogs) tLObject;
                                                an.h3(new tl7(wp7Var2, j7, tL_messages_peerDialogs2.dialogs.size() != 0 ? tL_messages_peerDialogs2.dialogs.get(0).unread_reactions_count : 0, j6, arrayList, (byte) 2));
                                                break;
                                            }
                                            break;
                                        case 4:
                                            if (tLObject != null) {
                                                slc slcVar = (slc) tLObject;
                                                an.h3(new tl7(wp7Var2, j7, j6, slcVar.dialogs.size() != 0 ? slcVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                                break;
                                            }
                                            break;
                                        default:
                                            if (tLObject != null) {
                                                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject;
                                                an.h3(new tl7(wp7Var2, j7, j6, tL_messages_forumTopics2.topics.size() != 0 ? tL_messages_forumTopics2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            arrayList = arrayList;
                            j5 = j7;
                            j3 = j6;
                            connectionsManager2.sendRequest(o6dVar, requestDelegate2);
                        } else {
                            j5d j5dVar = new j5d();
                            j5dVar.topics.add(Integer.valueOf((int) j6));
                            j5dVar.peer = wp7Var2.getMessagesController().n1(j7);
                            ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(wp7Var2.currentAccount);
                            final byte b3 = 5;
                            RequestDelegate requestDelegate3 = new RequestDelegate() { // from class: sl7
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                    switch (b3) {
                                        case 0:
                                            if (tLObject != null) {
                                                TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                                                an.h3(new tl7(wp7Var2, j7, tL_messages_peerDialogs.dialogs.size() != 0 ? tL_messages_peerDialogs.dialogs.get(0).unread_poll_votes_count : 0, j6, arrayList, (byte) 3));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (tLObject != null) {
                                                an.h3(new jk7(wp7Var2, j7, j6, arrayList));
                                                break;
                                            }
                                            break;
                                        case 2:
                                            if (tLObject != null) {
                                                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
                                                an.h3(new tl7(wp7Var2, j7, j6, tL_messages_forumTopics.topics.size() != 0 ? tL_messages_forumTopics.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                                break;
                                            }
                                            break;
                                        case 3:
                                            if (tLObject != null) {
                                                TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs2 = (TLRPC.TL_messages_peerDialogs) tLObject;
                                                an.h3(new tl7(wp7Var2, j7, tL_messages_peerDialogs2.dialogs.size() != 0 ? tL_messages_peerDialogs2.dialogs.get(0).unread_reactions_count : 0, j6, arrayList, (byte) 2));
                                                break;
                                            }
                                            break;
                                        case 4:
                                            if (tLObject != null) {
                                                slc slcVar = (slc) tLObject;
                                                an.h3(new tl7(wp7Var2, j7, j6, slcVar.dialogs.size() != 0 ? slcVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                                break;
                                            }
                                            break;
                                        default:
                                            if (tLObject != null) {
                                                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject;
                                                an.h3(new tl7(wp7Var2, j7, j6, tL_messages_forumTopics2.topics.size() != 0 ? tL_messages_forumTopics2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            arrayList = arrayList;
                            j5 = j7;
                            j3 = j6;
                            connectionsManager3.sendRequest(j5dVar, requestDelegate3);
                        }
                    }
                    j4 = j5;
                    i2 = i822;
                } else {
                    j3 = j6;
                    j4 = j7;
                    i2 = i822;
                    wp7Var2 = wp7Var;
                }
                if (z2) {
                    if (i922 == 0) {
                        if (i722 != 0) {
                            an.h3(new tl7(wp7Var2, j3, j4, i2, arrayList, (byte) 0));
                            return;
                        }
                        return;
                    }
                    if (j6 == 0) {
                        a6d a6dVar2 = new a6d();
                        b3c b3cVar2 = new b3c();
                        b3cVar2.peer = wp7Var2.n1(j4);
                        a6dVar2.peers.add(b3cVar2);
                        final byte b4 = 0;
                        final wp7 wp7Var4 = wp7Var2;
                        final long j8 = j4;
                        ConnectionsManager.getInstance(wp7Var2.currentAccount).sendRequest(a6dVar2, new RequestDelegate() { // from class: sl7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b4) {
                                    case 0:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                                            an.h3(new tl7(wp7Var4, j8, tL_messages_peerDialogs.dialogs.size() != 0 ? tL_messages_peerDialogs.dialogs.get(0).unread_poll_votes_count : 0, j3, arrayList, (byte) 3));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tLObject != null) {
                                            an.h3(new jk7(wp7Var4, j8, j3, arrayList));
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
                                            an.h3(new tl7(wp7Var4, j8, j3, tL_messages_forumTopics.topics.size() != 0 ? tL_messages_forumTopics.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs2 = (TLRPC.TL_messages_peerDialogs) tLObject;
                                            an.h3(new tl7(wp7Var4, j8, tL_messages_peerDialogs2.dialogs.size() != 0 ? tL_messages_peerDialogs2.dialogs.get(0).unread_reactions_count : 0, j3, arrayList, (byte) 2));
                                            break;
                                        }
                                        break;
                                    case 4:
                                        if (tLObject != null) {
                                            slc slcVar = (slc) tLObject;
                                            an.h3(new tl7(wp7Var4, j8, j3, slcVar.dialogs.size() != 0 ? slcVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject;
                                            an.h3(new tl7(wp7Var4, j8, j3, tL_messages_forumTopics2.topics.size() != 0 ? tL_messages_forumTopics2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    final long j9 = j4;
                    if (wp7Var2.F2(j9)) {
                        o6d o6dVar2 = new o6d();
                        o6dVar2.ids.add(wp7Var2.n1(j3));
                        o6dVar2.parent_peer = wp7Var2.n1(j9);
                        final wp7 wp7Var5 = wp7Var2;
                        final byte b5 = 1;
                        ConnectionsManager.getInstance(wp7Var2.currentAccount).sendRequest(o6dVar2, new RequestDelegate() { // from class: sl7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b5) {
                                    case 0:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                                            an.h3(new tl7(wp7Var5, j9, tL_messages_peerDialogs.dialogs.size() != 0 ? tL_messages_peerDialogs.dialogs.get(0).unread_poll_votes_count : 0, j3, arrayList, (byte) 3));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tLObject != null) {
                                            an.h3(new jk7(wp7Var5, j9, j3, arrayList));
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
                                            an.h3(new tl7(wp7Var5, j9, j3, tL_messages_forumTopics.topics.size() != 0 ? tL_messages_forumTopics.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs2 = (TLRPC.TL_messages_peerDialogs) tLObject;
                                            an.h3(new tl7(wp7Var5, j9, tL_messages_peerDialogs2.dialogs.size() != 0 ? tL_messages_peerDialogs2.dialogs.get(0).unread_reactions_count : 0, j3, arrayList, (byte) 2));
                                            break;
                                        }
                                        break;
                                    case 4:
                                        if (tLObject != null) {
                                            slc slcVar = (slc) tLObject;
                                            an.h3(new tl7(wp7Var5, j9, j3, slcVar.dialogs.size() != 0 ? slcVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject;
                                            an.h3(new tl7(wp7Var5, j9, j3, tL_messages_forumTopics2.topics.size() != 0 ? tL_messages_forumTopics2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    j5d j5dVar2 = new j5d();
                    j5dVar2.topics.add(Integer.valueOf((int) j3));
                    j5dVar2.peer = wp7Var2.getMessagesController().n1(j9);
                    final wp7 wp7Var6 = wp7Var2;
                    final byte b6 = 2;
                    ConnectionsManager.getInstance(wp7Var2.currentAccount).sendRequest(j5dVar2, new RequestDelegate() { // from class: sl7
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (b6) {
                                case 0:
                                    if (tLObject != null) {
                                        TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                                        an.h3(new tl7(wp7Var6, j9, tL_messages_peerDialogs.dialogs.size() != 0 ? tL_messages_peerDialogs.dialogs.get(0).unread_poll_votes_count : 0, j3, arrayList, (byte) 3));
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (tLObject != null) {
                                        an.h3(new jk7(wp7Var6, j9, j3, arrayList));
                                        break;
                                    }
                                    break;
                                case 2:
                                    if (tLObject != null) {
                                        TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
                                        an.h3(new tl7(wp7Var6, j9, j3, tL_messages_forumTopics.topics.size() != 0 ? tL_messages_forumTopics.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                        break;
                                    }
                                    break;
                                case 3:
                                    if (tLObject != null) {
                                        TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs2 = (TLRPC.TL_messages_peerDialogs) tLObject;
                                        an.h3(new tl7(wp7Var6, j9, tL_messages_peerDialogs2.dialogs.size() != 0 ? tL_messages_peerDialogs2.dialogs.get(0).unread_reactions_count : 0, j3, arrayList, (byte) 2));
                                        break;
                                    }
                                    break;
                                case 4:
                                    if (tLObject != null) {
                                        slc slcVar = (slc) tLObject;
                                        an.h3(new tl7(wp7Var6, j9, j3, slcVar.dialogs.size() != 0 ? slcVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                        break;
                                    }
                                    break;
                                default:
                                    if (tLObject != null) {
                                        TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject;
                                        an.h3(new tl7(wp7Var6, j9, j3, tL_messages_forumTopics2.topics.size() != 0 ? tL_messages_forumTopics2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final xo7 N0(long j) {
        xo7 xo7Var;
        ixc ixcVar;
        if (this.W4 == null) {
            this.W4 = new HashMap();
        }
        boolean p = getUserConfig().p();
        if (this.W4.containsKey(Long.valueOf(j))) {
            xo7Var = (xo7) this.W4.get(Long.valueOf(j));
            if (xo7Var == null || xo7Var.a == p) {
                return xo7Var;
            }
        } else {
            xo7Var = null;
        }
        if (j > 0) {
            awc awcVar = new awc();
            awcVar.bot = s1(j);
            ixcVar = awcVar;
        } else {
            ixc ixcVar2 = new ixc();
            if (j != 0) {
                ixcVar2.channel = j1(-j);
            }
            ixcVar = ixcVar2;
        }
        this.W4.put(Long.valueOf(j), null);
        getConnectionsManager().sendRequest(ixcVar, new q47(this, p, j, (byte) 1));
        return xo7Var;
    }

    public final String N1(TLRPC.Reaction reaction) {
        TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags;
        boolean z;
        dv6 dv6Var = this.Y4;
        if (dv6Var == null || (tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) dv6Var.f(0L)) == null) {
            return null;
        }
        for (int i = 0; i < tL_messages_savedReactionsTags.tags.size(); i++) {
            TLRPC.Reaction reaction2 = tL_messages_savedReactionsTags.tags.get(i).reaction;
            Paint paint = ll9.T;
            if (reaction instanceof TLRPC.TL_reactionEmoji) {
                if (reaction2 instanceof TLRPC.TL_reactionEmoji) {
                    z = TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, ((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                }
                z = false;
            } else {
                if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id) {
                    z = true;
                }
                z = false;
            }
            if (z) {
                return tL_messages_savedReactionsTags.tags.get(i).title;
            }
        }
        return null;
    }

    public final boolean N2() {
        if (c2(getUserConfig().e()) == null) {
            return false;
        }
        return !r2.sponsored_enabled;
    }

    public final void N3(e eVar, TLRPC.User user, String str, int i, e31 e31Var, boolean z, boolean z2) {
        if (user == null) {
            return;
        }
        boolean[] zArr = {false};
        if (e31Var != null) {
            e31Var.b = new ip1(zArr, (byte) 6);
            e31Var.d();
        }
        TL_bots.BotInfo[] botInfoArr = {r1};
        wl7 wl7Var = new wl7(this, eVar, e31Var, zArr, user, str, z, z2, botInfoArr);
        c57 mediaDataController = getMediaDataController();
        long j = user.id;
        TL_bots.BotInfo botInfo = (TL_bots.BotInfo) mediaDataController.B1.get(j + "_" + j);
        if (user.bot_has_main_app) {
            wl7Var.run();
        } else {
            if (botInfo != null) {
                wl7Var.run();
                return;
            }
            c57 mediaDataController2 = getMediaDataController();
            long j2 = user.id;
            mediaDataController2.K0(j2, j2, false, i, new xl7(this, zArr, botInfoArr, user, i, wl7Var));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean N4(String str, SparseIntArray sparseIntArray, SharedPreferences.Editor editor, ArrayList arrayList) {
        char c;
        StringBuilder sb = new StringBuilder();
        sparseIntArray.clear();
        int i = 0;
        while (true) {
            int i2 = 1;
            if (i >= arrayList.size()) {
                int length = sb.length();
                SharedPreferences sharedPreferences = this.d4;
                if (length <= 0) {
                    editor.remove(str);
                    return sharedPreferences.getString(str, null) != null;
                }
                String sb2 = sb.toString();
                boolean z = !sb2.equals(sharedPreferences.getString(str, null));
                editor.putString(str, sb2);
                return z;
            }
            String str2 = arrayList.get(i) instanceof TLRPC.TL_jsonString ? ((TLRPC.TL_jsonString) arrayList.get(i)).value : null;
            if (str2 != null) {
                switch (str2.hashCode()) {
                    case -2145993328:
                        if (str2.equals("animated_userpics")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case -2080028929:
                        if (str2.equals("infinite_reactions")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case -2022719725:
                        if (str2.equals("stories__caption")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1975141450:
                        if (str2.equals("away_message")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1953490480:
                        if (str2.equals("business_hours")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1952597715:
                        if (str2.equals("business_intro")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1949982086:
                        if (str2.equals("business_links")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1924078036:
                        if (str2.equals("stories__quality")) {
                            c = 7;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1919626711:
                        if (str2.equals("stories__save_stories_to_gallery")) {
                            c = '\b';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1884266413:
                        if (str2.equals("stories")) {
                            c = '\t';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1833928446:
                        if (str2.equals("effects")) {
                            c = '\n';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1777612460:
                        if (str2.equals("business_location")) {
                            c = 11;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1761847571:
                        if (str2.equals("peer_colors")) {
                            c = '\f';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1755514268:
                        if (str2.equals("voice_to_text")) {
                            c = '\r';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1529105743:
                        if (str2.equals("wallpapers")) {
                            c = 14;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1516580016:
                        if (str2.equals("message_privacy")) {
                            c = 15;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1425144150:
                        if (str2.equals("animated_emoji")) {
                            c = 16;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1225497630:
                        if (str2.equals("translations")) {
                            c = 17;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1146830912:
                        if (str2.equals("business")) {
                            c = 18;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1040323278:
                        if (str2.equals("no_ads")) {
                            c = 19;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1023650261:
                        if (str2.equals("more_upload")) {
                            c = 20;
                            break;
                        }
                        c = 65535;
                        break;
                    case -969043445:
                        if (str2.equals("emoji_status")) {
                            c = 21;
                            break;
                        }
                        c = 65535;
                        break;
                    case -730864243:
                        if (str2.equals("profile_badge")) {
                            c = 22;
                            break;
                        }
                        c = 65535;
                        break;
                    case -448825858:
                        if (str2.equals("faster_download")) {
                            c = 23;
                            break;
                        }
                        c = 65535;
                        break;
                    case -294265343:
                        if (str2.equals("greeting_message")) {
                            c = 24;
                            break;
                        }
                        c = 65535;
                        break;
                    case -165039170:
                        if (str2.equals("premium_stickers")) {
                            c = 25;
                            break;
                        }
                        c = 65535;
                        break;
                    case -96210874:
                        if (str2.equals("double_limits")) {
                            c = 26;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3565638:
                        if (str2.equals("todo")) {
                            c = 27;
                            break;
                        }
                        c = 65535;
                        break;
                    case 98352451:
                        if (str2.equals("gifts")) {
                            c = 28;
                            break;
                        }
                        c = 65535;
                        break;
                    case 110781770:
                        if (str2.equals("folder_tags")) {
                            c = 29;
                            break;
                        }
                        c = 65535;
                        break;
                    case 234735554:
                        if (str2.equals("stories__expiration_durations")) {
                            c = 30;
                            break;
                        }
                        c = 65535;
                        break;
                    case 388416338:
                        if (str2.equals("stories__stealth_mode")) {
                            c = 31;
                            break;
                        }
                        c = 65535;
                        break;
                    case 480338102:
                        if (str2.equals("quick_replies")) {
                            c = ' ';
                            break;
                        }
                        c = 65535;
                        break;
                    case 622623867:
                        if (str2.equals("ai_compose")) {
                            c = '!';
                            break;
                        }
                        c = 65535;
                        break;
                    case 629542059:
                        if (str2.equals("business_bots")) {
                            c = '\"';
                            break;
                        }
                        c = 65535;
                        break;
                    case 705083174:
                        if (str2.equals("stories__priority_order")) {
                            c = '#';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1054743185:
                        if (str2.equals("pm_noforwards")) {
                            c = '$';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1080006662:
                        if (str2.equals("stories__links_and_formatting")) {
                            c = '%';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1219849581:
                        if (str2.equals("advanced_chat_management")) {
                            c = '&';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1438966047:
                        if (str2.equals("stories__permanent_views_history")) {
                            c = '\'';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1488814760:
                        if (str2.equals("rich_formatting")) {
                            c = '(';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1537309393:
                        if (str2.equals("saved_tags")) {
                            c = ')';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1832801148:
                        if (str2.equals("app_icons")) {
                            c = '*';
                            break;
                        }
                        c = 65535;
                        break;
                    case 2013274756:
                        if (str2.equals("last_seen")) {
                            c = '+';
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                switch (c) {
                    case 0:
                        i2 = 7;
                        break;
                    case 1:
                        i2 = 4;
                        break;
                    case 2:
                        i2 = 21;
                        break;
                    case 3:
                        i2 = 33;
                        break;
                    case 4:
                        i2 = 30;
                        break;
                    case 5:
                        i2 = 36;
                        break;
                    case 6:
                        i2 = 37;
                        break;
                    case 7:
                        i2 = 25;
                        break;
                    case '\b':
                        i2 = 18;
                        break;
                    case '\t':
                        i2 = 14;
                        break;
                    case '\n':
                        i2 = 38;
                        break;
                    case 11:
                        i2 = 29;
                        break;
                    case '\f':
                        i2 = 23;
                        break;
                    case '\r':
                        i2 = 8;
                        break;
                    case 14:
                        i2 = 22;
                        break;
                    case 15:
                        i2 = 27;
                        break;
                    case 16:
                        i2 = 11;
                        break;
                    case 17:
                        i2 = 13;
                        break;
                    case 18:
                        i2 = 28;
                        break;
                    case 19:
                        i2 = 3;
                        break;
                    case 20:
                        break;
                    case 21:
                        i2 = 12;
                        break;
                    case 22:
                        i2 = 6;
                        break;
                    case 23:
                        i2 = 2;
                        break;
                    case 24:
                        i2 = 32;
                        break;
                    case 25:
                        i2 = 5;
                        break;
                    case 26:
                        i2 = 0;
                        break;
                    case 27:
                        i2 = 39;
                        break;
                    case 28:
                        i2 = 40;
                        break;
                    case 29:
                        i2 = 35;
                        break;
                    case q28.S /* 30 */:
                        i2 = 17;
                        break;
                    case 31:
                        i2 = 15;
                        break;
                    case ' ':
                        i2 = 31;
                        break;
                    case '!':
                        i2 = 42;
                        break;
                    case '\"':
                        i2 = 34;
                        break;
                    case '#':
                        i2 = 20;
                        break;
                    case '$':
                        i2 = 41;
                        break;
                    case '%':
                        i2 = 19;
                        break;
                    case '&':
                        i2 = 9;
                        break;
                    case '\'':
                        i2 = 16;
                        break;
                    case '(':
                        i2 = 43;
                        break;
                    case ')':
                        i2 = 24;
                        break;
                    case '*':
                        i2 = 10;
                        break;
                    case '+':
                        i2 = 26;
                        break;
                    default:
                        i2 = -1;
                        break;
                }
                if (i2 >= 0) {
                    sparseIntArray.put(i2, i);
                    if (sb.length() > 0) {
                        sb.append('_');
                    }
                    sb.append(i2);
                }
            }
            i++;
        }
    }

    public final boolean N5(long j, kl9 kl9Var, boolean z) {
        if (this.Y4 == null) {
            return false;
        }
        int i = 0;
        boolean z2 = false;
        while (i < 2) {
            long j2 = i == 0 ? 0L : j;
            if (i != 1 || j2 != 0) {
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) this.Y4.f(j2);
                if (tL_messages_savedReactionsTags == null) {
                    if (j2 != 0) {
                        dv6 dv6Var = this.Y4;
                        tL_messages_savedReactionsTags = new TLRPC.TL_messages_savedReactionsTags();
                        dv6Var.k(j2, tL_messages_savedReactionsTags);
                    }
                }
                int i2 = 0;
                boolean z3 = false;
                while (i2 < tL_messages_savedReactionsTags.tags.size()) {
                    TLRPC.TL_savedReactionTag tL_savedReactionTag = tL_messages_savedReactionsTags.tags.get(i2);
                    if (kl9Var.f(tL_savedReactionTag.reaction)) {
                        int i3 = tL_savedReactionTag.count;
                        int max = Math.max(0, (z ? 1 : -1) + i3);
                        tL_savedReactionTag.count = max;
                        if (max <= 0) {
                            tL_messages_savedReactionsTags.tags.remove(i2);
                            i2--;
                        } else if (max == i3) {
                            z3 = true;
                        }
                        z2 = true;
                        z3 = true;
                    }
                    i2++;
                }
                if (!z3 && z) {
                    TLRPC.TL_savedReactionTag tL_savedReactionTag2 = new TLRPC.TL_savedReactionTag();
                    tL_savedReactionTag2.reaction = kl9Var.g();
                    tL_savedReactionTag2.count = 1;
                    tL_messages_savedReactionsTags.tags.add(tL_savedReactionTag2);
                    z2 = true;
                }
            }
            i++;
        }
        return z2;
    }

    public final void O() {
        a03 contactsController = getContactsController();
        contactsController.c0.clear();
        contactsController.d0.clear();
        contactsController.e0.clear();
        contactsController.i0.clear();
        contactsController.j0.clear();
        contactsController.k0.clear();
        contactsController.m0.clear();
        contactsController.l0.clear();
        contactsController.n0.clear();
        contactsController.x.clear();
        contactsController.o0.clear();
        contactsController.p0.clear();
        contactsController.f0.clear();
        contactsController.g0.clear();
        contactsController.h0.clear();
        byte b = 0;
        contactsController.b = false;
        contactsController.e = false;
        contactsController.n = false;
        contactsController.h = false;
        contactsController.r = false;
        contactsController.w = "";
        contactsController.J = (byte) 0;
        contactsController.K = (byte) 0;
        contactsController.L = 0;
        Arrays.fill(contactsController.M, 0);
        contactsController.N = null;
        contactsController.O = null;
        contactsController.P = null;
        contactsController.Q = null;
        contactsController.R = null;
        contactsController.S = null;
        contactsController.T = null;
        contactsController.Y = null;
        contactsController.Z = null;
        contactsController.U = null;
        contactsController.V = null;
        Utilities.e.b(new fz2(contactsController, (byte) 4));
        MediaController.x().j();
        o48 notificationsController = getNotificationsController();
        notificationsController.w.clear();
        notificationsController.x.clear();
        notificationsController.U = false;
        byte b2 = 2;
        o48.o0.b(new c48(notificationsController, b2));
        xoa sendMessagesHelper = getSendMessagesHelper();
        sendMessagesHelper.a.clear();
        sendMessagesHelper.b.clear();
        sendMessagesHelper.c.clear();
        sendMessagesHelper.d.clear();
        sendMessagesHelper.f.b();
        sendMessagesHelper.e.clear();
        sendMessagesHelper.h.b();
        sendMessagesHelper.n.clear();
        sendMessagesHelper.r.clear();
        sendMessagesHelper.w.clear();
        sendMessagesHelper.y.clear();
        sendMessagesHelper.H.b();
        sendMessagesHelper.I.clear();
        sendMessagesHelper.J.clear();
        sendMessagesHelper.K.o();
        uea secretChatHelper = getSecretChatHelper();
        secretChatHelper.a.clear();
        secretChatHelper.e.clear();
        secretChatHelper.b.clear();
        secretChatHelper.c.clear();
        secretChatHelper.d.clear();
        secretChatHelper.f.clear();
        secretChatHelper.h.clear();
        secretChatHelper.n = false;
        jq6 locationController = getLocationController();
        locationController.M.clear();
        locationController.N.b();
        locationController.c.b();
        locationController.K.b();
        locationController.d.b();
        jq6.s();
        Utilities.d.b(new aq6(locationController, b2));
        c57 mediaDataController = getMediaDataController();
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = mediaDataController.j0;
            if (i >= arrayListArr.length) {
                break;
            }
            ArrayList arrayList = arrayListArr[i];
            if (arrayList != null) {
                arrayList.clear();
            }
            mediaDataController.k0[i] = false;
            mediaDataController.l0[i] = false;
            i++;
        }
        for (int i2 = 0; i2 < 4; i2++) {
            mediaDataController.b0[i2] = 0;
            mediaDataController.c0[i2] = 0;
            mediaDataController.K[i2].clear();
            mediaDataController.Z[i2] = false;
            mediaDataController.a0[i2] = false;
        }
        mediaDataController.t1.b();
        int[] iArr = mediaDataController.u0;
        iArr[0] = 0;
        long[] jArr = mediaDataController.t0;
        jArr[0] = 0;
        byte b3 = 1;
        iArr[1] = 0;
        jArr[1] = 0;
        mediaDataController.h0.clear();
        mediaDataController.i0.clear();
        mediaDataController.g0.b();
        mediaDataController.x0[0].b();
        mediaDataController.w0[0].clear();
        mediaDataController.x0[1].b();
        mediaDataController.w0[1].clear();
        mediaDataController.y0[0].clear();
        mediaDataController.y0[1].clear();
        mediaDataController.m0.clear();
        mediaDataController.M.b();
        mediaDataController.N.b();
        mediaDataController.R.clear();
        mediaDataController.U.clear();
        mediaDataController.V.b();
        mediaDataController.W.clear();
        boolean[] zArr = mediaDataController.A0;
        zArr[0] = false;
        boolean[] zArr2 = mediaDataController.B0;
        zArr2[0] = false;
        zArr[1] = false;
        zArr2[1] = false;
        mediaDataController.n0 = false;
        mediaDataController.o0 = false;
        mediaDataController.F1.clear();
        if (Build.VERSION.SDK_INT >= 25) {
            Utilities.e.b(new i07(b3));
        }
        mediaDataController.e0.clear();
        mediaDataController.r1 = false;
        mediaDataController.q1 = false;
        mediaDataController.m1.clear();
        mediaDataController.n1.clear();
        mediaDataController.o1.clear();
        mediaDataController.p1.clear();
        an.h3(new b27(mediaDataController, (byte) 5));
        mediaDataController.x1.b();
        mediaDataController.y1.b();
        mediaDataController.z1.edit().clear().apply();
        mediaDataController.u1.b();
        mediaDataController.l().edit().clear().apply();
        mediaDataController.B1.clear();
        mediaDataController.D1.clear();
        mediaDataController.E1.b();
        getColorPalette().a();
        this.o4.i();
        J1().a();
        c cVar = c.U[this.currentAccount];
        if (cVar != null) {
            ff5.A(cVar.N);
            cVar.K.clear();
            cVar.R.clear();
            WalletEngine2 walletEngine2 = cVar.b;
            if (walletEngine2 != null) {
                walletEngine2.close();
                cVar.b = null;
                cVar.d = null;
            }
            le5 le5Var = cVar.o;
            if (le5Var != null) {
                le5Var.b();
            }
            int i3 = cVar.a;
            if (cVar.D >= 0) {
                ConnectionsManager.getInstance(i3).cancelRequest(cVar.D, true);
                cVar.D = -1;
            }
            if (cVar.E >= 0) {
                ConnectionsManager.getInstance(i3).cancelRequest(cVar.E, true);
                cVar.E = -1;
            }
            if (cVar.F >= 0) {
                ConnectionsManager.getInstance(i3).cancelRequest(cVar.F, true);
                cVar.F = -1;
            }
            cVar.y0();
            cVar.H.clear();
            pf5 pf5Var = cVar.t;
            if (pf5Var != null) {
                pf5Var.h();
                cVar.t = null;
            }
            an.r(cVar.I);
            an.r(cVar.J);
            synchronized (c.class) {
                if (c.U[cVar.a] == cVar) {
                    c.U[cVar.a] = null;
                }
            }
        }
        int i4 = this.currentAccount;
        bf5 bf5Var = bf5.y[i4];
        if (bf5Var != null) {
            int i5 = bf5Var.a;
            if (bf5Var.e >= 0) {
                ConnectionsManager.getInstance(i5).cancelRequest(bf5Var.e, true);
                bf5Var.e = -1;
            }
            bf5Var.b();
            an.r(bf5Var.h);
            an.r(bf5Var.i);
            bf5Var.g = -1;
            bf5Var.f = null;
            bf5Var.r();
            bf5Var.m = -1L;
            bf5Var.j = 0;
            bf5Var.l = false;
            bf5Var.b = null;
            bf5Var.c = 0L;
            bf5Var.d = 0L;
            bf5Var.k = 0;
            bf5Var.v.clear();
            bf5.m(i5).edit().clear().apply();
        }
        bf5.m(i4).edit().clear().apply();
        nob nobVar = this.j0;
        if (nobVar != null) {
            nobVar.p();
        }
        sbe sbeVar = this.l0;
        if (sbeVar != null) {
            sbeVar.a();
        }
        Utilities.d.b(new y2b(d3b.n(this.currentAccount), b));
        this.s3 = false;
        yp3.J4[this.currentAccount] = false;
        this.c4.edit().clear().commit();
        this.e4.edit().putLong("lastGifLoadTime", 0L).putLong("lastStickersLoadTime", 0L).putLong("lastStickersLoadTimeMask", 0L).putLong("lastStickersLoadTimeFavs", 0L).commit();
        cz6.i(this.d4.edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("gifhint"), "reminderhint", "soundHint", "dcDomainName2", "webFileDatacenterId").remove("themehint").remove("showFiltersTooltip").remove("transcribeButtonPressed").commit();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("shortcut_widget", 0);
        SharedPreferences.Editor editor = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        AppWidgetManager appWidgetManager = null;
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            if (key.startsWith("account") && ((Integer) entry.getValue()).intValue() == this.currentAccount) {
                Integer z = Utilities.z(key);
                int intValue = z.intValue();
                if (editor == null) {
                    editor = sharedPreferences.edit();
                    appWidgetManager = AppWidgetManager.getInstance(a.b);
                }
                editor.putBoolean("deleted" + intValue, true);
                if (sharedPreferences.getInt(TeXSymbolParser.TYPE_ATTR + intValue, 0) == 0) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(z);
                } else {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(z);
                }
            }
        }
        if (editor != null) {
            editor.commit();
        }
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                ChatsWidgetProvider.a(a.b, appWidgetManager, ((Integer) arrayList2.get(i6)).intValue());
            }
        }
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                ContactsWidgetProvider.a(a.b, appWidgetManager, ((Integer) arrayList3.get(i7)).intValue());
            }
        }
        this.H1.b();
        this.I1.b();
        this.J1.b();
        this.K1.b();
        this.L1.b();
        this.B1.clear();
        this.C1.b();
        this.D1.clear();
        this.E1.b();
        this.F1.clear();
        this.G1.b();
        this.y1.b();
        this.z1.b();
        this.A1.b();
        this.W.b();
        this.U.clear();
        this.m2.clear();
        this.V.clear();
        this.r.b();
        this.g1.b();
        this.h1.b();
        this.h.clear();
        this.r1.clear();
        this.j1.b();
        this.w.clear();
        this.x.b();
        this.Q4.clear();
        this.P4.clear();
        this.S4.b();
        this.R4.clear();
        this.n.clear();
        this.x1.clear();
        this.F0.b();
        this.G0.b();
        this.H0 = 0;
        this.I.clear();
        this.H.clear();
        this.w4.clear();
        this.v4.clear();
        this.y.clear();
        this.R = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.S = false;
        this.T.clear();
        this.J.clear();
        this.K.clear();
        this.L.clear();
        this.M.clear();
        this.P.clear();
        this.N.clear();
        this.O.clear();
        this.a0.clear();
        this.Y.b();
        this.v1.b();
        this.w1.clear();
        this.d.clear();
        this.e.clear();
        this.Q2 = null;
        this.b5.b();
        this.c5.clear();
        this.b.clear();
        this.X.b();
        this.Z.clear();
        this.b0.clear();
        this.c0.b();
        this.d0.b();
        this.f0.clear();
        this.p0.b();
        this.z0.b();
        this.A0.b();
        this.h0 = 0;
        cp7[] cp7VarArr = this.Q;
        cp7VarArr[1] = null;
        cp7VarArr[0] = null;
        this.L0.clear();
        this.O0.clear();
        this.P0 = false;
        this.R0.clear();
        this.Q0 = false;
        this.f4 = false;
        Utilities.d.b(new in7(this, (byte) 15));
        this.s0.clear();
        this.t0.clear();
        this.u0.clear();
        this.C0.clear();
        int i8 = 0;
        while (true) {
            dv6[] dv6VarArr = this.e0;
            if (i8 >= dv6VarArr.length) {
                break;
            }
            dv6 dv6Var = dv6VarArr[i8];
            if (dv6Var != null) {
                dv6Var.b();
            }
            i8++;
        }
        this.m1.clear();
        this.n1.clear();
        this.o1.clear();
        this.M1.b();
        this.q1.clear();
        this.s1.clear();
        this.t1.clear();
        this.u1.clear();
        this.W1 = false;
        this.X1.clear();
        this.Y1.clear();
        this.Z1.clear();
        this.a2.clear();
        this.C2 = false;
        this.D2 = 0;
        this.r2 = 0;
        this.s2 = false;
        this.b2 = false;
        this.S1 = 0;
        this.T1 = null;
        this.U1 = null;
        this.R1 = false;
        this.B0 = false;
        this.D0 = -1;
        this.E0 = false;
        this.g2 = false;
        this.f2 = false;
        this.j2 = false;
        this.H2 = 0L;
        this.K2 = false;
        this.h2 = false;
        this.e2 = true;
        this.L2 = null;
        this.O2 = null;
        this.P2 = null;
        this.N2.clear();
        this.W0.b();
        this.I2 = 0;
        this.J2 = (byte) 0;
        Utilities.d.b(new in7(this, (byte) 16));
        if (this.V1 != null) {
            Utilities.d.a(this.V1);
            this.V1 = null;
        }
        h();
        an.h3(new in7(this, (byte) 17));
    }

    public final TLRPC.Chat O0(Long l) {
        return (TLRPC.Chat) this.b.get(l);
    }

    public final TLRPC.TL_channels_sendAsPeers O1(long j) {
        return P1(j, false);
    }

    public final void O3(String str, final e eVar, final int i, final e31 e31Var) {
        TLRPC.Chat chat;
        TLRPC.User user;
        if (str == null || eVar == null) {
            return;
        }
        TLObject g2 = g2(str);
        if (g2 instanceof TLRPC.User) {
            user = (TLRPC.User) g2;
            if (!user.min) {
                chat = null;
            }
            user = null;
            chat = null;
        } else {
            if (g2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat2 = (TLRPC.Chat) g2;
                if (!chat2.min) {
                    chat = chat2;
                    user = null;
                }
            }
            user = null;
            chat = null;
        }
        if (user != null) {
            P3(user, null, eVar, i);
            return;
        }
        if (chat != null) {
            P3(null, chat, eVar, 1);
            return;
        }
        if (eVar.getParentActivity() != null) {
            final df[] dfVarArr = {new df(3, null, eVar.getParentActivity())};
            final boolean[] zArr = {false};
            getMessagesController().e2().a(str, null, new ege() { // from class: vl7
                @Override // ege
                public final void a(Object obj) {
                    Long l = (Long) obj;
                    e31 e31Var2 = e31Var;
                    df[] dfVarArr2 = dfVarArr;
                    try {
                        if (e31Var2 != null) {
                            e31Var2.b();
                        } else {
                            dfVarArr2[0].dismiss();
                        }
                    } catch (Exception unused) {
                    }
                    dfVarArr2[0] = null;
                    e eVar2 = eVar;
                    eVar2.setVisibleDialog(null);
                    if (zArr[0]) {
                        return;
                    }
                    if (l != null) {
                        long longValue = l.longValue();
                        wp7 wp7Var = wp7.this;
                        if (longValue < 0) {
                            wp7Var.P3(null, wp7Var.O0(Long.valueOf(-l.longValue())), eVar2, 1);
                            return;
                        } else {
                            wp7Var.P3(wp7Var.b2(l), null, eVar2, i);
                            return;
                        }
                    }
                    if (eVar2.getParentActivity() != null) {
                        try {
                            if (eVar2 instanceof qx1) {
                                ((qx1) eVar2).ec();
                            }
                            w51.b0(eVar2).t(oo6.M0(2131747703, null), null).j();
                        } catch (Exception e) {
                            lk4.g(e, true);
                        }
                    }
                }
            });
            if (e31Var == null) {
                an.i3(new pt6((Object) dfVarArr, (Object) zArr, (Object) eVar, (byte) 26), 500L);
            } else {
                e31Var.b = new ip1(zArr, (byte) 5);
                e31Var.d();
            }
        }
    }

    public final void O4(long j, TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags) {
        getMessagesStorage().a.b(new xo6((Object) this, j, (Object) tL_messages_savedReactionsTags, (byte) 8));
    }

    public final void O5() {
        byte b;
        long j;
        int i;
        long j2;
        long j3;
        byte b2;
        int i2;
        dv6 dv6Var;
        int i3;
        long currentTimeMillis = System.currentTimeMillis();
        int i4 = 0;
        G(false);
        ArrayList arrayList = this.P1;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList2 = this.N1;
        int size = arrayList2.size();
        int i5 = 0;
        while (true) {
            b = 1;
            if (i5 >= size) {
                break;
            }
            pp7 pp7Var = (pp7) arrayList2.get(i5);
            if (pp7Var.f <= elapsedRealtime) {
                P(pp7Var);
                arrayList2.remove(i5);
                this.O1.l(pp7Var.a);
                i5--;
                size--;
            }
            i5++;
        }
        int size2 = arrayList.size();
        int i6 = 0;
        while (i6 < size2) {
            pp7 pp7Var2 = (pp7) arrayList.get(i6);
            if (pp7Var2.f <= elapsedRealtime) {
                P(pp7Var2);
                arrayList.remove(i6);
                this.Q1.remove(pp7Var2.a + "_" + pp7Var2.b);
                i6 += -1;
                size2 += -1;
            }
            i6++;
        }
        d3b n = d3b.n(this.currentAccount);
        if (n.getUserConfig().o()) {
            f3b f3bVar = n.R;
            if (!f3bVar.c || !f3bVar.b.isEmpty()) {
                f3bVar.l();
            }
            if (n.x) {
                int currentTime = n.getConnectionsManager().getCurrentTime();
                if (!n.f.isEmpty() && !n.y && currentTime >= n.s && currentTime >= n.w) {
                    n.m();
                }
                TL_account.simBindState simbindstate = n.c;
                if (n.r() && n.e() && (i3 = simbindstate.next_check) != 0 && (simbindstate.flags & 256) != 0 && currentTime >= i3 && n.r != i3) {
                    n.r = i3;
                    n.D();
                    n.d("daily", true);
                }
            } else {
                n.x = true;
                an.h3(new i07((byte) 26));
                n.v("launch: " + g3b.e(a.b) + " primary=" + n.r() + " frozen=" + n.a + " state=" + d3b.g(n.c));
                if (n.r()) {
                    n.d("launch", n.a || n.p());
                } else {
                    TL_account.simBindState simbindstate2 = n.c;
                    if (n.getMessagesController().r4.B.f || n.a || (simbindstate2 != null && (simbindstate2.required || simbindstate2.restricted || simbindstate2.limited))) {
                        n.u(null);
                    }
                }
            }
        }
        if (n.a) {
            return;
        }
        byte b3 = 2;
        long j4 = 1000;
        long j5 = 0;
        if (getUserConfig().o()) {
            if (this.f4 || getConnectionsManager().getPauseTime() != 0 || !a.w || a.I) {
                if (this.J2 != 2 && !this.K2 && Math.abs(System.currentTimeMillis() - getConnectionsManager().getPauseTime()) >= 2000) {
                    this.J2 = (byte) 2;
                    if (this.I2 != 0) {
                        getConnectionsManager().cancelRequest(this.I2, true);
                    }
                    ytc ytcVar = new ytc();
                    ytcVar.offline = true;
                    this.I2 = getConnectionsManager().sendRequest(ytcVar, new ak7(this, (byte) 9));
                }
            } else if (a.K != 0 && Math.abs(a.K - System.currentTimeMillis()) > 1000 && this.J2 != 1 && (this.H2 == 0 || Math.abs(System.currentTimeMillis() - this.H2) >= 55000 || this.K2)) {
                this.J2 = (byte) 1;
                if (this.I2 != 0) {
                    getConnectionsManager().cancelRequest(this.I2, true);
                }
                ytc ytcVar2 = new ytc();
                ytcVar2.offline = false;
                this.I2 = getConnectionsManager().sendRequest(ytcVar2, new ak7(this, (byte) 8));
            }
            if (this.S0.m() != 0) {
                for (int i7 = 0; i7 < this.S0.m(); i7++) {
                    long j6 = this.S0.j(i7);
                    if (Math.abs(currentTimeMillis - this.T0.valueAt(i7)) >= 1500) {
                        if (z31.a) {
                            lk4.b("QUEUE CHANNEL " + j6 + " UPDATES WAIT TIMEOUT - CHECK QUEUE");
                        }
                        W3(0, j6);
                    }
                }
            }
            for (int i8 = 0; i8 < 3; i8++) {
                if (a2(i8) != 0 && Math.abs(currentTimeMillis - a2(i8)) >= 1500) {
                    if (z31.a) {
                        lk4.b(i8 + " QUEUE UPDATES WAIT TIMEOUT - CHECK QUEUE");
                    }
                    g4(i8, 0);
                }
            }
        }
        int currentTime2 = getConnectionsManager().getCurrentTime();
        if (Math.abs(System.currentTimeMillis() - this.I0) >= 5000) {
            this.I0 = System.currentTimeMillis();
            if (this.F0.m() != 0) {
                int i9 = 0;
                while (true) {
                    int m = this.F0.m();
                    dv6Var = this.F0;
                    if (i9 >= m) {
                        break;
                    }
                    long j7 = dv6Var.j(i9);
                    u5d u5dVar = new u5d();
                    u5dVar.id = new ArrayList<>();
                    u5dVar.peer = n1(j7);
                    u5dVar.id = (ArrayList) this.F0.n(i9);
                    u5dVar.increment = i9 == 0;
                    getConnectionsManager().sendRequest(u5dVar, new kl7((Object) this, j7, (Object) u5dVar, (byte) 6));
                    i9++;
                    currentTime2 = currentTime2;
                    j4 = j4;
                }
                j = j4;
                i = currentTime2;
                dv6Var.b();
            } else {
                j = 1000;
                i = currentTime2;
            }
            if (this.H0 > 0) {
                an.h3(new tk7(this, i, b3));
            }
        } else {
            j = 1000;
            i = currentTime2;
        }
        if (!this.f0.isEmpty()) {
            ArrayList arrayList3 = null;
            for (Map.Entry entry : this.f0.entrySet()) {
                if (((Integer) entry.getValue()).intValue() < i - 30) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add((Long) entry.getKey());
                }
            }
            if (arrayList3 != null) {
                int size3 = arrayList3.size();
                int i10 = 0;
                while (i10 < size3) {
                    Object obj = arrayList3.get(i10);
                    i10++;
                    this.f0.remove((Long) obj);
                }
                an.h3(new dl7(this, (byte) 28));
            }
        }
        if (this.v0.size() != 0) {
            int i11 = 0;
            while (i11 < this.v0.size()) {
                long keyAt = this.v0.keyAt(i11);
                if (this.v0.valueAt(i11) < System.currentTimeMillis() / j) {
                    this.v0.delete(keyAt);
                    i11--;
                    if (this.w0.h(keyAt) >= 0) {
                        K0(keyAt);
                    }
                }
                i11++;
            }
        }
        if (this.x0.size() != 0) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime() / j;
            int i12 = 0;
            while (i12 < this.x0.size()) {
                long keyAt2 = this.x0.keyAt(i12);
                if (this.x0.valueAt(i12) < elapsedRealtime2) {
                    int h = this.w0.h(keyAt2);
                    LongSparseIntArray longSparseIntArray = this.x0;
                    if (h >= 0) {
                        longSparseIntArray.put(keyAt2, (int) (300 + elapsedRealtime2));
                    } else {
                        longSparseIntArray.delete(keyAt2);
                        i12--;
                    }
                    x5d x5dVar = new x5d();
                    x5dVar.peer = n1(-keyAt2);
                    getConnectionsManager().sendRequest(x5dVar, new pk7(this, keyAt2, (byte) 11));
                }
                i12++;
            }
        }
        if (this.b0.isEmpty() && this.h0 == this.b0.size()) {
            j2 = currentTimeMillis;
            b2 = 1;
            j3 = 0;
        } else {
            ArrayList arrayList4 = new ArrayList(this.b0.keySet());
            int i13 = 0;
            byte b4 = 0;
            while (i13 < arrayList4.size()) {
                Long l = (Long) arrayList4.get(i13);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b0.get(l);
                if (concurrentHashMap != null) {
                    ArrayList arrayList5 = new ArrayList(concurrentHashMap.keySet());
                    int i14 = i4;
                    while (i14 < arrayList5.size()) {
                        Integer num = (Integer) arrayList5.get(i14);
                        ArrayList arrayList6 = (ArrayList) concurrentHashMap.get(num);
                        long j8 = j5;
                        if (arrayList6 != null) {
                            int i15 = i4;
                            while (i15 < arrayList6.size()) {
                                op7 op7Var = (op7) arrayList6.get(i15);
                                byte b5 = b;
                                int i16 = i14;
                                long j9 = currentTimeMillis;
                                if (op7Var.a + (op7Var.c instanceof TLRPC.TL_sendMessageGamePlayAction ? 30000 : 5900) < j9) {
                                    arrayList6.remove(op7Var);
                                    i15--;
                                    b4 = b5;
                                }
                                i15++;
                                b = b5;
                                i14 = i16;
                                currentTimeMillis = j9;
                            }
                        }
                        long j10 = currentTimeMillis;
                        byte b6 = b;
                        int i17 = i14;
                        if (arrayList6 == null || arrayList6.isEmpty()) {
                            concurrentHashMap.remove(num);
                            arrayList5.remove(i17);
                            i2 = i17 - 1;
                        } else {
                            i2 = i17;
                        }
                        i14 = i2 + 1;
                        j5 = j8;
                        b = b6;
                        currentTimeMillis = j10;
                        i4 = 0;
                    }
                }
                long j11 = currentTimeMillis;
                byte b7 = b;
                long j12 = j5;
                if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                    this.b0.remove(l);
                    arrayList4.remove(i13);
                    i13--;
                }
                i13++;
                j5 = j12;
                b = b7;
                currentTimeMillis = j11;
                i4 = 0;
            }
            j2 = currentTimeMillis;
            byte b8 = b;
            j3 = j5;
            I5();
            if (b4 != 0) {
                b2 = b8;
                an.h3(new in7(this, b2));
            } else {
                b2 = b8;
            }
        }
        if (fqd.o == b2 && Math.abs(j2 - y5) >= 60) {
            an.h3(this.F2);
            y5 = j2;
        }
        if (getUserConfig().n0 != null && Math.abs(j2 - z5) >= 60) {
            an.h3(this.G2);
            z5 = j2;
        }
        if (this.i2 != j3 && Math.abs(SystemClock.elapsedRealtime() - this.i2) >= 10800000) {
            PushListenerController.sendRegistrationToServer(pwa.e, pwa.f);
        }
        getLocationController().t();
        L(false);
        if (this.D2 > getConnectionsManager().getCurrentTime() || this.C2 || !getUserConfig().o()) {
            return;
        }
        this.C2 = true;
        getConnectionsManager().sendRequest(new sqc((byte) 20), new ak7(this, (byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(pp7 pp7Var) {
        y7d y7dVar;
        byte b = 0;
        if (pp7Var.b != 0 && pp7Var.c == 0) {
            v7d v7dVar = new v7d();
            v7dVar.msg_id = (int) pp7Var.b;
            v7dVar.peer = n1(pp7Var.a);
            v7dVar.read_max_id = pp7Var.d;
            getConnectionsManager().sendRequest(v7dVar, new bj2(b));
            return;
        }
        boolean B = cm3.B(pp7Var.a);
        long j = pp7Var.a;
        if (B) {
            TLRPC.EncryptedChat c1 = c1(Integer.valueOf((int) (j & 4294967295L)));
            byte[] bArr = c1.auth_key;
            if (bArr == null || bArr.length <= 1 || !(c1 instanceof TLRPC.TL_encryptedChat)) {
                return;
            }
            w7d w7dVar = new w7d();
            e3c e3cVar = new e3c();
            w7dVar.peer = e3cVar;
            e3cVar.chat_id = c1.id;
            e3cVar.access_hash = c1.access_hash;
            w7dVar.max_date = pp7Var.e;
            getConnectionsManager().sendRequest(w7dVar, new bj2(b));
            return;
        }
        TLRPC.InputPeer n1 = n1(j);
        if (pp7Var.c != 0) {
            d8d d8dVar = new d8d();
            d8dVar.parent_peer = n1(pp7Var.a);
            d8dVar.peer = n1(pp7Var.c);
            d8dVar.max_id = pp7Var.d;
            y7dVar = d8dVar;
        } else if (n1 instanceof TLRPC.TL_inputPeerChannel) {
            txc txcVar = new txc();
            txcVar.channel = j1(-pp7Var.a);
            txcVar.max_id = pp7Var.d;
            y7dVar = txcVar;
        } else {
            y7d y7dVar2 = new y7d();
            y7dVar2.peer = n1;
            y7dVar2.max_id = pp7Var.d;
            y7dVar = y7dVar2;
        }
        getConnectionsManager().sendRequest(y7dVar, new ak7(this, (byte) 25));
    }

    public final TLRPC.ChatFull P0(long j) {
        return (TLRPC.ChatFull) this.h1.f(j);
    }

    public final TLRPC.TL_channels_sendAsPeers P1(long j, boolean z) {
        TLRPC.Chat O0;
        dv6 dv6Var = z ? this.A1 : this.z1;
        sp7 sp7Var = (sp7) dv6Var.f(j);
        if (sp7Var != null) {
            return sp7Var.a;
        }
        if (!z && ((O0 = O0(Long.valueOf(-j))) == null || !xg2.k(O0))) {
            return null;
        }
        sp7 sp7Var2 = new sp7();
        dv6Var.k(j, sp7Var2);
        pxc pxcVar = new pxc();
        pxcVar.peer = n1(j);
        pxcVar.for_live_stories = z;
        getConnectionsManager().sendRequest(pxcVar, new jv0(this, dv6Var, j, sp7Var2, z));
        return null;
    }

    public final boolean P2(long j) {
        String str = "dialog_bar_vis3" + j;
        SharedPreferences sharedPreferences = this.c4;
        return sharedPreferences.getInt(str, 0) == 2 && (cz6.x("dialog_bar_report", j, sharedPreferences, false) || cz6.x("dialog_bar_block", j, sharedPreferences, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P3(TLRPC.User user, TLRPC.Chat chat, e eVar, int i) {
        String I1;
        boolean z;
        if ((user == null && chat == null) || eVar == null) {
            return;
        }
        boolean z2 = false;
        if (chat != null) {
            I1 = I1(chat.restriction_reason);
        } else {
            I1 = I1(user.restriction_reason);
            if (i != 3 && user.bot) {
                if (LaunchActivity.R().getLastStoryViewer() == null) {
                    i = 1;
                    z = true;
                } else {
                    z = false;
                    i = 1;
                }
                e R = LaunchActivity.R();
                boolean z3 = !(R instanceof yp3) || (R instanceof jw6);
                if (I1 == null) {
                    m5(I1, eVar);
                    return;
                }
                Bundle bundle = new Bundle();
                if (chat != null) {
                    bundle.putLong("chat_id", chat.id);
                } else {
                    bundle.putLong("user_id", user.id);
                }
                if (i == 0) {
                    eVar.presentFragment(new ProfileActivity(bundle, null));
                    return;
                }
                if (i == 2) {
                    if (!xg2.c0(chat)) {
                        eVar.presentFragment(new qx1(bundle), !z3, true);
                        return;
                    } else {
                        HashSet hashSet = h2e.v1;
                        eVar.presentFragment(h2e.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle), !z3, true);
                        return;
                    }
                }
                if (!xg2.c0(chat)) {
                    qx1 qx1Var = new qx1(bundle);
                    if (z && !z3) {
                        z2 = true;
                    }
                    eVar.presentFragment(qx1Var, z2);
                    return;
                }
                HashSet hashSet2 = h2e.v1;
                e N0 = h2e.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle);
                if (z && !z3) {
                    z2 = true;
                }
                eVar.presentFragment(N0, z2);
                return;
            }
        }
        z = false;
        e R2 = LaunchActivity.R();
        if (R2 instanceof yp3) {
        }
        if (I1 == null) {
        }
    }

    public final void P4(eqd eqdVar, dqd dqdVar, boolean z, boolean z2) {
        TLRPC.TL_theme tL_theme = dqdVar != null ? dqdVar.r : eqdVar.J;
        if (tL_theme != null) {
            rsc rscVar = new rsc();
            b4c b4cVar = new b4c();
            b4cVar.id = tL_theme.id;
            b4cVar.access_hash = tL_theme.access_hash;
            rscVar.theme = b4cVar;
            rscVar.unsave = z2;
            getConnectionsManager().sendRequest(rscVar, new bj2((byte) 0));
            getConnectionsManager().resumeNetworkMaybe();
        }
        if (z2) {
            return;
        }
        l2(eqdVar, dqdVar, z);
    }

    public final void P5(String str, TLObject tLObject, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.e;
        concurrentHashMap.remove(str);
        if (z) {
            concurrentHashMap.put(str.toLowerCase(), tLObject);
        }
    }

    public final void Q(Activity activity, TLRPC.Chat chat, e eVar, ds7 ds7Var) {
        rwc rwcVar = new rwc();
        rwcVar.channel = k1(chat);
        df dfVar = activity != null ? new df(3, null, activity) : null;
        int sendRequest = getConnectionsManager().sendRequest(rwcVar, new hq0((Object) this, (Object) activity, (Object) dfVar, (Object) ds7Var, (Object) eVar, (Object) rwcVar, (byte) 3));
        if (dfVar != null) {
            dfVar.setOnCancelListener(new km7(this, sendRequest, (byte) 1));
            try {
                dfVar.r(400L);
            } catch (Exception unused) {
            }
        }
    }

    public final int Q0(long j) {
        TLRPC.ChatFull P0 = w1(this.currentAccount).P0(-j);
        return (P0 == null || (!(P0 instanceof TLRPC.TL_chatFull) ? (P0.flags2 & TLObject.FLAG_13) != 0 : (P0.flags & TLObject.FLAG_20) != 0)) ? this.r4.z3.f() : P0.reactions_limit;
    }

    public final long Q1(long j) {
        if (j > 0) {
            if (j == getUserConfig().e()) {
                return 0L;
            }
            TLRPC.UserFull c2 = c2(j);
            if (c2 != null) {
                return c2.send_paid_messages_stars;
            }
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 != null && b2.send_paid_messages_stars > 0) {
                return cm3.j(T2(b2.id));
            }
        } else if (j < 0) {
            long j2 = -j;
            TLRPC.Chat O0 = O0(Long.valueOf(j2));
            if (xg2.N(O0)) {
                return 0L;
            }
            if (xg2.p0(O0) && xg2.A(this.currentAccount, O0, 24)) {
                return 0L;
            }
            TLRPC.ChatFull P0 = P0(j2);
            if (P0 != null) {
                return P0.send_paid_messages_stars;
            }
            if (O0 != null) {
                return O0.send_paid_messages_stars;
            }
        }
        return 0L;
    }

    public final boolean Q2() {
        return !"disabled".equals(this.r4.a3.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q3(int i) {
        ArrayList arrayList;
        byte b = 0;
        Object[] objArr = 0;
        byte b2 = 1;
        if (i == 1) {
            Context context = a.b;
            int i2 = this.currentAccount;
            long e = getUserConfig().e();
            if (e == 0) {
                Object obj = ff5.g;
            } else {
                synchronized (ff5.g) {
                    ArrayList o = ff5.o(context, e);
                    int size = o.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = o.get(i3);
                        i3++;
                        new ff5(i2, context, (String) obj2).C();
                    }
                }
            }
            if (getUserConfig().d && pwa.f.length() == 0) {
                ktc ktcVar = new ktc();
                ktcVar.other_uids = new ArrayList<>();
                ktcVar.token = pwa.f;
                ktcVar.token_type = pwa.e;
                for (int i4 = 0; i4 < 4; i4++) {
                    aee h = aee.h(i4);
                    if (i4 != this.currentAccount && h.o()) {
                        ktcVar.other_uids.add(Long.valueOf(h.e()));
                    }
                }
                getConnectionsManager().sendRequest(ktcVar, new bj2(b));
            }
            hvc hvcVar = new hvc();
            ConnectionsManager connectionsManager = getConnectionsManager();
            d3b n = d3b.n(this.currentAccount);
            byte b3 = 25;
            Utilities.d.b(new k47(n, n.R.f(), new md7(connectionsManager, hvcVar, b3), b3));
        } else {
            getConnectionsManager().cleanup(i == 2);
        }
        getUserConfig().b();
        mi4.a(mi4.k.b(this.currentAccount, 0, 0, false));
        k5h.a(this.currentAccount);
        ArrayList arrayList2 = (ArrayList) getNotificationCenter().a.get(q28.J2);
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(arrayList2.size());
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                m28 m28Var = (m28) arrayList2.get(i5);
                if (m28Var instanceof p28) {
                    m28Var = (m28) ((p28) m28Var).b.get();
                }
                if (m28Var != null) {
                    arrayList.add(m28Var);
                }
            }
        }
        if (arrayList != null) {
            int size2 = arrayList.size();
            for (int i6 = 0; i6 < size2; i6++) {
                if (arrayList.get(i6) instanceof LaunchActivity) {
                    break;
                }
            }
        }
        if (aee.w0 == this.currentAccount) {
            int i7 = 0;
            while (true) {
                if (i7 >= 4) {
                    i7 = -1;
                    break;
                } else if (aee.h(i7).o()) {
                    break;
                } else {
                    i7++;
                }
            }
            if (i7 != -1) {
                aee.w0 = i7;
                aee.h(0).u(false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.K();
                }
            }
        }
        getNotificationCenter().k(q28.J2, new Object[0]);
        ms7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new lr7(messagesStorage, objArr == true ? 1 : 0, b2));
        O();
        a03 contactsController = getContactsController();
        contactsController.getClass();
        try {
            contactsController.a = null;
            AccountManager accountManager = AccountManager.get(a.b);
            Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
            for (int i8 = 0; i8 < accountsByType.length; i8++) {
                Account account = accountsByType[i8];
                int i9 = 0;
                while (true) {
                    if (i9 >= 4) {
                        try {
                            accountManager.removeAccount(accountsByType[i8], null, null);
                            break;
                        } catch (Exception unused) {
                        }
                    } else {
                        TLRPC.User f = aee.h(i9).f();
                        if (f != null) {
                            if (!account.name.equals("" + f.id)) {
                            }
                        }
                        i9++;
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0279 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0267 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q4(eqd eqdVar, dqd dqdVar) {
        String str;
        String str2;
        boolean z;
        int i;
        String str3;
        Throwable th;
        FileOutputStream fileOutputStream;
        boolean z2;
        char c;
        String str4;
        String str5;
        String str6;
        if (eqdVar != null) {
            if (dqdVar != 0) {
                File j1 = an.j1();
                j1.mkdirs();
                Locale locale = Locale.US;
                File file = new File(j1, dqdVar.b.k() + "_" + dqdVar.a + ".attheme");
                SparseIntArray T0 = fqd.T0(null, dqdVar.b.d, null);
                SparseIntArray clone = T0.clone();
                dqdVar.d(T0, clone);
                if (TextUtils.isEmpty(dqdVar.o)) {
                    z = true;
                    i = 0;
                    str3 = null;
                } else {
                    StringBuilder sb = new StringBuilder();
                    if (dqdVar.q) {
                        sb.append("motion");
                    }
                    int i2 = clone.get(fqd.ye);
                    if (i2 == 0) {
                        i2 = -1;
                    }
                    int i3 = clone.get(fqd.ze);
                    if (i3 == 0) {
                        i3 = 0;
                    }
                    int i4 = clone.get(fqd.Ae);
                    if (i4 == 0) {
                        i4 = 0;
                    }
                    int i5 = clone.get(fqd.Be);
                    if (i5 == 0) {
                        i5 = 0;
                    }
                    int i6 = clone.get(fqd.Ce);
                    if (i6 == 0) {
                        i6 = 45;
                    }
                    i = 0;
                    String lowerCase = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i2 >> 16)) & 255), Integer.valueOf(((byte) (i2 >> 8)) & 255), Byte.valueOf((byte) (i2 & q28.d4))).toLowerCase();
                    if (i3 != 0) {
                        c = 2;
                        z = true;
                        str4 = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i3 >> 16)) & 255), Integer.valueOf(((byte) (i3 >> 8)) & 255), Byte.valueOf((byte) (i3 & q28.d4))).toLowerCase();
                    } else {
                        z = true;
                        c = 2;
                        str4 = null;
                    }
                    if (i4 != 0) {
                        Integer valueOf = Integer.valueOf(((byte) (i4 >> 16)) & 255);
                        Integer valueOf2 = Integer.valueOf(((byte) (i4 >> 8)) & 255);
                        Byte valueOf3 = Byte.valueOf((byte) (i4 & q28.d4));
                        Object[] objArr = new Object[3];
                        objArr[0] = valueOf;
                        objArr[z ? 1 : 0] = valueOf2;
                        objArr[c] = valueOf3;
                        str5 = String.format("%02x%02x%02x", objArr).toLowerCase();
                    } else {
                        str5 = null;
                    }
                    if (i5 != 0) {
                        Integer valueOf4 = Integer.valueOf(((byte) (i5 >> 16)) & 255);
                        Integer valueOf5 = Integer.valueOf(((byte) (i5 >> 8)) & 255);
                        Byte valueOf6 = Byte.valueOf((byte) (i5 & q28.d4));
                        Object[] objArr2 = new Object[3];
                        objArr2[0] = valueOf4;
                        objArr2[z ? 1 : 0] = valueOf5;
                        objArr2[c] = valueOf6;
                        str6 = String.format("%02x%02x%02x", objArr2).toLowerCase();
                    } else {
                        str6 = null;
                    }
                    if (str4 != null) {
                        if (str5 == null) {
                            lowerCase = jl4.r(lowerCase, "-", str4) + "&rotation=" + i6;
                        } else if (str6 != null) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(lowerCase);
                            sb2.append("~");
                            sb2.append(str4);
                            sb2.append("~");
                            sb2.append(str5);
                            lowerCase = w50.k(sb2, "~", str6);
                        } else {
                            lowerCase = lowerCase + "~" + str4 + "~" + str5;
                        }
                    }
                    str3 = "https://attheme.org?slug=" + dqdVar.o + "&intensity=" + ((int) (dqdVar.p * 100.0f)) + "&bg_color=" + lowerCase;
                    if (sb.length() > 0) {
                        StringBuilder l = w50.l(str3, "&mode=");
                        l.append(sb.toString());
                        str3 = l.toString();
                    }
                }
                StringBuilder sb3 = new StringBuilder();
                for (int i7 = i; i7 < clone.size(); i7++) {
                    int keyAt = clone.keyAt(i7);
                    int valueAt = clone.valueAt(i7);
                    if (str3 == null || (fqd.ye != keyAt && fqd.ze != keyAt && fqd.Ae != keyAt && fqd.Be != keyAt)) {
                        rw2.w(sb3, keyAt, "=", valueAt, "\n");
                    }
                }
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        try {
                            fileOutputStream2.write(an.k1(sb3.toString()));
                            if (!TextUtils.isEmpty(str3)) {
                                try {
                                    fileOutputStream2.write(an.k1("WLS=" + str3 + "\n"));
                                } catch (Exception e) {
                                    e = e;
                                    fileOutputStream = fileOutputStream2;
                                    z2 = z;
                                    try {
                                        lk4.g(e, z2);
                                        if (fileOutputStream != null) {
                                        }
                                        str = file.getAbsolutePath();
                                        str2 = str;
                                        if (str2 == null) {
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (fileOutputStream != null) {
                                        }
                                    }
                                }
                            }
                            try {
                                fileOutputStream2.close();
                            } catch (Exception e2) {
                                lk4.g(e2, z);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                throw th;
                            }
                            try {
                                fileOutputStream.close();
                                throw th;
                            } catch (Exception e3) {
                                lk4.g(e3, true);
                                throw th;
                            }
                        }
                    } catch (Exception e4) {
                        e = e4;
                        fileOutputStream = fileOutputStream2;
                        z2 = true;
                        lk4.g(e, z2);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception e5) {
                                lk4.g(e5, z2);
                            }
                        }
                        str = file.getAbsolutePath();
                        str2 = str;
                        if (str2 == null) {
                            return;
                        } else {
                            return;
                        }
                    }
                } catch (Exception e6) {
                    e = e6;
                    fileOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = null;
                }
                str = file.getAbsolutePath();
            } else {
                str = eqdVar.b;
            }
            str2 = str;
            if (str2 == null || this.N2.containsKey(str2)) {
                return;
            }
            this.N2.put(str2, dqdVar != 0 ? dqdVar : eqdVar);
            Utilities.e.b(new cb7(this, str2, dqdVar, eqdVar, (byte) 8));
        }
    }

    public final void Q5(boolean z, boolean z2) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings != null) {
            tL_webBrowserSettings.open_external_browser = z;
            tL_webBrowserSettings.display_close_button = z2;
            l5(tL_webBrowserSettings);
        }
        buc bucVar = new buc();
        bucVar.open_external_browser = z;
        bucVar.display_close_button = z2;
        getConnectionsManager().sendRequestTyped(bucVar, new oc((byte) 0), new zk7(this, (byte) 1));
    }

    public final void R(Context context, long j, e eVar, gs7 gs7Var, be2 be2Var) {
        s7d s7dVar = new s7d();
        s7dVar.chat_id = j;
        df dfVar = context != null ? new df(3, null, context) : null;
        int sendRequest = getConnectionsManager().sendRequest(s7dVar, new jm7(this, context, dfVar, gs7Var, j, be2Var, eVar, s7dVar));
        if (dfVar != null) {
            dfVar.setOnCancelListener(new km7(this, sendRequest, (byte) 0));
            try {
                dfVar.show();
            } catch (Exception unused) {
            }
        }
    }

    public final ap7 R0(long j) {
        LongSparseArray longSparseArray = this.p5;
        ap7 ap7Var = (ap7) longSparseArray.get(j);
        if (ap7Var != null) {
            return ap7Var;
        }
        ap7 ap7Var2 = new ap7(this.currentAccount, j);
        longSparseArray.put(j, ap7Var2);
        return ap7Var2;
    }

    public final tp7 R1(long j) {
        dv6 dv6Var = this.y1;
        tp7 tp7Var = (tp7) dv6Var.f(j);
        if (tp7Var != null && (tp7Var.d || Math.abs(SystemClock.elapsedRealtime() - tp7Var.c) <= 300000)) {
            return tp7Var;
        }
        if (j >= 0 ? !nee.v(b2(Long.valueOf(j))) : !xg2.T(O0(Long.valueOf(-j)))) {
            return null;
        }
        tp7 tp7Var2 = new tp7();
        tp7Var2.d = true;
        dv6Var.k(j, tp7Var2);
        y6d y6dVar = new y6d();
        y6dVar.peer = n1(j);
        getConnectionsManager().sendRequest(y6dVar, new kl7((Object) this, j, (Object) tp7Var2, (byte) 0));
        return null;
    }

    public final boolean R2() {
        return !"disabled".equals(this.r4.Z2.f);
    }

    public final boolean R3(long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        NativeByteBuffer nativeByteBuffer;
        long B;
        TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j);
        if (dialog != null) {
            if (dialog.pinned == z) {
                return true;
            }
            int i = dialog.folder_id;
            ArrayList Y0 = Y0(i);
            dialog.pinned = z;
            if (z) {
                int i2 = 0;
                for (int i3 = 0; i3 < Y0.size(); i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) Y0.get(i3);
                    if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                        if (!dialog2.pinned) {
                            if (dialog2.id != this.x2) {
                                break;
                            }
                        } else {
                            i2 = Math.max(dialog2.pinnedNum, i2);
                        }
                    }
                }
                dialog.pinnedNum = i2 + 1;
            } else {
                dialog.pinnedNum = 0;
            }
            NativeByteBuffer nativeByteBuffer2 = null;
            o5(null);
            if (!z && !Y0.isEmpty() && w50.g(1, Y0) == dialog && !this.Z1.get(i)) {
                jl4.v(1, Y0);
            }
            getNotificationCenter().k(q28.r, new Object[0]);
            if (!cm3.B(j) && j2 != -1) {
                lad ladVar = new lad();
                ladVar.pinned = z;
                TLRPC.InputPeer n1 = inputPeer == null ? n1(j) : inputPeer;
                if (!(n1 instanceof TLRPC.TL_inputPeerEmpty)) {
                    b3c b3cVar = new b3c();
                    b3cVar.peer = n1;
                    ladVar.peer = b3cVar;
                    if (j2 == 0) {
                        try {
                            nativeByteBuffer = new NativeByteBuffer(n1.getObjectSize() + 16);
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            nativeByteBuffer.writeInt32(4);
                            nativeByteBuffer.writeInt64(j);
                            nativeByteBuffer.writeBool(z);
                            n1.serializeToStream(nativeByteBuffer);
                        } catch (Exception e2) {
                            e = e2;
                            nativeByteBuffer2 = nativeByteBuffer;
                            lk4.g(e, true);
                            nativeByteBuffer = nativeByteBuffer2;
                            B = getMessagesStorage().B(nativeByteBuffer);
                            getConnectionsManager().sendRequest(ladVar, new pk7(this, B, (byte) 8));
                            ms7 messagesStorage = getMessagesStorage();
                            messagesStorage.a.b(new nq7(messagesStorage, dialog.pinnedNum, j, (byte) 3));
                            return true;
                        }
                        B = getMessagesStorage().B(nativeByteBuffer);
                    } else {
                        B = j2;
                    }
                    getConnectionsManager().sendRequest(ladVar, new pk7(this, B, (byte) 8));
                }
            }
            ms7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new nq7(messagesStorage2, dialog.pinnedNum, j, (byte) 3));
            return true;
        }
        return false;
    }

    public final void R4() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.u4.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(num);
        }
        this.d4.edit().putString("unreadOnlyFilters", sb.toString()).apply();
    }

    public final int S(String str, ArrayList arrayList, String str2, int i, boolean z, Location location, String str3, int i2, e eVar) {
        if (i == 0 && !z) {
            p2d p2dVar = new p2d();
            p2dVar.users = new ArrayList<>();
            p2dVar.title = str;
            if (i2 >= 0) {
                p2dVar.ttl_period = i2;
                p2dVar.flags |= 1;
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.User b2 = b2((Long) arrayList.get(i3));
                if (b2 != null) {
                    p2dVar.users.add(u1(b2));
                }
            }
            return getConnectionsManager().sendRequest(p2dVar, new oi5(this, eVar, p2dVar, (byte) 16), 2);
        }
        if (!z && i != 2 && i != 4 && i != 5) {
            return 0;
        }
        swc swcVar = new swc();
        swcVar.title = str;
        if (str2 == null) {
            str2 = "";
        }
        swcVar.about = str2;
        swcVar.for_import = z;
        if (z || i == 4 || i == 5) {
            swcVar.megagroup = true;
        } else {
            swcVar.broadcast = true;
        }
        swcVar.forum = i == 5;
        if (location != null) {
            TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
            swcVar.geo_point = tL_inputGeoPoint;
            tL_inputGeoPoint.lat = location.getLatitude();
            swcVar.geo_point._long = location.getLongitude();
            swcVar.address = str3;
            swcVar.flags |= 4;
        }
        return getConnectionsManager().sendRequest(swcVar, new oi5(this, eVar, swcVar, (byte) 17), 2);
    }

    public final fn6 S0(long j) {
        TLRPC.Chat O0;
        fn6 fn6Var = new fn6();
        ArrayList arrayList = (ArrayList) this.x.f(j);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
                long j2 = dialog.id;
                if (j2 >= 0 || (O0 = O0(Long.valueOf(-j2))) == null || !(O0.forum || (O0.monoforum && xg2.A(this.currentAccount, O0, 24)))) {
                    int i2 = fn6Var.a;
                    int i3 = dialog.unread_count;
                    fn6Var.a = i2 + i3;
                    fn6Var.b += dialog.unread_mentions_count;
                    fn6Var.c += dialog.unread_reactions_count;
                    fn6Var.d += dialog.unread_poll_votes_count;
                    boolean z = fn6Var.e;
                    if (!z && i3 > 0) {
                        fn6Var.e = z | (!t2(dialog.id, 0L, null));
                    }
                } else {
                    w1(this.currentAccount).m4.i(O0.id);
                    int i4 = fn6Var.a;
                    int[] iArr = h1e.w;
                    int i5 = iArr[0];
                    fn6Var.a = i4 + i5;
                    fn6Var.b += iArr[1];
                    fn6Var.c += iArr[2];
                    fn6Var.d += iArr[4];
                    boolean z2 = fn6Var.e;
                    if (!z2 && i5 > 0) {
                        fn6Var.e = z2 | (iArr[3] != 0);
                    }
                }
            }
        }
        return fn6Var;
    }

    public final nob S1() {
        nob nobVar = this.j0;
        if (nobVar != null) {
            return nobVar;
        }
        synchronized (D5[this.currentAccount]) {
            nob nobVar2 = this.j0;
            if (nobVar2 != null) {
                return nobVar2;
            }
            nob nobVar3 = new nob(this.currentAccount);
            this.j0 = nobVar3;
            return nobVar3;
        }
    }

    public final boolean S2(long j) {
        if (j != 0 && !cm3.B(j) && j != getUserConfig().e()) {
            String str = "dialog_bar_vis3" + j;
            SharedPreferences sharedPreferences = this.c4;
            if (sharedPreferences.getInt(str, 0) == 2 && cz6.x("dialog_bar_report", j, sharedPreferences, false) && !cz6.x("dialog_bar_replied", j, sharedPreferences, false)) {
                return true;
            }
        }
        return false;
    }

    public final void S3(TLRPC.Chat chat, TLRPC.User user, int i, boolean z, boolean z2, boolean z3) {
        if (chat == null && user == null) {
            return;
        }
        abd abdVar = new abd();
        abdVar.peer = n1(chat != null ? -chat.id : user.id);
        abdVar.id = i;
        abdVar.unpin = z;
        abdVar.silent = !z3;
        abdVar.pm_oneside = z2;
        getConnectionsManager().sendRequest(abdVar, new qn7(this, i, chat, user, z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S4(File file, aqd aqdVar, boolean z, long j) {
        ssc sscVar;
        NativeByteBuffer nativeByteBuffer;
        TLRPC.WallPaper tL_wallPaper;
        long j2;
        int i;
        int i2;
        int i3;
        int i4;
        NativeByteBuffer nativeByteBuffer2 = null;
        if (this.O2 != null) {
            File e = w0f.e(aqdVar.b);
            if (file != null && (file.getAbsolutePath().equals(this.O2) || file.equals(e))) {
                this.P2 = aqdVar;
                return;
            } else {
                getFileLoader().b(this.O2, false);
                this.O2 = null;
                this.P2 = null;
            }
        }
        byte b = 9;
        if (file != null) {
            this.O2 = file.getAbsolutePath();
            this.P2 = aqdVar;
            getFileLoader().k0(false, 16777216, this.O2, true);
        } else if (!"d".equals(aqdVar.c) && !"c".equals(aqdVar.c) && aqdVar.l > 0 && !"t".equals(aqdVar.c)) {
            TLRPC.InputWallPaper v1 = v1(aqdVar);
            TLRPC.TL_wallPaperSettings h2 = h2(aqdVar);
            if (z) {
                xrc xrcVar = new xrc();
                xrcVar.wallpaper = v1;
                xrcVar.settings = h2;
                sscVar = xrcVar;
            } else {
                ssc sscVar2 = new ssc();
                sscVar2.wallpaper = v1;
                sscVar2.settings = h2;
                sscVar = sscVar2;
            }
            if (j == 0) {
                try {
                    nativeByteBuffer = new NativeByteBuffer(1024);
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    nativeByteBuffer.writeInt32(21);
                    nativeByteBuffer.writeBool(aqdVar.i);
                    nativeByteBuffer.writeBool(aqdVar.j);
                    nativeByteBuffer.writeInt32(aqdVar.d);
                    nativeByteBuffer.writeInt32(aqdVar.e);
                    nativeByteBuffer.writeInt32(aqdVar.h);
                    nativeByteBuffer.writeDouble(aqdVar.k);
                    nativeByteBuffer.writeBool(z);
                    nativeByteBuffer.writeString(aqdVar.c);
                    nativeByteBuffer.writeString(aqdVar.b);
                    nativeByteBuffer.limit(nativeByteBuffer.position());
                } catch (Exception e3) {
                    e = e3;
                    nativeByteBuffer2 = nativeByteBuffer;
                    lk4.g(e, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(sscVar, new pk7(this, j, b));
                    if ("c".equals(aqdVar.c)) {
                    }
                    if ("c".equals(aqdVar.c)) {
                    }
                    j2 = aqdVar.l;
                    if (j2 != 0) {
                    }
                    tL_wallPaper.dark = lu7.j(aqdVar.d, aqdVar.e, aqdVar.f, aqdVar.g);
                    tL_wallPaper.flags |= 4;
                    TLRPC.WallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                    tL_wallPaper.settings = tL_wallPaperSettings;
                    tL_wallPaperSettings.blur = aqdVar.i;
                    tL_wallPaperSettings.motion = aqdVar.j;
                    i = aqdVar.d;
                    if (i != 0) {
                    }
                    i2 = aqdVar.e;
                    if (i2 != 0) {
                    }
                    i3 = aqdVar.f;
                    if (i3 != 0) {
                    }
                    i4 = aqdVar.g;
                    if (i4 != 0) {
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(tL_wallPaper);
                    getMessagesStorage().u1(-3, arrayList);
                    getMessagesStorage().p0();
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(sscVar, new pk7(this, j, b));
        }
        if (!("c".equals(aqdVar.c) && aqdVar.f == 0) && aqdVar.l <= 0) {
            if ("c".equals(aqdVar.c)) {
                tL_wallPaper = new TLRPC.TL_wallPaper();
                tL_wallPaper.slug = aqdVar.c;
                tL_wallPaper.document = new TLRPC.TL_documentEmpty();
            } else {
                tL_wallPaper = new TLRPC.TL_wallPaperNoFile();
            }
            j2 = aqdVar.l;
            if (j2 != 0) {
                long nextLong = Utilities.b.nextLong();
                tL_wallPaper.id = nextLong;
                if (nextLong > 0) {
                    tL_wallPaper.id = -nextLong;
                }
            } else {
                tL_wallPaper.id = j2;
            }
            tL_wallPaper.dark = lu7.j(aqdVar.d, aqdVar.e, aqdVar.f, aqdVar.g);
            tL_wallPaper.flags |= 4;
            TLRPC.WallPaperSettings tL_wallPaperSettings2 = new TLRPC.TL_wallPaperSettings();
            tL_wallPaper.settings = tL_wallPaperSettings2;
            tL_wallPaperSettings2.blur = aqdVar.i;
            tL_wallPaperSettings2.motion = aqdVar.j;
            i = aqdVar.d;
            if (i != 0) {
                tL_wallPaperSettings2.background_color = i;
                int i5 = tL_wallPaperSettings2.flags;
                tL_wallPaperSettings2.intensity = (int) (aqdVar.k * 100.0f);
                tL_wallPaperSettings2.flags = i5 | 9;
            }
            i2 = aqdVar.e;
            if (i2 != 0) {
                tL_wallPaperSettings2.second_background_color = i2;
                tL_wallPaperSettings2.rotation = an.u1(aqdVar.h, true);
                tL_wallPaperSettings2 = tL_wallPaper.settings;
                tL_wallPaperSettings2.flags |= 16;
            }
            i3 = aqdVar.f;
            if (i3 != 0) {
                tL_wallPaperSettings2.third_background_color = i3;
                tL_wallPaperSettings2.flags |= 32;
            }
            i4 = aqdVar.g;
            if (i4 != 0) {
                tL_wallPaperSettings2.fourth_background_color = i4;
                tL_wallPaperSettings2.flags |= 64;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(tL_wallPaper);
            getMessagesStorage().u1(-3, arrayList2);
            getMessagesStorage().p0();
        }
    }

    public final long T(int i, long j) {
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2 = null;
        try {
            nativeByteBuffer = new NativeByteBuffer(16);
        } catch (Exception e) {
            e = e;
        }
        try {
            nativeByteBuffer.writeInt32(q28.m1);
            nativeByteBuffer.writeInt64(j);
            nativeByteBuffer.writeInt32(i);
        } catch (Exception e2) {
            e = e2;
            nativeByteBuffer2 = nativeByteBuffer;
            lk4.g(e, true);
            nativeByteBuffer = nativeByteBuffer2;
            return getMessagesStorage().B(nativeByteBuffer);
        }
        return getMessagesStorage().B(nativeByteBuffer);
    }

    public final void T0(ege egeVar) {
        if (this.k5 != null && System.currentTimeMillis() - this.j5 < 3600000) {
            if (egeVar != null) {
                egeVar.a(this.k5);
                return;
            }
            return;
        }
        ArrayList arrayList = this.i5;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.i5 = arrayList;
        }
        if (egeVar != null) {
            arrayList.add(egeVar);
        }
        if (this.h5) {
            return;
        }
        this.h5 = true;
        getConnectionsManager().sendRequest(new sqc((byte) 4), new ak7(this, (byte) 22));
    }

    public final TL_account.RequirementToContact T2(long j) {
        if (!getUserConfig().p() && getUserConfig().e() != j) {
            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) this.b5.f(j);
            if (requirementToContact != null) {
                return requirementToContact;
            }
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 == null || b2.contact_require_premium || b2.send_paid_messages_stars != 0) {
                TLRPC.UserFull c2 = c2(j);
                if (c2 != null) {
                    return nee.q(c2);
                }
                s1(j);
                this.c5.add(Long.valueOf(j));
                dl7 dl7Var = this.d5;
                an.r(dl7Var);
                an.i3(dl7Var, 60L);
            }
        }
        return null;
    }

    public final boolean T3() {
        return this.r4.q3.f && !getUserConfig().p();
    }

    public final void T4(String str, TLRPC.User user) {
        if (user == null) {
            return;
        }
        gad gadVar = new gad();
        gadVar.bot = u1(user);
        gadVar.peer = n1(user.id);
        gadVar.start_param = str;
        gadVar.random_id = Utilities.b.nextLong();
        getConnectionsManager().sendRequest(gadVar, new ak7(this, (byte) 18));
    }

    public final void U(long j, long j2) {
        ms7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.K(new cr7(messagesStorage, 0, j, j2, (byte) 5));
        z2d z2dVar = new z2d();
        z2dVar.peer = n1(j);
        z2dVar.participant = n1(j2);
        getConnectionsManager().sendRequestTyped(z2dVar, new js0((byte) 0));
    }

    public final TLRPC.Dialog U0(long j) {
        return (TLRPC.Dialog) this.W.f(j);
    }

    public final vd U1() {
        vd vdVar = this.p4;
        if (vdVar != null) {
            return vdVar;
        }
        vd vdVar2 = new vd(this.currentAccount);
        this.p4 = vdVar2;
        return vdVar2;
    }

    public final boolean U3() {
        return this.r4.q3.f;
    }

    public final void U4(final TLMethod tLMethod, final ArrayList arrayList, final TLRPC.TL_messages_dialogs tL_messages_dialogs, final TLRPC.TL_messages_dialogs tL_messages_dialogs2, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final SparseArray sparseArray, final ArrayList arrayList5, final HashMap hashMap, final HashSet hashSet, final Runnable runnable) {
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() { // from class: eo7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z = tLObject instanceof zjc;
                final ArrayList arrayList6 = arrayList3;
                final ArrayList arrayList7 = arrayList2;
                final TLRPC.TL_messages_dialogs tL_messages_dialogs3 = tL_messages_dialogs;
                final TLRPC.TL_messages_dialogs tL_messages_dialogs4 = tL_messages_dialogs2;
                if (z) {
                    arrayList6.addAll(((zjc) tLObject).chats);
                } else if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        arrayList7.add((TLRPC.User) vector.objects.get(i));
                    }
                } else if (tLObject instanceof TLRPC.TL_messages_peerDialogs) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    tL_messages_dialogs3.dialogs.addAll(tL_messages_peerDialogs.dialogs);
                    tL_messages_dialogs3.messages.addAll(tL_messages_peerDialogs.messages);
                    tL_messages_dialogs4.dialogs.addAll(tL_messages_peerDialogs.dialogs);
                    tL_messages_dialogs4.messages.addAll(tL_messages_peerDialogs.messages);
                    arrayList7.addAll(tL_messages_peerDialogs.users);
                    arrayList6.addAll(tL_messages_peerDialogs.chats);
                }
                ArrayList arrayList8 = arrayList;
                arrayList8.remove(tLMethod);
                if (arrayList8.isEmpty()) {
                    final ms7 messagesStorage = wp7.this.getMessagesStorage();
                    iv3 iv3Var = messagesStorage.a;
                    final ArrayList arrayList9 = arrayList4;
                    final SparseArray sparseArray2 = sparseArray;
                    final ArrayList arrayList10 = arrayList5;
                    final HashMap hashMap2 = hashMap;
                    final HashSet hashSet2 = hashSet;
                    final Runnable runnable2 = runnable;
                    iv3Var.b(new Runnable() { // from class: pr7
                        @Override // java.lang.Runnable
                        public final void run() {
                            ms7.this.d1(tL_messages_dialogs3, tL_messages_dialogs4, arrayList7, arrayList6, arrayList9, sparseArray2, arrayList10, hashMap2, hashSet2, runnable2);
                        }
                    });
                }
            }
        });
    }

    public final void V(int i, long j, boolean z) {
        W(j, 1, i, 0, z, null, 0L);
    }

    public final ArrayList V0() {
        ArrayList arrayList = this.M0;
        return arrayList != null ? arrayList : this.L0;
    }

    public final sbe V1() {
        sbe sbeVar = this.l0;
        if (sbeVar != null) {
            return sbeVar;
        }
        synchronized (D5[this.currentAccount]) {
            sbe sbeVar2 = this.l0;
            if (sbeVar2 != null) {
                return sbeVar2;
            }
            sbe sbeVar3 = new sbe(this.currentAccount);
            this.l0 = sbeVar3;
            return sbeVar3;
        }
    }

    public final boolean V2(boolean z) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings == null) {
            return false;
        }
        return (z ? tL_webBrowserSettings.external_exceptions : tL_webBrowserSettings.inapp_exceptions).size() >= (getConnectionsManager().isTestBackend() ? 5 : 100);
    }

    public final void V3() {
        int i = this.g4;
        if (i < 2) {
            this.g4 = i + 1;
            SharedPreferences sharedPreferences = this.d4;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putInt("transcribeButtonPressed", this.g4).apply();
            }
        }
    }

    public final void V4(long j, long j2) {
        W4(2, 0, j, j2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04fc  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(long j, int i, int i2, int i3, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        dv6 dv6Var;
        int i4;
        long j3;
        int i5;
        int i6;
        boolean z2;
        boolean z3;
        NativeByteBuffer nativeByteBuffer;
        long B;
        ?? r16;
        int i7;
        ArrayList arrayList;
        int i8;
        int i9;
        boolean z4;
        int i10;
        TLRPC.Chat O0;
        int i11;
        ArrayList arrayList2;
        int i12 = i;
        if (i2 == 2) {
            if (j == getUserConfig().e()) {
                J1().b();
            }
            ms7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new nq7(messagesStorage, i2, j, (byte) 0));
            return;
        }
        long j4 = j;
        int i13 = 0;
        while (true) {
            dv6Var = this.z1;
            if (i13 >= dv6Var.m()) {
                break;
            }
            sp7 sp7Var = (sp7) dv6Var.n(i13);
            if (sp7Var.a != null) {
                int i14 = 0;
                while (true) {
                    if (i14 >= sp7Var.a.chats.size()) {
                        break;
                    }
                    if (sp7Var.a.chats.get(i14).id == (-j4)) {
                        sp7Var.a.chats.remove(i14);
                        break;
                    }
                    i14++;
                }
                for (int i15 = 0; i15 < sp7Var.a.peers.size(); i15++) {
                    long j5 = -j4;
                    if (sp7Var.a.peers.get(i15).peer.channel_id == j5 || sp7Var.a.peers.get(i15).peer.chat_id == j5) {
                        sp7Var.a.peers.remove(i15);
                        break;
                    }
                }
            }
            i13++;
        }
        dv6Var.l(j4);
        this.A1.l(j4);
        if (i12 == 1 && i3 == 0) {
            ms7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new xo6((Object) messagesStorage2, j, (Object) new wn7(this, j4, i2, z, inputPeer, j2), (byte) 18));
            return;
        }
        if (i2 == 0 || i2 == 3) {
            c57 mediaDataController = getMediaDataController();
            Pattern pattern = c57.X1;
            mediaDataController.m2(0, j4);
        }
        if (i12 != 0) {
            if (z31.a) {
                lk4.b("delete dialog with id " + j4);
            }
            if (j4 == getUserConfig().e()) {
                J1().b();
            }
            ms7 messagesStorage3 = getMessagesStorage();
            messagesStorage3.a.b(new nq7(messagesStorage3, i2, j4, (byte) 0));
            if (cm3.D(j4) || i2 != 1) {
                r16 = 1;
                long j6 = -j4;
                h1e h1eVar = this.m4;
                i7 = 0;
                h1eVar.getUserConfig().j().edit().remove("topics_end_reached_" + j6).apply();
                h1eVar.a.l(j6);
                h1eVar.b.l(j6);
                h1eVar.d.delete(j6);
                h1eVar.b(j6);
                h1eVar.getNotificationCenter().k(q28.z5, Long.valueOf(j6), Boolean.TRUE);
            } else {
                i7 = 0;
                r16 = 1;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j4);
            if (i2 == 0 || i2 == 3) {
                q28 notificationCenter = getNotificationCenter();
                Long valueOf = Long.valueOf(j4);
                Integer valueOf2 = Integer.valueOf(i7);
                Object[] objArr = new Object[2];
                objArr[i7] = valueOf;
                objArr[r16] = valueOf2;
                notificationCenter.k(q28.A1, objArr);
                getNotificationsController().f(j4, 0L);
                if (t86.E1 == this.currentAccount && (arrayList = t86.B1) != null && j4 <= 0) {
                    int size = arrayList.size();
                    int i16 = i7;
                    while (true) {
                        if (i16 >= size) {
                            break;
                        }
                        if (hh7.F1((TLRPC.Peer) t86.B1.get(i16)) == j4) {
                            t86.B1.remove(i16);
                            break;
                        }
                        i16++;
                    }
                    if (t86.B1.isEmpty()) {
                        t86.B1 = null;
                    }
                }
            }
            if (i2 == 0) {
                i4 = i2;
                getMediaDataController().G(j, 0L, false);
                j4 = j;
                if (v2(j)) {
                    this.c4.edit().remove("dialog_bar_spam" + j4).apply();
                }
            } else {
                i4 = i2;
            }
            if (dialog != null) {
                if (i12 == 2) {
                    i10 = i7;
                    i8 = Math.max(Math.max(Math.max(i10, dialog.top_message), dialog.read_inbox_max_id), dialog.read_outbox_max_id);
                } else {
                    i10 = i7;
                    i8 = i3;
                }
                if (i4 == 0 || i4 == 3) {
                    TLRPC.Dialog dialog2 = this.v2;
                    j3 = 0;
                    z4 = (dialog2 == null || dialog2.id != j4) ? false : r16;
                    if (z4) {
                        boolean z6 = r16;
                        this.w2 = z6;
                        long j7 = dialog2.id;
                        if (j7 < 0 && (O0 = O0(Long.valueOf(-j7))) != null) {
                            O0.left = z6;
                        }
                        o5(null);
                    } else {
                        x4(dialog);
                        int i17 = dialog.folder_id;
                        SparseIntArray sparseIntArray = this.X1;
                        int i18 = sparseIntArray.get(i17, 0);
                        if (i18 > 0) {
                            sparseIntArray.put(dialog.folder_id, i18 - 1);
                        }
                    }
                } else {
                    dialog.unread_count = i10;
                    j3 = 0;
                    z4 = false;
                }
                if (!z4) {
                    long j8 = dialog.id;
                    dv6 dv6Var2 = this.X;
                    ArrayList arrayList3 = (ArrayList) dv6Var2.f(j8);
                    dv6Var2.l(dialog.id);
                    dv6 dv6Var3 = this.Y;
                    SparseArray sparseArray = this.a0;
                    if (arrayList3 == null || arrayList3.size() <= 0 || arrayList3.get(0) == null) {
                        i11 = dialog.top_message;
                        hh7 hh7Var = (hh7) sparseArray.get(i11);
                        if (hh7Var != null && hh7Var.k.peer_id.channel_id == j3) {
                            sparseArray.remove(dialog.top_message);
                        }
                        if (hh7Var != null) {
                            long j9 = hh7Var.k.random_id;
                            if (j9 != j3) {
                                dv6Var3.l(j9);
                            }
                        }
                    } else {
                        i11 = ((hh7) arrayList3.get(0)).i1();
                        int i19 = 0;
                        while (i19 < arrayList3.size()) {
                            hh7 hh7Var2 = (hh7) arrayList3.get(i19);
                            if (hh7Var2 != null && hh7Var2.i1() > i11) {
                                i11 = hh7Var2.i1();
                            }
                            if (hh7Var2 != null) {
                                arrayList2 = arrayList3;
                                if (hh7Var2.k.peer_id.channel_id == j3) {
                                    sparseArray.remove(hh7Var2.i1());
                                }
                            } else {
                                arrayList2 = arrayList3;
                            }
                            if (hh7Var2 != null) {
                                long j10 = hh7Var2.k.random_id;
                                if (j10 != j3) {
                                    dv6Var3.l(j10);
                                }
                            }
                            i19++;
                            arrayList3 = arrayList2;
                        }
                    }
                    if (i4 != 1 || cm3.B(j4) || i11 <= 0) {
                        dialog.top_message = 0;
                    } else {
                        TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                        tL_messageService.id = dialog.top_message;
                        tL_messageService.out = getUserConfig().e() == j4;
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_messageService.from_id = tL_peerUser;
                        tL_peerUser.user_id = getUserConfig().e();
                        tL_messageService.flags |= 256;
                        tL_messageService.action = new TLRPC.TL_messageActionHistoryClear();
                        tL_messageService.date = dialog.last_message_date;
                        tL_messageService.dialog_id = j4;
                        tL_messageService.peer_id = C1(j);
                        boolean contains = this.q0.contains(Long.valueOf(tL_messageService.dialog_id));
                        ArrayList s = cz6.s(new hh7(this.currentAccount, tL_messageService, contains, contains));
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(tL_messageService);
                        G5(0, j4, s);
                        getMessagesStorage().o1(arrayList4, false, true, false, 0, false, 0, 0L);
                    }
                }
                i9 = 2;
            } else {
                j3 = 0;
                i8 = i3;
                i9 = 2;
                z4 = false;
            }
            i12 = i;
            if (i12 == i9) {
                Integer num = (Integer) this.U.get(Long.valueOf(j4));
                if (num != null) {
                    i8 = Math.max(num.intValue(), i8);
                }
                Integer num2 = (Integer) this.V.get(Long.valueOf(j4));
                if (num2 != null) {
                    i8 = Math.max(num2.intValue(), i8);
                }
            }
            if (!this.o0) {
                int i20 = q28.r;
                if (z4) {
                    getNotificationCenter().k(i20, Boolean.TRUE);
                } else {
                    getNotificationCenter().k(i20, new Object[0]);
                    getNotificationCenter().k(q28.g0, Long.valueOf(j4), Boolean.FALSE, null);
                }
            }
            getMessagesStorage().a.b(new mk7(this, j4, (byte) 18));
            i5 = i8;
            i6 = 3;
        } else {
            i4 = i2;
            j3 = 0;
            i5 = i3;
            i6 = 3;
        }
        if (i4 == i6) {
            return;
        }
        if (cm3.B(j4)) {
            int i21 = (int) (j & 4294967295L);
            if (i4 == 1) {
                getSecretChatHelper().r(c1(Integer.valueOf(i21)), null);
                return;
            } else {
                getSecretChatHelper().f(i21, z);
                return;
            }
        }
        TLRPC.InputPeer n1 = inputPeer == null ? n1(j) : inputPeer;
        boolean z7 = n1 instanceof TLRPC.TL_inputPeerChannel;
        int i22 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (z7 && i4 == 0) {
            z2 = false;
        } else {
            if (i5 <= 0 || i5 == Integer.MAX_VALUE) {
                z2 = false;
            } else {
                LongSparseIntArray longSparseIntArray = this.Z;
                z2 = false;
                longSparseIntArray.put(j4, Math.max(longSparseIntArray.get(j4, 0), i5));
            }
            if (j2 == j3) {
                try {
                    nativeByteBuffer = new NativeByteBuffer(n1.getObjectSize() + 28);
                } catch (Exception e) {
                    e = e;
                    z3 = true;
                    nativeByteBuffer = null;
                }
                try {
                    nativeByteBuffer.writeInt32(13);
                    nativeByteBuffer.writeInt64(j4);
                    nativeByteBuffer.writeBool(i12 != 0 ? true : z2);
                    nativeByteBuffer.writeInt32(i4);
                    nativeByteBuffer.writeInt32(i5);
                    nativeByteBuffer.writeBool(z);
                    n1.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    e = e2;
                    z3 = true;
                    lk4.g(e, z3);
                    B = getMessagesStorage().B(nativeByteBuffer);
                    if (!z7) {
                    }
                }
                B = getMessagesStorage().B(nativeByteBuffer);
                if (!z7) {
                    w2d w2dVar = new w2d();
                    w2dVar.peer = n1;
                    if (i5 > 0) {
                        i22 = i5;
                    }
                    w2dVar.max_id = i22;
                    w2dVar.just_clear = i4 != 0 ? true : z2;
                    w2dVar.revoke = z;
                    getConnectionsManager().sendRequest(w2dVar, new zn7(this, B, j4, i4, i5, z, n1), 64);
                    return;
                }
                if (i4 == 0) {
                    if (B != j3) {
                        getMessagesStorage().v1(B);
                        return;
                    }
                    return;
                }
                vwc vwcVar = new vwc();
                TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                vwcVar.channel = tL_inputChannel;
                vwcVar.for_everyone = z;
                tL_inputChannel.channel_id = n1.channel_id;
                tL_inputChannel.access_hash = n1.access_hash;
                if (i5 <= 0) {
                    i5 = Integer.MAX_VALUE;
                }
                vwcVar.max_id = i5;
                getConnectionsManager().sendRequest(vwcVar, new pk7(this, B, (byte) 14), 64);
                return;
            }
        }
        B = j2;
        if (!z7) {
        }
    }

    public final fp7 W0(long j) {
        dv6 dv6Var = this.I4;
        fp7 fp7Var = (fp7) dv6Var.f(j);
        if (fp7Var != null) {
            return fp7Var;
        }
        fp7 fp7Var2 = new fp7(this, j);
        dv6Var.k(j, fp7Var2);
        return fp7Var2;
    }

    public final boolean W2() {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        return (tL_webBrowserSettings == null || tL_webBrowserSettings.open_external_browser) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cd, code lost:
    
        r0.l(r12);
        r6.delete(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d5, code lost:
    
        if (z31.a == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d7, code lost:
    
        lk4.b("UPDATES CHANNEL " + r12 + " QUEUE PROCEED - OK");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ed, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W3(int i, long j) {
        dv6 dv6Var = this.S0;
        ArrayList arrayList = (ArrayList) dv6Var.f(j);
        if (arrayList == null) {
            return;
        }
        LongSparseIntArray longSparseIntArray = this.U0;
        int i2 = longSparseIntArray.get(j);
        if (!arrayList.isEmpty() && i2 != 0) {
            Collections.sort(arrayList, new am6((byte) 15));
            if (i == 2) {
                longSparseIntArray.put(j, ((TLRPC.Updates) arrayList.get(0)).pts);
            }
            boolean z = false;
            while (true) {
                int size = arrayList.size();
                LongSparseLongArray longSparseLongArray = this.T0;
                if (size > 0) {
                    TLRPC.Updates updates = (TLRPC.Updates) arrayList.get(0);
                    int i3 = updates.pts;
                    boolean z2 = i3 <= i2 ? 2 : updates.pts_count + i2 != i3;
                    if (!z2) {
                        f4(updates, true);
                        if (arrayList.size() <= 0) {
                            break;
                        }
                        arrayList.remove(0);
                        z = true;
                    } else if (!z2) {
                        if (arrayList.size() <= 0) {
                            break;
                        } else {
                            arrayList.remove(0);
                        }
                    } else {
                        long j2 = longSparseLongArray.get(j);
                        if (j2 == 0 || (!z && Math.abs(System.currentTimeMillis() - j2) > 1500)) {
                            if (z31.a) {
                                lk4.b("HOLE IN CHANNEL " + j + " UPDATES QUEUE - getChannelDifference ");
                            }
                            longSparseLongArray.delete(j);
                            dv6Var.l(j);
                            K0(j);
                            return;
                        }
                        if (z31.a) {
                            lk4.b("HOLE IN CHANNEL " + j + " UPDATES QUEUE - will wait more time");
                        }
                        if (z) {
                            longSparseLongArray.put(j, System.currentTimeMillis());
                            return;
                        }
                        return;
                    }
                } else {
                    break;
                }
            }
        } else {
            dv6Var.l(j);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (xg2.M(O0(java.lang.Long.valueOf(r14)), P0(r14), false) != r12) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x007d, code lost:
    
        if (r11.status.expires > (getConnectionsManager().getCurrentTime() - 30)) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean W4(final int i, int i2, final long j, final long j2, String str) {
        TLRPC.Chat O0;
        if (i >= 0) {
            dv6[] dv6VarArr = this.e0;
            if (i < dv6VarArr.length && j != 0) {
                long e = aee.h(aee.w0).e();
                if (j != e) {
                    if (j < 0) {
                        long j3 = -j;
                    } else {
                        TLRPC.User b2 = b2(Long.valueOf(j));
                        if (b2 != null) {
                            if (b2.id != getUserConfig().e()) {
                                TLRPC.UserStatus userStatus = b2.status;
                                if (userStatus != null && userStatus.expires != -100) {
                                    if (!this.f0.containsKey(Long.valueOf(b2.id))) {
                                    }
                                }
                            }
                        }
                        dv6 dv6Var = dv6VarArr[i];
                        if (dv6Var == null) {
                            dv6Var = new dv6();
                            dv6VarArr[i] = dv6Var;
                        }
                        dv6 dv6Var2 = (dv6) dv6Var.f(j);
                        if (dv6Var2 == null) {
                            dv6Var2 = new dv6();
                            dv6Var.k(j, dv6Var2);
                        }
                        if (dv6Var2.f(j2) == null) {
                            if (!cm3.B(j)) {
                                fad fadVar = new fad();
                                if (j2 != 0) {
                                    fadVar.top_msg_id = (int) j2;
                                    fadVar.flags |= 1;
                                }
                                TLRPC.InputPeer n1 = n1(j);
                                fadVar.peer = n1;
                                if ((!(n1 instanceof TLRPC.TL_inputPeerChannel) || ((O0 = O0(Long.valueOf(n1.channel_id))) != null && O0.megagroup)) && fadVar.peer != null) {
                                    if (i == 0) {
                                        fadVar.action = new TLRPC.TL_sendMessageTypingAction();
                                    } else if (i == 1) {
                                        fadVar.action = new TLRPC.TL_sendMessageRecordAudioAction();
                                    } else if (i == 2) {
                                        fadVar.action = new TLRPC.TL_sendMessageCancelAction();
                                    } else if (i == 3) {
                                        fadVar.action = new TLRPC.TL_sendMessageUploadDocumentAction();
                                    } else if (i == 4) {
                                        fadVar.action = new TLRPC.TL_sendMessageUploadPhotoAction();
                                    } else if (i == 5) {
                                        fadVar.action = new TLRPC.TL_sendMessageUploadVideoAction();
                                    } else if (i == 6) {
                                        fadVar.action = new TLRPC.TL_sendMessageGamePlayAction();
                                    } else if (i == 7) {
                                        fadVar.action = new TLRPC.TL_sendMessageRecordRoundAction();
                                    } else if (i == 8) {
                                        fadVar.action = new TLRPC.TL_sendMessageUploadRoundAction();
                                    } else if (i == 9) {
                                        fadVar.action = new TLRPC.TL_sendMessageUploadAudioAction();
                                    } else if (i == 10) {
                                        fadVar.action = new TLRPC.TL_sendMessageChooseStickerAction();
                                    } else if (i == 11) {
                                        TLRPC.TL_sendMessageEmojiInteractionSeen tL_sendMessageEmojiInteractionSeen = new TLRPC.TL_sendMessageEmojiInteractionSeen();
                                        tL_sendMessageEmojiInteractionSeen.emoticon = str;
                                        fadVar.action = tL_sendMessageEmojiInteractionSeen;
                                    }
                                    dv6Var2.k(j2, Boolean.TRUE);
                                    final byte b = 0;
                                    int sendRequest = getConnectionsManager().sendRequest(fadVar, new RequestDelegate(this) { // from class: uk7
                                        public final /* synthetic */ wp7 b;

                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            this.b = this;
                                        }

                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            switch (b) {
                                                case 0:
                                                    final byte b3 = 1;
                                                    final wp7 wp7Var = this.b;
                                                    final byte b4 = i;
                                                    final long j4 = j;
                                                    final long j5 = j2;
                                                    an.h3(new Runnable() { // from class: ul7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b3) {
                                                                case 0:
                                                                    wp7Var.y(j4, b4, j5);
                                                                    break;
                                                                default:
                                                                    wp7Var.y(j4, b4, j5);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b5 = 0;
                                                    final wp7 wp7Var2 = this.b;
                                                    final byte b6 = i;
                                                    final long j6 = j;
                                                    final long j7 = j2;
                                                    an.h3(new Runnable() { // from class: ul7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b5) {
                                                                case 0:
                                                                    wp7Var2.y(j6, b6, j7);
                                                                    break;
                                                                default:
                                                                    wp7Var2.y(j6, b6, j7);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                            }
                                        }
                                    }, 2);
                                    if (i2 != 0) {
                                        getConnectionsManager().bindRequestToGuid(sendRequest, i2);
                                        return true;
                                    }
                                    return true;
                                }
                            } else if (i == 0) {
                                TLRPC.EncryptedChat c1 = c1(Integer.valueOf((int) (j & 4294967295L)));
                                byte[] bArr = c1.auth_key;
                                if (bArr != null && bArr.length > 1 && (c1 instanceof TLRPC.TL_encryptedChat)) {
                                    cad cadVar = new cad();
                                    e3c e3cVar = new e3c();
                                    cadVar.peer = e3cVar;
                                    e3cVar.chat_id = c1.id;
                                    e3cVar.access_hash = c1.access_hash;
                                    cadVar.typing = true;
                                    dv6Var2.k(j2, Boolean.TRUE);
                                    final byte b3 = 1;
                                    int sendRequest2 = getConnectionsManager().sendRequest(cadVar, new RequestDelegate(this) { // from class: uk7
                                        public final /* synthetic */ wp7 b;

                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            this.b = this;
                                        }

                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            switch (b3) {
                                                case 0:
                                                    final byte b32 = 1;
                                                    final wp7 wp7Var = this.b;
                                                    final int b4 = i;
                                                    final long j4 = j;
                                                    final long j5 = j2;
                                                    an.h3(new Runnable() { // from class: ul7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b32) {
                                                                case 0:
                                                                    wp7Var.y(j4, b4, j5);
                                                                    break;
                                                                default:
                                                                    wp7Var.y(j4, b4, j5);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b5 = 0;
                                                    final wp7 wp7Var2 = this.b;
                                                    final int b6 = i;
                                                    final long j6 = j;
                                                    final long j7 = j2;
                                                    an.h3(new Runnable() { // from class: ul7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b5) {
                                                                case 0:
                                                                    wp7Var2.y(j6, b6, j7);
                                                                    break;
                                                                default:
                                                                    wp7Var2.y(j6, b6, j7);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                            }
                                        }
                                    }, 2);
                                    if (i2 != 0) {
                                        getConnectionsManager().bindRequestToGuid(sendRequest2, i2);
                                    }
                                }
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void X(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, int i, boolean z, int i2) {
        Y(arrayList, arrayList2, encryptedChat, j, z, i2, false, 0L, null, i);
    }

    public final int X0(TLRPC.Dialog dialog) {
        if (dialog == null) {
            return 0;
        }
        int i = dialog.unread_count;
        TLRPC.Chat O0 = O0(Long.valueOf(-dialog.id));
        if (O0 == null || !(O0.forum || O0.monoforum)) {
            return i;
        }
        this.m4.i(-dialog.id);
        return h1e.w[0];
    }

    public final boolean X2(String str) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings != null && str != null) {
            String L0 = an.L0(str, false);
            if (L0 == null) {
                L0 = an.L0("//".concat(str), false);
            }
            if (!(tL_webBrowserSettings.open_external_browser ? !i2(L0, tL_webBrowserSettings.inapp_exceptions) : i2(L0, tL_webBrowserSettings.external_exceptions))) {
                return true;
            }
        }
        return false;
    }

    public final boolean X3(TLRPC.Message message) {
        TLRPC.TL_messageReactions tL_messageReactions;
        if (message == null || cm3.n(message.peer_id) != getUserConfig().e() || (tL_messageReactions = message.reactions) == null || !tL_messageReactions.reactions_as_tags || tL_messageReactions.results == null) {
            return false;
        }
        long X1 = hh7.X1(getUserConfig().e(), message);
        boolean z = false;
        for (int i = 0; i < message.reactions.results.size(); i++) {
            if (N5(X1, kl9.d(message.reactions.results.get(i).reaction), false)) {
                z = true;
            }
        }
        return z;
    }

    public final void X4(int i, long j) {
        ayc aycVar = new ayc();
        aycVar.boosts = i;
        aycVar.channel = j1(j);
        getConnectionsManager().sendRequest(aycVar, new pk7(this, j, (byte) 13));
    }

    public final void Y(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, boolean z, int i, boolean z2, long j2, TLMethod tLMethod, int i2) {
        Z(arrayList, arrayList2, encryptedChat, j, z, i, z2, j2, tLMethod, i2, false, 0);
    }

    public final ArrayList Y0(int i) {
        ArrayList arrayList = (ArrayList) this.w.get(i);
        return arrayList == null ? new ArrayList() : arrayList;
    }

    public final boolean Y2() {
        if (W2()) {
            return false;
        }
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        return tL_webBrowserSettings == null || tL_webBrowserSettings.display_close_button;
    }

    public final void Y3(LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2) {
        an.h3(new pt6((Object) this, (Object) longSparseIntArray, (Object) longSparseIntArray2, (byte) 27));
    }

    public final void Y4(int i, long j) {
        this.d4.edit().putInt("chatPendingRequests" + j, i).apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, boolean z, int i, boolean z2, long j2, TLMethod tLMethod, int i2, boolean z3, int i3) {
        int i4;
        byte b;
        byte b2;
        long j3;
        ArrayList<Integer> arrayList3;
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2;
        long B;
        x2d x2dVar;
        boolean z4;
        NativeByteBuffer nativeByteBuffer3;
        long B2;
        wwc wwcVar;
        boolean z6;
        NativeByteBuffer nativeByteBuffer4;
        NativeByteBuffer nativeByteBuffer5;
        boolean z7;
        long B3;
        c3d c3dVar;
        byte b3;
        boolean z8;
        NativeByteBuffer nativeByteBuffer6;
        long B4;
        g3d g3dVar;
        long j4;
        char c;
        char c2;
        long j5 = j;
        boolean z9 = i == 1;
        char c3 = 5;
        boolean z10 = i == 5;
        boolean z11 = i == 9;
        if ((arrayList == null || arrayList.isEmpty()) && j2 == 0) {
            return;
        }
        if (j2 == 0) {
            if (j5 == 0 || !cm3.y(j5)) {
                j4 = 0;
            } else {
                TLRPC.Chat O0 = O0(Long.valueOf(-j5));
                j4 = xg2.T(O0) ? O0.id : 0L;
            }
            if (z2) {
                arrayList3 = null;
            } else {
                ArrayList<Integer> arrayList4 = new ArrayList<>();
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    Integer num = (Integer) arrayList.get(i5);
                    if (num.intValue() > 0) {
                        arrayList4.add(num);
                    }
                }
                arrayList3 = arrayList4;
            }
            if (z9) {
                getMessagesStorage().T0(j5, arrayList, true, false, 1, 0);
                j5 = j;
                i4 = i2;
                c = 5;
            } else if (z10) {
                if (i == 5) {
                    qh9 f = qh9.f(this.currentAccount);
                    int size2 = arrayList.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        Integer num2 = (Integer) obj;
                        num2.getClass();
                        ArrayList arrayList5 = f.c;
                        int i7 = 0;
                        while (true) {
                            if (i7 >= arrayList5.size()) {
                                c2 = c3;
                                break;
                            }
                            ph9 ph9Var = (ph9) arrayList5.get(i7);
                            c2 = c3;
                            if (ph9Var.h.contains(num2)) {
                                ph9Var.h.remove(num2);
                                if (ph9Var.a() <= 0) {
                                    arrayList5.remove(ph9Var);
                                }
                                q28.f(f.a).k(q28.H1, new Object[0]);
                            } else {
                                i7++;
                                c3 = c2;
                            }
                        }
                        c3 = c2;
                    }
                }
                c = c3;
                j5 = j;
                i4 = i2;
                getMessagesStorage().T0(j5, arrayList, true, false, 5, i4);
            } else {
                c = 5;
                if (z11) {
                    j5 = j;
                    i4 = i2;
                    getMessagesStorage().T0(j5, arrayList, true, false, 9, i4);
                } else {
                    if (j4 == 0) {
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            hh7 hh7Var = (hh7) this.a0.get(((Integer) arrayList.get(i8)).intValue());
                            if (hh7Var != null) {
                                hh7Var.Z = true;
                            }
                        }
                    } else {
                        y3(arrayList, j);
                    }
                    i4 = i2;
                    getMessagesStorage().T0(j, arrayList, true, z, 0, i4);
                    j5 = j;
                    j3 = j4;
                    getMessagesStorage().X1(j5, j3, arrayList, null);
                    q28 notificationCenter = getNotificationCenter();
                    Long valueOf = Long.valueOf(j3);
                    Boolean valueOf2 = Boolean.valueOf(z9);
                    Boolean valueOf3 = Boolean.valueOf(z3);
                    Integer valueOf4 = Integer.valueOf(i3);
                    b = 0;
                    Object[] objArr = new Object[6];
                    objArr[0] = arrayList;
                    objArr[1] = valueOf;
                    b2 = 2;
                    objArr[2] = valueOf2;
                    objArr[3] = Boolean.FALSE;
                    objArr[4] = valueOf3;
                    objArr[c] = valueOf4;
                    notificationCenter.k(q28.v, objArr);
                }
            }
            j3 = j4;
            q28 notificationCenter2 = getNotificationCenter();
            Long valueOf5 = Long.valueOf(j3);
            Boolean valueOf22 = Boolean.valueOf(z9);
            Boolean valueOf32 = Boolean.valueOf(z3);
            Integer valueOf42 = Integer.valueOf(i3);
            b = 0;
            Object[] objArr2 = new Object[6];
            objArr2[0] = arrayList;
            objArr2[1] = valueOf5;
            b2 = 2;
            objArr2[2] = valueOf22;
            objArr2[3] = Boolean.FALSE;
            objArr2[4] = valueOf32;
            objArr2[c] = valueOf42;
            notificationCenter2.k(q28.v, objArr2);
        } else {
            i4 = i2;
            b = 0;
            b2 = 2;
            j3 = tLMethod instanceof wwc ? ((wwc) tLMethod).channel.channel_id : 0L;
            arrayList3 = null;
        }
        if (z2) {
            return;
        }
        if (z9) {
            if (tLMethod instanceof g3d) {
                g3dVar = (g3d) tLMethod;
                B4 = j2;
            } else {
                g3d g3dVar2 = new g3d();
                g3dVar2.id = arrayList3;
                g3dVar2.peer = n1(j5);
                try {
                    nativeByteBuffer6 = new NativeByteBuffer(g3dVar2.getObjectSize() + 12);
                } catch (Exception e) {
                    e = e;
                    z8 = true;
                    nativeByteBuffer6 = null;
                }
                try {
                    nativeByteBuffer6.writeInt32(24);
                    nativeByteBuffer6.writeInt64(j5);
                    g3dVar2.serializeToStream(nativeByteBuffer6);
                } catch (Exception e2) {
                    e = e2;
                    z8 = true;
                    lk4.g(e, z8);
                    B4 = getMessagesStorage().B(nativeByteBuffer6);
                    g3dVar = g3dVar2;
                    getConnectionsManager().sendRequest(g3dVar, new pk7(this, B4, b));
                    return;
                }
                B4 = getMessagesStorage().B(nativeByteBuffer6);
                g3dVar = g3dVar2;
            }
            getConnectionsManager().sendRequest(g3dVar, new pk7(this, B4, b));
            return;
        }
        if (z10) {
            if (tLMethod instanceof c3d) {
                c3dVar = (c3d) tLMethod;
                B3 = j2;
                b3 = 1;
            } else {
                c3d c3dVar2 = new c3d();
                c3dVar2.id = new ArrayList<>();
                c3dVar2.id = arrayList3;
                c3dVar2.shortcut_id = i4;
                try {
                    nativeByteBuffer5 = new NativeByteBuffer(c3dVar2.getObjectSize() + 16);
                } catch (Exception e3) {
                    e = e3;
                    z6 = true;
                    nativeByteBuffer4 = null;
                }
                try {
                    nativeByteBuffer5.writeInt32(q28.n1);
                    nativeByteBuffer5.writeInt64(j5);
                    nativeByteBuffer5.writeInt32(i4);
                    c3dVar2.serializeToStream(nativeByteBuffer5);
                    z7 = true;
                } catch (Exception e4) {
                    e = e4;
                    nativeByteBuffer4 = nativeByteBuffer5;
                    z6 = true;
                    lk4.g(e, z6);
                    nativeByteBuffer5 = nativeByteBuffer4;
                    z7 = z6;
                    B3 = getMessagesStorage().B(nativeByteBuffer5);
                    c3dVar = c3dVar2;
                    b3 = z7;
                    getConnectionsManager().sendRequest(c3dVar, new pk7(this, B3, b3));
                    return;
                }
                B3 = getMessagesStorage().B(nativeByteBuffer5);
                c3dVar = c3dVar2;
                b3 = z7;
            }
            getConnectionsManager().sendRequest(c3dVar, new pk7(this, B3, b3));
            return;
        }
        if (j3 != 0) {
            if (tLMethod != null) {
                wwcVar = (wwc) tLMethod;
                B2 = j2;
            } else {
                wwc wwcVar2 = new wwc();
                wwcVar2.id = arrayList3;
                wwcVar2.channel = j1(j3);
                try {
                    nativeByteBuffer3 = new NativeByteBuffer(wwcVar2.getObjectSize() + 12);
                } catch (Exception e5) {
                    e = e5;
                    z4 = true;
                    nativeByteBuffer3 = null;
                }
                try {
                    nativeByteBuffer3.writeInt32(24);
                    nativeByteBuffer3.writeInt64(j5);
                    wwcVar2.serializeToStream(nativeByteBuffer3);
                } catch (Exception e6) {
                    e = e6;
                    z4 = true;
                    lk4.g(e, z4);
                    B2 = getMessagesStorage().B(nativeByteBuffer3);
                    wwcVar = wwcVar2;
                    getConnectionsManager().sendRequest(wwcVar, new qk7(this, j3, B2, (byte) 0));
                    return;
                }
                B2 = getMessagesStorage().B(nativeByteBuffer3);
                wwcVar = wwcVar2;
            }
            getConnectionsManager().sendRequest(wwcVar, new qk7(this, j3, B2, (byte) 0));
            return;
        }
        if (arrayList2 == null || encryptedChat == null || arrayList2.isEmpty()) {
            nativeByteBuffer = null;
        } else {
            nativeByteBuffer = null;
            getSecretChatHelper().t(encryptedChat, arrayList2, null);
        }
        if (tLMethod instanceof x2d) {
            x2dVar = (x2d) tLMethod;
            B = j2;
        } else {
            x2d x2dVar2 = new x2d();
            x2dVar2.id = arrayList3;
            x2dVar2.revoke = z;
            try {
                nativeByteBuffer2 = new NativeByteBuffer(x2dVar2.getObjectSize() + 12);
            } catch (Exception e7) {
                e = e7;
                nativeByteBuffer2 = nativeByteBuffer;
            }
            try {
                nativeByteBuffer2.writeInt32(24);
                nativeByteBuffer2.writeInt64(j5);
                x2dVar2.serializeToStream(nativeByteBuffer2);
            } catch (Exception e8) {
                e = e8;
                lk4.g(e, true);
                B = getMessagesStorage().B(nativeByteBuffer2);
                x2dVar = x2dVar2;
                getConnectionsManager().sendRequest(x2dVar, new pk7(this, B, b2));
            }
            B = getMessagesStorage().B(nativeByteBuffer2);
            x2dVar = x2dVar2;
        }
        getConnectionsManager().sendRequest(x2dVar, new pk7(this, B, b2));
    }

    public final void Z0() {
        ms7 messagesStorage = getMessagesStorage();
        messagesStorage.J();
        int i = messagesStorage.r;
        ms7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.J();
        int i2 = messagesStorage2.n;
        ms7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.J();
        a1(i, i2, messagesStorage3.s, false);
    }

    public final void Z3(long j, hhc hhcVar) {
        dv6 dv6Var = new dv6(hhcVar.participants.size());
        boolean z = false;
        for (int i = 0; i < hhcVar.participants.size(); i++) {
            TLRPC.ChannelParticipant channelParticipant = hhcVar.participants.get(i);
            dv6Var.k(hh7.F1(channelParticipant.peer), channelParticipant);
        }
        ms7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new xo6((Object) messagesStorage, j, (Object) dv6Var, (byte) 12));
        an.h3(new f91((Object) this, j, (Object) dv6Var, z, (byte) 5));
    }

    public final void Z4(boolean z) {
        sfc sfcVar = this.k5;
        if (sfcVar != null) {
            if (!sfcVar.sensitive_can_change) {
                return;
            } else {
                sfcVar.sensitive_enabled = z;
            }
        }
        if (this.Q3 == null) {
            this.Q3 = new HashSet();
        }
        Set set = this.Q3;
        if (z) {
            set.add("sensitive");
        } else {
            set.remove("sensitive");
        }
        SharedPreferences sharedPreferences = this.d4;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putStringSet("ignoreRestrictionReasons", this.Q3).apply();
        }
        atc atcVar = new atc();
        atcVar.sensitive_enabled = z;
        getConnectionsManager().sendRequest(atcVar, new bj2((byte) 2));
    }

    public final void a(long j, boolean z) {
        TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j);
        if (dialog == null) {
            return;
        }
        if (z) {
            this.A0.k(j, dialog);
        } else {
            this.z0.k(j, dialog);
            this.y.remove(dialog);
            o5(null);
        }
        getNotificationCenter().k(q28.r, Boolean.TRUE);
    }

    public final void a0(long j, long j2, ArrayList arrayList) {
        getMessagesStorage().a.b(new jk7(this, arrayList, j2, j));
    }

    public final void a1(int i, int i2, int i3, boolean z) {
        if (d3b.n(this.currentAccount).a) {
            return;
        }
        r4(pwa.e, pwa.f);
        ms7 messagesStorage = getMessagesStorage();
        messagesStorage.J();
        if (messagesStorage.r == 0) {
            h3();
            return;
        }
        if (z || !this.d2) {
            byte b = 1;
            this.d2 = true;
            yhd yhdVar = new yhd();
            yhdVar.pts = i;
            yhdVar.date = i2;
            yhdVar.qts = i3;
            if (this.e2) {
                yhdVar.flags |= 1;
                if (a.n()) {
                    yhdVar.pts_total_limit = 5000;
                } else {
                    yhdVar.pts_total_limit = 1000;
                }
                this.e2 = false;
            }
            if (yhdVar.date == 0) {
                yhdVar.date = getConnectionsManager().getCurrentTime();
            }
            if (z31.a) {
                StringBuilder p = rw2.p("start getDifference with date = ", i2, " pts = ", i, " qts = ");
                p.append(i3);
                lk4.b(p.toString());
                lk4.b("getDifference: isUpdating = true");
            }
            getConnectionsManager().setIsUpdating(true);
            getConnectionsManager().sendRequest(yhdVar, new n07(this, i2, i3, b));
        }
    }

    public final long a2(int i) {
        if (i == 0) {
            return this.d1;
        }
        if (i == 1) {
            return this.e1;
        }
        if (i == 2) {
            return this.f1;
        }
        return 0L;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:493:0x0abd, code lost:
    
        if (getConnectionsManager().getCurrentTime() > r6) goto L427;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a3(TLRPC.TL_help_appConfig tL_help_appConfig) {
        int i;
        boolean z;
        char c;
        TLRPC.TL_jsonObject tL_jsonObject;
        int i2;
        boolean z2;
        int i3;
        int i4;
        TLRPC.TL_jsonObject tL_jsonObject2;
        boolean z3;
        long parseLong;
        boolean z4;
        int i5;
        boolean N4;
        HashMap hashMap;
        TLRPC.TL_jsonObject tL_jsonObject3;
        int i6;
        int i7;
        int i8;
        int i9;
        int intValue;
        int i10;
        ArrayList<TLRPC.TL_jsonObjectValue> arrayList;
        char c2;
        int i11;
        int i12;
        char c3;
        int i13;
        HashMap hashMap2;
        int i14;
        int i15;
        if (tL_help_appConfig != null) {
            TLRPC.JSONValue jSONValue = tL_help_appConfig.config;
            if (jSONValue instanceof TLRPC.TL_jsonObject) {
                TLRPC.TL_jsonObject tL_jsonObject4 = (TLRPC.TL_jsonObject) jSONValue;
                SharedPreferences.Editor edit = this.d4.edit();
                this.Q3 = new HashSet();
                this.d4.edit().remove("ignoreRestrictionReasons").apply();
                boolean a = this.r4.a(edit, tL_jsonObject4);
                int size = tL_jsonObject4.value.size();
                boolean z6 = a;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                TLRPC.TL_jsonObject tL_jsonObject5 = null;
                boolean z7 = false;
                while (i16 < size) {
                    TLRPC.TL_jsonObjectValue tL_jsonObjectValue = tL_jsonObject4.value.get(i16);
                    String str = tL_jsonObjectValue.key;
                    str.getClass();
                    switch (str.hashCode()) {
                        case -2031587591:
                            if (str.equals("telegram_antispam_user_id")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1688620344:
                            if (str.equals("dialog_filters_tooltip")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1318497457:
                            if (str.equals("ignore_restriction_reasons")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1133154193:
                            if (str.equals("lite_app_options")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1086302656:
                            if (str.equals("lite_device_class")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1032177933:
                            if (str.equals("emojies_send_dice")) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        case -538467216:
                            if (str.equals("ton_stakedice_stake_suggested_amounts")) {
                                c = 6;
                                break;
                            }
                            c = 65535;
                            break;
                        case -381432266:
                            if (str.equals("premium_promo_order")) {
                                c = 7;
                                break;
                            }
                            c = 65535;
                            break;
                        case -297801185:
                            if (str.equals("business_promo_order")) {
                                c = '\b';
                                break;
                            }
                            c = 65535;
                            break;
                        case -232883529:
                            if (str.equals("emojies_send_dice_success")) {
                                c = '\t';
                                break;
                            }
                            c = 65535;
                            break;
                        case 59202071:
                            if (str.equals("stargifts_craft_attribute_permilles")) {
                                c = '\n';
                                break;
                            }
                            c = 65535;
                            break;
                        case 222975416:
                            if (str.equals("gif_search_emojies")) {
                                c = 11;
                                break;
                            }
                            c = 65535;
                            break;
                        case 280936278:
                            if (str.equals("stories_posting")) {
                                c = '\f';
                                break;
                            }
                            c = 65535;
                            break;
                        case 812427767:
                            if (str.equals("login_google_oauth_client_id")) {
                                c = '\r';
                                break;
                            }
                            c = 65535;
                            break;
                        case 992898905:
                            if (str.equals("inapp_update_check_delay")) {
                                c = 14;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1181024400:
                            if (str.equals("stars_groupcall_message_limits")) {
                                c = 15;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1366527782:
                            if (str.equals("transcribe_audio_trial_cooldown_until")) {
                                c = 16;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1468149675:
                            if (str.equals("transcribe_audio_trial_weekly_number")) {
                                c = 17;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1520575749:
                            if (str.equals("whitelisted_bots")) {
                                c = 18;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1620518362:
                            if (str.equals("android_database_migration")) {
                                c = 19;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1637671355:
                            if (str.equals("web_app_allowed_protocols")) {
                                c = 20;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1850325103:
                            if (str.equals("emojies_sounds")) {
                                c = 21;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1953570861:
                            if (str.equals("starref_start_param_prefixes")) {
                                c = 22;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    switch (c) {
                        case 0:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue2 = tL_jsonObjectValue.value;
                            if (jSONValue2 instanceof TLRPC.TL_jsonString) {
                                try {
                                    parseLong = Long.parseLong(((TLRPC.TL_jsonString) jSONValue2).value);
                                } catch (Exception e) {
                                    lk4.g(e, true);
                                }
                                if (parseLong != this.R3) {
                                    this.R3 = parseLong;
                                    edit.putLong("telegramAntispamUserId", parseLong);
                                    z6 = true;
                                    z7 = z3;
                                    i18 = i4;
                                    tL_jsonObject5 = tL_jsonObject2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                        case 1:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue3 = tL_jsonObjectValue.value;
                            if ((jSONValue3 instanceof TLRPC.TL_jsonBool) && (z4 = ((TLRPC.TL_jsonBool) jSONValue3).value) != this.s3) {
                                this.s3 = z4;
                                edit.putBoolean("showFiltersTooltip", z4);
                                getNotificationCenter().k(q28.S2, new Object[0]);
                                z6 = true;
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 2:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            HashSet hashSet = new HashSet();
                            TLRPC.JSONValue jSONValue4 = tL_jsonObjectValue.value;
                            if (jSONValue4 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray = (TLRPC.TL_jsonArray) jSONValue4;
                                int size2 = tL_jsonArray.value.size();
                                for (int i19 = 0; i19 < size2; i19++) {
                                    TLRPC.JSONValue jSONValue5 = tL_jsonArray.value.get(i19);
                                    if (jSONValue5 instanceof TLRPC.TL_jsonString) {
                                        hashSet.add(((TLRPC.TL_jsonString) jSONValue5).value.toLowerCase());
                                    }
                                }
                            }
                            if (!this.Q3.equals(hashSet)) {
                                this.Q3 = hashSet;
                                edit.putStringSet("ignoreRestrictionReasons", hashSet);
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 3:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue6 = tL_jsonObjectValue.value;
                            if (jSONValue6 instanceof TLRPC.TL_jsonObject) {
                                tL_jsonObject5 = (TLRPC.TL_jsonObject) jSONValue6;
                                z6 = z2;
                                z7 = z3;
                                i18 = i4;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 4:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue7 = tL_jsonObjectValue.value;
                            if ((jSONValue7 instanceof TLRPC.TL_jsonNumber) && (i5 = (int) ((TLRPC.TL_jsonNumber) jSONValue7).value) > 0) {
                                pwa.v(i5 - 1);
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 5:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            HashSet hashSet2 = new HashSet();
                            TLRPC.JSONValue jSONValue8 = tL_jsonObjectValue.value;
                            if (jSONValue8 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray2 = (TLRPC.TL_jsonArray) jSONValue8;
                                int size3 = tL_jsonArray2.value.size();
                                for (int i20 = 0; i20 < size3; i20++) {
                                    TLRPC.JSONValue jSONValue9 = tL_jsonArray2.value.get(i20);
                                    if (jSONValue9 instanceof TLRPC.TL_jsonString) {
                                        hashSet2.add(((TLRPC.TL_jsonString) jSONValue9).value.replace("️", ""));
                                    }
                                }
                            }
                            if (!this.E3.equals(hashSet2)) {
                                this.E3 = hashSet2;
                                edit.putStringSet("diceEmojies", hashSet2);
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 6:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue10 = tL_jsonObjectValue.value;
                            if (jSONValue10 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray3 = (TLRPC.TL_jsonArray) jSONValue10;
                                long[] jArr = new long[tL_jsonArray3.value.size()];
                                for (int i21 = 0; i21 < tL_jsonArray3.value.size(); i21++) {
                                    if (tL_jsonArray3.value.get(i21) instanceof TLRPC.TL_jsonNumber) {
                                        jArr[i21] = (long) ((TLRPC.TL_jsonNumber) tL_jsonArray3.value.get(i21)).value;
                                    }
                                }
                                if (!Arrays.equals(jArr, this.a4)) {
                                    this.a4 = jArr;
                                    edit.putString("tonStakediceStakeSuggestedAmounts", (String) DesugarArrays.stream(jArr).mapToObj(new rm7()).collect(Collectors.joining(",")));
                                    z6 = true;
                                    z7 = z3;
                                    i18 = i4;
                                    tL_jsonObject5 = tL_jsonObject2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                        case 7:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue11 = tL_jsonObjectValue.value;
                            if (jSONValue11 instanceof TLRPC.TL_jsonArray) {
                                N4 = N4("premiumFeaturesTypesToPosition", this.J0, edit, ((TLRPC.TL_jsonArray) jSONValue11).value);
                                z6 = z2 | N4;
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                        case '\b':
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue12 = tL_jsonObjectValue.value;
                            if (jSONValue12 instanceof TLRPC.TL_jsonArray) {
                                N4 = N4("businessFeaturesTypesToPosition", this.K0, edit, ((TLRPC.TL_jsonArray) jSONValue12).value);
                                z6 = z2 | N4;
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                        case '\t':
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            try {
                                hashMap = new HashMap();
                                TLRPC.JSONValue jSONValue13 = tL_jsonObjectValue.value;
                                if (jSONValue13 instanceof TLRPC.TL_jsonObject) {
                                    TLRPC.TL_jsonObject tL_jsonObject6 = (TLRPC.TL_jsonObject) jSONValue13;
                                    int size4 = tL_jsonObject6.value.size();
                                    int i22 = 0;
                                    while (i22 < size4) {
                                        TLRPC.TL_jsonObjectValue tL_jsonObjectValue2 = tL_jsonObject6.value.get(i22);
                                        TLRPC.JSONValue jSONValue14 = tL_jsonObjectValue2.value;
                                        if (jSONValue14 instanceof TLRPC.TL_jsonObject) {
                                            TLRPC.TL_jsonObject tL_jsonObject7 = (TLRPC.TL_jsonObject) jSONValue14;
                                            int size5 = tL_jsonObject7.value.size();
                                            int i23 = 0;
                                            int i24 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                            int i25 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                            while (i23 < size5) {
                                                TLRPC.TL_jsonObjectValue tL_jsonObjectValue3 = tL_jsonObject7.value.get(i23);
                                                TLRPC.TL_jsonObject tL_jsonObject8 = tL_jsonObject6;
                                                if (tL_jsonObjectValue3.value instanceof TLRPC.TL_jsonNumber) {
                                                    i8 = size4;
                                                    if ("value".equals(tL_jsonObjectValue3.key)) {
                                                        i9 = size5;
                                                        i25 = (int) ((TLRPC.TL_jsonNumber) tL_jsonObjectValue3.value).value;
                                                    } else {
                                                        i9 = size5;
                                                        if ("frame_start".equals(tL_jsonObjectValue3.key)) {
                                                            i24 = (int) ((TLRPC.TL_jsonNumber) tL_jsonObjectValue3.value).value;
                                                        }
                                                    }
                                                } else {
                                                    i8 = size4;
                                                    i9 = size5;
                                                }
                                                i23++;
                                                size5 = i9;
                                                tL_jsonObject6 = tL_jsonObject8;
                                                size4 = i8;
                                            }
                                            tL_jsonObject3 = tL_jsonObject6;
                                            i6 = size4;
                                            if (i24 != Integer.MAX_VALUE && (i7 = i25) != Integer.MAX_VALUE) {
                                                hashMap.put(tL_jsonObjectValue2.key.replace("️", ""), new gp7(i24, i7));
                                            }
                                        } else {
                                            tL_jsonObject3 = tL_jsonObject6;
                                            i6 = size4;
                                        }
                                        i22++;
                                        tL_jsonObject6 = tL_jsonObject3;
                                        size4 = i6;
                                    }
                                }
                            } catch (Exception e2) {
                                lk4.g(e2, true);
                            }
                            if (!this.G3.equals(hashMap)) {
                                this.G3 = hashMap;
                                SerializedData serializedData = new SerializedData();
                                serializedData.writeInt32(this.G3.size());
                                for (Map.Entry entry : this.G3.entrySet()) {
                                    serializedData.writeString((String) entry.getKey());
                                    gp7 gp7Var = (gp7) entry.getValue();
                                    serializedData.writeInt32(gp7Var.a);
                                    serializedData.writeInt32(gp7Var.b);
                                }
                                edit.putString("diceSuccess", Base64.encodeToString(serializedData.toByteArray(), 0));
                                serializedData.cleanup();
                                z6 = true;
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case '\n':
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue15 = tL_jsonObjectValue.value;
                            if (jSONValue15 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray4 = (TLRPC.TL_jsonArray) jSONValue15;
                                int[][] iArr = new int[tL_jsonArray4.value.size()][];
                                for (int i26 = 0; i26 < tL_jsonArray4.value.size(); i26++) {
                                    if (tL_jsonArray4.value.get(i26) instanceof TLRPC.TL_jsonArray) {
                                        TLRPC.TL_jsonArray tL_jsonArray5 = (TLRPC.TL_jsonArray) tL_jsonArray4.value.get(i26);
                                        iArr[i26] = new int[tL_jsonArray5.value.size()];
                                        for (int i27 = 0; i27 < tL_jsonArray5.value.size(); i27++) {
                                            if (tL_jsonArray5.value.get(i27) instanceof TLRPC.TL_jsonNumber) {
                                                iArr[i26][i27] = (int) ((TLRPC.TL_jsonNumber) tL_jsonArray5.value.get(i27)).value;
                                            }
                                        }
                                    }
                                }
                                if (!Arrays.deepEquals(iArr, this.b4)) {
                                    this.b4 = iArr;
                                    edit.putString("stargiftsCraftAttributesPermilles", (String) DesugarArrays.stream(iArr).map(new k20((byte) 14)).collect(Collectors.joining(",,")));
                                    z7 = z3;
                                    i18 = i4;
                                    tL_jsonObject5 = tL_jsonObject2;
                                    z6 = true;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 11:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            ArrayList arrayList2 = new ArrayList();
                            TLRPC.JSONValue jSONValue16 = tL_jsonObjectValue.value;
                            if (jSONValue16 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray6 = (TLRPC.TL_jsonArray) jSONValue16;
                                int size6 = tL_jsonArray6.value.size();
                                for (int i28 = 0; i28 < size6; i28++) {
                                    TLRPC.JSONValue jSONValue17 = tL_jsonArray6.value.get(i28);
                                    if (jSONValue17 instanceof TLRPC.TL_jsonString) {
                                        arrayList2.add(((TLRPC.TL_jsonString) jSONValue17).value.replace("️", ""));
                                    }
                                }
                            }
                            if (!this.D3.equals(arrayList2)) {
                                this.D3 = arrayList2;
                                SerializedData serializedData2 = new SerializedData();
                                serializedData2.writeInt32(this.D3.size());
                                int size7 = this.D3.size();
                                for (int i29 = 0; i29 < size7; i29++) {
                                    serializedData2.writeString((String) this.D3.get(i29));
                                }
                                edit.putString("gifSearchEmojies", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case '\f':
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue18 = tL_jsonObjectValue.value;
                            if (jSONValue18 instanceof TLRPC.TL_jsonString) {
                                TLRPC.TL_jsonString tL_jsonString = (TLRPC.TL_jsonString) jSONValue18;
                                if (!TextUtils.equals(tL_jsonString.value, this.X3)) {
                                    String str2 = tL_jsonString.value;
                                    this.X3 = str2;
                                    edit.putString("storiesPosting", str2);
                                    z6 = true;
                                    z7 = true;
                                    i18 = i4;
                                    tL_jsonObject5 = tL_jsonObject2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                        case '\r':
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue19 = tL_jsonObjectValue.value;
                            if (jSONValue19 instanceof TLRPC.TL_jsonString) {
                                String str3 = ((TLRPC.TL_jsonString) jSONValue19).value;
                                if (!Objects.equals(z31.h, str3)) {
                                    z31.h = str3;
                                    edit.putString("googleAuthClientId", str3);
                                    z6 = true;
                                    z7 = z3;
                                    i18 = i4;
                                    tL_jsonObject5 = tL_jsonObject2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                        case 14:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue20 = tL_jsonObjectValue.value;
                            if (jSONValue20 instanceof TLRPC.TL_jsonNumber) {
                                double d = ((TLRPC.TL_jsonNumber) jSONValue20).value;
                                if (d != this.m3) {
                                    int i30 = (int) d;
                                    this.m3 = i30;
                                    edit.putInt("updateCheckDelay", i30);
                                }
                                z6 = z2;
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                break;
                            } else {
                                if ((jSONValue20 instanceof TLRPC.TL_jsonString) && (intValue = Utilities.z(((TLRPC.TL_jsonString) jSONValue20).value).intValue()) != this.m3) {
                                    this.m3 = intValue;
                                    edit.putInt("updateCheckDelay", intValue);
                                }
                                z6 = z2;
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                            }
                            z6 = true;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 15:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue21 = tL_jsonObjectValue.value;
                            if (jSONValue21 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray7 = (TLRPC.TL_jsonArray) jSONValue21;
                                int size8 = tL_jsonArray7.value.size() * 7;
                                int[] iArr2 = new int[size8];
                                int i31 = 0;
                                while (i31 < tL_jsonArray7.value.size()) {
                                    TLRPC.JSONValue jSONValue22 = tL_jsonArray7.value.get(i31);
                                    if (jSONValue22 instanceof TLRPC.TL_jsonObject) {
                                        ArrayList<TLRPC.TL_jsonObjectValue> arrayList3 = ((TLRPC.TL_jsonObject) jSONValue22).value;
                                        int size9 = arrayList3.size();
                                        for (int i32 = 0; i32 < size9; i32 = i12) {
                                            int i33 = i32 + 1;
                                            TLRPC.TL_jsonObjectValue tL_jsonObjectValue4 = arrayList3.get(i32);
                                            TLRPC.JSONValue jSONValue23 = tL_jsonObjectValue4.value;
                                            if (jSONValue23 instanceof TLRPC.TL_jsonNumber) {
                                                i10 = i31;
                                                arrayList = arrayList3;
                                                int i34 = (int) ((TLRPC.TL_jsonNumber) jSONValue23).value;
                                                String str4 = tL_jsonObjectValue4.key;
                                                str4.getClass();
                                                switch (str4.hashCode()) {
                                                    case -1544802595:
                                                        if (str4.equals("text_length_max")) {
                                                            c3 = 0;
                                                            break;
                                                        }
                                                        c3 = 65535;
                                                        break;
                                                    case -1186480213:
                                                        if (str4.equals("pin_period")) {
                                                            c3 = 1;
                                                            break;
                                                        }
                                                        c3 = 65535;
                                                        break;
                                                    case 109757537:
                                                        if (str4.equals("stars")) {
                                                            c3 = 2;
                                                            break;
                                                        }
                                                        c3 = 65535;
                                                        break;
                                                    case 1686749675:
                                                        if (str4.equals("emoji_max")) {
                                                            c3 = 3;
                                                            break;
                                                        }
                                                        c3 = 65535;
                                                        break;
                                                    default:
                                                        c3 = 65535;
                                                        break;
                                                }
                                                switch (c3) {
                                                    case 0:
                                                        i13 = 2;
                                                        break;
                                                    case 1:
                                                        i13 = 1;
                                                        break;
                                                    case 2:
                                                        i13 = 0;
                                                        break;
                                                    case 3:
                                                        i13 = 3;
                                                        break;
                                                    default:
                                                        i13 = -1;
                                                        break;
                                                }
                                                if (i13 >= 0) {
                                                    iArr2[(i10 * 7) + i13] = i34;
                                                }
                                            } else {
                                                i10 = i31;
                                                arrayList = arrayList3;
                                                if (jSONValue23 instanceof TLRPC.TL_jsonString) {
                                                    String str5 = ((TLRPC.TL_jsonString) jSONValue23).value;
                                                    String str6 = tL_jsonObjectValue4.key;
                                                    str6.getClass();
                                                    switch (str6.hashCode()) {
                                                        case -1354842834:
                                                            if (str6.equals("color1")) {
                                                                c2 = 0;
                                                                break;
                                                            }
                                                            c2 = 65535;
                                                            break;
                                                        case -1354842833:
                                                            if (str6.equals("color2")) {
                                                                c2 = 1;
                                                                break;
                                                            }
                                                            c2 = 65535;
                                                            break;
                                                        case -628825439:
                                                            if (str6.equals("color_bg")) {
                                                                c2 = 2;
                                                                break;
                                                            }
                                                            c2 = 65535;
                                                            break;
                                                        default:
                                                            c2 = 65535;
                                                            break;
                                                    }
                                                    switch (c2) {
                                                        case 0:
                                                            i11 = 4;
                                                            break;
                                                        case 1:
                                                            i11 = 5;
                                                            break;
                                                        case 2:
                                                            i11 = 6;
                                                            break;
                                                        default:
                                                            i11 = -1;
                                                            break;
                                                    }
                                                    if (i11 >= 0) {
                                                        try {
                                                            i12 = i33;
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            i12 = i33;
                                                        }
                                                        try {
                                                            iArr2[(i10 * 7) + i11] = (int) Long.parseLong("FF" + str5, 16);
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                            lk4.g(e, true);
                                                            i31 = i10;
                                                            arrayList3 = arrayList;
                                                        }
                                                        i31 = i10;
                                                        arrayList3 = arrayList;
                                                    }
                                                }
                                            }
                                            i12 = i33;
                                            i31 = i10;
                                            arrayList3 = arrayList;
                                        }
                                    }
                                    i31++;
                                }
                                int[] iArr3 = this.Z3;
                                if (iArr3 != null && size8 == iArr3.length) {
                                    for (int i35 = 0; i35 < size8; i35++) {
                                        if (iArr2[i35] == iArr3[i35]) {
                                        }
                                    }
                                }
                                this.Z3 = iArr2;
                                edit.putString("starsGroupcallMessageLimits", (String) DesugarArrays.stream(iArr2).mapToObj(new yk7((byte) 1)).collect(Collectors.joining(",")));
                                z6 = true;
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 16:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue24 = tL_jsonObjectValue.value;
                            if (jSONValue24 instanceof TLRPC.TL_jsonNumber) {
                                i18 = (int) ((TLRPC.TL_jsonNumber) jSONValue24).value;
                                z6 = z2;
                                z7 = z3;
                                tL_jsonObject5 = tL_jsonObject2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                        case 17:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue25 = tL_jsonObjectValue.value;
                            if (jSONValue25 instanceof TLRPC.TL_jsonNumber) {
                                i17 = (int) ((TLRPC.TL_jsonNumber) jSONValue25).value;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 18:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            HashSet hashSet3 = new HashSet();
                            TLRPC.JSONValue jSONValue26 = tL_jsonObjectValue.value;
                            if (jSONValue26 instanceof TLRPC.TL_jsonArray) {
                                ArrayList<TLRPC.JSONValue> arrayList4 = ((TLRPC.TL_jsonArray) jSONValue26).value;
                                for (int i36 = 0; i36 < arrayList4.size(); i36++) {
                                    if (arrayList4.get(i36) instanceof TLRPC.TL_jsonNumber) {
                                        hashSet3.add(Long.valueOf((long) ((TLRPC.TL_jsonNumber) arrayList4.get(i36)).value));
                                    }
                                }
                            }
                            if (!hashSet3.equals(this.Y3)) {
                                this.Y3 = hashSet3;
                                edit.putStringSet("whitelistedBots", (Set) Collection.-EL.stream(hashSet3).map(new k20((byte) 13)).collect(Collectors.toCollection(new uo1((byte) 1))));
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 19:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue27 = tL_jsonObjectValue.value;
                            if (jSONValue27 instanceof TLRPC.TL_jsonBool) {
                                TLRPC.TL_jsonBool tL_jsonBool = (TLRPC.TL_jsonBool) jSONValue27;
                                if (tL_jsonBool.value != this.t3) {
                                    this.t3 = tL_jsonBool.value;
                                    edit.putBoolean("databaseMigrationEnabled", this.t3);
                                    if (this.t3) {
                                        ms7 messagesStorage = getMessagesStorage();
                                        messagesStorage.a.b(new iq7(messagesStorage, (byte) 21));
                                    }
                                    z6 = true;
                                    z7 = z3;
                                    i18 = i4;
                                    tL_jsonObject5 = tL_jsonObject2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                        case 20:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            HashSet hashSet4 = new HashSet();
                            TLRPC.JSONValue jSONValue28 = tL_jsonObjectValue.value;
                            if (jSONValue28 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray8 = (TLRPC.TL_jsonArray) jSONValue28;
                                int size10 = tL_jsonArray8.value.size();
                                for (int i37 = 0; i37 < size10; i37++) {
                                    TLRPC.JSONValue jSONValue29 = tL_jsonArray8.value.get(i37);
                                    if (jSONValue29 instanceof TLRPC.TL_jsonString) {
                                        hashSet4.add(((TLRPC.TL_jsonString) jSONValue29).value.toLowerCase());
                                    }
                                }
                            }
                            if (!this.P3.equals(hashSet4)) {
                                this.P3 = hashSet4;
                                edit.putStringSet("webAppAllowedProtocols", hashSet4);
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 21:
                            tL_jsonObject = tL_jsonObject4;
                            try {
                                hashMap2 = new HashMap();
                                TLRPC.JSONValue jSONValue30 = tL_jsonObjectValue.value;
                                if (jSONValue30 instanceof TLRPC.TL_jsonObject) {
                                    TLRPC.TL_jsonObject tL_jsonObject9 = (TLRPC.TL_jsonObject) jSONValue30;
                                    int size11 = tL_jsonObject9.value.size();
                                    int i38 = 0;
                                    while (i38 < size11) {
                                        i2 = size;
                                        try {
                                            TLRPC.TL_jsonObjectValue tL_jsonObjectValue5 = tL_jsonObject9.value.get(i38);
                                            TLRPC.TL_jsonObject tL_jsonObject10 = tL_jsonObject9;
                                            TLRPC.JSONValue jSONValue31 = tL_jsonObjectValue5.value;
                                            int i39 = size11;
                                            if (jSONValue31 instanceof TLRPC.TL_jsonObject) {
                                                TLRPC.TL_jsonObject tL_jsonObject11 = (TLRPC.TL_jsonObject) jSONValue31;
                                                int size12 = tL_jsonObject11.value.size();
                                                z2 = z6;
                                                i3 = i16;
                                                i4 = i18;
                                                tL_jsonObject2 = tL_jsonObject5;
                                                z3 = z7;
                                                i14 = i38;
                                                long j = 0;
                                                long j2 = 0;
                                                int i40 = 0;
                                                String str7 = null;
                                                while (i40 < size12) {
                                                    int i41 = size12;
                                                    try {
                                                        TLRPC.TL_jsonObjectValue tL_jsonObjectValue6 = tL_jsonObject11.value.get(i40);
                                                        TLRPC.TL_jsonObject tL_jsonObject12 = tL_jsonObject11;
                                                        if (tL_jsonObjectValue6.value instanceof TLRPC.TL_jsonString) {
                                                            i15 = i40;
                                                            if ("id".equals(tL_jsonObjectValue6.key)) {
                                                                j2 = Utilities.A(((TLRPC.TL_jsonString) tL_jsonObjectValue6.value).value).longValue();
                                                            } else if ("access_hash".equals(tL_jsonObjectValue6.key)) {
                                                                j = Utilities.A(((TLRPC.TL_jsonString) tL_jsonObjectValue6.value).value).longValue();
                                                            } else if ("file_reference_base64".equals(tL_jsonObjectValue6.key)) {
                                                                str7 = ((TLRPC.TL_jsonString) tL_jsonObjectValue6.value).value;
                                                            }
                                                        } else {
                                                            i15 = i40;
                                                        }
                                                        i40 = i15 + 1;
                                                        size12 = i41;
                                                        tL_jsonObject11 = tL_jsonObject12;
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        lk4.g(e, true);
                                                        z6 = z2;
                                                        z7 = z3;
                                                        i18 = i4;
                                                        tL_jsonObject5 = tL_jsonObject2;
                                                        i16 = i3 + 1;
                                                        tL_jsonObject4 = tL_jsonObject;
                                                        size = i2;
                                                    }
                                                }
                                                if (j2 != 0 && j != 0 && str7 != null) {
                                                    String replace = tL_jsonObjectValue5.key.replace("️", "");
                                                    hp7 hp7Var = new hp7();
                                                    hp7Var.a = j2;
                                                    hp7Var.b = j;
                                                    hp7Var.c = Base64.decode(str7, 8);
                                                    hashMap2.put(replace, hp7Var);
                                                }
                                            } else {
                                                z2 = z6;
                                                i3 = i16;
                                                i4 = i18;
                                                tL_jsonObject2 = tL_jsonObject5;
                                                z3 = z7;
                                                i14 = i38;
                                            }
                                            i38 = i14 + 1;
                                            tL_jsonObject9 = tL_jsonObject10;
                                            size11 = i39;
                                            size = i2;
                                            z6 = z2;
                                            z7 = z3;
                                            i18 = i4;
                                            tL_jsonObject5 = tL_jsonObject2;
                                            i16 = i3;
                                        } catch (Exception e6) {
                                            e = e6;
                                            z2 = z6;
                                            i3 = i16;
                                            i4 = i18;
                                            tL_jsonObject2 = tL_jsonObject5;
                                            z3 = z7;
                                            lk4.g(e, true);
                                            z6 = z2;
                                            z7 = z3;
                                            i18 = i4;
                                            tL_jsonObject5 = tL_jsonObject2;
                                            i16 = i3 + 1;
                                            tL_jsonObject4 = tL_jsonObject;
                                            size = i2;
                                        }
                                    }
                                }
                                i2 = size;
                                z2 = z6;
                                i3 = i16;
                                i4 = i18;
                                tL_jsonObject2 = tL_jsonObject5;
                                z3 = z7;
                            } catch (Exception e7) {
                                e = e7;
                                i2 = size;
                            }
                            if (!this.H3.equals(hashMap2)) {
                                this.H3 = hashMap2;
                                SerializedData serializedData3 = new SerializedData();
                                serializedData3.writeInt32(this.H3.size());
                                for (Map.Entry entry2 : this.H3.entrySet()) {
                                    serializedData3.writeString((String) entry2.getKey());
                                    hp7 hp7Var2 = (hp7) entry2.getValue();
                                    serializedData3.writeInt64(hp7Var2.a);
                                    serializedData3.writeInt64(hp7Var2.b);
                                    serializedData3.writeByteArray(hp7Var2.c);
                                }
                                edit.putString("emojiSounds", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                                z6 = true;
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 22:
                            HashSet hashSet5 = new HashSet();
                            TLRPC.JSONValue jSONValue32 = tL_jsonObjectValue.value;
                            if (jSONValue32 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray9 = (TLRPC.TL_jsonArray) jSONValue32;
                                int size13 = tL_jsonArray9.value.size();
                                int i42 = 0;
                                while (i42 < size13) {
                                    TLRPC.JSONValue jSONValue33 = tL_jsonArray9.value.get(i42);
                                    TLRPC.TL_jsonObject tL_jsonObject13 = tL_jsonObject4;
                                    if (jSONValue33 instanceof TLRPC.TL_jsonString) {
                                        hashSet5.add(((TLRPC.TL_jsonString) jSONValue33).value.toLowerCase());
                                    }
                                    i42++;
                                    tL_jsonObject4 = tL_jsonObject13;
                                }
                            }
                            tL_jsonObject = tL_jsonObject4;
                            if (!this.S3.equals(hashSet5)) {
                                this.S3 = hashSet5;
                                edit.putStringSet("starrefStartParamPrefixes", hashSet5);
                                i2 = size;
                                i3 = i16;
                                z6 = true;
                                break;
                            }
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        default:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                    }
                    i16 = i3 + 1;
                    tL_jsonObject4 = tL_jsonObject;
                    size = i2;
                }
                boolean z8 = z6;
                int i43 = i18;
                TLRPC.TL_jsonObject tL_jsonObject14 = tL_jsonObject5;
                boolean z9 = z7;
                if (i17 != this.M3) {
                    this.M3 = i17;
                    edit.putInt("transcribeAudioTrialWeeklyNumber", i17);
                    if (this.O3 <= 0) {
                        if (i43 != 0) {
                            i = i43;
                        } else {
                            i = i43;
                        }
                        this.O3 = i17;
                        edit.putInt("transcribeAudioTrialCurrentNumber", i17);
                        z = true;
                    } else {
                        i = i43;
                    }
                    if (this.O3 > i17) {
                        this.O3 = i17;
                        edit.putInt("transcribeAudioTrialCurrentNumber", i17);
                    }
                    z = true;
                } else {
                    i = i43;
                    z = z8;
                }
                if (i != this.N3) {
                    this.N3 = i;
                    edit.putInt("transcribeAudioTrialCooldownUntil", i);
                    an.h3(new dl7(this, (byte) 9));
                    z = true;
                }
                if (z) {
                    edit.apply();
                    an.h3(new dl7(this, (byte) 23));
                }
                if (tL_jsonObject14 != null) {
                    for (int i44 = 0; i44 < tL_jsonObject14.value.size(); i44++) {
                        TLRPC.TL_jsonObjectValue tL_jsonObjectValue7 = tL_jsonObject14.value.get(i44);
                        if ("settings_mask".equals(tL_jsonObjectValue7.key)) {
                            TLRPC.JSONValue jSONValue34 = tL_jsonObjectValue7.value;
                            if (jSONValue34 instanceof TLRPC.TL_jsonArray) {
                                ArrayList<TLRPC.JSONValue> arrayList5 = ((TLRPC.TL_jsonArray) jSONValue34).value;
                                try {
                                    gl6.a = (int) ((TLRPC.TL_jsonNumber) arrayList5.get(0)).value;
                                    gl6.b = (int) ((TLRPC.TL_jsonNumber) arrayList5.get(1)).value;
                                    gl6.c = (int) ((TLRPC.TL_jsonNumber) arrayList5.get(2)).value;
                                } catch (Exception e8) {
                                    lk4.g(e8, true);
                                }
                            }
                        }
                        if ("battery_low".equals(tL_jsonObjectValue7.key)) {
                            TLRPC.JSONValue jSONValue35 = tL_jsonObjectValue7.value;
                            if (jSONValue35 instanceof TLRPC.TL_jsonArray) {
                                ArrayList<TLRPC.JSONValue> arrayList6 = ((TLRPC.TL_jsonArray) jSONValue35).value;
                                try {
                                    gl6.d = (int) ((TLRPC.TL_jsonNumber) arrayList6.get(0)).value;
                                    gl6.e = (int) ((TLRPC.TL_jsonNumber) arrayList6.get(1)).value;
                                    gl6.f = (int) ((TLRPC.TL_jsonNumber) arrayList6.get(2)).value;
                                } catch (Exception e9) {
                                    lk4.g(e9, true);
                                }
                            }
                        }
                    }
                    gl6.g();
                }
                this.r4.b();
                if (z9) {
                    an.h3(new dl7(this, (byte) 24));
                }
                Utilities.d.b(new y2b(d3b.n(this.currentAccount), (byte) 2));
            }
        }
        an.r(this.F4);
        an.i3(this.F4, 240010L);
    }

    public final void a4(final TLRPC.messages_Dialogs messages_dialogs, final ArrayList arrayList, final ArrayList arrayList2, final int i, final int i2, final int i3, final int i4, final boolean z, final boolean z2, final boolean z3) {
        Utilities.d.b(new Runnable() { // from class: zl7
            /* JADX WARN: Code restructure failed: missing block: B:182:0x0462, code lost:
            
                if (r6 == r4.id) goto L196;
             */
            /* JADX WARN: Code restructure failed: missing block: B:65:0x0186, code lost:
            
                if (r8 == (-r5.id)) goto L73;
             */
            /* JADX WARN: Code restructure failed: missing block: B:79:0x01a2, code lost:
            
                if (r5.migrated_to != null) goto L65;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:199:0x04cb  */
            /* JADX WARN: Removed duplicated region for block: B:202:0x04f6  */
            /* JADX WARN: Removed duplicated region for block: B:205:0x04ce  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x01c8  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                boolean z4;
                int i5;
                SparseArray sparseArray;
                TLRPC.messages_Dialogs messages_dialogs2;
                dv6 dv6Var;
                TLRPC.Message message;
                byte b;
                ConcurrentHashMap concurrentHashMap;
                int i6;
                dv6 dv6Var2;
                dv6 dv6Var3;
                dv6 dv6Var4;
                dv6 dv6Var5;
                dv6 dv6Var6;
                ConcurrentHashMap concurrentHashMap2;
                ArrayList arrayList3;
                int i7;
                ConcurrentHashMap concurrentHashMap3;
                ConcurrentHashMap concurrentHashMap4;
                byte b2;
                dv6 dv6Var7;
                dv6 dv6Var8;
                dv6 dv6Var9;
                boolean z6;
                TLRPC.Chat chat;
                Integer num;
                TLRPC.Message message2;
                int i8;
                TLRPC.messages_Dialogs messages_dialogs3;
                int i9;
                dv6 dv6Var10;
                byte b3;
                ConcurrentHashMap concurrentHashMap5;
                int i10;
                long j;
                long j2;
                long j3;
                long j4;
                int i11;
                int i12;
                int i13;
                long j5;
                int i14;
                long j6;
                int i15;
                int i16;
                int i17;
                TLRPC.Message message3;
                dv6 dv6Var11;
                dv6 dv6Var12;
                ArrayList arrayList4;
                final wp7 wp7Var = wp7.this;
                final int i18 = i;
                final byte b4 = i4;
                final TLRPC.messages_Dialogs messages_dialogs4 = messages_dialogs;
                final boolean z7 = z3;
                final ArrayList arrayList5 = arrayList2;
                final boolean z8 = z;
                final int i19 = i3;
                ArrayList arrayList6 = arrayList;
                int i20 = i2;
                boolean z9 = z2;
                ConcurrentHashMap concurrentHashMap6 = wp7Var.V;
                ConcurrentHashMap concurrentHashMap7 = wp7Var.U;
                boolean z10 = wp7Var.L4;
                if (wp7Var.g2) {
                    z4 = z9;
                    i5 = 0;
                } else {
                    i5 = 0;
                    z4 = z9;
                    Utilities.d.b(new qo7(wp7Var, null, null, (byte) 2));
                    wp7Var.g2 = true;
                }
                if (z31.a) {
                    StringBuilder p = rw2.p("loaded folderId ", i18, " loadType ", b4, " count ");
                    p.append(messages_dialogs4.dialogs.size());
                    lk4.b(p.toString());
                }
                int i21 = (b4 == z10 || b4 == 4) ? 1 : i5;
                if (i21 == 0 && !z7) {
                    wp7Var.o(messages_dialogs4.dialogs);
                }
                if (b4 == 4 && messages_dialogs4.dialogs.isEmpty()) {
                    an.h3(new dl7(wp7Var, (byte) 26));
                    return;
                }
                final long[] g = wp7Var.getUserConfig().g(i18);
                if (b4 == z10 && messages_dialogs4.dialogs.size() == 0) {
                    an.h3(new Runnable() { // from class: um7
                        @Override // java.lang.Runnable
                        public final void run() {
                            wp7 wp7Var2 = wp7.this;
                            SparseBooleanArray sparseBooleanArray = wp7Var2.a2;
                            SparseBooleanArray sparseBooleanArray2 = wp7Var2.Z1;
                            wp7Var2.q4(messages_dialogs4.users, true);
                            ArrayList arrayList7 = arrayList5;
                            if (arrayList7 != null) {
                                for (int i22 = 0; i22 < arrayList7.size(); i22++) {
                                    long j7 = ((TLRPC.UserFull) arrayList7.get(i22)).id;
                                    wp7Var2.g1.k(j7, (TLRPC.UserFull) arrayList7.get(i22));
                                    wp7Var2.o4.O(j7);
                                }
                            }
                            SparseBooleanArray sparseBooleanArray3 = wp7Var2.Y1;
                            int i23 = i18;
                            sparseBooleanArray3.put(i23, false);
                            if (z8) {
                                sparseBooleanArray2.put(i23, false);
                                sparseBooleanArray.put(i23, false);
                            } else if (g[0] == 2147483647L) {
                                if (i23 == 0) {
                                    wp7Var2.R = TLObject.FLAG_31;
                                }
                                sparseBooleanArray2.put(i23, true);
                                sparseBooleanArray.put(i23, true);
                            } else {
                                wp7Var2.i3(i23, 0, i19, false, null);
                            }
                            wp7Var2.getNotificationCenter().k(q28.r, new Object[0]);
                        }
                    });
                    return;
                }
                long[] jArr = g;
                dv6 dv6Var13 = new dv6();
                dv6 dv6Var14 = new dv6();
                dv6 dv6Var15 = new dv6();
                dv6 dv6Var16 = new dv6();
                int i22 = i5;
                while (i22 < messages_dialogs4.users.size()) {
                    TLRPC.User user = messages_dialogs4.users.get(i22);
                    dv6Var15.k(user.id, user);
                    i22++;
                    jArr = jArr;
                    dv6Var13 = dv6Var13;
                }
                dv6 dv6Var17 = dv6Var13;
                long[] jArr2 = jArr;
                int i23 = i5;
                while (i23 < messages_dialogs4.chats.size()) {
                    TLRPC.Chat chat2 = messages_dialogs4.chats.get(i23);
                    dv6Var16.k(chat2.id, chat2);
                    i23++;
                    concurrentHashMap6 = concurrentHashMap6;
                    concurrentHashMap7 = concurrentHashMap7;
                }
                ConcurrentHashMap concurrentHashMap8 = concurrentHashMap6;
                ConcurrentHashMap concurrentHashMap9 = concurrentHashMap7;
                if (arrayList6 != null) {
                    sparseArray = new SparseArray();
                    int size = arrayList6.size();
                    int i24 = i5;
                    while (i24 < size) {
                        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(i24);
                        sparseArray.put(encryptedChat.id, encryptedChat);
                        i24++;
                        arrayList6 = arrayList6;
                    }
                } else {
                    sparseArray = null;
                }
                final ArrayList arrayList7 = arrayList6;
                if (b4 == z10) {
                    wp7Var.X1.put(i18, i20 + i19);
                }
                ArrayList arrayList8 = new ArrayList();
                int i25 = i5;
                TLRPC.Message message4 = null;
                dv6 dv6Var18 = dv6Var15;
                dv6 dv6Var19 = dv6Var16;
                while (i25 < messages_dialogs4.messages.size()) {
                    TLRPC.Message message5 = messages_dialogs4.messages.get(i25);
                    int i26 = i25;
                    int i27 = message5.date;
                    ConcurrentHashMap concurrentHashMap10 = concurrentHashMap8;
                    if (i27 == 0) {
                        dv6Var11 = dv6Var18;
                        dv6Var12 = dv6Var19;
                    } else {
                        if (message4 == null || i27 < message4.date) {
                            message4 = message5;
                        }
                        TLRPC.Peer peer = message5.peer_id;
                        TLRPC.Message message6 = message4;
                        long j7 = peer.channel_id;
                        if (j7 != 0) {
                            TLRPC.Chat chat3 = (TLRPC.Chat) dv6Var19.f(j7);
                            if (chat3 == null || !chat3.left) {
                                message3 = message6;
                            } else {
                                long j8 = wp7Var.x2;
                                message3 = message6;
                                if (j8 != 0) {
                                }
                                dv6Var11 = dv6Var18;
                                dv6Var12 = dv6Var19;
                            }
                            dv6Var11 = dv6Var18;
                            dv6Var12 = dv6Var19;
                            hh7 hh7Var = new hh7(wp7Var.currentAccount, message5, dv6Var11, dv6Var12, false, false);
                            arrayList8.add(hh7Var);
                            long E0 = hh7.E0(hh7Var.k);
                            arrayList4 = (ArrayList) dv6Var14.f(E0);
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList(1);
                            }
                            arrayList4.add(hh7Var);
                            dv6Var14.k(E0, arrayList4);
                        } else {
                            message3 = message6;
                            long j9 = peer.chat_id;
                            if (j9 != 0) {
                                TLRPC.Chat chat4 = (TLRPC.Chat) dv6Var19.f(j9);
                                if (chat4 != null) {
                                }
                            }
                            dv6Var11 = dv6Var18;
                            dv6Var12 = dv6Var19;
                            hh7 hh7Var2 = new hh7(wp7Var.currentAccount, message5, dv6Var11, dv6Var12, false, false);
                            arrayList8.add(hh7Var2);
                            long E02 = hh7.E0(hh7Var2.k);
                            arrayList4 = (ArrayList) dv6Var14.f(E02);
                            if (arrayList4 == null) {
                            }
                            arrayList4.add(hh7Var2);
                            dv6Var14.k(E02, arrayList4);
                        }
                        message4 = message3;
                    }
                    i25 = i26 + 1;
                    dv6Var18 = dv6Var11;
                    dv6Var19 = dv6Var12;
                    concurrentHashMap8 = concurrentHashMap10;
                }
                ConcurrentHashMap concurrentHashMap11 = concurrentHashMap8;
                dv6 dv6Var20 = dv6Var18;
                dv6 dv6Var21 = dv6Var19;
                if (z7 || z4 || jArr2[i5] == -1 || b4 != 0) {
                    messages_dialogs2 = messages_dialogs4;
                    dv6Var = dv6Var14;
                    message = message4;
                    b = z10 ? 1 : 0;
                    concurrentHashMap = concurrentHashMap9;
                    i6 = i20;
                    dv6Var2 = dv6Var20;
                    dv6Var3 = dv6Var21;
                    dv6Var4 = dv6Var17;
                } else {
                    int m = wp7Var.getUserConfig().m(i18);
                    int size2 = messages_dialogs4.dialogs.size() - 1;
                    TLRPC.Message message7 = null;
                    while (size2 >= 0 && message7 == null) {
                        TLRPC.Dialog dialog = messages_dialogs4.dialogs.get(size2);
                        if (dialog.pinned || dialog.top_message == 0) {
                            i15 = i18;
                            i16 = m;
                        } else {
                            long n = cm3.n(dialog.peer);
                            i15 = i18;
                            i16 = m;
                            int i28 = i5;
                            while (i28 < messages_dialogs4.messages.size()) {
                                TLRPC.Message message8 = messages_dialogs4.messages.get(i28);
                                int i29 = i28;
                                i17 = size2;
                                if (message8.id == dialog.top_message && message8.date != 0 && hh7.E0(message8) == n) {
                                    message7 = message8;
                                    break;
                                } else {
                                    i28 = i29 + 1;
                                    size2 = i17;
                                }
                            }
                        }
                        i17 = size2;
                        size2 = i17 - 1;
                        m = i16;
                        i18 = i15;
                    }
                    int i30 = i18;
                    int i31 = m;
                    if (message7 == null) {
                        message7 = message4;
                    }
                    if (message7 == null || message7.id == jArr2[i5]) {
                        messages_dialogs3 = messages_dialogs4;
                        i9 = Integer.MAX_VALUE;
                        dv6Var10 = dv6Var14;
                        message = message4;
                        b3 = z10 ? 1 : 0;
                        concurrentHashMap5 = concurrentHashMap9;
                        i10 = i5;
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                        j4 = 0;
                        i11 = i31;
                    } else {
                        int size3 = messages_dialogs4.dialogs.size() + i31;
                        int i32 = message7.id;
                        i10 = message7.date;
                        long j10 = message7.peer_id.channel_id;
                        if (j10 != 0) {
                            int i33 = i5;
                            while (true) {
                                if (i33 >= messages_dialogs4.chats.size()) {
                                    i12 = i32;
                                    i13 = size3;
                                    j6 = 0;
                                    break;
                                }
                                TLRPC.Chat chat5 = messages_dialogs4.chats.get(i33);
                                i12 = i32;
                                i13 = size3;
                                if (chat5.id == j10) {
                                    j6 = chat5.access_hash;
                                    break;
                                } else {
                                    i33++;
                                    size3 = i13;
                                    i32 = i12;
                                }
                            }
                            messages_dialogs3 = messages_dialogs4;
                            dv6Var10 = dv6Var14;
                            message = message4;
                            b3 = z10 ? 1 : 0;
                            j3 = j10;
                            j = 0;
                            j2 = 0;
                        } else {
                            i12 = i32;
                            i13 = size3;
                            TLRPC.Peer peer2 = message4.peer_id;
                            long j11 = peer2.chat_id;
                            if (j11 != 0) {
                                int i34 = i5;
                                while (true) {
                                    if (i34 >= messages_dialogs4.chats.size()) {
                                        i14 = i10;
                                        j6 = 0;
                                        break;
                                    }
                                    TLRPC.Chat chat6 = messages_dialogs4.chats.get(i34);
                                    i14 = i10;
                                    if (chat6.id == j11) {
                                        j6 = chat6.access_hash;
                                        break;
                                    } else {
                                        i34++;
                                        i10 = i14;
                                    }
                                }
                                messages_dialogs3 = messages_dialogs4;
                                dv6Var10 = dv6Var14;
                                message = message4;
                                i10 = i14;
                                b3 = z10 ? 1 : 0;
                                j2 = j11;
                                j = 0;
                                j3 = 0;
                            } else {
                                long j12 = peer2.user_id;
                                if (j12 != 0) {
                                    int i35 = i5;
                                    while (true) {
                                        if (i35 >= messages_dialogs4.users.size()) {
                                            j5 = 0;
                                            break;
                                        }
                                        TLRPC.User user2 = messages_dialogs4.users.get(i35);
                                        if (user2.id == j12) {
                                            j5 = user2.access_hash;
                                            break;
                                        }
                                        i35++;
                                    }
                                    messages_dialogs3 = messages_dialogs4;
                                    dv6Var10 = dv6Var14;
                                    message = message4;
                                    b3 = z10 ? 1 : 0;
                                    j3 = 0;
                                    i11 = i13;
                                    i9 = i12;
                                    concurrentHashMap5 = concurrentHashMap9;
                                    j4 = j5;
                                    i10 = i10;
                                    j2 = 0;
                                    j = j12;
                                } else {
                                    i11 = i13;
                                    messages_dialogs3 = messages_dialogs4;
                                    dv6Var10 = dv6Var14;
                                    message = message4;
                                    i10 = i10;
                                    b3 = z10 ? 1 : 0;
                                    j = 0;
                                    j2 = 0;
                                    j3 = 0;
                                    i9 = i12;
                                    concurrentHashMap5 = concurrentHashMap9;
                                    j4 = 0;
                                }
                            }
                        }
                        long j13 = j6;
                        i11 = i13;
                        i9 = i12;
                        concurrentHashMap5 = concurrentHashMap9;
                        j4 = j13;
                    }
                    i6 = i20;
                    dv6Var2 = dv6Var20;
                    dv6Var3 = dv6Var21;
                    concurrentHashMap = concurrentHashMap5;
                    b = b3;
                    dv6Var = dv6Var10;
                    dv6Var4 = dv6Var17;
                    messages_dialogs2 = messages_dialogs3;
                    int i36 = i11;
                    i18 = i30;
                    wp7Var.getUserConfig().w(i18, i9, i10, j, j2, j3, j4);
                    wp7Var.getUserConfig().y(i18, i36);
                    wp7Var.getUserConfig().u(false);
                }
                ArrayList arrayList9 = new ArrayList();
                final TLRPC.messages_Dialogs messages_dialogs5 = messages_dialogs2;
                int i37 = 0;
                while (i37 < messages_dialogs5.dialogs.size()) {
                    TLRPC.Dialog dialog2 = messages_dialogs5.dialogs.get(i37);
                    cm3.w(dialog2);
                    long j14 = dialog2.id;
                    if (j14 == 0 || (cm3.B(j14) && sparseArray != null && sparseArray.get((int) (dialog2.id & 4294967295L)) == null)) {
                        arrayList3 = arrayList9;
                        i7 = i18;
                        concurrentHashMap3 = concurrentHashMap11;
                        concurrentHashMap4 = concurrentHashMap;
                        b2 = b;
                        dv6Var7 = dv6Var4;
                        dv6Var8 = dv6Var;
                        dv6Var9 = dv6Var3;
                    } else {
                        long j15 = wp7Var.x2;
                        if (j15 != 0 && j15 == dialog2.id) {
                            wp7Var.v2 = dialog2;
                        }
                        if (dialog2.last_message_date == 0) {
                            dv6Var8 = dv6Var;
                            ArrayList arrayList10 = (ArrayList) dv6Var8.f(dialog2.id);
                            if (arrayList10 != null) {
                                int i38 = Integer.MIN_VALUE;
                                for (int i39 = 0; i39 < arrayList10.size(); i39++) {
                                    hh7 hh7Var3 = (hh7) arrayList10.get(i39);
                                    if (hh7Var3 != null && (message2 = hh7Var3.k) != null && (i8 = message2.date) > i38) {
                                        i38 = i8;
                                    }
                                }
                                if (i38 > Integer.MIN_VALUE) {
                                    dialog2.last_message_date = i38;
                                }
                            }
                        } else {
                            dv6Var8 = dv6Var;
                        }
                        boolean x = cm3.x(dialog2);
                        long j16 = dialog2.id;
                        if (x) {
                            dv6Var9 = dv6Var3;
                            TLRPC.Chat chat7 = (TLRPC.Chat) dv6Var9.f(-j16);
                            if (chat7 != null) {
                                z6 = chat7.megagroup;
                                if (xg2.r0(chat7)) {
                                    long j17 = wp7Var.x2;
                                    if (j17 != 0) {
                                    }
                                    arrayList3 = arrayList9;
                                    i7 = i18;
                                    concurrentHashMap3 = concurrentHashMap11;
                                    concurrentHashMap4 = concurrentHashMap;
                                    b2 = b;
                                    dv6Var7 = dv6Var4;
                                }
                            } else {
                                z6 = true;
                            }
                            wp7Var.U0.put(-dialog2.id, dialog2.pts);
                            dv6Var7 = dv6Var4;
                            dv6Var7.k(dialog2.id, dialog2);
                            byte b5 = b;
                            if (z6 && b4 == b5 && ((dialog2.read_outbox_max_id == 0 || dialog2.read_inbox_max_id == 0) && dialog2.top_message != 0)) {
                                arrayList9.add(dialog2);
                            }
                            arrayList3 = arrayList9;
                            i7 = i18;
                            concurrentHashMap4 = concurrentHashMap;
                            Integer num2 = (Integer) concurrentHashMap4.get(Long.valueOf(dialog2.id));
                            concurrentHashMap4.put(Long.valueOf(dialog2.id), Integer.valueOf(Math.max((num2 != null ? 0 : num2).intValue(), dialog2.read_inbox_max_id)));
                            concurrentHashMap3 = concurrentHashMap11;
                            num = (Integer) concurrentHashMap3.get(Long.valueOf(dialog2.id));
                            if (num == null) {
                                num = 0;
                            }
                            b2 = b5;
                            concurrentHashMap3.put(Long.valueOf(dialog2.id), Integer.valueOf(Math.max(num.intValue(), dialog2.read_outbox_max_id)));
                        } else {
                            dv6Var9 = dv6Var3;
                            if (!cm3.y(j16) || (chat = (TLRPC.Chat) dv6Var9.f(-dialog2.id)) == null || (chat.migrated_to == null && !xg2.r0(chat))) {
                                z6 = true;
                                dv6Var7 = dv6Var4;
                                dv6Var7.k(dialog2.id, dialog2);
                                byte b52 = b;
                                if (z6) {
                                    arrayList9.add(dialog2);
                                }
                                arrayList3 = arrayList9;
                                i7 = i18;
                                concurrentHashMap4 = concurrentHashMap;
                                Integer num22 = (Integer) concurrentHashMap4.get(Long.valueOf(dialog2.id));
                                concurrentHashMap4.put(Long.valueOf(dialog2.id), Integer.valueOf(Math.max((num22 != null ? 0 : num22).intValue(), dialog2.read_inbox_max_id)));
                                concurrentHashMap3 = concurrentHashMap11;
                                num = (Integer) concurrentHashMap3.get(Long.valueOf(dialog2.id));
                                if (num == null) {
                                }
                                b2 = b52;
                                concurrentHashMap3.put(Long.valueOf(dialog2.id), Integer.valueOf(Math.max(num.intValue(), dialog2.read_outbox_max_id)));
                            }
                            arrayList3 = arrayList9;
                            i7 = i18;
                            concurrentHashMap3 = concurrentHashMap11;
                            concurrentHashMap4 = concurrentHashMap;
                            b2 = b;
                            dv6Var7 = dv6Var4;
                        }
                    }
                    i37++;
                    arrayList9 = arrayList3;
                    concurrentHashMap11 = concurrentHashMap3;
                    dv6Var = dv6Var8;
                    i18 = i7;
                    dv6Var4 = dv6Var7;
                    dv6Var3 = dv6Var9;
                    concurrentHashMap = concurrentHashMap4;
                    b = b2;
                }
                final ArrayList arrayList11 = arrayList9;
                final int i40 = i18;
                ConcurrentHashMap concurrentHashMap12 = concurrentHashMap11;
                ConcurrentHashMap concurrentHashMap13 = concurrentHashMap;
                final dv6 dv6Var22 = dv6Var4;
                final dv6 dv6Var23 = dv6Var;
                final dv6 dv6Var24 = dv6Var3;
                if (i21 == 0) {
                    lz5.T(messages_dialogs5.messages);
                    int i41 = 0;
                    while (i41 < messages_dialogs5.messages.size()) {
                        TLRPC.Message message9 = messages_dialogs5.messages.get(i41);
                        TLRPC.MessageAction messageAction = message9.action;
                        if (messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) {
                            long j18 = messageAction.user_id;
                            dv6Var5 = dv6Var2;
                            TLRPC.User user3 = (TLRPC.User) dv6Var5.f(j18);
                            if (user3 != null && user3.bot) {
                                message9.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                message9.flags |= 64;
                            }
                        } else {
                            dv6Var5 = dv6Var2;
                        }
                        TLRPC.MessageAction messageAction2 = message9.action;
                        if ((messageAction2 instanceof TLRPC.TL_messageActionChatMigrateTo) || (messageAction2 instanceof TLRPC.TL_messageActionChannelCreate)) {
                            dv6Var6 = dv6Var5;
                            concurrentHashMap2 = concurrentHashMap12;
                            message9.unread = false;
                            message9.media_unread = false;
                        } else {
                            ConcurrentHashMap concurrentHashMap14 = message9.out ? concurrentHashMap12 : concurrentHashMap13;
                            Integer num3 = (Integer) concurrentHashMap14.get(Long.valueOf(message9.dialog_id));
                            if (num3 == null) {
                                dv6Var6 = dv6Var5;
                                concurrentHashMap2 = concurrentHashMap12;
                                num3 = Integer.valueOf(wp7Var.getMessagesStorage().V(message9.dialog_id, message9.out));
                                concurrentHashMap14.put(Long.valueOf(message9.dialog_id), num3);
                            } else {
                                dv6Var6 = dv6Var5;
                                concurrentHashMap2 = concurrentHashMap12;
                            }
                            message9.unread = num3.intValue() < message9.id;
                        }
                        i41++;
                        dv6Var2 = dv6Var6;
                        concurrentHashMap12 = concurrentHashMap2;
                    }
                    wp7Var.getMessagesStorage().i1(messages_dialogs5, b4 == wp7Var.N4 ? 3 : 0);
                }
                if (b4 == wp7Var.M4) {
                    TLRPC.Chat chat8 = messages_dialogs5.chats.get(0);
                    wp7Var.K0(chat8.id);
                    an.h3(new gm7(wp7Var, chat8, (byte) 1));
                }
                final boolean z11 = z4;
                final boolean z12 = i21;
                final TLRPC.Message message10 = message;
                final int i42 = i6;
                an.h3(new Runnable() { // from class: vm7
                    /* JADX WARN: Code restructure failed: missing block: B:112:0x02e0, code lost:
                    
                        if (r14.size() == r8.size()) goto L140;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:277:0x045d  */
                    /* JADX WARN: Removed duplicated region for block: B:297:0x04bf  */
                    /* JADX WARN: Removed duplicated region for block: B:311:0x05a9  */
                    /* JADX WARN: Removed duplicated region for block: B:319:0x05d4  */
                    /* JADX WARN: Removed duplicated region for block: B:333:0x05fe A[ORIG_RETURN, RETURN] */
                    /* JADX WARN: Removed duplicated region for block: B:344:0x04dc  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        int i43;
                        byte b6;
                        byte b7;
                        boolean z13;
                        SparseBooleanArray sparseBooleanArray;
                        int i44;
                        TLRPC.messages_Dialogs messages_dialogs6;
                        long j19;
                        wp7 wp7Var2;
                        long j20;
                        ArrayList arrayList12;
                        wp7 wp7Var3;
                        TLRPC.InputPeer tL_inputPeerChat;
                        SparseBooleanArray sparseBooleanArray2;
                        int i45;
                        int i46;
                        TLRPC.messages_Dialogs messages_dialogs7;
                        int i47;
                        dv6 dv6Var25;
                        ArrayList arrayList13;
                        byte b8;
                        dv6 dv6Var26;
                        dv6 dv6Var27;
                        int i48;
                        int i49;
                        int i50;
                        ArrayList arrayList14;
                        int i51;
                        int i52;
                        dv6 dv6Var28;
                        wp7 wp7Var4 = wp7.this;
                        SparseBooleanArray sparseBooleanArray3 = wp7Var4.a2;
                        byte b9 = wp7Var4.M4;
                        byte b10 = wp7Var4.N4;
                        SparseBooleanArray sparseBooleanArray4 = wp7Var4.Z1;
                        dv6 dv6Var29 = wp7Var4.X;
                        ArrayList arrayList15 = wp7Var4.y;
                        dv6 dv6Var30 = wp7Var4.Y;
                        SparseArray sparseArray2 = wp7Var4.a0;
                        dv6 dv6Var31 = wp7Var4.W;
                        z7e z7eVar = wp7Var4.o4;
                        byte b11 = b4;
                        if (b11 == 4) {
                            wp7Var4.S = true;
                        } else {
                            TLRPC.Message message11 = message10;
                            if (message11 != null) {
                                wp7Var4.R = Math.min(wp7Var4.R, message11.date);
                            } else {
                                wp7Var4.R = TLObject.FLAG_31;
                            }
                        }
                        boolean z14 = z12;
                        TLRPC.messages_Dialogs messages_dialogs8 = messages_dialogs5;
                        if (!z14) {
                            wp7Var4.n(messages_dialogs8.dialogs);
                            wp7Var4.getMediaDataController().N0();
                        }
                        wp7Var4.q4(messages_dialogs8.users, z14);
                        wp7Var4.j4(messages_dialogs8.chats, z14);
                        ArrayList arrayList16 = arrayList5;
                        if (arrayList16 != null) {
                            int i53 = 0;
                            while (i53 < arrayList16.size()) {
                                SparseBooleanArray sparseBooleanArray5 = sparseBooleanArray4;
                                long j21 = ((TLRPC.UserFull) arrayList16.get(i53)).id;
                                wp7Var4.g1.k(j21, (TLRPC.UserFull) arrayList16.get(i53));
                                z7eVar.O(j21);
                                i53++;
                                sparseBooleanArray4 = sparseBooleanArray5;
                                dv6Var30 = dv6Var30;
                                arrayList16 = arrayList16;
                            }
                        }
                        SparseBooleanArray sparseBooleanArray6 = sparseBooleanArray4;
                        dv6 dv6Var32 = dv6Var30;
                        ArrayList arrayList17 = arrayList7;
                        if (arrayList17 != null) {
                            for (int i54 = 0; i54 < arrayList17.size(); i54++) {
                                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList17.get(i54);
                                if (encryptedChat2 instanceof TLRPC.TL_encryptedChat) {
                                    int i55 = encryptedChat2.layer;
                                    Typeface typeface = an.a;
                                    if ((i55 & 65535) < 151) {
                                        wp7Var4.getSecretChatHelper().w(encryptedChat2, null);
                                    }
                                }
                                wp7Var4.m4(encryptedChat2, true);
                            }
                        }
                        boolean z15 = z11;
                        int i56 = i40;
                        if (!z15 && b11 != b10 && b11 != b9 && b11 != 4) {
                            wp7Var4.Y1.put(i56, false);
                        }
                        wp7Var4.W1 = true;
                        int i57 = (!z15 || arrayList15.isEmpty()) ? 0 : ((TLRPC.Dialog) w50.g(1, arrayList15)).last_message_date;
                        int i58 = 0;
                        int i59 = 0;
                        boolean z16 = false;
                        while (true) {
                            dv6 dv6Var33 = dv6Var22;
                            i43 = i58;
                            b6 = b9;
                            b7 = b10;
                            if (i59 >= dv6Var33.m()) {
                                break;
                            }
                            long j22 = dv6Var33.j(i59);
                            TLRPC.Dialog dialog3 = (TLRPC.Dialog) dv6Var33.n(i59);
                            TLRPC.Dialog dialog4 = (TLRPC.Dialog) dv6Var31.f(j22);
                            if (!z15 || dialog4 == null) {
                                i45 = i59;
                            } else {
                                i45 = i59;
                                dialog4.folder_id = dialog3.folder_id;
                            }
                            if (!z15 || i57 == 0 || dialog3.last_message_date >= i57) {
                                if (z14) {
                                    i46 = i57;
                                    messages_dialogs7 = messages_dialogs8;
                                } else {
                                    messages_dialogs7 = messages_dialogs8;
                                    i46 = i57;
                                    wp7Var4.getMediaDataController().D1(dialog3.id, 0L, dialog3.draft);
                                    if (dialog3.draft instanceof TLRPC.TL_draftMessage) {
                                        wp7Var4.getMediaDataController().W1(dialog3.id, 0L, dialog3.draft, null, false);
                                    }
                                }
                                int i60 = dialog3.folder_id != i56 ? i43 + 1 : i43;
                                ArrayList arrayList18 = (ArrayList) dv6Var23.f(dialog3.id);
                                if (dialog4 == null) {
                                    dv6Var31.k(j22, dialog3);
                                    dv6Var29.k(j22, arrayList18);
                                    if (arrayList18 != null) {
                                        int i61 = 0;
                                        while (i61 < arrayList18.size()) {
                                            hh7 hh7Var4 = (hh7) arrayList18.get(i61);
                                            if (hh7Var4 != null && hh7Var4.k.peer_id.channel_id == 0) {
                                                sparseArray2.put(hh7Var4.i1(), hh7Var4);
                                                long j23 = hh7Var4.k.random_id;
                                                if (j23 != 0) {
                                                    i52 = i56;
                                                    dv6Var28 = dv6Var32;
                                                    dv6Var28.k(j23, hh7Var4);
                                                    i61++;
                                                    dv6Var32 = dv6Var28;
                                                    i56 = i52;
                                                }
                                            }
                                            i52 = i56;
                                            dv6Var28 = dv6Var32;
                                            i61++;
                                            dv6Var32 = dv6Var28;
                                            i56 = i52;
                                        }
                                    }
                                    i47 = i56;
                                    dv6Var25 = dv6Var32;
                                    if (z7eVar.w(j22)) {
                                        z7eVar.e(j22);
                                    }
                                    dv6Var26 = dv6Var29;
                                    arrayList13 = arrayList15;
                                    b8 = b11;
                                    i58 = i60;
                                    z16 = true;
                                } else {
                                    i47 = i56;
                                    dv6Var25 = dv6Var32;
                                    if (!z14) {
                                        dialog4.notify_settings = dialog3.notify_settings;
                                    }
                                    dialog4.pinned = dialog3.pinned;
                                    dialog4.pinnedNum = dialog3.pinnedNum;
                                    ArrayList arrayList19 = (ArrayList) dv6Var29.f(j22);
                                    int i62 = 0;
                                    while (arrayList19 != null) {
                                        b8 = b11;
                                        if (i62 < arrayList19.size()) {
                                            if (arrayList19.get(i62) == null || !((hh7) arrayList19.get(i62)).Z) {
                                                i62++;
                                                b11 = b8;
                                            }
                                        } else if (dialog4.top_message <= 0) {
                                            dv6Var31.k(j22, dialog3);
                                            dv6Var29.k(j22, arrayList18);
                                            int i63 = 0;
                                            while (i63 < arrayList19.size()) {
                                                hh7 hh7Var5 = (hh7) arrayList19.get(i63);
                                                if (hh7Var5 == null) {
                                                    arrayList14 = arrayList15;
                                                    i51 = i63;
                                                } else {
                                                    arrayList14 = arrayList15;
                                                    i51 = i63;
                                                    if (hh7Var5.k.peer_id.channel_id == 0) {
                                                        sparseArray2.remove(hh7Var5.i1());
                                                    }
                                                    long j24 = hh7Var5.k.random_id;
                                                    if (j24 != 0) {
                                                        dv6Var25.l(j24);
                                                    }
                                                }
                                                i63 = i51 + 1;
                                                arrayList15 = arrayList14;
                                            }
                                            arrayList13 = arrayList15;
                                            if (arrayList18 != null) {
                                                int i64 = 0;
                                                while (i64 < arrayList18.size()) {
                                                    hh7 hh7Var6 = (hh7) arrayList18.get(i64);
                                                    if (hh7Var6 == null || hh7Var6.k.peer_id.channel_id != 0) {
                                                        i49 = i64;
                                                    } else {
                                                        int i65 = 0;
                                                        while (true) {
                                                            if (i65 >= arrayList19.size()) {
                                                                i49 = i64;
                                                                break;
                                                            }
                                                            hh7 hh7Var7 = (hh7) arrayList19.get(i65);
                                                            i49 = i64;
                                                            if (hh7Var7 != null) {
                                                                i50 = i65;
                                                                if (hh7Var7.i1() == hh7Var6.i1()) {
                                                                    hh7Var6.Z = hh7Var7.Z;
                                                                    break;
                                                                }
                                                            } else {
                                                                i50 = i65;
                                                            }
                                                            i65 = i50 + 1;
                                                            i64 = i49;
                                                        }
                                                        sparseArray2.put(hh7Var6.i1(), hh7Var6);
                                                        long j25 = hh7Var6.k.random_id;
                                                        if (j25 != 0) {
                                                            dv6Var25.k(j25, hh7Var6);
                                                        }
                                                    }
                                                    i64 = i49 + 1;
                                                }
                                            }
                                            if (z7eVar.w(j22)) {
                                                z7eVar.e(j22);
                                            }
                                            dv6Var26 = dv6Var29;
                                            i58 = i60;
                                        }
                                        arrayList13 = arrayList15;
                                        break;
                                    }
                                    arrayList13 = arrayList15;
                                    b8 = b11;
                                    if (dialog3.top_message < dialog4.top_message) {
                                        if ((arrayList19 == null) == (arrayList18 == null)) {
                                            if (arrayList19 != null) {
                                                if (arrayList18 != null) {
                                                }
                                            }
                                            dv6Var26 = dv6Var29;
                                            i58 = i60;
                                        }
                                    }
                                    dv6Var31.k(j22, dialog3);
                                    dv6Var29.k(j22, arrayList18);
                                    if (arrayList19 != null) {
                                        for (int i66 = 0; i66 < arrayList19.size(); i66++) {
                                            hh7 hh7Var8 = (hh7) arrayList19.get(i66);
                                            if (hh7Var8 != null) {
                                                if (hh7Var8.k.peer_id.channel_id == 0) {
                                                    sparseArray2.remove(hh7Var8.i1());
                                                }
                                                long j26 = hh7Var8.k.random_id;
                                                if (j26 != 0) {
                                                    dv6Var25.l(j26);
                                                }
                                            }
                                        }
                                    }
                                    if (arrayList18 != null) {
                                        int i67 = 0;
                                        while (i67 < arrayList18.size()) {
                                            hh7 hh7Var9 = (hh7) arrayList18.get(i67);
                                            if (hh7Var9 == null || hh7Var9.k.peer_id.channel_id != 0) {
                                                dv6Var27 = dv6Var29;
                                                i48 = i67;
                                            } else {
                                                int i68 = 0;
                                                while (arrayList19 != null && i68 < arrayList19.size()) {
                                                    hh7 hh7Var10 = (hh7) arrayList19.get(i68);
                                                    dv6Var27 = dv6Var29;
                                                    if (hh7Var10 != null) {
                                                        i48 = i67;
                                                        if (hh7Var10.i1() == hh7Var9.i1()) {
                                                            hh7Var9.Z = hh7Var10.Z;
                                                            break;
                                                        }
                                                    } else {
                                                        i48 = i67;
                                                    }
                                                    i68++;
                                                    dv6Var29 = dv6Var27;
                                                    i67 = i48;
                                                }
                                                dv6Var27 = dv6Var29;
                                                i48 = i67;
                                                sparseArray2.put(hh7Var9.i1(), hh7Var9);
                                                long j27 = hh7Var9.k.random_id;
                                                if (j27 != 0) {
                                                    dv6Var25.k(j27, hh7Var9);
                                                }
                                            }
                                            i67 = i48 + 1;
                                            dv6Var29 = dv6Var27;
                                        }
                                    }
                                    dv6Var26 = dv6Var29;
                                    if (z7eVar.w(j22)) {
                                        z7eVar.e(j22);
                                    }
                                    i58 = i60;
                                }
                            } else {
                                i47 = i56;
                                dv6Var26 = dv6Var29;
                                i46 = i57;
                                messages_dialogs7 = messages_dialogs8;
                                dv6Var25 = dv6Var32;
                                i58 = i43;
                                arrayList13 = arrayList15;
                                b8 = b11;
                            }
                            i59 = i45 + 1;
                            arrayList15 = arrayList13;
                            b11 = b8;
                            b9 = b6;
                            b10 = b7;
                            dv6Var29 = dv6Var26;
                            messages_dialogs8 = messages_dialogs7;
                            i57 = i46;
                            dv6Var32 = dv6Var25;
                            i56 = i47;
                        }
                        int i69 = i56;
                        byte b12 = b11;
                        TLRPC.messages_Dialogs messages_dialogs9 = messages_dialogs8;
                        long j28 = 0;
                        ArrayList arrayList20 = arrayList15;
                        arrayList20.clear();
                        int m2 = dv6Var31.m();
                        for (int i70 = 0; i70 < m2; i70++) {
                            TLRPC.Dialog dialog5 = (TLRPC.Dialog) dv6Var31.n(i70);
                            if (wp7Var4.z0.h(dialog5.id) < 0) {
                                arrayList20.add(dialog5);
                            }
                        }
                        wp7Var4.o5(z15 ? dv6Var24 : null);
                        dv6 dv6Var34 = wp7Var4.getMediaDataController().x1;
                        int m3 = dv6Var34.m();
                        int i71 = 0;
                        while (i71 < m3) {
                            long j29 = j28;
                            TLRPC.DraftMessage draftMessage = (TLRPC.DraftMessage) ((dv6) dv6Var34.n(i71)).f(j29);
                            if (draftMessage != null) {
                                wp7Var4.l4(dv6Var34.j(i71), draftMessage);
                            }
                            i71++;
                            j28 = j29;
                        }
                        long j30 = j28;
                        int i72 = i19;
                        boolean z17 = z7;
                        if (b12 == b6 || b12 == b7 || b12 == 4 || z15) {
                            z13 = z17;
                            sparseBooleanArray = sparseBooleanArray6;
                            i44 = i69;
                            messages_dialogs6 = messages_dialogs9;
                        } else {
                            messages_dialogs6 = messages_dialogs9;
                            z13 = z17;
                            sparseBooleanArray = sparseBooleanArray6;
                            i44 = i69;
                            sparseBooleanArray.put(i44, (messages_dialogs6.dialogs.size() == 0 || messages_dialogs6.dialogs.size() != i72) && b12 == 0);
                            if (i43 > 0 && i43 < 20 && i44 == 0) {
                                sparseBooleanArray.put(1, true);
                                if (wp7Var4.getUserConfig().g(i44)[0] == 2147483647L) {
                                    sparseBooleanArray2 = sparseBooleanArray3;
                                    sparseBooleanArray2.put(1, true);
                                    if (!z13) {
                                        sparseBooleanArray2.put(i44, (messages_dialogs6.dialogs.size() == 0 || messages_dialogs6.dialogs.size() != i72) && b12 == 0);
                                    }
                                }
                            }
                            sparseBooleanArray2 = sparseBooleanArray3;
                            if (!z13) {
                            }
                        }
                        int m4 = wp7Var4.getUserConfig().m(i44);
                        long[] g2 = wp7Var4.getUserConfig().g(i44);
                        if (!z13 && !z15 && m4 < 400) {
                            long j31 = g2[0];
                            if (j31 != -1 && j31 != 2147483647L) {
                                j19 = j30;
                                wp7Var4.i3(i44, 0, 100, false, null);
                                wp7Var4.getNotificationCenter().k(q28.r, new Object[0]);
                                if (!z15) {
                                    wp7Var4.getUserConfig().N = i42;
                                    wp7Var4.getUserConfig().u(false);
                                    wp7Var4.c2 = false;
                                    wp7Var4.getNotificationCenter().k(q28.R0, new Object[0]);
                                } else if (!z16 && b12 == wp7Var4.L4 && sparseBooleanArray.get(i44)) {
                                    wp7Var4.i3(i44, 0, i72, false, null);
                                }
                                int i73 = wp7Var4.getUserConfig().N;
                                int i74 = wp7Var4.getUserConfig().O;
                                long j32 = wp7Var4.getUserConfig().P;
                                long j33 = wp7Var4.getUserConfig().Q;
                                long j34 = wp7Var4.getUserConfig().R;
                                long j35 = wp7Var4.getUserConfig().S;
                                if (!wp7Var4.c2 || i73 == -1) {
                                    wp7Var2 = wp7Var4;
                                    j20 = j19;
                                } else {
                                    wp7Var4.c2 = true;
                                    j20 = j19;
                                    q4d q4dVar = new q4d();
                                    q4dVar.exclude_pinned = true;
                                    q4dVar.limit = 100;
                                    q4dVar.offset_id = i73;
                                    q4dVar.offset_date = i74;
                                    if (z31.a) {
                                        StringBuilder l = uwb.l(i73, "start migrate with id ", " date ");
                                        wp7Var3 = wp7Var4;
                                        l.append(oo6.D0().y0().format(i74 * 1000));
                                        lk4.b(l.toString());
                                    } else {
                                        wp7Var3 = wp7Var4;
                                    }
                                    if (i73 == 0) {
                                        q4dVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
                                    } else {
                                        if (j34 != j20) {
                                            tL_inputPeerChat = new TLRPC.TL_inputPeerChannel();
                                            q4dVar.offset_peer = tL_inputPeerChat;
                                            tL_inputPeerChat.channel_id = j34;
                                        } else if (j32 != j20) {
                                            tL_inputPeerChat = new TLRPC.TL_inputPeerUser();
                                            q4dVar.offset_peer = tL_inputPeerChat;
                                            tL_inputPeerChat.user_id = j32;
                                        } else {
                                            tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                                            q4dVar.offset_peer = tL_inputPeerChat;
                                            tL_inputPeerChat.chat_id = j33;
                                        }
                                        tL_inputPeerChat.access_hash = j35;
                                    }
                                    wp7Var2 = wp7Var3;
                                    wp7Var3.getConnectionsManager().sendRequest(q4dVar, new vk7(wp7Var2, i73, (byte) 2));
                                }
                                arrayList12 = arrayList11;
                                if (!arrayList12.isEmpty()) {
                                    wp7Var2.t4(arrayList12, j20);
                                }
                                if (!wp7Var2.b2 && !wp7Var2.getUserConfig().x) {
                                    wp7Var2.b2 = true;
                                    wp7Var2.getConnectionsManager().sendRequest(new p4d(), new ak7(wp7Var2, (byte) 14));
                                }
                                if (messages_dialogs6.dialogs == null) {
                                    for (int i75 = 0; i75 < messages_dialogs6.dialogs.size(); i75++) {
                                        long j36 = messages_dialogs6.dialogs.get(i75).id;
                                        if (wp7Var2.z2(j36) || wp7Var2.G2(j36)) {
                                            wp7Var2.m4.o(0, -j36, true);
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        j19 = j30;
                        wp7Var4.getNotificationCenter().k(q28.r, new Object[0]);
                        if (!z15) {
                        }
                        int i732 = wp7Var4.getUserConfig().N;
                        int i742 = wp7Var4.getUserConfig().O;
                        long j322 = wp7Var4.getUserConfig().P;
                        long j332 = wp7Var4.getUserConfig().Q;
                        long j342 = wp7Var4.getUserConfig().R;
                        long j352 = wp7Var4.getUserConfig().S;
                        if (wp7Var4.c2) {
                        }
                        wp7Var2 = wp7Var4;
                        j20 = j19;
                        arrayList12 = arrayList11;
                        if (!arrayList12.isEmpty()) {
                        }
                        if (!wp7Var2.b2) {
                            wp7Var2.b2 = true;
                            wp7Var2.getConnectionsManager().sendRequest(new p4d(), new ak7(wp7Var2, (byte) 14));
                        }
                        if (messages_dialogs6.dialogs == null) {
                        }
                    }
                });
            }
        });
    }

    public final void a5(long j, int i, ArrayList arrayList, int i2, Boolean bool, fc2 fc2Var, ec2 ec2Var) {
        y9d y9dVar = new y9d();
        y9dVar.peer = n1(-j);
        if (i == 2 || arrayList.isEmpty()) {
            y9dVar.available_reactions = new z0c();
        } else if (i == 0) {
            y9dVar.available_reactions = new y0c();
        } else {
            a1c a1cVar = new a1c();
            y9dVar.available_reactions = a1cVar;
            a1cVar.reactions.addAll(arrayList);
        }
        if (bool != null) {
            y9dVar.flags |= 2;
            y9dVar.paid_enabled = bool.booleanValue();
        }
        y9dVar.flags |= 1;
        y9dVar.reactions_limit = i2;
        getConnectionsManager().sendRequest(y9dVar, new hw2(this, j, y9dVar, ec2Var, fc2Var, (byte) 1));
        TLRPC.ChatFull P0 = P0(j);
        if (P0 != null) {
            if (P0 instanceof TLRPC.TL_channelFull) {
                P0.flags2 |= TLObject.FLAG_13;
            } else {
                P0.flags |= TLObject.FLAG_20;
            }
            P0.reactions_limit = i2;
            if (bool != null) {
                P0.paid_reactions_available = bool.booleanValue();
            }
            getMessagesStorage().T1(P0, false);
        }
    }

    public final int b(int i, int i2, long j) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j));
        return c(arrayList, i, i2, null, 0L);
    }

    public final void b0(long j, long j2, int i, int i2, boolean z, aq1 aq1Var) {
        w2d w2dVar = new w2d();
        w2dVar.peer = n1(j);
        w2dVar.flags = 12;
        w2dVar.min_date = i;
        w2dVar.max_date = i2;
        w2dVar.revoke = z;
        getConnectionsManager().sendRequest(w2dVar, new zn7(this, j, i, i2, j2, z, aq1Var));
    }

    public final TLRPC.TL_availableEffect b1(long j) {
        G0();
        if (this.f5 == null) {
            return null;
        }
        for (int i = 0; i < this.f5.effects.size(); i++) {
            if (this.f5.effects.get(i).id == j) {
                return this.f5.effects.get(i);
            }
        }
        return null;
    }

    public final TLRPC.User b2(Long l) {
        return l.longValue() == 0 ? aee.h(this.currentAccount).f() : (TLRPC.User) this.d.get(l);
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x04ac, code lost:
    
        if (r4 == false) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x04d0, code lost:
    
        r4 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x04bf, code lost:
    
        if (r4 == false) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x04ce, code lost:
    
        if (r4 == false) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x05d3, code lost:
    
        if ((((((r7[r24] & 255) << 24) + ((r7[r16] & 255) << 16)) + ((r7[1] & 255) << 8)) + (r7[r18] & 255)) < 239) goto L265;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x064f A[EDGE_INSN: B:227:0x064f->B:228:0x064f BREAK  A[LOOP:5: B:172:0x051b->B:197:0x0645], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014c A[LOOP:1: B:54:0x0144->B:56:0x014c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016a A[LOOP:2: B:59:0x0162->B:61:0x016a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0398  */
    /* JADX WARN: Type inference failed for: r10v12, types: [hh7] */
    /* JADX WARN: Type inference failed for: r13v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r44v0 */
    /* JADX WARN: Type inference failed for: r44v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r44v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b4(final TLRPC.messages_Messages messages_messages, final int i, long j, final long j2, final int i2, final int i3, final int i4, final boolean z, final int i5, final int i6, final int i7, final int i8, final int i9, final int i10, final boolean z2, final int i11, long j3, final int i12, final boolean z3, final int i13, final boolean z4, final boolean z6, final hvd hvdVar) {
        long j4;
        long j5;
        boolean z7;
        boolean z8;
        dv6 dv6Var;
        dv6 dv6Var2;
        int i14;
        int i15;
        hvd hvdVar2;
        wp7 wp7Var;
        dv6 dv6Var3;
        dv6 dv6Var4;
        long j6;
        int size;
        long j7;
        long j8;
        int i16;
        dv6 dv6Var5;
        byte b;
        int i17;
        boolean z9;
        int i18;
        byte b2;
        ?? r15;
        boolean z10;
        boolean z11;
        char c;
        int i19;
        Integer num;
        dv6 dv6Var6;
        dv6 dv6Var7;
        long j9;
        final long j10;
        long s;
        ArrayList<TLRPC.Message> arrayList;
        wp7 wp7Var2 = this;
        TLRPC.messages_Messages messages_messages2 = messages_messages;
        final long j11 = j;
        if (z31.a) {
            StringBuilder sb = new StringBuilder("processLoadedMessages size ");
            sb.append(messages_messages2.messages.size());
            sb.append(" in chat ");
            sb.append(j11);
            sb.append(" topic_id ");
            sb.append(j3);
            sb.append(" count ");
            j4 = 0;
            rw2.w(sb, i2, " max_id ", i3, " cache ");
            sb.append(z);
            sb.append(" guid ");
            sb.append(i5);
            sb.append(" load_type ");
            rw2.w(sb, i10, " last_message_id ", i7, " index ");
            rw2.w(sb, i12, " firstUnread ", i6, " unread_count ");
            rw2.w(sb, i8, " last_date ", i9, " queryFromServer ");
            sb.append(z3);
            sb.append(" isTopic ");
            sb.append(z6);
            sb.append(" mode ");
            w50.q(i11, sb);
        } else {
            j4 = 0;
        }
        gvd d = hvd.d(hvdVar, "processLoadedMessages");
        if (i11 == 0 && (arrayList = messages_messages2.messages) != null && !cz6.x("dialog_bar_replied", j11, wp7Var2.c4, false)) {
            int i20 = 0;
            while (true) {
                if (i20 >= arrayList.size()) {
                    break;
                }
                TLRPC.Message message = arrayList.get(i20);
                if (message != null && message.out && !(message instanceof TLRPC.TL_messageService) && message.peer_id != null && hh7.E0(message) == j11) {
                    wp7Var2.z3(j11);
                    break;
                }
                i20++;
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (messages_messages2 instanceof TLRPC.TL_messages_channelMessages) {
            long j12 = -j11;
            if (i11 == 0 && j3 == j4) {
                LongSparseIntArray longSparseIntArray = wp7Var2.U0;
                if (longSparseIntArray.get(j12) == 0 && wp7Var2.getMessagesStorage().P(j12) == 0) {
                    longSparseIntArray.put(j12, messages_messages2.pts);
                    if (wp7Var2.w0.h(j12) < 0 || wp7Var2.v0.indexOfKey(j12) >= 0) {
                        j5 = j3;
                        z7 = true;
                        wp7Var2.K0(j12);
                    } else {
                        z7 = true;
                        j5 = j3;
                        L0(j12, 2, 0L, null);
                        wp7Var2 = this;
                    }
                    z8 = z7;
                    if (!z) {
                        lz5.T(messages_messages2.messages);
                    }
                    boolean z12 = (i4 == 0 || i3 != 0) ? false : z7;
                    dv6Var = new dv6();
                    dv6Var2 = new dv6();
                    for (i14 = 0; i14 < messages_messages2.users.size(); i14++) {
                        TLRPC.User user = messages_messages2.users.get(i14);
                        u0(j11, user, messages_messages2.messages);
                        dv6Var.k(user.id, user);
                    }
                    for (i15 = 0; i15 < messages_messages2.chats.size(); i15++) {
                        TLRPC.Chat chat = messages_messages2.chats.get(i15);
                        u0(j11, chat, messages_messages2.messages);
                        dv6Var2.k(chat.id, chat);
                    }
                    dv6 dv6Var8 = wp7Var2.L1;
                    dv6 dv6Var9 = wp7Var2.K1;
                    dv6 dv6Var10 = wp7Var2.J1;
                    dv6 dv6Var11 = wp7Var2.I1;
                    dv6 dv6Var12 = wp7Var2.H1;
                    boolean z13 = z12;
                    boolean z14 = i11 == 1 ? !(i11 != 5 ? i11 != 9 ? i11 != 3 ? i != 0 || (z13 && SystemClock.elapsedRealtime() - ((Long) dv6Var8.g(j11, 0L)).longValue() <= 60000 && !(z && z6)) : i != 0 || (z13 && SystemClock.elapsedRealtime() - ((Long) dv6Var9.g(j5, 0L)).longValue() <= 60000 && !z) : SystemClock.elapsedRealtime() - ((Long) dv6Var10.g(j11, 0L)).longValue() <= 60000 : SystemClock.elapsedRealtime() - ((Long) dv6Var11.g(j5, 0L)).longValue() <= 60000) : SystemClock.elapsedRealtime() - ((Long) dv6Var12.g(j11, 0L)).longValue() > 60000;
                    if (cm3.B(j11) && z && z14) {
                        if (i11 == 1) {
                            dv6Var12.k(j11, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 5) {
                            dv6Var11.k(j5, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 9) {
                            dv6Var10.k(j11, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 3) {
                            dv6Var9.k(j5, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 0) {
                            dv6Var8.k(j11, Long.valueOf(SystemClock.elapsedRealtime()));
                        }
                        if (i11 == 1) {
                            int size2 = messages_messages2.messages.size();
                            long j13 = 0;
                            for (int i21 = 0; i21 < size2; i21++) {
                                int i22 = messages_messages2.messages.get(i21).id;
                                if (i22 >= 0) {
                                    j13 = c57.s(c57.s(c57.s(j13, i22), r6.edit_date), r6.date);
                                }
                            }
                            j10 = j13;
                            dv6Var7 = dv6Var;
                            j9 = 0;
                        } else if (i11 == 0 || i11 == 3) {
                            dv6Var7 = dv6Var;
                            j9 = 0;
                            int size3 = messages_messages2.messages.size();
                            long j14 = 0;
                            for (int i23 = 0; i23 < size3; i23++) {
                                TLRPC.Message message2 = messages_messages2.messages.get(i23);
                                if (message2.id >= 0) {
                                    long s2 = c57.s(c57.s(j14, Math.abs(cm3.n(message2.peer_id))), message2.id);
                                    if (message2.pinned) {
                                        s2 = c57.s(s2, 1L);
                                    }
                                    int i24 = message2.date;
                                    if ((message2.flags & 32768) != 0) {
                                        i24 = message2.edit_date;
                                    }
                                    j14 = c57.s(s2, i24);
                                }
                            }
                            j10 = j14;
                        } else if (i11 == 5) {
                            int size4 = messages_messages2.messages.size();
                            int i25 = 0;
                            long j15 = 0;
                            while (i25 < size4) {
                                TLRPC.Message message3 = messages_messages2.messages.get(i25);
                                int i26 = message3.id;
                                dv6 dv6Var13 = dv6Var;
                                if (i26 < 0) {
                                    s = j15;
                                } else {
                                    long s3 = c57.s(j15, i26);
                                    s = (message3.flags & 32768) != 0 ? c57.s(s3, message3.edit_date) : c57.s(s3, 0L);
                                }
                                i25++;
                                j15 = s;
                                dv6Var = dv6Var13;
                            }
                            dv6Var7 = dv6Var;
                            j9 = 0;
                            j10 = j15;
                        } else {
                            dv6Var7 = dv6Var;
                            j9 = 0;
                            j10 = 0;
                        }
                        dv6Var4 = dv6Var2;
                        j6 = j9;
                        dv6Var3 = dv6Var7;
                        final long j16 = j5;
                        Runnable runnable = new Runnable() { // from class: lm7
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i27 = i10;
                                boolean z15 = z3;
                                int i28 = i6;
                                wp7.this.m3(j11, j2, false, i2, (i27 == 2 && z15) ? i28 : i3, i4, false, 0, i5, i27, i7, i11, j16, i12, i28, i8, i9, z15, i13, true, z4, z6, hvdVar, j10);
                            }
                        };
                        wp7Var = this;
                        j11 = j11;
                        hvdVar2 = hvdVar;
                        an.h3(runnable);
                        messages_messages2 = messages_messages;
                        if (messages_messages2.messages.isEmpty()) {
                            return;
                        }
                    } else {
                        hvdVar2 = hvdVar;
                        wp7Var = wp7Var2;
                        dv6Var3 = dv6Var;
                        dv6Var4 = dv6Var2;
                        j6 = 0;
                    }
                    size = messages_messages2.messages.size();
                    if (z) {
                        Long valueOf = Long.valueOf(j11);
                        ConcurrentHashMap concurrentHashMap = wp7Var.U;
                        Integer num2 = (Integer) concurrentHashMap.get(valueOf);
                        if (num2 == null) {
                            z10 = false;
                            num2 = Integer.valueOf(wp7Var.getMessagesStorage().V(j11, false));
                            concurrentHashMap.put(Long.valueOf(j11), num2);
                        } else {
                            z10 = false;
                        }
                        Long valueOf2 = Long.valueOf(j11);
                        ConcurrentHashMap concurrentHashMap2 = wp7Var.V;
                        Integer num3 = (Integer) concurrentHashMap2.get(valueOf2);
                        if (num3 == null) {
                            z11 = true;
                            num3 = Integer.valueOf(wp7Var.getMessagesStorage().V(j11, true));
                            concurrentHashMap2.put(Long.valueOf(j11), num3);
                        } else {
                            z11 = true;
                        }
                        int i27 = z10;
                        while (i27 < size) {
                            TLRPC.Message message4 = messages_messages2.messages.get(i27);
                            if (i11 == 0) {
                                TLRPC.MessageAction messageAction = message4.action;
                                num = num2;
                                if (messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) {
                                    dv6Var6 = dv6Var3;
                                    TLRPC.User user2 = (TLRPC.User) dv6Var6.f(messageAction.user_id);
                                    if (user2 != null && user2.bot) {
                                        message4.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                        message4.flags |= 64;
                                    }
                                } else {
                                    dv6Var6 = dv6Var3;
                                }
                                TLRPC.MessageAction messageAction2 = message4.action;
                                if ((messageAction2 instanceof TLRPC.TL_messageActionChatMigrateTo) || (messageAction2 instanceof TLRPC.TL_messageActionChannelCreate)) {
                                    message4.unread = z10;
                                    message4.media_unread = z10;
                                } else if (j3 == j6) {
                                    message4.unread = (message4.out ? num3 : num).intValue() < message4.id ? z11 : z10;
                                } else {
                                    message4.unread = z11;
                                }
                            } else {
                                num = num2;
                                dv6Var6 = dv6Var3;
                            }
                            i27++;
                            num2 = num;
                            dv6Var3 = dv6Var6;
                        }
                        dv6 dv6Var14 = dv6Var3;
                        if (j3 == j6 || z6) {
                            c = '\b';
                            i19 = 3;
                        } else {
                            c = '\b';
                            i19 = 3;
                            if (i11 != 8 && i11 != 3 && i11 != 5 && i11 != 9) {
                                i17 = 3;
                                j8 = j11;
                                j7 = j3;
                                dv6Var5 = dv6Var14;
                                i16 = i11;
                                b = 2;
                                z9 = z10;
                                if (i16 == i17) {
                                    jaa J1 = wp7Var.J1();
                                    boolean p = J1.p(messages_messages2.messages);
                                    if (messages_messages2 instanceof TLRPC.TL_messages_messagesSlice) {
                                        if (!J1.q(messages_messages2.count, j7, z9)) {
                                        }
                                        p = true;
                                    } else if (messages_messages2 instanceof TLRPC.TL_messages_messages) {
                                        if (!J1.q(messages_messages2.messages.size(), j7, z9)) {
                                        }
                                        p = true;
                                    } else if (messages_messages2 instanceof TLRPC.TL_messages_channelMessages) {
                                        if (!J1.q(messages_messages2.count, j7, z9)) {
                                        }
                                        p = true;
                                    }
                                    if (p) {
                                        an.h3(new haa(J1, b));
                                    }
                                }
                            }
                        }
                        dv6Var5 = dv6Var14;
                        TLRPC.messages_Messages messages_messages3 = messages_messages2;
                        z9 = z10;
                        long j17 = j11;
                        b = 2;
                        i17 = i19;
                        wp7Var.getMessagesStorage().m1(i10, i3, i11, j17, j3, messages_messages3, z8);
                        messages_messages2 = messages_messages3;
                        j7 = j3;
                        i16 = i11;
                        j8 = j17;
                        if (i16 == i17) {
                        }
                    } else {
                        j7 = j3;
                        j8 = j11;
                        i16 = i11;
                        dv6Var5 = dv6Var3;
                        b = 2;
                        i17 = 3;
                        z9 = false;
                    }
                    if (z4 && cm3.B(j8)) {
                        final TLRPC.messages_Messages messages_messages4 = messages_messages2;
                        final wp7 wp7Var3 = wp7Var;
                        an.h3(new Runnable() { // from class: mm7
                            @Override // java.lang.Runnable
                            public final void run() {
                                wp7.this.getNotificationCenter().k(q28.G, Integer.valueOf(i5), Integer.valueOf(messages_messages4.messages.size()), Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i7));
                            }
                        });
                        return;
                    }
                    final wp7 wp7Var4 = wp7Var;
                    final ArrayList arrayList2 = new ArrayList();
                    final ArrayList arrayList3 = new ArrayList();
                    final HashMap hashMap = new HashMap();
                    i18 = z9;
                    int i28 = i18;
                    while (true) {
                        b2 = 16;
                        if (i18 < size) {
                            break;
                        }
                        TLRPC.Message message5 = messages_messages2.messages.get(i18);
                        message5.dialog_id = j8;
                        byte b3 = b;
                        hh7 hh7Var = new hh7(wp7Var4.currentAccount, message5, null, null, null, dv6Var5, dv6Var4, true, false, 0L, false, false, i16 == i17 ? 1 : i28, 0);
                        int i29 = i17;
                        hh7Var.r1 = i16 != 1 ? i28 : 1;
                        arrayList2.add(hh7Var);
                        if (z) {
                            if (message5.legacy && message5.layer < 239) {
                                arrayList3.add(Integer.valueOf(message5.id));
                            } else if ((hh7.r1(message5) instanceof TLRPC.TL_messageMediaUnsupported) && hh7.r1(message5).bytes != null) {
                                if (hh7.r1(message5).bytes.length != 0 && (hh7.r1(message5).bytes.length != 1 || hh7.r1(message5).bytes[i28] >= 239)) {
                                    if (hh7.r1(message5).bytes.length == 4) {
                                        byte[] bArr = hh7.r1(message5).bytes;
                                        Pattern pattern = Utilities.a;
                                    }
                                }
                                if (!hh7.o3(message5)) {
                                    arrayList3.add(Integer.valueOf(message5.id));
                                }
                            }
                            if (hh7.r1(message5) instanceof TLRPC.TL_messageMediaWebPage) {
                                if (!(hh7.r1(message5).webpage instanceof TLRPC.TL_webPagePending) || hh7.r1(message5).webpage.date > wp7Var4.getConnectionsManager().getCurrentTime()) {
                                    if (hh7.r1(message5).webpage instanceof TLRPC.TL_webPageUrlPending) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(hh7.r1(message5).webpage.url);
                                        if (arrayList4 == null) {
                                            arrayList4 = new ArrayList();
                                            hashMap.put(hh7.r1(message5).webpage.url, arrayList4);
                                        }
                                        arrayList4.add(hh7Var);
                                    }
                                } else if (!hh7.o3(message5)) {
                                    arrayList3.add(Integer.valueOf(message5.id));
                                }
                            }
                        }
                        i18++;
                        messages_messages2 = messages_messages;
                        b = b3;
                        i17 = i29;
                    }
                    wp7Var4.getFileLoader().m(arrayList2);
                    if (pwa.o() == b) {
                        for (int i30 = i28; i30 < arrayList2.size(); i30++) {
                            ((hh7) arrayList2.get(i30)).R();
                        }
                    }
                    if (z31.a) {
                        lk4.b("process time=" + (SystemClock.elapsedRealtime() - elapsedRealtime) + " count=" + arrayList2.size() + " for dialog  " + j8);
                    }
                    if (i16 != 9) {
                        Collections.sort(arrayList2, new am6(b2));
                        if (!arrayList2.isEmpty()) {
                            ((hh7) w50.g(1, arrayList2)).k.welcomeTemplateFirst = true;
                            wp7Var4.M2.k(j8, arrayList2);
                        }
                    } else if (i16 == 1) {
                        Collections.sort(arrayList2, new am6((byte) 17));
                    } else if (i16 == 5) {
                        Collections.sort(arrayList2, new am6((byte) 18));
                        int i31 = i28;
                        while (i31 < arrayList2.size()) {
                            ?? r10 = (hh7) arrayList2.get(i31);
                            if (r10.p4()) {
                                int i32 = r10.k.reply_to.reply_to_msg_id;
                                int i33 = i28;
                                while (true) {
                                    if (i33 >= arrayList2.size()) {
                                        break;
                                    }
                                    if (i31 == i33 || arrayList2.get(i33) == r10 || ((hh7) arrayList2.get(i33)).i1() != i32) {
                                        i33++;
                                        i28 = i28;
                                    } else {
                                        r10.C = (hh7) arrayList2.get(i33);
                                        r10.m();
                                        TLRPC.MessageAction messageAction3 = r10.k.action;
                                        if (messageAction3 instanceof TLRPC.TL_messageActionPinMessage) {
                                            r10.r0(null, null);
                                        } else if (messageAction3 instanceof TLRPC.TL_messageActionGameScore) {
                                            r10.n0(null);
                                        } else {
                                            r15 = i28;
                                            if (messageAction3 instanceof TLRPC.TL_messageActionPaymentSent) {
                                                r10.q0(null, r15);
                                            } else if (messageAction3 instanceof TLRPC.TL_messageActionPaymentSentMe) {
                                                r10.q0(null, true);
                                            }
                                        }
                                    }
                                }
                            }
                            r15 = i28;
                            i31++;
                            i28 = r15;
                        }
                    }
                    hvd.a(d);
                    final gvd d2 = hvd.d(hvdVar2, "processLoadedMessages: runOnUIThread");
                    final long j18 = j8;
                    final long j19 = j7;
                    final hvd hvdVar3 = hvdVar2;
                    an.h3(new Runnable() { // from class: nm7
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:49:0x0244  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            char c2;
                            int i34;
                            final int i35;
                            int i36;
                            int i37;
                            final wp7 wp7Var5;
                            long j20;
                            long j21;
                            HashMap hashMap2;
                            s5d s5dVar;
                            hvd.a(d2);
                            hvd hvdVar4 = hvdVar3;
                            gvd d3 = hvd.d(hvdVar4, "processLoadedMessages: post runOnUIThread");
                            TLRPC.messages_Messages messages_messages5 = messages_messages;
                            ArrayList<TLRPC.User> arrayList5 = messages_messages5.users;
                            wp7 wp7Var6 = wp7.this;
                            final boolean z15 = z;
                            wp7Var6.q4(arrayList5, z15);
                            wp7Var6.j4(messages_messages5.chats, z15);
                            ArrayList<TLRPC.Document> arrayList6 = messages_messages5.animatedEmoji;
                            final boolean z16 = z4;
                            if (arrayList6 != null && z16) {
                                pn.g(wp7Var6.currentAccount).d(messages_messages5.animatedEmoji);
                            }
                            char c3 = 2;
                            final int i38 = i11;
                            final int i39 = i10;
                            if (i38 == 1) {
                                c2 = 2;
                                i35 = 0;
                            } else {
                                boolean z17 = z3;
                                int i40 = i6;
                                if (z17 && i39 == 2) {
                                    i34 = Integer.MAX_VALUE;
                                    int i41 = 0;
                                    while (i41 < messages_messages5.messages.size()) {
                                        TLRPC.Message message6 = messages_messages5.messages.get(i41);
                                        char c4 = c3;
                                        if ((!message6.out || message6.from_scheduled) && (i36 = message6.id) > i40 && i36 < i34) {
                                            i34 = i36;
                                        }
                                        i41++;
                                        c3 = c4;
                                    }
                                    c2 = c3;
                                } else {
                                    c2 = 2;
                                    i34 = Integer.MAX_VALUE;
                                }
                                i35 = i34 == Integer.MAX_VALUE ? i40 : i34;
                            }
                            final int i42 = i2;
                            final long j22 = j18;
                            final ArrayList arrayList7 = arrayList2;
                            if (i38 == 1 && i42 == 1) {
                                q28 notificationCenter = wp7Var6.getNotificationCenter();
                                Long valueOf3 = Long.valueOf(j22);
                                Integer valueOf4 = Integer.valueOf(arrayList7.size());
                                i37 = 1;
                                Object[] objArr = new Object[3];
                                objArr[0] = valueOf3;
                                objArr[1] = valueOf4;
                                objArr[c2] = Boolean.FALSE;
                                notificationCenter.k(q28.t1, objArr);
                            } else {
                                i37 = 1;
                            }
                            boolean B = cm3.B(j22);
                            final int i43 = i5;
                            final boolean z18 = z2;
                            final int i44 = i7;
                            final int i45 = i8;
                            final int i46 = i9;
                            final int i47 = i12;
                            final int i48 = i3;
                            final int i49 = i13;
                            if (B || i38 == 5) {
                                wp7Var5 = wp7Var6;
                                j20 = j22;
                                q28 notificationCenter2 = wp7Var5.getNotificationCenter();
                                Long valueOf5 = Long.valueOf(j20);
                                Integer valueOf6 = Integer.valueOf(i42);
                                Boolean valueOf7 = Boolean.valueOf(z15);
                                Integer valueOf8 = Integer.valueOf(i35);
                                Integer valueOf9 = Integer.valueOf(i44);
                                Integer valueOf10 = Integer.valueOf(i45);
                                Integer valueOf11 = Integer.valueOf(i46);
                                Integer valueOf12 = Integer.valueOf(i39);
                                Boolean valueOf13 = Boolean.valueOf(z18);
                                Integer valueOf14 = Integer.valueOf(i43);
                                Integer valueOf15 = Integer.valueOf(i47);
                                Integer valueOf16 = Integer.valueOf(i48);
                                Integer valueOf17 = Integer.valueOf(i49);
                                Integer valueOf18 = Integer.valueOf(i38);
                                i37 = i37;
                                Object[] objArr2 = new Object[15];
                                objArr2[0] = valueOf5;
                                objArr2[i37] = valueOf6;
                                objArr2[c2] = arrayList7;
                                objArr2[3] = valueOf7;
                                objArr2[4] = valueOf8;
                                objArr2[5] = valueOf9;
                                objArr2[6] = valueOf10;
                                objArr2[7] = valueOf11;
                                objArr2[8] = valueOf12;
                                objArr2[9] = valueOf13;
                                objArr2[10] = valueOf14;
                                objArr2[11] = valueOf15;
                                objArr2[12] = valueOf16;
                                objArr2[13] = valueOf17;
                                objArr2[14] = valueOf18;
                                notificationCenter2.k(q28.C, objArr2);
                            } else {
                                final gvd d4 = hvd.d(hvdVar4, "loadReplyMessagesForMessages");
                                c57 mediaDataController = wp7Var6.getMediaDataController();
                                final int i50 = i;
                                final long j23 = j19;
                                final boolean z19 = z6;
                                wp7Var5 = wp7Var6;
                                Runnable runnable2 = new Runnable() { // from class: hn7
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        hvd.a(d4);
                                        wp7 wp7Var7 = wp7.this;
                                        boolean z20 = z16;
                                        int i51 = i43;
                                        boolean z21 = z15;
                                        boolean z22 = z18;
                                        int i52 = i44;
                                        if (!z20) {
                                            wp7Var7.getNotificationCenter().k(q28.G, Integer.valueOf(i51), Integer.valueOf(i50), Boolean.valueOf(z21), Boolean.valueOf(z22), Integer.valueOf(i52));
                                            return;
                                        }
                                        final long j24 = j22;
                                        int i53 = i42;
                                        ArrayList arrayList8 = arrayList7;
                                        int i54 = i35;
                                        int i55 = i45;
                                        int i56 = i46;
                                        int i57 = i39;
                                        int i58 = i47;
                                        int i59 = i48;
                                        int i60 = i49;
                                        int i61 = i38;
                                        co7 co7Var = new co7(wp7Var7, j24, i53, arrayList8, z21, i54, i52, i55, i56, i57, z22, i51, i58, i59, i60, i61);
                                        if (!z21 && i61 == 0) {
                                            final long j25 = j23;
                                            if ((j25 == 0 || z19) && !arrayList8.isEmpty() && (i57 == 2 || i57 == 3 || i57 == 4)) {
                                                final ms7 messagesStorage = wp7Var7.getMessagesStorage();
                                                final ho7 ho7Var = new ho7(wp7Var7, arrayList8, co7Var, (byte) 0);
                                                final long e = messagesStorage.getUserConfig().e();
                                                messagesStorage.a.b(new Runnable() { // from class: rr7
                                                    /* JADX WARN: Removed duplicated region for block: B:50:0x0101  */
                                                    /* JADX WARN: Removed duplicated region for block: B:54:0x010d  */
                                                    @Override // java.lang.Runnable
                                                    /*
                                                        Code decompiled incorrectly, please refer to instructions dump.
                                                    */
                                                    public final void run() {
                                                        SQLiteCursor sQLiteCursor;
                                                        SQLiteCursor sQLiteCursor2;
                                                        ArrayList arrayList9;
                                                        ArrayList arrayList10;
                                                        SQLiteCursor queryFinalized;
                                                        ms7 ms7Var = ms7.this;
                                                        long j26 = j25;
                                                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                                                        try {
                                                            arrayList9 = new ArrayList();
                                                            arrayList10 = new ArrayList();
                                                            SQLiteDatabase sQLiteDatabase = ms7Var.b;
                                                            long j27 = j24;
                                                            if (j26 != 0) {
                                                                try {
                                                                    Locale locale = Locale.US;
                                                                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT read_state, data, send_state, mid, date, ttl FROM messages_topics WHERE uid = " + j27 + " AND topic_id = " + j26 + " AND mid < 0 ORDER BY date DESC, mid ASC", new Object[0]);
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    sQLiteCursor2 = null;
                                                                    try {
                                                                        tL_messages_messages.messages.clear();
                                                                        ms7Var.p(e, true);
                                                                        if (sQLiteCursor2 != null) {
                                                                            sQLiteCursor2.dispose();
                                                                        }
                                                                        ho7Var.a(tL_messages_messages);
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        if (sQLiteCursor2 != null) {
                                                                            sQLiteCursor2.dispose();
                                                                        }
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    sQLiteCursor2 = null;
                                                                    if (sQLiteCursor2 != null) {
                                                                    }
                                                                    throw th;
                                                                }
                                                            } else {
                                                                Locale locale2 = Locale.US;
                                                                queryFinalized = sQLiteDatabase.queryFinalized("SELECT read_state, data, send_state, mid, date, ttl FROM messages_v2 WHERE uid = " + j27 + " AND mid < 0 ORDER BY date DESC, mid ASC", new Object[0]);
                                                            }
                                                            SQLiteCursor sQLiteCursor3 = queryFinalized;
                                                            while (sQLiteCursor3.next()) {
                                                                try {
                                                                    NativeByteBuffer byteBufferValue = sQLiteCursor3.byteBufferValue(1);
                                                                    if (byteBufferValue != null) {
                                                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                                        if (TLdeserialize == null) {
                                                                            byteBufferValue.reuse();
                                                                        } else {
                                                                            TLdeserialize.send_state = sQLiteCursor3.intValue(2);
                                                                            TLdeserialize.id = sQLiteCursor3.intValue(3);
                                                                            long j28 = e;
                                                                            if (j27 == j28) {
                                                                                TLdeserialize.out = true;
                                                                            }
                                                                            TLdeserialize.readAttachPath(byteBufferValue, j28);
                                                                            byteBufferValue.reuse();
                                                                            hh7.a6(sQLiteCursor3.intValue(0), TLdeserialize);
                                                                            TLdeserialize.date = sQLiteCursor3.intValue(4);
                                                                            TLdeserialize.dialog_id = j27;
                                                                            if (TLdeserialize.ttl == 0) {
                                                                                TLdeserialize.ttl = sQLiteCursor3.intValue(5);
                                                                            }
                                                                            tL_messages_messages.messages.add(TLdeserialize);
                                                                            ms7.d(TLdeserialize, arrayList9, arrayList10, null);
                                                                        }
                                                                    }
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    sQLiteCursor2 = sQLiteCursor3;
                                                                    tL_messages_messages.messages.clear();
                                                                    ms7Var.p(e, true);
                                                                    if (sQLiteCursor2 != null) {
                                                                    }
                                                                    ho7Var.a(tL_messages_messages);
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    sQLiteCursor2 = sQLiteCursor3;
                                                                    if (sQLiteCursor2 != null) {
                                                                    }
                                                                    throw th;
                                                                }
                                                            }
                                                            sQLiteCursor = null;
                                                            sQLiteCursor3.dispose();
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                            sQLiteCursor = null;
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            sQLiteCursor = null;
                                                        }
                                                        try {
                                                            if (!arrayList9.isEmpty()) {
                                                                ms7Var.n0(arrayList9, tL_messages_messages.users, false);
                                                            }
                                                            if (!arrayList10.isEmpty()) {
                                                                ms7Var.S(TextUtils.join(",", arrayList10), tL_messages_messages.chats);
                                                            }
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            sQLiteCursor2 = sQLiteCursor;
                                                            tL_messages_messages.messages.clear();
                                                            ms7Var.p(e, true);
                                                            if (sQLiteCursor2 != null) {
                                                            }
                                                            ho7Var.a(tL_messages_messages);
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            sQLiteCursor2 = sQLiteCursor;
                                                            if (sQLiteCursor2 != null) {
                                                            }
                                                            throw th;
                                                        }
                                                        ho7Var.a(tL_messages_messages);
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                        co7Var.run();
                                    }
                                };
                                j20 = j22;
                                mediaDataController.a1(arrayList7, j20, i38, j23, runnable2, i43, hvdVar4);
                            }
                            ArrayList arrayList8 = arrayList3;
                            if (!arrayList8.isEmpty()) {
                                dv6 dv6Var15 = wp7Var5.M1;
                                if (!arrayList8.isEmpty()) {
                                    int i51 = i37;
                                    final boolean z20 = i38 == i51 ? i51 : 0;
                                    final ArrayList arrayList9 = new ArrayList();
                                    TLRPC.Chat O0 = cm3.y(j20) ? wp7Var5.O0(Long.valueOf(-j20)) : null;
                                    ArrayList arrayList10 = (ArrayList) dv6Var15.f(j20);
                                    for (int i52 = 0; i52 < arrayList8.size(); i52++) {
                                        Integer num4 = (Integer) arrayList8.get(i52);
                                        if (arrayList10 == null || !arrayList10.contains(num4)) {
                                            arrayList9.add(num4);
                                        }
                                    }
                                    if (!arrayList9.isEmpty()) {
                                        if (arrayList10 == null) {
                                            arrayList10 = cz6.r(dv6Var15, j20);
                                        }
                                        arrayList10.addAll(arrayList9);
                                        if (xg2.T(O0)) {
                                            mxc mxcVar = new mxc();
                                            mxcVar.channel = wp7.k1(O0);
                                            mxcVar.id = wp7.m1(arrayList9);
                                            s5dVar = mxcVar;
                                        } else {
                                            s5d s5dVar2 = new s5d();
                                            s5dVar2.id = wp7.m1(arrayList9);
                                            s5dVar = s5dVar2;
                                        }
                                        ConnectionsManager connectionsManager = wp7Var5.getConnectionsManager();
                                        final long j24 = j20;
                                        final wp7 wp7Var7 = wp7Var5;
                                        RequestDelegate requestDelegate = new RequestDelegate() { // from class: do7
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                wp7 wp7Var8 = wp7.this;
                                                ConcurrentHashMap concurrentHashMap3 = wp7Var8.V;
                                                ConcurrentHashMap concurrentHashMap4 = wp7Var8.U;
                                                if (tL_error != null) {
                                                    return;
                                                }
                                                TLRPC.messages_Messages messages_messages6 = (TLRPC.messages_Messages) tLObject;
                                                dv6 dv6Var16 = new dv6();
                                                for (int i53 = 0; i53 < messages_messages6.users.size(); i53++) {
                                                    TLRPC.User user3 = messages_messages6.users.get(i53);
                                                    dv6Var16.k(user3.id, user3);
                                                }
                                                dv6 dv6Var17 = new dv6();
                                                for (int i54 = 0; i54 < messages_messages6.chats.size(); i54++) {
                                                    TLRPC.Chat chat2 = messages_messages6.chats.get(i54);
                                                    dv6Var17.k(chat2.id, chat2);
                                                }
                                                long j25 = j24;
                                                Integer num5 = (Integer) concurrentHashMap4.get(Long.valueOf(j25));
                                                if (num5 == null) {
                                                    num5 = Integer.valueOf(wp7Var8.getMessagesStorage().V(j25, false));
                                                    concurrentHashMap4.put(Long.valueOf(j25), num5);
                                                }
                                                Integer num6 = num5;
                                                Integer num7 = (Integer) concurrentHashMap3.get(Long.valueOf(j25));
                                                boolean z21 = true;
                                                if (num7 == null) {
                                                    num7 = Integer.valueOf(wp7Var8.getMessagesStorage().V(j25, true));
                                                    concurrentHashMap3.put(Long.valueOf(j25), num7);
                                                }
                                                Integer num8 = num7;
                                                ArrayList arrayList11 = new ArrayList();
                                                int i55 = 0;
                                                while (true) {
                                                    int size5 = messages_messages6.messages.size();
                                                    ArrayList<TLRPC.Message> arrayList12 = messages_messages6.messages;
                                                    if (i55 >= size5) {
                                                        lz5.T(arrayList12);
                                                        wp7Var8.getMessagesStorage().m1(-1, 0, i38, j25, 0L, messages_messages6, false);
                                                        an.h3(new dn7(wp7Var8, j25, arrayList9, arrayList11, (byte) 17));
                                                        return;
                                                    }
                                                    TLRPC.Message message7 = arrayList12.get(i55);
                                                    message7.dialog_id = j25;
                                                    if (!z20) {
                                                        message7.unread = (message7.out ? num8 : num6).intValue() < message7.id ? z21 : false;
                                                    }
                                                    ArrayList arrayList13 = arrayList11;
                                                    arrayList13.add(new hh7(wp7Var8.currentAccount, message7, dv6Var16, dv6Var17, true, true));
                                                    i55++;
                                                    arrayList11 = arrayList13;
                                                    z21 = true;
                                                }
                                            }
                                        };
                                        j21 = j24;
                                        i38 = i38;
                                        connectionsManager.sendRequest(s5dVar, requestDelegate);
                                        hashMap2 = hashMap;
                                        if (!hashMap2.isEmpty()) {
                                            wp7Var5.v4(j21, hashMap2, i38);
                                        }
                                        hvd.a(d3);
                                        hvd.b(hvdVar4);
                                    }
                                }
                            }
                            j21 = j20;
                            hashMap2 = hashMap;
                            if (!hashMap2.isEmpty()) {
                            }
                            hvd.a(d3);
                            hvd.b(hvdVar4);
                        }
                    });
                }
            }
        }
        j5 = j3;
        z7 = true;
        z8 = false;
        if (!z) {
        }
        if (i4 == 0) {
        }
        dv6Var = new dv6();
        dv6Var2 = new dv6();
        while (i14 < messages_messages2.users.size()) {
        }
        while (i15 < messages_messages2.chats.size()) {
        }
        dv6 dv6Var82 = wp7Var2.L1;
        dv6 dv6Var92 = wp7Var2.K1;
        dv6 dv6Var102 = wp7Var2.J1;
        dv6 dv6Var112 = wp7Var2.I1;
        dv6 dv6Var122 = wp7Var2.H1;
        boolean z132 = z12;
        if (i11 == 1) {
        }
        if (cm3.B(j11)) {
        }
        hvdVar2 = hvdVar;
        wp7Var = wp7Var2;
        dv6Var3 = dv6Var;
        dv6Var4 = dv6Var2;
        j6 = 0;
        size = messages_messages2.messages.size();
        if (z) {
        }
        if (z4) {
        }
        final wp7 wp7Var42 = wp7Var;
        final ArrayList arrayList22 = new ArrayList();
        final ArrayList arrayList32 = new ArrayList();
        final HashMap hashMap2 = new HashMap();
        i18 = z9;
        int i282 = i18;
        while (true) {
            b2 = 16;
            if (i18 < size) {
            }
            i18++;
            messages_messages2 = messages_messages;
            b = b3;
            i17 = i29;
        }
        wp7Var42.getFileLoader().m(arrayList22);
        if (pwa.o() == b) {
        }
        if (z31.a) {
        }
        if (i16 != 9) {
        }
        hvd.a(d);
        final gvd d22 = hvd.d(hvdVar2, "processLoadedMessages: runOnUIThread");
        final long j182 = j8;
        final long j192 = j7;
        final hvd hvdVar32 = hvdVar2;
        an.h3(new Runnable() { // from class: nm7
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:49:0x0244  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                char c2;
                int i34;
                final int i35;
                int i36;
                int i37;
                final wp7 wp7Var5;
                long j20;
                long j21;
                HashMap hashMap22;
                s5d s5dVar;
                hvd.a(d22);
                hvd hvdVar4 = hvdVar32;
                gvd d3 = hvd.d(hvdVar4, "processLoadedMessages: post runOnUIThread");
                TLRPC.messages_Messages messages_messages5 = messages_messages;
                ArrayList<TLRPC.User> arrayList5 = messages_messages5.users;
                wp7 wp7Var6 = wp7.this;
                final boolean z15 = z;
                wp7Var6.q4(arrayList5, z15);
                wp7Var6.j4(messages_messages5.chats, z15);
                ArrayList<TLRPC.Document> arrayList6 = messages_messages5.animatedEmoji;
                final boolean z16 = z4;
                if (arrayList6 != null && z16) {
                    pn.g(wp7Var6.currentAccount).d(messages_messages5.animatedEmoji);
                }
                char c3 = 2;
                final int i38 = i11;
                final int i39 = i10;
                if (i38 == 1) {
                    c2 = 2;
                    i35 = 0;
                } else {
                    boolean z17 = z3;
                    int i40 = i6;
                    if (z17 && i39 == 2) {
                        i34 = Integer.MAX_VALUE;
                        int i41 = 0;
                        while (i41 < messages_messages5.messages.size()) {
                            TLRPC.Message message6 = messages_messages5.messages.get(i41);
                            char c4 = c3;
                            if ((!message6.out || message6.from_scheduled) && (i36 = message6.id) > i40 && i36 < i34) {
                                i34 = i36;
                            }
                            i41++;
                            c3 = c4;
                        }
                        c2 = c3;
                    } else {
                        c2 = 2;
                        i34 = Integer.MAX_VALUE;
                    }
                    i35 = i34 == Integer.MAX_VALUE ? i40 : i34;
                }
                final int i42 = i2;
                final long j22 = j182;
                final ArrayList arrayList7 = arrayList22;
                if (i38 == 1 && i42 == 1) {
                    q28 notificationCenter = wp7Var6.getNotificationCenter();
                    Long valueOf3 = Long.valueOf(j22);
                    Integer valueOf4 = Integer.valueOf(arrayList7.size());
                    i37 = 1;
                    Object[] objArr = new Object[3];
                    objArr[0] = valueOf3;
                    objArr[1] = valueOf4;
                    objArr[c2] = Boolean.FALSE;
                    notificationCenter.k(q28.t1, objArr);
                } else {
                    i37 = 1;
                }
                boolean B = cm3.B(j22);
                final int i43 = i5;
                final boolean z18 = z2;
                final int i44 = i7;
                final int i45 = i8;
                final int i46 = i9;
                final int i47 = i12;
                final int i48 = i3;
                final int i49 = i13;
                if (B || i38 == 5) {
                    wp7Var5 = wp7Var6;
                    j20 = j22;
                    q28 notificationCenter2 = wp7Var5.getNotificationCenter();
                    Long valueOf5 = Long.valueOf(j20);
                    Integer valueOf6 = Integer.valueOf(i42);
                    Boolean valueOf7 = Boolean.valueOf(z15);
                    Integer valueOf8 = Integer.valueOf(i35);
                    Integer valueOf9 = Integer.valueOf(i44);
                    Integer valueOf10 = Integer.valueOf(i45);
                    Integer valueOf11 = Integer.valueOf(i46);
                    Integer valueOf12 = Integer.valueOf(i39);
                    Boolean valueOf13 = Boolean.valueOf(z18);
                    Integer valueOf14 = Integer.valueOf(i43);
                    Integer valueOf15 = Integer.valueOf(i47);
                    Integer valueOf16 = Integer.valueOf(i48);
                    Integer valueOf17 = Integer.valueOf(i49);
                    Integer valueOf18 = Integer.valueOf(i38);
                    i37 = i37;
                    Object[] objArr2 = new Object[15];
                    objArr2[0] = valueOf5;
                    objArr2[i37] = valueOf6;
                    objArr2[c2] = arrayList7;
                    objArr2[3] = valueOf7;
                    objArr2[4] = valueOf8;
                    objArr2[5] = valueOf9;
                    objArr2[6] = valueOf10;
                    objArr2[7] = valueOf11;
                    objArr2[8] = valueOf12;
                    objArr2[9] = valueOf13;
                    objArr2[10] = valueOf14;
                    objArr2[11] = valueOf15;
                    objArr2[12] = valueOf16;
                    objArr2[13] = valueOf17;
                    objArr2[14] = valueOf18;
                    notificationCenter2.k(q28.C, objArr2);
                } else {
                    final gvd d4 = hvd.d(hvdVar4, "loadReplyMessagesForMessages");
                    c57 mediaDataController = wp7Var6.getMediaDataController();
                    final int i50 = i;
                    final long j23 = j192;
                    final boolean z19 = z6;
                    wp7Var5 = wp7Var6;
                    Runnable runnable2 = new Runnable() { // from class: hn7
                        @Override // java.lang.Runnable
                        public final void run() {
                            hvd.a(d4);
                            wp7 wp7Var7 = wp7.this;
                            boolean z20 = z16;
                            int i51 = i43;
                            boolean z21 = z15;
                            boolean z22 = z18;
                            int i52 = i44;
                            if (!z20) {
                                wp7Var7.getNotificationCenter().k(q28.G, Integer.valueOf(i51), Integer.valueOf(i50), Boolean.valueOf(z21), Boolean.valueOf(z22), Integer.valueOf(i52));
                                return;
                            }
                            final long j24 = j22;
                            int i53 = i42;
                            ArrayList arrayList8 = arrayList7;
                            int i54 = i35;
                            int i55 = i45;
                            int i56 = i46;
                            int i57 = i39;
                            int i58 = i47;
                            int i59 = i48;
                            int i60 = i49;
                            int i61 = i38;
                            co7 co7Var = new co7(wp7Var7, j24, i53, arrayList8, z21, i54, i52, i55, i56, i57, z22, i51, i58, i59, i60, i61);
                            if (!z21 && i61 == 0) {
                                final long j25 = j23;
                                if ((j25 == 0 || z19) && !arrayList8.isEmpty() && (i57 == 2 || i57 == 3 || i57 == 4)) {
                                    final ms7 messagesStorage = wp7Var7.getMessagesStorage();
                                    final ho7 ho7Var = new ho7(wp7Var7, arrayList8, co7Var, (byte) 0);
                                    final long e = messagesStorage.getUserConfig().e();
                                    messagesStorage.a.b(new Runnable() { // from class: rr7
                                        /* JADX WARN: Removed duplicated region for block: B:50:0x0101  */
                                        /* JADX WARN: Removed duplicated region for block: B:54:0x010d  */
                                        @Override // java.lang.Runnable
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public final void run() {
                                            SQLiteCursor sQLiteCursor;
                                            SQLiteCursor sQLiteCursor2;
                                            ArrayList arrayList9;
                                            ArrayList arrayList10;
                                            SQLiteCursor queryFinalized;
                                            ms7 ms7Var = ms7.this;
                                            long j26 = j25;
                                            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                                            try {
                                                arrayList9 = new ArrayList();
                                                arrayList10 = new ArrayList();
                                                SQLiteDatabase sQLiteDatabase = ms7Var.b;
                                                long j27 = j24;
                                                if (j26 != 0) {
                                                    try {
                                                        Locale locale = Locale.US;
                                                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT read_state, data, send_state, mid, date, ttl FROM messages_topics WHERE uid = " + j27 + " AND topic_id = " + j26 + " AND mid < 0 ORDER BY date DESC, mid ASC", new Object[0]);
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        sQLiteCursor2 = null;
                                                        try {
                                                            tL_messages_messages.messages.clear();
                                                            ms7Var.p(e, true);
                                                            if (sQLiteCursor2 != null) {
                                                                sQLiteCursor2.dispose();
                                                            }
                                                            ho7Var.a(tL_messages_messages);
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            if (sQLiteCursor2 != null) {
                                                                sQLiteCursor2.dispose();
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        sQLiteCursor2 = null;
                                                        if (sQLiteCursor2 != null) {
                                                        }
                                                        throw th;
                                                    }
                                                } else {
                                                    Locale locale2 = Locale.US;
                                                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT read_state, data, send_state, mid, date, ttl FROM messages_v2 WHERE uid = " + j27 + " AND mid < 0 ORDER BY date DESC, mid ASC", new Object[0]);
                                                }
                                                SQLiteCursor sQLiteCursor3 = queryFinalized;
                                                while (sQLiteCursor3.next()) {
                                                    try {
                                                        NativeByteBuffer byteBufferValue = sQLiteCursor3.byteBufferValue(1);
                                                        if (byteBufferValue != null) {
                                                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                            if (TLdeserialize == null) {
                                                                byteBufferValue.reuse();
                                                            } else {
                                                                TLdeserialize.send_state = sQLiteCursor3.intValue(2);
                                                                TLdeserialize.id = sQLiteCursor3.intValue(3);
                                                                long j28 = e;
                                                                if (j27 == j28) {
                                                                    TLdeserialize.out = true;
                                                                }
                                                                TLdeserialize.readAttachPath(byteBufferValue, j28);
                                                                byteBufferValue.reuse();
                                                                hh7.a6(sQLiteCursor3.intValue(0), TLdeserialize);
                                                                TLdeserialize.date = sQLiteCursor3.intValue(4);
                                                                TLdeserialize.dialog_id = j27;
                                                                if (TLdeserialize.ttl == 0) {
                                                                    TLdeserialize.ttl = sQLiteCursor3.intValue(5);
                                                                }
                                                                tL_messages_messages.messages.add(TLdeserialize);
                                                                ms7.d(TLdeserialize, arrayList9, arrayList10, null);
                                                            }
                                                        }
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        sQLiteCursor2 = sQLiteCursor3;
                                                        tL_messages_messages.messages.clear();
                                                        ms7Var.p(e, true);
                                                        if (sQLiteCursor2 != null) {
                                                        }
                                                        ho7Var.a(tL_messages_messages);
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        sQLiteCursor2 = sQLiteCursor3;
                                                        if (sQLiteCursor2 != null) {
                                                        }
                                                        throw th;
                                                    }
                                                }
                                                sQLiteCursor = null;
                                                sQLiteCursor3.dispose();
                                            } catch (Exception e4) {
                                                e = e4;
                                                sQLiteCursor = null;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                sQLiteCursor = null;
                                            }
                                            try {
                                                if (!arrayList9.isEmpty()) {
                                                    ms7Var.n0(arrayList9, tL_messages_messages.users, false);
                                                }
                                                if (!arrayList10.isEmpty()) {
                                                    ms7Var.S(TextUtils.join(",", arrayList10), tL_messages_messages.chats);
                                                }
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor2 = sQLiteCursor;
                                                tL_messages_messages.messages.clear();
                                                ms7Var.p(e, true);
                                                if (sQLiteCursor2 != null) {
                                                }
                                                ho7Var.a(tL_messages_messages);
                                            } catch (Throwable th5) {
                                                th = th5;
                                                sQLiteCursor2 = sQLiteCursor;
                                                if (sQLiteCursor2 != null) {
                                                }
                                                throw th;
                                            }
                                            ho7Var.a(tL_messages_messages);
                                        }
                                    });
                                    return;
                                }
                            }
                            co7Var.run();
                        }
                    };
                    j20 = j22;
                    mediaDataController.a1(arrayList7, j20, i38, j23, runnable2, i43, hvdVar4);
                }
                ArrayList arrayList8 = arrayList32;
                if (!arrayList8.isEmpty()) {
                    dv6 dv6Var15 = wp7Var5.M1;
                    if (!arrayList8.isEmpty()) {
                        int i51 = i37;
                        final boolean z20 = i38 == i51 ? i51 : 0;
                        final ArrayList arrayList9 = new ArrayList();
                        TLRPC.Chat O0 = cm3.y(j20) ? wp7Var5.O0(Long.valueOf(-j20)) : null;
                        ArrayList arrayList10 = (ArrayList) dv6Var15.f(j20);
                        for (int i52 = 0; i52 < arrayList8.size(); i52++) {
                            Integer num4 = (Integer) arrayList8.get(i52);
                            if (arrayList10 == null || !arrayList10.contains(num4)) {
                                arrayList9.add(num4);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            if (arrayList10 == null) {
                                arrayList10 = cz6.r(dv6Var15, j20);
                            }
                            arrayList10.addAll(arrayList9);
                            if (xg2.T(O0)) {
                                mxc mxcVar = new mxc();
                                mxcVar.channel = wp7.k1(O0);
                                mxcVar.id = wp7.m1(arrayList9);
                                s5dVar = mxcVar;
                            } else {
                                s5d s5dVar2 = new s5d();
                                s5dVar2.id = wp7.m1(arrayList9);
                                s5dVar = s5dVar2;
                            }
                            ConnectionsManager connectionsManager = wp7Var5.getConnectionsManager();
                            final long j24 = j20;
                            final wp7 wp7Var7 = wp7Var5;
                            RequestDelegate requestDelegate = new RequestDelegate() { // from class: do7
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                    wp7 wp7Var8 = wp7.this;
                                    ConcurrentHashMap concurrentHashMap3 = wp7Var8.V;
                                    ConcurrentHashMap concurrentHashMap4 = wp7Var8.U;
                                    if (tL_error != null) {
                                        return;
                                    }
                                    TLRPC.messages_Messages messages_messages6 = (TLRPC.messages_Messages) tLObject;
                                    dv6 dv6Var16 = new dv6();
                                    for (int i53 = 0; i53 < messages_messages6.users.size(); i53++) {
                                        TLRPC.User user3 = messages_messages6.users.get(i53);
                                        dv6Var16.k(user3.id, user3);
                                    }
                                    dv6 dv6Var17 = new dv6();
                                    for (int i54 = 0; i54 < messages_messages6.chats.size(); i54++) {
                                        TLRPC.Chat chat2 = messages_messages6.chats.get(i54);
                                        dv6Var17.k(chat2.id, chat2);
                                    }
                                    long j25 = j24;
                                    Integer num5 = (Integer) concurrentHashMap4.get(Long.valueOf(j25));
                                    if (num5 == null) {
                                        num5 = Integer.valueOf(wp7Var8.getMessagesStorage().V(j25, false));
                                        concurrentHashMap4.put(Long.valueOf(j25), num5);
                                    }
                                    Integer num6 = num5;
                                    Integer num7 = (Integer) concurrentHashMap3.get(Long.valueOf(j25));
                                    boolean z21 = true;
                                    if (num7 == null) {
                                        num7 = Integer.valueOf(wp7Var8.getMessagesStorage().V(j25, true));
                                        concurrentHashMap3.put(Long.valueOf(j25), num7);
                                    }
                                    Integer num8 = num7;
                                    ArrayList arrayList11 = new ArrayList();
                                    int i55 = 0;
                                    while (true) {
                                        int size5 = messages_messages6.messages.size();
                                        ArrayList<TLRPC.Message> arrayList12 = messages_messages6.messages;
                                        if (i55 >= size5) {
                                            lz5.T(arrayList12);
                                            wp7Var8.getMessagesStorage().m1(-1, 0, i38, j25, 0L, messages_messages6, false);
                                            an.h3(new dn7(wp7Var8, j25, arrayList9, arrayList11, (byte) 17));
                                            return;
                                        }
                                        TLRPC.Message message7 = arrayList12.get(i55);
                                        message7.dialog_id = j25;
                                        if (!z20) {
                                            message7.unread = (message7.out ? num8 : num6).intValue() < message7.id ? z21 : false;
                                        }
                                        ArrayList arrayList13 = arrayList11;
                                        arrayList13.add(new hh7(wp7Var8.currentAccount, message7, dv6Var16, dv6Var17, true, true));
                                        i55++;
                                        arrayList11 = arrayList13;
                                        z21 = true;
                                    }
                                }
                            };
                            j21 = j24;
                            i38 = i38;
                            connectionsManager.sendRequest(s5dVar, requestDelegate);
                            hashMap22 = hashMap2;
                            if (!hashMap22.isEmpty()) {
                                wp7Var5.v4(j21, hashMap22, i38);
                            }
                            hvd.a(d3);
                            hvd.b(hvdVar4);
                        }
                    }
                }
                j21 = j20;
                hashMap22 = hashMap2;
                if (!hashMap22.isEmpty()) {
                }
                hvd.a(d3);
                hvd.b(hvdVar4);
            }
        });
    }

    public final void b5(long j, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar) {
        if (tL_chatBannedRights == null) {
            return;
        }
        l3d l3dVar = new l3d();
        l3dVar.peer = n1(-j);
        l3dVar.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequestTypedAndProcessUpdates(l3dVar, new oc((byte) 0), new vn7(this, j, eVar, l3dVar, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(ArrayList arrayList, int i, int i2, ArrayList arrayList2, long j) {
        boolean[] zArr;
        long j2;
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2;
        TLRPC.Dialog dialog;
        boolean[] zArr2;
        int i3;
        int i4;
        int i5 = i;
        e1d e1dVar = new e1d();
        e1dVar.folder_peers = new ArrayList<>();
        if (j == 0) {
            long e = getUserConfig().e();
            int size = arrayList.size();
            int i6 = 0;
            boolean z = false;
            int i7 = 0;
            boolean[] zArr3 = null;
            while (i6 < size) {
                long longValue = ((Long) arrayList.get(i6)).longValue();
                if ((cm3.y(longValue) || cm3.D(longValue) || cm3.B(longValue)) && !((i5 == 1 && (longValue == e || longValue == 777000 || K2(longValue, false))) || (dialog = (TLRPC.Dialog) this.W.f(longValue)) == null)) {
                    dialog.folder_id = i5;
                    if (i2 > 0) {
                        dialog.pinned = true;
                        dialog.pinnedNum = i2;
                    } else {
                        dialog.pinned = false;
                        dialog.pinnedNum = 0;
                    }
                    if (zArr3 == null) {
                        boolean[] zArr4 = new boolean[1];
                        this.m0 = true;
                        r0(i5, zArr4);
                        zArr2 = zArr4;
                    } else {
                        zArr2 = zArr3;
                    }
                    if (cm3.B(longValue)) {
                        i3 = size;
                        int i8 = i5;
                        i4 = i6;
                        getMessagesStorage().M1(null, null, longValue, i8);
                        i5 = i8;
                    } else {
                        i3 = size;
                        i4 = i6;
                        f3c f3cVar = new f3c();
                        f3cVar.folder_id = i5;
                        f3cVar.peer = n1(longValue);
                        e1dVar.folder_peers.add(f3cVar);
                        i7 = f3cVar.getObjectSize() + i7;
                    }
                    z = true;
                    zArr3 = zArr2;
                } else {
                    i3 = size;
                    i4 = i6;
                }
                i6 = i4 + 1;
                size = i3;
            }
            if (!z) {
                return 0;
            }
            o5(null);
            getNotificationCenter().k(q28.r, new Object[0]);
            if (i7 != 0) {
                try {
                    nativeByteBuffer2 = new NativeByteBuffer(i7 + 12);
                } catch (Exception e2) {
                    e = e2;
                    nativeByteBuffer = null;
                }
                try {
                    nativeByteBuffer2.writeInt32(17);
                    nativeByteBuffer2.writeInt32(i5);
                    nativeByteBuffer2.writeInt32(e1dVar.folder_peers.size());
                    int size2 = e1dVar.folder_peers.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        e1dVar.folder_peers.get(i9).serializeToStream(nativeByteBuffer2);
                    }
                } catch (Exception e3) {
                    e = e3;
                    nativeByteBuffer = nativeByteBuffer2;
                    lk4.g(e, true);
                    nativeByteBuffer2 = nativeByteBuffer;
                    j2 = getMessagesStorage().B(nativeByteBuffer2);
                    zArr = zArr3;
                    if (!e1dVar.folder_peers.isEmpty()) {
                    }
                    if (zArr != null) {
                    }
                }
                j2 = getMessagesStorage().B(nativeByteBuffer2);
            } else {
                j2 = 0;
            }
            zArr = zArr3;
        } else {
            e1dVar.folder_peers = arrayList2;
            zArr = null;
            j2 = j;
        }
        if (!e1dVar.folder_peers.isEmpty()) {
            getConnectionsManager().sendRequest(e1dVar, new pk7(this, j2, (byte) 10));
            getMessagesStorage().M1(null, e1dVar.folder_peers, 0L, i5);
        }
        if (zArr != null) {
            return 0;
        }
        return zArr[0] ? 2 : 1;
    }

    public final void c0(int i, int i2, long j, long j2) {
        getMessagesStorage().a.b(new il7(this, j, j2, i, i2, (byte) 0));
    }

    public final TLRPC.EncryptedChat c1(Integer num) {
        return (TLRPC.EncryptedChat) this.c.get(num);
    }

    public final TLRPC.UserFull c2(long j) {
        return (TLRPC.UserFull) this.g1.f(j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:301:0x06a1, code lost:
    
        if (r4 == r6) goto L287;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x06a5, code lost:
    
        if (r8 == r5) goto L290;
     */
    /* JADX WARN: Removed duplicated region for block: B:1007:0x171c  */
    /* JADX WARN: Removed duplicated region for block: B:1013:0x1738  */
    /* JADX WARN: Removed duplicated region for block: B:1098:0x1893  */
    /* JADX WARN: Removed duplicated region for block: B:1108:0x1912  */
    /* JADX WARN: Removed duplicated region for block: B:1122:0x1974  */
    /* JADX WARN: Removed duplicated region for block: B:1124:0x1984  */
    /* JADX WARN: Removed duplicated region for block: B:1126:0x1988  */
    /* JADX WARN: Removed duplicated region for block: B:1129:0x198e  */
    /* JADX WARN: Removed duplicated region for block: B:1138:0x19ce  */
    /* JADX WARN: Removed duplicated region for block: B:1141:0x19e1  */
    /* JADX WARN: Removed duplicated region for block: B:1144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1146:0x1981  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x0d64  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c3(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, dv6 dv6Var, int i2, LongSparseIntArray longSparseIntArray, dv6 dv6Var2, dv6 dv6Var3, ArrayList arrayList5, dv6 dv6Var4, dv6 dv6Var5, ib4 ib4Var, dv6 dv6Var6, boolean z, ArrayList arrayList6, ArrayList arrayList7, dv6 dv6Var7, dv6 dv6Var8, dv6 dv6Var9, ArrayList arrayList8) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        dv6 dv6Var10;
        boolean z4;
        dv6 dv6Var11;
        int i8;
        char c;
        int i9;
        int i10;
        hh7 hh7Var;
        int i11;
        boolean z6;
        dv6 dv6Var12;
        int i12;
        int i13;
        long j;
        char c2;
        boolean z7;
        int i14;
        int i15;
        int i16;
        ArrayList arrayList9;
        ArrayList arrayList10;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        ArrayList arrayList11;
        int i24;
        int i25;
        int i26;
        ConferenceCall conferenceCall;
        TLRPC.ChatFull P0;
        long j2;
        TLRPC.UserFull userFull;
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        long j3;
        long j4;
        boolean z8;
        boolean z9;
        long j5;
        TLRPC.ChatFull P02;
        int i27;
        int i28;
        TLRPC.Dialog dialog;
        vg2 i1;
        SharedPreferences.Editor editor;
        long j6;
        long j7;
        boolean z10;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        TLRPC.User user;
        TLRPC.UserProfilePhoto userProfilePhoto;
        boolean z11;
        long j8;
        String str;
        ArrayList<uec> arrayList12;
        int i29;
        wp7 wp7Var = this;
        ArrayList arrayList13 = arrayList;
        int i30 = q28.z;
        int i31 = q28.y;
        int i32 = q28.l0;
        int i33 = q28.o0;
        char c3 = 0;
        int i34 = q28.G0;
        if (arrayList13 != null) {
            ArrayList arrayList14 = new ArrayList();
            ArrayList arrayList15 = new ArrayList();
            int size = arrayList13.size();
            i6 = i;
            int i35 = 0;
            SharedPreferences.Editor editor2 = null;
            i7 = 0;
            z2 = false;
            while (i35 < size) {
                p8c p8cVar = (p8c) arrayList13.get(i35);
                int i36 = i30;
                if (p8cVar instanceof kbc) {
                    i14 = i31;
                    i15 = i32;
                    wp7Var.getMessagesStorage().a.b(new md7(wp7Var, (kbc) p8cVar, (byte) 4));
                } else {
                    i14 = i31;
                    i15 = i32;
                    if (p8cVar instanceof rcc) {
                        rcc rccVar = (rcc) p8cVar;
                        v5c v5cVar = rccVar.key;
                        if (v5cVar == v5c.y) {
                            wp7Var.getContactsController().M(0, rccVar.rules);
                        } else if (v5cVar == v5c.d) {
                            wp7Var.getContactsController().M(1, rccVar.rules);
                        } else if (v5cVar == v5c.h) {
                            wp7Var.getContactsController().M(2, rccVar.rules);
                        } else if (v5cVar == v5c.r) {
                            wp7Var.getContactsController().M(3, rccVar.rules);
                        } else if (v5cVar == v5c.s) {
                            wp7Var.getContactsController().M(4, rccVar.rules);
                        } else if (v5cVar == v5c.e) {
                            wp7Var.getContactsController().M(5, rccVar.rules);
                        } else if (v5cVar == v5c.n) {
                            wp7Var.getContactsController().M(6, rccVar.rules);
                        } else if (v5cVar == v5c.b) {
                            wp7Var.getContactsController().M(7, rccVar.rules);
                        } else if (v5cVar == v5c.H) {
                            wp7Var.getContactsController().M(8, rccVar.rules);
                        } else if (v5cVar == v5c.a) {
                            wp7Var.getContactsController().M(9, rccVar.rules);
                        } else if (v5cVar == v5c.c) {
                            wp7Var.getContactsController().M(11, rccVar.rules);
                        } else if (v5cVar == v5c.x) {
                            wp7Var.getContactsController().M(12, rccVar.rules);
                        }
                    } else if (p8cVar instanceof udc) {
                        g55.c(wp7Var.currentAccount).h((udc) p8cVar);
                    } else if (p8cVar instanceof vdc) {
                        g55.c(wp7Var.currentAccount).i((vdc) p8cVar);
                    } else if (p8cVar instanceof xdc) {
                        bw0.g(wp7Var.currentAccount).q((xdc) p8cVar);
                    } else {
                        if (p8cVar instanceof kec) {
                            kec kecVar = (kec) p8cVar;
                            TLRPC.User b2 = wp7Var.b2(Long.valueOf(kecVar.user_id));
                            TLRPC.UserStatus userStatus = kecVar.status;
                            if (userStatus instanceof TLRPC.TL_userStatusRecently) {
                                userStatus.expires = -100;
                            } else if (userStatus instanceof TLRPC.TL_userStatusLastWeek) {
                                userStatus.expires = -101;
                            } else if (userStatus instanceof TLRPC.TL_userStatusLastMonth) {
                                userStatus.expires = -102;
                            }
                            i16 = size;
                            if (b2 != null) {
                                b2.id = kecVar.user_id;
                                b2.status = userStatus;
                            }
                            TLRPC.TL_user tL_user = new TLRPC.TL_user();
                            tL_user.id = kecVar.user_id;
                            tL_user.status = kecVar.status;
                            arrayList15.add(tL_user);
                            if (kecVar.user_id == wp7Var.getUserConfig().e()) {
                                wp7Var.getNotificationsController().V(kecVar.status.expires);
                            }
                        } else {
                            i16 = size;
                            if (p8cVar instanceof pbc) {
                                pbc pbcVar = (pbc) p8cVar;
                                tfb.t(wp7Var.currentAccount).a0(pbcVar.channel_id, cm3.n(pbcVar.saved_peer_id), pbcVar.exception);
                            } else if (p8cVar instanceof hcc) {
                                ej2.e(wp7Var.currentAccount).m((hcc) p8cVar);
                            } else if (p8cVar instanceof hec) {
                                hec hecVar = (hec) p8cVar;
                                TLRPC.User b22 = wp7Var.b2(Long.valueOf(hecVar.user_id));
                                if (b22 != null) {
                                    b22.id = hecVar.user_id;
                                    b22.emoji_status = hecVar.emoji_status;
                                    if (nee.D(b22)) {
                                        q28 notificationCenter = wp7Var.getNotificationCenter();
                                        int i37 = q28.v5;
                                        Object[] objArr = new Object[1];
                                        objArr[c3] = b22;
                                        notificationCenter.k(i37, objArr);
                                    }
                                }
                                TLRPC.TL_user tL_user2 = new TLRPC.TL_user();
                                tL_user2.id = hecVar.user_id;
                                tL_user2.emoji_status = hecVar.emoji_status;
                                arrayList14.add(tL_user2);
                            } else if (p8cVar instanceof iec) {
                                iec iecVar = (iec) p8cVar;
                                TLRPC.User b23 = wp7Var.b2(Long.valueOf(iecVar.user_id));
                                if (b23 != null) {
                                    if (!nee.y(b23)) {
                                        b23.first_name = iecVar.first_name;
                                        b23.last_name = iecVar.last_name;
                                    }
                                    if (b23.usernames != null) {
                                        for (int i38 = 0; i38 < b23.usernames.size(); i38++) {
                                            uec uecVar = b23.usernames.get(i38);
                                            if (uecVar != null && !TextUtils.isEmpty(uecVar.username)) {
                                                wp7Var.e.remove(uecVar.username);
                                            }
                                        }
                                    }
                                    int i39 = 0;
                                    while (true) {
                                        int size2 = iecVar.usernames.size();
                                        arrayList12 = iecVar.usernames;
                                        if (i39 >= size2) {
                                            break;
                                        }
                                        String str2 = arrayList12.get(i39).username;
                                        if (!TextUtils.isEmpty(str2) && iecVar.usernames.get(i39).active) {
                                            wp7Var.e.put(str2, b23);
                                        }
                                        i39++;
                                    }
                                    if (arrayList12 != null) {
                                        int size3 = arrayList12.size();
                                        i29 = 1;
                                        if (size3 > 1) {
                                            str = null;
                                            b23.username = null;
                                            b23.usernames = iecVar.usernames;
                                        }
                                    } else {
                                        i29 = 1;
                                    }
                                    str = null;
                                    ArrayList<uec> arrayList16 = iecVar.usernames;
                                    b23.username = (arrayList16 == null || arrayList16.size() != i29) ? null : iecVar.usernames.get(0).username;
                                    b23.usernames.clear();
                                } else {
                                    str = null;
                                }
                                TLRPC.TL_user tL_user3 = new TLRPC.TL_user();
                                tL_user3.id = iecVar.user_id;
                                tL_user3.first_name = iecVar.first_name;
                                tL_user3.last_name = iecVar.last_name;
                                ArrayList<uec> arrayList17 = iecVar.usernames;
                                tL_user3.username = (arrayList17 == null || arrayList17.size() != 1) ? str : iecVar.usernames.get(0).username;
                                arrayList14.add(tL_user3);
                            } else {
                                if (p8cVar instanceof hac) {
                                    hac hacVar = (hac) p8cVar;
                                    TLRPC.DialogPeer dialogPeer = hacVar.peer;
                                    i17 = i35;
                                    i18 = i33;
                                    i19 = i34;
                                    i20 = i36;
                                    i21 = i14;
                                    i22 = i15;
                                    arrayList9 = arrayList14;
                                    arrayList10 = arrayList15;
                                    if (!wp7Var.R3(dialogPeer instanceof TLRPC.TL_dialogPeer ? cm3.n(((TLRPC.TL_dialogPeer) dialogPeer).peer) : 0L, hacVar.pinned, null, -1L)) {
                                        wp7Var.getUserConfig().x(hacVar.folder_id, false);
                                        wp7Var.getUserConfig().u(false);
                                        wp7Var.o3(hacVar.folder_id);
                                    }
                                } else {
                                    arrayList9 = arrayList14;
                                    arrayList10 = arrayList15;
                                    i17 = i35;
                                    i18 = i33;
                                    i19 = i34;
                                    i20 = i36;
                                    i21 = i14;
                                    i22 = i15;
                                    int i40 = 1;
                                    if (p8cVar instanceof mcc) {
                                        mcc mccVar = (mcc) p8cVar;
                                        wp7Var.getUserConfig().x(mccVar.folder_id, false);
                                        wp7Var.getUserConfig().u(false);
                                        if (mccVar.order != null) {
                                            ArrayList arrayList18 = new ArrayList();
                                            ArrayList<TLRPC.DialogPeer> arrayList19 = mccVar.order;
                                            int size4 = arrayList19.size();
                                            int i41 = 0;
                                            while (i41 < size4) {
                                                TLRPC.DialogPeer dialogPeer2 = arrayList19.get(i41);
                                                if (dialogPeer2 instanceof TLRPC.TL_dialogPeer) {
                                                    TLRPC.Peer peer = ((TLRPC.TL_dialogPeer) dialogPeer2).peer;
                                                    long j9 = peer.user_id;
                                                    if (j9 != 0) {
                                                        j8 = j9;
                                                    } else {
                                                        long j10 = peer.chat_id;
                                                        j8 = j10 != 0 ? -j10 : -peer.channel_id;
                                                    }
                                                    i40 = 1;
                                                } else {
                                                    j8 = 0;
                                                }
                                                i41 = vsf.f(i41, i40, j8, arrayList18);
                                            }
                                        }
                                        wp7Var.o3(mccVar.folder_id);
                                    } else if (p8cVar instanceof acc) {
                                        acc accVar = (acc) p8cVar;
                                        long n = cm3.n(accVar.peer);
                                        int i42 = accVar.story_id;
                                        TLRPC.Message message = new TLRPC.Message();
                                        message.id = -i42;
                                        message.dialog_id = n;
                                        message.peer_id = wp7Var.C1(n);
                                        message.date = wp7Var.getConnectionsManager().getCurrentTime();
                                        TLRPC.User b24 = wp7Var.getMessagesController().b2(Long.valueOf(message.dialog_id));
                                        if (b24 == null || !A1(wp7Var.currentAccount).getBoolean("EnableReactionsPreview", true)) {
                                            z11 = false;
                                            message.message = oo6.Z(2131746087, new Object[0]);
                                        } else {
                                            kl9 a = kl9.d(accVar.reaction).a();
                                            if (a.f != null) {
                                                message.message = oo6.Z(2131746088, nee.j(b24), a.f);
                                                z11 = false;
                                            } else {
                                                z11 = false;
                                                message.message = oo6.Z(2131746087, new Object[0]);
                                            }
                                        }
                                        ArrayList arrayList20 = new ArrayList();
                                        hh7 hh7Var2 = new hh7(wp7Var.currentAccount, message, z11, z11);
                                        hh7Var2.J = true;
                                        hh7Var2.a = (byte) 1;
                                        if (b24 == null || nee.z(b24)) {
                                            hh7Var2.c = oo6.L0(2131746086);
                                        } else {
                                            hh7Var2.c = nee.j(b24);
                                        }
                                        arrayList20.add(hh7Var2);
                                        wp7Var.getNotificationsController().K(arrayList20, true, false, null);
                                    } else {
                                        byte b = 2;
                                        if (p8cVar instanceof wdc) {
                                            wdc wdcVar = (wdc) p8cVar;
                                            boolean z12 = wdcVar.balance instanceof TL_stars.TL_starsTonAmount;
                                            tfb.v(wp7Var.currentAccount, z12).j0(wdcVar.balance);
                                            tfb.v(wp7Var.currentAccount, z12).Q(false);
                                        } else {
                                            if (p8cVar instanceof gec) {
                                                gec gecVar = (gec) p8cVar;
                                                TLRPC.User b25 = wp7Var.b2(Long.valueOf(gecVar.user_id));
                                                if (arrayList2 != null) {
                                                    for (int i43 = 0; i43 < arrayList2.size(); i43++) {
                                                        user = (TLRPC.User) arrayList2.get(i43);
                                                        if (user != null && user.id == gecVar.user_id) {
                                                            break;
                                                        }
                                                    }
                                                }
                                                user = null;
                                                if (user == null || (userProfilePhoto = user.photo) == null) {
                                                    arrayList11 = arrayList9;
                                                } else {
                                                    if (b25 != null) {
                                                        b25.photo = userProfilePhoto;
                                                    }
                                                    TLRPC.TL_user tL_user4 = new TLRPC.TL_user();
                                                    tL_user4.id = user.id;
                                                    tL_user4.photo = user.photo;
                                                    arrayList11 = arrayList9;
                                                    arrayList11.add(tL_user4);
                                                }
                                                if (nee.D(b25)) {
                                                    i23 = i22;
                                                    wp7Var.getNotificationCenter().k(i23, new Object[0]);
                                                } else {
                                                    i23 = i22;
                                                }
                                            } else {
                                                i23 = i22;
                                                arrayList11 = arrayList9;
                                                if (p8cVar instanceof jec) {
                                                    jec jecVar = (jec) p8cVar;
                                                    TLRPC.User b26 = wp7Var.b2(Long.valueOf(jecVar.user_id));
                                                    if (b26 != null) {
                                                        b26.phone = jecVar.phone;
                                                        Utilities.h.b(new yj7(wp7Var, b26, b));
                                                        if (nee.D(b26)) {
                                                            wp7Var.getNotificationCenter().k(i23, new Object[0]);
                                                        }
                                                    }
                                                    TLRPC.TL_user tL_user5 = new TLRPC.TL_user();
                                                    tL_user5.id = jecVar.user_id;
                                                    tL_user5.phone = jecVar.phone;
                                                    arrayList11.add(tL_user5);
                                                } else if (p8cVar instanceof bcc) {
                                                    bcc bccVar = (bcc) p8cVar;
                                                    if (bccVar.notify_settings instanceof TLRPC.TL_peerNotifySettings) {
                                                        i7 |= 32;
                                                        if (editor2 == null) {
                                                            editor2 = wp7Var.c4.edit();
                                                        }
                                                        SharedPreferences.Editor editor3 = editor2;
                                                        wp7Var.getConnectionsManager().getCurrentTime();
                                                        TLRPC.NotifyPeer notifyPeer = bccVar.peer;
                                                        if (notifyPeer instanceof TLRPC.TL_notifyPeer) {
                                                            editor = editor3;
                                                            TLRPC.Peer peer2 = ((TLRPC.TL_notifyPeer) notifyPeer).peer;
                                                            long j11 = peer2.user_id;
                                                            if (j11 != 0) {
                                                                j6 = j11;
                                                            } else {
                                                                long j12 = peer2.chat_id;
                                                                j6 = j12 != 0 ? -j12 : -peer2.channel_id;
                                                            }
                                                            j7 = 0;
                                                        } else if (notifyPeer instanceof TLRPC.TL_notifyForumTopic) {
                                                            TLRPC.TL_notifyForumTopic tL_notifyForumTopic = (TLRPC.TL_notifyForumTopic) notifyPeer;
                                                            TLRPC.Peer peer3 = tL_notifyForumTopic.peer;
                                                            j6 = peer3.user_id;
                                                            if (j6 == 0) {
                                                                long j13 = peer3.chat_id;
                                                                j6 = j13 != 0 ? -j13 : -peer3.channel_id;
                                                            }
                                                            editor = editor3;
                                                            j7 = tL_notifyForumTopic.top_msg_id;
                                                        } else {
                                                            if (notifyPeer instanceof TLRPC.TL_notifyChats) {
                                                                TLRPC.PeerNotifySettings peerNotifySettings = bccVar.notify_settings;
                                                                if ((peerNotifySettings.flags & 1) != 0) {
                                                                    editor3.putBoolean("EnablePreviewGroup", peerNotifySettings.show_previews);
                                                                }
                                                                if ((bccVar.notify_settings.flags & 4) != 0) {
                                                                    int i44 = wp7Var.c4.getInt("EnableGroup2", 0);
                                                                    int i45 = bccVar.notify_settings.mute_until;
                                                                    if (i44 != i45) {
                                                                        editor3.putInt("EnableGroup2", i45);
                                                                        editor3.putBoolean("overwrite_group", true);
                                                                        an.h3(new dl7(wp7Var, (byte) 18));
                                                                    }
                                                                }
                                                                editor = editor3;
                                                                wp7Var.getNotificationsController().k0.a(bccVar.notify_settings.android_sound, editor, 0L, 0L, 0);
                                                            } else {
                                                                if (notifyPeer instanceof TLRPC.TL_notifyUsers) {
                                                                    TLRPC.PeerNotifySettings peerNotifySettings2 = bccVar.notify_settings;
                                                                    if ((peerNotifySettings2.flags & 1) != 0) {
                                                                        editor3.putBoolean("EnablePreviewAll", peerNotifySettings2.show_previews);
                                                                    }
                                                                    int i46 = bccVar.notify_settings.flags;
                                                                    if (wp7Var.c4.contains("EnableAllStories")) {
                                                                        z10 = true;
                                                                        bool = Boolean.valueOf(wp7Var.c4.getBoolean("EnableAllStories", true));
                                                                    } else {
                                                                        z10 = true;
                                                                        bool = null;
                                                                    }
                                                                    Boolean valueOf = wp7Var.c4.contains("EnableHideStoriesSenders") ? Boolean.valueOf(wp7Var.c4.getBoolean("EnableHideStoriesSenders", z10)) : null;
                                                                    TLRPC.PeerNotifySettings peerNotifySettings3 = bccVar.notify_settings;
                                                                    if ((peerNotifySettings3.flags & 64) != 0) {
                                                                        boolean z13 = !peerNotifySettings3.stories_muted;
                                                                        bool2 = Boolean.valueOf(z13);
                                                                        editor3.putBoolean("EnableAllStories", z13);
                                                                    } else {
                                                                        bool2 = null;
                                                                    }
                                                                    TLRPC.PeerNotifySettings peerNotifySettings4 = bccVar.notify_settings;
                                                                    if ((peerNotifySettings4.flags & 128) != 0) {
                                                                        boolean z14 = peerNotifySettings4.stories_hide_sender;
                                                                        bool3 = Boolean.valueOf(z14);
                                                                        editor3.putBoolean("EnableHideStoriesSenders", z14);
                                                                    } else {
                                                                        bool3 = null;
                                                                    }
                                                                    if ((bool == null) == (bool2 == null)) {
                                                                        if ((valueOf == null) == (bool3 == null)) {
                                                                            if (bool != null) {
                                                                            }
                                                                            if (valueOf != null) {
                                                                            }
                                                                            wp7Var.getNotificationsController().k0.a(bccVar.notify_settings.android_sound, editor3, 0L, 0L, 1);
                                                                            if ((bccVar.notify_settings.flags & 4) != 0) {
                                                                                int i47 = wp7Var.c4.getInt("EnableAll2", 0);
                                                                                int i48 = bccVar.notify_settings.mute_until;
                                                                                if (i47 != i48) {
                                                                                    editor3.putInt("EnableAll2", i48);
                                                                                    editor3.putBoolean("overwrite_private", true);
                                                                                    an.h3(new dl7(wp7Var, (byte) 19));
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    editor3.putBoolean("overwrite_stories", true);
                                                                    wp7Var.getNotificationsController().k0.a(bccVar.notify_settings.android_sound, editor3, 0L, 0L, 1);
                                                                    if ((bccVar.notify_settings.flags & 4) != 0) {
                                                                    }
                                                                } else if (notifyPeer instanceof TLRPC.TL_notifyBroadcasts) {
                                                                    TLRPC.PeerNotifySettings peerNotifySettings5 = bccVar.notify_settings;
                                                                    if ((peerNotifySettings5.flags & 1) != 0) {
                                                                        editor3.putBoolean("EnablePreviewChannel", peerNotifySettings5.show_previews);
                                                                    }
                                                                    if ((bccVar.notify_settings.flags & 4) != 0) {
                                                                        int i49 = wp7Var.c4.getInt("EnableChannel2", 0);
                                                                        int i50 = bccVar.notify_settings.mute_until;
                                                                        if (i49 != i50) {
                                                                            editor3.putInt("EnableChannel2", i50);
                                                                            editor3.putBoolean("overwrite_channel", true);
                                                                            an.h3(new dl7(wp7Var, (byte) 20));
                                                                        }
                                                                    }
                                                                    editor = editor3;
                                                                    wp7Var.getNotificationsController().k0.a(bccVar.notify_settings.android_sound, editor, 0L, 0L, 2);
                                                                }
                                                                editor = editor3;
                                                            }
                                                            ms7 messagesStorage = wp7Var.getMessagesStorage();
                                                            messagesStorage.a.b(new iq7(messagesStorage, (byte) 14));
                                                            editor2 = editor;
                                                        }
                                                        long j14 = j6;
                                                        d58 d58Var = wp7Var.getNotificationsController().k0;
                                                        TLRPC.PeerNotifySettings peerNotifySettings6 = bccVar.notify_settings;
                                                        d58Var.getClass();
                                                        if (peerNotifySettings6 != null) {
                                                            Utilities.e.b(new e60((Object) d58Var, j14, j7, (Object) peerNotifySettings6, (byte) 12));
                                                        }
                                                        ms7 messagesStorage2 = wp7Var.getMessagesStorage();
                                                        messagesStorage2.a.b(new iq7(messagesStorage2, (byte) 14));
                                                        editor2 = editor;
                                                    }
                                                } else if (p8cVar instanceof sdc) {
                                                    d3b.n(wp7Var.currentAccount).A((sdc) p8cVar);
                                                } else if (p8cVar instanceof rbc) {
                                                    wp7Var.V1().b((rbc) p8cVar);
                                                } else if (p8cVar instanceof sbc) {
                                                    wp7Var.V1().c((sbc) p8cVar);
                                                } else if (p8cVar instanceof b9c) {
                                                    b9c b9cVar = (b9c) p8cVar;
                                                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) wp7Var.W.f(-b9cVar.channel_id);
                                                    TLRPC.Chat O0 = wp7Var.O0(Long.valueOf(b9cVar.channel_id));
                                                    if (O0 != null) {
                                                        if (dialog2 == null && (O0 instanceof TLRPC.TL_channel) && !O0.left) {
                                                            Utilities.d.b(new md7(wp7Var, b9cVar, (byte) 14));
                                                        } else if (xg2.r0(O0) && dialog2 != null && !wp7Var.H2(dialog2.id) && ((dialog = wp7Var.v2) == null || dialog.id != dialog2.id)) {
                                                            wp7Var.V(0, dialog2.id, false);
                                                        }
                                                        if (((O0 instanceof TLRPC.TL_channelForbidden) || O0.kicked) && (i1 = wp7Var.i1(O0.id, false, null)) != null) {
                                                            xac xacVar = new xac();
                                                            xacVar.peer = wp7Var.C1(-O0.id);
                                                            TLRPC.TL_groupCallDiscarded tL_groupCallDiscarded = new TLRPC.TL_groupCallDiscarded();
                                                            xacVar.call = tL_groupCallDiscarded;
                                                            TLRPC.GroupCall groupCall = i1.b;
                                                            tL_groupCallDiscarded.id = groupCall.id;
                                                            tL_groupCallDiscarded.access_hash = groupCall.access_hash;
                                                            i1.p(tL_groupCallDiscarded);
                                                            if (VoIPService.getSharedInstance() != null) {
                                                                VoIPService.getSharedInstance().onGroupCallUpdated(xacVar.call);
                                                            }
                                                        }
                                                    }
                                                    i6 |= TLObject.FLAG_13;
                                                    wp7Var.j3(0, b9cVar.channel_id, true);
                                                } else if (p8cVar instanceof l9c) {
                                                    l9c l9cVar = (l9c) p8cVar;
                                                    TLRPC.Chat O02 = wp7Var.O0(Long.valueOf(l9cVar.chat_id));
                                                    if (O02 != null && ((O02 instanceof TLRPC.TL_chatForbidden) || O02.kicked)) {
                                                        vg2 i110 = wp7Var.i1(O02.id, false, null);
                                                        if (i110 != null) {
                                                            xac xacVar2 = new xac();
                                                            xacVar2.peer = wp7Var.C1(-O02.id);
                                                            TLRPC.TL_groupCallDiscarded tL_groupCallDiscarded2 = new TLRPC.TL_groupCallDiscarded();
                                                            xacVar2.call = tL_groupCallDiscarded2;
                                                            TLRPC.GroupCall groupCall2 = i110.b;
                                                            tL_groupCallDiscarded2.id = groupCall2.id;
                                                            tL_groupCallDiscarded2.access_hash = groupCall2.access_hash;
                                                            i110.p(tL_groupCallDiscarded2);
                                                            if (VoIPService.getSharedInstance() != null) {
                                                                VoIPService.getSharedInstance().onGroupCallUpdated(xacVar2.call);
                                                            }
                                                        }
                                                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) wp7Var.W.f(-O02.id);
                                                        if (dialog3 != null) {
                                                            i28 = 0;
                                                            wp7Var.V(0, dialog3.id, false);
                                                            i6 |= TLObject.FLAG_13;
                                                            wp7Var.j3(i28, l9cVar.chat_id, true);
                                                        }
                                                    }
                                                    i28 = 0;
                                                    i6 |= TLObject.FLAG_13;
                                                    wp7Var.j3(i28, l9cVar.chat_id, true);
                                                } else if (p8cVar instanceof m9c) {
                                                    m9c m9cVar = (m9c) p8cVar;
                                                    TLRPC.Peer peer4 = m9cVar.peer;
                                                    long j15 = peer4.channel_id;
                                                    if (j15 == 0) {
                                                        j15 = peer4.chat_id;
                                                    }
                                                    TLRPC.Chat O03 = wp7Var.O0(Long.valueOf(j15));
                                                    if (O03 != null) {
                                                        O03.default_banned_rights = m9cVar.default_banned_rights;
                                                        an.h3(new gm7(wp7Var, O03, (byte) 0));
                                                    }
                                                } else if (p8cVar instanceof t8c) {
                                                    t8c t8cVar = (t8c) p8cVar;
                                                    wp7Var.getMediaDataController().n2(hh7.F1(t8cVar.peer), t8cVar);
                                                } else if (p8cVar instanceof ydc) {
                                                    wp7Var.getMediaDataController().d1(0, false, true);
                                                } else if (p8cVar instanceof zdc) {
                                                    zdc zdcVar = (zdc) p8cVar;
                                                    wp7Var.getMediaDataController().T1(zdcVar.masks ? 1 : zdcVar.emojis ? 5 : 0, zdcVar.order);
                                                } else {
                                                    boolean z15 = p8cVar instanceof idc;
                                                    if (z15) {
                                                        wp7Var.getMediaDataController().Y0(true);
                                                    } else if (z15) {
                                                        wp7Var.getMediaDataController().c1(true);
                                                    } else if (p8cVar instanceof mdc) {
                                                        wp7Var.L1(0L, true);
                                                    } else if (p8cVar instanceof qdc) {
                                                        c.F(wp7Var.currentAccount).c0((qdc) p8cVar);
                                                    } else if (p8cVar instanceof mec) {
                                                        c.F(wp7Var.currentAccount).d0((mec) p8cVar);
                                                    } else if (p8cVar instanceof nec) {
                                                        c.F(wp7Var.currentAccount).e0((nec) p8cVar);
                                                    } else if (p8cVar instanceof pec) {
                                                        c.F(wp7Var.currentAccount).g.p(((pec) p8cVar).session);
                                                    } else if (p8cVar instanceof tac) {
                                                        wp7Var.getMediaDataController().Z0(false, false, true, 2);
                                                    } else if (p8cVar instanceof u9c) {
                                                        wp7Var.getContactsController().l();
                                                    } else if (p8cVar instanceof zbc) {
                                                        wp7Var.getMediaDataController().b(((zbc) p8cVar).stickerset);
                                                    } else if (p8cVar instanceof ldc) {
                                                        wp7Var.e4.edit().putLong("lastGifLoadTime", 0L).commit();
                                                    } else if (p8cVar instanceof jdc) {
                                                        wp7Var.e4.edit().putLong("lastStickersLoadTime", 0L).commit();
                                                    } else {
                                                        if (p8cVar instanceof jac) {
                                                            jac jacVar = (jac) p8cVar;
                                                            TLRPC.Peer peer5 = jacVar.peer;
                                                            long j16 = peer5.user_id;
                                                            if (j16 == 0) {
                                                                long j17 = peer5.channel_id;
                                                                j16 = j17 != 0 ? -j17 : -peer5.chat_id;
                                                            }
                                                            long j18 = j16;
                                                            TLRPC.Peer peer6 = jacVar.saved_peer_id;
                                                            long n2 = peer6 != null ? cm3.n(peer6) : jacVar.top_msg_id;
                                                            wp7Var.getMediaDataController().D1(j18, n2, jacVar.draft);
                                                            wp7Var.getMediaDataController().W1(j18, n2, jacVar.draft, null, true);
                                                            i26 = i20;
                                                            i14 = i21;
                                                            i24 = i19;
                                                            z2 = true;
                                                        } else if (p8cVar instanceof aec) {
                                                            wp7Var.S1().h0(((aec) p8cVar).stealth_mode);
                                                        } else if (p8cVar instanceof zcc) {
                                                            wp7Var.getMediaDataController().g1(false, false);
                                                        } else if (p8cVar instanceof ycc) {
                                                            wp7Var.getMediaDataController().g1(true, false);
                                                        } else if (p8cVar instanceof qbc) {
                                                            qbc qbcVar = (qbc) p8cVar;
                                                            wp7Var.getMediaDataController().k1(qbcVar.stickerset, qbcVar.emojis, qbcVar.masks);
                                                        } else if (p8cVar instanceof ncc) {
                                                            ncc nccVar = (ncc) p8cVar;
                                                            long j19 = -cm3.n(nccVar.peer);
                                                            ArrayList h = wp7Var.m4.h(j19);
                                                            h.remove(Integer.valueOf(nccVar.topic_id));
                                                            if (nccVar.pinned) {
                                                                h.add(0, Integer.valueOf(nccVar.topic_id));
                                                            }
                                                            wp7Var.m4.a(j19, h, true);
                                                        } else {
                                                            boolean z16 = false;
                                                            if (p8cVar instanceof occ) {
                                                                occ occVar = (occ) p8cVar;
                                                                long n3 = cm3.n(occVar.peer);
                                                                ArrayList<Integer> arrayList21 = occVar.order;
                                                                h1e h1eVar = wp7Var.m4;
                                                                long j20 = -n3;
                                                                if (arrayList21 != null) {
                                                                    h1eVar.a(j20, arrayList21, true);
                                                                } else {
                                                                    h1eVar.getClass();
                                                                    an.h3(new nt2((Object) h1eVar, j20, z16, (byte) 6));
                                                                }
                                                            } else if (p8cVar instanceof mac) {
                                                                mac macVar = (mac) p8cVar;
                                                                wp7Var.m4.s(cm3.n(macVar.peer), macVar);
                                                            } else if (p8cVar instanceof cbc) {
                                                                cbc cbcVar = (cbc) p8cVar;
                                                                vg2 vg2Var = (vg2) wp7Var.i1.f(cbcVar.call.id);
                                                                if (vg2Var != null) {
                                                                    vg2Var.q(cbcVar, false);
                                                                }
                                                                if (VoIPService.getSharedInstance() != null) {
                                                                    VoIPService.getSharedInstance().onGroupCallParticipantsUpdate(cbcVar);
                                                                }
                                                            } else if (p8cVar instanceof xac) {
                                                                xac xacVar3 = (xac) p8cVar;
                                                                if (xacVar3.live_story) {
                                                                    wp7Var.getNotificationCenter().k(q28.y2, Long.valueOf(cm3.n(xacVar3.peer)), xacVar3.call);
                                                                }
                                                                vg2 vg2Var2 = (vg2) wp7Var.i1.f(xacVar3.call.id);
                                                                if (vg2Var2 != null) {
                                                                    vg2Var2.p(xacVar3.call);
                                                                    TLRPC.Chat O04 = wp7Var.O0(Long.valueOf(vg2Var2.c));
                                                                    if (O04 != null) {
                                                                        O04.call_active = xacVar3.call instanceof TLRPC.TL_groupCall;
                                                                    }
                                                                } else {
                                                                    TLRPC.Peer peer7 = xacVar3.peer;
                                                                    if (peer7 != null && (P02 = wp7Var.P0((j5 = -cm3.n(peer7)))) != null) {
                                                                        TLRPC.InputGroupCall inputGroupCall = P02.call;
                                                                        if (inputGroupCall == null) {
                                                                            i27 = 0;
                                                                        } else if (inputGroupCall.id != xacVar3.call.id) {
                                                                            i27 = 0;
                                                                        }
                                                                        wp7Var.j3(i27, j5, true);
                                                                    }
                                                                }
                                                                if (VoIPService.getSharedInstance() != null) {
                                                                    VoIPService.getSharedInstance().onGroupCallUpdated(xacVar3.call);
                                                                }
                                                            } else if (p8cVar instanceof jcc) {
                                                                TL_phone.PhoneCall phoneCall = ((jcc) p8cVar).phone_call;
                                                                VoIPService sharedInstance = VoIPService.getSharedInstance();
                                                                if (z31.a) {
                                                                    lk4.b("Received call in update: " + phoneCall);
                                                                    g09.r(phoneCall.id, new StringBuilder("call id "));
                                                                }
                                                                VoIPDebugToSend voIPDebugToSend = wp7Var.k1;
                                                                if (voIPDebugToSend != null && (phoneCall instanceof TL_phone.TL_phoneCallDiscarded)) {
                                                                    TL_phone.TL_phoneCallDiscarded tL_phoneCallDiscarded = (TL_phone.TL_phoneCallDiscarded) phoneCall;
                                                                    voIPDebugToSend.done(tL_phoneCallDiscarded.id, tL_phoneCallDiscarded.need_debug);
                                                                }
                                                                if (phoneCall instanceof TL_phone.phoneCallRequested) {
                                                                    if ((wp7Var.f3 / 1000) + phoneCall.date >= wp7Var.getConnectionsManager().getCurrentTime()) {
                                                                        if (v38.c(a.b).a()) {
                                                                            z8 = false;
                                                                        } else if (!a.x && a.w) {
                                                                            z8 = true;
                                                                        } else if (z31.a) {
                                                                            lk4.b("Ignoring incoming call because notifications are disabled in system");
                                                                        }
                                                                        TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                                                                        try {
                                                                        } catch (Throwable th) {
                                                                            lk4.f(th);
                                                                        }
                                                                        if (Build.VERSION.SDK_INT < 31 ? telephonyManager.getCallState() != 0 : te.b(a.b, "android.permission.READ_PHONE_STATE") == 0 && telephonyManager.getCallStateForSubscription() != 0) {
                                                                            z9 = false;
                                                                            lk4.d("updatePhoneCall: svc=" + sharedInstance + " callIShouldHavePutIntoIntent=" + VoIPService.callIShouldHavePutIntoIntent + " callStateIsIdle=" + z9);
                                                                            if (sharedInstance != null && VoIPService.callIShouldHavePutIntoIntent == null && z9) {
                                                                                if (z31.a) {
                                                                                    g09.r(phoneCall.id, new StringBuilder("Starting service for call "));
                                                                                }
                                                                                VoIPService.callIShouldHavePutIntoIntent = phoneCall;
                                                                                lk4.d("set VoIPService.callIShouldHavePutIntoIntent = " + phoneCall);
                                                                                Intent intent = new Intent(a.b, (Class<?>) VoIPService.class);
                                                                                intent.putExtra("is_outgoing", false);
                                                                                intent.putExtra("user_id", phoneCall.participant_id == wp7Var.getUserConfig().e() ? phoneCall.admin_id : phoneCall.participant_id);
                                                                                intent.putExtra("account", wp7Var.currentAccount);
                                                                                intent.putExtra("notifications_disabled", z8);
                                                                                try {
                                                                                    int i51 = Build.VERSION.SDK_INT;
                                                                                    if (i51 >= 33) {
                                                                                        intent.putExtra("accept", true);
                                                                                        VoIPPreNotificationService.show(a.b, intent, phoneCall);
                                                                                    } else if (z8 || i51 < 26) {
                                                                                        a.b.startService(intent);
                                                                                    } else {
                                                                                        a.b.startForegroundService(intent);
                                                                                    }
                                                                                    if (a.x || !a.w) {
                                                                                        wp7Var.f4 = true;
                                                                                    }
                                                                                } catch (Throwable th2) {
                                                                                    lk4.f(th2);
                                                                                }
                                                                            } else if (sharedInstance != null || sharedInstance.getAccount() == wp7Var.currentAccount || sharedInstance.getUser() == null || sharedInstance.getUser().id != wp7Var.getUserConfig().e()) {
                                                                                if (z31.a) {
                                                                                    lk4.b("Auto-declining call " + phoneCall.id + " because there's already active one");
                                                                                }
                                                                                led ledVar = new led();
                                                                                h3c h3cVar = new h3c();
                                                                                ledVar.peer = h3cVar;
                                                                                h3cVar.access_hash = phoneCall.access_hash;
                                                                                h3cVar.id = phoneCall.id;
                                                                                ledVar.reason = new TLRPC.TL_phoneCallDiscardReasonBusy();
                                                                                lk4.d("discardCall " + ledVar.reason);
                                                                                wp7Var.getConnectionsManager().sendRequest(ledVar, new ak7(wp7Var, (byte) 7));
                                                                            }
                                                                        }
                                                                        z9 = true;
                                                                        lk4.d("updatePhoneCall: svc=" + sharedInstance + " callIShouldHavePutIntoIntent=" + VoIPService.callIShouldHavePutIntoIntent + " callStateIsIdle=" + z9);
                                                                        if (sharedInstance != null) {
                                                                        }
                                                                        if (sharedInstance != null) {
                                                                        }
                                                                        if (z31.a) {
                                                                        }
                                                                        led ledVar2 = new led();
                                                                        h3c h3cVar2 = new h3c();
                                                                        ledVar2.peer = h3cVar2;
                                                                        h3cVar2.access_hash = phoneCall.access_hash;
                                                                        h3cVar2.id = phoneCall.id;
                                                                        ledVar2.reason = new TLRPC.TL_phoneCallDiscardReasonBusy();
                                                                        lk4.d("discardCall " + ledVar2.reason);
                                                                        wp7Var.getConnectionsManager().sendRequest(ledVar2, new ak7(wp7Var, (byte) 7));
                                                                    } else if (z31.a) {
                                                                        lk4.b("ignoring too old call");
                                                                    }
                                                                } else if (sharedInstance == null || sharedInstance.getAccount() != wp7Var.currentAccount || phoneCall == null) {
                                                                    if (phoneCall instanceof TL_phone.TL_phoneCallDiscarded) {
                                                                        VoIPPreNotificationService.dismiss(a.b, false);
                                                                    }
                                                                    if (VoIPService.callIShouldHavePutIntoIntent != null) {
                                                                        if (z31.a) {
                                                                            lk4.b("Updated the call while the service is starting");
                                                                        }
                                                                        if (phoneCall.id == VoIPService.callIShouldHavePutIntoIntent.id) {
                                                                            if (phoneCall instanceof TL_phone.TL_phoneCallDiscarded) {
                                                                                phoneCall = null;
                                                                            }
                                                                            VoIPService.callIShouldHavePutIntoIntent = phoneCall;
                                                                            lk4.d("(2) set VoIPService.callIShouldHavePutIntoIntent = " + VoIPService.callIShouldHavePutIntoIntent);
                                                                        }
                                                                    }
                                                                } else {
                                                                    sharedInstance.onCallUpdated(phoneCall);
                                                                }
                                                            } else if (p8cVar instanceof iac) {
                                                                iac iacVar = (iac) p8cVar;
                                                                TLRPC.DialogPeer dialogPeer3 = iacVar.peer;
                                                                if (dialogPeer3 instanceof TLRPC.TL_dialogPeer) {
                                                                    TLRPC.Peer peer8 = ((TLRPC.TL_dialogPeer) dialogPeer3).peer;
                                                                    long j21 = peer8.user_id;
                                                                    if (j21 != 0) {
                                                                        j4 = j21;
                                                                    } else {
                                                                        long j22 = peer8.chat_id;
                                                                        j4 = j22 != 0 ? -j22 : -peer8.channel_id;
                                                                    }
                                                                } else {
                                                                    j4 = 0;
                                                                }
                                                                wp7Var.getMessagesStorage().L1(j4, iacVar.unread);
                                                                TLRPC.Dialog dialog4 = (TLRPC.Dialog) wp7Var.W.f(j4);
                                                                if (dialog4 != null) {
                                                                    boolean z17 = dialog4.unread_mark;
                                                                    boolean z18 = iacVar.unread;
                                                                    if (z17 != z18) {
                                                                        dialog4.unread_mark = z18;
                                                                        if (dialog4.unread_count == 0) {
                                                                            wp7Var.s2(j4, 0L);
                                                                        }
                                                                        i6 |= 256;
                                                                        i7 |= 64;
                                                                    }
                                                                }
                                                            } else if (p8cVar instanceof lbc) {
                                                                lbc lbcVar = (lbc) p8cVar;
                                                                wp7Var.getNotificationCenter().k(q28.h1, Long.valueOf(lbcVar.poll_id), lbcVar.poll, lbcVar.results);
                                                            } else if (p8cVar instanceof gcc) {
                                                                gcc gccVar = (gcc) p8cVar;
                                                                TLRPC.Peer peer9 = gccVar.peer;
                                                                wp7Var.M4(peer9 instanceof TLRPC.TL_peerUser ? peer9.user_id : -(peer9 instanceof TLRPC.TL_peerChat ? peer9.chat_id : peer9.channel_id), gccVar.settings);
                                                            } else if (p8cVar instanceof fcc) {
                                                                wp7Var.getNotificationCenter().k(q28.k1, p8cVar);
                                                            } else if (p8cVar instanceof nbc) {
                                                                nbc nbcVar = (nbc) p8cVar;
                                                                long F1 = hh7.F1(nbcVar.peer);
                                                                long A = tfb.t(wp7Var.currentAccount).A(nbcVar.msg_id, F1);
                                                                if (A != 0) {
                                                                    j3 = F1;
                                                                    hh7.g(wp7Var.currentAccount, nbcVar.reactions, (int) A, tfb.t(wp7Var.currentAccount).y(mfb.a(nbcVar.msg_id, F1), nbcVar.reactions), true);
                                                                } else {
                                                                    j3 = F1;
                                                                }
                                                                wp7Var.getNotificationCenter().k(q28.q1, Long.valueOf(j3), Integer.valueOf(nbcVar.msg_id), nbcVar.reactions);
                                                            } else if (p8cVar instanceof jbc) {
                                                                jbc jbcVar = (jbc) p8cVar;
                                                                wp7Var.getNotificationCenter().k(q28.r1, Long.valueOf(cm3.n(jbcVar.peer)), Integer.valueOf(jbcVar.msg_id), jbcVar.extended_media);
                                                            } else if (p8cVar instanceof dec) {
                                                                fqd.I1(null, null, ((dec) p8cVar).theme, wp7Var.currentAccount, true);
                                                            } else if (p8cVar instanceof eac) {
                                                                wp7Var.p3(true, null);
                                                            } else if (p8cVar instanceof fac) {
                                                                wp7Var.p3(true, null);
                                                            } else if (p8cVar instanceof gac) {
                                                                wp7Var.p3(true, null);
                                                            } else if (p8cVar instanceof hdc) {
                                                                wp7Var.getNotificationCenter().k(q28.E1, new Object[0]);
                                                            } else if (p8cVar instanceof tec) {
                                                                wp7Var.getNotificationCenter().k(q28.B1, Long.valueOf(((tec) p8cVar).query_id));
                                                            } else if (p8cVar instanceof s8c) {
                                                                wp7Var.getMediaDataController().H0();
                                                            } else if (p8cVar instanceof ebc) {
                                                                ebc ebcVar = (ebc) p8cVar;
                                                                vs0.b(wp7Var.currentAccount).a(cm3.n(ebcVar.peer), ebcVar.query_id, ebcVar.result);
                                                            } else if (p8cVar instanceof u8c) {
                                                                u8c u8cVar = (u8c) p8cVar;
                                                                wp7Var.getNotificationCenter().k(q28.U2, Long.valueOf(u8cVar.bot_id), u8cVar.button);
                                                            } else {
                                                                if (p8cVar instanceof v8c) {
                                                                    v8c v8cVar = (v8c) p8cVar;
                                                                    TLRPC.UserFull c22 = wp7Var.c2(v8cVar.bot_id);
                                                                    if (c22 != null) {
                                                                        c22.bot_profile_widget = v8cVar.widget;
                                                                        wp7Var.getMessagesStorage().q2(c22, true);
                                                                        i24 = i19;
                                                                        wp7Var.getNotificationCenter().k(i24, Long.valueOf(v8cVar.bot_id), c22);
                                                                    } else {
                                                                        i24 = i19;
                                                                    }
                                                                } else {
                                                                    i24 = i19;
                                                                    if (p8cVar instanceof w8c) {
                                                                        w8c w8cVar = (w8c) p8cVar;
                                                                        TLRPC.UserFull c23 = wp7Var.c2(w8cVar.bot_id);
                                                                        if (c23 != null && (tL_botProfileWidget = c23.bot_profile_widget) != null) {
                                                                            tL_botProfileWidget.chat_data = w8cVar.chat_data;
                                                                            wp7Var.getMessagesStorage().q2(c23, true);
                                                                        }
                                                                        g6f.t(wp7Var.currentAccount, w8cVar.chat_data, w8cVar.bot_id);
                                                                    } else {
                                                                        if (p8cVar instanceof ucc) {
                                                                            ucc uccVar = (ucc) p8cVar;
                                                                            i25 = i21;
                                                                            wp7Var.getNotificationCenter().k(i25, Long.valueOf(-uccVar.channel_id), Integer.valueOf(uccVar.top_msg_id), Integer.valueOf(uccVar.read_max_id), 0);
                                                                            if (uccVar.broadcast_id != 0) {
                                                                                wp7Var.getMessagesStorage().k2(uccVar.read_max_id, 0, uccVar.broadcast_id, uccVar.broadcast_post);
                                                                                wp7Var.getNotificationCenter().k(q28.A, Long.valueOf(uccVar.broadcast_id), Integer.valueOf(uccVar.broadcast_post), Integer.valueOf(uccVar.read_max_id));
                                                                            }
                                                                        } else {
                                                                            i25 = i21;
                                                                            if (p8cVar instanceof vcc) {
                                                                                vcc vccVar = (vcc) p8cVar;
                                                                                wp7Var.getNotificationCenter().k(i25, Long.valueOf(-vccVar.channel_id), Integer.valueOf(vccVar.top_msg_id), 0, Integer.valueOf(vccVar.read_max_id));
                                                                            } else if (p8cVar instanceof edc) {
                                                                                edc edcVar = (edc) p8cVar;
                                                                                i14 = i25;
                                                                                i26 = i20;
                                                                                wp7Var.getNotificationCenter().k(i26, Long.valueOf(-edcVar.channel_id), Long.valueOf(cm3.n(edcVar.saved_peer_id)), Integer.valueOf(edcVar.read_max_id), 0);
                                                                                wp7Var.getMessagesStorage().k2(edcVar.read_max_id, 0, edcVar.channel_id, cm3.n(edcVar.saved_peer_id));
                                                                            } else {
                                                                                i14 = i25;
                                                                                i26 = i20;
                                                                                if (p8cVar instanceof fdc) {
                                                                                    fdc fdcVar = (fdc) p8cVar;
                                                                                    wp7Var.getNotificationCenter().k(i26, Long.valueOf(-fdcVar.channel_id), Long.valueOf(cm3.n(fdcVar.saved_peer_id)), 0, Integer.valueOf(fdcVar.read_max_id));
                                                                                } else if (p8cVar instanceof ecc) {
                                                                                    ecc eccVar = (ecc) p8cVar;
                                                                                    long F12 = hh7.F1(eccVar.peer);
                                                                                    if (F12 > 0) {
                                                                                        TLRPC.UserFull c24 = wp7Var.c2(F12);
                                                                                        if (c24 != null) {
                                                                                            int i52 = eccVar.ttl_period;
                                                                                            c24.ttl_period = i52;
                                                                                            int i53 = c24.flags;
                                                                                            if (i52 == 0) {
                                                                                                c24.flags = i53 & (-16385);
                                                                                            } else {
                                                                                                c24.flags = i53 | TLObject.FLAG_14;
                                                                                            }
                                                                                        }
                                                                                        j2 = F12;
                                                                                        userFull = c24;
                                                                                        P0 = null;
                                                                                    } else {
                                                                                        P0 = wp7Var.P0(-F12);
                                                                                        if (P0 != null) {
                                                                                            int i54 = eccVar.ttl_period;
                                                                                            P0.ttl_period = i54;
                                                                                            boolean z19 = P0 instanceof TLRPC.TL_channelFull;
                                                                                            j2 = F12;
                                                                                            int i55 = P0.flags;
                                                                                            if (z19) {
                                                                                                if (i54 == 0) {
                                                                                                    P0.flags = i55 & (-16777217);
                                                                                                } else {
                                                                                                    P0.flags = i55 | 16777216;
                                                                                                }
                                                                                            } else if (i54 == 0) {
                                                                                                P0.flags = i55 & (-16385);
                                                                                            } else {
                                                                                                P0.flags = i55 | TLObject.FLAG_14;
                                                                                            }
                                                                                        } else {
                                                                                            j2 = F12;
                                                                                        }
                                                                                        userFull = null;
                                                                                    }
                                                                                    if (P0 != null) {
                                                                                        q28 notificationCenter2 = wp7Var.getNotificationCenter();
                                                                                        int i56 = q28.V;
                                                                                        Boolean bool4 = Boolean.FALSE;
                                                                                        notificationCenter2.k(i56, P0, 0, bool4, bool4);
                                                                                        wp7Var.getMessagesStorage().T1(P0, false);
                                                                                    } else if (userFull != null) {
                                                                                        wp7Var.getNotificationCenter().k(i24, Long.valueOf(j2), userFull);
                                                                                        wp7Var.getMessagesStorage().q2(userFull, false);
                                                                                    }
                                                                                    ms7 messagesStorage3 = wp7Var.getMessagesStorage();
                                                                                    messagesStorage3.a.b(new nq7(messagesStorage3, eccVar.ttl_period, j2, (byte) 1));
                                                                                    TLRPC.Dialog dialog5 = (TLRPC.Dialog) wp7Var.W.f(j2);
                                                                                    if (dialog5 != null) {
                                                                                        dialog5.ttl_period = eccVar.ttl_period;
                                                                                        wp7Var.getNotificationCenter().k(2, 0);
                                                                                    }
                                                                                } else if (p8cVar instanceof icc) {
                                                                                    wp7Var.getMemberRequestsController().b((icc) p8cVar);
                                                                                } else if (p8cVar instanceof ndc) {
                                                                                    wp7Var.getMediaDataController().D0.g(true);
                                                                                } else if (p8cVar instanceof eec) {
                                                                                    eec eecVar = (eec) p8cVar;
                                                                                    if (z31.a) {
                                                                                        StringBuilder sb = new StringBuilder("Transcription update received, pending=");
                                                                                        sb.append(eecVar.pending);
                                                                                        sb.append(" id=");
                                                                                        sb.append(eecVar.transcription_id);
                                                                                        sb.append(" text=");
                                                                                        dd9.r(eecVar.text, sb);
                                                                                    }
                                                                                    if ((!eecVar.pending || !TextUtils.isEmpty(eecVar.text)) && (eecVar.pending || !j5e.h(null, eecVar.transcription_id, eecVar.text))) {
                                                                                        wp7Var.getMessagesStorage().h2(eecVar.msg_id, cm3.n(eecVar.peer), eecVar.transcription_id, eecVar.text, !eecVar.pending);
                                                                                        wp7Var.getNotificationCenter().k(q28.C1, null, Long.valueOf(eecVar.transcription_id), eecVar.text, null, Boolean.valueOf(!eecVar.pending));
                                                                                    }
                                                                                } else if (p8cVar instanceof pdc) {
                                                                                    pdc pdcVar = (pdc) p8cVar;
                                                                                    wp7Var.S1().t0(cm3.n(pdcVar.peer), pdcVar.story_id, pdcVar.reaction);
                                                                                } else if (p8cVar instanceof j9c) {
                                                                                    j9c j9cVar = (j9c) p8cVar;
                                                                                    TLRPC.ChatFull P03 = wp7Var.P0(j9cVar.channel_id);
                                                                                    if (P03 != null) {
                                                                                        boolean z20 = P03.view_forum_as_messages;
                                                                                        boolean z21 = j9cVar.enabled;
                                                                                        if (z20 != z21) {
                                                                                            P03.view_forum_as_messages = z21;
                                                                                            int i57 = P03.flags2;
                                                                                            if (z21) {
                                                                                                P03.flags2 = i57 | 64;
                                                                                            } else {
                                                                                                P03.flags2 = i57 & (-65);
                                                                                            }
                                                                                            wp7Var.getMessagesStorage().T1(P03, false);
                                                                                        }
                                                                                    } else {
                                                                                        wp7Var.getMessagesController().j3(0, j9cVar.channel_id, true);
                                                                                    }
                                                                                    TLRPC.Dialog U0 = wp7Var.U0(-j9cVar.channel_id);
                                                                                    if (U0 != null) {
                                                                                        boolean z22 = U0.view_forum_as_messages;
                                                                                        boolean z23 = j9cVar.enabled;
                                                                                        if (z22 != z23) {
                                                                                            U0.view_forum_as_messages = z23;
                                                                                            ms7 messagesStorage4 = wp7Var.getMessagesStorage();
                                                                                            messagesStorage4.a.b(new ir7(messagesStorage4, -j9cVar.channel_id, j9cVar.enabled, (byte) 1));
                                                                                        }
                                                                                    } else {
                                                                                        ms7 messagesStorage5 = wp7Var.getMessagesStorage();
                                                                                        messagesStorage5.a.b(new ir7(messagesStorage5, -j9cVar.channel_id, j9cVar.enabled, (byte) 1));
                                                                                    }
                                                                                } else if ((p8cVar instanceof qcc) || (p8cVar instanceof kdc)) {
                                                                                    wp7Var.J1().h(p8cVar);
                                                                                } else if (!qh9.f(wp7Var.currentAccount).j(p8cVar, null, 0)) {
                                                                                    if (p8cVar instanceof ccc) {
                                                                                        SharedPreferences.Editor edit = wp7Var.d4.edit();
                                                                                        long currentTimeMillis = System.currentTimeMillis();
                                                                                        wp7Var.T3 = currentTimeMillis;
                                                                                        SharedPreferences.Editor putLong = edit.putLong("paidReactionsAnonymousTime", currentTimeMillis);
                                                                                        long dialogId = ((ccc) p8cVar).privacy.getDialogId();
                                                                                        wp7Var.U3 = Long.valueOf(dialogId);
                                                                                        putLong.putLong("paidReactionsDialogId", dialogId).apply();
                                                                                        wp7Var.l5 = false;
                                                                                    } else if (p8cVar instanceof adc) {
                                                                                        wp7Var.getNotificationCenter().k(q28.S, p8cVar);
                                                                                    } else if (p8cVar instanceof vac) {
                                                                                        b18.a(wp7Var.currentAccount, ((vac) p8cVar).settings);
                                                                                    } else if (p8cVar instanceof yac) {
                                                                                        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                                                                        if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                                                                                            conferenceCall.applyUpdate(null, (yac) p8cVar, true, null);
                                                                                        }
                                                                                    } else if (p8cVar instanceof q9c) {
                                                                                        q9c q9cVar = (q9c) p8cVar;
                                                                                        wp7Var.K5(q9cVar.chat_id, q9cVar.user_id, q9cVar.rank);
                                                                                    } else if (p8cVar instanceof q8c) {
                                                                                        wp7Var.E0().a(((q8c) p8cVar).settings);
                                                                                    } else if (p8cVar instanceof r8c) {
                                                                                        vd vdVar = wp7Var.p4;
                                                                                        if (vdVar != null) {
                                                                                            vdVar.a();
                                                                                        }
                                                                                    } else if (p8cVar instanceof rec) {
                                                                                        wp7Var.s((rec) p8cVar);
                                                                                    } else if (p8cVar instanceof qec) {
                                                                                        wp7Var.r((qec) p8cVar);
                                                                                    } else {
                                                                                        a aVar = a.a;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        i14 = i25;
                                                                        i26 = i20;
                                                                    }
                                                                }
                                                                i26 = i20;
                                                                i14 = i21;
                                                            }
                                                        }
                                                        i34 = i24;
                                                        i30 = i26;
                                                        arrayList14 = arrayList11;
                                                        i32 = i23;
                                                        i31 = i14;
                                                        size = i16;
                                                        i33 = i18;
                                                        arrayList15 = arrayList10;
                                                        c3 = 0;
                                                        arrayList13 = arrayList;
                                                        i35 = i17 + 1;
                                                    }
                                                }
                                            }
                                            i26 = i20;
                                            i14 = i21;
                                            i24 = i19;
                                            i34 = i24;
                                            i30 = i26;
                                            arrayList14 = arrayList11;
                                            i32 = i23;
                                            i31 = i14;
                                            size = i16;
                                            i33 = i18;
                                            arrayList15 = arrayList10;
                                            c3 = 0;
                                            arrayList13 = arrayList;
                                            i35 = i17 + 1;
                                        }
                                    }
                                }
                                i26 = i20;
                                i14 = i21;
                                i23 = i22;
                                i24 = i19;
                                arrayList11 = arrayList9;
                                i34 = i24;
                                i30 = i26;
                                arrayList14 = arrayList11;
                                i32 = i23;
                                i31 = i14;
                                size = i16;
                                i33 = i18;
                                arrayList15 = arrayList10;
                                c3 = 0;
                                arrayList13 = arrayList;
                                i35 = i17 + 1;
                            }
                        }
                        arrayList11 = arrayList14;
                        arrayList10 = arrayList15;
                        i17 = i35;
                        i18 = i33;
                        i24 = i34;
                        i26 = i36;
                        i23 = i15;
                        i34 = i24;
                        i30 = i26;
                        arrayList14 = arrayList11;
                        i32 = i23;
                        i31 = i14;
                        size = i16;
                        i33 = i18;
                        arrayList15 = arrayList10;
                        c3 = 0;
                        arrayList13 = arrayList;
                        i35 = i17 + 1;
                    }
                }
                i16 = size;
                arrayList11 = arrayList14;
                arrayList10 = arrayList15;
                i17 = i35;
                i18 = i33;
                i24 = i34;
                i26 = i36;
                i23 = i15;
                i34 = i24;
                i30 = i26;
                arrayList14 = arrayList11;
                i32 = i23;
                i31 = i14;
                size = i16;
                i33 = i18;
                arrayList15 = arrayList10;
                c3 = 0;
                arrayList13 = arrayList;
                i35 = i17 + 1;
            }
            ArrayList arrayList22 = arrayList14;
            ArrayList arrayList23 = arrayList15;
            i3 = i33;
            i4 = i34;
            i5 = 9;
            if (editor2 != null) {
                editor2.commit();
                z7 = false;
                wp7Var.getNotificationCenter().k(q28.h0, new Object[0]);
            } else {
                z7 = false;
            }
            wp7Var.getMessagesStorage().r2(arrayList23, true);
            wp7Var.getMessagesStorage().r2(arrayList22, z7);
        } else {
            i3 = i33;
            i4 = i34;
            i5 = 9;
            i6 = i;
            i7 = 0;
            z2 = false;
        }
        if (arrayList3 != null) {
            int size5 = arrayList3.size();
            int i58 = 0;
            while (i58 < size5) {
                Object obj = arrayList3.get(i58);
                i58++;
                TLRPC.Message message2 = (TLRPC.Message) obj;
                long F13 = hh7.F1(message2.peer_id);
                long F14 = hh7.F1(message2.from_id);
                TLRPC.UserFull c25 = wp7Var.c2(F13);
                if (c25 != null) {
                    TLRPC.MessageAction messageAction = message2.action;
                    if (messageAction instanceof TLRPC.TL_messageActionNoForwardsToggle) {
                        if (((TLRPC.TL_messageActionNoForwardsToggle) messageAction).new_value) {
                            c2 = 1;
                            if (F14 == F13) {
                                c25.noforwards_peer_enabled = true;
                            } else {
                                c25.noforwards_my_enabled = true;
                            }
                        } else {
                            c25.noforwards_peer_enabled = false;
                            c25.noforwards_my_enabled = false;
                            c2 = 1;
                        }
                        q28 notificationCenter3 = wp7Var.getNotificationCenter();
                        Object[] objArr2 = new Object[2];
                        objArr2[0] = Long.valueOf(F13);
                        objArr2[c2] = c25;
                        notificationCenter3.k(i4, objArr2);
                        wp7Var.getMessagesStorage().q2(c25, false);
                    }
                }
            }
        }
        if (arrayList4 != null) {
            int size6 = arrayList4.size();
            for (int i59 = 0; i59 < size6; i59++) {
                wp7Var.getMediaDataController().w0(((Long) arrayList4.get(i59)).longValue());
            }
        }
        if (dv6Var != null) {
            int m = dv6Var.m();
            for (int i60 = 0; i60 < m; i60++) {
                vg2 vg2Var3 = (vg2) wp7Var.j1.f(dv6Var.j(i60));
                if (vg2Var3 != null) {
                    wp7Var.getAccountInstance();
                    vg2Var3.r(i2, (ArrayList) dv6Var.n(i60));
                }
            }
        }
        if (longSparseIntArray != null) {
            int size7 = longSparseIntArray.size();
            for (int i61 = 0; i61 < size7; i61++) {
                ooa A2 = wp7Var.getSendMessagesHelper().A(longSparseIntArray.keyAt(i61));
                if (A2 != null) {
                    A2.b(longSparseIntArray.valueAt(i61));
                }
            }
        }
        if (dv6Var2 != null) {
            int i62 = 1;
            wp7Var.getNotificationCenter().k(q28.y0, dv6Var2);
            int i63 = 0;
            while (i63 < 3) {
                if (i63 == i62) {
                    dv6Var12 = wp7Var.E1;
                    i12 = 1;
                } else if (i63 == 2) {
                    dv6Var12 = wp7Var.G1;
                    i12 = 3;
                } else {
                    dv6Var12 = wp7Var.C1;
                    i12 = 0;
                }
                int m2 = dv6Var2.m();
                int i64 = 0;
                while (i64 < m2) {
                    long j23 = dv6Var2.j(i64);
                    ArrayList arrayList24 = (ArrayList) dv6Var12.f(j23);
                    dv6Var12.l(j23);
                    if (arrayList24 != null) {
                        TLRPC.WebPage webPage = (TLRPC.WebPage) dv6Var2.n(i64);
                        ArrayList arrayList25 = new ArrayList();
                        if ((webPage instanceof TLRPC.TL_webPage) || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            int size8 = arrayList24.size();
                            j = 0;
                            for (int i65 = 0; i65 < size8; i65++) {
                                ((hh7) arrayList24.get(i65)).k.media.webpage = webPage;
                                if (i65 == 0) {
                                    j = ((hh7) arrayList24.get(i65)).D0();
                                    lz5.S(((hh7) arrayList24.get(i65)).k);
                                }
                                arrayList25.add(((hh7) arrayList24.get(i65)).k);
                            }
                        } else {
                            dv6Var12.k(webPage.id, arrayList24);
                            j = 0;
                        }
                        if (!arrayList25.isEmpty()) {
                            wp7Var.getMessagesStorage().n1(wp7Var.getDownloadController().l(), i12, 0L, arrayList25, true);
                            i13 = i3;
                            wp7Var.getNotificationCenter().k(i13, Long.valueOf(j), arrayList24);
                            i64++;
                            i3 = i13;
                        }
                    }
                    i13 = i3;
                    i64++;
                    i3 = i13;
                }
                i63++;
                i62 = 1;
            }
        }
        int i66 = i3;
        if (i7 != 0) {
            int i67 = 0;
            while (true) {
                cp7[] cp7VarArr = wp7Var.Q;
                if (i67 >= cp7VarArr.length) {
                    z3 = z2;
                    break;
                }
                cp7 cp7Var = cp7VarArr[i67];
                if (cp7Var != null && (cp7Var.g & i7) != 0) {
                    z3 = true;
                    break;
                }
                i67++;
            }
            if (!z3 && (i7 & 64) != 0 && wp7Var.m0()) {
                z3 = true;
            }
        } else {
            z3 = z2;
        }
        if (dv6Var3 != null) {
            int m3 = dv6Var3.m();
            boolean z24 = false;
            for (int i68 = 0; i68 < m3; i68++) {
                if (wp7Var.G5(0, dv6Var3.j(i68), (ArrayList) dv6Var3.n(i68))) {
                    z24 = true;
                }
            }
            if (wp7Var.p(arrayList5) || (!z24 && z3)) {
                wp7Var.o5(null);
            }
        } else {
            boolean p = wp7Var.p(arrayList5);
            if (!z3 && !p) {
                dv6Var10 = dv6Var4;
                z4 = false;
                if (dv6Var10 != null) {
                    int m4 = dv6Var10.m();
                    for (int i69 = 0; i69 < m4; i69++) {
                        wp7Var.G5(1, dv6Var10.j(i69), (ArrayList) dv6Var10.n(i69));
                    }
                }
                dv6Var11 = dv6Var5;
                if (dv6Var11 != null) {
                    int m5 = dv6Var11.m();
                    boolean z25 = z4;
                    int i70 = 0;
                    while (i70 < m5) {
                        long j24 = dv6Var11.j(i70);
                        ArrayList arrayList26 = (ArrayList) dv6Var11.n(i70);
                        int size9 = arrayList26.size();
                        SparseBooleanArray sparseBooleanArray = null;
                        int i71 = 0;
                        while (i71 < size9) {
                            hh7 hh7Var3 = (hh7) arrayList26.get(i71);
                            if (j24 > 0) {
                                if (sparseBooleanArray == null) {
                                    sparseBooleanArray = new SparseBooleanArray();
                                }
                                int i111 = hh7Var3.i1();
                                TLRPC.Message message3 = hh7Var3.k;
                                if (message3 == null) {
                                    i11 = m5;
                                } else {
                                    TLRPC.TL_messageReactions tL_messageReactions = message3.reactions;
                                    i11 = m5;
                                    if (tL_messageReactions != null) {
                                        for (int i72 = 0; i72 < tL_messageReactions.recent_reactions.size(); i72++) {
                                            if (tL_messageReactions.recent_reactions.get(i72).unread) {
                                                z6 = true;
                                                break;
                                            }
                                        }
                                    }
                                }
                                z6 = false;
                                sparseBooleanArray.put(i111, z6);
                                TLRPC.Message message4 = hh7Var3.k;
                                if ((message4 instanceof TLRPC.TL_messageService) && (message4.action instanceof TLRPC.TL_messageActionConferenceCall) && VoIPService.getSharedInstance() != null) {
                                    VoIPService.getSharedInstance().processMessageUpdate(hh7Var3);
                                }
                            } else {
                                i11 = m5;
                            }
                            i71++;
                            m5 = i11;
                        }
                        int i73 = m5;
                        if (j24 > 0) {
                            N(j24, 0L, sparseBooleanArray, true);
                            wp7Var = this;
                        } else {
                            wp7Var = this;
                        }
                        ArrayList arrayList27 = (ArrayList) wp7Var.X.f(j24);
                        if (arrayList27 != null) {
                            boolean z26 = z25;
                            for (int i74 = 0; i74 < arrayList27.size(); i74++) {
                                hh7 hh7Var4 = (hh7) arrayList27.get(i74);
                                int size10 = arrayList26.size();
                                for (int i75 = 0; i75 < size10; i75++) {
                                    hh7 hh7Var5 = (hh7) arrayList26.get(i75);
                                    if (hh7Var4.i1() == hh7Var5.i1()) {
                                        arrayList27.set(i74, hh7Var5);
                                        TLRPC.Peer peer10 = hh7Var5.k.peer_id;
                                        if (peer10 != null && peer10.channel_id == 0) {
                                            wp7Var.a0.put(hh7Var5.i1(), hh7Var5);
                                        }
                                    } else if (hh7Var4.D0() == hh7Var5.D0() && (hh7Var4.k.action instanceof TLRPC.TL_messageActionPinMessage) && (hh7Var = hh7Var4.C) != null && hh7Var.i1() == hh7Var5.i1()) {
                                        hh7Var4.C = hh7Var5;
                                        hh7Var4.r0(null, null);
                                    }
                                    z26 = true;
                                    break;
                                }
                            }
                            z25 = z26;
                        }
                        wp7Var.getMediaDataController().a1(arrayList26, j24, 0, 0L, null, 0, null);
                        wp7Var.getNotificationCenter().k(i66, Long.valueOf(j24), arrayList26, Boolean.FALSE);
                        i70++;
                        m5 = i73;
                        dv6Var11 = dv6Var5;
                    }
                    z4 = z25;
                }
                if (ib4Var != null) {
                    int m6 = ib4Var.a.c.m();
                    for (int i76 = 0; i76 < m6; i76++) {
                        wp7Var.getNotificationCenter().k(1, Long.valueOf(ib4Var.a.c.j(i76)), ib4Var.a.c.n(i76), Boolean.FALSE, Integer.valueOf(i5));
                    }
                    int m7 = ib4Var.b.c.m();
                    for (int i77 = 0; i77 < m7; i77++) {
                        wp7Var.getNotificationCenter().k(i66, Long.valueOf(ib4Var.b.c.j(i77)), ib4Var.b.c.n(i77), Boolean.FALSE);
                    }
                }
                if (dv6Var6 != null) {
                    int m8 = dv6Var6.m();
                    for (int i78 = 0; i78 < m8; i78++) {
                        long j25 = dv6Var6.j(i78);
                        ArrayList arrayList28 = (ArrayList) dv6Var6.n(i78);
                        if (arrayList28 != null) {
                            ArrayList arrayList29 = new ArrayList(arrayList28.size());
                            int size11 = arrayList28.size();
                            int i79 = 0;
                            while (i79 < size11) {
                                Object obj2 = arrayList28.get(i79);
                                i79++;
                                arrayList29.add(Integer.valueOf((((Integer) obj2).intValue() & (-1879048193)) | 1610612736));
                            }
                            wp7Var.getNotificationCenter().k(q28.v, arrayList29, Long.valueOf(-j25), Boolean.FALSE);
                        }
                    }
                }
                if (z4) {
                    i8 = 0;
                } else {
                    i8 = 0;
                    wp7Var.getNotificationCenter().k(q28.r, new Object[0]);
                }
                if (z) {
                    i6 |= 64;
                }
                if (arrayList6 != null) {
                    i6 |= q28.M1;
                }
                if (arrayList7 != null) {
                    int size12 = arrayList7.size();
                    for (int i80 = i8; i80 < size12; i80++) {
                        wp7Var.getMessagesStorage().U1((TLRPC.ChatParticipants) arrayList7.get(i80));
                    }
                }
                if (dv6Var7 != null && dv6Var8 == null && dv6Var9 == null) {
                    i9 = 1;
                    i10 = 2;
                    c = 0;
                } else {
                    c = 0;
                    i9 = 1;
                    i10 = 2;
                    wp7Var.getNotificationCenter().k(q28.Q0, dv6Var7, dv6Var8, dv6Var9, Boolean.TRUE);
                }
                if (i6 != 0) {
                    q28 notificationCenter4 = wp7Var.getNotificationCenter();
                    Object[] objArr3 = new Object[i9];
                    objArr3[c] = Integer.valueOf(i6);
                    notificationCenter4.k(i10, objArr3);
                }
                if (arrayList8 == null) {
                    lz5.z().M(arrayList8);
                    return;
                }
                return;
            }
            wp7Var.o5(null);
        }
        dv6Var10 = dv6Var4;
        z4 = true;
        if (dv6Var10 != null) {
        }
        dv6Var11 = dv6Var5;
        if (dv6Var11 != null) {
        }
        if (ib4Var != null) {
        }
        if (dv6Var6 != null) {
        }
        if (z4) {
        }
        if (z) {
        }
        if (arrayList6 != null) {
        }
        if (arrayList7 != null) {
        }
        if (dv6Var7 != null) {
        }
        c = 0;
        i9 = 1;
        i10 = 2;
        wp7Var.getNotificationCenter().k(q28.Q0, dv6Var7, dv6Var8, dv6Var9, Boolean.TRUE);
        if (i6 != 0) {
        }
        if (arrayList8 == null) {
        }
    }

    public final void c4(int i, int i2, long j) {
        if (z31.a) {
            g09.r(j, rw2.p("processNewChannelDifferenceParams pts = ", i, " pts_count = ", i2, " channeldId = "));
        }
        LongSparseIntArray longSparseIntArray = this.U0;
        int i3 = longSparseIntArray.get(j);
        if (i3 == 0) {
            i3 = getMessagesStorage().P(j);
            if (i3 == 0) {
                i3 = 1;
            }
            longSparseIntArray.put(j, i3);
        }
        if (i3 + i2 == i) {
            if (z31.a) {
                lk4.b("APPLY CHANNEL PTS");
            }
            longSparseIntArray.put(j, i);
            ms7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new nq7(messagesStorage, i, j, (byte) 5));
            return;
        }
        if (i3 != i) {
            LongSparseLongArray longSparseLongArray = this.T0;
            long j2 = longSparseLongArray.get(j);
            if (!((Boolean) this.V0.g(j, Boolean.FALSE)).booleanValue() && j2 != 0 && Math.abs(System.currentTimeMillis() - j2) > 1500) {
                K0(j);
                return;
            }
            if (z31.a) {
                lk4.b("ADD CHANNEL UPDATE TO QUEUE pts = " + i + " pts_count = " + i2);
            }
            if (j2 == 0) {
                longSparseLongArray.put(j, System.currentTimeMillis());
            }
            up7 up7Var = new up7();
            up7Var.pts = i;
            up7Var.pts_count = i2;
            up7Var.chat_id = j;
            dv6 dv6Var = this.S0;
            ArrayList arrayList = (ArrayList) dv6Var.f(j);
            if (arrayList == null) {
                arrayList = cz6.r(dv6Var, j);
            }
            arrayList.add(up7Var);
        }
    }

    public final void c5(int i, long j) {
        TLRPC.UserFull userFull;
        dad dadVar = new dad();
        dadVar.peer = n1(j);
        dadVar.period = i;
        getConnectionsManager().sendRequest(dadVar, new ak7(this, (byte) 4));
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().W.f(j);
        if (dialog != null) {
            dialog.ttl_period = i;
        }
        ms7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new nq7(messagesStorage, i, j, (byte) 1));
        TLRPC.ChatFull chatFull = null;
        if (j > 0) {
            userFull = c2(j);
            if (userFull != null) {
                userFull.ttl_period = i;
                userFull.flags |= TLObject.FLAG_14;
            }
        } else {
            TLRPC.ChatFull P0 = P0(-j);
            if (P0 != null) {
                P0.ttl_period = i;
                boolean z = P0 instanceof TLRPC.TL_channelFull;
                int i2 = P0.flags;
                if (z) {
                    P0.flags = i2 | 16777216;
                } else {
                    P0.flags = i2 | TLObject.FLAG_14;
                }
            }
            chatFull = P0;
            userFull = null;
        }
        if (chatFull != null) {
            q28 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(q28.V, chatFull, 0, bool, bool);
        } else if (userFull != null) {
            getNotificationCenter().k(q28.G0, Long.valueOf(j), userFull);
        }
    }

    public final void d(int i, TLRPC.Dialog dialog) {
        if (H2(dialog.id)) {
            return;
        }
        int i2 = dialog instanceof TLRPC.TL_dialogFolder ? 0 : dialog.folder_id;
        SparseArray sparseArray = this.w;
        ArrayList arrayList = (ArrayList) sparseArray.get(i2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            sparseArray.put(i2, arrayList);
        }
        if (i == -1) {
            arrayList.add(dialog);
            return;
        }
        if (i != -2) {
            arrayList.add(i, dialog);
        } else if (arrayList.isEmpty() || !(arrayList.get(0) instanceof TLRPC.TL_dialogFolder)) {
            arrayList.add(0, dialog);
        } else {
            arrayList.add(1, dialog);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0(final long j, TLRPC.InputPeer inputPeer, boolean z, final bi1 bi1Var) {
        t2d t2dVar;
        TLRPC.Chat O0 = O0(Long.valueOf(j));
        final boolean z2 = (inputPeer instanceof TLRPC.TL_inputPeerUser) && nee.D(getMessagesController().b2(Long.valueOf(inputPeer.user_id)));
        final boolean T = xg2.T(O0);
        if (!T) {
            t2d t2dVar2 = new t2d();
            t2dVar2.chat_id = j;
            t2dVar2.user_id = t1(inputPeer);
            t2dVar2.revoke_history = true;
            t2dVar = t2dVar2;
        } else if (z2) {
            boolean z3 = O0.creator;
            sxc sxcVar = new sxc();
            sxcVar.channel = k1(O0);
            t2dVar = sxcVar;
        } else {
            zwc zwcVar = new zwc();
            zwcVar.channel = k1(O0);
            zwcVar.participant = inputPeer;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
            zwcVar.banned_rights = tL_chatBannedRights;
            tL_chatBannedRights.view_messages = true;
            tL_chatBannedRights.send_media = true;
            tL_chatBannedRights.send_messages = true;
            tL_chatBannedRights.send_stickers = true;
            tL_chatBannedRights.send_gifs = true;
            tL_chatBannedRights.send_games = true;
            tL_chatBannedRights.send_inline = true;
            tL_chatBannedRights.embed_links = true;
            tL_chatBannedRights.pin_messages = true;
            tL_chatBannedRights.send_polls = true;
            tL_chatBannedRights.invite_users = true;
            tL_chatBannedRights.change_info = true;
            tL_chatBannedRights.edit_rank = true;
            tL_chatBannedRights.send_reactions = true;
            t2dVar = zwcVar;
        }
        if (z2) {
            V(0, -j, z);
        }
        getConnectionsManager().sendRequest(t2dVar, new RequestDelegate() { // from class: ko7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                if (tL_error == null) {
                    wp7 wp7Var = wp7.this;
                    wp7Var.f4((TLRPC.Updates) tLObject, false);
                    if (T && !z2) {
                        an.i3(new mk7(wp7Var, j, (byte) 22), 1000L);
                    }
                    bi1 bi1Var2 = bi1Var;
                    if (bi1Var2 != null) {
                        an.h3(bi1Var2);
                    }
                }
            }
        }, 64);
    }

    public final TLRPC.EncryptedChat d1(int i, boolean z) {
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c.get(Integer.valueOf(i));
        if (encryptedChat != null) {
            if (!z) {
                return encryptedChat;
            }
            if (!(encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) && !(encryptedChat instanceof TLRPC.TL_encryptedChatRequested)) {
                return encryptedChat;
            }
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ArrayList arrayList = new ArrayList();
        ms7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.a.b(new dn7((Object) messagesStorage, i, (Object) arrayList, (Object) countDownLatch, (byte) 26));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            lk4.g(e, true);
        }
        if (arrayList.size() != 2) {
            return encryptedChat;
        }
        TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList.get(0);
        TLRPC.User user = (TLRPC.User) arrayList.get(1);
        m4(encryptedChat2, false);
        p4(user, true, false);
        return encryptedChat2;
    }

    public final int d3(final long j, final long j2, final boolean z, boolean z2, final xfe xfeVar) {
        lzc lzcVar = new lzc();
        lzcVar.community = j1(j2);
        lzcVar.peer = n1(j);
        lzcVar.deleted = z;
        lzcVar.visible = !z2;
        lzcVar.hidden = z2;
        return getConnectionsManager().sendRequestTyped(lzcVar, new oc((byte) 0), new xfe() { // from class: fo7
            @Override // xfe
            public final void a(Object obj, Object obj2) {
                TLRPC.Chat O0;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                wp7 wp7Var = wp7.this;
                long j3 = j;
                xfe xfeVar2 = xfeVar;
                if (tL_error != null && TextUtils.equals("CHANNEL_ALREADY_LINKED", tL_error.text) && (O0 = wp7Var.O0(Long.valueOf(-j3))) != null) {
                    wp7Var.d3(j3, O0.linked_community_id, true, false, xfeVar2);
                    return;
                }
                boolean z3 = bool instanceof TLRPC.TL_boolTrue;
                long j4 = j2;
                if (z3) {
                    boolean z4 = z;
                    if (j3 > 0) {
                        TLRPC.User b2 = wp7Var.b2(Long.valueOf(j3));
                        if (b2 != null) {
                            b2.linked_community_id = z4 ? 0L : j4;
                            b2.flags2 = wzf.b(b2.flags2, TLObject.FLAG_21, !z4);
                        }
                    } else {
                        TLRPC.Chat O02 = wp7Var.O0(Long.valueOf(-j3));
                        if (O02 != null) {
                            O02.linked_community_id = z4 ? 0L : j4;
                            O02.flags2 = wzf.b(O02.flags2, TLObject.FLAG_20, !z4);
                        }
                    }
                }
                wp7Var.j3(0, j4, true);
                xfeVar2.a(bool, tL_error);
            }
        });
    }

    public final void d4(int i, int i2, int i3) {
        if (z31.a) {
            w50.q(i3, rw2.p("processNewDifferenceParams seq = -1 pts = ", i, " date = ", i2, " pts_count = "));
        }
        if (i != -1) {
            ms7 messagesStorage = getMessagesStorage();
            messagesStorage.J();
            if (messagesStorage.r + i3 == i) {
                if (z31.a) {
                    lk4.b("APPLY PTS");
                }
                getMessagesStorage().O1(i);
                ms7 messagesStorage2 = getMessagesStorage();
                ms7 messagesStorage3 = getMessagesStorage();
                messagesStorage3.J();
                int i4 = messagesStorage3.w;
                ms7 messagesStorage4 = getMessagesStorage();
                messagesStorage4.J();
                int i5 = messagesStorage4.r;
                ms7 messagesStorage5 = getMessagesStorage();
                messagesStorage5.J();
                int i6 = messagesStorage5.n;
                ms7 messagesStorage6 = getMessagesStorage();
                messagesStorage6.J();
                messagesStorage2.F1(i4, i5, i6, messagesStorage6.s);
                return;
            }
            ms7 messagesStorage7 = getMessagesStorage();
            messagesStorage7.J();
            if (messagesStorage7.r != i) {
                if (!this.d2 && this.e1 != 0 && Math.abs(System.currentTimeMillis() - this.e1) > 1500) {
                    Z0();
                    return;
                }
                if (z31.a) {
                    lk4.b("ADD UPDATE TO QUEUE pts = " + i + " pts_count = " + i3);
                }
                if (this.e1 == 0) {
                    this.e1 = System.currentTimeMillis();
                }
                up7 up7Var = new up7();
                up7Var.pts = i;
                up7Var.pts_count = i3;
                this.b1.add(up7Var);
            }
        }
    }

    public final void d5(cp7 cp7Var, boolean z) {
        if (cp7Var != null) {
            Integer valueOf = Integer.valueOf(cp7Var.a);
            HashSet hashSet = this.u4;
            if (z != hashSet.contains(valueOf)) {
                int i = cp7Var.a;
                if (z) {
                    hashSet.add(Integer.valueOf(i));
                } else {
                    hashSet.remove(Integer.valueOf(i));
                }
                R4();
                o5(null);
                getNotificationCenter().k(q28.Q2, Integer.valueOf(cp7Var.a));
            }
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hh7 hh7Var;
        eqd eqdVar;
        TLRPC.InputFile inputFile;
        dqd dqdVar;
        TLRPC.InputFile inputFile2;
        TLRPC.TL_theme tL_theme;
        TLRPC.TL_inputThemeSettings tL_inputThemeSettings;
        wp7 wp7Var = this;
        int i3 = q28.W1;
        byte b = 2;
        HashMap hashMap = wp7Var.N2;
        i0c i0cVar = null;
        if (i == i3) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile3 = (TLRPC.InputFile) objArr[1];
            String str2 = wp7Var.L2;
            if (str2 == null || !str2.equals(str)) {
                String str3 = wp7Var.O2;
                if (str3 == null || !str3.equals(str)) {
                    Object obj = hashMap.get(str);
                    if (obj instanceof eqd) {
                        eqdVar = (eqd) obj;
                        if (str.equals(eqdVar.L)) {
                            eqdVar.N = inputFile3;
                            eqdVar.L = null;
                        } else if (str.equals(eqdVar.M)) {
                            eqdVar.O = inputFile3;
                            eqdVar.M = null;
                        }
                        inputFile = eqdVar.N;
                        inputFile2 = eqdVar.O;
                        dqdVar = null;
                    } else if (obj instanceof dqd) {
                        dqd dqdVar2 = (dqd) obj;
                        if (str.equals(dqdVar2.u)) {
                            dqdVar2.w = inputFile3;
                            dqdVar2.u = null;
                        } else if (str.equals(dqdVar2.v)) {
                            dqdVar2.x = inputFile3;
                            dqdVar2.v = null;
                        }
                        eqd eqdVar2 = dqdVar2.b;
                        TLRPC.InputFile inputFile4 = dqdVar2.w;
                        inputFile2 = dqdVar2.x;
                        dqdVar = dqdVar2;
                        eqdVar = eqdVar2;
                        inputFile = inputFile4;
                    } else {
                        eqdVar = null;
                        inputFile = null;
                        dqdVar = null;
                        inputFile2 = null;
                    }
                    hashMap.remove(str);
                    if (inputFile2 != null && inputFile != null) {
                        new File(str);
                        duc ducVar = new duc();
                        ducVar.mime_type = "application/x-tgtheme-android";
                        ducVar.file_name = "theme.attheme";
                        ducVar.file = inputFile2;
                        inputFile2.name = "theme.attheme";
                        ducVar.thumb = inputFile;
                        inputFile.name = "theme-preview.jpg";
                        if (dqdVar != null) {
                            dqdVar.x = null;
                            dqdVar.w = null;
                            tL_theme = dqdVar.r;
                            TLRPC.TL_inputThemeSettings tL_inputThemeSettings2 = new TLRPC.TL_inputThemeSettings();
                            String str4 = eqdVar.a;
                            int i4 = fqd.a;
                            if ("Blue".equals(str4)) {
                                i0cVar = i0c.b;
                            } else if ("Day".equals(str4)) {
                                i0cVar = i0c.c;
                            } else if ("Dark Blue".equals(str4)) {
                                i0cVar = i0c.e;
                            } else if ("Arctic Blue".equals(str4)) {
                                i0cVar = i0c.a;
                            } else if ("Night".equals(str4)) {
                                i0cVar = i0c.d;
                            }
                            tL_inputThemeSettings2.base_theme = i0cVar;
                            tL_inputThemeSettings2.accent_color = dqdVar.c;
                            int i5 = dqdVar.d;
                            if (i5 != 0) {
                                tL_inputThemeSettings2.flags |= 8;
                                tL_inputThemeSettings2.outbox_accent_color = i5;
                            }
                            int i6 = dqdVar.e;
                            if (i6 != 0) {
                                tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i6));
                                tL_inputThemeSettings2.flags |= 1;
                                int i7 = dqdVar.f;
                                if (i7 != 0) {
                                    tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i7));
                                    int i8 = dqdVar.g;
                                    if (i8 != 0) {
                                        tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i8));
                                        int i9 = dqdVar.h;
                                        if (i9 != 0) {
                                            tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i9));
                                        }
                                    }
                                }
                                tL_inputThemeSettings2.message_colors_animated = dqdVar.i;
                            }
                            tL_inputThemeSettings2.flags |= 2;
                            tL_inputThemeSettings2.wallpaper_settings = new TLRPC.TL_wallPaperSettings();
                            if (TextUtils.isEmpty(dqdVar.o)) {
                                TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                                tL_inputWallPaperNoFile.id = 0L;
                                tL_inputThemeSettings2.wallpaper = tL_inputWallPaperNoFile;
                            } else {
                                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                                tL_inputWallPaperSlug.slug = dqdVar.o;
                                tL_inputThemeSettings2.wallpaper = tL_inputWallPaperSlug;
                                TLRPC.WallPaperSettings wallPaperSettings = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings.intensity = (int) (dqdVar.p * 100.0f);
                                wallPaperSettings.flags |= 8;
                            }
                            TLRPC.WallPaperSettings wallPaperSettings2 = tL_inputThemeSettings2.wallpaper_settings;
                            wallPaperSettings2.motion = dqdVar.q;
                            long j = dqdVar.j;
                            if (j != 0) {
                                wallPaperSettings2.background_color = (int) j;
                                wallPaperSettings2.flags |= 1;
                            }
                            long j2 = dqdVar.k;
                            if (j2 != 0) {
                                wallPaperSettings2.second_background_color = (int) j2;
                                wallPaperSettings2.flags |= 16;
                                wallPaperSettings2.rotation = an.u1(dqdVar.n, true);
                            }
                            long j3 = dqdVar.l;
                            if (j3 != 0) {
                                TLRPC.WallPaperSettings wallPaperSettings3 = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings3.third_background_color = (int) j3;
                                wallPaperSettings3.flags |= 32;
                            }
                            long j4 = dqdVar.m;
                            if (j4 != 0) {
                                TLRPC.WallPaperSettings wallPaperSettings4 = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings4.fourth_background_color = (int) j4;
                                wallPaperSettings4.flags |= 64;
                            }
                            tL_inputThemeSettings = tL_inputThemeSettings2;
                        } else {
                            eqdVar.O = null;
                            eqdVar.N = null;
                            tL_theme = eqdVar.J;
                            tL_inputThemeSettings = null;
                        }
                        eqd eqdVar3 = eqdVar;
                        wp7Var = this;
                        getConnectionsManager().sendRequest(ducVar, new dq0(wp7Var, (Object) tL_theme, (Object) eqdVar3, (Object) tL_inputThemeSettings, (Object) dqdVar, (byte) 9));
                    }
                } else {
                    euc eucVar = new euc();
                    eucVar.file = inputFile3;
                    eucVar.mime_type = "image/jpeg";
                    aqd aqdVar = wp7Var.P2;
                    String str5 = wp7Var.O2;
                    TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                    tL_wallPaperSettings.blur = aqdVar.i;
                    tL_wallPaperSettings.motion = aqdVar.j;
                    eucVar.settings = tL_wallPaperSettings;
                    aqd aqdVar2 = wp7Var.P2;
                    aqdVar2.r = 1.0f;
                    aqdVar2.s = new ArrayList();
                    wp7Var.P2.s.add(Integer.valueOf(wp7Var.getConnectionsManager().sendRequest(eucVar, new rw0((Object) wp7Var, (Object) aqdVar, (Object) tL_wallPaperSettings, str5, (byte) 10))));
                }
                wp7Var = this;
            } else {
                wfd wfdVar = new wfd();
                wfdVar.file = inputFile3;
                wfdVar.flags |= 1;
                wp7Var.getConnectionsManager().sendRequest(wfdVar, new ak7(wp7Var, b));
            }
        } else if (i == q28.X1) {
            String str6 = (String) objArr[0];
            String str7 = wp7Var.L2;
            if (str7 == null || !str7.equals(str6)) {
                String str8 = wp7Var.O2;
                if (str8 == null || !str8.equals(str6)) {
                    Object remove = hashMap.remove(str6);
                    boolean z = remove instanceof eqd;
                    int i10 = q28.O2;
                    if (z) {
                        eqd eqdVar4 = (eqd) remove;
                        eqdVar4.O = null;
                        eqdVar4.N = null;
                        wp7Var.getNotificationCenter().k(i10, eqdVar4, null);
                    } else if (remove instanceof dqd) {
                        dqd dqdVar3 = (dqd) remove;
                        dqdVar3.u = null;
                        wp7Var.getNotificationCenter().k(i10, dqdVar3.b, dqdVar3);
                    }
                } else {
                    wp7Var.O2 = null;
                    wp7Var.P2 = null;
                }
            } else {
                wp7Var.L2 = null;
            }
        }
        if (i == q28.Y1) {
            String str9 = (String) objArr[0];
            String str10 = wp7Var.O2;
            if (str10 == null || !str10.equals(str9)) {
                return;
            }
            wp7Var.P2.r = ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue();
            return;
        }
        int i11 = q28.J;
        SparseArray sparseArray = wp7Var.a0;
        if (i != i11) {
            if (i != q28.n0) {
                if (i == q28.o5) {
                    wp7Var.e3(false);
                    wp7Var.getContactsController().J(true);
                    if ((!wp7Var.W3 || wp7Var.getUserConfig().p()) && !wp7Var.getUserConfig().p()) {
                        return;
                    }
                    wp7Var.getNotificationCenter().k(q28.s3, new Object[0]);
                    return;
                }
                return;
            }
            TLRPC.Message message = (TLRPC.Message) objArr[0];
            if (message.peer_id.channel_id != 0 || (hh7Var = (hh7) sparseArray.get(message.id)) == null) {
                return;
            }
            hh7Var.k.media = hh7.r1(message);
            if (hh7.r1(message).ttl_seconds != 0) {
                if ((hh7.r1(message).photo instanceof TLRPC.TL_photoEmpty) || (hh7.r1(message).document instanceof TLRPC.TL_documentEmpty)) {
                    hh7Var.Z5();
                    wp7Var.getNotificationCenter().k(q28.h0, new Object[0]);
                    return;
                }
                return;
            }
            return;
        }
        if (((Boolean) objArr[6]).booleanValue()) {
            return;
        }
        Integer num = (Integer) objArr[0];
        Integer num2 = (Integer) objArr[1];
        Long l = (Long) objArr[3];
        ArrayList arrayList = (ArrayList) wp7Var.X.f(l.longValue());
        for (int i12 = 0; arrayList != null && i12 < arrayList.size(); i12++) {
            hh7 hh7Var2 = (hh7) arrayList.get(i12);
            if (hh7Var2 != null && (hh7Var2.i1() == num.intValue() || hh7Var2.k.local_id == num.intValue())) {
                hh7Var2.k.id = num2.intValue();
                hh7Var2.k.send_state = 0;
            }
            hh7 hh7Var3 = (hh7) sparseArray.get(num.intValue());
            if (hh7Var3 != null) {
                sparseArray.remove(num.intValue());
                sparseArray.put(num2.intValue(), hh7Var3);
            }
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) wp7Var.W.f(l.longValue());
        if (dialog != null && dialog.top_message == num.intValue()) {
            dialog.top_message = num2.intValue();
            wp7Var.getNotificationCenter().k(q28.r, new Object[0]);
        }
        if (cm3.y(l.longValue())) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) wp7Var.h1.f(-l.longValue());
            TLRPC.Chat O0 = wp7Var.O0(Long.valueOf(-l.longValue()));
            if (O0 == null || xg2.N(O0) || hh7.r3(num2.intValue()) || chatFull == null || chatFull.slowmode_seconds == 0) {
                return;
            }
            chatFull.slowmode_next_send_date = wp7Var.getConnectionsManager().getCurrentTime() + chatFull.slowmode_seconds;
            chatFull.flags |= 262144;
            wp7Var.getMessagesStorage().T1(chatFull, false);
        }
    }

    public final void e(hh7 hh7Var, TLRPC.SuggestedPost suggestedPost) {
        hh7 hh7Var2 = hh7Var;
        if (hh7Var2 == null || hh7Var2.k == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(hh7Var2);
        xoa sendMessagesHelper = getSendMessagesHelper();
        long E0 = hh7.E0(hh7Var2.k);
        boolean z = !hh7.x3(hh7Var2.k);
        TLRPC.Message message = hh7Var2.k;
        if (message.suggested_post == null) {
            hh7Var2 = null;
        }
        sendMessagesHelper.p0(arrayList, E0, z, false, true, 0, 0, hh7Var2, -1, 0L, cm3.n(message.saved_peer_id), wj7.b(suggestedPost));
    }

    public final void e0(long j, TLRPC.User user) {
        f0(j, user, null, false, false);
    }

    public final String e1(long j) {
        if (j > 0) {
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                return a03.m(0, b2.first_name, b2.last_name);
            }
            return null;
        }
        TLRPC.Chat O0 = O0(Long.valueOf(-j));
        if (O0 != null) {
            return O0.title;
        }
        return null;
    }

    public final mee e2() {
        mee meeVar = this.Q2;
        if (meeVar != null) {
            return meeVar;
        }
        mee meeVar2 = new mee(this.currentAccount);
        this.Q2 = meeVar2;
        return meeVar2;
    }

    public final void e3(boolean z) {
        an.r(this.F4);
        to7 to7Var = this.R2;
        if (z) {
            to7Var.d(this.currentAccount, 0);
        }
        to7Var.c(this.currentAccount, 0, new no7(this, (byte) 1));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v27 org.telegram.messenger.support.LongSparseIntArray, still in use, count: 2, list:
          (r0v27 org.telegram.messenger.support.LongSparseIntArray) from 0x1d1d: IF  (r0v27 org.telegram.messenger.support.LongSparseIntArray) == (null org.telegram.messenger.support.LongSparseIntArray)  -> B:1290:0x1d1f A[HIDDEN]
          (r0v27 org.telegram.messenger.support.LongSparseIntArray) from 0x1d24: PHI (r0v7 org.telegram.messenger.support.LongSparseIntArray) = (r0v27 org.telegram.messenger.support.LongSparseIntArray) binds: [B:1289:0x1d1d] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:125)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX WARN: Removed duplicated region for block: B:1000:0x1739  */
    /* JADX WARN: Removed duplicated region for block: B:1043:0x17c5  */
    /* JADX WARN: Removed duplicated region for block: B:1062:0x17e0  */
    /* JADX WARN: Removed duplicated region for block: B:1102:0x1898  */
    /* JADX WARN: Removed duplicated region for block: B:1104:0x189e  */
    /* JADX WARN: Removed duplicated region for block: B:1107:0x18a9  */
    /* JADX WARN: Removed duplicated region for block: B:1119:0x1906  */
    /* JADX WARN: Removed duplicated region for block: B:1140:0x196b  */
    /* JADX WARN: Removed duplicated region for block: B:1146:0x1996  */
    /* JADX WARN: Removed duplicated region for block: B:1148:0x19a1  */
    /* JADX WARN: Removed duplicated region for block: B:1151:0x19b3  */
    /* JADX WARN: Removed duplicated region for block: B:1158:0x19fc  */
    /* JADX WARN: Removed duplicated region for block: B:1166:0x1a3d  */
    /* JADX WARN: Removed duplicated region for block: B:1171:0x1a14  */
    /* JADX WARN: Removed duplicated region for block: B:1184:0x19e9  */
    /* JADX WARN: Removed duplicated region for block: B:1186:0x19ef  */
    /* JADX WARN: Removed duplicated region for block: B:1187:0x19c1  */
    /* JADX WARN: Removed duplicated region for block: B:1188:0x19a7  */
    /* JADX WARN: Removed duplicated region for block: B:1189:0x1999  */
    /* JADX WARN: Removed duplicated region for block: B:1199:0x16c2  */
    /* JADX WARN: Removed duplicated region for block: B:886:0x15b1  */
    /* JADX WARN: Removed duplicated region for block: B:888:0x15bf  */
    /* JADX WARN: Removed duplicated region for block: B:972:0x1696  */
    /* JADX WARN: Removed duplicated region for block: B:980:0x16c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e4(java.util.ArrayList r108, final java.util.ArrayList r109, final java.util.ArrayList r110, boolean r111, final int r112) {
        /*
            Method dump skipped, instructions count: 7945
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wp7.e4(java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, boolean, int):boolean");
    }

    public final void e5(long j, long j2) {
        this.d4.edit().putLong(cz6.m(j, "forumlasttopic"), j2).apply();
    }

    public final void f(TLRPC.Chat chat) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            an.h3(new gm7(this, chat, (byte) 5));
        } else {
            g(chat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0(long j, TLRPC.User user, TLRPC.Chat chat, boolean z, boolean z2) {
        TLRPC.InputPeer r1;
        t2d t2dVar;
        t2d t2dVar2;
        if (user != null) {
            r1 = r1(user);
        } else if (chat == null) {
            return;
        } else {
            r1 = p1(chat);
        }
        TLRPC.Chat O0 = O0(Long.valueOf(j));
        boolean T = xg2.T(O0);
        byte b = 0;
        if (T) {
            if (!nee.D(user)) {
                if (xg2.Y(O0)) {
                    kzc kzcVar = new kzc();
                    kzcVar.participant = r1;
                    kzcVar.community = k1(O0);
                    t2dVar2 = kzcVar;
                } else {
                    zwc zwcVar = new zwc();
                    zwcVar.channel = k1(O0);
                    zwcVar.participant = r1;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
                    zwcVar.banned_rights = tL_chatBannedRights;
                    tL_chatBannedRights.view_messages = true;
                    tL_chatBannedRights.send_media = true;
                    tL_chatBannedRights.send_messages = true;
                    tL_chatBannedRights.send_stickers = true;
                    tL_chatBannedRights.send_gifs = true;
                    tL_chatBannedRights.send_games = true;
                    tL_chatBannedRights.send_inline = true;
                    tL_chatBannedRights.embed_links = true;
                    tL_chatBannedRights.pin_messages = true;
                    tL_chatBannedRights.send_polls = true;
                    tL_chatBannedRights.invite_users = true;
                    tL_chatBannedRights.change_info = true;
                    tL_chatBannedRights.edit_rank = true;
                    tL_chatBannedRights.send_reactions = true;
                    t2dVar2 = zwcVar;
                }
                t2dVar = t2dVar2;
            } else if (O0.creator && z) {
                uwc uwcVar = new uwc();
                uwcVar.channel = k1(O0);
                t2dVar = uwcVar;
            } else {
                sxc sxcVar = new sxc();
                sxcVar.channel = k1(O0);
                t2dVar = sxcVar;
            }
        } else if (z) {
            s2d s2dVar = new s2d();
            s2dVar.chat_id = j;
            getConnectionsManager().sendRequest(s2dVar, new bj2(b));
            return;
        } else {
            t2d t2dVar3 = new t2d();
            t2dVar3.chat_id = j;
            t2dVar3.user_id = u1(user);
            t2dVar3.revoke_history = true;
            t2dVar = t2dVar3;
        }
        if (nee.D(user)) {
            V(0, -j, z2);
        }
        getConnectionsManager().sendRequest(t2dVar, new xk7(this, T, user, j), 64);
    }

    public final TLObject f2(long j) {
        Long valueOf = Long.valueOf(j);
        ConcurrentHashMap concurrentHashMap = this.d;
        if (concurrentHashMap.containsKey(valueOf)) {
            return (TLObject) concurrentHashMap.get(Long.valueOf(j));
        }
        long j2 = -j;
        Long valueOf2 = Long.valueOf(j2);
        ConcurrentHashMap concurrentHashMap2 = this.b;
        if (concurrentHashMap2.containsKey(valueOf2)) {
            return (TLObject) concurrentHashMap2.get(Long.valueOf(j2));
        }
        return null;
    }

    public final void f3(long j, boolean z) {
        LongSparseIntArray longSparseIntArray = this.w1;
        if ((SystemClock.elapsedRealtime() / 1000) - longSparseIntArray.get(j) < 60) {
            return;
        }
        longSparseIntArray.put(j, (int) (SystemClock.elapsedRealtime() / 1000));
        if (z) {
            ms7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new nr7(messagesStorage, j, (byte) 6));
            return;
        }
        oxc oxcVar = new oxc();
        oxcVar.channel = j1(j);
        oxcVar.limit = 100;
        oxcVar.filter = new TLRPC.TL_channelParticipantsAdmins();
        getConnectionsManager().sendRequest(oxcVar, new pk7(this, j, (byte) 17));
    }

    /* JADX WARN: Code restructure failed: missing block: B:303:0x060b, code lost:
    
        if (r3.w == r37.seq_start) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x062f, code lost:
    
        if (z31.a == false) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0631, code lost:
    
        if (r2 == false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x0633, code lost:
    
        r2 = new java.lang.StringBuilder("need get diff TL_updatesCombined, seq: ");
        r3 = r0.getMessagesStorage();
        r3.J();
        r2.append(r3.w);
        r2.append(r9);
        w50.q(r37.seq_start, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x064f, code lost:
    
        r2 = new java.lang.StringBuilder("need get diff TL_updates, seq: ");
        r3 = r0.getMessagesStorage();
        r3.J();
        r2.append(r3.w);
        r2.append(r9);
        w50.q(r37.seq, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x066c, code lost:
    
        if (r0.d2 != false) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x0674, code lost:
    
        if (r0.d1 == 0) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x0683, code lost:
    
        if (java.lang.Math.abs(java.lang.System.currentTimeMillis() - r0.d1) <= 1500) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0685, code lost:
    
        r8 = r1;
        r9 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x068e, code lost:
    
        if (r0.d1 != 0) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x0690, code lost:
    
        r0.d1 = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x0698, code lost:
    
        if (z31.a == false) goto L278;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x069a, code lost:
    
        lk4.b("add TL_updates/Combined to queue");
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x069f, code lost:
    
        r0.a1.add(r37);
        r8 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x062b, code lost:
    
        if (r4 != r3.w) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x049a, code lost:
    
        r0 = r8.pts_count + r2;
        r3 = r8.pts;
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x049f, code lost:
    
        if (r0 != r3) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x04a1, code lost:
    
        r0 = r36;
        r21 = r2;
        r10 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x04b4, code lost:
    
        if (r0.e4(r8.updates, r37.users, r37.chats, false, r37.date) != false) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x04b8, code lost:
    
        if (z31.a == false) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x04ba, code lost:
    
        lk4.b("need get channel diff inner TL_updates, channel_id = " + r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x04cb, code lost:
    
        if (r12 != null) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x04cd, code lost:
    
        r12 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:444:0x04dc, code lost:
    
        if (r12.contains(java.lang.Long.valueOf(r10)) != false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:445:0x04de, code lost:
    
        r12.add(java.lang.Long.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x04e7, code lost:
    
        r15.put(r10, r8.pts);
        r1 = r0.getMessagesStorage();
        r1.a.b(new nq7(r1, r8.pts, r10, 5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:447:0x0508, code lost:
    
        r0 = r36;
        r21 = r2;
        r10 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x050e, code lost:
    
        if (r2 == r3) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:450:0x0512, code lost:
    
        if (z31.a == false) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x0514, code lost:
    
        lk4.b(r1 + " need get channel diff, pts: " + r2 + r9 + r8.pts + " count = " + r8.pts_count + " channelId = " + r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x0543, code lost:
    
        r1 = r0.T0;
        r2 = r1.get(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x0557, code lost:
    
        if (((java.lang.Boolean) r0.V0.g(r10, java.lang.Boolean.FALSE)).booleanValue() != false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x055d, code lost:
    
        if (r2 == 0) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x056a, code lost:
    
        if (java.lang.Math.abs(java.lang.System.currentTimeMillis() - r2) <= 1500) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:458:0x056c, code lost:
    
        if (r12 != null) goto L226;
     */
    /* JADX WARN: Code restructure failed: missing block: B:459:0x056e, code lost:
    
        r12 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:461:0x057d, code lost:
    
        if (r12.contains(java.lang.Long.valueOf(r10)) != false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:462:0x057f, code lost:
    
        r12.add(java.lang.Long.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x058c, code lost:
    
        if (r2 != 0) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:465:0x058e, code lost:
    
        r1.put(r10, java.lang.System.currentTimeMillis());
     */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x0597, code lost:
    
        if (z31.a == false) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x0599, code lost:
    
        lk4.b("add to queue");
     */
    /* JADX WARN: Code restructure failed: missing block: B:469:0x059c, code lost:
    
        r1 = r20;
        r2 = (java.util.ArrayList) r1.f(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x05a4, code lost:
    
        if (r2 != null) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x05a6, code lost:
    
        r2 = cz6.r(r1, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x05aa, code lost:
    
        r2.add(r8);
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x088b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x088e  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0a7c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x07d2  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x05d6 A[LOOP:5: B:270:0x019e->B:296:0x05d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x05eb A[EDGE_INSN: B:297:0x05eb->B:298:0x05eb BREAK  A[LOOP:5: B:270:0x019e->B:296:0x05d6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x06ba  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0ab1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0acb  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0496 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:490:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x07c0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x081b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0854 A[EDGE_INSN: B:99:0x0854->B:100:0x0854 BREAK  A[LOOP:2: B:78:0x0813->B:87:0x0851], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f4(TLRPC.Updates updates, boolean z) {
        String str;
        dv6 dv6Var;
        ArrayList arrayList;
        long j;
        long j2;
        TLRPC.User user;
        TLRPC.Chat chat;
        boolean z2;
        long j3;
        TLRPC.User user2;
        TLRPC.Chat chat2;
        boolean z3;
        TLRPC.User user3;
        boolean z4;
        boolean z6;
        boolean z7;
        TLRPC.User user4;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        ArrayList arrayList2;
        TLRPC.UserStatus userStatus;
        int i;
        TLRPC.Chat O0;
        int i2;
        boolean z12;
        String str2;
        dv6 dv6Var2;
        int i3;
        dv6 dv6Var3;
        long j4;
        boolean z13;
        TLRPC.TL_updates tL_updates;
        long j5;
        p8c p8cVar;
        int X1;
        int Y1;
        long j6;
        boolean z14;
        long j7;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        wp7 wp7Var = this;
        boolean z15 = updates instanceof TLRPC.TL_updates;
        byte b = 0;
        int i4 = 1;
        if (z15 || (updates instanceof TLRPC.TL_updatesCombined)) {
            int i5 = 0;
            boolean z16 = false;
            while (i5 < updates.updates.size()) {
                p8c p8cVar2 = updates.updates.get(i5);
                if (p8cVar2 instanceof kbc) {
                    wp7Var.getMessagesStorage().a.b(new md7(wp7Var, (kbc) p8cVar2, (byte) 4));
                    updates.updates.remove(i5);
                    i5--;
                    z16 = true;
                }
                i5++;
            }
            if (z16) {
                wp7Var.getMessagesStorage().a.b(new gn7(wp7Var, updates, z, b));
                return;
            }
        }
        boolean z17 = updates instanceof TLRPC.TL_updateShort;
        dv6 dv6Var4 = wp7Var.S0;
        if (!z17) {
            boolean z18 = updates instanceof TLRPC.TL_updateShortChatMessage;
            ArrayList arrayList6 = wp7Var.b1;
            String str3 = " ";
            if (z18) {
                str = " ";
                dv6Var = dv6Var4;
                arrayList = arrayList6;
                j = 1500;
                j2 = updates.from_id;
            } else {
                if (!(updates instanceof TLRPC.TL_updateShortMessage)) {
                    boolean z19 = updates instanceof TLRPC.TL_updatesCombined;
                    LongSparseIntArray longSparseIntArray = wp7Var.U0;
                    if (z19 || z15) {
                        int i6 = 0;
                        dv6 dv6Var5 = null;
                        while (i6 < updates.chats.size()) {
                            TLRPC.Chat chat3 = updates.chats.get(i6);
                            if ((chat3 instanceof TLRPC.TL_channel) && chat3.min) {
                                arrayList5 = arrayList6;
                                TLRPC.Chat O02 = wp7Var.O0(Long.valueOf(chat3.id));
                                if (O02 == null || O02.min) {
                                    O02 = wp7Var.getMessagesStorage().R(updates.chat_id);
                                    wp7Var.h4(O02, true);
                                }
                                if (O02 == null || O02.min) {
                                    if (dv6Var5 == null) {
                                        dv6Var5 = new dv6();
                                    }
                                    dv6Var5.k(chat3.id, chat3);
                                }
                            } else {
                                arrayList5 = arrayList6;
                            }
                            i6++;
                            arrayList6 = arrayList5;
                        }
                        ArrayList arrayList7 = arrayList6;
                        if (dv6Var5 != null) {
                            for (int i7 = 0; i7 < updates.updates.size(); i7++) {
                                p8c p8cVar3 = updates.updates.get(i7);
                                if (p8cVar3 instanceof tbc) {
                                    long j8 = ((tbc) p8cVar3).message.peer_id.channel_id;
                                    if (dv6Var5.h(j8) >= 0) {
                                        if (z31.a) {
                                            lk4.b("need get diff because of min channel " + j8);
                                        }
                                        i2 = 1;
                                        if (i2 != 0) {
                                            wp7Var.getMessagesStorage().r1(updates.users, updates.chats, true, true);
                                            Collections.sort(updates.updates, wp7Var.B4);
                                            int i8 = i2;
                                            z12 = false;
                                            arrayList2 = null;
                                            while (true) {
                                                if (updates.updates.size() <= 0) {
                                                    str2 = str3;
                                                    dv6Var2 = dv6Var4;
                                                    i3 = i8;
                                                    break;
                                                }
                                                p8c p8cVar4 = updates.updates.get(b);
                                                if (Z1(p8cVar4) != 0) {
                                                    str2 = str3;
                                                    dv6Var3 = dv6Var4;
                                                    i3 = i8;
                                                    ArrayList arrayList8 = arrayList7;
                                                    long j9 = 0;
                                                    if (Z1(p8cVar4) != 1) {
                                                        long j10 = 0;
                                                        if (Z1(p8cVar4) != 2) {
                                                            dv6Var2 = dv6Var3;
                                                            break;
                                                        }
                                                        long W1 = W1(p8cVar4);
                                                        int i9 = longSparseIntArray.get(W1);
                                                        if (i9 == 0) {
                                                            i9 = wp7Var.getMessagesStorage().P(W1);
                                                            if (i9 == 0) {
                                                                int i10 = 0;
                                                                while (true) {
                                                                    if (i10 >= updates.chats.size()) {
                                                                        j6 = W1;
                                                                        z14 = false;
                                                                        break;
                                                                    }
                                                                    TLRPC.Chat chat4 = updates.chats.get(i10);
                                                                    j6 = W1;
                                                                    if (chat4.id == j6) {
                                                                        wp7Var.r3(j10, chat4);
                                                                        z14 = true;
                                                                        break;
                                                                    } else {
                                                                        i10++;
                                                                        W1 = j6;
                                                                        j10 = 0;
                                                                    }
                                                                }
                                                                z13 = z14;
                                                                j4 = j6;
                                                                tL_updates = new TLRPC.TL_updates();
                                                                tL_updates.updates.add(p8cVar4);
                                                                tL_updates.pts = X1(p8cVar4);
                                                                tL_updates.pts_count = Y1(p8cVar4);
                                                                while (true) {
                                                                    if (1 < updates.updates.size()) {
                                                                        j5 = j4;
                                                                        break;
                                                                    }
                                                                    p8cVar = updates.updates.get(1);
                                                                    X1 = X1(p8cVar);
                                                                    Y1 = Y1(p8cVar);
                                                                    j5 = j4;
                                                                    if (Z1(p8cVar) != 2 || j5 != W1(p8cVar) || tL_updates.pts + Y1 != X1) {
                                                                        break;
                                                                    }
                                                                    tL_updates.updates.add(p8cVar);
                                                                    tL_updates.pts = X1;
                                                                    tL_updates.pts_count += Y1;
                                                                    updates.updates.remove(1);
                                                                    j4 = j5;
                                                                }
                                                                wp7Var = this;
                                                                arrayList7 = arrayList8;
                                                                dv6Var2 = dv6Var3;
                                                                long j11 = j5;
                                                                if (z31.a) {
                                                                    lk4.b("need load unknown channel = " + j11);
                                                                }
                                                                i8 = i3;
                                                                if (updates.updates.size() > 0) {
                                                                }
                                                            } else {
                                                                j4 = W1;
                                                                longSparseIntArray.put(j4, i9);
                                                            }
                                                        } else {
                                                            j4 = W1;
                                                        }
                                                        z13 = false;
                                                        tL_updates = new TLRPC.TL_updates();
                                                        tL_updates.updates.add(p8cVar4);
                                                        tL_updates.pts = X1(p8cVar4);
                                                        tL_updates.pts_count = Y1(p8cVar4);
                                                        while (true) {
                                                            if (1 < updates.updates.size()) {
                                                            }
                                                            tL_updates.updates.add(p8cVar);
                                                            tL_updates.pts = X1;
                                                            tL_updates.pts_count += Y1;
                                                            updates.updates.remove(1);
                                                            j4 = j5;
                                                        }
                                                        wp7Var = this;
                                                        arrayList7 = arrayList8;
                                                        dv6Var2 = dv6Var3;
                                                        long j112 = j5;
                                                        if (z31.a) {
                                                        }
                                                        i8 = i3;
                                                        if (updates.updates.size() > 0) {
                                                        }
                                                    } else {
                                                        TLRPC.TL_updates tL_updates2 = new TLRPC.TL_updates();
                                                        tL_updates2.updates.add(p8cVar4);
                                                        tL_updates2.pts = p8cVar4 instanceof ubc ? ((ubc) p8cVar4).qts : 0;
                                                        while (true) {
                                                            if (1 >= updates.updates.size()) {
                                                                j7 = j9;
                                                                break;
                                                            }
                                                            p8c p8cVar5 = updates.updates.get(1);
                                                            int i11 = p8cVar5 instanceof ubc ? ((ubc) p8cVar5).qts : 0;
                                                            j7 = j9;
                                                            if (Z1(p8cVar5) != 1 || tL_updates2.pts + 1 != i11) {
                                                                break;
                                                            }
                                                            tL_updates2.updates.add(p8cVar5);
                                                            tL_updates2.pts = i11;
                                                            updates.updates.remove(1);
                                                            j9 = j7;
                                                        }
                                                        ms7 messagesStorage = wp7Var.getMessagesStorage();
                                                        messagesStorage.J();
                                                        if (messagesStorage.s != 0) {
                                                            ms7 messagesStorage2 = wp7Var.getMessagesStorage();
                                                            messagesStorage2.J();
                                                            if (tL_updates2.updates.size() + messagesStorage2.s != tL_updates2.pts) {
                                                                ms7 messagesStorage3 = wp7Var.getMessagesStorage();
                                                                messagesStorage3.J();
                                                                if (messagesStorage3.r != tL_updates2.pts) {
                                                                    if (z31.a) {
                                                                        StringBuilder sb = new StringBuilder();
                                                                        sb.append(p8cVar4);
                                                                        sb.append(" need get diff, qts: ");
                                                                        ms7 messagesStorage4 = wp7Var.getMessagesStorage();
                                                                        messagesStorage4.J();
                                                                        sb.append(messagesStorage4.s);
                                                                        sb.append(str2);
                                                                        w50.q(tL_updates2.pts, sb);
                                                                    }
                                                                    if (wp7Var.d2 || wp7Var.f1 == j7 || Math.abs(System.currentTimeMillis() - wp7Var.f1) <= 1500) {
                                                                        if (wp7Var.f1 == j7) {
                                                                            wp7Var.f1 = System.currentTimeMillis();
                                                                        }
                                                                        if (z31.a) {
                                                                            lk4.b("add to queue");
                                                                        }
                                                                        wp7Var.c1.add(tL_updates2);
                                                                    } else {
                                                                        arrayList3 = arrayList8;
                                                                        i8 = 1;
                                                                        arrayList7 = arrayList3;
                                                                        dv6Var2 = dv6Var3;
                                                                        if (updates.updates.size() > 0) {
                                                                            break;
                                                                        }
                                                                        updates.updates.remove(0);
                                                                        dv6Var4 = dv6Var2;
                                                                        b = 0;
                                                                        str3 = str2;
                                                                        i4 = 1;
                                                                    }
                                                                }
                                                                arrayList3 = arrayList8;
                                                                i8 = i3;
                                                                arrayList7 = arrayList3;
                                                                dv6Var2 = dv6Var3;
                                                                if (updates.updates.size() > 0) {
                                                                }
                                                            }
                                                        }
                                                        arrayList3 = arrayList8;
                                                        wp7Var.e4(tL_updates2.updates, updates.users, updates.chats, false, updates.date);
                                                        wp7Var.getMessagesStorage().P1(tL_updates2.pts);
                                                        i8 = i3;
                                                        z12 = true;
                                                        arrayList7 = arrayList3;
                                                        dv6Var2 = dv6Var3;
                                                        if (updates.updates.size() > 0) {
                                                        }
                                                    }
                                                } else {
                                                    TLRPC.TL_updates tL_updates3 = new TLRPC.TL_updates();
                                                    tL_updates3.updates.add(p8cVar4);
                                                    tL_updates3.pts = X1(p8cVar4);
                                                    tL_updates3.pts_count = Y1(p8cVar4);
                                                    while (i4 < updates.updates.size()) {
                                                        p8c p8cVar6 = updates.updates.get(i4);
                                                        int X12 = X1(p8cVar6);
                                                        int Y12 = Y1(p8cVar6);
                                                        if (Z1(p8cVar6) != 0 || tL_updates3.pts + Y12 != X12) {
                                                            break;
                                                        }
                                                        tL_updates3.updates.add(p8cVar6);
                                                        tL_updates3.pts = X12;
                                                        tL_updates3.pts_count += Y12;
                                                        updates.updates.remove(i4);
                                                    }
                                                    ms7 messagesStorage5 = wp7Var.getMessagesStorage();
                                                    messagesStorage5.J();
                                                    if (messagesStorage5.r + tL_updates3.pts_count == tL_updates3.pts) {
                                                        dv6Var3 = dv6Var4;
                                                        str2 = str3;
                                                        i3 = i8;
                                                        if (wp7Var.e4(tL_updates3.updates, updates.users, updates.chats, false, updates.date)) {
                                                            wp7Var.getMessagesStorage().O1(tL_updates3.pts);
                                                            arrayList4 = arrayList7;
                                                        } else {
                                                            if (z31.a) {
                                                                StringBuilder sb2 = new StringBuilder("need get diff inner TL_updates, pts: ");
                                                                ms7 messagesStorage6 = wp7Var.getMessagesStorage();
                                                                messagesStorage6.J();
                                                                sb2.append(messagesStorage6.r);
                                                                sb2.append(str2);
                                                                w50.q(updates.seq, sb2);
                                                            }
                                                            arrayList4 = arrayList7;
                                                            i3 = 1;
                                                        }
                                                    } else {
                                                        str2 = str3;
                                                        dv6Var3 = dv6Var4;
                                                        i3 = i8;
                                                        ms7 messagesStorage7 = wp7Var.getMessagesStorage();
                                                        messagesStorage7.J();
                                                        if (messagesStorage7.r != tL_updates3.pts) {
                                                            if (z31.a) {
                                                                StringBuilder sb3 = new StringBuilder();
                                                                sb3.append(p8cVar4);
                                                                sb3.append(" need get diff, pts: ");
                                                                ms7 messagesStorage8 = wp7Var.getMessagesStorage();
                                                                messagesStorage8.J();
                                                                sb3.append(messagesStorage8.r);
                                                                sb3.append(str2);
                                                                sb3.append(tL_updates3.pts);
                                                                sb3.append(" count = ");
                                                                w50.q(tL_updates3.pts_count, sb3);
                                                            }
                                                            if (wp7Var.d2 || wp7Var.e1 == 0 || Math.abs(System.currentTimeMillis() - wp7Var.e1) <= 1500) {
                                                                if (wp7Var.e1 == 0) {
                                                                    wp7Var.e1 = System.currentTimeMillis();
                                                                }
                                                                if (z31.a) {
                                                                    lk4.b("add to queue");
                                                                }
                                                                arrayList4 = arrayList7;
                                                                arrayList4.add(tL_updates3);
                                                            }
                                                            arrayList4 = arrayList7;
                                                            i3 = 1;
                                                        }
                                                        arrayList4 = arrayList7;
                                                    }
                                                    arrayList7 = arrayList4;
                                                }
                                                dv6Var2 = dv6Var3;
                                                i8 = i3;
                                                if (updates.updates.size() > 0) {
                                                }
                                            }
                                            i8 = i3;
                                            boolean z20 = updates instanceof TLRPC.TL_updatesCombined;
                                            if (z20) {
                                                ms7 messagesStorage9 = wp7Var.getMessagesStorage();
                                                messagesStorage9.J();
                                                if (messagesStorage9.w + 1 != updates.seq_start) {
                                                    ms7 messagesStorage10 = wp7Var.getMessagesStorage();
                                                    messagesStorage10.J();
                                                }
                                                dv6Var = dv6Var2;
                                                wp7Var.e4(updates.updates, updates.users, updates.chats, false, updates.date);
                                                if (updates.seq != 0) {
                                                    if (updates.date != 0) {
                                                        wp7Var.getMessagesStorage().N1(updates.date);
                                                    }
                                                    wp7Var.getMessagesStorage().Q1(updates.seq);
                                                }
                                                i4 = i8;
                                            } else {
                                                ms7 messagesStorage11 = wp7Var.getMessagesStorage();
                                                messagesStorage11.J();
                                                int i12 = messagesStorage11.w + 1;
                                                int i13 = updates.seq;
                                                if (i12 != i13 && i13 != 0) {
                                                    ms7 messagesStorage12 = wp7Var.getMessagesStorage();
                                                    messagesStorage12.J();
                                                }
                                                dv6Var = dv6Var2;
                                                wp7Var.e4(updates.updates, updates.users, updates.chats, false, updates.date);
                                                if (updates.seq != 0) {
                                                }
                                                i4 = i8;
                                            }
                                        } else {
                                            dv6Var = dv6Var4;
                                            i4 = i2;
                                            arrayList2 = null;
                                            z12 = false;
                                        }
                                        z11 = z12;
                                        z9 = false;
                                    }
                                }
                            }
                        }
                        i2 = 0;
                        if (i2 != 0) {
                        }
                        z11 = z12;
                        z9 = false;
                    } else if (updates instanceof TLRPC.TL_updatesTooLong) {
                        if (z31.a) {
                            lk4.b("need get diff TL_updatesTooLong");
                        }
                        z11 = false;
                        arrayList2 = null;
                        dv6Var = dv6Var4;
                        z9 = false;
                    } else if (updates instanceof vp7) {
                        wp7Var.getMessagesStorage().Q1(updates.seq);
                    } else if (updates instanceof up7) {
                        long j12 = updates.chat_id;
                        if (j12 != 0) {
                            longSparseIntArray.put(j12, updates.pts);
                            ms7 messagesStorage13 = wp7Var.getMessagesStorage();
                            messagesStorage13.a.b(new nq7(messagesStorage13, updates.pts, updates.chat_id, (byte) 5));
                        } else {
                            wp7Var.getMessagesStorage().O1(updates.pts);
                        }
                    }
                    wp7Var.getSecretChatHelper().m();
                    if (!z) {
                        for (int i14 = 0; i14 < dv6Var.m(); i14++) {
                            long j13 = dv6Var.j(i14);
                            if (arrayList2 == null || !arrayList2.contains(Long.valueOf(j13))) {
                                wp7Var.W3(0, j13);
                            } else {
                                wp7Var.K0(j13);
                            }
                        }
                        if (i4 != 0) {
                            wp7Var.Z0();
                        } else {
                            for (int i15 = 0; i15 < 3; i15++) {
                                wp7Var.g4(i15, 0);
                            }
                        }
                    }
                    if (z11) {
                        e8d e8dVar = new e8d();
                        ms7 messagesStorage14 = wp7Var.getMessagesStorage();
                        messagesStorage14.J();
                        e8dVar.max_qts = messagesStorage14.s;
                        wp7Var.getConnectionsManager().sendRequest(e8dVar, null);
                    }
                    if (z9) {
                        an.h3(new in7(wp7Var, (byte) 19));
                    }
                    ms7 messagesStorage15 = wp7Var.getMessagesStorage();
                    ms7 messagesStorage16 = wp7Var.getMessagesStorage();
                    messagesStorage16.J();
                    int i16 = messagesStorage16.w;
                    ms7 messagesStorage17 = wp7Var.getMessagesStorage();
                    messagesStorage17.J();
                    int i17 = messagesStorage17.r;
                    ms7 messagesStorage18 = wp7Var.getMessagesStorage();
                    messagesStorage18.J();
                    int i18 = messagesStorage18.n;
                    ms7 messagesStorage19 = wp7Var.getMessagesStorage();
                    messagesStorage19.J();
                    messagesStorage15.F1(i16, i17, i18, messagesStorage19.s);
                }
                j2 = updates.user_id;
                str = " ";
                dv6Var = dv6Var4;
                arrayList = arrayList6;
                j = 1500;
            }
            long j14 = j2;
            TLRPC.User b2 = wp7Var.b2(Long.valueOf(j14));
            lk4.b("update message short userId = " + j14);
            if (b2 == null || b2.min) {
                b2 = wp7Var.getMessagesStorage().k0(j14);
                if (b2 != null && b2.min) {
                    b2 = null;
                }
                wp7Var.p4(b2, true, false);
            }
            TLRPC.MessageFwdHeader messageFwdHeader = updates.fwd_from;
            if (messageFwdHeader != null) {
                TLRPC.Peer peer = messageFwdHeader.from_id;
                if (peer instanceof TLRPC.TL_peerUser) {
                    user = wp7Var.b2(Long.valueOf(peer.user_id));
                    if (user == null) {
                        user = wp7Var.getMessagesStorage().k0(updates.fwd_from.from_id.user_id);
                        wp7Var.p4(user, true, false);
                    }
                    chat = null;
                } else {
                    if (peer instanceof TLRPC.TL_peerChannel) {
                        O0 = wp7Var.O0(Long.valueOf(peer.channel_id));
                        if (O0 == null) {
                            O0 = wp7Var.getMessagesStorage().R(updates.fwd_from.from_id.channel_id);
                            wp7Var.h4(O0, true);
                        }
                    } else if (peer instanceof TLRPC.TL_peerChat) {
                        O0 = wp7Var.O0(Long.valueOf(peer.chat_id));
                        if (O0 == null) {
                            O0 = wp7Var.getMessagesStorage().R(updates.fwd_from.from_id.chat_id);
                            wp7Var.h4(O0, true);
                        }
                    }
                    chat = O0;
                    user = null;
                }
                z2 = true;
                j3 = updates.via_bot_id;
                if (j3 == 0) {
                    user3 = wp7Var.b2(Long.valueOf(j3));
                    if (user3 == null) {
                        user2 = user;
                        chat2 = chat;
                        user3 = wp7Var.getMessagesStorage().k0(updates.via_bot_id);
                        wp7Var.p4(user3, true, false);
                    } else {
                        user2 = user;
                        chat2 = chat;
                    }
                    z3 = true;
                } else {
                    user2 = user;
                    chat2 = chat;
                    z3 = false;
                    user3 = null;
                }
                z4 = updates instanceof TLRPC.TL_updateShortMessage;
                if (z4) {
                    boolean z21 = z3;
                    z6 = z4;
                    TLRPC.Chat O03 = wp7Var.O0(Long.valueOf(updates.chat_id));
                    if (O03 == null) {
                        z7 = z2;
                        user4 = user3;
                        O03 = wp7Var.getMessagesStorage().R(updates.chat_id);
                        wp7Var.h4(O03, true);
                    } else {
                        z7 = z2;
                        user4 = user3;
                    }
                    z8 = O03 == null || b2 == null || (z7 && user2 == null && chat2 == null) || (z21 && user4 == null);
                } else {
                    z8 = b2 == null || (z2 && user2 == null && chat2 == null) || (z3 && user3 == null);
                    z6 = z4;
                }
                if (!z8 && !updates.entities.isEmpty()) {
                    i = 0;
                    while (true) {
                        if (i < updates.entities.size()) {
                            break;
                        }
                        TLRPC.MessageEntity messageEntity = updates.entities.get(i);
                        if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            long j15 = ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id;
                            TLRPC.User b22 = wp7Var.b2(Long.valueOf(j15));
                            if (b22 == null || b22.min) {
                                TLRPC.User k0 = wp7Var.getMessagesStorage().k0(j15);
                                if (k0 != null && k0.min) {
                                    k0 = null;
                                }
                                if (k0 == null) {
                                    z8 = true;
                                    break;
                                }
                                wp7Var.p4(b2, true, false);
                            }
                        }
                        i++;
                    }
                }
                if (!updates.out || b2 == null || (userStatus = b2.status) == null || userStatus.expires > 0 || Math.abs(wp7Var.getConnectionsManager().getCurrentTime() - updates.date) >= 30) {
                    z9 = false;
                } else {
                    wp7Var.f0.put(Long.valueOf(b2.id), Integer.valueOf(updates.date));
                    z9 = true;
                }
                if (z8) {
                    ms7 messagesStorage20 = wp7Var.getMessagesStorage();
                    messagesStorage20.J();
                    if (messagesStorage20.r + updates.pts_count == updates.pts) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = updates.id;
                        long e = wp7Var.getUserConfig().e();
                        if (z6) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_message.from_id = tL_peerUser;
                            if (updates.out) {
                                tL_peerUser.user_id = e;
                            } else {
                                tL_peerUser.user_id = j14;
                            }
                            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                            tL_message.peer_id = tL_peerUser2;
                            tL_peerUser2.user_id = j14;
                            tL_message.dialog_id = j14;
                        } else {
                            TLRPC.TL_peerUser tL_peerUser3 = new TLRPC.TL_peerUser();
                            tL_message.from_id = tL_peerUser3;
                            tL_peerUser3.user_id = j14;
                            TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                            tL_message.peer_id = tL_peerChat;
                            long j16 = updates.chat_id;
                            tL_peerChat.chat_id = j16;
                            tL_message.dialog_id = -j16;
                        }
                        tL_message.fwd_from = updates.fwd_from;
                        tL_message.silent = updates.silent;
                        tL_message.out = updates.out;
                        tL_message.mentioned = updates.mentioned;
                        tL_message.media_unread = updates.media_unread;
                        tL_message.entities = updates.entities;
                        tL_message.message = updates.message;
                        tL_message.date = updates.date;
                        tL_message.via_bot_id = updates.via_bot_id;
                        tL_message.flags = updates.flags | 256;
                        tL_message.reply_to = updates.reply_to;
                        tL_message.ttl_period = updates.ttl_period;
                        tL_message.media = new TLRPC.TL_messageMediaEmpty();
                        ConcurrentHashMap concurrentHashMap = tL_message.out ? wp7Var.V : wp7Var.U;
                        Integer num = (Integer) concurrentHashMap.get(Long.valueOf(tL_message.dialog_id));
                        if (num == null) {
                            num = Integer.valueOf(wp7Var.getMessagesStorage().V(tL_message.dialog_id, tL_message.out));
                            concurrentHashMap.put(Long.valueOf(tL_message.dialog_id), num);
                        }
                        tL_message.unread = num.intValue() < tL_message.id;
                        if (tL_message.dialog_id == e) {
                            tL_message.unread = false;
                            tL_message.media_unread = false;
                            z10 = true;
                            tL_message.out = true;
                        } else {
                            z10 = true;
                        }
                        wp7Var.getMessagesStorage().O1(updates.pts);
                        boolean contains = wp7Var.q0.contains(Long.valueOf(tL_message.dialog_id));
                        hh7 hh7Var = new hh7(wp7Var.currentAccount, tL_message, contains, contains);
                        ArrayList s = cz6.s(hh7Var);
                        ArrayList arrayList9 = new ArrayList();
                        arrayList9.add(tL_message);
                        if (z6) {
                            boolean z22 = (updates.out || !wp7Var.J5(s, updates.user_id)) ? false : z10;
                            if (z22) {
                                wp7Var.I5();
                            }
                            f91 f91Var = new f91((byte) 7, j14, (m28) this, (Object) s, z22);
                            wp7Var = this;
                            s = s;
                            an.h3(f91Var);
                        } else {
                            boolean J5 = wp7Var.J5(s, -updates.chat_id);
                            if (J5) {
                                wp7Var.I5();
                            }
                            wp7Var = this;
                            an.h3(new fi((Object) this, J5, (Object) updates, (Object) s, (byte) 29));
                        }
                        if (!hh7Var.k.out) {
                            wp7Var.getMessagesStorage().a.b(new dk7(wp7Var, s, (byte) 7));
                        }
                        wp7Var.getMessagesStorage().o1(arrayList9, false, true, false, 0, false, 0, 0L);
                    } else {
                        ms7 messagesStorage21 = wp7Var.getMessagesStorage();
                        messagesStorage21.J();
                        if (messagesStorage21.r != updates.pts) {
                            if (z31.a) {
                                StringBuilder sb4 = new StringBuilder("need get diff short message, pts: ");
                                ms7 messagesStorage22 = wp7Var.getMessagesStorage();
                                messagesStorage22.J();
                                sb4.append(messagesStorage22.r);
                                sb4.append(str);
                                sb4.append(updates.pts);
                                sb4.append(" count = ");
                                w50.q(updates.pts_count, sb4);
                            }
                            if (wp7Var.d2 || wp7Var.e1 == 0 || Math.abs(System.currentTimeMillis() - wp7Var.e1) <= j) {
                                if (wp7Var.e1 == 0) {
                                    wp7Var.e1 = System.currentTimeMillis();
                                }
                                if (z31.a) {
                                    lk4.b("add to queue");
                                }
                                arrayList.add(updates);
                            } else {
                                i4 = 1;
                            }
                        }
                    }
                    i4 = 0;
                } else {
                    i4 = 1;
                }
                z11 = false;
                arrayList2 = null;
                wp7Var.getSecretChatHelper().m();
                if (!z) {
                }
                if (z11) {
                }
                if (z9) {
                }
                ms7 messagesStorage152 = wp7Var.getMessagesStorage();
                ms7 messagesStorage162 = wp7Var.getMessagesStorage();
                messagesStorage162.J();
                int i162 = messagesStorage162.w;
                ms7 messagesStorage172 = wp7Var.getMessagesStorage();
                messagesStorage172.J();
                int i172 = messagesStorage172.r;
                ms7 messagesStorage182 = wp7Var.getMessagesStorage();
                messagesStorage182.J();
                int i182 = messagesStorage182.n;
                ms7 messagesStorage192 = wp7Var.getMessagesStorage();
                messagesStorage192.J();
                messagesStorage152.F1(i162, i172, i182, messagesStorage192.s);
            }
            user = null;
            chat = null;
            z2 = false;
            j3 = updates.via_bot_id;
            if (j3 == 0) {
            }
            z4 = updates instanceof TLRPC.TL_updateShortMessage;
            if (z4) {
            }
            if (!z8) {
                i = 0;
                while (true) {
                    if (i < updates.entities.size()) {
                    }
                    i++;
                }
            }
            if (updates.out) {
            }
            z9 = false;
            if (z8) {
            }
            z11 = false;
            arrayList2 = null;
            wp7Var.getSecretChatHelper().m();
            if (!z) {
            }
            if (z11) {
            }
            if (z9) {
            }
            ms7 messagesStorage1522 = wp7Var.getMessagesStorage();
            ms7 messagesStorage1622 = wp7Var.getMessagesStorage();
            messagesStorage1622.J();
            int i1622 = messagesStorage1622.w;
            ms7 messagesStorage1722 = wp7Var.getMessagesStorage();
            messagesStorage1722.J();
            int i1722 = messagesStorage1722.r;
            ms7 messagesStorage1822 = wp7Var.getMessagesStorage();
            messagesStorage1822.J();
            int i1822 = messagesStorage1822.n;
            ms7 messagesStorage1922 = wp7Var.getMessagesStorage();
            messagesStorage1922.J();
            messagesStorage1522.F1(i1622, i1722, i1822, messagesStorage1922.s);
        }
        ArrayList arrayList10 = new ArrayList();
        arrayList10.add(updates.update);
        wp7Var.e4(arrayList10, null, null, false, updates.date);
        z11 = false;
        i4 = 0;
        arrayList2 = null;
        dv6Var = dv6Var4;
        z9 = false;
        wp7Var.getSecretChatHelper().m();
        if (!z) {
        }
        if (z11) {
        }
        if (z9) {
        }
        ms7 messagesStorage15222 = wp7Var.getMessagesStorage();
        ms7 messagesStorage16222 = wp7Var.getMessagesStorage();
        messagesStorage16222.J();
        int i16222 = messagesStorage16222.w;
        ms7 messagesStorage17222 = wp7Var.getMessagesStorage();
        messagesStorage17222.J();
        int i17222 = messagesStorage17222.r;
        ms7 messagesStorage18222 = wp7Var.getMessagesStorage();
        messagesStorage18222.J();
        int i18222 = messagesStorage18222.n;
        ms7 messagesStorage19222 = wp7Var.getMessagesStorage();
        messagesStorage19222.J();
        messagesStorage15222.F1(i16222, i17222, i18222, messagesStorage19222.s);
    }

    public final void f5(long j, boolean z, boolean z2) {
        if (!z) {
            ArrayList arrayList = this.s0;
            if (!z2) {
                arrayList.remove(Long.valueOf(j));
                SparseArray sparseArray = (SparseArray) this.G0.f(j);
                if (sparseArray != null) {
                    int size = sparseArray.size();
                    for (int i = 0; i < size; i++) {
                        ((hh7) sparseArray.valueAt(i)).v0 = false;
                    }
                }
            } else if (arrayList.contains(Long.valueOf(j))) {
                return;
            } else {
                arrayList.add(Long.valueOf(j));
            }
        }
        Utilities.d.b(new xo1(this, z, z2, j, (byte) 3));
    }

    public final void g(TLRPC.Chat chat) {
        Long valueOf = Long.valueOf(chat.id);
        HashMap hashMap = this.h;
        TLRPC.Chat chat2 = (TLRPC.Chat) hashMap.get(valueOf);
        boolean z = chat.call_active;
        int i = q28.B2;
        if (z && chat.call_not_empty && chat.migrated_to == null && !xg2.r0(chat)) {
            if (chat2 == null) {
                hashMap.put(Long.valueOf(chat.id), chat);
                getNotificationCenter().k(i, new Object[0]);
                return;
            }
            return;
        }
        if (chat2 == null) {
            return;
        }
        hashMap.remove(Long.valueOf(chat.id));
        getNotificationCenter().k(i, new Object[0]);
    }

    public final void g0(long j, int i, long j2) {
        ms7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.K(new cr7(messagesStorage, i, j, j2, (byte) 5));
        y2d y2dVar = new y2d();
        y2dVar.peer = n1(j);
        y2dVar.participant = n1(j2);
        y2dVar.msg_id = i;
        getConnectionsManager().sendRequestTyped(y2dVar, new oc((byte) 0), new zk7(this, (byte) 6));
    }

    public final TLObject g2(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return (TLObject) this.e.get(str.toLowerCase());
    }

    public final void g3(Long l, y54 y54Var, int i) {
        HashSet hashSet = this.s1;
        if (y54Var == null && (hashSet.contains(l) || this.t1.contains(l))) {
            return;
        }
        hashSet.add(l);
        oxc oxcVar = new oxc();
        l.getClass();
        oxcVar.channel = k1(O0(l));
        oxcVar.filter = new TLRPC.TL_channelParticipantsRecent();
        oxcVar.offset = 0;
        oxcVar.limit = i;
        getConnectionsManager().sendRequest(oxcVar, new oi5(this, l, y54Var, (byte) 19));
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a3, code lost:
    
        if (r8.w < r7) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00eb, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00c3, code lost:
    
        if ((r7.r + r6.pts_count) == r6.pts) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00e9, code lost:
    
        if ((r6.updates.size() + r7.s) != r6.pts) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g4(int i, int i2) {
        ArrayList arrayList;
        boolean z;
        if (i == 0) {
            am6 am6Var = new am6(this, (byte) 23);
            arrayList = this.a1;
            Collections.sort(arrayList, am6Var);
        } else if (i == 1) {
            am6 am6Var2 = new am6((byte) 24);
            arrayList = this.b1;
            Collections.sort(arrayList, am6Var2);
        } else if (i == 2) {
            am6 am6Var3 = new am6((byte) 25);
            arrayList = this.c1;
            Collections.sort(arrayList, am6Var3);
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            if (i2 == 2) {
                TLRPC.Updates updates = (TLRPC.Updates) arrayList.get(0);
                if (i == 0) {
                    getMessagesStorage().Q1(updates instanceof TLRPC.TL_updatesCombined ? updates.seq_start : updates.seq);
                } else if (i == 1) {
                    getMessagesStorage().O1(updates.pts);
                } else {
                    getMessagesStorage().P1(updates.pts);
                }
            }
            boolean z2 = false;
            while (arrayList.size() > 0) {
                TLRPC.Updates updates2 = (TLRPC.Updates) arrayList.get(0);
                if (i == 0) {
                    int i3 = updates2 instanceof TLRPC.TL_updatesCombined ? updates2.seq_start : updates2.seq;
                    ms7 messagesStorage = getMessagesStorage();
                    messagesStorage.J();
                    if (messagesStorage.w + 1 != i3) {
                        ms7 messagesStorage2 = getMessagesStorage();
                        messagesStorage2.J();
                        if (messagesStorage2.w != i3) {
                            ms7 messagesStorage3 = getMessagesStorage();
                            messagesStorage3.J();
                        }
                    }
                    z = false;
                } else if (i == 1) {
                    int i4 = updates2.pts;
                    ms7 messagesStorage4 = getMessagesStorage();
                    messagesStorage4.J();
                    if (i4 > messagesStorage4.r) {
                        ms7 messagesStorage5 = getMessagesStorage();
                        messagesStorage5.J();
                    }
                    z = 2;
                } else {
                    if (i == 2) {
                        int i5 = updates2.pts;
                        ms7 messagesStorage6 = getMessagesStorage();
                        messagesStorage6.J();
                        if (i5 > messagesStorage6.s) {
                            ms7 messagesStorage7 = getMessagesStorage();
                            messagesStorage7.J();
                        }
                        z = 2;
                    }
                    z = false;
                }
                if (!z) {
                    f4(updates2, true);
                    arrayList.remove(0);
                    z2 = true;
                } else {
                    if (z) {
                        if (a2(i) == 0 || (!z2 && Math.abs(System.currentTimeMillis() - a2(i)) > 1500)) {
                            if (z31.a) {
                                lk4.b("HOLE IN UPDATES QUEUE - getDifference");
                            }
                            j5(i, 0L);
                            arrayList.clear();
                            Z0();
                            return;
                        }
                        if (z31.a) {
                            lk4.b("HOLE IN UPDATES QUEUE - will wait more time");
                        }
                        if (z2) {
                            j5(i, System.currentTimeMillis());
                            return;
                        }
                        return;
                    }
                    arrayList.remove(0);
                }
            }
            arrayList.clear();
            if (z31.a) {
                lk4.b("UPDATES QUEUE PROCEED - OK");
            }
        }
        j5(i, 0L);
    }

    public final void g5(long j, boolean z, boolean z2) {
        ArrayList arrayList = z ? this.u0 : this.t0;
        if (!z2) {
            arrayList.remove(Long.valueOf(j));
        } else {
            if (arrayList.contains(Long.valueOf(j))) {
                return;
            }
            arrayList.add(Long.valueOf(j));
        }
    }

    public final void h() {
        TLRPC.TL_userForeign_old2 tL_userForeign_old2 = new TLRPC.TL_userForeign_old2();
        tL_userForeign_old2.phone = "333";
        tL_userForeign_old2.id = 333000L;
        tL_userForeign_old2.first_name = "Telegram";
        tL_userForeign_old2.last_name = "";
        tL_userForeign_old2.status = null;
        tL_userForeign_old2.photo = new TLRPC.TL_userProfilePhotoEmpty();
        p4(tL_userForeign_old2, true, false);
        TLRPC.TL_userForeign_old2 tL_userForeign_old22 = new TLRPC.TL_userForeign_old2();
        tL_userForeign_old22.phone = "42777";
        tL_userForeign_old22.id = 777000L;
        tL_userForeign_old22.verified = true;
        tL_userForeign_old22.first_name = "Telegram";
        tL_userForeign_old22.last_name = "Notifications";
        tL_userForeign_old22.status = null;
        tL_userForeign_old22.photo = new TLRPC.TL_userProfilePhotoEmpty();
        p4(tL_userForeign_old22, true, false);
    }

    public final void h0(long j, int i, TLRPC.InputPeer inputPeer) {
        long m = cm3.m(inputPeer);
        int[] iArr = {i};
        ig2 ig2Var = new ig2(this, m, j, inputPeer, i, iArr);
        if (iArr[0] > 0 || m != 0) {
            ig2Var.run();
            return;
        }
        ms7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new xo6((Object) messagesStorage, j, (Object) new mw1(iArr, ig2Var, (byte) 1), (byte) 19));
    }

    public final void h3() {
        if (d3b.n(this.currentAccount).a || this.f2) {
            return;
        }
        this.f2 = true;
        getConnectionsManager().sendRequest(new zhd(), new ak7(this, (byte) 21));
    }

    public final void h4(TLRPC.Chat chat, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        if (chat != null) {
            Long valueOf = Long.valueOf(chat.id);
            ConcurrentHashMap concurrentHashMap = this.b;
            TLRPC.Chat chat2 = (TLRPC.Chat) concurrentHashMap.get(valueOf);
            if (chat2 != chat) {
                ConcurrentHashMap concurrentHashMap2 = this.e;
                if (chat2 != null && !TextUtils.isEmpty(chat2.username)) {
                    concurrentHashMap2.remove(chat2.username.toLowerCase());
                }
                if (chat2 != null && chat2.usernames != null) {
                    for (int i5 = 0; i5 < chat2.usernames.size(); i5++) {
                        uec uecVar = chat2.usernames.get(i5);
                        if (uecVar != null && !TextUtils.isEmpty(uecVar.username)) {
                            concurrentHashMap2.remove(uecVar.username.toLowerCase());
                        }
                    }
                }
                if (!TextUtils.isEmpty(chat.username)) {
                    concurrentHashMap2.put(chat.username.toLowerCase(), chat);
                }
                if (chat.usernames != null) {
                    for (int i6 = 0; i6 < chat.usernames.size(); i6++) {
                        uec uecVar2 = chat.usernames.get(i6);
                        if (uecVar2 != null && !TextUtils.isEmpty(uecVar2.username) && uecVar2.active) {
                            concurrentHashMap2.put(uecVar2.username.toLowerCase(), chat);
                        }
                    }
                }
                E5(-chat.id, chat.emoji_status);
                if (chat2 != null && chat2.access_hash == 0) {
                    long j = chat.fromMessageDialogId;
                    if (j != 0 && (i4 = chat.fromMessageId) != 0) {
                        chat2.fromMessageDialogId = j;
                        chat2.fromMessageId = i4;
                    }
                }
                byte b = 3;
                byte b2 = 2;
                byte b3 = 4;
                if (!chat.min) {
                    if (!z) {
                        if (chat2 != null) {
                            if (chat.version != chat2.version) {
                                this.u1.delete(chat.id);
                            }
                            int i7 = chat2.participants_count;
                            if (i7 != 0 && chat.participants_count == 0) {
                                chat.participants_count = i7;
                                chat.flags |= 131072;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = chat2.banned_rights;
                            int i8 = tL_chatBannedRights != null ? tL_chatBannedRights.flags : 0;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = chat.banned_rights;
                            int i9 = tL_chatBannedRights2 != null ? tL_chatBannedRights2.flags : 0;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = chat2.default_banned_rights;
                            int i10 = tL_chatBannedRights3 != null ? tL_chatBannedRights3.flags : 0;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights4 = chat.default_banned_rights;
                            int i11 = tL_chatBannedRights4 != null ? tL_chatBannedRights4.flags : 0;
                            chat2.default_banned_rights = tL_chatBannedRights4;
                            int i12 = chat2.flags;
                            if (tL_chatBannedRights4 == null) {
                                i2 = i12 & (-262145);
                                chat2.flags = i2;
                            } else {
                                i2 = i12 | 262144;
                                chat2.flags = i2;
                            }
                            chat2.banned_rights = tL_chatBannedRights2;
                            if (tL_chatBannedRights2 == null) {
                                i3 = i2 & (-32769);
                                chat2.flags = i3;
                            } else {
                                i3 = i2 | 32768;
                                chat2.flags = i3;
                            }
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = chat.admin_rights;
                            chat2.admin_rights = tL_chatAdminRights;
                            if (tL_chatAdminRights == null) {
                                chat2.flags = i3 & (-16385);
                            } else {
                                chat2.flags = i3 | TLObject.FLAG_14;
                            }
                            if (chat.stories_hidden_min) {
                                chat.stories_hidden = chat2.stories_hidden;
                            }
                            if (i8 != i9 || i10 != i11) {
                                an.h3(new gm7(this, chat, b2));
                            }
                        }
                        concurrentHashMap.put(Long.valueOf(chat.id), chat);
                    } else if (chat2 == null) {
                        concurrentHashMap.put(Long.valueOf(chat.id), chat);
                    } else if (chat2.min) {
                        chat.title = chat2.title;
                        chat.photo = chat2.photo;
                        chat.broadcast = chat2.broadcast;
                        chat.verified = chat2.verified;
                        chat.megagroup = chat2.megagroup;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights5 = chat2.default_banned_rights;
                        if (tL_chatBannedRights5 != null) {
                            chat.default_banned_rights = tL_chatBannedRights5;
                            chat.flags |= 262144;
                        }
                        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = chat2.admin_rights;
                        if (tL_chatAdminRights2 != null) {
                            chat.admin_rights = tL_chatAdminRights2;
                            chat.flags |= TLObject.FLAG_14;
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights6 = chat2.banned_rights;
                        if (tL_chatBannedRights6 != null) {
                            chat.banned_rights = tL_chatBannedRights6;
                            chat.flags |= 32768;
                        }
                        String str = chat2.username;
                        if (str != null) {
                            chat.username = str;
                            i = chat.flags | 64;
                            chat.flags = i;
                        } else {
                            i = chat.flags & (-65);
                            chat.flags = i;
                            chat.username = null;
                        }
                        int i13 = chat2.participants_count;
                        if (i13 != 0 && chat.participants_count == 0) {
                            chat.participants_count = i13;
                            chat.flags = i | 131072;
                        }
                        concurrentHashMap.put(Long.valueOf(chat.id), chat);
                    }
                    f(chat);
                } else if (chat2 == null) {
                    concurrentHashMap.put(Long.valueOf(chat.id), chat);
                    f(chat);
                } else if (!z) {
                    LruCache lruCache = e2().b;
                    String str2 = chat2.username;
                    if (str2 != null && !TextUtils.equals(str2, chat.username)) {
                        lruCache.remove(chat2.username);
                        String str3 = chat.username;
                        if (str3 != null) {
                            lruCache.put(str3, new lee(-chat.id));
                        }
                    }
                    chat2.title = chat.title;
                    chat2.photo = chat.photo;
                    chat2.broadcast = chat.broadcast;
                    chat2.verified = chat.verified;
                    chat2.megagroup = chat.megagroup;
                    chat2.call_not_empty = chat.call_not_empty;
                    chat2.call_active = chat.call_active;
                    chat2.monoforum = chat.monoforum;
                    chat2.broadcast_messages_allowed = chat.broadcast_messages_allowed;
                    if ((chat.flags2 & 262144) != 0) {
                        chat2.linked_monoforum_id = chat.linked_monoforum_id;
                        chat2.flags2 |= 262144;
                    }
                    TLRPC.TL_chatBannedRights tL_chatBannedRights7 = chat.default_banned_rights;
                    if (tL_chatBannedRights7 != null) {
                        chat2.default_banned_rights = tL_chatBannedRights7;
                        chat2.flags |= 262144;
                    }
                    TLRPC.TL_chatAdminRights tL_chatAdminRights3 = chat.admin_rights;
                    if (tL_chatAdminRights3 != null) {
                        chat2.admin_rights = tL_chatAdminRights3;
                        chat2.flags |= TLObject.FLAG_14;
                    }
                    TLRPC.TL_chatBannedRights tL_chatBannedRights8 = chat.banned_rights;
                    if (tL_chatBannedRights8 != null) {
                        chat2.banned_rights = tL_chatBannedRights8;
                        chat2.flags |= 32768;
                    }
                    String str4 = chat.username;
                    if (str4 != null) {
                        chat2.username = str4;
                        chat2.flags |= 64;
                    } else {
                        chat2.flags &= -65;
                        chat2.username = null;
                    }
                    int i14 = chat.participants_count;
                    if (i14 != 0) {
                        chat2.participants_count = i14;
                    }
                    f(chat2);
                    boolean z2 = chat2.forum;
                    boolean z3 = chat.forum;
                    if (z2 != z3) {
                        chat2.forum = z3;
                        int i15 = chat2.flags;
                        if (z3) {
                            chat2.flags = i15 | TLObject.FLAG_30;
                        } else {
                            chat2.flags = i15 & (-1073741825);
                        }
                        getNotificationCenter().k(q28.A5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                    }
                }
                if (chat2 != null && chat2.forum != chat.forum) {
                    an.h3(new gm7(this, chat, b));
                }
                if (chat2 != null && chat2.collapsed_in_dialogs != chat.collapsed_in_dialogs) {
                    an.h3(new gm7(this, chat, b3));
                }
                if (chat instanceof TLRPC.TL_community) {
                    long j2 = chat.id;
                    if (P0(j2) == null) {
                        getMessagesStorage().I0(j2, false, null, false, false, 0);
                        j3(0, j2, false);
                    }
                }
            }
        }
    }

    public final void h5(long j, TLRPC.User user, TLRPC.Chat chat, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar, a31 a31Var) {
        if ((user == null && chat == null) || tL_chatBannedRights == null) {
            return;
        }
        zwc zwcVar = new zwc();
        zwcVar.channel = j1(j);
        if (user != null) {
            zwcVar.participant = r1(user);
        } else {
            zwcVar.participant = p1(chat);
        }
        zwcVar.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequest(zwcVar, new ni5(this, j, a31Var, eVar, zwcVar, z));
    }

    public final void i(ArrayList arrayList, long j) {
        int i;
        dv6 dv6Var = this.G0;
        SparseArray sparseArray = (SparseArray) dv6Var.f(j);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            dv6Var.k(j, sparseArray);
            this.H0++;
        }
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((hh7) sparseArray.valueAt(i2)).v0 = false;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        int size2 = arrayList.size();
        int i3 = Integer.MAX_VALUE;
        boolean z = false;
        for (int i4 = 0; i4 < size2; i4++) {
            hh7 hh7Var = (hh7) arrayList.get(i4);
            if (hh7Var.D == 17) {
                TLRPC.MessageMedia messageMedia = hh7Var.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                    TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) messageMedia).poll;
                    if (!poll.closed && (i = poll.close_date) != 0) {
                        if (i <= currentTime) {
                            z = true;
                        } else {
                            i3 = Math.min(i3, i - currentTime);
                        }
                    }
                    int i1 = hh7Var.i1();
                    hh7 hh7Var2 = (hh7) sparseArray.get(i1);
                    if (hh7Var2 != null) {
                        hh7Var2.v0 = true;
                    } else {
                        sparseArray.put(i1, hh7Var);
                    }
                }
            }
        }
        if (z) {
            this.I0 = 0L;
        } else if (i3 < 5) {
            this.I0 = Math.min(this.I0, System.currentTimeMillis() - ((5 - i3) * 1000));
        }
    }

    public final void i0(TLRPC.Chat chat, TLRPC.User user, TLRPC.Chat chat2) {
        U(-chat.id, user != null ? user.id : chat2 != null ? chat2.id : 0L);
    }

    public final vg2 i1(long j, boolean z, oe6 oe6Var) {
        TLRPC.InputGroupCall inputGroupCall;
        TLRPC.ChatFull P0 = P0(j);
        if (P0 == null || (inputGroupCall = P0.call) == null) {
            return null;
        }
        vg2 vg2Var = (vg2) this.i1.f(inputGroupCall.id);
        if (vg2Var == null && z) {
            Long valueOf = Long.valueOf(j);
            HashSet hashSet = this.r1;
            if (!hashSet.contains(valueOf)) {
                hashSet.add(Long.valueOf(j));
                if (P0.call != null) {
                    qed qedVar = new qed();
                    qedVar.call = P0.call;
                    qedVar.limit = 20;
                    getConnectionsManager().sendRequest(qedVar, new kl7((Object) this, j, (Object) oe6Var, (byte) 11));
                }
            }
        }
        if (vg2Var == null || !(vg2Var.b instanceof TLRPC.TL_groupCallDiscarded)) {
            return vg2Var;
        }
        return null;
    }

    public final void i3(int i, int i2, int i3, boolean z, tk7 tk7Var) {
        long j;
        TLRPC.InputPeer tL_inputPeerChat;
        dv6 dv6Var;
        int m;
        SparseBooleanArray sparseBooleanArray = this.Y1;
        if (sparseBooleanArray.get(i) || this.j2) {
            return;
        }
        sparseBooleanArray.put(i, true);
        int i4 = q28.r;
        getNotificationCenter().k(i4, new Object[0]);
        if (z31.a) {
            StringBuilder p = rw2.p("folderId = ", i, " load cacheOffset = ", i2, " count = ");
            p.append(i3);
            p.append(" cache = ");
            p.append(z);
            lk4.b(p.toString());
        }
        long[] jArr = null;
        if (z) {
            ms7 messagesStorage = getMessagesStorage();
            int i5 = i2 == 0 ? 0 : this.X1.get(i, 0);
            boolean z2 = i == 0 && i2 == 0;
            if (z2 && (m = (dv6Var = messagesStorage.getMediaDataController().x1).m()) > 0) {
                jArr = new long[m];
                for (int i6 = 0; i6 < m; i6++) {
                    if (((dv6) dv6Var.n(i6)).f(0L) != null) {
                        jArr[i6] = dv6Var.j(i6);
                    }
                }
            }
            messagesStorage.a.b(new jq7(messagesStorage, i, i5, i3, jArr, z2));
            return;
        }
        q4d q4dVar = new q4d();
        q4dVar.limit = i3;
        q4dVar.exclude_pinned = true;
        if (i != 0) {
            q4dVar.flags |= 2;
            q4dVar.folder_id = i;
        }
        long[] g = getUserConfig().g(i);
        long j2 = g[0];
        if (j2 == -1) {
            ArrayList Y0 = Y0(i);
            int size = Y0.size() - 1;
            while (true) {
                if (size < 0) {
                    q4dVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    break;
                }
                TLRPC.Dialog dialog = (TLRPC.Dialog) Y0.get(size);
                if (!dialog.pinned && !cm3.B(dialog.id) && dialog.top_message > 0) {
                    ArrayList arrayList = (ArrayList) this.X.f(dialog.id);
                    hh7 hh7Var = null;
                    if (arrayList != null) {
                        for (int i7 = 0; i7 < arrayList.size(); i7++) {
                            hh7 hh7Var2 = (hh7) arrayList.get(i7);
                            if (hh7Var2 != null && (hh7Var == null || hh7Var2.i1() > hh7Var.i1())) {
                                hh7Var = (hh7) arrayList.get(i7);
                            }
                        }
                    }
                    if (hh7Var != null && hh7Var.i1() > 0) {
                        TLRPC.Message message = hh7Var.k;
                        q4dVar.offset_date = message.date;
                        q4dVar.offset_id = message.id;
                        TLRPC.Peer peer = message.peer_id;
                        long j3 = peer.channel_id;
                        if (j3 == 0) {
                            j3 = peer.chat_id;
                            if (j3 == 0) {
                                j = peer.user_id;
                                q4dVar.offset_peer = n1(j);
                            }
                        }
                        j = -j3;
                        q4dVar.offset_peer = n1(j);
                    }
                }
                size--;
            }
        } else {
            if (j2 == 2147483647L) {
                this.Z1.put(i, true);
                this.a2.put(i, true);
                sparseBooleanArray.put(i, false);
                getNotificationCenter().k(i4, new Object[0]);
                return;
            }
            int i8 = (int) j2;
            q4dVar.offset_id = i8;
            q4dVar.offset_date = (int) g[1];
            if (i8 == 0) {
                q4dVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                if (g[4] != 0) {
                    tL_inputPeerChat = new TLRPC.TL_inputPeerChannel();
                    q4dVar.offset_peer = tL_inputPeerChat;
                    tL_inputPeerChat.channel_id = g[4];
                } else if (g[2] != 0) {
                    TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                    q4dVar.offset_peer = tL_inputPeerUser;
                    tL_inputPeerUser.user_id = g[2];
                    tL_inputPeerChat = tL_inputPeerUser;
                } else {
                    tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                    q4dVar.offset_peer = tL_inputPeerChat;
                    tL_inputPeerChat.chat_id = g[3];
                }
                tL_inputPeerChat.access_hash = g[5];
            }
        }
        getConnectionsManager().sendRequest(q4dVar, new hm7(this, i, i3, tk7Var, (byte) 0));
    }

    public final void i4(TLRPC.ChatFull chatFull) {
        this.h1.k(chatFull.id, chatFull);
        this.o4.O(-chatFull.id);
    }

    public final void i5(boolean z) {
        if (this.V3 != z) {
            SharedPreferences.Editor edit = this.d4.edit();
            this.V3 = z;
            edit.putBoolean("savedViewAsChats", z).apply();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(final long j, final TLRPC.User user, int i, String str, final e eVar, final boolean z, final Runnable runnable, final ip7 ip7Var, final ege egeVar, boolean z2) {
        final boolean z3;
        d2d d2dVar;
        if (user == null) {
            if (ip7Var != null) {
                ip7Var.b(null);
            }
            if (egeVar != null) {
                egeVar.a(null);
                return;
            }
            return;
        }
        final TLRPC.Chat O0 = O0(Long.valueOf(j));
        final boolean T = xg2.T(O0);
        final boolean z4 = T && O0.megagroup;
        final TLRPC.InputUser u1 = u1(user);
        if (str != null && (!T || z4)) {
            gad gadVar = new gad();
            gadVar.bot = u1;
            if (T) {
                gadVar.peer = n1(-j);
            } else {
                TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                gadVar.peer = tL_inputPeerChat;
                tL_inputPeerChat.chat_id = j;
            }
            gadVar.start_param = str;
            gadVar.random_id = Utilities.b.nextLong();
            z3 = z2;
            d2dVar = gadVar;
        } else if (!T) {
            z3 = z2;
            d2d d2dVar2 = new d2d();
            d2dVar2.chat_id = j;
            d2dVar2.fwd_limit = i;
            d2dVar2.user_id = u1;
            d2dVar = d2dVar2;
        } else if (u1 instanceof TLRPC.TL_inputUserSelf) {
            Long valueOf = Long.valueOf(j);
            ArrayList arrayList = this.n;
            if (arrayList.contains(valueOf)) {
                if (ip7Var != null) {
                    ip7Var.b(null);
                    return;
                }
                return;
            } else {
                rxc rxcVar = new rxc();
                rxcVar.channel = j1(j);
                z3 = z2;
                rxcVar.for_news = z3;
                arrayList.add(Long.valueOf(j));
                d2dVar = rxcVar;
            }
        } else {
            z3 = z2;
            qxc qxcVar = new qxc();
            qxcVar.channel = j1(j);
            qxcVar.users.add(u1);
            d2dVar = qxcVar;
        }
        final d2d d2dVar3 = d2dVar;
        getConnectionsManager().sendRequest(d2dVar3, new RequestDelegate() { // from class: ql7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                TLRPC.Updates updates;
                boolean z6;
                TLRPC.User user2;
                wp7 wp7Var;
                e eVar2;
                wp7 wp7Var2 = wp7.this;
                boolean z7 = T;
                TLRPC.InputUser inputUser = u1;
                long j2 = j;
                if (z7 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    an.h3(new mk7(wp7Var2, j2, (byte) 10));
                }
                ege egeVar2 = egeVar;
                Runnable runnable2 = runnable;
                TLRPC.User user3 = user;
                if (tL_error != null) {
                    if ("JOIN_GUARD_TIMEOUT".equals(tL_error.text)) {
                        an.h3(new md7(egeVar2, runnable2, (byte) 20));
                        return;
                    }
                    if ("PRIVACY_PREMIUM_REQUIRED".equals(tL_error.text)) {
                        clc clcVar = new clc();
                        clcVar.updates = new TLRPC.TL_updates();
                        s4c s4cVar = new s4c();
                        s4cVar.user_id = user3.id;
                        s4cVar.premium_would_allow_invite = true;
                        s4cVar.premium_required_for_pm = true;
                        clcVar.missing_invitees.add(s4cVar);
                        an.h3(new dn7(wp7Var2, egeVar2, clcVar, j2, (byte) 0));
                        return;
                    }
                    an.h3(new eq0(egeVar2, (byte) 10));
                    if ("USER_ALREADY_PARTICIPANT".equals(tL_error.text) && z) {
                        if (runnable2 != null) {
                            an.h3(runnable2);
                            return;
                        }
                        return;
                    }
                    ip7 ip7Var2 = ip7Var;
                    e eVar3 = eVar;
                    TLMethod tLMethod = d2dVar3;
                    boolean z8 = z4;
                    if (ip7Var2 != null) {
                        s37 s37Var = new s37(wp7Var2, ip7Var2, tL_error, eVar3, tLMethod, z7, z8);
                        wp7Var = wp7Var2;
                        eVar2 = eVar3;
                        an.h3(s37Var);
                    } else {
                        wp7Var = wp7Var2;
                        eVar2 = eVar3;
                    }
                    an.h3(new en7(wp7Var, ip7Var2, tL_error, eVar2, tLMethod, z7, z8, inputUser, (byte) 0));
                    return;
                }
                clc clcVar2 = null;
                if (tLObject instanceof wjc) {
                    updates = ((wjc) tLObject).updates;
                } else {
                    if (tLObject instanceof xjc) {
                        an.h3(new yi2(wp7Var2, (xjc) tLObject, j2, (byte) 3));
                        return;
                    }
                    if (tLObject instanceof clc) {
                        clcVar2 = (clc) tLObject;
                        updates = clcVar2.updates;
                    } else {
                        if (!(tLObject instanceof TLRPC.Updates)) {
                            lk4.d("unexpected " + tLObject + " in addUserToChat");
                            an.h3(new eq0(egeVar2, (byte) 11));
                            return;
                        }
                        updates = (TLRPC.Updates) tLObject;
                    }
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= updates.updates.size()) {
                        z6 = false;
                        break;
                    }
                    p8c p8cVar = updates.updates.get(i2);
                    if ((p8cVar instanceof tbc) && (((tbc) p8cVar).message.action instanceof TLRPC.TL_messageActionChatAddUser)) {
                        z6 = true;
                        break;
                    }
                    i2++;
                }
                wp7Var2.f4(updates, false);
                if (clcVar2 != null && !clcVar2.missing_invitees.isEmpty()) {
                    an.h3(new fn7((Object) wp7Var2, (Object) updates, (Object) egeVar2, (Object) clcVar2, j2, (byte) 0));
                    return;
                }
                TLRPC.Updates updates2 = updates;
                if (z7) {
                    if (!z3 && !z6 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                        wp7Var2.C0(j2, true);
                    }
                    an.i3(new mk7(wp7Var2, j2, (byte) 13), 1000L);
                }
                if (z7 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    an.h3(new mk7(wp7Var2, j2, (byte) 11));
                    user2 = user3;
                    wp7Var2.getMessagesStorage().X1(-j2, j2, new ArrayList(), null);
                } else {
                    user2 = user3;
                }
                if (runnable2 != null) {
                    an.h3(new cn7(wp7Var2, updates2, runnable2, (byte) 0));
                }
                if (egeVar2 != null) {
                    an.h3(new eq0(egeVar2, (byte) 9));
                }
                if (nee.D(user2) && !xg2.V(O0) && z6) {
                    an.h3(new mk7(wp7Var2, j2, (byte) 12));
                }
            }
        });
    }

    public final void j0(TLRPC.Chat chat, TLRPC.User user, TLRPC.Chat chat2, int i) {
        long j = user != null ? user.id : chat2 != null ? chat2.id : 0L;
        if (i == 0) {
            ms7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new pq7(messagesStorage, -chat.id, j, (byte) 3));
        }
        xwc xwcVar = new xwc();
        xwcVar.channel = k1(chat);
        xwcVar.participant = user != null ? r1(user) : p1(chat2);
        getConnectionsManager().sendRequest(xwcVar, new rw0((Object) this, (Object) chat, (Object) user, (Object) chat2, (byte) 11));
    }

    public final TLRPC.InputChannel j1(long j) {
        return k1(O0(Long.valueOf(j)));
    }

    public final void j2(long j, TLRPC.User user, TLRPC.Chat chat) {
        if (user == null && chat == null) {
            return;
        }
        SharedPreferences.Editor edit = this.c4.edit();
        edit.putInt("dialog_bar_vis3" + j, 3);
        edit.remove("dialog_bar_invite" + j);
        edit.commit();
        if (cm3.B(j)) {
            return;
        }
        m7d m7dVar = new m7d();
        if (user != null) {
            m7dVar.peer = n1(user.id);
        } else {
            m7dVar.peer = n1(-chat.id);
        }
        getConnectionsManager().sendRequest(m7dVar, new bj2((byte) 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (r10.V.get(java.lang.Long.valueOf(r2)) == null) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j3(final int i, final long j, boolean z) {
        k5d k5dVar;
        boolean z2 = this.u1.get(j, 0L) > 0;
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = this.q1;
        if (hashSet.contains(valueOf)) {
            return;
        }
        if (z || !z2) {
            hashSet.add(Long.valueOf(j));
            final long j2 = -j;
            final TLRPC.Chat O0 = O0(Long.valueOf(j));
            if (xg2.T(O0)) {
                kxc kxcVar = new kxc();
                kxcVar.channel = k1(O0);
                f3(j, !z2);
                k5dVar = kxcVar;
            } else {
                k5d k5dVar2 = new k5d();
                k5dVar2.chat_id = j;
                if (this.U.get(Long.valueOf(j2)) != null) {
                    k5dVar = k5dVar2;
                }
                t4(null, j2);
                k5dVar = k5dVar2;
            }
            int sendRequest = getConnectionsManager().sendRequest(k5dVar, new RequestDelegate() { // from class: rn7
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    wp7 wp7Var = wp7.this;
                    ConcurrentHashMap concurrentHashMap = wp7Var.V;
                    ConcurrentHashMap concurrentHashMap2 = wp7Var.U;
                    long j3 = j;
                    if (tL_error != null) {
                        an.h3(new yl7(wp7Var, tL_error, j3, (byte) 1));
                        return;
                    }
                    tjc tjcVar = (tjc) tLObject;
                    wp7Var.getMessagesStorage().r1(tjcVar.users, tjcVar.chats, true, true);
                    wp7Var.getMessagesStorage().T1(tjcVar.full_chat, false);
                    nob S1 = wp7Var.S1();
                    TL_stories.PeerStories peerStories = tjcVar.full_chat.stories;
                    long j4 = j2;
                    S1.p0(j4, peerStories);
                    ej2.e(wp7Var.currentAccount).p(-j3, tjcVar.full_chat.wallpaper);
                    if (xg2.T(O0)) {
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(j4));
                        if (num == null) {
                            num = Integer.valueOf(wp7Var.getMessagesStorage().V(j4, false));
                        }
                        concurrentHashMap2.put(Long.valueOf(j4), Integer.valueOf(Math.max(tjcVar.full_chat.read_inbox_max_id, num.intValue())));
                        if (tjcVar.full_chat.read_inbox_max_id > num.intValue()) {
                            ArrayList arrayList = new ArrayList();
                            wcc wccVar = new wcc();
                            wccVar.channel_id = j3;
                            TLRPC.ChatFull chatFull = tjcVar.full_chat;
                            wccVar.max_id = chatFull.read_inbox_max_id;
                            wccVar.still_unread_count = chatFull.unread_count;
                            arrayList.add(wccVar);
                            wp7Var.e4(arrayList, null, null, false, 0);
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(j4));
                        if (num2 == null) {
                            num2 = Integer.valueOf(wp7Var.getMessagesStorage().V(j4, true));
                        }
                        concurrentHashMap.put(Long.valueOf(j4), Integer.valueOf(Math.max(tjcVar.full_chat.read_outbox_max_id, num2.intValue())));
                        if (tjcVar.full_chat.read_outbox_max_id > num2.intValue()) {
                            ArrayList arrayList2 = new ArrayList();
                            xcc xccVar = new xcc();
                            xccVar.channel_id = j3;
                            xccVar.max_id = tjcVar.full_chat.read_outbox_max_id;
                            arrayList2.add(xccVar);
                            wp7Var.e4(arrayList2, null, null, false, 0);
                        }
                    }
                    an.h3(new jg2(wp7Var, j3, tjcVar, i, j4));
                }
            });
            if (i != 0) {
                getConnectionsManager().bindRequestToGuid(sendRequest, i);
            }
        }
    }

    public final void j4(ArrayList arrayList, boolean z) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            h4((TLRPC.Chat) arrayList.get(i), z);
        }
    }

    public final void j5(int i, long j) {
        if (i == 0) {
            this.d1 = j;
        } else if (i == 1) {
            this.e1 = j;
        } else if (i == 2) {
            this.f1 = j;
        }
    }

    public final void k(long j, TLRPC.User user, String str, e eVar, boolean z, Runnable runnable, ip7 ip7Var) {
        j(j, user, 0, str, eVar, z, runnable, ip7Var, null, false);
    }

    public final void k0(TLRPC.TL_inputPhoto tL_inputPhoto) {
        TLRPC.Photo photo;
        long e = getUserConfig().e();
        if (tL_inputPhoto != null) {
            sfd sfdVar = new sfd();
            sfdVar.id = new ArrayList<>();
            sfdVar.id.add(tL_inputPhoto);
            W0(e).e(tL_inputPhoto.id);
            getConnectionsManager().sendRequest(sfdVar, null);
            return;
        }
        fp7 W0 = W0(e);
        ArrayList arrayList = W0.b;
        if (arrayList.size() > 0 && (photo = (TLRPC.Photo) arrayList.get(0)) != null) {
            W0.e(photo.id);
        }
        ufd ufdVar = new ufd();
        ufdVar.id = new TLRPC.TL_inputPhotoEmpty();
        TLRPC.User b2 = b2(Long.valueOf(getUserConfig().e()));
        if (b2 == null) {
            b2 = getUserConfig().f();
        }
        if (b2 == null) {
            return;
        }
        if (b2.photo != null) {
            ms7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new pq7(messagesStorage, b2.id, b2.photo.photo_id, (byte) 0));
        }
        getNotificationCenter().k(q28.l0, new Object[0]);
        getNotificationCenter().k(2, Integer.valueOf(A5));
        getConnectionsManager().sendRequest(ufdVar, new pk7(this, e, (byte) 5));
    }

    public final void k2() {
        if (this.v2 == null) {
            return;
        }
        u1d u1dVar = new u1d();
        u1dVar.peer = n1(this.v2.id);
        getConnectionsManager().sendRequest(u1dVar, new bj2((byte) 0));
        Utilities.d.b(new dl7(this, (byte) 29));
        B4();
    }

    public final void k3(TLRPC.User user, int i, boolean z, ege egeVar) {
        if (user != null) {
            HashSet hashSet = this.m1;
            if (egeVar == null) {
                if (hashSet.contains(Long.valueOf(user.id))) {
                    return;
                }
                if (!z && this.n1.get(user.id) > 0) {
                    return;
                }
            }
            hashSet.add(Long.valueOf(user.id));
            hid hidVar = new hid();
            hidVar.id = u1(user);
            long j = user.id;
            if (this.U.get(Long.valueOf(j)) == null || this.V.get(Long.valueOf(j)) == null) {
                t4(null, j);
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(hidVar, new mo7(this, user, j, egeVar, i)), i);
        }
    }

    public final boolean k4(SharedPreferences.Editor editor, long j, boolean z) {
        if (j <= 0 || v2(j) == z) {
            return false;
        }
        if (z) {
            editor.putBoolean("dialog_bar_spam" + j, true);
        } else {
            editor.remove("dialog_bar_spam" + j);
        }
        return true;
    }

    public final void k5(final long j, final TLRPC.User user, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, final boolean z, final e eVar, boolean z2, boolean z3, String str2, final Runnable runnable, final ip7 ip7Var) {
        if (user == null || tL_chatAdminRights == null) {
            return;
        }
        final TLRPC.Chat O0 = O0(Long.valueOf(j));
        final boolean Y = xg2.Y(O0);
        if (xg2.T(O0)) {
            final ywc ywcVar = new ywc();
            ywcVar.channel = k1(O0);
            ywcVar.user_id = u1(user);
            ywcVar.admin_rights = tL_chatAdminRights;
            if (!TextUtils.isEmpty(str)) {
                ywcVar.rank = str;
            }
            RequestDelegate requestDelegate = new RequestDelegate() { // from class: zm7
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    wp7 wp7Var = wp7.this;
                    if (tL_error == null) {
                        wp7Var.f4((TLRPC.Updates) tLObject, false);
                        an.i3(new kn7(wp7Var, j, runnable, (byte) 1), 1000L);
                        return;
                    }
                    boolean equals = "USER_PRIVACY_RESTRICTED".equals(tL_error.text);
                    ip7 ip7Var2 = ip7Var;
                    if (equals) {
                        TLRPC.Chat chat = O0;
                        if (!xg2.Y(chat) && xg2.y(3, chat)) {
                            an.h3(new jn7((m28) wp7Var, (Object) user, (Object) chat, (Object) ip7Var2, tL_error, (byte) 1));
                            return;
                        }
                    }
                    an.h3(new nn7(wp7Var, tL_error, eVar, ywcVar, z, Y));
                    if (ip7Var2 != null) {
                        an.h3(new ln7(ip7Var2, tL_error, (byte) 1));
                    }
                }
            };
            if (user.bot || !z2) {
                getConnectionsManager().sendRequest(ywcVar, requestDelegate);
                return;
            } else {
                k(j, user, str2, eVar, true, new pt6((Object) this, (Object) ywcVar, (Object) requestDelegate, (byte) 28), ip7Var);
                return;
            }
        }
        k3d k3dVar = new k3d();
        k3dVar.chat_id = j;
        k3dVar.user_id = u1(user);
        boolean z4 = z3 || tL_chatAdminRights.change_info || tL_chatAdminRights.delete_messages || tL_chatAdminRights.ban_users || tL_chatAdminRights.invite_users || tL_chatAdminRights.pin_messages || tL_chatAdminRights.add_admins || tL_chatAdminRights.manage_call;
        k3dVar.is_admin = z4;
        vn3 vn3Var = new vn3(this, j, runnable, eVar, k3dVar, ip7Var);
        if (z4 || z2 || !TextUtils.isEmpty(str2)) {
            k(j, user, str2, eVar, true, new pt6((Object) this, (Object) k3dVar, (Object) vn3Var, (byte) 29), ip7Var);
        } else {
            getConnectionsManager().sendRequest(k3dVar, vn3Var);
        }
    }

    public final void l(TLRPC.Chat chat, e eVar, ArrayList arrayList, int i, fy2 fy2Var, fy2 fy2Var2, h98 h98Var) {
        int size = arrayList.size();
        int[] iArr = {0};
        clc clcVar = new clc();
        clcVar.updates = new TLRPC.TL_updates();
        TLRPC.Chat chat2 = chat;
        long j = chat2.id;
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.User user = (TLRPC.User) arrayList.get(i2);
            j(j, user, i, null, eVar, false, new md7(fy2Var, user, (byte) 24), new rt6(fy2Var2, user, (byte) 13), new xl7(this, clcVar, iArr, size, chat2, h98Var), false);
            p4(user, false, false);
            chat2 = chat;
        }
    }

    public final void l2(eqd eqdVar, dqd dqdVar, boolean z) {
        TLRPC.TL_theme tL_theme;
        String str;
        if (dqdVar != null) {
            tL_theme = dqdVar.r;
            str = dqdVar.o;
        } else {
            tL_theme = eqdVar.J;
            str = eqdVar.e;
        }
        byte b = 0;
        boolean z2 = dqdVar == null && eqdVar.h;
        boolean z3 = dqdVar != null ? dqdVar.q : eqdVar.n;
        wrc wrcVar = new wrc();
        wrcVar.dark = z;
        if (tL_theme != null) {
            wrcVar.format = "android";
            b4c b4cVar = new b4c();
            b4cVar.id = tL_theme.id;
            b4cVar.access_hash = tL_theme.access_hash;
            wrcVar.theme = b4cVar;
        }
        getConnectionsManager().sendRequest(wrcVar, new bj2(b));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        xrc xrcVar = new xrc();
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        tL_inputWallPaperSlug.slug = str;
        xrcVar.wallpaper = tL_inputWallPaperSlug;
        TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
        xrcVar.settings = tL_wallPaperSettings;
        tL_wallPaperSettings.blur = z2;
        tL_wallPaperSettings.motion = z3;
        getConnectionsManager().sendRequest(xrcVar, new bj2(b));
    }

    public final void l3(long j, long j2, boolean z, int i, int i2, int i3, boolean z2, int i4, int i5, int i6, int i7, long j3, int i8, int i9, boolean z3) {
        m3(j, j2, z, i, i2, i3, z2, i4, i5, i6, 0, i7, j3, i9, j3 != 0 ? i8 : 0, 0, 0, false, 0, true, true, z3, null, 0L);
    }

    public final void l4(long j, TLRPC.DraftMessage draftMessage) {
        dv6 dv6Var = this.W;
        if (dv6Var.h(j) < 0) {
            if (!xg2.o0(this.currentAccount, j) || xg2.z(this.currentAccount, 24, j)) {
                c57 mediaDataController = getMediaDataController();
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                if (size > 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(size - 1);
                    if (draftMessage.date < cm3.i(dialog, mediaDataController.U(dialog.id, 0L))) {
                        return;
                    }
                }
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = j;
                tL_dialog.draft = draftMessage;
                tL_dialog.folder_id = ((Integer) mediaDataController.w1.g(j, 0)).intValue();
                tL_dialog.flags = (j >= 0 || !xg2.T(O0(Long.valueOf(-j)))) ? 0 : 1;
                dv6Var.k(j, tL_dialog);
                arrayList.add(tL_dialog);
                o5(null);
            }
        }
    }

    public final void l5(TL_account.TL_webBrowserSettings tL_webBrowserSettings) {
        this.w5 = tL_webBrowserSettings;
        int i = this.currentAccount;
        long j = tL_webBrowserSettings.hash;
        this.x5.g(i, null, tL_webBrowserSettings);
        getNotificationCenter().k(q28.a6, new Object[0]);
    }

    public final void m(String str, boolean z) {
        jtc jtcVar = new jtc();
        jtcVar.flags |= 1;
        jtcVar.open_external_browser = z;
        jtcVar.url = str;
        getConnectionsManager().sendRequestTyped(jtcVar, new zk7(this, (byte) 3));
    }

    public final boolean m0() {
        int i = 0;
        while (true) {
            cp7[] cp7VarArr = this.Q;
            if (i >= cp7VarArr.length) {
                return p2();
            }
            if (w0(cp7VarArr[i])) {
                return true;
            }
            i++;
        }
    }

    public final void m2(int i) {
        this.i0.remove(i);
        getNotificationCenter().k(q28.I5, Integer.valueOf(i));
    }

    public final void m3(final long j, final long j2, final boolean z, final int i, final int i2, final int i3, boolean z2, final int i4, final int i5, final int i6, final int i7, final int i8, final long j3, final int i9, final int i10, final int i11, final int i12, final boolean z3, final int i13, boolean z4, final boolean z6, final boolean z7, hvd hvdVar, long j4) {
        int i14;
        hvd hvdVar2;
        TLRPC.TL_forumTopic g;
        if (z31.a) {
            StringBuilder o = g09.o(j, "load messages in chat ", " topic_id ");
            o.append(j3);
            o.append(" count ");
            o.append(i);
            o.append(" max_id ");
            o.append(i2);
            o.append(" cache ");
            o.append(z2);
            o.append(" mindate = ");
            i14 = i4;
            o.append(i14);
            o.append(" guid ");
            o.append(i5);
            o.append(" load_type ");
            o.append(i6);
            o.append(" last_message_id ");
            o.append(i7);
            o.append(" mode ");
            o.append(i8);
            o.append(" index ");
            o.append(i9);
            o.append(" firstUnread ");
            o.append(i10);
            o.append(" unread_count ");
            o.append(i11);
            o.append(" last_date ");
            o.append(i12);
            o.append(" queryFromServer ");
            o.append(z3);
            o.append(" isTopic ");
            o.append(z7);
            lk4.b(o.toString());
        } else {
            i14 = i4;
        }
        if (z31.a && hvdVar == null && i8 == 0) {
            hvdVar2 = new hvd("MessageLoaderLogger dialogId=" + j + " index=" + i9 + " count=" + i);
        } else {
            hvdVar2 = hvdVar;
        }
        if ((j3 == 0 || z7 || i8 == 8 || i8 == 3 || i8 == 5 || i8 == 9) && i8 != 2 && (z2 || cm3.B(j))) {
            ms7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.a.b(new wq7(messagesStorage, hvd.d(hvdVar2, "MessagesStorage.getMessages: storageQueue.postRunnable"), hvdVar2, j, j2, i, i2, i3, i14, i5, i6, i8, j3, i9, z6, z7));
            return;
        }
        hvd hvdVar3 = hvdVar2;
        TLRPC.Chat O0 = j < 0 ? O0(Long.valueOf(-j)) : null;
        if (i8 == 9) {
            o0d o0dVar = new o0d();
            o0dVar.peer = n1(j);
            o0dVar.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequestTyped(o0dVar, new xfe() { // from class: bm7
                @Override // xfe
                public final void a(Object obj, Object obj2) {
                    iic iicVar = (iic) obj;
                    if (iicVar == null || (iicVar instanceof kic)) {
                        return;
                    }
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    ArrayList<TL_ephemeral.EphemeralMessage> arrayList = iicVar.messages;
                    int size = arrayList.size();
                    int i15 = 0;
                    while (i15 < size) {
                        TL_ephemeral.EphemeralMessage ephemeralMessage = arrayList.get(i15);
                        i15++;
                        tL_messages_messages.messages.add(jb4.b(ephemeralMessage));
                    }
                    wp7.this.b4(tL_messages_messages, tL_messages_messages.messages.size(), j, j2, i, i2, i3, false, i5, i10, i7, i11, i12, i6, false, i8, j3, i9, z3, i13, z6, z7, null);
                }
            }), i5);
            return;
        }
        if (i8 == 5) {
            h6d h6dVar = new h6d();
            h6dVar.shortcut_id = (int) j3;
            h6dVar.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(h6dVar, new cm7(this, j, j2, i, i2, i3, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
            return;
        }
        if (j3 == 0) {
            if (i8 == 2) {
                return;
            }
            if (i8 == 1) {
                s6d s6dVar = new s6d();
                s6dVar.peer = n1(j);
                s6dVar.hash = j4;
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(s6dVar, new cm7(this, i2, i3, j, j2, i, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
                return;
            }
            boolean z8 = this.K4.contains(Integer.valueOf(i5)) && this.W.f(j) == null;
            if (!xg2.p0(O0) && z4 && !z8 && ((i6 == 3 || i6 == 2) && i7 == 0)) {
                final a6d a6dVar = new a6d();
                TLRPC.InputPeer n1 = n1(j);
                b3c b3cVar = new b3c();
                b3cVar.peer = n1;
                a6dVar.peers.add(b3cVar);
                getConnectionsManager().sendRequest(a6dVar, new RequestDelegate() { // from class: em7
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        wp7 wp7Var = wp7.this;
                        int i15 = i5;
                        if (tLObject == null) {
                            an.h3(new ug6(wp7Var, i15, a6dVar, tL_error, (byte) 9));
                            return;
                        }
                        TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                        if (tL_messages_peerDialogs.dialogs.isEmpty()) {
                            return;
                        }
                        TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(0);
                        if (dialog.top_message != 0) {
                            TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                            tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                            tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                            tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                            tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                            wp7Var.getMessagesStorage().i1(tL_messages_dialogs, 2);
                        }
                        wp7Var.m3(j, j2, z, i, i2, i3, false, i4, i15, i6, dialog.top_message, 0, j3, i9, i10, dialog.unread_count, i12, z3, dialog.unread_mentions_count, false, z6, z7, null, 0L);
                    }
                });
                return;
            }
            m5d m5dVar = new m5d();
            m5dVar.peer = n1(j);
            if (i6 == 4) {
                m5dVar.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                m5dVar.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                m5dVar.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                m5dVar.add_offset = (-i) + 6;
            } else if (j < 0 && i2 != 0 && xg2.T(O0)) {
                m5dVar.add_offset = -1;
                m5dVar.limit++;
            }
            m5dVar.limit = i;
            m5dVar.offset_id = i2;
            m5dVar.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(m5dVar, new dm7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, m5dVar, (byte) 2)), i5);
            return;
        }
        if (i8 == 3 || xg2.p0(O0)) {
            q6d q6dVar = new q6d();
            q6dVar.peer = n1(j3);
            if (xg2.p0(O0)) {
                q6dVar.parent_peer = n1(j);
            }
            if (i6 == 4) {
                q6dVar.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                q6dVar.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                q6dVar.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                q6dVar.add_offset = (-i) + 6;
            } else if (j < 0 && i2 != 0 && xg2.T(O0)) {
                q6dVar.add_offset = -1;
                q6dVar.limit++;
            }
            q6dVar.limit = i;
            q6dVar.offset_id = i2;
            q6dVar.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(q6dVar, new dm7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, q6dVar, (byte) 0)), i5);
            return;
        }
        if (z4 && z7 && i6 == 2 && i7 == 0 && (g = this.m4.g(-j, j3)) != null) {
            m3(j, j2, z, i, i2, i3, false, i4, i5, i6, g.top_message, i8, j3, i9, i10, g.unread_count, i12, z3, g.unread_mentions_count, false, z6, z7, hvdVar3, 0L);
            return;
        }
        if (i8 == 0) {
            l6d l6dVar = new l6d();
            l6dVar.peer = n1(j);
            l6dVar.msg_id = (int) j3;
            l6dVar.offset_date = i3;
            if (i6 == 4) {
                l6dVar.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                l6dVar.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                l6dVar.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                l6dVar.add_offset = (-i) + 10;
            } else if (j < 0 && i2 != 0 && xg2.T(O0)) {
                l6dVar.add_offset = -1;
                l6dVar.limit++;
            }
            l6dVar.limit = i;
            l6dVar.offset_id = i2;
            l6dVar.hash = j4;
            System.currentTimeMillis();
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(l6dVar, new dm7(this, i, i2, i3, i10, i6, j, j2, i5, i7, i11, i12, i8, j3, i9, z3, i13, z6, z7, l6dVar)), i5);
        }
    }

    public final void m4(TLRPC.EncryptedChat encryptedChat, boolean z) {
        if (encryptedChat == null) {
            return;
        }
        int i = encryptedChat.id;
        ConcurrentHashMap concurrentHashMap = this.c;
        if (z) {
            concurrentHashMap.putIfAbsent(Integer.valueOf(i), encryptedChat);
        } else {
            concurrentHashMap.put(Integer.valueOf(i), encryptedChat);
        }
    }

    public final void n(ArrayList arrayList) {
        SharedPreferences.Editor edit = w1(this.currentAccount).c4.edit();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (dialog.peer != null && (dialog.notify_settings instanceof TLRPC.TL_peerNotifySettings)) {
                d58 d58Var = getNotificationsController().k0;
                d58Var.getClass();
                long F1 = hh7.F1(dialog.peer);
                if ((dialog.notify_settings.flags & 2) != 0) {
                    edit.putBoolean(cz6.m(F1, "silent_"), dialog.notify_settings.silent);
                } else {
                    edit.remove("silent_" + F1);
                }
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(d58Var.a);
                TLRPC.PeerNotifySettings peerNotifySettings = dialog.notify_settings;
                if ((peerNotifySettings.flags & 4) == 0) {
                    edit.remove("notify2_" + F1);
                } else if (peerNotifySettings.mute_until <= connectionsManager.getCurrentTime()) {
                    edit.putInt("notify2_" + F1, 0);
                } else if (dialog.notify_settings.mute_until > connectionsManager.getCurrentTime() + 31536000) {
                    edit.putInt("notify2_" + F1, 2);
                    dialog.notify_settings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                } else {
                    edit.putInt("notify2_" + F1, 3);
                    edit.putInt(cz6.m(F1, "notifyuntil_"), dialog.notify_settings.mute_until);
                }
            }
        }
        edit.apply();
    }

    public final void n0(int i, long j, SparseArray sparseArray) {
        Utilities.d.b(new tk7(this, i, (byte) 1));
        if (sparseArray != null) {
            an.h3(new xo6((Object) this, j, (Object) sparseArray, (byte) 4));
        }
    }

    public final TLRPC.InputPeer n1(long j) {
        if (j == getUserConfig().e()) {
            return new TLRPC.TL_inputPeerSelf();
        }
        if (j >= 0) {
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 != null && b2.access_hash == 0) {
                long j2 = b2.fromMessageDialogId;
                if (j2 != 0 && j2 != j && b2.fromMessageId != 0) {
                    TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
                    tL_inputPeerUserFromMessage.user_id = j;
                    tL_inputPeerUserFromMessage.peer = n1(b2.fromMessageDialogId);
                    tL_inputPeerUserFromMessage.msg_id = b2.fromMessageId;
                    return tL_inputPeerUserFromMessage;
                }
            }
            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
            tL_inputPeerUser.user_id = j;
            if (b2 != null) {
                tL_inputPeerUser.access_hash = b2.access_hash;
            }
            return tL_inputPeerUser;
        }
        long j3 = -j;
        TLRPC.Chat O0 = O0(Long.valueOf(j3));
        if (!xg2.T(O0)) {
            TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
            tL_inputPeerChat.chat_id = j3;
            return tL_inputPeerChat;
        }
        if (O0 != null && O0.access_hash == 0) {
            long j4 = O0.fromMessageDialogId;
            if (j4 != 0 && j4 != j && O0.fromMessageId != 0) {
                TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
                tL_inputPeerChannelFromMessage.channel_id = j3;
                tL_inputPeerChannelFromMessage.peer = n1(O0.fromMessageDialogId);
                tL_inputPeerChannelFromMessage.msg_id = O0.fromMessageId;
                return tL_inputPeerChannelFromMessage;
            }
        }
        TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
        tL_inputPeerChannel.channel_id = j3;
        tL_inputPeerChannel.access_hash = O0.access_hash;
        return tL_inputPeerChannel;
    }

    public final void n2() {
        this.k5 = null;
        this.j5 = 0L;
    }

    public final void n3(TLRPC.User user, TLRPC.Chat chat, boolean z) {
        long j;
        if (user != null) {
            j = user.id;
        } else if (chat == null) {
            return;
        } else {
            j = -chat.id;
        }
        dv6 dv6Var = this.p0;
        if (dv6Var.h(j) < 0) {
            if (z31.a) {
                lk4.b("request spam button for " + j);
            }
            int i = this.c4.getInt("dialog_bar_vis3" + j, 0);
            if (!z && (i == 1 || i == 3)) {
                if (z31.a) {
                    lk4.b("dialog bar already hidden for " + j);
                    return;
                }
                return;
            }
            dv6Var.k(j, Boolean.TRUE);
            b6d b6dVar = new b6d();
            if (user != null) {
                b6dVar.peer = n1(user.id);
            } else {
                b6dVar.peer = n1(-chat.id);
            }
            getConnectionsManager().sendRequest(b6dVar, new pk7(this, j, (byte) 16));
        }
    }

    public final void n4(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            m4((TLRPC.EncryptedChat) arrayList.get(i), true);
        }
    }

    public final boolean n5() {
        if (this.k5 != null && System.currentTimeMillis() - this.j5 < 3600000) {
            return this.k5.sensitive_enabled;
        }
        Set set = this.Q3;
        return set == null || set.contains("sensitive");
    }

    public final void o(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        SharedPreferences.Editor editor = null;
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (dialog instanceof TLRPC.TL_dialog) {
                TLRPC.Peer peer = dialog.peer;
                if (peer instanceof TLRPC.TL_peerUser) {
                    long j = peer.user_id;
                    if (v2(j) != dialog.spam) {
                        if (editor == null) {
                            editor = this.c4.edit();
                        }
                        k4(editor, j, dialog.spam);
                        if (dialog.spam) {
                            editor.remove("dialog_bar_vis3" + j);
                        }
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(Long.valueOf(j));
                    }
                }
            }
        }
        if (editor != null) {
            editor.apply();
        }
        if (arrayList2 != null) {
            an.h3(new dk7(this, arrayList2, (byte) 3));
        }
    }

    public final void o0(boolean z) {
        TLRPC.UserFull c2 = c2(getUserConfig().e());
        if (c2 != null) {
            c2.sponsored_enabled = false;
            getMessagesStorage().q2(c2, false);
            if (z) {
                htc htcVar = new htc();
                htcVar.enabled = false;
                getConnectionsManager().sendRequest(htcVar, null);
            }
        }
    }

    public final void o2(int i, long j) {
        if (this.m1.contains(Long.valueOf(j))) {
            return;
        }
        LongSparseLongArray longSparseLongArray = this.n1;
        int indexOfKey = longSparseLongArray.indexOfKey(j);
        if (indexOfKey >= 0) {
            longSparseLongArray.removeAt(indexOfKey);
        }
        k3(b2(Long.valueOf(j)), i, true, null);
    }

    public final void o3(int i) {
        SparseIntArray sparseIntArray = this.m2;
        if (sparseIntArray.indexOfKey(i) < 0) {
            byte b = 0;
            if (getUserConfig().j().getBoolean("2pinnedDialogsLoaded" + i, false)) {
                return;
            }
            sparseIntArray.put(i, 1);
            c6d c6dVar = new c6d();
            c6dVar.folder_id = i;
            getConnectionsManager().sendRequest(c6dVar, new vk7(this, i, b));
        }
    }

    public final void o4(long j, vg2 vg2Var) {
        this.i1.k(vg2Var.b.id, vg2Var);
        this.j1.k(j, vg2Var);
        TLRPC.ChatFull P0 = P0(j);
        if (P0 != null) {
            P0.call = vg2Var.h(vg2Var.a);
        }
        getNotificationCenter().k(q28.x2, Long.valueOf(j), Long.valueOf(vg2Var.b.id), Boolean.FALSE);
        j3(0, j, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x031c, code lost:
    
        if (r6 < r29.R) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x04d6, code lost:
    
        if ((r3 > r19 ? xg2.v0(r2, w1(r2).b2(java.lang.Long.valueOf(r3))) : xg2.X(r2, w1(r2).O0(java.lang.Long.valueOf(-r3)))) == false) goto L271;
     */
    /* JADX WARN: Removed duplicated region for block: B:236:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x048c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o5(dv6 dv6Var) {
        boolean z;
        TLRPC.EncryptedChat c1;
        TLRPC.Chat O0;
        ArrayList arrayList;
        TLRPC.EncryptedChat c12;
        TLRPC.User f;
        TLRPC.Dialog dialog;
        long j;
        long j2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.Chat chat;
        boolean z2;
        boolean z3;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights3;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.Message message;
        int i;
        TLRPC.Chat O02;
        LongSparseIntArray longSparseIntArray;
        dv6 dv6Var2;
        LongSparseIntArray longSparseIntArray2;
        if (dv6Var == null && a.x) {
            return;
        }
        this.I.clear();
        this.J.clear();
        this.L.clear();
        this.K.clear();
        this.M.clear();
        this.P.clear();
        this.N.clear();
        this.O.clear();
        this.H.clear();
        dv6 dv6Var3 = this.W;
        LongSparseIntArray longSparseIntArray3 = this.P4;
        longSparseIntArray3.clear();
        LongSparseIntArray longSparseIntArray4 = this.Q4;
        longSparseIntArray4.clear();
        dv6 dv6Var4 = this.S4;
        dv6Var4.b();
        LongSparseIntArray longSparseIntArray5 = this.R4;
        longSparseIntArray5.clear();
        ArrayList arrayList2 = this.y;
        int size = arrayList2.size();
        int i2 = 0;
        while (true) {
            z = true;
            if (i2 >= size) {
                break;
            }
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i2);
            if (dialog2 instanceof TLRPC.TL_dialogCommunity) {
                long j3 = dialog2.community_id;
                TLRPC.Chat O03 = O0(Long.valueOf(j3));
                if ((O03 == null || O03.collapsed_in_dialogs) && dv6Var4.f(j3) == null) {
                    dv6Var4.k(j3, dialog2);
                    i2++;
                } else {
                    arrayList2.remove(i2);
                    i2--;
                    size--;
                    i2++;
                }
            } else {
                long j4 = dialog2.id;
                if (j4 < 0) {
                    TLRPC.Chat O04 = O0(Long.valueOf(-j4));
                    if (xg2.Y(O04)) {
                        arrayList2.remove(i2);
                        i2--;
                        size--;
                    } else if (xg2.X(this.currentAccount, O04)) {
                        long j5 = O04.linked_community_id;
                        longSparseIntArray3.put(j5, Math.max(longSparseIntArray3.get(j5), dialog2.last_message_date));
                        longSparseIntArray4.put(j5, X0(dialog2) + longSparseIntArray4.get(j5));
                        if (dialog2.unread_mark) {
                            longSparseIntArray5.put(j5, 1);
                        }
                    }
                } else if (j4 > 0) {
                    TLRPC.User b2 = b2(Long.valueOf(j4));
                    if (xg2.v0(this.currentAccount, b2)) {
                        long j6 = b2.linked_community_id;
                        longSparseIntArray3.put(j6, Math.max(longSparseIntArray3.get(j6), dialog2.last_message_date));
                        longSparseIntArray4.put(j6, X0(dialog2) + longSparseIntArray4.get(j6));
                        if (dialog2.unread_mark) {
                            longSparseIntArray5.put(j6, 1);
                        }
                    }
                }
                i2++;
            }
        }
        long j7 = 0;
        int size2 = longSparseIntArray3.size();
        int i3 = 0;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = null;
        while (i3 < size2) {
            boolean z4 = z;
            long keyAt = longSparseIntArray3.keyAt(i3);
            int valueAt = longSparseIntArray3.valueAt(i3);
            long j8 = j7;
            int i4 = longSparseIntArray4.get(keyAt);
            boolean z6 = longSparseIntArray5.get(keyAt) > 0 ? z4 : false;
            LongSparseIntArray longSparseIntArray6 = longSparseIntArray3;
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) dv6Var4.f(keyAt);
            if (dialog3 != null) {
                dialog3.unread_count = i4;
                dialog3.last_message_date = valueAt;
                dialog3.unread_mark = z6;
                longSparseIntArray = longSparseIntArray4;
                dv6Var2 = dv6Var4;
                longSparseIntArray2 = longSparseIntArray5;
            } else {
                longSparseIntArray = longSparseIntArray4;
                long j9 = -keyAt;
                dv6Var2 = dv6Var4;
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) dv6Var3.f(j9);
                longSparseIntArray2 = longSparseIntArray5;
                if (dialog4 instanceof TLRPC.TL_dialogCommunity) {
                    dialog4.unread_count = i4;
                    dialog4.last_message_date = valueAt;
                    dialog4.unread_mark = z6;
                    arrayList2.add(dialog4);
                } else {
                    TLRPC.TL_dialogCommunity tL_dialogCommunity = new TLRPC.TL_dialogCommunity();
                    tL_dialogCommunity.community_id = keyAt;
                    if (dialog4 != null) {
                        tL_dialogCommunity.pinned = dialog4.pinned;
                        tL_dialogCommunity.pinnedNum = dialog4.pinnedNum;
                        tL_dialogCommunity.notify_settings = dialog4.notify_settings;
                    } else {
                        tL_dialogCommunity.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                    tL_dialogCommunity.unread_mark = z6;
                    tL_dialogCommunity.last_message_date = valueAt;
                    tL_dialogCommunity.unread_count = i4;
                    cm3.w(tL_dialogCommunity);
                    dv6Var3.k(j9, tL_dialogCommunity);
                    arrayList2.add(tL_dialogCommunity);
                    if (dialog4 == null) {
                        if (tL_messages_dialogs == null) {
                            tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        }
                        tL_messages_dialogs.dialogs.add(tL_dialogCommunity);
                    }
                }
            }
            i3++;
            z = z4;
            j7 = j8;
            longSparseIntArray4 = longSparseIntArray;
            longSparseIntArray3 = longSparseIntArray6;
            longSparseIntArray5 = longSparseIntArray2;
            dv6Var4 = dv6Var2;
        }
        boolean z7 = z;
        long j10 = j7;
        if (tL_messages_dialogs != null) {
            getMessagesStorage().i1(tL_messages_dialogs, 2);
        }
        for (int i5 = 0; i5 < this.w.size(); i5++) {
            ArrayList arrayList3 = (ArrayList) this.w.valueAt(i5);
            if (arrayList3 != null) {
                arrayList3.clear();
            }
        }
        for (int i6 = 0; i6 < this.x.m(); i6++) {
            ArrayList arrayList4 = (ArrayList) this.x.n(i6);
            if (arrayList4 != null) {
                arrayList4.clear();
            }
        }
        long e = getUserConfig().e();
        cp7[] cp7VarArr = this.Q;
        if (cp7VarArr[0] != null || cp7VarArr[z7 ? 1 : 0] != null) {
            int i7 = 0;
            while (true) {
                cp7[] cp7VarArr2 = this.Q;
                if (i7 >= cp7VarArr2.length) {
                    break;
                }
                cp7 cp7Var = cp7VarArr2[i7];
                this.x4 = cp7Var;
                if (cp7Var != null) {
                    ArrayList arrayList5 = cp7Var.k;
                    ArrayList arrayList6 = cp7Var.l;
                    arrayList5.clear();
                    arrayList6.clear();
                    boolean w0 = w0(this.x4);
                    try {
                        Collections.sort(this.y, this.y4);
                    } catch (Exception e2) {
                        lk4.g(e2, z7);
                    }
                    int size3 = this.y.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        TLRPC.Dialog dialog5 = (TLRPC.Dialog) this.y.get(i8);
                        boolean z8 = dialog5 instanceof TLRPC.TL_dialogCommunity;
                        if ((dialog5 instanceof TLRPC.TL_dialog) || z8) {
                            long j11 = dialog5.id;
                            if (!z8 || (O0 = O0(Long.valueOf(-j11))) == null || O0.collapsed_in_dialogs) {
                                if (cm3.B(j11) && (c1 = c1(Integer.valueOf((int) (j11 & 4294967295L)))) != null) {
                                    j11 = c1.user_id;
                                }
                                if (this.x4.b(getAccountInstance(), j11, dialog5, w0 && E2(dialog5, j11))) {
                                    if (x(dialog5)) {
                                        arrayList6.add(dialog5);
                                    }
                                    arrayList5.add(dialog5);
                                }
                            }
                        }
                    }
                    I3(this.x4, arrayList5);
                }
                i7++;
                z7 = true;
            }
        }
        try {
            Collections.sort(this.y, this.z4);
        } catch (Exception unused) {
        }
        this.w2 = true;
        TLRPC.Dialog dialog6 = this.v2;
        if (dialog6 != null) {
            long j12 = dialog6.id;
            if (j12 < j10 && (O02 = O0(Long.valueOf(-j12))) != null && !O02.left) {
                this.w2 = false;
            }
        }
        int size4 = this.y.size();
        boolean z9 = false;
        int i9 = 0;
        while (i9 < size4) {
            TLRPC.Dialog dialog7 = (TLRPC.Dialog) this.y.get(i9);
            if (dialog7 instanceof TLRPC.TL_dialog) {
                ArrayList arrayList7 = (ArrayList) this.X.f(dialog7.id);
                if (arrayList7 != null) {
                    int i10 = Integer.MIN_VALUE;
                    for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                        hh7 hh7Var = (hh7) arrayList7.get(i11);
                        if (hh7Var != null && (message = hh7Var.k) != null && (i = message.date) > i10) {
                            i10 = i;
                        }
                    }
                    if (i10 > Integer.MIN_VALUE) {
                    }
                }
                if (!cm3.B(dialog7.id)) {
                    this.I.add(dialog7);
                    boolean x = cm3.x(dialog7);
                    long j13 = dialog7.id;
                    if (x) {
                        TLRPC.Chat O05 = O0(Long.valueOf(-j13));
                        if (O05 != null && ((z2 = O05.creator) || (((z3 = O05.megagroup) && (((tL_chatAdminRights3 = O05.admin_rights) != null && (tL_chatAdminRights3.post_messages || tL_chatAdminRights3.add_admins)) || (tL_chatBannedRights = O05.default_banned_rights) == null || !tL_chatBannedRights.invite_users)) || (!z3 && (tL_chatAdminRights2 = O05.admin_rights) != null && tL_chatAdminRights2.add_admins)))) {
                            if (!z2) {
                                boolean z10 = O05.megagroup;
                                TLRPC.TL_chatAdminRights tL_chatAdminRights4 = O05.admin_rights;
                                if (!z10 ? tL_chatAdminRights4 == null : tL_chatAdminRights4 == null) {
                                    this.J.add(dialog7);
                                }
                            }
                            if (O05.megagroup) {
                                this.L.add(dialog7);
                            } else {
                                this.K.add(dialog7);
                            }
                        }
                        if (O05 == null || !O05.megagroup) {
                            this.M.add(dialog7);
                        } else {
                            this.P.add(dialog7);
                        }
                    } else if (j13 < j10) {
                        if (dv6Var == null || (chat = (TLRPC.Chat) dv6Var.f(-j13)) == null || chat.migrated_to == null) {
                            TLRPC.Chat O06 = O0(Long.valueOf(-dialog7.id));
                            if (O06 != null && (((tL_chatAdminRights = O06.admin_rights) != null && (tL_chatAdminRights.add_admins || tL_chatAdminRights.invite_users)) || O06.creator)) {
                                if (O06.creator) {
                                    this.L.add(dialog7);
                                } else {
                                    this.J.add(dialog7);
                                }
                            }
                            this.P.add(dialog7);
                        } else {
                            this.y.remove(i9);
                            i9--;
                            size4--;
                        }
                    } else if (j13 != e) {
                        this.N.add(dialog7);
                        if (!nee.A(dialog7.id) && dialog7.id != 489000) {
                            this.O.add(dialog7);
                        }
                    }
                }
                if (x(dialog7) && dialog7.folder_id == 0) {
                    long j14 = dialog7.id;
                    ArrayList arrayList8 = this.H;
                    if (j14 == e) {
                        arrayList8.add(0, dialog7);
                        z9 = true;
                    } else {
                        arrayList8.add(dialog7);
                    }
                }
                boolean z11 = z9;
                if (!H2(dialog7.id) && (X0(dialog7) != 0 || dialog7.unread_mark)) {
                    t2(dialog7.id, 0L, null);
                }
                dialog = this.v2;
                if (dialog == null && dialog7.id == dialog.id && this.w2) {
                    this.y.remove(i9);
                    i9--;
                    size4--;
                } else {
                    dv6 dv6Var5 = this.x;
                    j = dialog7.id;
                    if (j <= j10) {
                        TLRPC.User b22 = b2(Long.valueOf(j));
                        if (b22 != null) {
                            j2 = b22.linked_community_id;
                            if (j2 != j10) {
                                ArrayList arrayList9 = (ArrayList) dv6Var5.f(j2);
                                if (arrayList9 == null) {
                                    arrayList9 = cz6.r(dv6Var5, j2);
                                }
                                arrayList9.add(dialog7);
                                int i12 = this.currentAccount;
                                long j15 = dialog7.id;
                            }
                        }
                        d(-1, dialog7);
                    } else {
                        TLRPC.Chat O07 = O0(Long.valueOf(-j));
                        if (O07 != null) {
                            j2 = O07.linked_community_id;
                            if (j2 != j10) {
                            }
                        }
                        d(-1, dialog7);
                    }
                }
                z9 = z11;
            } else {
                if (dialog7 instanceof TLRPC.TL_dialogCommunity) {
                    TLRPC.Chat O08 = O0(Long.valueOf(-dialog7.id));
                    if (O08 != null && O08.collapsed_in_dialogs) {
                        this.H.add(dialog7);
                    }
                }
                boolean z112 = z9;
                if (!H2(dialog7.id)) {
                    t2(dialog7.id, 0L, null);
                }
                dialog = this.v2;
                if (dialog == null) {
                }
                dv6 dv6Var52 = this.x;
                j = dialog7.id;
                if (j <= j10) {
                }
                z9 = z112;
            }
            i9++;
        }
        TLRPC.Dialog dialog8 = this.v2;
        if (dialog8 != null && this.w2) {
            this.y.add(0, dialog8);
            d(-2, this.v2);
        }
        if (!z9 && (f = getUserConfig().f()) != null) {
            TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
            tL_dialog.id = f.id;
            tL_dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_dialog.peer = tL_peerUser;
            tL_peerUser.user_id = f.id;
            this.H.add(0, tL_dialog);
        }
        for (int i13 = 0; i13 < this.w.size(); i13++) {
            int keyAt2 = this.w.keyAt(i13);
            if (((ArrayList) this.w.valueAt(i13)).isEmpty()) {
                this.w.remove(keyAt2);
            }
        }
        for (int i14 = 0; i14 < this.x.m(); i14++) {
            long j16 = this.x.j(i14);
            if (((ArrayList) this.x.n(i14)).isEmpty()) {
                this.x.l(j16);
            }
        }
        this.m0 = this.w.get(1, null) != null;
        int i15 = 0;
        while (true) {
            cp7[] cp7VarArr3 = this.Q;
            if (i15 >= cp7VarArr3.length) {
                break;
            }
            cp7 cp7Var2 = cp7VarArr3[i15];
            if (y2(cp7Var2)) {
                ArrayList arrayList10 = cp7Var2.k;
                for (int size5 = arrayList10.size() - 1; size5 >= 0; size5--) {
                    TLRPC.Dialog dialog9 = (TLRPC.Dialog) arrayList10.get(size5);
                    if (!w2(dialog9)) {
                        if (!E2(dialog9, (!cm3.B(dialog9.id) || (c12 = c1(Integer.valueOf((int) (dialog9.id & 4294967295L)))) == null) ? dialog9.id : c12.user_id)) {
                            arrayList10.remove(size5);
                        }
                    }
                }
            }
            i15++;
        }
        this.w4.clear();
        if (!p2() || (arrayList = (ArrayList) this.w.get(0)) == null) {
            return;
        }
        int size6 = arrayList.size();
        for (int i16 = 0; i16 < size6; i16++) {
            TLRPC.Dialog dialog10 = (TLRPC.Dialog) arrayList.get(i16);
            if ((dialog10 instanceof TLRPC.TL_dialogFolder) || w2(dialog10) || E2(dialog10, dialog10.id)) {
                this.w4.add(dialog10);
            }
        }
    }

    public final boolean p(ArrayList arrayList) {
        if (arrayList == null) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            uac uacVar = (uac) arrayList.get(i);
            int size2 = uacVar.folder_peers.size();
            for (int i2 = 0; i2 < size2; i2++) {
                c2c c2cVar = uacVar.folder_peers.get(i2);
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(cm3.n(c2cVar.peer));
                if (dialog != null) {
                    int i3 = dialog.folder_id;
                    int i4 = c2cVar.folder_id;
                    if (i3 != i4) {
                        dialog.pinned = false;
                        dialog.pinnedNum = 0;
                        dialog.folder_id = i4;
                        this.m0 = true;
                        B();
                    }
                }
            }
            getMessagesStorage().M1(((uac) arrayList.get(i)).folder_peers, null, 0L, 0);
            i++;
            z = true;
        }
        return z;
    }

    public final void p0(long j, int i, long j2) {
        getMessagesStorage().v1(j);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i));
        ms7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new tr7(messagesStorage, arrayList, j2, (byte) 1));
    }

    public final boolean p2() {
        return this.L0.size() > 1 && this.u4.contains(0);
    }

    public final void p3(boolean z, e91 e91Var) {
        if (e91Var != null) {
            this.C4 = e91Var;
        }
        if (getUserConfig().o()) {
            if (z) {
                getUserConfig().T = false;
                getUserConfig().u(false);
            } else if (getUserConfig().T) {
                return;
            }
            getConnectionsManager().sendRequest(new sqc((byte) 22), new ak7(this, (byte) 17));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p4(TLRPC.User user, boolean z, boolean z2) {
        boolean z3;
        TLRPC.User user2;
        ConcurrentHashMap concurrentHashMap;
        TLRPC.UserStatus userStatus;
        TLRPC.UserStatus userStatus2;
        long j;
        int i;
        String str;
        int i2;
        String str2;
        byte b = 0;
        if (user != null) {
            if (z) {
                long j2 = user.id;
                if (j2 / 1000 != 333 && j2 != 777000) {
                    z3 = true;
                    Long valueOf = Long.valueOf(user.id);
                    ConcurrentHashMap concurrentHashMap2 = this.d;
                    user2 = (TLRPC.User) concurrentHashMap2.get(valueOf);
                    if (user2 == user || z2) {
                        concurrentHashMap = this.e;
                        if (user2 != null && !TextUtils.isEmpty(user2.username)) {
                            concurrentHashMap.remove(user2.username.toLowerCase());
                        }
                        if (user2 != null && user2.usernames != null) {
                            for (i2 = 0; i2 < user2.usernames.size(); i2++) {
                                uec uecVar = user2.usernames.get(i2);
                                if (uecVar != null && (str2 = uecVar.username) != null) {
                                    concurrentHashMap.remove(str2.toLowerCase());
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(user.username)) {
                            concurrentHashMap.put(user.username.toLowerCase(), user);
                        }
                        if (user.usernames != null) {
                            for (int i3 = 0; i3 < user.usernames.size(); i3++) {
                                uec uecVar2 = user.usernames.get(i3);
                                if (uecVar2 != null && (str = uecVar2.username) != null && uecVar2.active) {
                                    concurrentHashMap.put(str.toLowerCase(), user);
                                }
                            }
                        }
                        E5(user.id, user.emoji_status);
                        if (user2 != null && user2.access_hash == 0) {
                            j = user.fromMessageDialogId;
                            if (j != 0 && (i = user.fromMessageId) != 0) {
                                user2.fromMessageDialogId = j;
                                user2.fromMessageId = i;
                            }
                        }
                        if (!user.min) {
                            if (user2 == null) {
                                concurrentHashMap2.put(Long.valueOf(user.id), user);
                                return false;
                            }
                            if (!z3) {
                                e2().b(user2, user);
                                if (user.bot) {
                                    String str3 = user.username;
                                    if (str3 != null) {
                                        user2.username = str3;
                                        user2.flags |= 8;
                                    } else {
                                        user2.flags &= -9;
                                        user2.username = null;
                                    }
                                }
                                if (user.apply_min_photo) {
                                    TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                                    if (userProfilePhoto != null) {
                                        user2.photo = userProfilePhoto;
                                        user2.flags |= 32;
                                        return false;
                                    }
                                    user2.flags &= -33;
                                    user2.photo = null;
                                    return false;
                                }
                            }
                        } else if (!z3) {
                            concurrentHashMap2.put(Long.valueOf(user.id), user);
                            if (user.id == getUserConfig().e()) {
                                getUserConfig().v(user);
                                getUserConfig().u(true);
                            }
                            e2().b(user2, user);
                            if (user.bot) {
                                Long valueOf2 = Long.valueOf(user.id);
                                ConcurrentHashMap concurrentHashMap3 = this.o1;
                                Integer num = (Integer) concurrentHashMap3.get(valueOf2);
                                if (num != null && user.bot_info_version > num.intValue()) {
                                    concurrentHashMap3.put(Long.valueOf(user.id), Integer.valueOf(user.bot_info_version));
                                    an.h3(new yj7(this, user, b));
                                }
                            }
                            if (user2 != null && (userStatus = user.status) != null && (userStatus2 = user2.status) != null && userStatus.expires != userStatus2.expires) {
                                return true;
                            }
                        } else {
                            if (user2 == null) {
                                concurrentHashMap2.put(Long.valueOf(user.id), user);
                                return false;
                            }
                            if (user2.min) {
                                if (user2.bot) {
                                    String str4 = user2.username;
                                    if (str4 != null) {
                                        user.username = str4;
                                        user.flags |= 8;
                                    } else {
                                        user.flags &= -9;
                                        user.username = null;
                                    }
                                }
                                if (user2.apply_min_photo) {
                                    TLRPC.UserProfilePhoto userProfilePhoto2 = user2.photo;
                                    if (userProfilePhoto2 != null) {
                                        user.photo = userProfilePhoto2;
                                        user.flags |= 32;
                                    } else {
                                        user.flags &= -33;
                                        user.photo = null;
                                    }
                                }
                                concurrentHashMap2.put(Long.valueOf(user.id), user);
                            }
                        }
                    }
                }
            }
            z3 = false;
            Long valueOf3 = Long.valueOf(user.id);
            ConcurrentHashMap concurrentHashMap22 = this.d;
            user2 = (TLRPC.User) concurrentHashMap22.get(valueOf3);
            if (user2 == user) {
            }
            concurrentHashMap = this.e;
            if (user2 != null) {
                concurrentHashMap.remove(user2.username.toLowerCase());
            }
            if (user2 != null) {
                while (i2 < user2.usernames.size()) {
                }
            }
            if (!TextUtils.isEmpty(user.username)) {
            }
            if (user.usernames != null) {
            }
            E5(user.id, user.emoji_status);
            if (user2 != null) {
                j = user.fromMessageDialogId;
                if (j != 0) {
                    user2.fromMessageDialogId = j;
                    user2.fromMessageId = i;
                }
            }
            if (!user.min) {
            }
        }
        return false;
    }

    public final boolean p5() {
        return !this.r4.e3.f;
    }

    public final void q(ArrayList arrayList, ArrayList arrayList2, p5c p5cVar) {
        this.A3 = arrayList != null ? new HashSet(arrayList) : new HashSet();
        if (arrayList2 != null) {
            this.B3 = new HashSet(arrayList2);
        }
        this.C3 = p5cVar;
        getNotificationCenter().k(q28.u1, new Object[0]);
        SharedPreferences.Editor edit = this.d4.edit();
        edit.putStringSet("pendingSuggestions", this.A3);
        edit.putStringSet("dismissedSuggestions", this.B3);
        edit.apply();
    }

    public final TLRPC.InputPeer q1(TLRPC.Peer peer) {
        if (peer instanceof TLRPC.TL_peerChat) {
            TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
            tL_inputPeerChat.chat_id = peer.chat_id;
            return tL_inputPeerChat;
        }
        if (!(peer instanceof TLRPC.TL_peerChannel)) {
            TLRPC.User b2 = b2(Long.valueOf(peer.user_id));
            if (b2 == null || b2.access_hash != 0 || b2.fromMessageDialogId == 0 || b2.fromMessageId == 0) {
                TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                tL_inputPeerUser.user_id = peer.user_id;
                if (b2 != null) {
                    tL_inputPeerUser.access_hash = b2.access_hash;
                }
                return tL_inputPeerUser;
            }
            TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
            tL_inputPeerUserFromMessage.user_id = peer.user_id;
            tL_inputPeerUserFromMessage.peer = n1(b2.fromMessageDialogId);
            tL_inputPeerUserFromMessage.msg_id = b2.fromMessageId;
            return tL_inputPeerUserFromMessage;
        }
        TLRPC.Chat O0 = O0(Long.valueOf(peer.channel_id));
        if (O0 != null && O0.access_hash == 0) {
            long j = O0.fromMessageDialogId;
            if (j != 0 && j != peer.channel_id && O0.fromMessageId != 0) {
                TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
                tL_inputPeerChannelFromMessage.channel_id = peer.channel_id;
                tL_inputPeerChannelFromMessage.peer = n1(O0.fromMessageDialogId);
                tL_inputPeerChannelFromMessage.msg_id = O0.fromMessageId;
                return tL_inputPeerChannelFromMessage;
            }
        }
        TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
        tL_inputPeerChannel.channel_id = peer.channel_id;
        if (O0 != null) {
            tL_inputPeerChannel.access_hash = O0.access_hash;
        }
        return tL_inputPeerChannel;
    }

    public final boolean q2(TLRPC.Chat chat) {
        TLRPC.Chat O0;
        if (chat == null) {
            return false;
        }
        TLRPC.InputChannel inputChannel = chat.migrated_to;
        return (inputChannel == null || (O0 = O0(Long.valueOf(inputChannel.channel_id))) == null) ? chat.noforwards : O0.noforwards;
    }

    public final void q3() {
        if (this.P0) {
            return;
        }
        this.P0 = true;
        getConnectionsManager().sendRequest(new b7d(), new ak7(this, (byte) 26));
    }

    public final void q4(ArrayList arrayList, boolean z) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            if (p4((TLRPC.User) arrayList.get(i), z, false)) {
                z2 = true;
            }
        }
        if (z2) {
            an.h3(new in7(this, (byte) 14));
        }
    }

    public final void q5(TLRPC.Chat chat, int i, boolean z, mp1 mp1Var) {
        if (chat == null) {
            return;
        }
        Utilities.d.b(new lq3(this, chat, z, i, mp1Var));
    }

    public final void r(qec qecVar) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings == null) {
            return;
        }
        if (qecVar.delete) {
            if (wzf.a(qecVar.flags, 1)) {
                boolean z = qecVar.open_external_browser;
                TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = this.w5;
                if (z) {
                    l0(tL_webBrowserSettings2.external_exceptions, qecVar.exception);
                } else {
                    l0(tL_webBrowserSettings2.inapp_exceptions, qecVar.exception);
                }
            } else {
                l0(this.w5.external_exceptions, qecVar.exception);
                l0(this.w5.inapp_exceptions, qecVar.exception);
            }
        } else if (qecVar.open_external_browser) {
            ArrayList<TL_account.WebDomainException> arrayList = tL_webBrowserSettings.external_exceptions;
            TL_account.WebDomainException webDomainException = qecVar.exception;
            l0(arrayList, webDomainException);
            arrayList.add(webDomainException);
            l0(this.w5.inapp_exceptions, qecVar.exception);
        } else {
            ArrayList<TL_account.WebDomainException> arrayList2 = tL_webBrowserSettings.inapp_exceptions;
            TL_account.WebDomainException webDomainException2 = qecVar.exception;
            l0(arrayList2, webDomainException2);
            arrayList2.add(webDomainException2);
            l0(this.w5.external_exceptions, qecVar.exception);
        }
        l5(this.w5);
    }

    public final void r0(int i, boolean[] zArr) {
        ArrayList arrayList;
        if (i == 0) {
            return;
        }
        long j = i | 2305843009213693952L;
        dv6 dv6Var = this.W;
        if (((TLRPC.Dialog) dv6Var.f(j)) instanceof TLRPC.TL_dialogFolder) {
            zArr[0] = false;
            return;
        }
        zArr[0] = true;
        TLRPC.TL_dialogFolder tL_dialogFolder = new TLRPC.TL_dialogFolder();
        tL_dialogFolder.id = j;
        tL_dialogFolder.peer = new TLRPC.TL_peerUser();
        TLRPC.TL_folder tL_folder = new TLRPC.TL_folder();
        tL_dialogFolder.folder = tL_folder;
        tL_folder.id = i;
        tL_folder.title = oo6.M0(2131754089, null);
        tL_dialogFolder.pinned = true;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            arrayList = this.y;
            if (i2 >= arrayList.size()) {
                break;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i2);
            if (dialog.pinned) {
                i3 = Math.max(dialog.pinnedNum, i3);
            } else if (dialog.id != this.x2) {
                break;
            }
            i2++;
        }
        tL_dialogFolder.pinnedNum = i3 + 1;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
        tL_messages_dialogs.dialogs.add(tL_dialogFolder);
        getMessagesStorage().i1(tL_messages_dialogs, 1);
        dv6Var.k(j, tL_dialogFolder);
        arrayList.add(0, tL_dialogFolder);
    }

    public final boolean r2(long j) {
        if (j < 0) {
            return xg2.Y(O0(Long.valueOf(-j)));
        }
        return false;
    }

    public final void r3(long j, TLRPC.Chat chat) {
        TLRPC.InputPeer tL_inputPeerChannel;
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (chat instanceof TLRPC.TL_channel) {
            long j2 = chat.id;
            dv6 dv6Var = this.X0;
            if (dv6Var.h(j2) < 0) {
                long j3 = chat.access_hash;
                if (j3 == 0 && chat.fromMessageDialogId != 0 && chat.fromMessageId != 0) {
                    tL_inputPeerChannel = new TLRPC.TL_inputPeerChannelFromMessage();
                    tL_inputPeerChannel.channel_id = chat.id;
                    tL_inputPeerChannel.peer = n1(chat.fromMessageDialogId);
                    tL_inputPeerChannel.msg_id = chat.fromMessageId;
                } else if (j3 == 0) {
                    if (j != 0) {
                        getMessagesStorage().v1(j);
                        return;
                    }
                    return;
                } else {
                    tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                    tL_inputPeerChannel.channel_id = chat.id;
                    tL_inputPeerChannel.access_hash = chat.access_hash;
                }
                dv6Var.k(chat.id, Boolean.TRUE);
                a6d a6dVar = new a6d();
                b3c b3cVar = new b3c();
                b3cVar.peer = tL_inputPeerChannel;
                a6dVar.peers.add(b3cVar);
                if (j == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(chat.getObjectSize() + 4);
                    } catch (Exception e) {
                        nativeByteBuffer = null;
                        exc = e;
                    }
                    try {
                        nativeByteBuffer.writeInt32(0);
                        chat.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        lk4.g(exc, true);
                        j = getMessagesStorage().B(nativeByteBuffer);
                        getConnectionsManager().sendRequest(a6dVar, new kl7((Object) this, j, (Object) chat, (byte) 13));
                    }
                    j = getMessagesStorage().B(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(a6dVar, new kl7((Object) this, j, (Object) chat, (byte) 13));
            }
        }
    }

    public final void r4(int i, String str) {
        if (TextUtils.isEmpty(str) || this.h2 || getUserConfig().e() == 0) {
            return;
        }
        if (getUserConfig().d && str.equals(pwa.f)) {
            return;
        }
        this.h2 = true;
        this.i2 = SystemClock.elapsedRealtime();
        if (pwa.k == null) {
            pwa.k = new byte[256];
            Utilities.b.nextBytes(pwa.k);
            pwa.z();
        }
        yrc yrcVar = new yrc();
        yrcVar.other_uids = new ArrayList<>();
        yrcVar.token_type = i;
        yrcVar.token = str;
        byte b = 0;
        yrcVar.no_muted = false;
        yrcVar.secret = pwa.k;
        for (int i2 = 0; i2 < 4; i2++) {
            aee h = aee.h(i2);
            if (i2 != this.currentAccount && h.o()) {
                long e = h.e();
                yrcVar.other_uids.add(Long.valueOf(e));
                if (z31.a) {
                    w50.q(this.currentAccount, g09.o(e, "add other uid = ", " for account "));
                }
            }
        }
        getConnectionsManager().sendRequest(yrcVar, new io7(this, i, str, b));
    }

    public final boolean r5() {
        String str = this.X3;
        int hashCode = str.hashCode();
        if (hashCode == -1609594047) {
            return str.equals("enabled");
        }
        if (hashCode == -318452137) {
            if (str.equals("premium")) {
                return getUserConfig().p();
            }
            return false;
        }
        if (hashCode != 270940796) {
            return false;
        }
        str.equals("disabled");
        return false;
    }

    public final void s(rec recVar) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings == null) {
            return;
        }
        tL_webBrowserSettings.open_external_browser = recVar.open_external_browser;
        tL_webBrowserSettings.display_close_button = recVar.display_close_button;
        l5(tL_webBrowserSettings);
    }

    public final Runnable s0(long j, int i, lp7 lp7Var) {
        int i2;
        int i3;
        wp7 wp7Var;
        SharedPreferences sharedPreferences = w1(this.currentAccount).c4;
        if (i == 0) {
            i2 = sharedPreferences.getInt("diditem" + j, 0);
        } else {
            i2 = i;
        }
        int generateClassGuid = ConnectionsManager.generateClassGuid();
        long j2 = cm3.y(j) ? -j : 0L;
        if (j2 != 0 && getMessagesController().O0(Long.valueOf(j2)) == null) {
            boolean[] zArr = new boolean[1];
            Runnable[] runnableArr = new Runnable[1];
            ms7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new rk7(this, zArr, messagesStorage, j2, runnableArr, j, i2, lp7Var));
            return new sk7(zArr, runnableArr, (byte) 0);
        }
        int i4 = an.S1() ? 30 : 20;
        int i5 = i2;
        uo7 uo7Var = new uo7(this, generateClassGuid, i4, i5, j, lp7Var);
        getNotificationCenter().a(uo7Var, q28.G);
        getNotificationCenter().a(uo7Var, q28.H);
        if (i5 != 0) {
            wp7Var = this;
            i3 = generateClassGuid;
            wp7Var.m3(j, 0L, true, i4, i5, 0, true, 0, i3, 3, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            i3 = generateClassGuid;
            wp7Var = this;
            wp7Var.m3(j, 0L, true, i4, i5, 0, true, 0, i3, 2, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
        return new tk7(wp7Var, i3, (byte) 0);
    }

    public final TLRPC.InputUser s1(long j) {
        return u1(b2(Long.valueOf(j)));
    }

    public final boolean s2(long j, long j2) {
        return t2(j, j2, null);
    }

    public final void s3(TLRPC.InputPeer inputPeer, long j) {
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        if (inputPeer != null) {
            long m = cm3.m(inputPeer);
            dv6 dv6Var = this.Y0;
            if (dv6Var.h(m) >= 0) {
                return;
            }
            dv6Var.k(m, Boolean.TRUE);
            if (z31.a) {
                lk4.b("load unknown dialog " + m);
            }
            a6d a6dVar = new a6d();
            b3c b3cVar = new b3c();
            b3cVar.peer = inputPeer;
            a6dVar.peers.add(b3cVar);
            if (j == 0) {
                NativeByteBuffer nativeByteBuffer2 = null;
                try {
                    nativeByteBuffer = new NativeByteBuffer(inputPeer.getObjectSize() + 4);
                } catch (Exception e) {
                    exc = e;
                }
                try {
                    nativeByteBuffer.writeInt32(15);
                    inputPeer.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    exc = e2;
                    nativeByteBuffer2 = nativeByteBuffer;
                    lk4.g(exc, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(a6dVar, new qk7(this, j, m, (byte) 1));
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(a6dVar, new qk7(this, j, m, (byte) 1));
        }
    }

    public final void s4(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.v4;
        Integer num = (Integer) hashMap.get(valueOf);
        if (num != null) {
            if (num.intValue() > 1) {
                hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() - 1));
                return;
            }
            hashMap.remove(Long.valueOf(j));
            if (w2((TLRPC.Dialog) this.W.f(j)) || !m0()) {
                return;
            }
            o5(null);
            getNotificationCenter().k(q28.R2, Long.valueOf(j));
        }
    }

    public final boolean s5() {
        String str = this.r4.c2.f;
        int hashCode = str.hashCode();
        if (hashCode == -1609594047) {
            return str.equals("enabled");
        }
        if (hashCode == -318452137) {
            if (str.equals("premium")) {
                return getUserConfig().p();
            }
            return false;
        }
        if (hashCode != 270940796) {
            return false;
        }
        str.equals("disabled");
        return false;
    }

    public final void t(int i, int i2, long j, String str, boolean z) {
        String str2 = j + "_" + i;
        HashMap hashMap = this.q5;
        if (hashMap.containsKey(str2)) {
            return;
        }
        qad qadVar = new qad();
        qadVar.reject = z;
        qadVar.peer = getMessagesController().n1(j);
        qadVar.msg_id = i;
        if (i2 > 0) {
            qadVar.schedule_date = i2;
            qadVar.flags |= 1;
        }
        if (z && !TextUtils.isEmpty(str)) {
            qadVar.reject_comment = str;
        }
        hashMap.put(j + "_" + i, Boolean.valueOf(!z));
        getConnectionsManager().sendRequest(qadVar, new kv(this, j, i));
    }

    public final TLRPC.InputUser t1(TLRPC.InputPeer inputPeer) {
        if (inputPeer == null) {
            return new TLRPC.TL_inputUserEmpty();
        }
        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
            return new TLRPC.TL_inputUserSelf();
        }
        if (inputPeer.access_hash == 0) {
            TLRPC.User b2 = b2(Long.valueOf(inputPeer.user_id));
            if (b2.access_hash == 0 && b2.fromMessageDialogId != 0 && b2.fromMessageId != 0) {
                TLRPC.TL_inputUserFromMessage tL_inputUserFromMessage = new TLRPC.TL_inputUserFromMessage();
                tL_inputUserFromMessage.user_id = inputPeer.user_id;
                tL_inputUserFromMessage.peer = n1(b2.fromMessageDialogId);
                tL_inputUserFromMessage.msg_id = b2.fromMessageId;
                return tL_inputUserFromMessage;
            }
        }
        TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
        tL_inputUser.user_id = inputPeer.user_id;
        tL_inputUser.access_hash = inputPeer.access_hash;
        return tL_inputUser;
    }

    public final boolean t2(long j, long j2, TLRPC.Chat chat) {
        Boolean bool;
        StringBuilder sb = new StringBuilder("notify2_");
        boolean z = false;
        sb.append(o48.p(j, j2, false));
        String sb2 = sb.toString();
        SharedPreferences sharedPreferences = this.c4;
        int i = sharedPreferences.getInt(sb2, -1);
        if (i == -1) {
            if (chat != null) {
                if (xg2.T(chat) && !chat.megagroup) {
                    z = true;
                }
                bool = Boolean.valueOf(z);
            } else {
                bool = null;
            }
            return j2 != 0 ? t2(j, 0L, chat) : !getNotificationsController().x(j, bool, false, false);
        }
        if (i == 2) {
            return true;
        }
        if (i == 3) {
            if (sharedPreferences.getInt("notifyuntil_" + o48.p(j, j2, false), 0) >= getConnectionsManager().getCurrentTime()) {
                return true;
            }
        }
        return false;
    }

    public final void t3(int i, TLRPC.User user, boolean z) {
        ms7 messagesStorage = getMessagesStorage();
        if (user == null) {
            messagesStorage.getClass();
        } else {
            messagesStorage.a.b(new ev1((Object) messagesStorage, (Object) user, z, i, (byte) 9));
        }
    }

    public final void t4(ArrayList arrayList, long j) {
        if (j == 0 && (arrayList == null || arrayList.isEmpty())) {
            return;
        }
        a6d a6dVar = new a6d();
        dv6 dv6Var = this.H4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.InputPeer n1 = n1(((TLRPC.Dialog) arrayList.get(i)).id);
                if (!(n1 instanceof TLRPC.TL_inputPeerChannel) || n1.access_hash != 0) {
                    b3c b3cVar = new b3c();
                    b3cVar.peer = n1;
                    long m = cm3.m(n1);
                    Long l = (Long) dv6Var.f(m);
                    if (l == null || System.currentTimeMillis() - l.longValue() > 240000) {
                        a6dVar.peers.add(b3cVar);
                        dv6Var.k(m, Long.valueOf(System.currentTimeMillis()));
                    }
                }
            }
        } else {
            TLRPC.InputPeer n12 = n1(j);
            if ((n12 instanceof TLRPC.TL_inputPeerChannel) && n12.access_hash == 0) {
                return;
            }
            b3c b3cVar2 = new b3c();
            b3cVar2.peer = n12;
            long m2 = cm3.m(n12);
            Long l2 = (Long) dv6Var.f(m2);
            if (l2 == null || System.currentTimeMillis() - l2.longValue() > 240000) {
                a6dVar.peers.add(b3cVar2);
                dv6Var.k(m2, Long.valueOf(System.currentTimeMillis()));
            }
        }
        if (a6dVar.peers.isEmpty()) {
            return;
        }
        getConnectionsManager().sendRequest(a6dVar, new ak7(this, (byte) 23));
    }

    public final boolean t5(TLRPC.User user) {
        if (user != null && user.id == this.r4.s3.f()) {
            return true;
        }
        String str = this.r4.c2.f;
        int hashCode = str.hashCode();
        if (hashCode != -1609594047) {
            if (hashCode != -318452137) {
                if (hashCode == 270940796) {
                    str.equals("disabled");
                    return false;
                }
            } else if (str.equals("premium") && user != null && user.premium) {
                return true;
            }
        } else if (str.equals("enabled")) {
            return true;
        }
        return false;
    }

    public final void u(long j) {
        TLRPC.Chat O0;
        TLRPC.User user = null;
        if (j > 0) {
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 == null) {
                return;
            }
            user = b2;
            O0 = null;
        } else {
            O0 = O0(Long.valueOf(-j));
            if (O0 == null) {
                return;
            }
        }
        LongSparseIntArray longSparseIntArray = this.C0;
        if (longSparseIntArray.indexOfKey(j) >= 0) {
            return;
        }
        longSparseIntArray.put(j, 1);
        if (user != null) {
            if (user.bot) {
                getMediaDataController().Q1(j);
            } else {
                getMediaDataController().S1(j);
            }
        }
        int i = this.D0;
        if (i >= 0) {
            this.D0 = i + 1;
        }
        byte b = 0;
        getNotificationCenter().k(q28.i0, new Object[0]);
        pzc pzcVar = new pzc();
        if (user != null) {
            pzcVar.id = r1(user);
        } else {
            pzcVar.id = p1(O0);
        }
        getConnectionsManager().sendRequest(pzcVar, new bj2(b));
    }

    public final TLRPC.InputUser u1(TLRPC.User user) {
        if (user == null) {
            return new TLRPC.TL_inputUserEmpty();
        }
        if (user.id == getUserConfig().e()) {
            return new TLRPC.TL_inputUserSelf();
        }
        if (user.access_hash != 0 || user.fromMessageDialogId == 0 || user.fromMessageId == 0) {
            TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
            tL_inputUser.user_id = user.id;
            tL_inputUser.access_hash = user.access_hash;
            return tL_inputUser;
        }
        TLRPC.TL_inputUserFromMessage tL_inputUserFromMessage = new TLRPC.TL_inputUserFromMessage();
        tL_inputUserFromMessage.user_id = user.id;
        tL_inputUserFromMessage.peer = n1(user.fromMessageDialogId);
        tL_inputUserFromMessage.msg_id = user.fromMessageId;
        return tL_inputUserFromMessage;
    }

    public final boolean u2(long j, long j2) {
        return this.c4.getBoolean("sound_enabled_" + o48.p(j, j2, false), true);
    }

    public final void u3() {
        an.r(this.v5);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        wo7 wo7Var = this.x5;
        if (tL_webBrowserSettings == null) {
            wo7Var.e(this.currentAccount, null, new zk7(this, (byte) 0));
        }
        wo7Var.d(this.currentAccount, null);
        wo7Var.c(this.currentAccount, null, new no7(this, (byte) 2));
    }

    public final void u4(TLRPC.InputPeer inputPeer, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (j == 0) {
            try {
                nativeByteBuffer = new NativeByteBuffer(inputPeer.getObjectSize() + 4);
            } catch (Exception e) {
                nativeByteBuffer = null;
                exc = e;
            }
            try {
                nativeByteBuffer.writeInt32(22);
                inputPeer.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                exc = e2;
                lk4.g(exc, true);
                j = getMessagesStorage().B(nativeByteBuffer);
                long j2 = j;
                e7d e7dVar = new e7d();
                e7dVar.peer = inputPeer;
                e7dVar.limit = 1;
                getConnectionsManager().sendRequest(e7dVar, new kl7((Object) this, (Object) inputPeer, j2, (byte) 10));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        }
        long j22 = j;
        e7d e7dVar2 = new e7d();
        e7dVar2.peer = inputPeer;
        e7dVar2.limit = 1;
        getConnectionsManager().sendRequest(e7dVar2, new kl7((Object) this, (Object) inputPeer, j22, (byte) 10));
    }

    public final e4f v(long j) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatFull P0 = P0(j);
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        if (P0 != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                i2++;
                TL_communities.CommunityPeer communityPeer2 = communityPeer;
                long n = cm3.n(communityPeer2.peer);
                TLRPC.Chat O0 = O0(Long.valueOf(-n));
                TLRPC.User b2 = b2(Long.valueOf(n));
                if (O0 != null || b2 != null) {
                    arrayList2.add(new bp7(O0, U0(n), b2, communityPeer2));
                }
            }
        }
        e4f e4fVar = new e4f((byte) 9);
        ArrayList arrayList3 = (ArrayList) e4fVar.d;
        ArrayList arrayList4 = (ArrayList) e4fVar.e;
        ArrayList arrayList5 = (ArrayList) e4fVar.c;
        ArrayList arrayList6 = (ArrayList) e4fVar.b;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            bp7 bp7Var = (bp7) obj;
            int c = qt2.c(bp7Var.b, bp7Var.d, bp7Var.c, bp7Var.a);
            if (c == 1) {
                arrayList6.add(bp7Var);
            } else if (c == 2) {
                arrayList5.add(bp7Var);
            } else if (c == 4) {
                arrayList4.add(bp7Var);
            } else if (c == 3) {
                arrayList3.add(bp7Var);
            }
        }
        fm7 fm7Var = this.A4;
        Collections.sort(arrayList6, fm7Var);
        Collections.sort(arrayList5, fm7Var);
        Collections.sort(arrayList3, fm7Var);
        Collections.sort(arrayList4, fm7Var);
        return e4fVar;
    }

    public final void v0(TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs) {
        TLRPC.InputPeer tL_inputPeerUser;
        int size = tL_messages_peerDialogs.dialogs.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i2);
            if (dialog instanceof TLRPC.TL_dialogFolder) {
                TLRPC.TL_dialogFolder tL_dialogFolder = (TLRPC.TL_dialogFolder) dialog;
                long n = cm3.n(dialog.peer);
                if (tL_dialogFolder.top_message != 0 && n != 0) {
                    int size2 = tL_messages_peerDialogs.messages.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        TLRPC.Message message = tL_messages_peerDialogs.messages.get(i3);
                        if (n == hh7.E0(message) && dialog.top_message == message.id) {
                            TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                            tL_dialog.peer = dialog.peer;
                            tL_dialog.top_message = dialog.top_message;
                            tL_dialog.folder_id = tL_dialogFolder.folder.id;
                            tL_dialog.flags |= 16;
                            tL_messages_peerDialogs.dialogs.add(tL_dialog);
                            TLRPC.Peer peer = dialog.peer;
                            if (peer instanceof TLRPC.TL_peerChannel) {
                                tL_inputPeerUser = new TLRPC.TL_inputPeerChannel();
                                tL_inputPeerUser.channel_id = dialog.peer.channel_id;
                                int size3 = tL_messages_peerDialogs.chats.size();
                                while (true) {
                                    if (i >= size3) {
                                        break;
                                    }
                                    TLRPC.Chat chat = tL_messages_peerDialogs.chats.get(i);
                                    if (chat.id == tL_inputPeerUser.channel_id) {
                                        tL_inputPeerUser.access_hash = chat.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            } else if (!(peer instanceof TLRPC.TL_peerChat)) {
                                tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                                tL_inputPeerUser.user_id = dialog.peer.user_id;
                                int size4 = tL_messages_peerDialogs.users.size();
                                while (true) {
                                    if (i >= size4) {
                                        break;
                                    }
                                    TLRPC.User user = tL_messages_peerDialogs.users.get(i);
                                    if (user.id == tL_inputPeerUser.user_id) {
                                        tL_inputPeerUser.access_hash = user.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            } else {
                                tL_inputPeerUser = new TLRPC.TL_inputPeerChat();
                                tL_inputPeerUser.chat_id = dialog.peer.chat_id;
                            }
                            s3(tL_inputPeerUser, 0L);
                            return;
                        }
                    }
                    return;
                }
                tL_messages_peerDialogs.dialogs.remove(tL_dialogFolder);
            }
        }
    }

    public final boolean v2(long j) {
        return j > 0 && cz6.x("dialog_bar_spam", j, this.c4, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v3() {
        boolean z;
        if (!getUserConfig().p()) {
            int size = this.L0.size() - 1;
            ft ftVar = this.r4;
            if (size > ftVar.p1.f()) {
                int size2 = (this.L0.size() - 1) - ftVar.p1.f();
                ArrayList arrayList = new ArrayList(this.L0);
                Collections.reverse(arrayList);
                z = false;
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i < size2) {
                        if (!((cp7) arrayList.get(i)).p) {
                            z = true;
                        }
                        ((cp7) arrayList.get(i)).p = true;
                    } else {
                        if (((cp7) arrayList.get(i)).p) {
                            z = true;
                        }
                        ((cp7) arrayList.get(i)).p = false;
                    }
                }
                if (z) {
                    return;
                }
                getNotificationCenter().k(q28.P2, new Object[0]);
                return;
            }
        }
        z = false;
        if (z) {
        }
    }

    public final void v4(long j, HashMap hashMap, int i) {
        HashMap hashMap2;
        dv6 dv6Var;
        boolean z = i == 1;
        boolean z2 = i == 3;
        if (z) {
            hashMap2 = this.D1;
            dv6Var = this.E1;
        } else if (z2) {
            hashMap2 = this.F1;
            dv6Var = this.G1;
        } else {
            hashMap2 = this.B1;
            dv6Var = this.C1;
        }
        HashMap hashMap3 = hashMap2;
        dv6 dv6Var2 = dv6Var;
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            ArrayList arrayList = (ArrayList) entry.getValue();
            ArrayList arrayList2 = (ArrayList) hashMap3.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                hashMap3.put(str, arrayList2);
            }
            arrayList2.addAll(arrayList);
            j7d j7dVar = new j7d();
            j7dVar.message = str;
            getConnectionsManager().sendRequest(j7dVar, new hd5(this, hashMap3, str, dv6Var2, j, i));
        }
    }

    public final void v5(long j, boolean z, boolean z2, boolean z3) {
        hyc hycVar = new hyc();
        hycVar.channel = j1(j);
        hycVar.enabled = z;
        hycVar.tabs = z2;
        hycVar.sidebar = z3;
        getConnectionsManager().sendRequest(hycVar, new ak7(this, (byte) 15), 64);
        getNotificationCenter().k(q28.A5, Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
    }

    public final boolean w() {
        return getUserConfig().a0 && !K3();
    }

    public final boolean w0(cp7 cp7Var) {
        if (cp7Var == null) {
            return false;
        }
        if ((cp7Var.g & 64) == 0) {
            return this.u4.contains(Integer.valueOf(cp7Var.a));
        }
        return true;
    }

    public final boolean w2(TLRPC.Dialog dialog) {
        if (dialog != null) {
            if (!dialog.unread_mark) {
                boolean z = dialog instanceof TLRPC.TL_dialogCommunity;
                long j = dialog.id;
                if (z) {
                    fn6 S0 = S0(-j);
                    if (S0.a > 0 || S0.b > 0) {
                    }
                } else {
                    TLRPC.Chat O0 = j < 0 ? O0(Long.valueOf(-j)) : null;
                    if (O0 != null && (O0.forum || (O0.monoforum && xg2.A(this.currentAccount, O0, 24)))) {
                        long j2 = O0.id;
                        h1e h1eVar = this.m4;
                        if (h1eVar.m(j2) != null) {
                            h1eVar.i(O0.id);
                            int[] iArr = h1e.w;
                            if (iArr[0] > 0 || (iArr[1] > 0 && !O0.monoforum)) {
                            }
                        } else if (dialog.unread_count > 0 || (dialog.unread_mentions_count > 0 && !O0.monoforum)) {
                        }
                    } else if (dialog.unread_count > 0 || (dialog.unread_mentions_count > 0 && !xg2.p0(O0))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x007a, code lost:
    
        r15 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        if (r20 != Integer.MAX_VALUE) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x0010, code lost:
    
        if (r20 != Integer.MAX_VALUE) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x007c, code lost:
    
        r16 = r15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w3(long j, int i, int i2, int i3, boolean z, long j2, int i4, boolean z2, int i5) {
        boolean z3 = false;
        boolean z4 = true;
        if (j2 == 0) {
            boolean z6 = getNotificationsController().X;
            if (cm3.B(j)) {
                if (i3 != 0) {
                    TLRPC.EncryptedChat c1 = c1(Integer.valueOf((int) (j & 4294967295L)));
                    ms7 messagesStorage = getMessagesStorage();
                    byte b = 0;
                    messagesStorage.a.b(new cq7(messagesStorage, j, i, i5, messagesStorage.K, i2, b));
                    getMessagesStorage().a.b(new bl7(this, j, i3, z, i4, i2, b));
                    if (c1 != null && c1.ttl > 0) {
                        int max = Math.max(getConnectionsManager().getCurrentTime(), i3);
                        ms7 messagesStorage2 = getMessagesStorage();
                        messagesStorage2.a.b(new jq7(messagesStorage2, c1.id, (ArrayList) null, 0, i3, max));
                    }
                    long j3 = (j2 == 0 || !F2(j)) ? 0L : j2;
                    if (z4) {
                        Utilities.d.b(new cl7(this, j2, j, j3, z2, i3, i));
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 0) {
                return;
            }
            Integer num = (Integer) this.U.get(Long.valueOf(j));
            if (num == null) {
                num = 0;
            }
            this.U.put(Long.valueOf(j), Integer.valueOf(Math.max(num.intValue(), i)));
            ms7 messagesStorage3 = getMessagesStorage();
            messagesStorage3.a.b(new cq7(messagesStorage3, j, i, i5, messagesStorage3.K, i2, (byte) 0));
            getMessagesStorage().a.b(new al7(this, j, i4, i, z, (byte) 0));
        }
    }

    public final void w4(ArrayList arrayList, long j) {
        int i = 0;
        int i2 = this.Z.get(j, 0);
        if (i2 != 0) {
            int size = arrayList.size();
            while (i < size) {
                if (((TLRPC.Message) arrayList.get(i)).id <= i2) {
                    arrayList.remove(i);
                    i--;
                    size--;
                }
                i++;
            }
        }
    }

    public final void w5(long j, boolean z) {
        lyc lycVar = new lyc();
        lycVar.channel = j1(j);
        lycVar.enabled = z;
        getConnectionsManager().sendRequest(lycVar, new ak7(this, (byte) 10), 64);
    }

    public final boolean x(TLRPC.Dialog dialog) {
        if (dialog == null) {
            return false;
        }
        if (cm3.B(dialog.id)) {
            return true;
        }
        boolean x = cm3.x(dialog);
        long j = dialog.id;
        if (!x) {
            if (j > 0) {
                return !xg2.v0(this.currentAccount, b2(Long.valueOf(j)));
            }
            return true;
        }
        TLRPC.Chat O0 = O0(Long.valueOf(-j));
        if (xg2.X(this.currentAccount, O0)) {
            return false;
        }
        return (O0 == null || !O0.megagroup) ? xg2.N(O0) && xg2.w(5, O0) : !O0.gigagroup || xg2.N(O0);
    }

    public final ArrayList x0(ArrayList arrayList) {
        if (!T3()) {
            return arrayList;
        }
        int i = 0;
        while (i < arrayList.size()) {
            TLRPC.TL_messages_stickerSet y0 = w1(this.currentAccount).y0((TLRPC.TL_messages_stickerSet) arrayList.get(i));
            if (y0 == null) {
                arrayList.remove(i);
                i--;
            } else {
                arrayList.set(i, y0);
            }
            i++;
        }
        return arrayList;
    }

    public final int x1() {
        boolean p = getUserConfig().p();
        ft ftVar = this.r4;
        return (p ? ftVar.x0 : ftVar.w0).f();
    }

    public final boolean x2(long j, boolean z) {
        return (z ? this.u0 : this.t0).contains(Long.valueOf(j));
    }

    public final void x3(long j, TLRPC.InputPeer inputPeer, long j2) {
        wp7 wp7Var;
        long j3;
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j);
        NativeByteBuffer nativeByteBuffer2 = null;
        if (dialog != null) {
            dialog.unread_mark = true;
            if (dialog.unread_count == 0) {
                wp7Var = this;
                j3 = j;
                wp7Var.t2(j3, 0L, null);
            } else {
                wp7Var = this;
                j3 = j;
            }
            wp7Var.getNotificationCenter().k(2, 256);
            wp7Var.getMessagesStorage().L1(j3, true);
            if (wp7Var.m0()) {
                wp7Var.o5(null);
                wp7Var.getNotificationCenter().k(q28.r, new Object[0]);
            }
        } else {
            wp7Var = this;
            j3 = j;
        }
        if (cm3.B(j3)) {
            return;
        }
        r7d r7dVar = new r7d();
        r7dVar.unread = true;
        if (inputPeer == null) {
            inputPeer = wp7Var.n1(j3);
        }
        if (inputPeer instanceof TLRPC.TL_inputPeerEmpty) {
            return;
        }
        b3c b3cVar = new b3c();
        b3cVar.peer = inputPeer;
        r7dVar.peer = b3cVar;
        if (j2 == 0) {
            try {
                nativeByteBuffer = new NativeByteBuffer(inputPeer.getObjectSize() + 12);
            } catch (Exception e) {
                exc = e;
            }
            try {
                nativeByteBuffer.writeInt32(9);
                nativeByteBuffer.writeInt64(j3);
                inputPeer.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                exc = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                lk4.g(exc, true);
                nativeByteBuffer = nativeByteBuffer2;
                j2 = wp7Var.getMessagesStorage().B(nativeByteBuffer);
                wp7Var.getConnectionsManager().sendRequest(r7dVar, new pk7(wp7Var, j2, (byte) 7));
            }
            j2 = wp7Var.getMessagesStorage().B(nativeByteBuffer);
        }
        wp7Var.getConnectionsManager().sendRequest(r7dVar, new pk7(wp7Var, j2, (byte) 7));
    }

    public final void x4(TLRPC.Dialog dialog) {
        if (dialog == null) {
            return;
        }
        long j = dialog.id;
        if (this.I.remove(dialog) && cm3.x(dialog)) {
            Utilities.d.b(new mk7(this, j, (byte) 7));
        }
        this.y.remove(dialog);
        this.K.remove(dialog);
        this.L.remove(dialog);
        this.J.remove(dialog);
        this.M.remove(dialog);
        this.P.remove(dialog);
        this.N.remove(dialog);
        this.O.remove(dialog);
        this.H.remove(dialog);
        int i = 0;
        while (true) {
            cp7[] cp7VarArr = this.Q;
            if (i >= cp7VarArr.length) {
                break;
            }
            cp7 cp7Var = cp7VarArr[i];
            if (cp7Var != null) {
                cp7Var.k.remove(dialog);
                this.Q[i].l.remove(dialog);
            }
            i++;
        }
        this.w4.remove(dialog);
        this.W.l(j);
        ArrayList arrayList = (ArrayList) this.w.get(dialog.folder_id);
        if (arrayList != null) {
            arrayList.remove(dialog);
        }
        y4(dialog);
    }

    public final void x5(final long j, final long j2, boolean z, boolean z2, final boolean z3, final Runnable runnable, final Runnable runnable2) {
        iyc iycVar = new iyc();
        iycVar.channel = j1(j);
        iycVar.enabled = z;
        iycVar.apply_to_invites = z2;
        if (z3) {
            iycVar.guard_bot = j2 != 0 ? s1(j2) : new TLRPC.TL_inputUserEmpty();
        }
        getConnectionsManager().sendRequest(iycVar, new RequestDelegate() { // from class: sn7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                Runnable runnable3 = runnable;
                if (tLObject != null) {
                    wp7 wp7Var = wp7.this;
                    wp7Var.f4((TLRPC.Updates) tLObject, false);
                    an.i3(new ao7(wp7Var, z3, j, j2, (byte) 0), 100L);
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
                if (tL_error == null || "CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                } else {
                    Runnable runnable4 = runnable2;
                    if (runnable4 != null) {
                        runnable4.run();
                    }
                }
            }
        }, 64);
    }

    public final void y(long j, int i, long j2) {
        dv6 dv6Var;
        dv6 dv6Var2;
        if (i >= 0) {
            dv6[] dv6VarArr = this.e0;
            if (i >= dv6VarArr.length || (dv6Var = dv6VarArr[i]) == null || (dv6Var2 = (dv6) dv6Var.f(j)) == null) {
                return;
            }
            dv6Var2.l(j2);
            if (dv6Var2.m() == 0) {
                dv6Var.l(j);
            }
        }
    }

    public final TLRPC.TL_messages_stickerSet y0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        if (T3() && tL_messages_stickerSet != null) {
            int i = 0;
            for (int i2 = 0; i2 < tL_messages_stickerSet.documents.size(); i2++) {
                try {
                    if (hh7.i4(tL_messages_stickerSet.documents.get(i2))) {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        nativeByteBuffer.position(0);
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = new TLRPC.TL_messages_stickerSet();
                        nativeByteBuffer.readInt32(true);
                        tL_messages_stickerSet2.readParams(nativeByteBuffer, true);
                        nativeByteBuffer.reuse();
                        while (i < tL_messages_stickerSet2.documents.size()) {
                            try {
                                if (hh7.i4(tL_messages_stickerSet2.documents.get(i))) {
                                    tL_messages_stickerSet2.documents.remove(i);
                                    tL_messages_stickerSet2.packs.remove(i);
                                    i--;
                                    if (tL_messages_stickerSet2.documents.isEmpty()) {
                                        return null;
                                    }
                                }
                                i++;
                            } catch (Exception e) {
                                e = e;
                                tL_messages_stickerSet = tL_messages_stickerSet2;
                                e.printStackTrace();
                                return tL_messages_stickerSet;
                            }
                        }
                        return tL_messages_stickerSet2;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
            return tL_messages_stickerSet;
        }
        return tL_messages_stickerSet;
    }

    public final TLRPC.Chat y1(long j) {
        TLRPC.Chat O0;
        TLRPC.Chat O02;
        TLRPC.Chat O03 = O0(Long.valueOf(j));
        if (O03 != null && (O02 = O0(Long.valueOf(O03.linked_monoforum_id))) != null) {
            return O02;
        }
        Long l = (Long) this.f.get(Long.valueOf(j));
        if (l == null || (O0 = O0(l)) == null) {
            return null;
        }
        return O0;
    }

    public final boolean y2(cp7 cp7Var) {
        if (cp7Var == null || (cp7Var.g & 64) != 0) {
            return false;
        }
        return this.u4.contains(Integer.valueOf(cp7Var.a));
    }

    public final void y3(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.X.f(j);
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                hh7 hh7Var = (hh7) arrayList2.get(i);
                if (hh7Var != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList.size()) {
                            if (hh7Var.i1() == ((Integer) arrayList.get(i2)).intValue()) {
                                hh7Var.Z = true;
                                break;
                            }
                            i2++;
                        }
                    }
                }
            }
        }
    }

    public final void y4(TLRPC.Dialog dialog) {
        ArrayList arrayList;
        ArrayList arrayList2;
        long j = dialog.id;
        dv6 dv6Var = this.x;
        if (j > 0) {
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                long j2 = b2.linked_community_id;
                if (j2 == 0 || (arrayList2 = (ArrayList) dv6Var.f(j2)) == null) {
                    return;
                }
                arrayList2.remove(dialog);
                return;
            }
            return;
        }
        TLRPC.Chat O0 = O0(Long.valueOf(-j));
        if (O0 != null) {
            long j3 = O0.linked_community_id;
            if (j3 == 0 || (arrayList = (ArrayList) dv6Var.f(j3)) == null) {
                return;
            }
            arrayList.remove(dialog);
        }
    }

    public final void y5(long j, int i, boolean z, zs2 zs2Var) {
        mad madVar = new mad();
        madVar.peer = n1(j);
        madVar.enabled = z;
        if (i > 0) {
            madVar.request_msg_id = i;
            madVar.flags |= 1;
        }
        getConnectionsManager().sendRequestTyped(madVar, null, new pm7(this, zs2Var, (byte) 0), 64);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z(long j, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, kb5 kb5Var) {
        TLRPC.InputChatPhoto inputChatPhoto;
        n3d n3dVar;
        if (tL_inputChatPhoto != null) {
            inputChatPhoto = tL_inputChatPhoto;
        } else if (inputFile == null && inputFile2 == null && videoSize == null) {
            inputChatPhoto = new TLRPC.TL_inputChatPhotoEmpty();
        } else {
            TLRPC.TL_inputChatUploadedPhoto tL_inputChatUploadedPhoto = new TLRPC.TL_inputChatUploadedPhoto();
            if (inputFile != null) {
                tL_inputChatUploadedPhoto.file = inputFile;
                tL_inputChatUploadedPhoto.flags |= 1;
            }
            if (inputFile2 != null) {
                tL_inputChatUploadedPhoto.video = inputFile2;
                int i = tL_inputChatUploadedPhoto.flags;
                tL_inputChatUploadedPhoto.video_start_ts = d;
                tL_inputChatUploadedPhoto.flags = i | 6;
            }
            if (videoSize != null) {
                tL_inputChatUploadedPhoto.video_emoji_markup = videoSize;
                tL_inputChatUploadedPhoto.flags |= 8;
            }
            inputChatPhoto = tL_inputChatUploadedPhoto;
        }
        if (xg2.S(this.currentAccount, j)) {
            dxc dxcVar = new dxc();
            dxcVar.channel = j1(j);
            dxcVar.photo = inputChatPhoto;
            n3dVar = dxcVar;
        } else {
            n3d n3dVar2 = new n3d();
            n3dVar2.chat_id = j;
            n3dVar2.photo = inputChatPhoto;
            n3dVar = n3dVar2;
        }
        getConnectionsManager().sendRequest(n3dVar, new qm7(this, tL_inputChatPhoto, fileLocation, fileLocation2, str, j, kb5Var), 64);
    }

    public final void z1(final long j, final long j2, final int i, final boolean z, final fy2 fy2Var) {
        String str;
        String str2;
        if (z) {
            str = "reaction_mentions";
            str2 = "reaction_mentions_topics";
        } else {
            str = "poll_votes_mentions";
            str2 = "poll_votes_mentions_topics";
        }
        final String str3 = str;
        final String str4 = str2;
        final boolean z2 = !z;
        getMessagesStorage().a.b(new Runnable() { // from class: om7
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:20:0x00be  */
            /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                boolean z3;
                boolean z4;
                f7d f7dVar;
                SQLiteCursor queryFinalized;
                int i2;
                String str5 = str4;
                String str6 = str3;
                long j3 = j2;
                wp7 wp7Var = wp7.this;
                long j4 = j;
                boolean z6 = z;
                fy2 fy2Var2 = fy2Var;
                try {
                    if (j3 != 0) {
                        SQLiteDatabase sQLiteDatabase = wp7Var.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT message_id FROM " + str5 + " WHERE state = 1 AND dialog_id = " + j4 + " AND topic_id = " + j3 + " LIMIT 1", new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = wp7Var.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        queryFinalized = sQLiteDatabase2.queryFinalized("SELECT message_id FROM " + str6 + " WHERE state = 1 AND dialog_id = " + j4 + " LIMIT 1", new Object[0]);
                    }
                    if (queryFinalized.next()) {
                        i2 = queryFinalized.intValue(0);
                        z4 = false;
                    } else {
                        i2 = 0;
                        z4 = true;
                    }
                    try {
                        queryFinalized.dispose();
                        if (i2 != 0) {
                            if (z6) {
                                ms7 messagesStorage = wp7Var.getMessagesStorage();
                                messagesStorage.getClass();
                                messagesStorage.K(new cr7(messagesStorage, j4, j3, i2, (byte) 7));
                            }
                            if (z2) {
                                ms7 messagesStorage2 = wp7Var.getMessagesStorage();
                                messagesStorage2.getClass();
                                messagesStorage2.K(new cr7(messagesStorage2, j4, j3, i2, (byte) 6));
                            }
                            an.h3(new on7(fy2Var2, i2, (byte) 0));
                        }
                    } catch (SQLiteException e) {
                        e = e;
                        z3 = z4;
                        e.printStackTrace();
                        z4 = z3;
                        if (z4) {
                        }
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    z3 = true;
                }
                if (z4) {
                    return;
                }
                int i3 = i;
                if (z6) {
                    g7d g7dVar = new g7d();
                    g7dVar.peer = wp7Var.getMessagesController().n1(j4);
                    g7dVar.limit = 1;
                    g7dVar.add_offset = i3 - 1;
                    f7dVar = g7dVar;
                    f7dVar = g7dVar;
                    if (wp7Var.F2(j4) && j3 != 0) {
                        g7dVar.saved_peer_id = wp7Var.n1(j3);
                        f7dVar = g7dVar;
                    }
                } else {
                    f7d f7dVar2 = new f7d();
                    f7dVar2.peer = wp7Var.getMessagesController().n1(j4);
                    f7dVar2.limit = 1;
                    f7dVar2.add_offset = i3 - 1;
                    f7dVar = f7dVar2;
                }
                wp7Var.getConnectionsManager().sendRequestTyped(f7dVar, new oc((byte) 0), new i35(fy2Var2, (byte) 19));
            }
        });
    }

    public final boolean z2(long j) {
        if (j >= 0) {
            return nee.w(b2(Long.valueOf(j)));
        }
        TLRPC.Chat O0 = O0(Long.valueOf(-j));
        return O0 != null && O0.forum;
    }

    public final void z3(long j) {
        this.c4.edit().putBoolean("dialog_bar_replied" + j, true).apply();
        an.h3(new mk7(this, j, (byte) 8));
    }

    public final void z4(cp7 cp7Var) {
        this.L0.remove(cp7Var);
        this.O0.remove(cp7Var.a);
        Integer valueOf = Integer.valueOf(cp7Var.a);
        HashSet hashSet = this.u4;
        if (hashSet.remove(valueOf)) {
            R4();
        }
        if (hashSet.contains(0)) {
            o5(null);
        }
        getNotificationCenter().k(q28.P2, new Object[0]);
    }

    public final void z5(long j, boolean z) {
        jzc jzcVar = new jzc();
        jzcVar.community = j1(j);
        jzcVar.collapsed = z;
        TLRPC.Chat O0 = O0(Long.valueOf(j));
        byte b = 2;
        byte b2 = 0;
        if (O0 != null) {
            O0.collapsed_in_dialogs = z;
            h4(O0, true);
            o5(null);
            getNotificationCenter().k(q28.c6, Long.valueOf(j), Boolean.valueOf(z));
            getNotificationCenter().k(q28.r, new Object[0]);
        }
        getConnectionsManager().sendRequestTypedAndProcessUpdates(jzcVar, new oc(b2), new js0(b));
    }
}
