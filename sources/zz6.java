// default package

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.LruCache;
import android.util.SparseArray;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.OpenAttachedMenuBotReceiver;
import org.telegram.messenger.OpenChatReceiver;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zz6 extends ph0 {
    public static final Pattern X1 = Pattern.compile("\\*\\*(.+?)\\*\\*");
    public static final Pattern Y1 = Pattern.compile("__(.+?)__");
    public static final Pattern Z1 = Pattern.compile("\\|\\|(.+?)\\|\\|");
    public static final Pattern a2 = Pattern.compile("~~(.+?)~~");
    public static final String b2 = "org.telegram.messenger.SHORTCUT_SHARE";
    public static volatile zz6[] c2 = new zz6[4];
    public static final Object[] d2 = new Object[4];
    public static Paint e2;
    public static Paint f2;
    public static RectF g2;
    private static Path h2;
    public static final boolean i2;
    public static final wf6 j2;
    public static final Pattern k2;
    public final boolean[] A0;
    public boolean A1;
    public final boolean[] B0;
    public final HashMap B1;
    public TLRPC.Document C0;
    public final sp6 C1;
    public final ow9 D0;
    public final HashMap D1;
    public final ArrayList E0;
    public final sp6 E1;
    public final ArrayList F0;
    public final HashMap F1;
    public boolean G0;
    public final HashSet G1;
    public TLRPC.TL_help_premiumPromo H;
    public final long[] H0;
    public boolean H1;
    public boolean I;
    public final ArrayList[] I0;
    public final ArrayList I1;
    public int J;
    public final Long[] J0;
    public final ArrayList J1;
    public final ArrayList[] K;
    public final boolean[] K0;
    public final ArrayList K1;
    public final sp6[] L;
    public final boolean[] L0;
    public boolean L1;
    public final sp6 M;
    public final HashSet M0;
    public boolean M1;
    public final sp6 N;
    public boolean N0;
    public boolean N1;
    public final ArrayList O;
    public final HashMap O0;
    public boolean O1;
    public final ArrayList P;
    public int P0;
    public a2c P1;
    public final sp6 Q;
    public int Q0;
    public a2c Q1;
    public final ConcurrentHashMap R;
    public long R0;
    public a2c R1;
    public TLRPC.TL_messages_stickerSet S;
    public long S0;
    public a2c S1;
    public TLRPC.TL_messages_stickerSet T;
    public long T0;
    public boolean T1;
    public final HashMap U;
    public af9 U0;
    public final sp6 U1;
    public final sp6 V;
    public int V0;
    public final HashMap V1;
    public final HashSet W;
    public int W0;
    public final LruCache W1;
    public final sp6 X;
    public k2d X0;
    public final Runnable[] Y;
    public bxb Y0;
    public final boolean[] Z;
    public int Z0;
    public long a;
    public final boolean[] a0;
    public final int[] a1;
    public esb b;
    public final long[] b0;
    public final boolean[] b1;
    public boolean c;
    public final int[] c0;
    public final ArrayList c1;
    public boolean d;
    public final HashMap d0;
    public final ArrayList d1;
    public int e;
    public final HashMap e0;
    public ArrayList e1;
    public int f;
    public final int[] f0;
    public final SparseArray[] f1;
    public sp6 g0;
    public final ArrayList g1;
    public final ArrayList h;
    public HashMap h0;
    public String h1;
    public HashMap i0;
    public int i1;
    public final ArrayList[] j0;
    public boolean j1;
    public final boolean[] k0;
    public boolean k1;
    public final boolean[] l0;
    public boolean l1;
    public ArrayList m0;
    public ArrayList m1;
    public final ArrayList n;
    public boolean n0;
    public ArrayList n1;
    public boolean o0;
    public ArrayList o1;
    public boolean p0;
    public ArrayList p1;
    public boolean q0;
    public boolean q1;
    public final HashMap r;
    public boolean r0;
    public boolean r1;
    public String s;
    public boolean s0;
    public final HashMap s1;
    public final long[] t0;
    public final sp6 t1;
    public final int[] u0;
    public final sp6 u1;
    public boolean v0;
    public SharedPreferences v1;
    public boolean w;
    public final ArrayList[] w0;
    public final sp6 w1;
    public int x;
    public final sp6[] x0;
    public final sp6 x1;
    public boolean y;
    public final ArrayList[] y0;
    public final sp6 y1;
    public final ArrayList[] z0;
    public final SharedPreferences z1;

    static {
        for (int i = 0; i < 4; i++) {
            d2[i] = new Object();
        }
        i2 = true;
        j2 = new wf6((byte) 9);
        k2 = Pattern.compile("(?<![A-Za-z0-9_+/=:-])(?:-?[0-9]{1,10}:[0-9a-fA-F]{64}|[A-Za-z0-9_+/-]{48})(?![A-Za-z0-9_+/=:-])");
    }

    public zz6(int i) {
        super(i);
        SharedPreferences l;
        String key;
        long longValue;
        SerializedData serializedData;
        boolean z;
        this.b = new esb();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new HashMap();
        boolean z2 = false;
        byte b = 1;
        this.K = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(0), new ArrayList(), new ArrayList(), new ArrayList()};
        this.L = new sp6[]{new sp6(), new sp6(), new sp6(), new sp6(), new sp6(), new sp6()};
        this.M = new sp6();
        this.N = new sp6();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new sp6();
        this.R = new ConcurrentHashMap(100, 1.0f, 1);
        this.S = null;
        this.T = null;
        this.U = new HashMap();
        this.V = new sp6();
        this.W = new HashSet();
        this.X = new sp6();
        this.Y = new Runnable[7];
        this.Z = new boolean[7];
        this.a0 = new boolean[7];
        this.b0 = new long[7];
        this.c0 = new int[7];
        this.d0 = new HashMap();
        this.e0 = new HashMap();
        this.f0 = new int[7];
        this.g0 = new sp6();
        this.h0 = new HashMap();
        this.i0 = new HashMap();
        this.j0 = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList()};
        byte b3 = 9;
        this.k0 = new boolean[9];
        this.l0 = new boolean[9];
        this.m0 = new ArrayList();
        this.t0 = new long[2];
        this.u0 = new int[2];
        this.w0 = new ArrayList[]{new ArrayList(), new ArrayList()};
        this.x0 = new sp6[]{new sp6(), new sp6()};
        this.y0 = new ArrayList[]{new ArrayList(), new ArrayList()};
        this.z0 = new ArrayList[]{new ArrayList(), new ArrayList()};
        this.A0 = new boolean[2];
        this.B0 = new boolean[2];
        this.E0 = new ArrayList();
        this.F0 = new ArrayList();
        this.H0 = new long[4];
        this.I0 = new ArrayList[4];
        this.J0 = new Long[4];
        this.K0 = new boolean[4];
        this.L0 = new boolean[4];
        this.M0 = new HashSet();
        this.O0 = new HashMap();
        this.a1 = new int[]{0, 0};
        this.b1 = new boolean[]{false, false};
        this.c1 = new ArrayList();
        this.d1 = new ArrayList();
        this.e1 = new ArrayList();
        this.f1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.g1 = new ArrayList();
        this.m1 = new ArrayList();
        this.n1 = new ArrayList();
        this.o1 = new ArrayList();
        this.p1 = new ArrayList();
        this.s1 = new HashMap();
        this.t1 = new sp6();
        this.u1 = new sp6();
        this.w1 = new sp6();
        this.x1 = new sp6();
        this.y1 = new sp6();
        this.B1 = new HashMap();
        this.C1 = new sp6();
        this.D1 = new HashMap();
        this.E1 = new sp6();
        this.F1 = new HashMap();
        this.G1 = new HashSet();
        this.H1 = false;
        this.I1 = new ArrayList();
        this.J1 = new ArrayList();
        this.K1 = new ArrayList();
        this.T1 = false;
        this.U1 = new sp6();
        this.V1 = new HashMap();
        this.W1 = new LruCache(25);
        if (this.currentAccount == 0) {
            l = a.b.getSharedPreferences("drafts", 0);
            this.z1 = l;
        } else {
            l = oq1.l(new StringBuilder("drafts"), this.currentAccount, a.b, 0);
            this.z1 = l;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ?> entry : l.getAll().entrySet()) {
            try {
                key = entry.getKey();
                longValue = Utilities.B(key).longValue();
                serializedData = new SerializedData(Utilities.w((String) entry.getValue()));
            } catch (Exception unused) {
            }
            if (key.startsWith("r_")) {
                z = false;
            } else {
                z = key.startsWith("rt_");
                if (!z) {
                    d1c TLdeserialize = d1c.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    if (TLdeserialize != null) {
                        sp6 sp6Var = (sp6) this.x1.f(longValue);
                        if (sp6Var == null) {
                            sp6Var = new sp6();
                            this.x1.k(longValue, sp6Var);
                        }
                        sp6Var.k(key.startsWith("t_") ? Utilities.B(key.substring(key.lastIndexOf(95) + 1)).longValue() : 0L, TLdeserialize);
                    }
                    serializedData.cleanup();
                }
            }
            TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            if (TLdeserialize2 != null) {
                TLdeserialize2.readAttachPath(serializedData, getUserConfig().n);
                sp6 sp6Var2 = (sp6) this.y1.f(longValue);
                if (sp6Var2 == null) {
                    sp6Var2 = new sp6();
                    this.y1.k(longValue, sp6Var2);
                }
                sp6Var2.k(z ? Utilities.A(key.substring(key.lastIndexOf(95) + 1)).intValue() : 0, TLdeserialize2);
                if (TLdeserialize2.reply_to != null) {
                    arrayList.add(TLdeserialize2);
                }
            }
            serializedData.cleanup();
        }
        if (!arrayList.isEmpty()) {
            getMessagesStorage().a.b(new my6(this, arrayList, b));
        }
        f1("tg_placeholders_android", false, true);
        SharedPreferences l2 = oq1.l(new StringBuilder("emojithemes_config_"), this.currentAccount, a.b, 0);
        int i3 = l2.getInt("count", 0);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new hg2(y24.b(this.currentAccount)));
        for (int i4 = 0; i4 < i3; i4++) {
            SerializedData serializedData2 = new SerializedData(Utilities.w(l2.getString("theme_" + i4, "")));
            try {
                y24 c = y24.c(this.currentAccount, TLRPC.Theme.TLdeserialize(serializedData2, serializedData2.readInt32(true), true));
                if (c.f.size() >= 4) {
                    arrayList2.add(new hg2(c));
                }
                tg2.s.b(new ay4(this, arrayList2, z2, b3));
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }
        Y0(false);
        J0(false);
        J0(true);
        this.D0 = new ow9(this.currentAccount);
        this.e = getMessagesController().d4.getInt("menuBotsUpdateDate", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0026 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean B(int i, ArrayList arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i3);
                int i4 = messageEntity.offset;
                if (z) {
                    if (i4 >= i) {
                        continue;
                    }
                    if (i4 + messageEntity.length <= i) {
                        return true;
                    }
                } else {
                    if (i4 > i) {
                        continue;
                    }
                    if (i4 + messageEntity.length <= i) {
                    }
                }
            }
        }
        return false;
    }

    public static boolean B0(h4c h4cVar) {
        if (h4cVar != null) {
            return h4cVar.tone == null && TextUtils.isEmpty(h4cVar.to_lang) && !h4cVar.emojify;
        }
        return true;
    }

    public static boolean C0(int i, long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            String n = zt6.n(j, i == 0 ? "sdid_" : "bdid_");
            List l = tta.l(a.b);
            for (int i3 = 0; i3 < l.size(); i3++) {
                if (((ota) l.get(i3)).b.equals(n)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharacterStyle M(CharacterStyle characterStyle, oke okeVar, oke okeVar2, boolean z) {
        oke okeVar3 = new oke(okeVar);
        if (okeVar2 != null) {
            if (z) {
                okeVar3.c(okeVar2);
            } else {
                okeVar3.a = okeVar2.a;
                okeVar3.d = okeVar2.d;
            }
        }
        if (characterStyle instanceof pke) {
            return new pke(okeVar3, 0);
        }
        if (characterStyle instanceof b7f) {
            return new b7f(((b7f) characterStyle).getURL(), okeVar3);
        }
        return null;
    }

    public static boolean N(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.size() != arrayList2.size()) {
            return false;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i);
            TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList2.get(i);
            if (messageEntity.getClass() != messageEntity2.getClass() || messageEntity.offset != messageEntity2.offset || messageEntity.length != messageEntity2.length || !TextUtils.equals(messageEntity.url, messageEntity2.url) || !TextUtils.equals(messageEntity.language, messageEntity2.language) || (((messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName) && ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id != ((TLRPC.TL_inputMessageEntityMentionName) messageEntity2).user_id) || (((messageEntity instanceof TLRPC.TL_messageEntityMentionName) && ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id != ((TLRPC.TL_messageEntityMentionName) messageEntity2).user_id) || ((messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) && ((TLRPC.TL_messageEntityCustomEmoji) messageEntity).document_id != ((TLRPC.TL_messageEntityCustomEmoji) messageEntity2).document_id)))) {
                return false;
            }
        }
        return true;
    }

    public static void P1(ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || (message.action instanceof qfc)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
    }

    public static ArrayList X0(SharedPreferences sharedPreferences) {
        int i = sharedPreferences.getInt("count", 0);
        ArrayList arrayList = new ArrayList(i);
        if (i > 0) {
            for (int i3 = 0; i3 < i; i3++) {
                SerializedData serializedData = new SerializedData(Utilities.w(sharedPreferences.getString("object_" + i3, "")));
                try {
                    arrayList.add(TLRPC.Reaction.TLdeserialize(serializedData, serializedData.readInt32(true), true));
                } catch (Throwable th) {
                    ug4.g(th, true);
                }
            }
        }
        return arrayList;
    }

    public static void X1(SharedPreferences sharedPreferences, long j, ArrayList arrayList) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", arrayList.size());
        edit.putLong("hash", j);
        for (int i = 0; i < arrayList.size(); i++) {
            TLObject tLObject = (TLObject) arrayList.get(i);
            SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData);
            edit.putString("object_" + i, Utilities.f(serializedData.toByteArray()));
        }
        edit.apply();
    }

    public static void a(ArrayList arrayList, CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt) {
        if (arrayList != null) {
            Spannable spannable = (Spannable) charSequence;
            for (nn nnVar : (nn[]) spannable.getSpans(0, spannable.length(), nn.class)) {
                if (nnVar != null) {
                    spannable.removeSpan(nnVar);
                }
            }
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i);
                if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                    int i3 = messageEntity.offset;
                    int i4 = messageEntity.length + i3;
                    if (i3 < i4 && i4 <= spannable.length()) {
                        spannable.setSpan(tL_messageEntityCustomEmoji.document != null ? new nn(tL_messageEntityCustomEmoji.document, fontMetricsInt) : new nn(tL_messageEntityCustomEmoji.document_id, fontMetricsInt), i3, i4, 33);
                    }
                }
            }
        }
    }

    public static wac c0(TLRPC.StickerSet stickerSet) {
        if (stickerSet == null) {
            return null;
        }
        wac wacVar = new wac();
        wacVar.id = stickerSet.id;
        wacVar.access_hash = stickerSet.access_hash;
        return wacVar;
    }

    public static TLRPC.TL_inputStickerSetItem d0(TLRPC.Document document, String str) {
        TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
        z5c z5cVar = new z5c((byte) 0);
        tL_inputStickerSetItem.document = z5cVar;
        z5cVar.id = document.id;
        z5cVar.access_hash = document.access_hash;
        z5cVar.file_reference = document.file_reference;
        tL_inputStickerSetItem.emoji = str;
        return tL_inputStickerSetItem;
    }

    public static void e(int i, int i3, int i4, ArrayList arrayList) {
        if ((i & 256) != 0) {
            TLRPC.TL_messageEntitySpoiler tL_messageEntitySpoiler = new TLRPC.TL_messageEntitySpoiler();
            tL_messageEntitySpoiler.offset = i3;
            tL_messageEntitySpoiler.length = i4 - i3;
            arrayList.add(tL_messageEntitySpoiler);
        }
        if ((i & 1) != 0) {
            TLRPC.TL_messageEntityBold tL_messageEntityBold = new TLRPC.TL_messageEntityBold();
            tL_messageEntityBold.offset = i3;
            tL_messageEntityBold.length = i4 - i3;
            arrayList.add(tL_messageEntityBold);
        }
        if ((i & 2) != 0) {
            TLRPC.TL_messageEntityItalic tL_messageEntityItalic = new TLRPC.TL_messageEntityItalic();
            tL_messageEntityItalic.offset = i3;
            tL_messageEntityItalic.length = i4 - i3;
            arrayList.add(tL_messageEntityItalic);
        }
        if ((i & 4) != 0) {
            TLRPC.TL_messageEntityCode tL_messageEntityCode = new TLRPC.TL_messageEntityCode();
            tL_messageEntityCode.offset = i3;
            tL_messageEntityCode.length = i4 - i3;
            arrayList.add(tL_messageEntityCode);
        }
        if ((i & 8) != 0) {
            TLRPC.TL_messageEntityStrike tL_messageEntityStrike = new TLRPC.TL_messageEntityStrike();
            tL_messageEntityStrike.offset = i3;
            tL_messageEntityStrike.length = i4 - i3;
            arrayList.add(tL_messageEntityStrike);
        }
        if ((i & 16) != 0) {
            TLRPC.TL_messageEntityUnderline tL_messageEntityUnderline = new TLRPC.TL_messageEntityUnderline();
            tL_messageEntityUnderline.offset = i3;
            tL_messageEntityUnderline.length = i4 - i3;
            arrayList.add(tL_messageEntityUnderline);
        }
    }

    public static zz6 e0(int i) {
        zz6 zz6Var;
        zz6 zz6Var2 = c2[i];
        if (zz6Var2 != null) {
            return zz6Var2;
        }
        synchronized (d2) {
            zz6Var = c2[i];
            if (zz6Var == null) {
                zz6[] zz6VarArr = c2;
                zz6 zz6Var3 = new zz6(i);
                zz6VarArr[i] = zz6Var3;
                zz6Var = zz6Var3;
            }
        }
        return zz6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(pke pkeVar, int i, int i3, Spannable spannable, boolean z) {
        oke okeVar;
        int i4;
        try {
            int i5 = i;
            int i6 = i3;
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(i5, i6, CharacterStyle.class);
            if (characterStyleArr != null && characterStyleArr.length > 0) {
                int i7 = 0;
                int i8 = 0;
                while (i8 < characterStyleArr.length) {
                    CharacterStyle characterStyle = characterStyleArr[i8];
                    oke okeVar2 = pkeVar != null ? pkeVar.b : new oke();
                    if (characterStyle instanceof pke) {
                        okeVar = ((pke) characterStyle).b;
                    } else if (characterStyle instanceof b7f) {
                        okeVar = ((b7f) characterStyle).a;
                        if (okeVar == null) {
                            okeVar = new oke();
                        }
                    } else {
                        i8++;
                        i7 = 0;
                    }
                    if (okeVar != null) {
                        int spanStart = spannable.getSpanStart(characterStyle);
                        int spanEnd = spannable.getSpanEnd(characterStyle);
                        spannable.removeSpan(characterStyle);
                        if (spanStart <= i5) {
                            if (spanStart != i5) {
                                spannable.setSpan(M(characterStyle, okeVar, null, z), spanStart, i5, 33);
                            }
                            if (spanEnd > i5) {
                                if (pkeVar != null) {
                                    spannable.setSpan(M(characterStyle, okeVar, okeVar2, z), i5, Math.min(spanEnd, i6), 33);
                                }
                                i4 = spanEnd;
                                if (spanEnd >= i6) {
                                    if (spanEnd != i6) {
                                        spannable.setSpan(M(characterStyle, okeVar, null, z), i6, spanEnd, 33);
                                    }
                                    if (i6 > spanStart && spanEnd <= i5) {
                                        if (pkeVar != null) {
                                            spannable.setSpan(M(characterStyle, okeVar, okeVar2, z), spanStart, Math.min(spanEnd, i6), 33);
                                        }
                                        i5 = i4;
                                        i6 = spanStart;
                                    }
                                }
                                i5 = i4;
                            }
                        } else if (i6 > spanEnd) {
                            spannable.setSpan(M(characterStyle, okeVar, okeVar2, z), spanStart, spanEnd, 33);
                            if (pkeVar != null) {
                                spannable.setSpan(new pke(new oke(okeVar2), i7), spanEnd, i6, 33);
                            }
                            i6 = spanStart;
                        }
                        i4 = i5;
                        if (spanEnd >= i6) {
                        }
                        i5 = i4;
                    }
                    i8++;
                    i7 = 0;
                }
            }
            if (pkeVar == null || i5 >= i6 || i5 >= spannable.length()) {
                return;
            }
            spannable.setSpan(pkeVar, i5, Math.min(spannable.length(), i6), 33);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public static void g(dc7 dc7Var, Spannable spannable) {
        j(dc7Var.k.entities, dc7Var.v, spannable, -1);
    }

    public static void h(d1c d1cVar, SpannableString spannableString) {
        j(d1cVar.entities, d1cVar.message, spannableString, ex7.m4);
    }

    public static CharSequence h2(int i, int i3, CharSequence charSequence) {
        return charSequence instanceof SpannableStringBuilder ? charSequence.subSequence(i, i3) : charSequence instanceof SpannedString ? ((SpannedString) charSequence).subSequence(i, i3) : TextUtils.substring(charSequence, i, i3);
    }

    public static void i(ArrayList arrayList, CharSequence charSequence, Spannable spannable) {
        j(arrayList, charSequence, spannable, -1);
    }

    public static int i0(TLRPC.Message message) {
        if (message == null) {
            return -1;
        }
        TLRPC.MessageMedia s1 = dc7.s1(message);
        if (s1 instanceof TLRPC.TL_messageMediaPoll) {
            return 8;
        }
        if (s1 instanceof TLRPC.TL_messageMediaPhoto) {
            return 0;
        }
        if (!(s1 instanceof TLRPC.TL_messageMediaDocument)) {
            if (!message.entities.isEmpty()) {
                for (int i = 0; i < message.entities.size(); i++) {
                    TLRPC.MessageEntity messageEntity = message.entities.get(i);
                    if ((messageEntity instanceof TLRPC.TL_messageEntityUrl) || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntityEmail)) {
                        return 3;
                    }
                }
            }
            return -1;
        }
        TLRPC.Document document = s1.document;
        if (document == null) {
            return -1;
        }
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        for (int i3 = 0; i3 < document.attributes.size(); i3++) {
            u0c u0cVar = document.attributes.get(i3);
            if (u0cVar instanceof b1c) {
                z = u0cVar.round_message;
                z3 = !z;
                z2 = z;
            } else if (u0cVar instanceof v0c) {
                z4 = true;
            } else if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                z = u0cVar.voice;
                z6 = !z;
            } else if (u0cVar instanceof a1c) {
                z5 = true;
            }
        }
        if (z || z2) {
            return 2;
        }
        if (z3 && !z4 && !z5) {
            return 0;
        }
        if (z5) {
            return -1;
        }
        if (z4) {
            return 5;
        }
        return z6 ? 4 : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void j(ArrayList arrayList, CharSequence charSequence, Spannable spannable, int i) {
        int i3;
        ArrayList arrayList2;
        ArrayList v0;
        int i4;
        int i5;
        int i6;
        int i7;
        for (pke pkeVar : (pke[]) spannable.getSpans(0, spannable.length(), pke.class)) {
            spannable.removeSpan(pkeVar);
        }
        int i8 = 1;
        int i9 = 100;
        if (arrayList == null || arrayList.size() <= 100) {
            if (arrayList == null || arrayList.isEmpty() || charSequence == null || charSequence.length() == 0 || arrayList.size() > 1000) {
                i3 = 1;
                arrayList2 = new ArrayList();
            } else {
                ArrayList arrayList3 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i10);
                    if (messageEntity != null) {
                        arrayList3.add(messageEntity);
                    }
                }
                Collections.sort(arrayList3, new wf6((byte) 14));
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                int i11 = 0;
                int i12 = 0;
                loop3: while (true) {
                    if (i11 < size2) {
                        TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList3.get(i11);
                        if (messageEntity2.length <= 0 || (i6 = messageEntity2.offset) < 0 || i6 >= charSequence.length() || (messageEntity2 instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                            i3 = i8;
                            i5 = i9;
                        } else {
                            oke okeVar = new oke();
                            int i13 = messageEntity2.offset;
                            okeVar.b = i13;
                            okeVar.c = Math.min(messageEntity2.length, charSequence.length() - okeVar.b) + i13;
                            if (messageEntity2 instanceof TLRPC.TL_messageEntitySpoiler) {
                                i7 = 256;
                                okeVar.a = 256;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityStrike) {
                                i7 = 8;
                                okeVar.a = 8;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUnderline) {
                                i7 = 16;
                                okeVar.a = 16;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBold) {
                                okeVar.a = i8;
                                i7 = i8;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityItalic) {
                                i7 = 2;
                                okeVar.a = 2;
                            } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityCode) || (messageEntity2 instanceof TLRPC.TL_messageEntityPre)) {
                                i7 = 4;
                                okeVar.a = 4;
                            } else {
                                if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                    okeVar.a = 64;
                                    okeVar.d = messageEntity2;
                                } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                    okeVar.a = 64;
                                    okeVar.d = messageEntity2;
                                } else {
                                    i7 = 128;
                                    okeVar.a = 128;
                                    okeVar.d = messageEntity2;
                                }
                                i7 = 64;
                            }
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                i7 |= 1024;
                                okeVar.a = i7;
                            }
                            okeVar.a = i7 & i;
                            int size3 = arrayList4.size();
                            int i14 = 0;
                            while (true) {
                                if (i14 >= size3) {
                                    i3 = i8;
                                    if (okeVar.b < okeVar.c) {
                                        i5 = 100;
                                        if (arrayList4.size() >= 100) {
                                            break;
                                        } else {
                                            arrayList4.add(okeVar);
                                        }
                                    } else {
                                        i5 = 100;
                                    }
                                } else {
                                    i12++;
                                    if (i12 > 10000) {
                                        i3 = i8;
                                        break loop3;
                                    }
                                    oke okeVar2 = (oke) arrayList4.get(i14);
                                    int i15 = okeVar.b;
                                    i3 = i8;
                                    int i16 = okeVar2.b;
                                    if (i15 > i16) {
                                        int i17 = okeVar2.c;
                                        if (i15 >= i17) {
                                            continue;
                                        } else if (okeVar.c >= i17) {
                                            if (arrayList4.size() >= i9) {
                                                break loop3;
                                            }
                                            oke okeVar3 = new oke(okeVar);
                                            okeVar3.c(okeVar2);
                                            okeVar3.c = okeVar2.c;
                                            i14++;
                                            arrayList4.add(i14, okeVar3);
                                            size3++;
                                            int i18 = okeVar.b;
                                            okeVar.b = okeVar2.c;
                                            okeVar2.c = i18;
                                        } else {
                                            if (arrayList4.size() > 98) {
                                                break loop3;
                                            }
                                            oke okeVar4 = new oke(okeVar);
                                            okeVar4.c(okeVar2);
                                            arrayList4.add(i14 + 1, okeVar4);
                                            oke okeVar5 = new oke(okeVar2);
                                            okeVar5.b = okeVar.c;
                                            i14 += 2;
                                            arrayList4.add(i14, okeVar5);
                                            size3 += 2;
                                            int i182 = okeVar.b;
                                            okeVar.b = okeVar2.c;
                                            okeVar2.c = i182;
                                        }
                                        i14++;
                                        i8 = i3;
                                        i9 = 100;
                                    } else {
                                        int i19 = okeVar.c;
                                        if (i16 >= i19) {
                                            continue;
                                        } else {
                                            int i20 = okeVar2.c;
                                            if (i19 == i20) {
                                                okeVar2.c(okeVar);
                                            } else if (i19 >= i20) {
                                                if (arrayList4.size() >= 100) {
                                                    break loop3;
                                                }
                                                oke okeVar6 = new oke(okeVar);
                                                okeVar6.b = okeVar2.c;
                                                i14++;
                                                arrayList4.add(i14, okeVar6);
                                                size3++;
                                                okeVar2.c(okeVar);
                                            } else {
                                                if (arrayList4.size() >= 100) {
                                                    break loop3;
                                                }
                                                oke okeVar7 = new oke(okeVar2);
                                                okeVar7.c(okeVar);
                                                okeVar7.c = okeVar.c;
                                                i14++;
                                                arrayList4.add(i14, okeVar7);
                                                size3++;
                                                okeVar2.b = okeVar.c;
                                            }
                                            okeVar.c = i16;
                                        }
                                        i14++;
                                        i8 = i3;
                                        i9 = 100;
                                    }
                                }
                            }
                        }
                        i11++;
                        i9 = i5;
                        i8 = i3;
                    } else {
                        i3 = i8;
                        int size4 = arrayList4.size();
                        for (int i21 = 0; i21 < size4; i21++) {
                            oke okeVar8 = (oke) arrayList4.get(i21);
                            int i22 = okeVar8.b;
                            if (i22 >= 0 && i22 < (i4 = okeVar8.c) && i4 <= charSequence.length()) {
                            }
                        }
                        arrayList2 = arrayList4;
                    }
                }
            }
            v0 = arrayList2 != null ? arrayList2 : v0(arrayList, charSequence, i);
        } else {
            v0 = v0(arrayList, charSequence, i);
            i3 = 1;
        }
        for (int i23 = 0; i23 < Math.min(1000, v0.size()); i23++) {
            oke okeVar9 = (oke) v0.get(i23);
            f(new pke(okeVar9, 0), okeVar9.b, okeVar9.c, spannable, i3);
        }
    }

    public static boolean k(h4c h4cVar, h4c h4cVar2) {
        return (B0(h4cVar) || B0(h4cVar2)) ? B0(h4cVar) == B0(h4cVar2) : h4cVar.emojify == h4cVar2.emojify && TextUtils.equals(h4cVar.to_lang, h4cVar2.to_lang) && e3i.a(h4cVar.tone, h4cVar2.tone);
    }

    public static yrb m0(wrb wrbVar) {
        ArrayList<yrb> arrayList = wrbVar.icons;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            yrb yrbVar = arrayList.get(i);
            i++;
            yrb yrbVar2 = yrbVar;
            if (yrbVar2.name.equals("default_static")) {
                return yrbVar2;
            }
        }
        return null;
    }

    public static CharSequence m1(CharSequence charSequence, Pattern pattern, ArrayList arrayList, g05 g05Var) {
        TLRPC.MessageEntity messageEntity;
        URLSpan[] uRLSpanArr;
        CharSequence charSequence2 = charSequence;
        Matcher matcher = pattern.matcher(charSequence2);
        int i = 0;
        int i3 = 0;
        while (i <= matcher.regionEnd() && matcher.find(i)) {
            String group = matcher.group(1);
            boolean z = !(charSequence2 instanceof Spannable) || (uRLSpanArr = (URLSpan[]) ((Spannable) charSequence2).getSpans(matcher.start() - i3, matcher.end() - i3, URLSpan.class)) == null || uRLSpanArr.length <= 0;
            if (z) {
                messageEntity = null;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList.get(i4);
                    if ((messageEntity2 instanceof TLRPC.TL_messageEntityPre) || (messageEntity2 instanceof TLRPC.TL_messageEntityCode)) {
                        int start = matcher.start() - i3;
                        int end = matcher.end() - i3;
                        int i5 = messageEntity2.offset;
                        if (nm.D1(start, end, i5, messageEntity2.length + i5)) {
                            z = false;
                            break;
                        }
                    } else {
                        if ((messageEntity2 instanceof TLRPC.TL_messageEntityUrl) || (messageEntity2 instanceof TLRPC.TL_messageEntityTonAddress)) {
                            int i6 = messageEntity2.offset + messageEntity2.length;
                            if (!nm.D1(matcher.start() - i3, matcher.start(1) - i3, messageEntity2.offset, i6)) {
                                if (!nm.D1(matcher.end(1) - i3, matcher.end() - i3, messageEntity2.offset, i6)) {
                                    continue;
                                } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityUrl) && i6 == matcher.end() - i3 && matcher.end(1) - i3 > messageEntity2.offset) {
                                    messageEntity = messageEntity2;
                                }
                            }
                            z = false;
                            break;
                        }
                    }
                }
            } else {
                messageEntity = null;
            }
            if (z) {
                charSequence2 = ((Object) charSequence2.subSequence(0, matcher.start() - i3)) + group + ((Object) charSequence2.subSequence(matcher.end() - i3, charSequence2.length()));
                TLRPC.MessageEntity messageEntity3 = (TLRPC.MessageEntity) g05Var.k(null);
                messageEntity3.offset = matcher.start() - i3;
                int length = group.length();
                messageEntity3.length = length;
                int i7 = messageEntity3.offset;
                int i8 = length + i7;
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    TLRPC.MessageEntity messageEntity4 = (TLRPC.MessageEntity) arrayList.get(i9);
                    int i10 = messageEntity4.offset;
                    if (i10 > i8) {
                        messageEntity4.offset = i10 - 4;
                    } else if (i10 > i7) {
                        messageEntity4.offset = i10 - 2;
                    }
                }
                if (messageEntity != null) {
                    messageEntity.length -= matcher.end() - matcher.end(1);
                    String substring = matcher.group().substring(matcher.end(1) - matcher.start());
                    String str = messageEntity.url;
                    if (str != null && str.endsWith(substring)) {
                        String str2 = messageEntity.url;
                        messageEntity.url = str2.substring(0, str2.length() - substring.length());
                    }
                }
                arrayList.add(messageEntity3);
                i3 += (matcher.end() - matcher.start()) - group.length();
                i = matcher.end();
            } else {
                i = matcher.start() + 1;
            }
        }
        return charSequence2;
    }

    public static void p1(ImageReceiver imageReceiver, au5 au5Var, String str) {
        if (tuh.e(8200)) {
            imageReceiver.y1 = "preload";
            imageReceiver.R(0);
            imageReceiver.b0(au5Var, str, null, null, 0, 11);
        }
    }

    public static long q(int i, ArrayList arrayList) {
        long j = 0;
        if (arrayList == null) {
            return 0L;
        }
        int min = Math.min(i, arrayList.size());
        for (int i3 = 0; i3 < min; i3++) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i3);
            if (document != null) {
                j = s(j, document.id);
            }
        }
        return j;
    }

    public static long s(long j, long j3) {
        long j4 = j ^ (j >>> 21);
        long j5 = j4 ^ (j4 << 35);
        return (j5 ^ (j5 >>> 4)) + j3;
    }

    public static long s0(TLRPC.Document document) {
        if (document == null) {
            return -1L;
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            u0c u0cVar = document.attributes.get(i);
            if ((u0cVar instanceof a1c) || (u0cVar instanceof w0c)) {
                oac oacVar = u0cVar.stickerset;
                if (oacVar instanceof wac) {
                    return oacVar.id;
                }
                return -1L;
            }
        }
        return -1L;
    }

    public static long t(ArrayList arrayList) {
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null) {
                if (!((TLRPC.TL_messages_stickerSet) arrayList.get(i)).set.archived) {
                    j = s(j, r3.hash);
                }
            }
        }
        return j;
    }

    public static boolean u(TLRPC.Message message) {
        boolean z = message instanceof TLRPC.TL_message_secret;
        if (!z || (!((dc7.s1(message) instanceof TLRPC.TL_messageMediaPhoto) || dc7.Z4(message) || dc7.H3(message)) || dc7.s1(message).ttl_seconds == 0 || dc7.s1(message).ttl_seconds > 60)) {
            return (z || !(message instanceof TLRPC.TL_message) || (!((dc7.s1(message) instanceof TLRPC.TL_messageMediaPhoto) || (dc7.s1(message) instanceof TLRPC.TL_messageMediaDocument)) || dc7.s1(message).ttl_seconds == 0)) && i0(message) != -1;
        }
        return false;
    }

    public static ArrayList v0(ArrayList arrayList, CharSequence charSequence, int i) {
        int i3;
        int i4;
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null && !arrayList.isEmpty() && charSequence != null && charSequence.length() != 0 && arrayList.size() <= 1000) {
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            int i5 = 0;
            for (int i6 = 0; i6 < size; i6++) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i6);
                if (messageEntity != null) {
                    arrayList3.add(messageEntity);
                }
            }
            Collections.sort(arrayList3, new wf6((byte) 13));
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int[] iArr = new int[arrayList3.size() << 1];
            int size2 = arrayList3.size();
            int i7 = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList3.get(i8);
                if (messageEntity2.length > 0 && (i3 = messageEntity2.offset) >= 0 && i3 < charSequence.length()) {
                    int i9 = messageEntity2.offset;
                    int min = Math.min(messageEntity2.length, charSequence.length() - i9) + i9;
                    if (!(messageEntity2 instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                        oke okeVar = new oke();
                        okeVar.b = i9;
                        okeVar.c = min;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntitySpoiler) {
                            i4 = 256;
                            okeVar.a = 256;
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityStrike) {
                            i4 = 8;
                            okeVar.a = 8;
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUnderline) {
                            i4 = 16;
                            okeVar.a = 16;
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBold) {
                            okeVar.a = 1;
                            i4 = 1;
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityItalic) {
                            i4 = 2;
                            okeVar.a = 2;
                        } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityCode) || (messageEntity2 instanceof TLRPC.TL_messageEntityPre)) {
                            i4 = 4;
                            okeVar.a = 4;
                        } else {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                okeVar.a = 64;
                                okeVar.d = messageEntity2;
                            } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                okeVar.a = 64;
                                okeVar.d = messageEntity2;
                            } else {
                                i4 = 128;
                                okeVar.a = 128;
                                okeVar.d = messageEntity2;
                            }
                            i4 = 64;
                        }
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                            i4 |= 1024;
                            okeVar.a = i4;
                        }
                        okeVar.a = i4 & i;
                        arrayList4.add(okeVar);
                        int i10 = i7 + 1;
                        iArr[i7] = i9;
                        i7 += 2;
                        iArr[i10] = min;
                    }
                }
            }
            if (i7 != 0) {
                Arrays.sort(iArr, 0, i7);
                int i11 = 0;
                loop2: while (i11 < i7) {
                    int i12 = iArr[i11];
                    while (i11 < i7) {
                        int i13 = iArr[i11];
                        if (i13 == i12) {
                            i11++;
                        } else {
                            int size3 = arrayList4.size();
                            oke okeVar2 = null;
                            int i14 = TLObject.FLAG_31;
                            for (int i15 = i5; i15 < size3; i15++) {
                                oke okeVar3 = (oke) arrayList4.get(i15);
                                if (okeVar3.b <= i12 && okeVar3.c >= i13) {
                                    if (okeVar2 == null) {
                                        okeVar2 = new oke();
                                        okeVar2.b = i12;
                                        okeVar2.c = i13;
                                    }
                                    okeVar2.a |= okeVar3.a;
                                    TLRPC.MessageEntity messageEntity3 = okeVar3.d;
                                    if (messageEntity3 != null && (okeVar2.d == null || okeVar3.b > i14)) {
                                        okeVar2.d = messageEntity3;
                                        i14 = okeVar3.b;
                                    }
                                }
                            }
                            if (okeVar2 != null) {
                                if (!arrayList2.isEmpty()) {
                                    oke okeVar4 = (oke) h50.g(1, arrayList2);
                                    if (okeVar4.c == okeVar2.b && okeVar4.a == okeVar2.a && okeVar4.d == okeVar2.d) {
                                        okeVar4.c = okeVar2.c;
                                    }
                                }
                                if (arrayList2.size() >= 1000) {
                                    arrayList2.clear();
                                    return arrayList2;
                                }
                                arrayList2.add(okeVar2);
                            }
                            i5 = 0;
                        }
                    }
                    break loop2;
                }
            }
        }
        return arrayList2;
    }

    public static boolean w(wrb wrbVar, TLObject tLObject) {
        k2d k2dVar = tLObject instanceof k2d ? (k2d) tLObject : null;
        bxb bxbVar = tLObject instanceof bxb ? (bxb) tLObject : null;
        ArrayList<gsb> arrayList = wrbVar.peer_types;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            gsb gsbVar = arrayList.get(i);
            i++;
            gsb gsbVar2 = gsbVar;
            if (gsbVar2 == gsb.e && k2dVar != null && k2dVar.bot && k2dVar.id == wrbVar.bot_id) {
                return true;
            }
            if (gsbVar2 == gsb.a && k2dVar != null && k2dVar.bot && k2dVar.id != wrbVar.bot_id) {
                return true;
            }
            if (gsbVar2 == gsb.d && k2dVar != null && !k2dVar.bot) {
                return true;
            }
            if (gsbVar2 == gsb.c && bxbVar != null && !qe2.V(bxbVar)) {
                return true;
            }
            if (gsbVar2 == gsb.b && bxbVar != null && qe2.V(bxbVar)) {
                return true;
            }
        }
        return false;
    }

    public static String z0(oac oacVar) {
        if (oacVar instanceof wac) {
            return "id" + oacVar.id + "access_hash" + oacVar.access_hash;
        }
        if (oacVar instanceof yac) {
            return "short" + oacVar.short_name;
        }
        if (oacVar instanceof vac) {
            return "empty";
        }
        if (oacVar instanceof pac) {
            return "animatedEmoji";
        }
        if (oacVar instanceof uac) {
            return "emojiGenericAnimations";
        }
        if (oacVar instanceof rac) {
            return "emojiChannelDefaultStatuses";
        }
        if (!(oacVar instanceof qac)) {
            return oacVar instanceof xac ? "premiumGifts" : oacVar instanceof tac ? "defaultTopicIcons" : oacVar instanceof sac ? "emojiDefaultStatuses" : oacVar instanceof zac ? "tonGifts" : "null";
        }
        return "dice" + ((qac) oacVar).emoticon;
    }

    public final void A() {
        if (this.A0[0]) {
            return;
        }
        if (!this.B0[0] || Math.abs((System.currentTimeMillis() / 1000) - this.u0[0]) >= 3600) {
            O0(false, true);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:12|13|(3:15|16|(1:(2:19|20)(1:21))(1:22))(2:147|(1:149)(2:150|(19:152|153|24|(1:(1:(2:28|29)(1:30))(3:31|(2:33|34)|129))(2:130|(3:132|(2:134|34)|129)(7:135|(2:137|138)(2:140|(2:142|143)(3:144|(2:146|34)|129))|139|(1:(3:93|94|95)(3:38|39|(6:(1:42)(1:75)|43|(1:45)(1:(2:65|(1:67)(1:68))(2:69|(1:74)(1:73)))|(1:47)(1:63)|48|(2:50|(2:59|60)(3:(1:55)(1:58)|56|57))(2:61|62))(4:76|(1:78)(2:81|(2:83|(1:85)(1:86))(2:87|(1:92)(1:91)))|79|80)))(1:128)|(10:98|99|100|101|(4:103|(1:105)(1:115)|106|107)(4:116|(1:118)|119|120)|108|109|110|111|112)|39|(0)(0)))|35|(0)(0)|(0)|98|99|100|101|(0)(0)|108|109|110|111|112|39|(0)(0))(1:(2:155|156)(1:157))))|23|24|(0)(0)|35|(0)(0)|(0)|98|99|100|101|(0)(0)|108|109|110|111|112|39|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x015d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01cb, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01cc, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0125 A[Catch: all -> 0x015d, TRY_ENTER, TryCatch #4 {all -> 0x015d, blocks: (B:103:0x0125, B:105:0x0130, B:106:0x0139, B:115:0x0136, B:118:0x014e), top: B:101:0x0123 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0143 A[Catch: all -> 0x01cb, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x01cb, blocks: (B:100:0x0111, B:108:0x0197, B:111:0x01c6, B:116:0x0143, B:120:0x0160), top: B:99:0x0111 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0092 A[Catch: Exception -> 0x0318, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0318, blocks: (B:12:0x001f, B:39:0x01d0, B:43:0x01e9, B:45:0x0210, B:47:0x024c, B:48:0x027e, B:50:0x0288, B:52:0x028c, B:56:0x0297, B:58:0x0293, B:59:0x029c, B:60:0x02a3, B:61:0x02a4, B:62:0x02ab, B:65:0x0219, B:67:0x021d, B:68:0x0226, B:69:0x022f, B:71:0x0235, B:73:0x0239, B:74:0x0242, B:76:0x02af, B:78:0x02b6, B:79:0x02f5, B:83:0x02c0, B:85:0x02c4, B:86:0x02ce, B:87:0x02d8, B:89:0x02de, B:91:0x02e2, B:92:0x02ec, B:122:0x01cd, B:130:0x0092, B:135:0x00af, B:140:0x00bd, B:144:0x00ce, B:147:0x0052, B:150:0x0067, B:152:0x006d, B:155:0x0312, B:4:0x0010), top: B:3:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02af A[Catch: Exception -> 0x0318, TryCatch #2 {Exception -> 0x0318, blocks: (B:12:0x001f, B:39:0x01d0, B:43:0x01e9, B:45:0x0210, B:47:0x024c, B:48:0x027e, B:50:0x0288, B:52:0x028c, B:56:0x0297, B:58:0x0293, B:59:0x029c, B:60:0x02a3, B:61:0x02a4, B:62:0x02ab, B:65:0x0219, B:67:0x021d, B:68:0x0226, B:69:0x022f, B:71:0x0235, B:73:0x0239, B:74:0x0242, B:76:0x02af, B:78:0x02b6, B:79:0x02f5, B:83:0x02c0, B:85:0x02c4, B:86:0x02ce, B:87:0x02d8, B:89:0x02de, B:91:0x02e2, B:92:0x02ec, B:122:0x01cd, B:130:0x0092, B:135:0x00af, B:140:0x00bd, B:144:0x00ce, B:147:0x0052, B:150:0x0067, B:152:0x006d, B:155:0x0312, B:4:0x0010), top: B:3:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010d A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0(long j, int i, qv0 qv0Var) {
        Intent L;
        bxb O0;
        k2d k2dVar;
        k2d b22;
        String m;
        TLRPC.FileLocation fileLocation;
        String M0;
        String str;
        boolean z;
        TLRPC.FileLocation fileLocation2;
        Bitmap bitmap;
        int i3;
        PendingIntent pendingIntent;
        boolean z2 = true;
        if (i == 0) {
            try {
                L = L(j);
            } catch (Exception e) {
                e = e;
                ug4.g(e, z2);
                return;
            }
        } else {
            try {
                L = K(j);
            } catch (Exception e3) {
                e = e3;
                z2 = true;
                ug4.g(e, z2);
                return;
            }
        }
        Intent intent = L;
        if (intent == null) {
            if (qv0Var != null) {
                qv0Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (gj3.B(j)) {
            TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (4294967295L & j)));
            if (c1 == null) {
                if (qv0Var != null) {
                    qv0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            }
            b22 = getMessagesController().b2(Long.valueOf(c1.user_id));
        } else if (gj3.D(j)) {
            b22 = getMessagesController().b2(Long.valueOf(j));
        } else {
            if (!gj3.y(j)) {
                if (qv0Var != null) {
                    qv0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            }
            O0 = getMessagesController().O0(Long.valueOf(-j));
            k2dVar = null;
            if (k2dVar != null) {
                if (O0 == null) {
                    if (qv0Var != null) {
                        qv0Var.a(Boolean.FALSE);
                        return;
                    }
                    return;
                }
                m = O0.title;
                TLRPC.ChatPhoto chatPhoto = O0.photo;
                if (chatPhoto != null) {
                    fileLocation = chatPhoto.photo_small;
                    TLRPC.FileLocation fileLocation3 = fileLocation;
                    str = m;
                    fileLocation2 = fileLocation3;
                }
                str = m;
                fileLocation2 = null;
            } else if (i == i2) {
                m = faf.r(mk7.w1(this.currentAccount).b2(Long.valueOf(j)));
                TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
                if (userProfilePhoto != null) {
                    fileLocation = userProfilePhoto.photo_small;
                    TLRPC.FileLocation fileLocation32 = fileLocation;
                    str = m;
                    fileLocation2 = fileLocation32;
                }
                str = m;
                fileLocation2 = null;
            } else {
                if (faf.B(k2dVar)) {
                    M0 = fj6.M0(2131745795, null);
                } else if (faf.D(k2dVar)) {
                    M0 = fj6.M0(2131745430, null);
                } else {
                    m = jx2.m(0, k2dVar.first_name, k2dVar.last_name);
                    TLRPC.UserProfilePhoto userProfilePhoto2 = k2dVar.photo;
                    if (userProfilePhoto2 != null) {
                        fileLocation = userProfilePhoto2.photo_small;
                        TLRPC.FileLocation fileLocation322 = fileLocation;
                        str = m;
                        fileLocation2 = fileLocation322;
                    }
                    str = m;
                    fileLocation2 = null;
                }
                str = M0;
                z = true;
                fileLocation2 = null;
                if (z) {
                    bitmap = null;
                } else {
                    if (fileLocation2 == null) {
                        bitmap = null;
                        if (Build.VERSION.SDK_INT >= 26) {
                            Intent intent2 = new Intent();
                            if (bitmap != null) {
                                intent2.putExtra("android.intent.extra.shortcut.ICON", bitmap);
                            } else if (k2dVar != null) {
                                if (k2dVar.bot) {
                                    intent2.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(a.b, R.drawable.book_bot));
                                } else {
                                    intent2.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(a.b, R.drawable.book_user));
                                }
                            } else if (!qe2.T(O0) || O0.megagroup) {
                                intent2.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(a.b, R.drawable.book_group));
                            } else {
                                intent2.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(a.b, R.drawable.book_channel));
                            }
                            intent2.putExtra("android.intent.extra.shortcut.INTENT", intent);
                            intent2.putExtra("android.intent.extra.shortcut.NAME", str);
                            intent2.putExtra("duplicate", false);
                            intent2.setAction("com.android.launcher.action.INSTALL_SHORTCUT");
                            a.b.sendBroadcast(intent2);
                            return;
                        }
                        String str2 = i == 0 ? "sdid_" : "bdid_";
                        Context context = a.b;
                        ota otaVar = new ota();
                        otaVar.a = context;
                        otaVar.b = str2 + j;
                        otaVar.e = str;
                        otaVar.c = new Intent[]{intent};
                        if (bitmap != null) {
                            otaVar.h = IconCompat.c(bitmap);
                        } else if (k2dVar != null) {
                            if (k2dVar.bot) {
                                otaVar.h = IconCompat.d(a.b, R.drawable.book_bot);
                            } else {
                                otaVar.h = IconCompat.d(a.b, R.drawable.book_user);
                            }
                        } else if (!qe2.T(O0) || O0.megagroup) {
                            otaVar.h = IconCompat.d(a.b, R.drawable.book_group);
                        } else {
                            otaVar.h = IconCompat.d(a.b, R.drawable.book_channel);
                        }
                        if (qv0Var != null) {
                            byte[] bArr = new byte[16];
                            Utilities.c.nextBytes(bArr);
                            String f = Utilities.f(bArr);
                            Intent intent3 = new Intent(a.b, (Class<?>) ShortcutResultReceiver.class);
                            intent3.putExtra("account", this.currentAccount);
                            intent3.putExtra("req_id", f);
                            pendingIntent = PendingIntent.getBroadcast(a.b, 0, intent3, 167772160);
                            this.s1.put(f, qv0Var);
                        } else {
                            pendingIntent = null;
                        }
                        Context context2 = a.b;
                        if (TextUtils.isEmpty(otaVar.e)) {
                            throw new IllegalArgumentException("Shortcut must have a non-empty label");
                        }
                        Intent[] intentArr = otaVar.c;
                        if (intentArr == null || intentArr.length == 0) {
                            throw new IllegalArgumentException("Shortcut must have an intent");
                        }
                        tta.s(context2, otaVar, pendingIntent == null ? null : pendingIntent.getIntentSender());
                        return;
                    }
                    try {
                        getFileLoader().getClass();
                        bitmap = BitmapFactory.decodeFile(pg4.M(fileLocation2, null, true, true).toString());
                    } catch (Throwable th) {
                        Throwable th2 = th;
                        bitmap = null;
                        ug4.g(th2, z2);
                        if (Build.VERSION.SDK_INT >= 26) {
                        }
                    }
                }
                if (!z || bitmap != null) {
                    int M = nm.M(58.0f);
                    Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
                    createBitmap.eraseColor(0);
                    Canvas canvas = new Canvas(createBitmap);
                    if (z) {
                        sd0 sd0Var = new sd0(0, k2dVar);
                        if (faf.B(k2dVar)) {
                            sd0Var.f(12);
                        } else {
                            sd0Var.f(1);
                        }
                        sd0Var.setBounds(0, 0, M, M);
                        sd0Var.draw(canvas);
                        i3 = M;
                    } else {
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                        if (e2 == null) {
                            e2 = new Paint(1);
                            g2 = new RectF();
                        }
                        float width = M / bitmap.getWidth();
                        canvas.save();
                        canvas.scale(width, width);
                        e2.setShader(bitmapShader);
                        i3 = M;
                        g2.set(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
                        canvas.drawRoundRect(g2, bitmap.getWidth(), bitmap.getHeight(), e2);
                        canvas.restore();
                    }
                    Drawable drawable = a.b.getResources().getDrawable(R.drawable.book_logo);
                    int M2 = nm.M(15.0f);
                    int i4 = i3 - M2;
                    int M3 = i4 - nm.M(2.0f);
                    int M4 = i4 - nm.M(2.0f);
                    drawable.setBounds(M3, M4, M3 + M2, M2 + M4);
                    drawable.draw(canvas);
                    canvas.setBitmap(null);
                    bitmap = createBitmap;
                }
                if (Build.VERSION.SDK_INT >= 26) {
                }
            }
            z = false;
            if (z) {
            }
            if (!z) {
            }
            int M5 = nm.M(58.0f);
            Bitmap createBitmap2 = Bitmap.createBitmap(M5, M5, Bitmap.Config.ARGB_8888);
            createBitmap2.eraseColor(0);
            Canvas canvas2 = new Canvas(createBitmap2);
            if (z) {
            }
            Drawable drawable2 = a.b.getResources().getDrawable(R.drawable.book_logo);
            int M22 = nm.M(15.0f);
            int i42 = i3 - M22;
            int M32 = i42 - nm.M(2.0f);
            int M42 = i42 - nm.M(2.0f);
            drawable2.setBounds(M32, M42, M32 + M22, M22 + M42);
            drawable2.draw(canvas2);
            canvas2.setBitmap(null);
            bitmap = createBitmap2;
            if (Build.VERSION.SDK_INT >= 26) {
            }
        }
        k2dVar = b22;
        O0 = null;
        if (k2dVar != null) {
        }
        z = false;
        if (z) {
        }
        if (!z) {
        }
        int M52 = nm.M(58.0f);
        Bitmap createBitmap22 = Bitmap.createBitmap(M52, M52, Bitmap.Config.ARGB_8888);
        createBitmap22.eraseColor(0);
        Canvas canvas22 = new Canvas(createBitmap22);
        if (z) {
        }
        Drawable drawable22 = a.b.getResources().getDrawable(R.drawable.book_logo);
        int M222 = nm.M(15.0f);
        int i422 = i3 - M222;
        int M322 = i422 - nm.M(2.0f);
        int M422 = i422 - nm.M(2.0f);
        drawable22.setBounds(M322, M422, M322 + M222, M222 + M422);
        drawable22.draw(canvas22);
        canvas22.setBitmap(null);
        bitmap = createBitmap22;
        if (Build.VERSION.SDK_INT >= 26) {
        }
    }

    public final void A1(int i, int i3, ArrayList arrayList, boolean z) {
        if (arrayList != null && i3 != 0) {
            ArrayList arrayList2 = this.h;
            arrayList2.clear();
            HashMap hashMap = this.r;
            hashMap.clear();
            ArrayList arrayList3 = this.n;
            arrayList3.clear();
            arrayList2.addAll(arrayList);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                ((lsb) arrayList2.get(i4)).positionInList = i4;
                hashMap.put(((lsb) arrayList2.get(i4)).reaction, (lsb) arrayList2.get(i4));
                if (!((lsb) arrayList2.get(i4)).inactive) {
                    arrayList3.add((lsb) arrayList2.get(i4));
                }
            }
            this.f = i;
        }
        this.x = i3;
        if (arrayList != null) {
            nm.h3(new mz6(this, (byte) 7));
        }
        this.w = false;
        if (!z) {
            getMessagesStorage().a.b(new jx6(this, arrayList != null ? new ArrayList(arrayList) : null, i, i3, (byte) 1));
        } else {
            System.currentTimeMillis();
            W0(false, Integer.valueOf(i));
        }
    }

    public final void B1(int i, ArrayList arrayList, boolean z, int i3, final boolean z2) {
        final zz6 zz6Var;
        final int i4;
        final ArrayList arrayList2;
        final boolean z3;
        final int i5;
        if (arrayList != null) {
            zz6Var = this;
            i4 = i;
            arrayList2 = arrayList;
            z3 = z;
            i5 = i3;
            getMessagesStorage().a.b(new Runnable() { // from class: oz6
                @Override // java.lang.Runnable
                public final void run() {
                    zz6 zz6Var2 = zz6.this;
                    ArrayList arrayList3 = arrayList2;
                    try {
                        SQLiteDatabase sQLiteDatabase = zz6Var2.getMessagesStorage().b;
                        boolean z4 = z3;
                        byte b = i4;
                        int i6 = z4 ? zz6Var2.getMessagesController().d3 : (b == 3 || b == 7) ? ex7.d3 : b == 2 ? zz6Var2.getMessagesController().c3 : zz6Var2.getMessagesController().b3;
                        sQLiteDatabase.beginTransaction();
                        SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO web_recent_v3 VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        int size = arrayList3.size();
                        int i7 = z4 ? 2 : b == 0 ? 3 : b == 1 ? 4 : b == 3 ? 6 : b == 5 ? 7 : b == 7 ? 8 : 5;
                        boolean z5 = z2;
                        if (z5) {
                            sQLiteDatabase.executeFast("DELETE FROM web_recent_v3 WHERE type = " + i7).stepThis().dispose();
                        }
                        int i8 = 0;
                        while (i8 < size && i8 != i6) {
                            TLRPC.Document document = (TLRPC.Document) arrayList3.get(i8);
                            executeFast.requery();
                            StringBuilder sb = new StringBuilder();
                            sb.append("");
                            int i9 = i8;
                            sb.append(document.id);
                            executeFast.bindString(1, sb.toString());
                            executeFast.bindInteger(2, i7);
                            executeFast.bindString(3, "");
                            executeFast.bindString(4, "");
                            executeFast.bindString(5, "");
                            executeFast.bindInteger(6, 0);
                            executeFast.bindInteger(7, 0);
                            executeFast.bindInteger(8, 0);
                            int i10 = i5;
                            if (i10 == 0) {
                                i10 = size - i9;
                            }
                            executeFast.bindInteger(9, i10);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(document.getObjectSize());
                            document.serializeToStream(nativeByteBuffer);
                            executeFast.bindByteBuffer(10, nativeByteBuffer);
                            executeFast.step();
                            nativeByteBuffer.reuse();
                            i8 = i9 + 1;
                        }
                        executeFast.dispose();
                        sQLiteDatabase.commitTransaction();
                        if (z5 || arrayList3.size() < i6) {
                            return;
                        }
                        sQLiteDatabase.beginTransaction();
                        while (i6 < arrayList3.size()) {
                            sQLiteDatabase.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + ((TLRPC.Document) arrayList3.get(i6)).id + "' AND type = " + i7).stepThis().dispose();
                            i6++;
                        }
                        sQLiteDatabase.commitTransaction();
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                }
            });
        } else {
            zz6Var = this;
            i4 = i;
            arrayList2 = arrayList;
            z3 = z;
            i5 = i3;
        }
        if (i5 == 0) {
            nm.h3(new pz6(zz6Var, z3, i4, arrayList2));
        }
    }

    public final void C() {
        if (getUserConfig().f0 != null) {
            String str = getUserConfig().f0;
            TLRPC.TL_messages_stickerSet r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (this.p0 || System.currentTimeMillis() - getUserConfig().j0 < 86400000) {
            return;
        }
        this.p0 = true;
        e3e e3eVar = new e3e();
        e3eVar.stickerset = new xac();
        getConnectionsManager().sendRequest(e3eVar, new vw6(this, (byte) 5));
    }

    public final void C1(int i, ArrayList arrayList, boolean z, int i3, long j, Runnable runnable) {
        nm.h3(new l23((Object) this, i, (byte) 24));
        Utilities.d.b(new hx6(this, z, arrayList, i3, j, i, runnable));
    }

    public final void D() {
        if (this.w || Math.abs((System.currentTimeMillis() / 1000) - this.x) < 3600) {
            return;
        }
        W0(true, null);
    }

    public final boolean D0(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.j0;
            if (i >= arrayListArr[2].size()) {
                return false;
            }
            TLRPC.Document document2 = (TLRPC.Document) arrayListArr[2].get(i);
            if (document2.id == document.id && document2.dc_id == document.dc_id) {
                return true;
            }
            i++;
        }
    }

    public final void D1(long j, long j3, d1c d1cVar) {
        h4c h4cVar;
        if (d1cVar != null && (h4cVar = d1cVar.ai_style) != null) {
            H1(j, h4cVar);
        } else if (j3 == 0) {
            H1(j, null);
        }
    }

    public final void E(int i) {
        if (this.Z[i]) {
            return;
        }
        if (!this.a0[i] || Math.abs((System.currentTimeMillis() / 1000) - this.c0[i]) >= 3600) {
            d1(i, true, false);
        }
    }

    public final boolean E0(long j, boolean z) {
        if (this.N.h(j) >= 0 || (z && this.O.contains(Long.valueOf(j)))) {
            return (z && this.P.contains(Long.valueOf(j))) ? false : true;
        }
        return false;
    }

    public final void E1(e eVar, boolean z, int i, vgd vgdVar) {
        int size = vgdVar.sets.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.N.l(vgdVar.sets.get(i3).set.id);
        }
        G0(i, false);
        getNotificationCenter().k(ex7.a1, vgdVar.sets);
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        e eVar2 = z ? eVar : null;
        ArrayList<juc> arrayList = vgdVar.sets;
        neb nebVar = new neb(parentActivity);
        juc jucVar = arrayList.get(0);
        boolean z2 = jucVar.set.masks;
        ze zeVar = nebVar.a;
        if (z2) {
            nebVar.d = true;
            zeVar.V = fj6.M0(2131754084, null);
        } else {
            nebVar.d = false;
            zeVar.V = fj6.M0(2131754079, null);
        }
        nebVar.c = new ArrayList(arrayList);
        nebVar.e = eVar2;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        nebVar.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        ane.X(textView, yle.A6, null);
        textView.setGravity(euh.y());
        textView.setTextSize(1, 16.0f);
        textView.setPadding(nm.M(23.0f), nm.M(10.0f), nm.M(23.0f), 0);
        if (jucVar.set.masks) {
            textView.setText(fj6.M0(2131754085, null));
        } else {
            textView.setText(fj6.M0(2131754080, null));
        }
        linearLayout.addView(textView, euh.o(-2, -2));
        ch9 ch9Var = new ch9(parentActivity, null);
        zeVar.getContext();
        ch9Var.setLayoutManager(new xb6(1, false));
        ch9Var.setAdapter(new n82(nebVar, parentActivity, (byte) 25));
        ch9Var.setVerticalScrollBarEnabled(false);
        ch9Var.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        ch9Var.setGlowColor(-657673);
        linearLayout.addView(ch9Var, euh.k(0.0f, 10.0f, 0.0f, 0.0f, -1, -2));
        nebVar.g(fj6.M0(2131751964, null), new xha((byte) 23));
        if (eVar2 != null) {
            nebVar.j(fj6.M0(2131745018, null), new w6a(nebVar, (byte) 24));
        }
        eVar.showDialog(zeVar);
    }

    public final void F() {
        if (getUserConfig().g0 != null) {
            String str = getUserConfig().g0;
            TLRPC.TL_messages_stickerSet r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (this.q0 || System.currentTimeMillis() - getUserConfig().k0 < 86400000) {
            return;
        }
        this.q0 = true;
        e3e e3eVar = new e3e();
        e3eVar.stickerset = new zac();
        getConnectionsManager().sendRequest(e3eVar, new vw6(this, (byte) 9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02e3 A[Catch: all -> 0x0370, TryCatch #0 {all -> 0x0370, blocks: (B:3:0x0002, B:5:0x0007, B:6:0x0028, B:9:0x003d, B:10:0x00b2, B:13:0x00fe, B:16:0x0104, B:19:0x0109, B:20:0x0126, B:21:0x0131, B:23:0x0137, B:25:0x0152, B:27:0x017f, B:30:0x018d, B:32:0x0199, B:33:0x01ae, B:36:0x02ab, B:39:0x02c5, B:41:0x02e3, B:43:0x02f4, B:45:0x0308, B:47:0x0312, B:49:0x0316, B:51:0x0319, B:53:0x034f, B:55:0x031d, B:56:0x0322, B:60:0x0323, B:61:0x0328, B:62:0x0329, B:64:0x0331, B:66:0x0335, B:68:0x0338, B:70:0x0341, B:71:0x034c, B:73:0x0347, B:75:0x0358, B:76:0x035d, B:79:0x035e, B:80:0x0363, B:81:0x02fb, B:105:0x02a3, B:126:0x019e, B:128:0x01a4, B:133:0x0167, B:136:0x010f, B:138:0x0118, B:139:0x0123, B:140:0x011e, B:141:0x0364, B:142:0x0369, B:143:0x036a, B:144:0x036f, B:145:0x0044, B:147:0x004c, B:149:0x0052, B:150:0x0056, B:152:0x005c, B:155:0x007e, B:157:0x0084, B:159:0x0092, B:161:0x0095, B:164:0x009b, B:166:0x00a1, B:169:0x00a7, B:171:0x00ad), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02f4 A[Catch: all -> 0x0370, TryCatch #0 {all -> 0x0370, blocks: (B:3:0x0002, B:5:0x0007, B:6:0x0028, B:9:0x003d, B:10:0x00b2, B:13:0x00fe, B:16:0x0104, B:19:0x0109, B:20:0x0126, B:21:0x0131, B:23:0x0137, B:25:0x0152, B:27:0x017f, B:30:0x018d, B:32:0x0199, B:33:0x01ae, B:36:0x02ab, B:39:0x02c5, B:41:0x02e3, B:43:0x02f4, B:45:0x0308, B:47:0x0312, B:49:0x0316, B:51:0x0319, B:53:0x034f, B:55:0x031d, B:56:0x0322, B:60:0x0323, B:61:0x0328, B:62:0x0329, B:64:0x0331, B:66:0x0335, B:68:0x0338, B:70:0x0341, B:71:0x034c, B:73:0x0347, B:75:0x0358, B:76:0x035d, B:79:0x035e, B:80:0x0363, B:81:0x02fb, B:105:0x02a3, B:126:0x019e, B:128:0x01a4, B:133:0x0167, B:136:0x010f, B:138:0x0118, B:139:0x0123, B:140:0x011e, B:141:0x0364, B:142:0x0369, B:143:0x036a, B:144:0x036f, B:145:0x0044, B:147:0x004c, B:149:0x0052, B:150:0x0056, B:152:0x005c, B:155:0x007e, B:157:0x0084, B:159:0x0092, B:161:0x0095, B:164:0x009b, B:166:0x00a1, B:169:0x00a7, B:171:0x00ad), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0308 A[Catch: all -> 0x0370, TryCatch #0 {all -> 0x0370, blocks: (B:3:0x0002, B:5:0x0007, B:6:0x0028, B:9:0x003d, B:10:0x00b2, B:13:0x00fe, B:16:0x0104, B:19:0x0109, B:20:0x0126, B:21:0x0131, B:23:0x0137, B:25:0x0152, B:27:0x017f, B:30:0x018d, B:32:0x0199, B:33:0x01ae, B:36:0x02ab, B:39:0x02c5, B:41:0x02e3, B:43:0x02f4, B:45:0x0308, B:47:0x0312, B:49:0x0316, B:51:0x0319, B:53:0x034f, B:55:0x031d, B:56:0x0322, B:60:0x0323, B:61:0x0328, B:62:0x0329, B:64:0x0331, B:66:0x0335, B:68:0x0338, B:70:0x0341, B:71:0x034c, B:73:0x0347, B:75:0x0358, B:76:0x035d, B:79:0x035e, B:80:0x0363, B:81:0x02fb, B:105:0x02a3, B:126:0x019e, B:128:0x01a4, B:133:0x0167, B:136:0x010f, B:138:0x0118, B:139:0x0123, B:140:0x011e, B:141:0x0364, B:142:0x0369, B:143:0x036a, B:144:0x036f, B:145:0x0044, B:147:0x004c, B:149:0x0052, B:150:0x0056, B:152:0x005c, B:155:0x007e, B:157:0x0084, B:159:0x0092, B:161:0x0095, B:164:0x009b, B:166:0x00a1, B:169:0x00a7, B:171:0x00ad), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0329 A[Catch: all -> 0x0370, TryCatch #0 {all -> 0x0370, blocks: (B:3:0x0002, B:5:0x0007, B:6:0x0028, B:9:0x003d, B:10:0x00b2, B:13:0x00fe, B:16:0x0104, B:19:0x0109, B:20:0x0126, B:21:0x0131, B:23:0x0137, B:25:0x0152, B:27:0x017f, B:30:0x018d, B:32:0x0199, B:33:0x01ae, B:36:0x02ab, B:39:0x02c5, B:41:0x02e3, B:43:0x02f4, B:45:0x0308, B:47:0x0312, B:49:0x0316, B:51:0x0319, B:53:0x034f, B:55:0x031d, B:56:0x0322, B:60:0x0323, B:61:0x0328, B:62:0x0329, B:64:0x0331, B:66:0x0335, B:68:0x0338, B:70:0x0341, B:71:0x034c, B:73:0x0347, B:75:0x0358, B:76:0x035d, B:79:0x035e, B:80:0x0363, B:81:0x02fb, B:105:0x02a3, B:126:0x019e, B:128:0x01a4, B:133:0x0167, B:136:0x010f, B:138:0x0118, B:139:0x0123, B:140:0x011e, B:141:0x0364, B:142:0x0369, B:143:0x036a, B:144:0x036f, B:145:0x0044, B:147:0x004c, B:149:0x0052, B:150:0x0056, B:152:0x005c, B:155:0x007e, B:157:0x0084, B:159:0x0092, B:161:0x0095, B:164:0x009b, B:166:0x00a1, B:169:0x00a7, B:171:0x00ad), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02fb A[Catch: all -> 0x0370, TryCatch #0 {all -> 0x0370, blocks: (B:3:0x0002, B:5:0x0007, B:6:0x0028, B:9:0x003d, B:10:0x00b2, B:13:0x00fe, B:16:0x0104, B:19:0x0109, B:20:0x0126, B:21:0x0131, B:23:0x0137, B:25:0x0152, B:27:0x017f, B:30:0x018d, B:32:0x0199, B:33:0x01ae, B:36:0x02ab, B:39:0x02c5, B:41:0x02e3, B:43:0x02f4, B:45:0x0308, B:47:0x0312, B:49:0x0316, B:51:0x0319, B:53:0x034f, B:55:0x031d, B:56:0x0322, B:60:0x0323, B:61:0x0328, B:62:0x0329, B:64:0x0331, B:66:0x0335, B:68:0x0338, B:70:0x0341, B:71:0x034c, B:73:0x0347, B:75:0x0358, B:76:0x035d, B:79:0x035e, B:80:0x0363, B:81:0x02fb, B:105:0x02a3, B:126:0x019e, B:128:0x01a4, B:133:0x0167, B:136:0x010f, B:138:0x0118, B:139:0x0123, B:140:0x011e, B:141:0x0364, B:142:0x0369, B:143:0x036a, B:144:0x036f, B:145:0x0044, B:147:0x004c, B:149:0x0052, B:150:0x0056, B:152:0x005c, B:155:0x007e, B:157:0x0084, B:159:0x0092, B:161:0x0095, B:164:0x009b, B:166:0x00a1, B:169:0x00a7, B:171:0x00ad), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(ArrayList arrayList, boolean z) {
        int i;
        bxb bxbVar;
        k2d k2dVar;
        int i3;
        Bitmap bitmap;
        String str;
        TLRPC.FileLocation fileLocation;
        String str2;
        Bitmap bitmap2;
        Canvas canvas;
        Bitmap bitmap3;
        ArrayList arrayList2 = arrayList;
        try {
            int i4 = 0;
            if (apa.o == null) {
                apa.o = UUID.randomUUID().toString();
                a.b.getSharedPreferences("mainconfig", 0).edit().putString("directShareHash2", apa.o).commit();
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            if (z) {
                tta.o(a.b);
            } else {
                List f = tta.f(a.b);
                if (f != null && !f.isEmpty()) {
                    arrayList4.add("compose");
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        arrayList4.add("did3_" + dc7.G1(((mvc) arrayList2.get(i5)).peer));
                    }
                    for (int i6 = 0; i6 < f.size(); i6++) {
                        String str3 = ((ota) f.get(i6)).b;
                        if (!arrayList4.remove(str3)) {
                            arrayList5.add(str3);
                        }
                        arrayList3.add(str3);
                    }
                    if (arrayList4.isEmpty() && arrayList5.isEmpty()) {
                        return;
                    }
                }
                if (!arrayList5.isEmpty()) {
                    tta.p(a.b, arrayList5);
                }
            }
            Intent intent = new Intent(a.b, (Class<?>) LaunchActivity.class);
            intent.setAction("new_dialog");
            ArrayList arrayList6 = new ArrayList();
            Context context = a.b;
            ota otaVar = new ota();
            otaVar.a = context;
            otaVar.b = "compose";
            String str4 = 0;
            otaVar.e = fj6.M0(2131747876, null);
            otaVar.f = fj6.M0(2131747876, null);
            otaVar.h = IconCompat.d(a.b, R.drawable.shortcut_compose);
            otaVar.m = 0;
            otaVar.c = new Intent[]{intent};
            if (TextUtils.isEmpty(otaVar.e)) {
                throw new IllegalArgumentException("Shortcut must have a non-empty label");
            }
            Intent[] intentArr = otaVar.c;
            if (intentArr == null || intentArr.length == 0) {
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
            if (z) {
                tta.n(a.b, otaVar);
            } else {
                arrayList6.add(otaVar);
                if (arrayList3.contains("compose")) {
                    tta.A(a.b, arrayList6);
                } else {
                    tta.a(a.b, arrayList6);
                }
                arrayList6.clear();
            }
            HashSet hashSet = new HashSet(1);
            hashSet.add(b2);
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                Intent intent2 = new Intent(a.b, (Class<?>) OpenChatReceiver.class);
                long G1 = dc7.G1(((mvc) arrayList2.get(i7)).peer);
                if (gj3.D(G1)) {
                    intent2.putExtra("userId", G1);
                    k2dVar = getMessagesController().b2(Long.valueOf(G1));
                    i = i7;
                    bxbVar = str4;
                } else {
                    i = i7;
                    long j = -G1;
                    bxb O0 = getMessagesController().O0(Long.valueOf(j));
                    intent2.putExtra("chatId", j);
                    bxbVar = O0;
                    k2dVar = str4;
                }
                if ((k2dVar == null || faf.z(k2dVar)) && bxbVar == null) {
                    i3 = i4;
                    bitmap = str4;
                } else if (k2dVar != null) {
                    str = jx2.m(i4, k2dVar.first_name, k2dVar.last_name);
                    TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
                    if (userProfilePhoto != null) {
                        fileLocation = userProfilePhoto.photo_small;
                        int i8 = i4;
                        intent2.putExtra("currentAccount", this.currentAccount);
                        intent2.setAction("com.tmessages.openchat" + G1);
                        intent2.putExtra("dialogId", G1);
                        intent2.putExtra("hash", apa.o);
                        intent2.addFlags(67108864);
                        if (fileLocation == null) {
                            try {
                                getFileLoader().getClass();
                                bitmap2 = BitmapFactory.decodeFile(pg4.M(fileLocation, str4, true, true).toString());
                                if (bitmap2 != null) {
                                    try {
                                        int M = nm.M(48.0f);
                                        Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
                                        canvas = new Canvas(createBitmap);
                                        if (e2 == null) {
                                            try {
                                                e2 = new Paint(3);
                                                g2 = new RectF();
                                                Paint paint = new Paint(1);
                                                f2 = paint;
                                                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                Path path = new Path();
                                                h2 = path;
                                                str2 = str;
                                                bitmap3 = createBitmap;
                                                try {
                                                    path.addCircle(M / 2, M / 2, (M / 2) - nm.M(2.0f), Path.Direction.CW);
                                                    h2.toggleInverseFillType();
                                                } catch (Throwable th) {
                                                    th = th;
                                                    bitmap = null;
                                                    ug4.g(th, true);
                                                    String str5 = "did3_" + G1;
                                                    if (TextUtils.isEmpty(str2)) {
                                                    }
                                                    Context context2 = a.b;
                                                    ota otaVar2 = new ota();
                                                    otaVar2.a = context2;
                                                    otaVar2.b = str5;
                                                    otaVar2.e = r1;
                                                    otaVar2.f = r1;
                                                    otaVar2.m = i + 1;
                                                    Intent[] intentArr2 = new Intent[1];
                                                    intentArr2[i8] = intent2;
                                                    otaVar2.c = intentArr2;
                                                    if (apa.s0) {
                                                    }
                                                    if (bitmap2 != null) {
                                                    }
                                                    if (z) {
                                                    }
                                                    arrayList2 = arrayList;
                                                    str4 = bitmap;
                                                    i4 = i3;
                                                    i7 = i + 1;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                str2 = str;
                                                bitmap = null;
                                                ug4.g(th, true);
                                                String str52 = "did3_" + G1;
                                                if (TextUtils.isEmpty(str2)) {
                                                }
                                                Context context22 = a.b;
                                                ota otaVar22 = new ota();
                                                otaVar22.a = context22;
                                                otaVar22.b = str52;
                                                otaVar22.e = r1;
                                                otaVar22.f = r1;
                                                otaVar22.m = i + 1;
                                                Intent[] intentArr22 = new Intent[1];
                                                intentArr22[i8] = intent2;
                                                otaVar22.c = intentArr22;
                                                if (apa.s0) {
                                                }
                                                if (bitmap2 != null) {
                                                }
                                                if (z) {
                                                }
                                                arrayList2 = arrayList;
                                                str4 = bitmap;
                                                i4 = i3;
                                                i7 = i + 1;
                                            }
                                        } else {
                                            str2 = str;
                                            bitmap3 = createBitmap;
                                        }
                                        g2.set(nm.M(2.0f), nm.M(2.0f), nm.M(46.0f), nm.M(46.0f));
                                        bitmap = null;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        str2 = str;
                                        bitmap = str4;
                                    }
                                    try {
                                        canvas.drawBitmap(bitmap2, (Rect) null, g2, e2);
                                        canvas.drawPath(h2, f2);
                                        try {
                                            canvas.setBitmap(null);
                                        } catch (Exception unused) {
                                        }
                                        bitmap2 = bitmap3;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        ug4.g(th, true);
                                        String str522 = "did3_" + G1;
                                        if (TextUtils.isEmpty(str2)) {
                                        }
                                        Context context222 = a.b;
                                        ota otaVar222 = new ota();
                                        otaVar222.a = context222;
                                        otaVar222.b = str522;
                                        otaVar222.e = r1;
                                        otaVar222.f = r1;
                                        otaVar222.m = i + 1;
                                        Intent[] intentArr222 = new Intent[1];
                                        intentArr222[i8] = intent2;
                                        otaVar222.c = intentArr222;
                                        if (apa.s0) {
                                        }
                                        if (bitmap2 != null) {
                                        }
                                        if (z) {
                                        }
                                        arrayList2 = arrayList;
                                        str4 = bitmap;
                                        i4 = i3;
                                        i7 = i + 1;
                                    }
                                } else {
                                    str2 = str;
                                    bitmap = str4;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                str2 = str;
                                bitmap = str4;
                                bitmap2 = bitmap;
                            }
                        } else {
                            str2 = str;
                            bitmap = str4;
                            bitmap2 = bitmap;
                        }
                        String str5222 = "did3_" + G1;
                        String str6 = TextUtils.isEmpty(str2) ? " " : str2;
                        Context context2222 = a.b;
                        ota otaVar2222 = new ota();
                        otaVar2222.a = context2222;
                        otaVar2222.b = str5222;
                        otaVar2222.e = str6;
                        otaVar2222.f = str6;
                        otaVar2222.m = i + 1;
                        Intent[] intentArr2222 = new Intent[1];
                        intentArr2222[i8] = intent2;
                        otaVar2222.c = intentArr2222;
                        if (apa.s0) {
                            i3 = i8;
                            du duVar = new du(i3);
                            duVar.addAll(hashSet);
                            otaVar2222.j = duVar;
                        } else {
                            i3 = i8;
                        }
                        if (bitmap2 != null) {
                            otaVar2222.h = IconCompat.c(bitmap2);
                        } else {
                            otaVar2222.h = IconCompat.d(a.b, R.drawable.shortcut_user);
                        }
                        if (z) {
                            Context context3 = a.b;
                            if (TextUtils.isEmpty(otaVar2222.e)) {
                                throw new IllegalArgumentException("Shortcut must have a non-empty label");
                            }
                            Intent[] intentArr3 = otaVar2222.c;
                            if (intentArr3 == null || intentArr3.length == 0) {
                                throw new IllegalArgumentException("Shortcut must have an intent");
                            }
                            tta.n(context3, otaVar2222);
                        } else {
                            if (TextUtils.isEmpty(otaVar2222.e)) {
                                throw new IllegalArgumentException("Shortcut must have a non-empty label");
                            }
                            Intent[] intentArr4 = otaVar2222.c;
                            if (intentArr4 == null || intentArr4.length == 0) {
                                throw new IllegalArgumentException("Shortcut must have an intent");
                            }
                            arrayList6.add(otaVar2222);
                            if (arrayList3.contains(str5222)) {
                                tta.A(a.b, arrayList6);
                            } else {
                                tta.a(a.b, arrayList6);
                            }
                            arrayList6.clear();
                        }
                    }
                    fileLocation = str4;
                    int i82 = i4;
                    intent2.putExtra("currentAccount", this.currentAccount);
                    intent2.setAction("com.tmessages.openchat" + G1);
                    intent2.putExtra("dialogId", G1);
                    intent2.putExtra("hash", apa.o);
                    intent2.addFlags(67108864);
                    if (fileLocation == null) {
                    }
                    String str52222 = "did3_" + G1;
                    if (TextUtils.isEmpty(str2)) {
                    }
                    Context context22222 = a.b;
                    ota otaVar22222 = new ota();
                    otaVar22222.a = context22222;
                    otaVar22222.b = str52222;
                    otaVar22222.e = str6;
                    otaVar22222.f = str6;
                    otaVar22222.m = i + 1;
                    Intent[] intentArr22222 = new Intent[1];
                    intentArr22222[i82] = intent2;
                    otaVar22222.c = intentArr22222;
                    if (apa.s0) {
                    }
                    if (bitmap2 != null) {
                    }
                    if (z) {
                    }
                } else {
                    String str7 = bxbVar.title;
                    TLRPC.ChatPhoto chatPhoto = bxbVar.photo;
                    if (chatPhoto != null) {
                        TLRPC.FileLocation fileLocation2 = chatPhoto.photo_small;
                        str = str7;
                        fileLocation = fileLocation2;
                        int i822 = i4;
                        intent2.putExtra("currentAccount", this.currentAccount);
                        intent2.setAction("com.tmessages.openchat" + G1);
                        intent2.putExtra("dialogId", G1);
                        intent2.putExtra("hash", apa.o);
                        intent2.addFlags(67108864);
                        if (fileLocation == null) {
                        }
                        String str522222 = "did3_" + G1;
                        if (TextUtils.isEmpty(str2)) {
                        }
                        Context context222222 = a.b;
                        ota otaVar222222 = new ota();
                        otaVar222222.a = context222222;
                        otaVar222222.b = str522222;
                        otaVar222222.e = str6;
                        otaVar222222.f = str6;
                        otaVar222222.m = i + 1;
                        Intent[] intentArr222222 = new Intent[1];
                        intentArr222222[i822] = intent2;
                        otaVar222222.c = intentArr222222;
                        if (apa.s0) {
                        }
                        if (bitmap2 != null) {
                        }
                        if (z) {
                        }
                    } else {
                        str = str7;
                        fileLocation = str4;
                        int i8222 = i4;
                        intent2.putExtra("currentAccount", this.currentAccount);
                        intent2.setAction("com.tmessages.openchat" + G1);
                        intent2.putExtra("dialogId", G1);
                        intent2.putExtra("hash", apa.o);
                        intent2.addFlags(67108864);
                        if (fileLocation == null) {
                        }
                        String str5222222 = "did3_" + G1;
                        if (TextUtils.isEmpty(str2)) {
                        }
                        Context context2222222 = a.b;
                        ota otaVar2222222 = new ota();
                        otaVar2222222.a = context2222222;
                        otaVar2222222.b = str5222222;
                        otaVar2222222.e = str6;
                        otaVar2222222.f = str6;
                        otaVar2222222.m = i + 1;
                        Intent[] intentArr2222222 = new Intent[1];
                        intentArr2222222[i8222] = intent2;
                        otaVar2222222.c = intentArr2222222;
                        if (apa.s0) {
                        }
                        if (bitmap2 != null) {
                        }
                        if (z) {
                        }
                    }
                }
                arrayList2 = arrayList;
                str4 = bitmap;
                i4 = i3;
                i7 = i + 1;
            }
        } catch (Throwable unused2) {
        }
    }

    public final void F1(long j, long j3, uz6 uz6Var) {
        SharedPreferences l = oq1.l(new StringBuilder("2voicedrafts_"), this.currentAccount, a.b, 0);
        long hash = Objects.hash(Long.valueOf(j), Long.valueOf(j3));
        String str = hash + "";
        if (uz6Var == null) {
            l.edit().remove(str).apply();
            this.U1.l(hash);
        } else {
            l.edit().putString(str, uz6Var.toString()).apply();
            this.U1.k(hash, uz6Var);
        }
    }

    public final void G(long j, long j3, boolean z) {
        sp6 sp6Var = this.x1;
        sp6 sp6Var2 = (sp6) sp6Var.f(j);
        d1c d1cVar = sp6Var2 != null ? (d1c) sp6Var2.f(j3) : null;
        if (d1cVar != null) {
            if (z) {
                k9c k9cVar = d1cVar.reply_to;
                if (k9cVar != null) {
                    if (k9cVar.reply_to_msg_id == 0) {
                        return;
                    } else {
                        k9cVar.reply_to_msg_id = 0;
                    }
                }
                d1cVar.flags &= -2;
                W1(j, j3, d1cVar.message, d1cVar.entities, null, null, null, 0L, d1cVar.no_webpage, true, null);
                return;
            }
            sp6 sp6Var3 = (sp6) sp6Var.f(j);
            if (sp6Var3 != null) {
                sp6Var3.l(j3);
                if (sp6Var3.m() == 0) {
                    sp6Var.l(j);
                }
            }
            sp6 sp6Var4 = this.y1;
            sp6 sp6Var5 = (sp6) sp6Var4.f(j);
            if (sp6Var5 != null) {
                sp6Var5.l(j3);
                if (sp6Var5.m() == 0) {
                    sp6Var4.l(j);
                }
            }
            SharedPreferences sharedPreferences = this.z1;
            if (j3 == 0) {
                sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
                getMessagesController().m5(null);
                getNotificationCenter().k(ex7.r, new Object[0]);
                return;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            StringBuilder o = nu8.o(j, "t_", "_");
            o.append(j3);
            SharedPreferences.Editor remove = edit.remove(o.toString());
            StringBuilder o2 = nu8.o(j, "rt_", "_");
            o2.append(j3);
            remove.remove(o2.toString()).commit();
        }
    }

    public final void G0(int i, boolean z) {
        if (!z) {
            e0e e0eVar = new e0e();
            e0eVar.limit = 0;
            e0eVar.masks = i == 1;
            e0eVar.emojis = i == 5;
            getConnectionsManager().sendRequest(e0eVar, new j32(this, i, (byte) 2));
            return;
        }
        int i3 = mk7.w1(this.currentAccount).c4.getInt("archivedStickersCount" + i, -1);
        if (i3 == -1) {
            G0(i, false);
        } else {
            this.f0[i] = i3;
            getNotificationCenter().k(ex7.b1, Integer.valueOf(i));
        }
    }

    public final void G1(TLRPC.TL_emojiStatus tL_emojiStatus) {
        ArrayList<TLRPC.EmojiStatus>[] arrayListArr = this.I0;
        int i = 0;
        if (arrayListArr[0] != null) {
            long j = tL_emojiStatus.document_id;
            int i3 = 0;
            while (i3 < arrayListArr[0].size()) {
                if ((arrayListArr[0].get(i3) instanceof TLRPC.TL_emojiStatus) && ((TLRPC.TL_emojiStatus) arrayListArr[0].get(i3)).document_id == j) {
                    arrayListArr[0].remove(i3);
                    i3--;
                }
                i3++;
            }
            arrayListArr[0].add(0, tL_emojiStatus);
            while (arrayListArr[0].size() > 50) {
                sh4.v(1, arrayListArr[0]);
            }
            e6d e6dVar = new e6d();
            e6dVar.hash = this.H0[0];
            e6dVar.statuses = arrayListArr[0];
            getMessagesStorage().a.b(new lg4((Object) this, i, (Object) e6dVar, (byte) 7));
        }
    }

    public final void H(boolean z) {
        this.x1.b();
        this.y1.b();
        this.w1.b();
        this.z1.edit().clear().commit();
        if (z) {
            getMessagesController().m5(null);
            getNotificationCenter().k(ex7.r, new Object[0]);
        }
    }

    public final void H0() {
        I0(false, true, null);
    }

    public final void H1(long j, h4c h4cVar) {
        l();
        if (B0(h4cVar)) {
            h4cVar = null;
        }
        sp6 sp6Var = this.u1;
        if (k((h4c) sp6Var.f(j), h4cVar)) {
            return;
        }
        SharedPreferences.Editor edit = l().edit();
        if (h4cVar == null) {
            sp6Var.l(j);
            edit.remove(String.valueOf(j));
        } else {
            sp6Var.k(j, h4cVar);
            try {
                SerializedData serializedData = new SerializedData(h4cVar.getObjectSize());
                h4cVar.serializeToStream(serializedData);
                edit.putString(String.valueOf(j), Utilities.f(serializedData.toByteArray()));
                serializedData.cleanup();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        edit.apply();
        getNotificationCenter().k(ex7.d6, Long.valueOf(j));
    }

    public final void I() {
        this.m1.clear();
        this.n1.clear();
        this.o1.clear();
        this.p1.clear();
        getNotificationCenter().k(ex7.U0, new Object[0]);
        getNotificationCenter().k(ex7.V0, new Object[0]);
        getNotificationCenter().k(ex7.W0, new Object[0]);
        getNotificationCenter().k(ex7.X0, new Object[0]);
        getMessagesStorage().a.b(new mz6(this, (byte) 17));
        p();
    }

    public final void I0(boolean z, boolean z2, j35 j35Var) {
        this.c = true;
        if (z) {
            getMessagesStorage().a.b(new mz6(this, (byte) 16));
            return;
        }
        g0e g0eVar = new g0e();
        g0eVar.hash = z2 ? 0L : this.a;
        getConnectionsManager().sendRequest(g0eVar, new j04(this, j35Var, (byte) 28));
    }

    public final void I1(long j, wsb wsbVar) {
        if (wsbVar == null) {
            return;
        }
        this.B1.put(wsbVar.user_id + "_" + j, wsbVar);
        getMessagesStorage().a.b(new oj6((Object) this, (Object) wsbVar, j, (byte) 1));
    }

    public final boolean J(long j) {
        for (int i = 0; i < this.m1.size(); i++) {
            if (gj3.n(((mvc) this.m1.get(i)).peer) == j) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0(boolean z) {
        String string;
        long j;
        a2c a2cVar;
        Throwable th;
        SharedPreferences l = oq1.l(new StringBuilder("avatar_constructor"), this.currentAccount, a.b, 0);
        a2c a2cVar2 = null;
        if (z) {
            string = l.getString("profile", null);
            j = l.getLong("profile_last_check", 0L);
        } else {
            string = l.getString("group", null);
            j = l.getLong("group_last_check", 0L);
        }
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                a2cVar = (a2c) z1c.a(serializedData, serializedData.readInt32(true), true);
                try {
                    if (z) {
                        this.P1 = a2cVar;
                    } else {
                        this.Q1 = a2cVar;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    ug4.g(th, true);
                    a2cVar2 = a2cVar;
                    if (a2cVar2 == null) {
                    }
                    nnd nndVar = new nnd();
                    if (a2cVar2 != null) {
                    }
                    getConnectionsManager().sendRequest(nndVar, new mk1((Object) this, (Object) l, z, (byte) 7));
                }
            } catch (Throwable th3) {
                a2cVar = null;
                th = th3;
            }
            a2cVar2 = a2cVar;
        }
        if (a2cVar2 == null && System.currentTimeMillis() - j <= 86400000) {
            boolean z2 = z21.a;
            return;
        }
        nnd nndVar2 = new nnd();
        if (a2cVar2 != null) {
            nndVar2.hash = a2cVar2.hash;
        }
        getConnectionsManager().sendRequest(nndVar2, new mk1((Object) this, (Object) l, z, (byte) 7));
    }

    public final void J1(bn7 bn7Var, TLRPC.Message message) {
        SQLiteCursor queryFinalized;
        if (bn7Var != null) {
            try {
                if (bn7Var.b != 0) {
                    SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
                    Locale locale = Locale.US;
                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT mid FROM bot_keyboard_topics WHERE uid = " + bn7Var.a + " AND tid = " + bn7Var.b, new Object[0]);
                } else {
                    SQLiteDatabase sQLiteDatabase2 = getMessagesStorage().b;
                    Locale locale2 = Locale.US;
                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT mid FROM bot_keyboard WHERE uid = " + bn7Var.a, new Object[0]);
                }
                int intValue = queryFinalized.next() ? queryFinalized.intValue(0) : 0;
                queryFinalized.dispose();
                if (intValue < message.id || dc7.t3(intValue) || dc7.t3(message.id)) {
                    SQLitePreparedStatement executeFast = bn7Var.b != 0 ? getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard_topics VALUES(?, ?, ?, ?)") : getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard VALUES(?, ?, ?)");
                    executeFast.requery();
                    dc7.G5(message);
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message.getObjectSize());
                    message.serializeToStream(nativeByteBuffer);
                    long j = bn7Var.b;
                    long j3 = bn7Var.a;
                    if (j != 0) {
                        executeFast.bindLong(1, j3);
                        executeFast.bindLong(2, bn7Var.b);
                        executeFast.bindInteger(3, message.id);
                        executeFast.bindByteBuffer(4, nativeByteBuffer);
                    } else {
                        executeFast.bindLong(1, j3);
                        executeFast.bindInteger(2, message.id);
                        executeFast.bindByteBuffer(3, nativeByteBuffer);
                    }
                    executeFast.step();
                    nativeByteBuffer.reuse();
                    executeFast.dispose();
                    nm.h3(new mx6(this, bn7Var, message));
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public final Intent K(long j) {
        if (j == 0) {
            return null;
        }
        Intent intent = new Intent(a.b, (Class<?>) OpenAttachedMenuBotReceiver.class);
        if (!gj3.D(j)) {
            return null;
        }
        intent.putExtra("botId", j);
        intent.putExtra("currentAccount", this.currentAccount);
        StringBuilder sb = new StringBuilder("com.tmessages.openshortcutbot");
        int i = OpenAttachedMenuBotReceiver.a;
        sb.append(j);
        intent.setAction(sb.toString());
        intent.addFlags(67108864);
        return intent;
    }

    public final void K0(long j, long j3, boolean z, int i, dg7 dg7Var) {
        if (z) {
            wsb wsbVar = (wsb) this.B1.get(j + "_" + j3);
            if (wsbVar != null) {
                getNotificationCenter().k(ex7.F0, wsbVar, Integer.valueOf(i));
                return;
            }
        }
        getMessagesStorage().a.b(new de2(this, j, j3, dg7Var, i, (byte) 1));
    }

    public final void K1(String str, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getMessagesStorage().a.b(new ya6((Object) this, (Object) tL_messages_stickerSet, (Object) str, i, (byte) 3));
    }

    public final Intent L(long j) {
        Intent intent = new Intent(a.b, (Class<?>) OpenChatReceiver.class);
        if (gj3.B(j)) {
            int i = (int) (4294967295L & j);
            intent.putExtra("encId", i);
            if (getMessagesController().c1(Integer.valueOf(i)) == null) {
                return null;
            }
        } else if (gj3.D(j)) {
            intent.putExtra("userId", j);
        } else {
            if (!gj3.y(j)) {
                return null;
            }
            intent.putExtra("chatId", -j);
        }
        intent.putExtra("currentAccount", this.currentAccount);
        intent.setAction("com.tmessages.openchat" + j);
        intent.addFlags(67108864);
        return intent;
    }

    public final wsb L0(long j, long j3) {
        wsb wsbVar;
        NativeByteBuffer byteBufferValue;
        SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
        Locale locale = Locale.US;
        StringBuilder o = nu8.o(j, "SELECT info FROM bot_info_v2 WHERE uid = ", " AND dialogId = ");
        o.append(j3);
        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized(o.toString(), new Object[0]);
        if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
            wsbVar = null;
        } else {
            wsbVar = wsb.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
            byteBufferValue.reuse();
        }
        queryFinalized.dispose();
        return wsbVar;
    }

    public final void L1(final boolean z, ArrayList arrayList, final ArrayList arrayList2, final int i, final long j, final boolean z2) {
        final ArrayList arrayList3 = arrayList != null ? new ArrayList(arrayList) : null;
        getMessagesStorage().a.b(new Runnable() { // from class: by6
            @Override // java.lang.Runnable
            public final void run() {
                ArrayList arrayList4 = arrayList2;
                long j3 = j;
                boolean z3 = z2;
                zz6 zz6Var = zz6.this;
                ArrayList arrayList5 = arrayList3;
                boolean z4 = z;
                int i3 = i;
                try {
                    if (arrayList5 == null) {
                        SQLitePreparedStatement executeFast = zz6Var.getMessagesStorage().b.executeFast("UPDATE stickers_featured SET date = ? WHERE id = ? AND emoji = ?");
                        executeFast.requery();
                        executeFast.bindInteger(1, i3);
                        executeFast.bindInteger(2, z4 ? 2 : 1);
                        executeFast.bindInteger(3, z4 ? 1 : 0);
                        executeFast.step();
                        executeFast.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast2 = zz6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_featured VALUES(?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    int i4 = 4;
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        i4 += ((juc) arrayList5.get(i5)).getObjectSize();
                    }
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i4);
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer((arrayList4.size() << 3) + 4);
                    nativeByteBuffer.writeInt32(arrayList5.size());
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        ((juc) arrayList5.get(i6)).serializeToStream(nativeByteBuffer);
                    }
                    nativeByteBuffer2.writeInt32(arrayList4.size());
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        nativeByteBuffer2.writeInt64(((Long) arrayList4.get(i7)).longValue());
                    }
                    executeFast2.bindInteger(1, z4 ? 2 : 1);
                    executeFast2.bindByteBuffer(2, nativeByteBuffer);
                    executeFast2.bindByteBuffer(3, nativeByteBuffer2);
                    executeFast2.bindInteger(4, i3);
                    executeFast2.bindLong(5, j3);
                    executeFast2.bindInteger(6, z3 ? 1 : 0);
                    executeFast2.bindInteger(7, z4 ? 1 : 0);
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        });
    }

    public final void M0(bn7 bn7Var, boolean z) {
        TLRPC.Message message = (TLRPC.Message) this.D1.get(bn7Var);
        byte b = 0;
        if (message != null) {
            getNotificationCenter().k(ex7.I0, message, bn7Var);
        } else {
            getMessagesStorage().a.b(new kz6(this, bn7Var, z, b));
        }
    }

    public final void M1(int i, int i3, long j, long j3) {
        getMessagesStorage().a.b(new ag7(this, j3, j, i, i3, (byte) 2));
    }

    public final void N0() {
        if (getUserConfig().w || this.A1) {
            return;
        }
        this.A1 = true;
        getConnectionsManager().sendRequest(new cnd((byte) 29), new vw6(this, (byte) 1));
    }

    public final void N1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z) {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) {
            return;
        }
        this.M.k(stickerSet.id, tL_messages_stickerSet);
        if (!TextUtils.isEmpty(tL_messages_stickerSet.set.short_name)) {
            this.R.put(tL_messages_stickerSet.set.short_name.toLowerCase(), tL_messages_stickerSet);
        }
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.K;
            if (i >= arrayListArr.length) {
                break;
            }
            ArrayList arrayList = arrayListArr[i];
            if (arrayList != null) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.id == tL_messages_stickerSet.set.id) {
                        arrayList.set(i3, tL_messages_stickerSet);
                    }
                }
            }
            i++;
        }
        long j = tL_messages_stickerSet.set.id;
        sp6 sp6Var = this.Q;
        if (sp6Var.d(j)) {
            sp6Var.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
        }
        Z1(tL_messages_stickerSet);
        TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet.set;
        int i4 = stickerSet3.masks ? 1 : stickerSet3.emojis ? 5 : 0;
        if (z) {
            getNotificationCenter().k(ex7.z0, Integer.valueOf(i4), Boolean.TRUE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(int i, boolean z) {
        hnd hndVar;
        boolean[] zArr = this.L0;
        if (zArr[i]) {
            return;
        }
        zArr[i] = true;
        if (z) {
            getMessagesStorage().a.b(new jx1(this, i, (byte) 4));
            return;
        }
        long[] jArr = this.H0;
        if (i == 0) {
            und undVar = new und();
            undVar.hash = jArr[i];
            hndVar = undVar;
        } else if (i == 1) {
            mnd mndVar = new mnd();
            mndVar.hash = jArr[i];
            hndVar = mndVar;
        } else {
            hnd hndVar2 = new hnd();
            hndVar2.hash = jArr[i];
            hndVar = hndVar2;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(hndVar, new xy6(this, i, (byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O0(boolean z, boolean z2) {
        l1e l1eVar;
        long j;
        boolean[] zArr = this.A0;
        if (zArr[z ? 1 : 0]) {
            return;
        }
        zArr[z ? 1 : 0] = true;
        byte b = 0;
        if (z2) {
            getMessagesStorage().a.b(new zw6(this, z, b));
            return;
        }
        long[] jArr = this.t0;
        if (z) {
            k1e k1eVar = new k1e();
            long j3 = jArr[1];
            k1eVar.hash = j3;
            j = j3;
            l1eVar = k1eVar;
        } else {
            l1e l1eVar2 = new l1e();
            long j4 = jArr[0];
            l1eVar2.hash = j4;
            l1eVar = l1eVar2;
            j = j4;
        }
        getConnectionsManager().sendRequest(l1eVar, new cx6(this, z, j, (byte) 0));
    }

    public final void O1(int i, int i3, long j, ArrayList arrayList) {
        getMessagesStorage().a.b(new e90(this, arrayList != null ? new ArrayList(arrayList) : null, i, i3, j));
    }

    public final void P(String[] strArr, boolean z) {
        if (strArr != null) {
            byte b = 0;
            for (String str : strArr) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                HashMap hashMap = this.F1;
                if (hashMap.get(str) != null) {
                    return;
                }
                if (z && this.G1.contains(str)) {
                    return;
                }
                hashMap.put(str, Boolean.TRUE);
                getMessagesStorage().a.b(new px6(this, str, b));
            }
        }
    }

    public final void P0(TLRPC.StickerSet stickerSet, boolean z) {
        if (z) {
            getMessagesStorage().a.b(new dn6((Object) this, (Object) stickerSet, (byte) 25));
            return;
        }
        e3e e3eVar = new e3e();
        wac wacVar = new wac();
        e3eVar.stickerset = wacVar;
        wacVar.id = stickerSet.id;
        wacVar.access_hash = stickerSet.access_hash;
        getConnectionsManager().sendRequest(e3eVar, new vw6(this, (byte) 7));
    }

    public final void Q(oac oacVar, nbf nbfVar) {
        String z0 = z0(oacVar);
        HashMap hashMap = this.O0;
        ArrayList arrayList = (ArrayList) hashMap.get(z0);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(z0, arrayList);
        } else if (arrayList.size() > 0) {
            arrayList.add(nbfVar);
            return;
        }
        arrayList.add(nbfVar);
        e3e e3eVar = new e3e();
        e3eVar.stickerset = oacVar;
        getConnectionsManager().sendRequest(e3eVar, new qx6(this, z0, (byte) 1));
    }

    public final void Q0(boolean z) {
        if (this.r1 || !getUserConfig().Z) {
            return;
        }
        if (z) {
            if (this.q1) {
                return;
            }
            this.r1 = true;
            getMessagesStorage().a.b(new mz6(this, (byte) 14));
            this.q1 = true;
            return;
        }
        this.r1 = true;
        ewd ewdVar = new ewd();
        ewdVar.hash = 0L;
        ewdVar.bots_pm = false;
        ewdVar.correspondents = true;
        ewdVar.groups = false;
        ewdVar.channels = false;
        ewdVar.bots_inline = true;
        ewdVar.bots_guestchat = true;
        ewdVar.bots_app = true;
        ewdVar.offset = 0;
        ewdVar.limit = 20;
        getConnectionsManager().sendRequestTyped(ewdVar, new lc((byte) 0), new jz4((Object) this, (byte) 17));
    }

    public final void Q1(long j) {
        ArrayList arrayList = this.n1;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((mvc) arrayList.get(i)).peer.user_id == j) {
                arrayList.remove(i);
                jwd jwdVar = new jwd();
                jwdVar.category = nvc.c;
                jwdVar.peer = getMessagesController().n1(j);
                getConnectionsManager().sendRequest(jwdVar, new bg1((byte) 2));
                getMessagesStorage().a.b(new ty6(this, j, 1));
                getNotificationCenter().k(ex7.V0, new Object[0]);
                return;
            }
        }
    }

    public final void R(ArrayList arrayList, Integer num, boolean z, boolean z2, Runnable runnable) {
        if (arrayList.isEmpty()) {
            runnable.run();
            return;
        }
        ArrayList[] arrayListArr = {u0(5)};
        ry6 ry6Var = new ry6(this, num, arrayList, z2, z, arrayListArr, runnable);
        ArrayList arrayList2 = arrayListArr[0];
        if ((arrayList2 != null && !arrayList2.isEmpty()) || this.H1) {
            ry6Var.run();
            return;
        }
        this.H1 = true;
        boolean[] zArr = new boolean[1];
        nm.h3(new me5((Object) this, (Object) zArr, (Object) arrayListArr, (Object) ry6Var, (byte) 27));
        nm.i3(new dn6((Object) zArr, (Object) ry6Var, (byte) 24), 900L);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x016f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R0(final long j, final int i, final int i3, final int i4, final int i5, final long j3, int i6, final int i7, final int i8, af9 af9Var, String str) {
        final boolean z;
        k5e k5eVar;
        if (gj3.y(j)) {
            if (qe2.S(this.currentAccount, -j)) {
                z = true;
                if (z21.a) {
                    ug4.b("load media did " + j + " count = " + i + " max_id " + i3 + " type = " + i5 + " cache = " + i6 + " classGuid = " + i7);
                }
                if ((i6 == 0 && TextUtils.isEmpty(str)) || gj3.B(j)) {
                    tz6 tz6Var = new tz6(this, i, j, i4, j3, i5, af9Var, i3, i7, i6, z, i8);
                    cn7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(tz6Var);
                    SparseArray sparseArray = messagesStorage.h;
                    ArrayList arrayList = (ArrayList) sparseArray.get(i7);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        sparseArray.put(i7, arrayList);
                    }
                    arrayList.add(tz6Var);
                    return;
                }
                k5eVar = new k5e();
                k5eVar.limit = i;
                if (i4 == 0) {
                    k5eVar.offset_id = i4;
                    k5eVar.add_offset = -i;
                } else {
                    k5eVar.offset_id = i3;
                }
                if (af9Var != null) {
                    k5eVar.flags |= 8;
                    k5eVar.saved_reaction.add(af9Var.g());
                }
                if (i5 != 0) {
                    k5eVar.filter = new yic();
                } else if (i5 == 6) {
                    k5eVar.filter = new zic();
                } else if (i5 == 7) {
                    k5eVar.filter = new djc();
                } else if (i5 == 1) {
                    k5eVar.filter = new uic();
                } else if (i5 == 2) {
                    k5eVar.filter = new bjc();
                } else if (i5 == 3) {
                    k5eVar.filter = new cjc();
                } else if (i5 == 4) {
                    k5eVar.filter = new wic();
                } else if (i5 == 5) {
                    k5eVar.filter = new vic();
                } else if (i5 == 8) {
                    k5eVar.filter = new ajc();
                }
                if (TextUtils.isEmpty(str)) {
                    k5eVar.q = str;
                } else {
                    k5eVar.q = "";
                }
                k5eVar.peer = getMessagesController().n1(j);
                if (j3 != 0) {
                    if (j == getUserConfig().e()) {
                        k5eVar.saved_peer_id = getMessagesController().n1(j3);
                        k5eVar.flags |= 4;
                    } else {
                        k5eVar.top_msg_id = (int) j3;
                        k5eVar.flags |= 2;
                    }
                }
                if (k5eVar.peer != null) {
                    return;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(k5eVar, new RequestDelegate(j, i4, i, i3, i5, j3, i7, z, i8) { // from class: jz6
                    public final /* synthetic */ long b;
                    public final /* synthetic */ int c;
                    public final /* synthetic */ byte d;
                    public final /* synthetic */ int e;
                    public final /* synthetic */ int f;
                    public final /* synthetic */ long g;
                    public final /* synthetic */ int h;
                    public final /* synthetic */ int i;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.i = i8;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        if (tL_error == null) {
                            ifd ifdVar = (ifd) tLObject;
                            zz6 zz6Var = zz6.this;
                            mk7 messagesController = zz6Var.getMessagesController();
                            ArrayList<TLRPC.Message> arrayList2 = ifdVar.messages;
                            long j4 = this.b;
                            messagesController.u4(arrayList2, j4);
                            ArrayList<TLRPC.Message> arrayList3 = ifdVar.messages;
                            int i9 = this.c;
                            boolean z2 = false;
                            if (i9 == 0 ? arrayList3.size() == 0 : arrayList3.size() <= 1) {
                                z2 = true;
                            }
                            zz6Var.x1(ifdVar, j4, this.d, this.e, i9, this.f, this.g, 0, this.h, z2, this.i);
                        }
                    }
                }), i7);
                return;
            }
        }
        z = false;
        if (z21.a) {
        }
        if (i6 == 0) {
        }
        k5eVar = new k5e();
        k5eVar.limit = i;
        if (i4 == 0) {
        }
        if (af9Var != null) {
        }
        if (i5 != 0) {
        }
        if (TextUtils.isEmpty(str)) {
        }
        k5eVar.peer = getMessagesController().n1(j);
        if (j3 != 0) {
        }
        if (k5eVar.peer != null) {
        }
    }

    public final void R1(int i) {
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.c1;
            if (i4 >= arrayList.size()) {
                break;
            }
            if (i == ((dc7) arrayList.get(i4)).j1()) {
                this.g1.add((dc7) arrayList.remove(i4));
                i4--;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            ArrayList arrayList2 = this.d1;
            if (i5 >= arrayList2.size()) {
                break;
            }
            if (i == ((dc7) arrayList2.get(i5)).j1()) {
                arrayList2.remove(i5);
                i5--;
            }
            i5++;
        }
        while (i3 < this.e1.size()) {
            if (i == ((dc7) this.e1.get(i3)).j1()) {
                this.e1.remove(i3);
                i3--;
            }
            i3++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        if (((java.lang.System.currentTimeMillis() / 1000) - r0[1].longValue()) > 1800) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList S() {
        boolean z = this.K0[1];
        ArrayList[] arrayListArr = this.I0;
        if (z) {
            if (arrayListArr[1] != null) {
                Long[] lArr = this.J0;
                if (lArr[1] != null) {
                }
            }
            O(1, false);
        } else {
            O(1, true);
        }
        return arrayListArr[1];
    }

    public final void S0() {
        if (this.j1 || this.P0 != 0) {
            return;
        }
        boolean[] zArr = this.b1;
        if (zArr[0] && this.R0 == 0 && zArr[1]) {
            return;
        }
        int i = this.i1;
        this.i1 = this.c1.size();
        this.j1 = true;
        b2(null, this.T0, this.R0, this.W0, 1, this.S0, false, this.X0, this.Y0, false, this.U0);
        this.i1 = i;
    }

    public final void S1(long j) {
        int i = 0;
        for (int i3 = 0; i3 < this.m1.size(); i3++) {
            if (((mvc) this.m1.get(i3)).peer.user_id == j) {
                this.m1.remove(i3);
                getNotificationCenter().k(ex7.U0, new Object[0]);
                jwd jwdVar = new jwd();
                jwdVar.category = nvc.f;
                jwdVar.peer = getMessagesController().n1(j);
                getMessagesStorage().a.b(new ty6(this, j, i));
                getConnectionsManager().sendRequest(jwdVar, new bg1((byte) 2));
                return;
            }
        }
    }

    public final String T() {
        String str = this.s;
        if (str != null) {
            return str;
        }
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            return null;
        }
        String string = mk7.w1(this.currentAccount).e4.getString("reaction_on_double_tap", null);
        if (string == null || (this.r.get(string) == null && !string.startsWith("animated_"))) {
            return ((lsb) arrayList.get(0)).reaction;
        }
        this.s = string;
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v18, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.Object, org.telegram.tgnet.TLRPC$Message] */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.lang.Object, org.telegram.tgnet.TLRPC$Message] */
    /* JADX WARN: Type inference failed for: r5v12, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r5v3, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r7v8, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    public final ArrayList T0(long j, long j3, ArrayList arrayList, boolean z) {
        Object join;
        CharSequence charSequence;
        ArrayList arrayList2;
        ArrayList arrayList3;
        try {
            ArrayList arrayList4 = new ArrayList(arrayList);
            if (j3 != 0) {
                join = new StringBuilder();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Integer num = (Integer) arrayList.get(i);
                    if (join.length() != 0) {
                        join.append(",");
                    }
                    join.append(num);
                }
            } else {
                join = TextUtils.join(",", arrayList);
            }
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            ArrayList arrayList9 = new ArrayList();
            int i3 = 1;
            long j4 = getUserConfig().n;
            ?? r10 = 0;
            ?? queryFinalized = getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT data, mid, date FROM messages_v2 WHERE mid IN (%s) AND uid = %d", join, Long.valueOf(j)), new Object[0]);
            while (queryFinalized.next()) {
                ?? byteBufferValue = queryFinalized.byteBufferValue(r10);
                if (byteBufferValue != 0) {
                    ?? TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r10), r10);
                    if (!(TLdeserialize.action instanceof qfc)) {
                        TLdeserialize.readAttachPath(byteBufferValue, j4);
                        TLdeserialize.id = queryFinalized.intValue(i3);
                        TLdeserialize.date = queryFinalized.intValue(2);
                        TLdeserialize.dialog_id = j;
                        cn7.d(TLdeserialize, arrayList8, arrayList9, null);
                        arrayList5.add(TLdeserialize);
                        arrayList4.remove(Integer.valueOf(TLdeserialize.id));
                    }
                    byteBufferValue.reuse();
                }
                r10 = 0;
                i3 = 1;
            }
            queryFinalized.dispose();
            if (arrayList4.isEmpty()) {
                charSequence = ",";
            } else {
                SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
                Locale locale = Locale.US;
                charSequence = ",";
                ?? r11 = 0;
                ?? queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT data FROM chat_pinned_v2 WHERE uid = " + j + " AND mid IN (" + TextUtils.join(charSequence, arrayList4) + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    ?? byteBufferValue2 = queryFinalized2.byteBufferValue(r11);
                    if (byteBufferValue2 != 0) {
                        ?? TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r11), r11);
                        if (!(TLdeserialize2.action instanceof qfc)) {
                            TLdeserialize2.readAttachPath(byteBufferValue2, j4);
                            TLdeserialize2.dialog_id = j;
                            cn7.d(TLdeserialize2, arrayList8, arrayList9, null);
                            arrayList5.add(TLdeserialize2);
                            arrayList4.remove(Integer.valueOf(TLdeserialize2.id));
                        }
                        byteBufferValue2.reuse();
                    }
                    r11 = 0;
                }
                queryFinalized2.dispose();
            }
            if (arrayList4.isEmpty()) {
                arrayList2 = arrayList9;
            } else if (j3 != 0) {
                std stdVar = new std();
                stdVar.channel = getMessagesController().j1(j3);
                stdVar.id = mk7.m1(arrayList4);
                arrayList2 = arrayList9;
                getConnectionsManager().sendRequest(stdVar, new ex6(this, j3, j, arrayList4));
            } else {
                arrayList2 = arrayList9;
                y1e y1eVar = new y1e();
                y1eVar.id = mk7.m1(arrayList4);
                getConnectionsManager().sendRequest(y1eVar, new eg7((Object) this, j, (Object) arrayList4, (byte) 4));
            }
            if (arrayList5.isEmpty()) {
                return null;
            }
            if (!arrayList8.isEmpty()) {
                getMessagesStorage().o0(arrayList8, arrayList6, false);
            }
            if (arrayList2.isEmpty()) {
                arrayList3 = arrayList7;
            } else {
                arrayList3 = arrayList7;
                getMessagesStorage().T(TextUtils.join(charSequence, arrayList2), arrayList3);
            }
            if (z) {
                return n(arrayList5, arrayList6, arrayList3, true, true);
            }
            n(arrayList5, arrayList6, arrayList3, true, false);
            return null;
        } catch (Exception e) {
            ug4.g(e, true);
            return null;
        }
    }

    public final void T1(int i, ArrayList arrayList) {
        ArrayList[] arrayListArr = this.K;
        Collections.sort(arrayListArr[i], new ry4(arrayList, (byte) 1));
        this.b0[i] = t(arrayListArr[i]);
        getNotificationCenter().k(ex7.z0, Integer.valueOf(i), Boolean.FALSE);
    }

    public final d1c U(long j, long j3) {
        sp6 sp6Var = (sp6) this.x1.f(j);
        if (sp6Var == null) {
            return null;
        }
        return (d1c) sp6Var.f(j3);
    }

    public final void U0(final int i, final int i3, final long j) {
        sp6 sp6Var = this.t1;
        if (sp6Var.h(j) >= 0) {
            return;
        }
        sp6Var.k(j, Boolean.TRUE);
        final k5e k5eVar = new k5e();
        k5eVar.peer = getMessagesController().n1(j);
        k5eVar.limit = 40;
        k5eVar.offset_id = i;
        k5eVar.q = "";
        k5eVar.filter = new tic((byte) 5);
        getConnectionsManager().sendRequest(k5eVar, new RequestDelegate() { // from class: az6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                int i4;
                boolean z;
                sp6 sp6Var2;
                zz6 zz6Var = zz6.this;
                zz6Var.getClass();
                ArrayList arrayList = new ArrayList();
                HashMap hashMap = new HashMap();
                boolean z2 = tLObject instanceof ifd;
                int i5 = i3;
                if (z2) {
                    ifd ifdVar = (ifd) tLObject;
                    sp6 sp6Var3 = new sp6();
                    for (int i6 = 0; i6 < ifdVar.users.size(); i6++) {
                        k2d k2dVar = ifdVar.users.get(i6);
                        sp6Var3.k(k2dVar.id, k2dVar);
                    }
                    sp6 sp6Var4 = new sp6();
                    for (int i7 = 0; i7 < ifdVar.chats.size(); i7++) {
                        bxb bxbVar = ifdVar.chats.get(i7);
                        sp6Var4.k(bxbVar.id, bxbVar);
                    }
                    zz6Var.getMessagesStorage().s1(ifdVar.users, ifdVar.chats, true, true);
                    zz6Var.getMessagesController().o4(ifdVar.users, false);
                    zz6Var.getMessagesController().h4(ifdVar.chats, false);
                    int size = ifdVar.messages.size();
                    int i8 = 0;
                    while (i8 < size) {
                        TLRPC.Message message = ifdVar.messages.get(i8);
                        if ((message instanceof TLRPC.TL_messageService) || (message instanceof TLRPC.TL_messageEmpty)) {
                            sp6Var2 = sp6Var4;
                        } else {
                            arrayList.add(Integer.valueOf(message.id));
                            sp6Var2 = sp6Var4;
                            hashMap.put(Integer.valueOf(message.id), new dc7(zz6Var.currentAccount, message, sp6Var3, sp6Var2, false, false));
                        }
                        i8++;
                        sp6Var4 = sp6Var2;
                    }
                    if (i5 != 0 && arrayList.isEmpty()) {
                        arrayList.add(Integer.valueOf(i5));
                    }
                    r5 = ifdVar.messages.size() >= k5eVar.limit ? 0 : 1;
                    i4 = Math.max(ifdVar.count, ifdVar.messages.size());
                    z = r5;
                } else {
                    if (i5 != 0) {
                        arrayList.add(Integer.valueOf(i5));
                    } else {
                        r5 = 0;
                    }
                    i4 = r5;
                    z = false;
                }
                cn7 messagesStorage = zz6Var.getMessagesStorage();
                long j3 = j;
                messagesStorage.k2(j3, arrayList, true, i4, i, z, hashMap);
                nm.h3(new xx6(zz6Var, j3, (byte) 3));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        boolean z;
        boolean z2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.M.f(tL_messages_stickerSet.set.id);
        String str = (String) this.V.f(tL_messages_stickerSet.set.id);
        if (str != null) {
            this.U.put(str, tL_messages_stickerSet);
            K1(str, tL_messages_stickerSet, (int) (System.currentTimeMillis() / 1000));
        }
        if (tL_messages_stickerSet2 == null) {
            tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.R.get(tL_messages_stickerSet.set.short_name);
        }
        if (tL_messages_stickerSet2 == null) {
            tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.Q.f(tL_messages_stickerSet.set.id);
            if (tL_messages_stickerSet2 != null) {
                z = true;
                if (tL_messages_stickerSet2 == null) {
                    if ("AnimatedEmojies".equals(tL_messages_stickerSet.set.short_name)) {
                        tL_messages_stickerSet2.documents = tL_messages_stickerSet.documents;
                        tL_messages_stickerSet2.packs = tL_messages_stickerSet.packs;
                        tL_messages_stickerSet2.set = tL_messages_stickerSet.set;
                        nm.h3(new uw6(this, tL_messages_stickerSet, (byte) 2));
                        z2 = true;
                    } else {
                        sp6 sp6Var = new sp6();
                        int size = tL_messages_stickerSet.documents.size();
                        for (int i = 0; i < size; i++) {
                            TLRPC.Document document = tL_messages_stickerSet.documents.get(i);
                            sp6Var.k(document.id, document);
                        }
                        int size2 = tL_messages_stickerSet2.documents.size();
                        z2 = false;
                        for (int i3 = 0; i3 < size2; i3++) {
                            TLRPC.Document document2 = (TLRPC.Document) sp6Var.f(tL_messages_stickerSet2.documents.get(i3).id);
                            if (document2 != null) {
                                tL_messages_stickerSet2.documents.set(i3, document2);
                                z2 = true;
                            }
                        }
                    }
                    if (z2) {
                        if (z) {
                            getMessagesStorage().a.b(new uw6(this, tL_messages_stickerSet2, (byte) 3));
                            return;
                        }
                        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                        int i4 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                        ArrayList[] arrayListArr = this.K;
                        ArrayList arrayList = arrayListArr[i4];
                        int[] iArr = this.c0;
                        int i5 = iArr[i4];
                        long[] jArr = this.b0;
                        O1(i4, i5, jArr[i4], arrayList);
                        if ("AnimatedEmojies".equals(tL_messages_stickerSet.set.short_name)) {
                            O1(4, iArr[4], jArr[4], arrayListArr[4]);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (tL_messages_stickerSet2 == null) {
        }
    }

    public final uz6 V(long j, long j3) {
        if (!this.T1) {
            Set<Map.Entry<String, ?>> entrySet = a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).getAll().entrySet();
            this.U1.b();
            for (Map.Entry<String, ?> entry : entrySet) {
                String key = entry.getKey();
                String str = (String) entry.getValue();
                uz6 uz6Var = null;
                if (str != null) {
                    try {
                        if (str.startsWith("@")) {
                            String[] split = str.substring(1).split("\n");
                            if (split.length >= 5) {
                                uz6 uz6Var2 = new uz6();
                                uz6Var2.a = split[0];
                                uz6Var2.b = Long.parseLong(split[3]);
                                if (split[4].contains(";")) {
                                    String[] split2 = split[4].split(";");
                                    uz6Var2.c = Integer.parseInt(split2[0]) != 0;
                                    uz6Var2.d = Float.parseFloat(split2[1]);
                                    uz6Var2.e = Float.parseFloat(split2[2]);
                                } else {
                                    uz6Var2.c = Integer.parseInt(split[4]) != 0;
                                    uz6Var2.d = 0.0f;
                                    uz6Var2.e = 1.0f;
                                }
                                uz6Var = uz6Var2;
                            }
                        }
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                }
                if (uz6Var != null) {
                    this.U1.k(Long.parseLong(key), uz6Var);
                }
            }
            this.T1 = true;
        }
        return (uz6) this.U1.f(Objects.hash(Long.valueOf(j), Long.valueOf(j3)));
    }

    public final void V0(boolean z) {
        this.I = true;
        if (z) {
            getMessagesStorage().a.b(new mz6(this, (byte) 18));
        } else {
            getConnectionsManager().sendRequest(new wxd(), new vw6(this, (byte) 8));
        }
    }

    public final void V1(final long j, final long j3, d1c d1cVar, TLRPC.Message message, boolean z) {
        TLRPC.Message message2;
        String str;
        k9c k9cVar;
        bxb O0;
        String str2;
        if (getMessagesController().z2(j) && j3 == 0 && TextUtils.isEmpty(d1cVar.message)) {
            k9c k9cVar2 = d1cVar.reply_to;
            if (k9cVar2 instanceof m9c) {
                ((m9c) k9cVar2).reply_to_msg_id = 0;
            }
        }
        SharedPreferences sharedPreferences = this.z1;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        mk7 messagesController = getMessagesController();
        sp6 sp6Var = this.x1;
        sp6 sp6Var2 = this.y1;
        if (d1cVar == null || (d1cVar instanceof f1c)) {
            sp6 sp6Var3 = (sp6) sp6Var.f(j);
            if (sp6Var3 != null) {
                sp6Var3.l(j3);
                if (sp6Var3.m() == 0) {
                    sp6Var.l(j);
                }
            }
            sp6 sp6Var4 = (sp6) sp6Var2.f(j);
            if (sp6Var4 != null) {
                sp6Var4.l(j3);
                if (sp6Var4.m() == 0) {
                    sp6Var2.l(j);
                }
            }
            if (j3 == 0) {
                sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
            } else {
                SharedPreferences.Editor edit2 = sharedPreferences.edit();
                StringBuilder o = nu8.o(j, "t_", "_");
                o.append(j3);
                SharedPreferences.Editor remove = edit2.remove(o.toString());
                StringBuilder o2 = nu8.o(j, "rt_", "_");
                o2.append(j3);
                remove.remove(o2.toString()).commit();
            }
            sp6 sp6Var5 = messagesController.W;
            g0c g0cVar = (g0c) sp6Var5.f(j);
            if (g0cVar != null && g0cVar.top_message == 0) {
                sp6Var5.l(g0cVar.id);
                messagesController.y.remove(g0cVar);
            }
        } else {
            sp6 sp6Var6 = (sp6) sp6Var.f(j);
            if (sp6Var6 == null) {
                sp6Var6 = new sp6();
                sp6Var.k(j, sp6Var6);
            }
            sp6Var6.k(j3, d1cVar);
            if (j3 == 0) {
                messagesController.j4(j, d1cVar);
            }
            try {
                SerializedData serializedData = new SerializedData(d1cVar.getObjectSize());
                d1cVar.serializeToStream(serializedData);
                if (j3 == 0) {
                    str2 = String.valueOf(j);
                } else {
                    str2 = "t_" + j + "_" + j3;
                }
                edit.putString(str2, Utilities.f(serializedData.toByteArray()));
                serializedData.cleanup();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        sp6 sp6Var7 = (sp6) sp6Var2.f(j);
        k2d k2dVar = null;
        if (message != null || d1cVar == null || d1cVar.reply_to == null) {
            if (d1cVar != null && d1cVar.reply_to == null) {
                message2 = null;
            }
            message2 = message;
        } else {
            if (sp6Var7 != null) {
                message2 = (TLRPC.Message) sp6Var7.f(j3);
            }
            message2 = message;
        }
        if (message2 == null) {
            if (sp6Var7 != null) {
                sp6Var7.l(j3);
                if (sp6Var7.m() == 0) {
                    sp6Var2.l(j);
                }
            }
            if (j3 == 0) {
                edit.remove("r_" + j);
            } else {
                StringBuilder o3 = nu8.o(j, "rt_", "_");
                o3.append(j3);
                edit.remove(o3.toString());
            }
        } else {
            if (sp6Var7 == null) {
                sp6Var7 = new sp6();
                sp6Var2.k(j, sp6Var7);
            }
            sp6Var7.k(j3, message2);
            try {
                SerializedData serializedData2 = new SerializedData(message2.getObjectSize());
                message2.serializeToStream(serializedData2);
                if (j3 == 0) {
                    str = "r_" + j;
                } else {
                    str = "rt_" + j + "_" + j3;
                }
                edit.putString(str, Utilities.f(serializedData2.toByteArray()));
                serializedData2.cleanup();
            } catch (Exception e3) {
                ug4.g(e3, true);
            }
        }
        edit.commit();
        if (z) {
            if (j3 == 0 || getMessagesController().z2(j)) {
                if (d1cVar != null && (k9cVar = d1cVar.reply_to) != null && k9cVar.reply_to_msg_id != 0 && (message2 == null || ((message2.reply_to instanceof TLRPC.TL_messageReplyHeader) && message2.replyMessage == null))) {
                    final long m = (k9cVar.flags & 2) != 0 ? gj3.m(k9cVar.reply_to_peer_id) : j;
                    if (gj3.D(m)) {
                        k2dVar = getMessagesController().b2(Long.valueOf(m));
                        O0 = null;
                    } else {
                        O0 = getMessagesController().O0(Long.valueOf(-m));
                    }
                    if (k2dVar != null || O0 != null) {
                        final long j4 = qe2.T(O0) ? O0.id : 0L;
                        final int i = d1cVar.reply_to.reply_to_msg_id;
                        getMessagesStorage().a.b(new Runnable() { // from class: sz6
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLRPC.Message message3;
                                NativeByteBuffer byteBufferValue;
                                final zz6 zz6Var = zz6.this;
                                int i3 = i;
                                long j5 = m;
                                try {
                                    SQLiteDatabase sQLiteDatabase = zz6Var.getMessagesStorage().b;
                                    Locale locale = Locale.US;
                                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, replydata FROM messages_v2 WHERE mid = " + i3 + " and uid = " + j5, new Object[0]);
                                    TLRPC.Message message4 = null;
                                    if (queryFinalized.next()) {
                                        NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                        if (byteBufferValue2 != null) {
                                            message3 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                            message3.readAttachPath(byteBufferValue2, zz6Var.getUserConfig().n);
                                            byteBufferValue2.reuse();
                                        } else {
                                            message3 = null;
                                        }
                                        if (message3 != null) {
                                            ArrayList arrayList = new ArrayList();
                                            ArrayList arrayList2 = new ArrayList();
                                            sp6 sp6Var8 = new sp6();
                                            sp6 sp6Var9 = new sp6();
                                            try {
                                                TLRPC.MessageReplyHeader messageReplyHeader = message3.reply_to;
                                                if (messageReplyHeader != null && messageReplyHeader.reply_to_msg_id != 0) {
                                                    if (!queryFinalized.isNull(1) && (byteBufferValue = queryFinalized.byteBufferValue(1)) != null) {
                                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                        message3.replyMessage = TLdeserialize;
                                                        TLdeserialize.readAttachPath(byteBufferValue, zz6Var.getUserConfig().n);
                                                        byteBufferValue.reuse();
                                                        TLRPC.Message message5 = message3.replyMessage;
                                                        if (message5 != null) {
                                                            cn7.d(message5, arrayList, arrayList2, null);
                                                        }
                                                    }
                                                    if (message3.replyMessage == null) {
                                                        cn7.c(message3, sp6Var8, sp6Var9);
                                                    }
                                                }
                                            } catch (Exception e4) {
                                                zz6Var.getMessagesStorage().p(e4, true);
                                            }
                                            zz6Var.getMessagesStorage().P0(sp6Var8, sp6Var9, arrayList, arrayList2, 0);
                                        }
                                        message4 = message3;
                                    }
                                    queryFinalized.dispose();
                                    final long j6 = j;
                                    final long j7 = j3;
                                    if (message4 != null) {
                                        nm.h3(new p50((Object) zz6Var, j6, j7, (Object) message4, (byte) 7));
                                        return;
                                    }
                                    long j8 = j4;
                                    if (j8 == 0) {
                                        y1e y1eVar = new y1e();
                                        y1eVar.id.add(mk7.l1(i3));
                                        final byte b = 1;
                                        zz6Var.getConnectionsManager().sendRequest(y1eVar, new RequestDelegate() { // from class: zx6
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                TLRPC.Message message6;
                                                TLRPC.Message message7;
                                                switch (b) {
                                                    case 0:
                                                        if (tL_error == null) {
                                                            ifd ifdVar = (ifd) tLObject;
                                                            if (!ifdVar.messages.isEmpty() && (message6 = ifdVar.messages.get(0)) != null) {
                                                                nm.h3(new p50((Object) zz6Var, j6, j7, (Object) message6, (byte) 7));
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                    default:
                                                        if (tL_error == null) {
                                                            ifd ifdVar2 = (ifd) tLObject;
                                                            if (!ifdVar2.messages.isEmpty() && (message7 = ifdVar2.messages.get(0)) != null) {
                                                                nm.h3(new p50((Object) zz6Var, j6, j7, (Object) message7, (byte) 7));
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        return;
                                    }
                                    std stdVar = new std();
                                    stdVar.channel = zz6Var.getMessagesController().j1(j8);
                                    stdVar.id.add(mk7.l1(i3));
                                    final byte b3 = 0;
                                    zz6Var.getConnectionsManager().sendRequest(stdVar, new RequestDelegate() { // from class: zx6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            TLRPC.Message message6;
                                            TLRPC.Message message7;
                                            switch (b3) {
                                                case 0:
                                                    if (tL_error == null) {
                                                        ifd ifdVar = (ifd) tLObject;
                                                        if (!ifdVar.messages.isEmpty() && (message6 = ifdVar.messages.get(0)) != null) {
                                                            nm.h3(new p50((Object) zz6Var, j6, j7, (Object) message6, (byte) 7));
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (tL_error == null) {
                                                        ifd ifdVar2 = (ifd) tLObject;
                                                        if (!ifdVar2.messages.isEmpty() && (message7 = ifdVar2.messages.get(0)) != null) {
                                                            nm.h3(new p50((Object) zz6Var, j6, j7, (Object) message7, (byte) 7));
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } catch (Exception e5) {
                                    ug4.g(e5, true);
                                }
                            }
                        });
                    }
                }
                getNotificationCenter().k(ex7.Y0, Long.valueOf(j));
            }
        }
    }

    public final TLRPC.Document W(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String replace = charSequence.toString().replace("️", "");
        ArrayList u0 = u0(4);
        int size = u0.size();
        for (int i = 0; i < size; i++) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i);
            int size2 = tL_messages_stickerSet.packs.size();
            for (int i3 = 0; i3 < size2; i3++) {
                iuc iucVar = tL_messages_stickerSet.packs.get(i3);
                if (!iucVar.documents.isEmpty() && TextUtils.equals(iucVar.emoticon, replace)) {
                    return (TLRPC.Document) this.L[4].f(iucVar.documents.get(0).longValue());
                }
            }
        }
        return null;
    }

    public final void W0(boolean z, Integer num) {
        this.w = true;
        if (z) {
            getMessagesStorage().a.b(new mz6(this, (byte) 15));
            return;
        }
        j0e j0eVar = new j0e();
        j0eVar.hash = num != null ? num.intValue() : this.f;
        getConnectionsManager().sendRequest(j0eVar, new vw6(this, (byte) 4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x023a, code lost:
    
        if (r10.b != r14.b) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x024c, code lost:
    
        if (r0.rejected == r8.rejected) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01f3, code lost:
    
        if (r0.reply_to_msg_id == r10.reply_to_msg_id) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ed, code lost:
    
        if ((r8 == r14 ? true : (r8 == null || r14 == null) ? false : android.text.TextUtils.equals(cv9.h(r8, null), cv9.h(r14, null))) != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0208, code lost:
    
        if (r0.story_id != r10.story_id) goto L162;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W1(long j, long j3, CharSequence charSequence, ArrayList arrayList, TLRPC.Message message, pv1 pv1Var, zuc zucVar, long j4, boolean z, boolean z2, qoc qocVar) {
        k9c k9cVar;
        boolean equals;
        TLRPC.Message message2 = (getMessagesController().z2(j) && j3 == 0) ? null : message;
        d1c f1cVar = (TextUtils.isEmpty(charSequence) && message2 == null && qocVar == null) ? new f1c() : new e1c();
        f1cVar.rich_message = qocVar;
        f1cVar.date = (int) (System.currentTimeMillis() / 1000);
        f1cVar.message = charSequence == null ? "" : charSequence.toString();
        f1cVar.no_webpage = z;
        if (j4 != 0) {
            f1cVar.flags |= 128;
            f1cVar.effect = j4;
        }
        if (message2 != null) {
            m9c m9cVar = new m9c();
            f1cVar.reply_to = m9cVar;
            f1cVar.flags |= 16;
            m9cVar.reply_to_msg_id = message2.id;
            if (pv1Var != null) {
                boolean z3 = pv1Var.m;
                if (z3) {
                    ArrayList arrayList2 = pv1Var.n;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        f1cVar.reply_to.quote_rich = new ArrayList<>(pv1Var.n);
                        k9c k9cVar2 = f1cVar.reply_to;
                        k9cVar2.flags |= 16;
                        k9cVar2.quote_offset = z3 ? pv1Var.o : pv1Var.b;
                    }
                } else {
                    String str = pv1Var.i;
                    m9cVar.quote_text = str;
                    if (str != null) {
                        m9cVar.flags |= 20;
                        m9cVar.quote_offset = pv1Var.b;
                    }
                    ArrayList<TLRPC.MessageEntity> arrayList3 = pv1Var.j;
                    m9cVar.quote_entities = arrayList3;
                    if (arrayList3 != null && !arrayList3.isEmpty()) {
                        f1cVar.reply_to.quote_entities = new ArrayList<>(f1cVar.reply_to.quote_entities);
                        f1cVar.reply_to.flags |= 8;
                    }
                }
                dc7 dc7Var = pv1Var.a;
                if (dc7Var != null && dc7Var.k != null) {
                    ukc C1 = getMessagesController().C1(j);
                    ukc ukcVar = pv1Var.a.k.peer_id;
                    if (!dc7.L5(C1, ukcVar)) {
                        k9c k9cVar3 = f1cVar.reply_to;
                        k9cVar3.flags |= 2;
                        k9cVar3.reply_to_peer_id = getMessagesController().p1(ukcVar);
                    }
                }
            } else if (j != dc7.E0(message2)) {
                k9c k9cVar4 = f1cVar.reply_to;
                k9cVar4.flags |= 2;
                k9cVar4.reply_to_peer_id = getMessagesController().p1(getMessagesController().C1(dc7.E0(message2)));
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            f1cVar.entities = arrayList;
            f1cVar.flags |= 8;
        }
        bxb O0 = mk7.w1(this.currentAccount).O0(Long.valueOf(-j));
        if (qe2.p0(O0) && qe2.A(this.currentAccount, O0, 24)) {
            f1cVar.flags |= 16;
            k9c k9cVar5 = f1cVar.reply_to;
            if (k9cVar5 == null) {
                s9c s9cVar = new s9c();
                f1cVar.reply_to = s9cVar;
                s9cVar.monoforum_peer_id = getMessagesController().n1(j3);
            } else {
                k9cVar5.monoforum_peer_id = getMessagesController().n1(j3);
                f1cVar.reply_to.flags |= 32;
            }
        }
        if (zucVar != null) {
            f1cVar.suggested_post = zucVar;
        }
        sp6 sp6Var = (sp6) this.x1.f(j);
        d1c d1cVar = sp6Var == null ? null : (d1c) sp6Var.f(j3);
        if (!z2) {
            if (d1cVar != null) {
                if (d1cVar.message.equals(f1cVar.message)) {
                    k9c k9cVar6 = d1cVar.reply_to;
                    k9c k9cVar7 = f1cVar.reply_to;
                    if (k9cVar6 != k9cVar7) {
                        boolean z4 = k9cVar6 instanceof m9c;
                        if (z4 == (k9cVar7 instanceof m9c)) {
                            if (z4) {
                                if (dc7.K5(k9cVar6.reply_to_peer_id, k9cVar7.reply_to_peer_id) && TextUtils.equals(k9cVar6.quote_text, k9cVar7.quote_text)) {
                                    ArrayList<TL_iv.RichText> arrayList4 = k9cVar6.quote_rich;
                                    if (arrayList4 != null || k9cVar7.quote_rich != null) {
                                        ArrayList<TL_iv.RichText> arrayList5 = k9cVar7.quote_rich;
                                    }
                                }
                            } else if (k9cVar6 instanceof t9c) {
                                if (dc7.K5(k9cVar6.peer, k9cVar7.peer)) {
                                }
                            }
                        }
                    }
                    zuc zucVar2 = d1cVar.suggested_post;
                    zuc zucVar3 = f1cVar.suggested_post;
                    if (zucVar2 != zucVar3) {
                        if ((zucVar2 == null) == (zucVar3 == null)) {
                            TL_stars.StarsAmount starsAmount = zucVar2.price;
                            TL_stars.StarsAmount starsAmount2 = zucVar3.price;
                            uk m = uk.m(starsAmount);
                            uk m2 = uk.m(starsAmount2);
                            if (m != m2) {
                                if (m != null) {
                                    if (m2 != null) {
                                        if (m.a == m2.a) {
                                        }
                                    }
                                }
                                if (zucVar2.schedule_date == zucVar3.schedule_date) {
                                    if (zucVar2.accepted == zucVar3.accepted) {
                                    }
                                }
                            }
                        }
                    }
                    qoc qocVar2 = d1cVar.rich_message;
                    qoc qocVar3 = f1cVar.rich_message;
                    if (qocVar2 == qocVar3) {
                        equals = true;
                    } else {
                        if ((qocVar2 == null) == (qocVar3 == null)) {
                            try {
                                SerializedData serializedData = new SerializedData(qocVar2.getObjectSize());
                                SerializedData serializedData2 = new SerializedData(qocVar3.getObjectSize());
                                qocVar2.serializeToStream(serializedData);
                                qocVar3.serializeToStream(serializedData2);
                                equals = Arrays.equals(serializedData.toByteArray(), serializedData2.toByteArray());
                            } catch (Exception e) {
                                ug4.g(e, true);
                            }
                        }
                        equals = false;
                    }
                    if (equals && d1cVar.no_webpage == f1cVar.no_webpage && d1cVar.effect == f1cVar.effect) {
                        return;
                    }
                }
            } else if (TextUtils.isEmpty(f1cVar.message) && (((k9cVar = f1cVar.reply_to) == null || k9cVar.reply_to_msg_id == 0) && f1cVar.effect == 0 && f1cVar.rich_message == null && f1cVar.suggested_post == null)) {
                return;
            }
        }
        V1(j, j3, f1cVar, message2, false);
        if (j3 == 0 || qe2.c0(O0) || qe2.p0(O0)) {
            if (!gj3.B(j)) {
                h5e h5eVar = new h5e();
                h5eVar.entities = new ArrayList<>();
                h5eVar.peer = getMessagesController().n1(j);
                h5eVar.message = f1cVar.message;
                h5eVar.no_webpage = f1cVar.no_webpage;
                h5eVar.reply_to = f1cVar.reply_to;
                h5eVar.suggested_post = f1cVar.suggested_post;
                h5eVar.entities = f1cVar.entities;
                qoc qocVar4 = f1cVar.rich_message;
                if (qocVar4 != null) {
                    v9c v9cVar = new v9c();
                    v9cVar.rtl = qocVar4.rtl;
                    v9cVar.blocks = new ArrayList<>(qocVar4.blocks.size());
                    for (int i = 0; i < qocVar4.blocks.size(); i++) {
                        v9cVar.blocks.add(oha.x0(qocVar4.blocks.get(i)));
                    }
                    ArrayList<TLRPC.Photo> arrayList6 = qocVar4.photos;
                    if (arrayList6 != null && !arrayList6.isEmpty()) {
                        for (int i3 = 0; i3 < qocVar4.photos.size(); i3++) {
                            TLRPC.Photo photo = qocVar4.photos.get(i3);
                            w8c w8cVar = new w8c((byte) 0);
                            w8cVar.id = photo.id;
                            w8cVar.access_hash = photo.access_hash;
                            byte[] bArr = photo.file_reference;
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            w8cVar.file_reference = bArr;
                            v9cVar.photos.add(w8cVar);
                        }
                        v9cVar.flags |= 4;
                    }
                    ArrayList<TLRPC.Document> arrayList7 = qocVar4.documents;
                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                        for (int i4 = 0; i4 < qocVar4.documents.size(); i4++) {
                            TLRPC.Document document = qocVar4.documents.get(i4);
                            z5c z5cVar = new z5c((byte) 0);
                            z5cVar.id = document.id;
                            z5cVar.access_hash = document.access_hash;
                            byte[] bArr2 = document.file_reference;
                            if (bArr2 == null) {
                                bArr2 = new byte[0];
                            }
                            z5cVar.file_reference = bArr2;
                            v9cVar.documents.add(z5cVar);
                        }
                        v9cVar.flags |= 8;
                    }
                    h5eVar.rich_message = v9cVar;
                }
                if ((f1cVar.flags & 128) != 0) {
                    h5eVar.effect = f1cVar.effect;
                    h5eVar.flags |= 128;
                }
                getConnectionsManager().sendRequest(h5eVar, new bg1((byte) 2));
            }
            getMessagesController().m5(null);
            getNotificationCenter().k(ex7.r, new Object[0]);
        }
    }

    public final void X(String[] strArr, String str, boolean z, wz6 wz6Var, boolean z2) {
        Y(strArr, str, z, wz6Var, z2, false, false, false, null);
    }

    public final void Y(final String[] strArr, final String str, final boolean z, final wz6 wz6Var, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final Integer num) {
        if (TextUtils.isEmpty(str) || strArr == null) {
            wz6Var.c(null, new ArrayList());
        } else {
            final ArrayList arrayList = new ArrayList(oz3.i);
            getMessagesStorage().a.b(new Runnable() { // from class: jy6
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:79:0x0168  */
                /* JADX WARN: Removed duplicated region for block: B:81:0x017b  */
                /* JADX WARN: Type inference failed for: r6v1 */
                /* JADX WARN: Type inference failed for: r6v2 */
                /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList, java.util.List] */
                /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r6v8, types: [org.telegram.SQLite.SQLiteCursor] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    ArrayList arrayList2;
                    String str2;
                    SQLiteCursor queryFinalized;
                    zz6 zz6Var = zz6.this;
                    String[] strArr2 = strArr;
                    wz6 wz6Var2 = wz6Var;
                    ArrayList arrayList3 = new ArrayList();
                    HashMap hashMap = new HashMap();
                    boolean z6 = false;
                    String str3 = null;
                    for (String str4 : strArr2) {
                        try {
                            arrayList2 = zz6Var.getMessagesStorage().b.queryFinalized("SELECT alias FROM emoji_keywords_info_v2 WHERE lang = ?", str4);
                            if (arrayList2.next()) {
                                str3 = arrayList2.stringValue(0);
                            }
                            arrayList2.dispose();
                            if (str3 != null) {
                                z6 = true;
                            }
                        } catch (Exception e) {
                            e = e;
                            arrayList2 = arrayList3;
                        }
                    }
                    try {
                    } catch (Exception e3) {
                        e = e3;
                        ug4.g(e, true);
                        Collections.sort(arrayList2, new ry4(arrayList, (byte) 2));
                        if (z2) {
                        }
                    }
                    if (!z6) {
                        nm.h3(new me5((Object) zz6Var, (Object) strArr2, (Object) wz6Var2, (Object) arrayList3, (byte) 28));
                        return;
                    }
                    arrayList2 = arrayList3;
                    boolean z7 = z4;
                    String str5 = str;
                    if (z7) {
                        int[] iArr = new int[1];
                        ArrayList j = oz3.j(str5, iArr);
                        if (iArr[0] > 0) {
                            for (int i = 0; i < j.size(); i++) {
                                String charSequence = ((mz3) j.get(i)).c.toString();
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= arrayList2.size()) {
                                        vz6 vz6Var = new vz6();
                                        vz6Var.a = charSequence;
                                        vz6Var.b = "";
                                        arrayList2.add(vz6Var);
                                        break;
                                    }
                                    if (!TextUtils.equals(((vz6) arrayList2.get(i3)).a, charSequence)) {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    String lowerCase = str5.toLowerCase();
                    for (int i4 = 0; i4 < 2; i4++) {
                        if (i4 == 1) {
                            String S0 = fj6.D0().S0(lowerCase, false, false);
                            if (!S0.equals(lowerCase)) {
                                lowerCase = S0;
                            }
                        }
                        StringBuilder sb = new StringBuilder(lowerCase);
                        int length = sb.length();
                        while (true) {
                            if (length <= 0) {
                                str2 = null;
                                break;
                            }
                            length--;
                            char charAt = (char) (sb.charAt(length) + 1);
                            sb.setCharAt(length, charAt);
                            if (charAt != 0) {
                                str2 = sb.toString();
                                break;
                            }
                        }
                        if (z) {
                            queryFinalized = zz6Var.getMessagesStorage().b.queryFinalized("SELECT emoji, keyword FROM emoji_keywords_v2 WHERE keyword = ?", lowerCase);
                        } else if (str2 != null) {
                            queryFinalized = zz6Var.getMessagesStorage().b.queryFinalized("SELECT emoji, keyword FROM emoji_keywords_v2 WHERE keyword >= ? AND keyword < ?", lowerCase, str2);
                        } else {
                            lowerCase = lowerCase + "%";
                            queryFinalized = zz6Var.getMessagesStorage().b.queryFinalized("SELECT emoji, keyword FROM emoji_keywords_v2 WHERE keyword LIKE ?", lowerCase);
                        }
                        while (queryFinalized.next()) {
                            String replace = queryFinalized.stringValue(0).replace("️", "");
                            if (hashMap.get(replace) == null) {
                                hashMap.put(replace, Boolean.TRUE);
                                vz6 vz6Var2 = new vz6();
                                vz6Var2.a = replace;
                                vz6Var2.b = queryFinalized.stringValue(1);
                                arrayList2.add(vz6Var2);
                            }
                        }
                        queryFinalized.dispose();
                    }
                    Collections.sort(arrayList2, new ry4(arrayList, (byte) 2));
                    if (z2) {
                        nm.h3(new uy6(wz6Var2, arrayList2, str3, (byte) 1));
                    } else {
                        zz6Var.R(arrayList2, num, z3, z5, new uy6(wz6Var2, arrayList2, str3, (byte) 0));
                    }
                }
            });
        }
    }

    public final void Y0(boolean z) {
        if (this.L1) {
            return;
        }
        if (!this.M1 || z) {
            final byte b = 0;
            final SharedPreferences l = oq1.l(new StringBuilder("recent_reactions_"), this.currentAccount, a.b, 0);
            final SharedPreferences l2 = oq1.l(new StringBuilder("top_reactions_"), this.currentAccount, a.b, 0);
            this.I1.clear();
            this.J1.clear();
            this.I1.addAll(X0(l));
            this.J1.addAll(X0(l2));
            final byte b3 = 1;
            this.L1 = true;
            this.M1 = true;
            final boolean[] zArr = new boolean[2];
            o2e o2eVar = new o2e();
            o2eVar.hash = l.getLong("hash", 0L);
            o2eVar.limit = 50;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(o2eVar, new RequestDelegate(this) { // from class: oy6
                public final /* synthetic */ zz6 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b) {
                        case 0:
                            final byte b4 = 0;
                            final zz6 zz6Var = this.b;
                            final SharedPreferences sharedPreferences = l;
                            final boolean[] zArr2 = zArr;
                            nm.h3(new Runnable() { // from class: gz6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    boolean[] zArr3 = zArr2;
                                    SharedPreferences sharedPreferences2 = sharedPreferences;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    zz6 zz6Var2 = zz6Var;
                                    switch (b5) {
                                        case 0:
                                            ArrayList arrayList = zz6Var2.I1;
                                            if (tL_error2 == null && (tLObject2 instanceof vfd)) {
                                                vfd vfdVar = (vfd) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(vfdVar.reactions);
                                                zz6.X1(sharedPreferences2, vfdVar.hash, vfdVar.reactions);
                                            }
                                            zArr3[0] = true;
                                            if (zArr3[1]) {
                                                zz6Var2.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = zz6Var2.J1;
                                            if (tL_error2 == null && (tLObject2 instanceof vfd)) {
                                                vfd vfdVar2 = (vfd) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(vfdVar2.reactions);
                                                zz6.X1(sharedPreferences2, vfdVar2.hash, vfdVar2.reactions);
                                            }
                                            zArr3[1] = true;
                                            if (zArr3[0]) {
                                                zz6Var2.L1 = false;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b5 = 1;
                            final zz6 zz6Var2 = this.b;
                            final SharedPreferences sharedPreferences2 = l;
                            final boolean[] zArr3 = zArr;
                            nm.h3(new Runnable() { // from class: gz6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    boolean[] zArr32 = zArr3;
                                    SharedPreferences sharedPreferences22 = sharedPreferences2;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    zz6 zz6Var22 = zz6Var2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = zz6Var22.I1;
                                            if (tL_error2 == null && (tLObject2 instanceof vfd)) {
                                                vfd vfdVar = (vfd) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(vfdVar.reactions);
                                                zz6.X1(sharedPreferences22, vfdVar.hash, vfdVar.reactions);
                                            }
                                            zArr32[0] = true;
                                            if (zArr32[1]) {
                                                zz6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = zz6Var22.J1;
                                            if (tL_error2 == null && (tLObject2 instanceof vfd)) {
                                                vfd vfdVar2 = (vfd) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(vfdVar2.reactions);
                                                zz6.X1(sharedPreferences22, vfdVar2.hash, vfdVar2.reactions);
                                            }
                                            zArr32[1] = true;
                                            if (zArr32[0]) {
                                                zz6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
            h3e h3eVar = new h3e();
            h3eVar.hash = l2.getLong("hash", 0L);
            h3eVar.limit = 100;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(h3eVar, new RequestDelegate(this) { // from class: oy6
                public final /* synthetic */ zz6 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b3) {
                        case 0:
                            final byte b4 = 0;
                            final zz6 zz6Var = this.b;
                            final SharedPreferences sharedPreferences = l2;
                            final boolean[] zArr2 = zArr;
                            nm.h3(new Runnable() { // from class: gz6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b4;
                                    boolean[] zArr32 = zArr2;
                                    SharedPreferences sharedPreferences22 = sharedPreferences;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    zz6 zz6Var22 = zz6Var;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = zz6Var22.I1;
                                            if (tL_error2 == null && (tLObject2 instanceof vfd)) {
                                                vfd vfdVar = (vfd) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(vfdVar.reactions);
                                                zz6.X1(sharedPreferences22, vfdVar.hash, vfdVar.reactions);
                                            }
                                            zArr32[0] = true;
                                            if (zArr32[1]) {
                                                zz6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = zz6Var22.J1;
                                            if (tL_error2 == null && (tLObject2 instanceof vfd)) {
                                                vfd vfdVar2 = (vfd) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(vfdVar2.reactions);
                                                zz6.X1(sharedPreferences22, vfdVar2.hash, vfdVar2.reactions);
                                            }
                                            zArr32[1] = true;
                                            if (zArr32[0]) {
                                                zz6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b5 = 1;
                            final zz6 zz6Var2 = this.b;
                            final SharedPreferences sharedPreferences2 = l2;
                            final boolean[] zArr3 = zArr;
                            nm.h3(new Runnable() { // from class: gz6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    boolean[] zArr32 = zArr3;
                                    SharedPreferences sharedPreferences22 = sharedPreferences2;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    zz6 zz6Var22 = zz6Var2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = zz6Var22.I1;
                                            if (tL_error2 == null && (tLObject2 instanceof vfd)) {
                                                vfd vfdVar = (vfd) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(vfdVar.reactions);
                                                zz6.X1(sharedPreferences22, vfdVar.hash, vfdVar.reactions);
                                            }
                                            zArr32[0] = true;
                                            if (zArr32[1]) {
                                                zz6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = zz6Var22.J1;
                                            if (tL_error2 == null && (tLObject2 instanceof vfd)) {
                                                vfd vfdVar2 = (vfd) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(vfdVar2.reactions);
                                                zz6.X1(sharedPreferences22, vfdVar2.hash, vfdVar2.reactions);
                                            }
                                            zArr32[1] = true;
                                            if (zArr32[0]) {
                                                zz6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
        }
    }

    public final void Y1(sp6 sp6Var, ArrayList arrayList, boolean z) {
        getMessagesStorage().a.b(new di((Object) this, z, (Object) arrayList, (Object) sp6Var, (byte) 25));
    }

    public final ArrayList Z(CharSequence[] charSequenceArr, boolean z, boolean z2) {
        int i;
        boolean z3;
        int i3;
        int i4;
        ArrayList arrayList = null;
        if (charSequenceArr[0] == null) {
            return null;
        }
        int i5 = -1;
        int i6 = -1;
        boolean z4 = false;
        int i7 = 0;
        while (true) {
            if (!z2) {
                break;
            }
            int indexOf = TextUtils.indexOf(charSequenceArr[0], !z4 ? "`" : "```", i7);
            if (indexOf == i5) {
                break;
            }
            if (i6 == i5) {
                z4 = charSequenceArr[0].length() - indexOf > 2 && charSequenceArr[0].charAt(indexOf + 1) == '`' && charSequenceArr[0].charAt(indexOf + 2) == '`';
                i6 = indexOf;
                i7 = indexOf + (z4 ? 3 : 1);
            } else {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i8 = (z4 ? 3 : 1) + indexOf; i8 < charSequenceArr[0].length() && charSequenceArr[0].charAt(i8) == '`'; i8++) {
                    indexOf++;
                }
                int i9 = (z4 ? 3 : 1) + indexOf;
                if (z4) {
                    char charAt = i6 > 0 ? charSequenceArr[0].charAt(i6 - 1) : (char) 0;
                    int i10 = (charAt == ' ' || charAt == '\n') ? 1 : 0;
                    int i11 = i6 + 3;
                    int indexOf2 = TextUtils.indexOf(charSequenceArr[0], '\n', i11);
                    String str = "";
                    String substring = (indexOf2 < 0 || indexOf2 - i11 <= 0) ? "" : charSequenceArr[0].toString().substring(i11, indexOf2);
                    CharSequence h22 = h2(0, i6 - i10, charSequenceArr[0]);
                    int length = substring.length() + i11 + (!substring.isEmpty());
                    if (length >= 0 && length < charSequenceArr[0].length() && length <= indexOf) {
                        CharSequence h23 = h2(length, indexOf, charSequenceArr[0]);
                        int i12 = indexOf + 3;
                        char charAt2 = i12 < charSequenceArr[0].length() ? charSequenceArr[0].charAt(i12) : (char) 0;
                        CharSequence charSequence = charSequenceArr[0];
                        CharSequence h24 = h2(i12 + ((charAt2 == ' ' || charAt2 == '\n') ? 1 : 0), charSequence.length(), charSequence);
                        if (h22.length() != 0) {
                            h22 = nm.C(h22, "\n");
                        } else {
                            i10 = 1;
                        }
                        if (h24.length() > 0 && h24.charAt(0) != '\n') {
                            h24 = nm.C("\n", h24);
                        }
                        if (h23.length() <= 0 || h23.charAt(h23.length() - 1) != '\n') {
                            i4 = 0;
                        } else {
                            h23 = h2(0, h23.length() - 1, h23);
                            i4 = 1;
                        }
                        if (!TextUtils.isEmpty(h23)) {
                            if (h23.length() > 1 && h23.charAt(0) == '\n') {
                                h23 = h23.subSequence(1, h23.length());
                                indexOf--;
                            }
                            charSequenceArr[0] = nm.C(h22, h23, h24);
                            TLRPC.TL_messageEntityPre tL_messageEntityPre = new TLRPC.TL_messageEntityPre();
                            int i13 = i10 ^ 1;
                            tL_messageEntityPre.offset = i6 + i13;
                            tL_messageEntityPre.length = ((((indexOf - i6) - 3) - (substring.length() + (!substring.isEmpty()))) + i13) - i4;
                            if (!TextUtils.isEmpty(substring) && substring.trim().length() != 0) {
                                str = substring;
                            }
                            tL_messageEntityPre.language = str;
                            arrayList.add(tL_messageEntityPre);
                            i9 -= 6;
                        }
                        i7 = i9;
                        z4 = false;
                        i5 = -1;
                        i6 = -1;
                    }
                    i7 = i9;
                    i5 = -1;
                } else {
                    int i14 = i6 + 1;
                    if (i14 != indexOf) {
                        CharSequence charSequence2 = charSequenceArr[0];
                        if (!(charSequence2 instanceof Spanned) || ((dm2[]) ((Spanned) charSequence2).getSpans(Utilities.j(i6, charSequence2.length(), 0), Utilities.j(i14, charSequenceArr[0].length(), 0), dm2.class)).length <= 0) {
                            CharSequence h25 = h2(0, i6, charSequenceArr[0]);
                            CharSequence h26 = h2(i14, indexOf, charSequenceArr[0]);
                            CharSequence charSequence3 = charSequenceArr[0];
                            charSequenceArr[0] = nm.C(h25, h26, h2(indexOf + 1, charSequence3.length(), charSequence3));
                            TLRPC.TL_messageEntityCode tL_messageEntityCode = new TLRPC.TL_messageEntityCode();
                            tL_messageEntityCode.offset = i6;
                            tL_messageEntityCode.length = (indexOf - i6) - 1;
                            arrayList.add(tL_messageEntityCode);
                            i9 -= 2;
                        } else {
                            i7 = i9;
                            i5 = -1;
                        }
                    }
                    i7 = i9;
                    z4 = false;
                    i5 = -1;
                    i6 = -1;
                }
            }
        }
        if (i6 != i5 && z4) {
            CharSequence h27 = h2(0, i6, charSequenceArr[0]);
            CharSequence charSequence4 = charSequenceArr[0];
            charSequenceArr[0] = nm.C(h27, h2(i6 + 2, charSequence4.length(), charSequence4));
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            TLRPC.TL_messageEntityCode tL_messageEntityCode2 = new TLRPC.TL_messageEntityCode();
            tL_messageEntityCode2.offset = i6;
            tL_messageEntityCode2.length = 1;
            arrayList.add(tL_messageEntityCode2);
        }
        CharSequence charSequence5 = charSequenceArr[0];
        if (charSequence5 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence5;
            pke[] pkeVarArr = (pke[]) spanned.getSpans(0, charSequence5.length(), pke.class);
            if (pkeVarArr != null && pkeVarArr.length > 0) {
                for (pke pkeVar : pkeVarArr) {
                    int spanStart = spanned.getSpanStart(pkeVar);
                    int spanEnd = spanned.getSpanEnd(pkeVar);
                    if (!B(spanStart, arrayList, false) && !B(spanEnd, arrayList, true)) {
                        if (arrayList != null && !arrayList.isEmpty()) {
                            int size = arrayList.size();
                            for (0; i3 < size; i3 + 1) {
                                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i3);
                                int i15 = messageEntity.offset;
                                i3 = (i15 <= spanStart || i15 + messageEntity.length > spanEnd) ? i3 + 1 : 0;
                            }
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        e(pkeVar.b.a, spanStart, spanEnd, arrayList);
                    }
                }
            }
            c7f[] c7fVarArr = (c7f[]) spanned.getSpans(0, charSequenceArr[0].length(), c7f.class);
            if (c7fVarArr != null && c7fVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i16 = 0; i16 < c7fVarArr.length; i16++) {
                    TLRPC.TL_inputMessageEntityMentionName tL_inputMessageEntityMentionName = new TLRPC.TL_inputMessageEntityMentionName();
                    mk7 messagesController = getMessagesController();
                    tL_inputMessageEntityMentionName.user_id = messagesController.u1(messagesController.b2(Utilities.B(c7fVarArr[i16].getURL())));
                    tL_inputMessageEntityMentionName.offset = spanned.getSpanStart(c7fVarArr[i16]);
                    tL_inputMessageEntityMentionName.length = Math.min(spanned.getSpanEnd(c7fVarArr[i16]), charSequenceArr[0].length()) - tL_inputMessageEntityMentionName.offset;
                    if (charSequenceArr[0].charAt((r10 + r7) - 1) == ' ') {
                        tL_inputMessageEntityMentionName.length--;
                    }
                    arrayList.add(tL_inputMessageEntityMentionName);
                }
            }
            b7f[] b7fVarArr = (b7f[]) spanned.getSpans(0, charSequenceArr[0].length(), b7f.class);
            if (b7fVarArr != null && b7fVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i17 = 0; i17 < b7fVarArr.length; i17++) {
                    TLRPC.TL_messageEntityTextUrl tL_messageEntityTextUrl = new TLRPC.TL_messageEntityTextUrl();
                    tL_messageEntityTextUrl.offset = spanned.getSpanStart(b7fVarArr[i17]);
                    tL_messageEntityTextUrl.length = Math.min(spanned.getSpanEnd(b7fVarArr[i17]), charSequenceArr[0].length()) - tL_messageEntityTextUrl.offset;
                    tL_messageEntityTextUrl.url = b7fVarArr[i17].getURL();
                    arrayList.add(tL_messageEntityTextUrl);
                    oke okeVar = b7fVarArr[i17].a;
                    if (okeVar != null) {
                        int i18 = okeVar.a;
                        int i19 = tL_messageEntityTextUrl.offset;
                        e(i18, i19, tL_messageEntityTextUrl.length + i19, arrayList);
                    }
                }
            }
            nn[] nnVarArr = (nn[]) spanned.getSpans(0, charSequenceArr[0].length(), nn.class);
            if (nnVarArr != null && nnVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (nn nnVar : nnVarArr) {
                    if (nnVar != null) {
                        try {
                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                            tL_messageEntityCustomEmoji.offset = spanned.getSpanStart(nnVar);
                            tL_messageEntityCustomEmoji.length = Math.min(spanned.getSpanEnd(nnVar), charSequenceArr[0].length()) - tL_messageEntityCustomEmoji.offset;
                            tL_messageEntityCustomEmoji.document_id = nnVar.getDocumentId();
                            tL_messageEntityCustomEmoji.document = nnVar.document;
                            arrayList.add(tL_messageEntityCustomEmoji);
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                    }
                }
            }
            dm2[] dm2VarArr = (dm2[]) spanned.getSpans(0, charSequenceArr[0].length(), dm2.class);
            if (dm2VarArr != null && dm2VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (dm2 dm2Var : dm2VarArr) {
                    if (dm2Var != null) {
                        try {
                            TLRPC.TL_messageEntityPre tL_messageEntityPre2 = new TLRPC.TL_messageEntityPre();
                            tL_messageEntityPre2.offset = spanned.getSpanStart(dm2Var);
                            tL_messageEntityPre2.length = Math.min(spanned.getSpanEnd(dm2Var), charSequenceArr[0].length()) - tL_messageEntityPre2.offset;
                            tL_messageEntityPre2.language = dm2Var.a;
                            arrayList.add(tL_messageEntityPre2);
                        } catch (Exception e3) {
                            ug4.g(e3, true);
                        }
                    }
                }
            }
            yb9[] yb9VarArr = (yb9[]) spanned.getSpans(0, charSequenceArr[0].length(), yb9.class);
            if (yb9VarArr != null && yb9VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (yb9 yb9Var : yb9VarArr) {
                    if (yb9Var != null) {
                        try {
                            TLRPC.TL_messageEntityBlockquote tL_messageEntityBlockquote = new TLRPC.TL_messageEntityBlockquote();
                            tL_messageEntityBlockquote.offset = spanned.getSpanStart(yb9Var);
                            tL_messageEntityBlockquote.length = Math.min(spanned.getSpanEnd(yb9Var), charSequenceArr[0].length()) - tL_messageEntityBlockquote.offset;
                            tL_messageEntityBlockquote.collapsed = yb9Var.e;
                            arrayList.add(tL_messageEntityBlockquote);
                        } catch (Exception e4) {
                            ug4.g(e4, true);
                        }
                    }
                }
            }
            ht4[] ht4VarArr = (ht4[]) spanned.getSpans(0, charSequenceArr[0].length(), ht4.class);
            if (ht4VarArr != null && ht4VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (ht4 ht4Var : ht4VarArr) {
                    if (ht4Var != null) {
                        try {
                            TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                            tL_messageEntityFormattedDate.offset = spanned.getSpanStart(ht4Var);
                            tL_messageEntityFormattedDate.length = Math.min(spanned.getSpanEnd(ht4Var), charSequenceArr[0].length()) - tL_messageEntityFormattedDate.offset;
                            TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = ht4Var.b;
                            tL_messageEntityFormattedDate.relative = tL_messageEntityFormattedDate2.relative;
                            tL_messageEntityFormattedDate.short_time = tL_messageEntityFormattedDate2.short_time;
                            tL_messageEntityFormattedDate.long_time = tL_messageEntityFormattedDate2.long_time;
                            tL_messageEntityFormattedDate.long_date = tL_messageEntityFormattedDate2.long_date;
                            tL_messageEntityFormattedDate.short_date = tL_messageEntityFormattedDate2.short_date;
                            tL_messageEntityFormattedDate.day_of_week = tL_messageEntityFormattedDate2.day_of_week;
                            tL_messageEntityFormattedDate.date = tL_messageEntityFormattedDate2.date;
                            arrayList.add(tL_messageEntityFormattedDate);
                        } catch (Exception e5) {
                            ug4.g(e5, true);
                        }
                    }
                }
            }
            if (spanned instanceof Spannable) {
                Spannable spannable = (Spannable) spanned;
                nm.c(spannable, 1, false, false);
                URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, charSequenceArr[0].length(), URLSpan.class);
                if (uRLSpanArr != null && uRLSpanArr.length > 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    for (int i20 = 0; i20 < uRLSpanArr.length; i20++) {
                        URLSpan uRLSpan = uRLSpanArr[i20];
                        if (!(uRLSpan instanceof b7f) && !(uRLSpan instanceof c7f) && !(uRLSpan instanceof ht4)) {
                            TLRPC.TL_messageEntityUrl tL_messageEntityUrl = new TLRPC.TL_messageEntityUrl();
                            tL_messageEntityUrl.offset = spanned.getSpanStart(uRLSpanArr[i20]);
                            tL_messageEntityUrl.length = Math.min(spanned.getSpanEnd(uRLSpanArr[i20]), charSequenceArr[0].length()) - tL_messageEntityUrl.offset;
                            tL_messageEntityUrl.url = uRLSpanArr[i20].getURL();
                            arrayList.add(tL_messageEntityUrl);
                            spannable.removeSpan(uRLSpanArr[i20]);
                        }
                    }
                }
            }
        }
        CharSequence charSequence6 = charSequenceArr[0];
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (charSequence6 != null && charSequence6.length() >= 48) {
            Matcher matcher = k2.matcher(charSequence6);
            while (matcher.find()) {
                int start = matcher.start();
                int end = matcher.end();
                while (true) {
                    if (i < arrayList.size()) {
                        TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList.get(i);
                        int i21 = messageEntity2.offset;
                        i = (nm.D1(start, end, i21, messageEntity2.length + i21) && ((messageEntity2 instanceof TLRPC.TL_messageEntityPre) || (messageEntity2 instanceof TLRPC.TL_messageEntityCode) || (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) || (messageEntity2 instanceof TLRPC.TL_messageEntityTonAddress) || (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl))) ? 0 : i + 1;
                    } else {
                        try {
                            z3 = WalletEngine2.isValidAddress(matcher.group());
                        } catch (Throwable th) {
                            ug4.g(th, true);
                            z3 = false;
                        }
                        if (z3) {
                            TLRPC.TL_messageEntityTonAddress tL_messageEntityTonAddress = new TLRPC.TL_messageEntityTonAddress();
                            tL_messageEntityTonAddress.offset = start;
                            tL_messageEntityTonAddress.length = end - start;
                            arrayList.add(tL_messageEntityTonAddress);
                        }
                    }
                }
            }
        }
        if (z2) {
            charSequence6 = m1(m1(m1(charSequence6, X1, arrayList, new ej6((byte) 13)), Y1, arrayList, new ej6((byte) 14)), Z1, arrayList, new ej6((byte) 15));
            if (z) {
                charSequence6 = m1(charSequence6, a2, arrayList, new ej6((byte) 16));
            }
        }
        while (charSequence6.length() > 0 && (charSequence6.charAt(0) == '\n' || charSequence6.charAt(0) == ' ')) {
            int i22 = 1;
            charSequence6 = charSequence6.subSequence(1, charSequence6.length());
            int i23 = 0;
            while (i23 < arrayList.size()) {
                TLRPC.MessageEntity messageEntity3 = (TLRPC.MessageEntity) arrayList.get(i23);
                int i24 = messageEntity3.offset;
                if (i24 == 0) {
                    messageEntity3.length -= i22;
                }
                messageEntity3.offset = Math.max(0, i24 - 1);
                i23++;
                i22 = 1;
            }
        }
        while (charSequence6.length() > 0 && (charSequence6.charAt(charSequence6.length() - 1) == '\n' || charSequence6.charAt(charSequence6.length() - 1) == ' ')) {
            charSequence6 = charSequence6.subSequence(0, charSequence6.length() - 1);
            for (int i25 = 0; i25 < arrayList.size(); i25++) {
                TLRPC.MessageEntity messageEntity4 = (TLRPC.MessageEntity) arrayList.get(i25);
                if (messageEntity4.offset + messageEntity4.length > charSequence6.length()) {
                    messageEntity4.length--;
                }
            }
        }
        charSequenceArr[0] = charSequence6;
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x001e, code lost:
    
        r9 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x001c, code lost:
    
        if (r7.l0[r11] != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000e, code lost:
    
        if (r7.o0 != false) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [j1e, org.telegram.tgnet.TLMethod] */
    /* JADX WARN: Type inference failed for: r1v3, types: [f3e, org.telegram.tgnet.TLMethod] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [f3e, org.telegram.tgnet.TLMethod] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(boolean z, boolean z2, boolean z3, int i) {
        ?? f3eVar;
        p2e p2eVar;
        boolean[] zArr = this.k0;
        boolean z4 = false;
        byte b = 1;
        if (z) {
            if (this.n0) {
                return;
            } else {
                this.n0 = true;
            }
        } else if (zArr[i]) {
            return;
        } else {
            zArr[i] = true;
        }
        if (z2) {
            getMessagesStorage().a.b(new lz6(this, z, i, z4 ? 1 : 0));
            return;
        }
        SharedPreferences sharedPreferences = mk7.w1(this.currentAccount).e4;
        if (!z3) {
            if (Math.abs(System.currentTimeMillis() - (z ? sharedPreferences.getLong("lastGifLoadTime", 0L) : i == 0 ? sharedPreferences.getLong("lastStickersLoadTime", 0L) : i == 1 ? sharedPreferences.getLong("lastStickersLoadTimeMask", 0L) : i == 3 ? sharedPreferences.getLong("lastStickersLoadTimeGreet", 0L) : i == 5 ? sharedPreferences.getLong("lastStickersLoadTimeEmojiPacks", 0L) : i == 7 ? sharedPreferences.getLong("lastStickersLoadTimePremiumStickers", 0L) : sharedPreferences.getLong("lastStickersLoadTimeFavs", 0L))) < 3600000) {
                if (z) {
                    this.n0 = false;
                    return;
                } else {
                    zArr[i] = false;
                    return;
                }
            }
        }
        if (z) {
            u2e u2eVar = new u2e();
            u2eVar.hash = q(ex7.d3, this.m0);
            getConnectionsManager().sendRequest(u2eVar, new xy6(this, i, b));
            return;
        }
        byte b3 = 2;
        ArrayList[] arrayListArr = this.j0;
        if (i == 2) {
            ?? j1eVar = new j1e();
            j1eVar.hash = q(ex7.d3, arrayListArr[i]);
            p2eVar = j1eVar;
        } else {
            if (i == 3) {
                f3eVar = new f3e();
                f3eVar.emoticon = "👋".concat(oz3.c("⭐"));
                f3eVar.hash = q(ex7.d3, arrayListArr[i]);
            } else if (i == 7) {
                f3eVar = new f3e();
                f3eVar.emoticon = "📂".concat(oz3.c("⭐"));
                f3eVar.hash = q(ex7.d3, arrayListArr[i]);
            } else {
                p2e p2eVar2 = new p2e();
                p2eVar2.hash = q(ex7.d3, arrayListArr[i]);
                p2eVar2.attached = i == 1;
                p2eVar = p2eVar2;
            }
            p2eVar = f3eVar;
        }
        getConnectionsManager().sendRequest(p2eVar, new xy6(this, i, b3));
    }

    public final void Z1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        if (tL_messages_stickerSet == null || tL_messages_stickerSet.set == null) {
            return;
        }
        byte b = 4;
        getMessagesStorage().a.b(new uw6(this, tL_messages_stickerSet, b));
        if (this.N0) {
            return;
        }
        this.N0 = true;
        getMessagesStorage().a.b(new mz6(this, b));
    }

    public final long a0() {
        long j = 0;
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.w0;
            if (i >= arrayListArr[0].size()) {
                return j;
            }
            TLRPC.StickerSet stickerSet = ((juc) arrayListArr[0].get(i)).set;
            if (!stickerSet.archived) {
                j = s(j, stickerSet.id);
            }
            i++;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v15 long, still in use, count: 2, list:
          (r13v15 long) from 0x01e5: PHI (r13v16 long) = (r13v15 long), (r13v18 long), (r13v19 long) binds: [B:196:0x01e1, B:162:0x01e3, B:161:0x01d8] A[DONT_GENERATE, DONT_INLINE]
          (r13v15 long) from 0x01df: CMP_L (r13v15 long), (0 long) A[WRAPPED] (LINE:480)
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
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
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
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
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
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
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
    /* JADX WARN: Removed duplicated region for block: B:116:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0382 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(java.util.ArrayList r21, long r22, int r24, long r25, java.lang.Runnable r27, int r28, xqe r29) {
        /*
            Method dump skipped, instructions count: 961
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zz6.a1(java.util.ArrayList, long, int, long, java.lang.Runnable, int, xqe):void");
    }

    public final boolean a2() {
        boolean[] zArr = this.b1;
        return (zArr[0] && this.R0 == 0 && zArr[1]) || this.k1 || this.l1;
    }

    public final void b(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        long j = tL_messages_stickerSet.set.id;
        sp6 sp6Var = this.M;
        if (sp6Var.h(j) < 0) {
            String str = tL_messages_stickerSet.set.short_name;
            ConcurrentHashMap concurrentHashMap = this.R;
            if (concurrentHashMap.containsKey(str)) {
                return;
            }
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            int i = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
            ArrayList[] arrayListArr = this.K;
            arrayListArr[i].add(0, tL_messages_stickerSet);
            sp6Var.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
            this.N.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
            concurrentHashMap.put(tL_messages_stickerSet.set.short_name, tL_messages_stickerSet);
            sp6 sp6Var2 = new sp6();
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                sp6Var2.k(document.id, document);
            }
            for (int i4 = 0; i4 < tL_messages_stickerSet.packs.size(); i4++) {
                iuc iucVar = tL_messages_stickerSet.packs.get(i4);
                String replace = iucVar.emoticon.replace("️", "");
                iucVar.emoticon = replace;
                ArrayList arrayList = (ArrayList) this.h0.get(replace);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.h0.put(iucVar.emoticon, arrayList);
                }
                for (int i5 = 0; i5 < iucVar.documents.size(); i5++) {
                    Long l = iucVar.documents.get(i5);
                    if (this.g0.h(l.longValue()) < 0) {
                        this.g0.k(l.longValue(), iucVar.emoticon);
                    }
                    TLRPC.Document document2 = (TLRPC.Document) sp6Var2.f(l.longValue());
                    if (document2 != null) {
                        arrayList.add(document2);
                    }
                }
            }
            this.b0[i] = t(arrayListArr[i]);
            getNotificationCenter().k(ex7.z0, Integer.valueOf(i), Boolean.TRUE);
            d1(i, false, true);
        }
    }

    public final TLRPC.TL_messages_stickerSet b0(TLRPC.StickerSet stickerSet) {
        TLRPC.StickerSet stickerSet2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.M.f(stickerSet.id);
        if (tL_messages_stickerSet == null) {
            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.Q.f(stickerSet.id);
            if (tL_messages_stickerSet != null && (stickerSet2 = tL_messages_stickerSet.set) != null) {
                if (stickerSet2.hash != stickerSet.hash) {
                    P0(stickerSet, false);
                }
                return tL_messages_stickerSet;
            }
            P0(stickerSet, true);
        }
        return tL_messages_stickerSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1() {
        Throwable th;
        a2c a2cVar;
        SharedPreferences l = oq1.l(new StringBuilder("restrictedstatuses_"), this.currentAccount, a.b, 0);
        a2c a2cVar2 = null;
        String string = l.getString("restrictedstatuses", null);
        long j = l.getLong("restrictedstatuses_last_check", 0L);
        byte b = 1;
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                a2cVar = (a2c) z1c.a(serializedData, serializedData.readInt32(true), true);
                try {
                    this.S1 = a2cVar;
                } catch (Throwable th2) {
                    th = th2;
                    ug4.g(th, true);
                    a2cVar2 = a2cVar;
                    if (a2cVar2 != null) {
                    }
                    ind indVar = new ind();
                    if (a2cVar2 != null) {
                    }
                    getConnectionsManager().sendRequest(indVar, new xw6(this, l, b));
                }
            } catch (Throwable th3) {
                th = th3;
                a2cVar = null;
            }
            a2cVar2 = a2cVar;
        }
        if (a2cVar2 != null || System.currentTimeMillis() - j > 86400000) {
            ind indVar2 = new ind();
            if (a2cVar2 != null) {
                indVar2.hash = a2cVar2.hash;
            }
            getConnectionsManager().sendRequest(indVar2, new xw6(this, l, b));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b2(String str, final long j, final long j3, final int i, final int i3, final long j4, boolean z, final k2d k2dVar, final bxb bxbVar, final boolean z2, final af9 af9Var) {
        long j5;
        String str2;
        long j6;
        int i4;
        int i5;
        boolean z3;
        long j7;
        k2d k2dVar2;
        bxb bxbVar2;
        af9 af9Var2;
        SparseArray[] sparseArrayArr;
        int i6;
        boolean z4;
        final String str3;
        final int i7;
        final int i8;
        jgd jgdVar;
        int j1;
        long j8;
        boolean z5 = !z;
        if (this.P0 != 0) {
            this.j1 = false;
            getConnectionsManager().cancelRequest(this.P0, true);
            this.P0 = 0;
        }
        if (this.Q0 != 0) {
            getConnectionsManager().cancelRequest(this.Q0, true);
            this.Q0 = 0;
        }
        int[] iArr = this.a1;
        SparseArray[] sparseArrayArr2 = this.f1;
        boolean[] zArr = this.b1;
        ArrayList arrayList = this.c1;
        if (str != null) {
            j5 = 0;
            if (!z) {
                zArr[1] = false;
                zArr[0] = false;
                iArr[1] = 0;
                iArr[0] = 0;
                arrayList.clear();
                this.e1.clear();
                sparseArrayArr2[0].clear();
                sparseArrayArr2[1].clear();
                getNotificationCenter().k(ex7.L0, Integer.valueOf(i));
            }
            str2 = str;
            j6 = j;
            i4 = 0;
        } else {
            if (arrayList.isEmpty()) {
                this.j1 = false;
                return;
            }
            j5 = 0;
            int i9 = ex7.J0;
            if (i3 != 1) {
                if (i3 != 2) {
                    this.j1 = false;
                    return;
                }
                int i10 = this.i1 - 1;
                this.i1 = i10;
                if (i10 < 0) {
                    this.i1 = 0;
                    return;
                }
                if (i10 >= arrayList.size()) {
                    this.i1 = arrayList.size() - 1;
                }
                dc7 dc7Var = (dc7) arrayList.get(this.i1);
                getNotificationCenter().k(i9, Integer.valueOf(i), Integer.valueOf(dc7Var.j1()), Integer.valueOf(f0()), Long.valueOf(dc7.E0(dc7Var.k)), Integer.valueOf(this.i1), Integer.valueOf(l0()), Boolean.valueOf(z2));
                this.j1 = false;
                return;
            }
            int i11 = this.i1 + 1;
            this.i1 = i11;
            if (i11 < arrayList.size()) {
                dc7 dc7Var2 = (dc7) arrayList.get(this.i1);
                getNotificationCenter().k(i9, Integer.valueOf(i), Integer.valueOf(dc7Var2.j1()), Integer.valueOf(f0()), Long.valueOf(dc7.E0(dc7Var2.k)), Integer.valueOf(this.i1), Integer.valueOf(l0()), Boolean.valueOf(z2));
                this.j1 = false;
                return;
            }
            if (zArr[0] && j3 == 0 && zArr[1]) {
                this.i1--;
                this.j1 = false;
                return;
            }
            String str4 = this.h1;
            dc7 dc7Var3 = (dc7) h50.g(1, arrayList);
            if (dc7.E0(dc7Var3.k) != j || zArr[0]) {
                j1 = dc7.E0(dc7Var3.k) == j3 ? dc7Var3.j1() : 0;
                zArr[1] = false;
                j8 = j3;
            } else {
                j1 = dc7Var3.j1();
                j8 = j;
            }
            j6 = j8;
            i4 = j1;
            str2 = str4;
            z5 = false;
        }
        if (str2 != null) {
            i5 = 1;
            if (str2.trim().startsWith("#") || str2.trim().startsWith("$")) {
                z3 = true;
                if (zArr[0] && !zArr[i5] && j3 != j5) {
                    j6 = j3;
                }
                if (j6 == j || !z5) {
                    j7 = j;
                    k2dVar2 = k2dVar;
                    bxbVar2 = bxbVar;
                    af9Var2 = af9Var;
                    sparseArrayArr = sparseArrayArr2;
                } else {
                    if (j3 != j5) {
                        g8c n1 = getMessagesController().n1(j3);
                        final k5e k5eVar = new k5e();
                        k5eVar.peer = n1;
                        this.R0 = j3;
                        int i12 = i5;
                        k5eVar.limit = i12;
                        k5eVar.q = str2;
                        if (k2dVar != null) {
                            k5eVar.from_id = mk7.q1(k2dVar);
                            k5eVar.flags |= i12;
                        } else if (bxbVar != null) {
                            k5eVar.from_id = mk7.o1(bxbVar);
                            k5eVar.flags |= i12;
                        }
                        if (j4 != j5) {
                            if (j == getUserConfig().e() || getMessagesController().F2(j6)) {
                                k5eVar.saved_peer_id = getMessagesController().n1(j4);
                                k5eVar.flags |= 4;
                            } else {
                                k5eVar.top_msg_id = (int) j4;
                                k5eVar.flags |= 2;
                            }
                        }
                        if (af9Var != null) {
                            k5eVar.saved_reaction.add(af9Var.g());
                            k5eVar.flags |= 8;
                        }
                        k5eVar.filter = new tic((byte) 2);
                        this.Q0 = getConnectionsManager().sendRequest(k5eVar, new RequestDelegate() { // from class: bz6
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                final zz6 zz6Var = zz6.this;
                                final long j9 = j3;
                                final k5e k5eVar2 = k5eVar;
                                final long j10 = j;
                                final int i13 = i;
                                final byte b = i3;
                                final long j11 = j4;
                                final k2d k2dVar3 = k2dVar;
                                final bxb bxbVar3 = bxbVar;
                                final boolean z6 = z2;
                                final af9 af9Var3 = af9Var;
                                nm.h3(new Runnable() { // from class: ix6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        zz6 zz6Var2 = zz6.this;
                                        int[] iArr2 = zz6Var2.a1;
                                        boolean[] zArr2 = zz6Var2.b1;
                                        long j12 = zz6Var2.R0;
                                        long j13 = j9;
                                        if (j12 == j13) {
                                            zz6Var2.Q0 = 0;
                                            TLObject tLObject2 = tLObject;
                                            k5e k5eVar3 = k5eVar2;
                                            long j14 = j10;
                                            int i14 = i13;
                                            byte b3 = b;
                                            long j15 = j11;
                                            k2d k2dVar4 = k2dVar3;
                                            bxb bxbVar4 = bxbVar3;
                                            boolean z7 = z6;
                                            af9 af9Var4 = af9Var3;
                                            if (tLObject2 == null) {
                                                zArr2[1] = true;
                                                iArr2[1] = 0;
                                                zz6Var2.b2(k5eVar3.q, j14, j13, i14, b3, j15, true, k2dVar4, bxbVar4, z7, af9Var4);
                                            } else {
                                                ifd ifdVar = (ifd) tLObject2;
                                                zArr2[1] = ifdVar.messages.isEmpty();
                                                iArr2[1] = ifdVar instanceof mfd ? ifdVar.count : ifdVar.messages.size();
                                                zz6Var2.b2(k5eVar3.q, j14, j13, i14, b3, j15, true, k2dVar4, bxbVar4, z7, af9Var4);
                                            }
                                        }
                                    }
                                });
                            }
                        }, 2);
                        return;
                    }
                    j7 = j;
                    k2dVar2 = k2dVar;
                    bxbVar2 = bxbVar;
                    af9Var2 = af9Var;
                    sparseArrayArr = sparseArrayArr2;
                    this.R0 = j5;
                    zArr[1] = true;
                    iArr[1] = 0;
                }
                final k5e k5eVar2 = new k5e();
                k5eVar2.peer = getMessagesController().n1(j6);
                this.W0 = i;
                this.T0 = j7;
                this.X0 = k2dVar2;
                this.Y0 = bxbVar2;
                this.S0 = j4;
                this.U0 = af9Var2;
                k5eVar2.limit = 21;
                k5eVar2.q = str2 == null ? str2 : "";
                k5eVar2.offset_id = i4;
                if (k2dVar2 == null) {
                    k5eVar2.from_id = mk7.q1(k2dVar2);
                    k5eVar2.flags |= 1;
                } else if (bxbVar2 != null) {
                    k5eVar2.from_id = mk7.o1(bxbVar2);
                    k5eVar2.flags |= 1;
                }
                this.k1 = false;
                this.l1 = false;
                i6 = this.V0 + 1;
                this.V0 = i6;
                z4 = j7 != getUserConfig().e();
                if (z4 || af9Var2 == null || !z5) {
                    str3 = str2;
                    i7 = i6;
                } else {
                    this.i1 = 0;
                    this.d1.clear();
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    mk7 messagesController = getMessagesController();
                    long j9 = this.S0;
                    sp6 sp6Var = messagesController.Y4;
                    if (sp6Var != null && (jgdVar = (jgd) sp6Var.f(j9)) != null) {
                        for (int i13 = 0; i13 < jgdVar.tags.size(); i13++) {
                            if (af9Var2.f(jgdVar.tags.get(i13).reaction)) {
                                i8 = jgdVar.tags.get(i13).count;
                                break;
                            }
                        }
                    }
                    i8 = 0;
                    this.Z0 = TextUtils.isEmpty(k5eVar2.q) ? i8 : 0;
                    this.k1 = true;
                    this.l1 = false;
                    cn7 messagesStorage = getMessagesStorage();
                    TLRPC.Reaction g = af9Var.g();
                    long j10 = this.S0;
                    ArrayList arrayList2 = this.e1;
                    int size = arrayList2 != null ? arrayList2.size() : 0;
                    i7 = i6;
                    rbf rbfVar = new rbf() { // from class: cz6
                        @Override // rbf
                        public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                            ArrayList arrayList3 = (ArrayList) obj;
                            ArrayList arrayList4 = (ArrayList) obj2;
                            ArrayList arrayList5 = (ArrayList) obj3;
                            ArrayList arrayList6 = (ArrayList) obj4;
                            zz6 zz6Var = zz6.this;
                            if (i7 == zz6Var.V0) {
                                zz6Var.l1 = arrayList3.size() == i8;
                                zz6Var.k1 = false;
                                zz6Var.getMessagesController().o4(arrayList4, true);
                                zz6Var.getMessagesController().h4(arrayList5, true);
                                cn.g(zz6Var.currentAccount).d(arrayList6);
                                zz6Var.e1 = arrayList3;
                                zz6Var.o2();
                                zz6Var.getNotificationCenter().k(ex7.J0, Integer.valueOf(i), 0, Integer.valueOf(zz6Var.f0()), Long.valueOf(j), Integer.valueOf(zz6Var.i1), Integer.valueOf(zz6Var.l0()), Boolean.TRUE);
                            }
                        }
                    };
                    js3 js3Var = messagesStorage.a;
                    String str5 = str2;
                    mm7 mm7Var = new mm7(messagesStorage, str5, j10, g, ex7.W4, size, true, rbfVar);
                    str3 = str5;
                    js3Var.b(mm7Var);
                }
                if (this.S0 != 0) {
                    if (j6 == getUserConfig().e() || getMessagesController().F2(j6)) {
                        k5eVar2.saved_peer_id = getMessagesController().n1(this.S0);
                        k5eVar2.flags |= 4;
                    } else {
                        k5eVar2.top_msg_id = (int) this.S0;
                        k5eVar2.flags |= 2;
                    }
                }
                if (af9Var != null) {
                    k5eVar2.saved_reaction.add(af9Var.g());
                    k5eVar2.flags |= 8;
                }
                k5eVar2.filter = new tic((byte) 2);
                this.h1 = str3;
                final int i14 = i7;
                final k2d k2dVar3 = k2dVar2;
                final boolean z6 = z4;
                final boolean z7 = z3;
                final long j11 = j6;
                this.P0 = getConnectionsManager().sendRequest(k5eVar2, new RequestDelegate() { // from class: ez6
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                        final ArrayList arrayList3 = new ArrayList();
                        final zz6 zz6Var = zz6.this;
                        final k5e k5eVar3 = k5eVar2;
                        boolean z8 = z6;
                        if (tL_error == null) {
                            ifd ifdVar = (ifd) tLObject;
                            int min = Math.min(ifdVar.messages.size(), k5eVar3.limit - 1);
                            int i15 = 0;
                            while (i15 < min) {
                                boolean z9 = z8;
                                dc7 dc7Var4 = new dc7(zz6Var.currentAccount, ifdVar.messages.get(i15), null, null, null, null, null, true, true, 0L, false, false, z9, 0);
                                if (dc7Var4.L2()) {
                                    dc7Var4.W2 = true;
                                }
                                dc7Var4.a6(str3, !z7);
                                arrayList3.add(dc7Var4);
                                i15++;
                                z8 = z9;
                            }
                        }
                        final boolean z10 = z8;
                        final int i16 = i14;
                        final boolean z11 = z2;
                        final long j12 = j11;
                        final long j13 = j;
                        final int i17 = i;
                        final long j14 = j3;
                        final long j15 = j4;
                        final k2d k2dVar4 = k2dVar3;
                        final bxb bxbVar3 = bxbVar;
                        nm.h3(new Runnable() { // from class: rz6
                            @Override // java.lang.Runnable
                            public final void run() {
                                final zz6 zz6Var2 = zz6.this;
                                if (i16 == zz6Var2.V0) {
                                    zz6Var2.P0 = 0;
                                    final boolean z12 = z11;
                                    if (!z12) {
                                        zz6Var2.j1 = false;
                                    }
                                    TLObject tLObject2 = tLObject;
                                    if (tLObject2 != null) {
                                        final ifd ifdVar2 = (ifd) tLObject2;
                                        int i18 = 0;
                                        while (i18 < ifdVar2.messages.size()) {
                                            TLRPC.Message message = ifdVar2.messages.get(i18);
                                            if ((message instanceof TLRPC.TL_messageEmpty) || (message.action instanceof qfc)) {
                                                ifdVar2.messages.remove(i18);
                                                i18--;
                                            }
                                            i18++;
                                        }
                                        zz6Var2.getMessagesStorage().s1(ifdVar2.users, ifdVar2.chats, true, true);
                                        zz6Var2.getMessagesController().o4(ifdVar2.users, false);
                                        zz6Var2.getMessagesController().h4(ifdVar2.chats, false);
                                        final k5e k5eVar4 = k5eVar3;
                                        final long j16 = j12;
                                        final long j17 = j13;
                                        final int i19 = i17;
                                        final ArrayList arrayList4 = arrayList3;
                                        final boolean z13 = z10;
                                        final long j18 = j14;
                                        final long j19 = j15;
                                        final k2d k2dVar5 = k2dVar4;
                                        final bxb bxbVar4 = bxbVar3;
                                        Runnable runnable = new Runnable() { // from class: fy6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                long j20;
                                                boolean z14;
                                                zz6 zz6Var3 = zz6.this;
                                                boolean[] zArr2 = zz6Var3.b1;
                                                int[] iArr2 = zz6Var3.a1;
                                                ArrayList arrayList5 = zz6Var3.c1;
                                                SparseArray[] sparseArrayArr3 = zz6Var3.f1;
                                                ArrayList arrayList6 = zz6Var3.d1;
                                                k5e k5eVar5 = k5eVar4;
                                                int i20 = k5eVar5.offset_id;
                                                long j21 = j16;
                                                long j22 = j17;
                                                int i21 = i19;
                                                boolean z15 = true;
                                                if (i20 == 0 && j21 == j22) {
                                                    zz6Var3.i1 = 0;
                                                    arrayList6.clear();
                                                    sparseArrayArr3[0].clear();
                                                    sparseArrayArr3[1].clear();
                                                    iArr2[0] = 0;
                                                    j20 = j22;
                                                    zz6Var3.getNotificationCenter().k(ex7.L0, Integer.valueOf(i21));
                                                } else {
                                                    j20 = j22;
                                                }
                                                ifd ifdVar3 = ifdVar2;
                                                int min2 = Math.min(ifdVar3.messages.size(), k5eVar5.limit - 1);
                                                int i22 = 0;
                                                boolean z16 = false;
                                                while (true) {
                                                    z14 = z15;
                                                    if (i22 >= min2) {
                                                        break;
                                                    }
                                                    dc7 dc7Var5 = (dc7) arrayList4.get(i22);
                                                    arrayList6.add(dc7Var5);
                                                    int i23 = min2;
                                                    sparseArrayArr3[j21 == j20 ? (char) 0 : z14 ? 1 : 0].put(dc7Var5.j1(), dc7Var5);
                                                    i22++;
                                                    z15 = z14 ? 1 : 0;
                                                    z16 = z15;
                                                    min2 = i23;
                                                    sparseArrayArr3 = sparseArrayArr3;
                                                }
                                                zz6Var3.o2();
                                                zArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = ifdVar3.messages.size() < k5eVar5.limit ? z14 ? 1 : 0 : false;
                                                iArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = ((ifdVar3 instanceof mfd) || (ifdVar3 instanceof jfd)) ? ifdVar3.count : ifdVar3.messages.size();
                                                boolean isEmpty = arrayList6.isEmpty();
                                                int i24 = ex7.J0;
                                                boolean z17 = z12;
                                                if (isEmpty) {
                                                    ex7 notificationCenter = zz6Var3.getNotificationCenter();
                                                    Integer valueOf = Integer.valueOf(i21);
                                                    Integer valueOf2 = Integer.valueOf(zz6Var3.f0());
                                                    Boolean valueOf3 = Boolean.valueOf(z17);
                                                    Object[] objArr = new Object[7];
                                                    objArr[0] = valueOf;
                                                    objArr[z14 ? 1 : 0] = 0;
                                                    objArr[2] = valueOf2;
                                                    objArr[3] = 0L;
                                                    objArr[4] = 0;
                                                    objArr[5] = 0;
                                                    objArr[6] = valueOf3;
                                                    notificationCenter.k(i24, objArr);
                                                } else if (z16) {
                                                    if (zz6Var3.i1 >= arrayList5.size()) {
                                                        zz6Var3.i1 = arrayList5.size() - 1;
                                                    }
                                                    dc7 dc7Var6 = (dc7) arrayList5.get(zz6Var3.i1);
                                                    ex7 notificationCenter2 = zz6Var3.getNotificationCenter();
                                                    Integer valueOf4 = Integer.valueOf(i21);
                                                    Integer valueOf5 = Integer.valueOf(dc7Var6.j1());
                                                    Integer valueOf6 = Integer.valueOf(zz6Var3.f0());
                                                    Long valueOf7 = Long.valueOf(dc7.E0(dc7Var6.k));
                                                    Integer valueOf8 = Integer.valueOf(zz6Var3.i1);
                                                    Integer valueOf9 = Integer.valueOf(zz6Var3.l0());
                                                    Boolean valueOf10 = Boolean.valueOf(z17);
                                                    Object[] objArr2 = new Object[7];
                                                    objArr2[0] = valueOf4;
                                                    objArr2[z14 ? 1 : 0] = valueOf5;
                                                    objArr2[2] = valueOf6;
                                                    objArr2[3] = valueOf7;
                                                    objArr2[4] = valueOf8;
                                                    objArr2[5] = valueOf9;
                                                    objArr2[6] = valueOf10;
                                                    notificationCenter2.k(i24, objArr2);
                                                } else if (z13) {
                                                    ex7 notificationCenter3 = zz6Var3.getNotificationCenter();
                                                    Integer valueOf11 = Integer.valueOf(i21);
                                                    Integer valueOf12 = Integer.valueOf(zz6Var3.f0());
                                                    Long valueOf13 = Long.valueOf(j20);
                                                    Integer valueOf14 = Integer.valueOf(zz6Var3.i1);
                                                    Integer valueOf15 = Integer.valueOf(zz6Var3.l0());
                                                    Object[] objArr3 = new Object[7];
                                                    objArr3[0] = valueOf11;
                                                    objArr3[z14 ? 1 : 0] = 0;
                                                    objArr3[2] = valueOf12;
                                                    objArr3[3] = valueOf13;
                                                    objArr3[4] = valueOf14;
                                                    objArr3[5] = valueOf15;
                                                    objArr3[6] = Boolean.FALSE;
                                                    notificationCenter3.k(i24, objArr3);
                                                }
                                                if (j21 == j20 && zArr2[0]) {
                                                    long j23 = j18;
                                                    if (j23 == 0 || zArr2[z14 ? 1 : 0]) {
                                                        return;
                                                    }
                                                    zz6Var3.b2(zz6Var3.h1, j20, j23, i21, 0, j19, true, k2dVar5, bxbVar4, z17, zz6Var3.U0);
                                                }
                                            }
                                        };
                                        if (z13) {
                                            zz6Var2.a1(arrayList4, j17, 0, zz6Var2.S0, runnable, i19, null);
                                        } else {
                                            runnable.run();
                                        }
                                    }
                                }
                            }
                        });
                    }
                }, 2);
            }
        } else {
            i5 = 1;
        }
        z3 = false;
        if (zArr[0]) {
            j6 = j3;
        }
        if (j6 == j) {
        }
        j7 = j;
        k2dVar2 = k2dVar;
        bxbVar2 = bxbVar;
        af9Var2 = af9Var;
        sparseArrayArr = sparseArrayArr2;
        final k5e k5eVar22 = new k5e();
        k5eVar22.peer = getMessagesController().n1(j6);
        this.W0 = i;
        this.T0 = j7;
        this.X0 = k2dVar2;
        this.Y0 = bxbVar2;
        this.S0 = j4;
        this.U0 = af9Var2;
        k5eVar22.limit = 21;
        k5eVar22.q = str2 == null ? str2 : "";
        k5eVar22.offset_id = i4;
        if (k2dVar2 == null) {
        }
        this.k1 = false;
        this.l1 = false;
        i6 = this.V0 + 1;
        this.V0 = i6;
        if (j7 != getUserConfig().e()) {
        }
        if (z4) {
        }
        str3 = str2;
        i7 = i6;
        if (this.S0 != 0) {
        }
        if (af9Var != null) {
        }
        k5eVar22.filter = new tic((byte) 2);
        this.h1 = str3;
        final int i142 = i7;
        final k2d k2dVar32 = k2dVar2;
        final boolean z62 = z4;
        final boolean z72 = z3;
        final long j112 = j6;
        this.P0 = getConnectionsManager().sendRequest(k5eVar22, new RequestDelegate() { // from class: ez6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final ArrayList arrayList3 = new ArrayList();
                final zz6 zz6Var = zz6.this;
                final k5e k5eVar3 = k5eVar22;
                boolean z8 = z62;
                if (tL_error == null) {
                    ifd ifdVar = (ifd) tLObject;
                    int min = Math.min(ifdVar.messages.size(), k5eVar3.limit - 1);
                    int i15 = 0;
                    while (i15 < min) {
                        boolean z9 = z8;
                        dc7 dc7Var4 = new dc7(zz6Var.currentAccount, ifdVar.messages.get(i15), null, null, null, null, null, true, true, 0L, false, false, z9, 0);
                        if (dc7Var4.L2()) {
                            dc7Var4.W2 = true;
                        }
                        dc7Var4.a6(str3, !z72);
                        arrayList3.add(dc7Var4);
                        i15++;
                        z8 = z9;
                    }
                }
                final boolean z10 = z8;
                final int i16 = i142;
                final boolean z11 = z2;
                final long j12 = j112;
                final long j13 = j;
                final int i17 = i;
                final long j14 = j3;
                final long j15 = j4;
                final k2d k2dVar4 = k2dVar32;
                final bxb bxbVar3 = bxbVar;
                nm.h3(new Runnable() { // from class: rz6
                    @Override // java.lang.Runnable
                    public final void run() {
                        final zz6 zz6Var2 = zz6.this;
                        if (i16 == zz6Var2.V0) {
                            zz6Var2.P0 = 0;
                            final boolean z12 = z11;
                            if (!z12) {
                                zz6Var2.j1 = false;
                            }
                            TLObject tLObject2 = tLObject;
                            if (tLObject2 != null) {
                                final ifd ifdVar2 = (ifd) tLObject2;
                                int i18 = 0;
                                while (i18 < ifdVar2.messages.size()) {
                                    TLRPC.Message message = ifdVar2.messages.get(i18);
                                    if ((message instanceof TLRPC.TL_messageEmpty) || (message.action instanceof qfc)) {
                                        ifdVar2.messages.remove(i18);
                                        i18--;
                                    }
                                    i18++;
                                }
                                zz6Var2.getMessagesStorage().s1(ifdVar2.users, ifdVar2.chats, true, true);
                                zz6Var2.getMessagesController().o4(ifdVar2.users, false);
                                zz6Var2.getMessagesController().h4(ifdVar2.chats, false);
                                final k5e k5eVar4 = k5eVar3;
                                final long j16 = j12;
                                final long j17 = j13;
                                final int i19 = i17;
                                final ArrayList arrayList4 = arrayList3;
                                final boolean z13 = z10;
                                final long j18 = j14;
                                final long j19 = j15;
                                final k2d k2dVar5 = k2dVar4;
                                final bxb bxbVar4 = bxbVar3;
                                Runnable runnable = new Runnable() { // from class: fy6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        long j20;
                                        boolean z14;
                                        zz6 zz6Var3 = zz6.this;
                                        boolean[] zArr2 = zz6Var3.b1;
                                        int[] iArr2 = zz6Var3.a1;
                                        ArrayList arrayList5 = zz6Var3.c1;
                                        SparseArray[] sparseArrayArr3 = zz6Var3.f1;
                                        ArrayList arrayList6 = zz6Var3.d1;
                                        k5e k5eVar5 = k5eVar4;
                                        int i20 = k5eVar5.offset_id;
                                        long j21 = j16;
                                        long j22 = j17;
                                        int i21 = i19;
                                        boolean z15 = true;
                                        if (i20 == 0 && j21 == j22) {
                                            zz6Var3.i1 = 0;
                                            arrayList6.clear();
                                            sparseArrayArr3[0].clear();
                                            sparseArrayArr3[1].clear();
                                            iArr2[0] = 0;
                                            j20 = j22;
                                            zz6Var3.getNotificationCenter().k(ex7.L0, Integer.valueOf(i21));
                                        } else {
                                            j20 = j22;
                                        }
                                        ifd ifdVar3 = ifdVar2;
                                        int min2 = Math.min(ifdVar3.messages.size(), k5eVar5.limit - 1);
                                        int i22 = 0;
                                        boolean z16 = false;
                                        while (true) {
                                            z14 = z15;
                                            if (i22 >= min2) {
                                                break;
                                            }
                                            dc7 dc7Var5 = (dc7) arrayList4.get(i22);
                                            arrayList6.add(dc7Var5);
                                            int i23 = min2;
                                            sparseArrayArr3[j21 == j20 ? (char) 0 : z14 ? 1 : 0].put(dc7Var5.j1(), dc7Var5);
                                            i22++;
                                            z15 = z14 ? 1 : 0;
                                            z16 = z15;
                                            min2 = i23;
                                            sparseArrayArr3 = sparseArrayArr3;
                                        }
                                        zz6Var3.o2();
                                        zArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = ifdVar3.messages.size() < k5eVar5.limit ? z14 ? 1 : 0 : false;
                                        iArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = ((ifdVar3 instanceof mfd) || (ifdVar3 instanceof jfd)) ? ifdVar3.count : ifdVar3.messages.size();
                                        boolean isEmpty = arrayList6.isEmpty();
                                        int i24 = ex7.J0;
                                        boolean z17 = z12;
                                        if (isEmpty) {
                                            ex7 notificationCenter = zz6Var3.getNotificationCenter();
                                            Integer valueOf = Integer.valueOf(i21);
                                            Integer valueOf2 = Integer.valueOf(zz6Var3.f0());
                                            Boolean valueOf3 = Boolean.valueOf(z17);
                                            Object[] objArr = new Object[7];
                                            objArr[0] = valueOf;
                                            objArr[z14 ? 1 : 0] = 0;
                                            objArr[2] = valueOf2;
                                            objArr[3] = 0L;
                                            objArr[4] = 0;
                                            objArr[5] = 0;
                                            objArr[6] = valueOf3;
                                            notificationCenter.k(i24, objArr);
                                        } else if (z16) {
                                            if (zz6Var3.i1 >= arrayList5.size()) {
                                                zz6Var3.i1 = arrayList5.size() - 1;
                                            }
                                            dc7 dc7Var6 = (dc7) arrayList5.get(zz6Var3.i1);
                                            ex7 notificationCenter2 = zz6Var3.getNotificationCenter();
                                            Integer valueOf4 = Integer.valueOf(i21);
                                            Integer valueOf5 = Integer.valueOf(dc7Var6.j1());
                                            Integer valueOf6 = Integer.valueOf(zz6Var3.f0());
                                            Long valueOf7 = Long.valueOf(dc7.E0(dc7Var6.k));
                                            Integer valueOf8 = Integer.valueOf(zz6Var3.i1);
                                            Integer valueOf9 = Integer.valueOf(zz6Var3.l0());
                                            Boolean valueOf10 = Boolean.valueOf(z17);
                                            Object[] objArr2 = new Object[7];
                                            objArr2[0] = valueOf4;
                                            objArr2[z14 ? 1 : 0] = valueOf5;
                                            objArr2[2] = valueOf6;
                                            objArr2[3] = valueOf7;
                                            objArr2[4] = valueOf8;
                                            objArr2[5] = valueOf9;
                                            objArr2[6] = valueOf10;
                                            notificationCenter2.k(i24, objArr2);
                                        } else if (z13) {
                                            ex7 notificationCenter3 = zz6Var3.getNotificationCenter();
                                            Integer valueOf11 = Integer.valueOf(i21);
                                            Integer valueOf12 = Integer.valueOf(zz6Var3.f0());
                                            Long valueOf13 = Long.valueOf(j20);
                                            Integer valueOf14 = Integer.valueOf(zz6Var3.i1);
                                            Integer valueOf15 = Integer.valueOf(zz6Var3.l0());
                                            Object[] objArr3 = new Object[7];
                                            objArr3[0] = valueOf11;
                                            objArr3[z14 ? 1 : 0] = 0;
                                            objArr3[2] = valueOf12;
                                            objArr3[3] = valueOf13;
                                            objArr3[4] = valueOf14;
                                            objArr3[5] = valueOf15;
                                            objArr3[6] = Boolean.FALSE;
                                            notificationCenter3.k(i24, objArr3);
                                        }
                                        if (j21 == j20 && zArr2[0]) {
                                            long j23 = j18;
                                            if (j23 == 0 || zArr2[z14 ? 1 : 0]) {
                                                return;
                                            }
                                            zz6Var3.b2(zz6Var3.h1, j20, j23, i21, 0, j19, true, k2dVar5, bxbVar4, z17, zz6Var3.U0);
                                        }
                                    }
                                };
                                if (z13) {
                                    zz6Var2.a1(arrayList4, j17, 0, zz6Var2.S0, runnable, i19, null);
                                } else {
                                    runnable.run();
                                }
                            }
                        }
                    }
                });
            }
        }, 2);
    }

    public final void c(TLRPC.Document document, int i, boolean z) {
        if (document == null) {
            return;
        }
        int i3 = 0;
        while (true) {
            int size = this.m0.size();
            ArrayList arrayList = this.m0;
            if (i3 >= size) {
                arrayList.add(0, document);
                break;
            }
            TLRPC.Document document2 = (TLRPC.Document) arrayList.get(i3);
            if (document2.id == document.id) {
                this.m0.remove(i3);
                this.m0.add(0, document2);
                break;
            }
            i3++;
        }
        if ((this.m0.size() > getMessagesController().r4.l1.f() && !t9f.h(this.currentAccount).p()) || this.m0.size() > getMessagesController().r4.m1.f()) {
            getMessagesStorage().a.b(new bx6(this, (TLRPC.Document) sh4.n(1, this.m0), (byte) 1));
            if (z) {
                nm.h3(new yv6(document, (byte) 5));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(document);
        B1(0, arrayList2, true, i, false);
    }

    public final void c1(boolean z) {
        if (this.N1) {
            return;
        }
        if (!this.O1 || z) {
            SharedPreferences l = oq1.l(new StringBuilder("saved_reactions_"), this.currentAccount, a.b, 0);
            this.K1.clear();
            this.K1.addAll(X0(l));
            this.N1 = true;
            this.O1 = true;
            s0e s0eVar = new s0e();
            s0eVar.hash = l.getLong("hash", 0L);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(s0eVar, new xw6(this, l, (byte) 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c2(boolean z, String str, ubf ubfVar) {
        o5e o5eVar;
        if (z) {
            m5e m5eVar = new m5e();
            m5eVar.q = str;
            o5eVar = m5eVar;
        } else {
            o5e o5eVar2 = new o5e();
            o5eVar2.q = str;
            o5eVar = o5eVar2;
        }
        getConnectionsManager().sendRequestTyped(o5eVar, new lc((byte) 0), new c15(ubfVar, (byte) 2));
    }

    public final void d(int i, Object obj, TLRPC.Document document, int i3, boolean z) {
        ArrayList[] arrayListArr;
        int i4;
        byte b = 0;
        if (i != 3) {
            if (dc7.H4(document) || dc7.W2(document, true)) {
                int i5 = 0;
                while (true) {
                    arrayListArr = this.j0;
                    if (i5 < arrayListArr[i].size()) {
                        TLRPC.Document document2 = (TLRPC.Document) arrayListArr[i].get(i5);
                        if (document2.id == document.id) {
                            arrayListArr[i].remove(i5);
                            if (!z) {
                                arrayListArr[i].add(0, document2);
                            }
                        } else {
                            i5++;
                        }
                    } else if (!z) {
                        arrayListArr[i].add(0, document);
                    }
                }
                byte b3 = 6;
                int i6 = ex7.Y4;
                if (i == 2) {
                    if (z) {
                        ex7.e().k(i6, 0, document, 4);
                    } else {
                        ex7.e().k(i6, 0, document, Integer.valueOf(arrayListArr[i].size() > getMessagesController().c3 ? 6 : 5));
                    }
                    a0e a0eVar = new a0e();
                    z5c z5cVar = new z5c(b);
                    a0eVar.id = z5cVar;
                    z5cVar.id = document.id;
                    z5cVar.access_hash = document.access_hash;
                    byte[] bArr = document.file_reference;
                    z5cVar.file_reference = bArr;
                    if (bArr == null) {
                        z5cVar.file_reference = new byte[0];
                    }
                    a0eVar.unfave = z;
                    getConnectionsManager().sendRequest(a0eVar, new oe5(this, obj, a0eVar, (byte) 14));
                    i4 = getMessagesController().c3;
                } else {
                    if (i == 0 && z) {
                        ex7.e().k(i6, 0, document, 3);
                        j5e j5eVar = new j5e();
                        z5c z5cVar2 = new z5c(b);
                        j5eVar.id = z5cVar2;
                        z5cVar2.id = document.id;
                        z5cVar2.access_hash = document.access_hash;
                        byte[] bArr2 = document.file_reference;
                        z5cVar2.file_reference = bArr2;
                        if (bArr2 == null) {
                            z5cVar2.file_reference = new byte[0];
                        }
                        j5eVar.unsave = true;
                        getConnectionsManager().sendRequest(j5eVar, new oe5(this, obj, j5eVar, (byte) 15));
                    }
                    i4 = getMessagesController().b3;
                }
                if (arrayListArr[i].size() > i4 || z) {
                    getMessagesStorage().a.b(new lg4(this, i, z ? document : (TLRPC.Document) sh4.n(1, arrayListArr[i]), b3));
                }
                if (!z) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(document);
                    B1(i, arrayList, false, i3, false);
                }
                if (i == 2 || (i == 0 && z)) {
                    getNotificationCenter().k(ex7.Z0, Boolean.FALSE, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d1(int i, boolean z, boolean z2) {
        e1(i, z, z2, false, null);
    }

    public final xz6 d2(boolean z, String str, String str2, ubf ubfVar, boolean z2) {
        xz6 xz6Var = new xz6(str, str2, z);
        yz6 yz6Var = (yz6) this.W1.get(xz6Var);
        if (yz6Var == null || (yz6Var.b != null && z2)) {
            HashMap hashMap = this.V1;
            if (!hashMap.containsKey(xz6Var)) {
                hashMap.put(xz6Var, 0);
                e0(this.currentAccount).X(new String[]{str}, str2, true, new yu((Object) this, (Object) xz6Var, (Object) yz6Var, (Object) ubfVar, (byte) 15), false);
                return xz6Var;
            }
        }
        if (yz6Var != null) {
            ubfVar.a(yz6Var.a);
            return xz6Var;
        }
        ubfVar.a(new ArrayList());
        return xz6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e1(int i, boolean z, boolean z2, boolean z3, ubf ubfVar) {
        long j;
        u1e u1eVar;
        boolean[] zArr = this.Z;
        if (zArr[i]) {
            if (z3) {
                this.Y[i] = new tt1(this, i, z2, ubfVar);
                return;
            } else {
                if (ubfVar != null) {
                    ubfVar.a(null);
                    return;
                }
                return;
            }
        }
        byte b = 6;
        ArrayList[] arrayListArr = this.w0;
        if (i == 3) {
            if (arrayListArr[0].isEmpty() || !getMessagesController().r3) {
                if (ubfVar != null) {
                    ubfVar.a(null);
                    return;
                }
                return;
            }
        } else if (i == 6) {
            if (arrayListArr[1].isEmpty() || !getMessagesController().r3) {
                if (ubfVar != null) {
                    ubfVar.a(null);
                    return;
                }
                return;
            }
        } else if (i != 4) {
            G0(i, z);
        }
        zArr[i] = true;
        if (z) {
            getMessagesStorage().a.b(new nb5((Object) this, i, (Object) ubfVar, (byte) 8));
            return;
        }
        if (i == 3 || i == 6) {
            char c = i != 6 ? (char) 0 : (char) 1;
            tcd tcdVar = new tcd();
            tcdVar.hash2 = this.t0[c];
            int size = arrayListArr[c].size();
            for (int i3 = 0; i3 < size; i3++) {
                tcdVar.sets.add(((juc) arrayListArr[c].get(i3)).set);
            }
            u1(i, tcdVar, new gp0(ubfVar, b));
            return;
        }
        if (i == 4) {
            e3e e3eVar = new e3e();
            e3eVar.stickerset = new pac();
            getConnectionsManager().sendRequest(e3eVar, new zi7((Object) this, i, (Object) ubfVar, (byte) 9));
            return;
        }
        long[] jArr = this.b0;
        if (i == 0) {
            d0e d0eVar = new d0e();
            j = z2 ? 0L : jArr[i];
            d0eVar.hash = j;
            u1eVar = d0eVar;
        } else if (i == 5) {
            d1e d1eVar = new d1e();
            j = z2 ? 0L : jArr[i];
            d1eVar.hash = j;
            u1eVar = d1eVar;
        } else {
            u1e u1eVar2 = new u1e();
            j = z2 ? 0L : jArr[i];
            u1eVar2.hash = j;
            u1eVar = u1eVar2;
        }
        getConnectionsManager().sendRequest(u1eVar, new yh((Object) this, i, (Object) ubfVar, j, (byte) 3));
    }

    public final void e2(String str) {
        mk7.w1(this.currentAccount).e4.edit().putString("reaction_on_double_tap", str).apply();
        this.s = str;
    }

    public final int f0() {
        int i = 1;
        if (this.i1 >= this.c1.size() - 1) {
            boolean[] zArr = this.b1;
            if (zArr[0] && zArr[1]) {
                i = 0;
            }
        }
        return this.i1 > 0 ? i | 2 : i;
    }

    public final void f1(String str, boolean z, boolean z2) {
        HashSet hashSet = this.W;
        if (hashSet.contains(str)) {
            return;
        }
        if (!z || this.U.get(str) == null) {
            hashSet.add(str);
            if (z2) {
                getMessagesStorage().a.b(new fx6(this, str, z, (byte) 1));
                return;
            }
            e3e e3eVar = new e3e();
            if (Objects.equals(getUserConfig().f0, str)) {
                e3eVar.stickerset = new xac();
            } else if (z) {
                qac qacVar = new qac();
                qacVar.emoticon = str;
                e3eVar.stickerset = qacVar;
            } else {
                yac yacVar = new yac();
                yacVar.short_name = str;
                e3eVar.stickerset = yacVar;
            }
            getConnectionsManager().sendRequest(e3eVar, new mk1((Object) this, (Object) str, z, (byte) 6));
        }
    }

    public final void f2(float f, float f3, long j, long j3) {
        uz6 V = V(j, j3);
        if (V != null) {
            if (Math.abs(V.d - f) >= 0.001f || Math.abs(V.e - f3) >= 0.001f) {
                V.d = f;
                V.e = f3;
                a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).edit().putString(Objects.hash(Long.valueOf(j), Long.valueOf(j3)) + "", V.toString()).apply();
            }
        }
    }

    public final void g0(final int i, final int i3, final long j, final long j3, boolean z) {
        if (z || gj3.B(j)) {
            getMessagesStorage().a.b(new Runnable() { // from class: iy6
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z2;
                    SQLiteCursor queryFinalized;
                    int i4;
                    int i5;
                    long j4;
                    zz6 zz6Var;
                    int i6 = i3;
                    long j5 = j3;
                    zz6 zz6Var2 = zz6.this;
                    long j6 = j;
                    byte b = i;
                    try {
                        if (j5 != 0) {
                            SQLiteDatabase sQLiteDatabase = zz6Var2.getMessagesStorage().b;
                            Locale locale = Locale.US;
                            queryFinalized = sQLiteDatabase.queryFinalized("SELECT count, old FROM media_counts_topics WHERE uid = " + j6 + " AND topic_id = " + j5 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                        } else {
                            SQLiteDatabase sQLiteDatabase2 = zz6Var2.getMessagesStorage().b;
                            Locale locale2 = Locale.US;
                            queryFinalized = sQLiteDatabase2.queryFinalized("SELECT count, old FROM media_counts_v2 WHERE uid = " + j6 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                        }
                        if (queryFinalized.next()) {
                            i4 = queryFinalized.intValue(0);
                            i5 = queryFinalized.intValue(1);
                        } else {
                            i4 = -1;
                            i5 = 0;
                        }
                        queryFinalized.dispose();
                        if (i4 == -1 && gj3.B(j6)) {
                            SQLiteCursor queryFinalized2 = zz6Var2.getMessagesStorage().b.queryFinalized("SELECT COUNT(mid) FROM media_v4 WHERE uid = " + j6 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                            if (queryFinalized2.next()) {
                                i4 = queryFinalized2.intValue(0);
                            }
                            int i7 = i4;
                            queryFinalized2.dispose();
                            if (i7 != -1) {
                                j4 = j5;
                                zz6Var2.M1(b, i7, j6, j4);
                                zz6Var = zz6Var2;
                            } else {
                                j4 = j5;
                                zz6Var = zz6Var2;
                            }
                            i4 = i7;
                        } else {
                            j4 = j5;
                            zz6Var = zz6Var2;
                        }
                        z2 = true;
                    } catch (Exception e) {
                        e = e;
                        z2 = true;
                    }
                    try {
                        nm.h3(new ux6(zz6Var, j6, true, i4, b, i5, j4, i6));
                    } catch (Exception e3) {
                        e = e3;
                        ug4.g(e, z2);
                    }
                }
            });
            return;
        }
        z2e z2eVar = new z2e();
        if (i == 0) {
            z2eVar.filters.add(new yic());
        } else if (i == 1) {
            z2eVar.filters.add(new uic());
        } else if (i == 2) {
            z2eVar.filters.add(new bjc());
        } else if (i == 3) {
            z2eVar.filters.add(new cjc());
        } else if (i == 4) {
            z2eVar.filters.add(new wic());
        } else if (i == 5) {
            z2eVar.filters.add(new vic());
        } else if (i == 8) {
            z2eVar.filters.add(new ajc());
        }
        if (j3 != 0) {
            if (j == getUserConfig().e()) {
                z2eVar.saved_peer_id = getMessagesController().n1(j3);
                z2eVar.flags |= 4;
            } else {
                z2eVar.top_msg_id = (int) j3;
                z2eVar.flags |= 1;
            }
        }
        z2eVar.peer = getMessagesController().n1(j);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(z2eVar, new RequestDelegate() { // from class: ax6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (vector.objects.isEmpty()) {
                        return;
                    }
                    nm.h3(new ux6(zz6.this, j, false, ((lgd) vector.objects.get(0)).count, i, 0, j3, i3));
                }
            }
        }), i3);
    }

    public final void g1(boolean z, boolean z2) {
        ArrayList[] arrayListArr = this.y0;
        if (arrayListArr[z ? 1 : 0].isEmpty()) {
            return;
        }
        arrayListArr[z ? 1 : 0].clear();
        ArrayList[] arrayListArr2 = this.w0;
        long r = r(arrayListArr2[z ? 1 : 0], z);
        long[] jArr = this.t0;
        jArr[z ? 1 : 0] = r;
        getNotificationCenter().k(z ? ex7.C0 : ex7.B0, new Object[0]);
        L1(z, arrayListArr2[z ? 1 : 0], arrayListArr[z ? 1 : 0], this.u0[z ? 1 : 0], jArr[z ? 1 : 0], this.v0);
        if (z2) {
            getConnectionsManager().sendRequest(new c4e(), new bg1((byte) 2));
        }
    }

    public final void g2(cg0 cg0Var, String str, String str2, String str3) {
        yac yacVar = new yac();
        yacVar.short_name = str;
        e0(this.currentAccount).n0(yacVar, 0, false, false, new wy6((Object) str2, (Object) cg0Var, (Object) str3, (byte) 1));
    }

    public final void h0(long j, int i, long j3) {
        getMessagesStorage().a.b(new n50((ph0) this, j3, j, i, (byte) 3));
    }

    public final void h1(long j) {
        if (this.y0[0].contains(Long.valueOf(j))) {
            ArrayList[] arrayListArr = this.z0;
            if (arrayListArr[0].contains(Long.valueOf(j))) {
                return;
            }
            arrayListArr[0].add(Long.valueOf(j));
            c4e c4eVar = new c4e();
            c4eVar.id.add(Long.valueOf(j));
            getConnectionsManager().sendRequest(c4eVar, new bg1((byte) 2));
            nm.i3(new xx6(this, j, (byte) 1), 1000L);
        }
    }

    public final void i1(long j, boolean z) {
        this.P.remove(Long.valueOf(j));
        ArrayList arrayList = this.O;
        if (z && !arrayList.contains(Long.valueOf(j))) {
            arrayList.add(Long.valueOf(j));
        }
        if (z) {
            return;
        }
        arrayList.remove(Long.valueOf(j));
    }

    public final void i2(long j, long j3, boolean z) {
        uz6 V = V(j, j3);
        if (V == null || V.c == z) {
            return;
        }
        V.c = z;
        a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).edit().putString(Objects.hash(Long.valueOf(j), Long.valueOf(j3)) + "", V.toString()).apply();
    }

    public final Integer j0(boolean z) {
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        ArrayList<vmc> arrayList;
        double d;
        int i;
        double d3;
        zy8 zy8Var;
        yy8 yy8Var;
        yy8 yy8Var2;
        double d4;
        int i3;
        zy8 zy8Var2;
        yy8 yy8Var3;
        if ((z && (!ck0.h().j() || ck0.h().e == null)) || (tL_help_premiumPromo = this.H) == null) {
            return null;
        }
        ArrayList<vmc> arrayList2 = tL_help_premiumPromo.period_options;
        int size = arrayList2.size();
        int i4 = 0;
        double d5 = 0.0d;
        boolean z2 = false;
        int i5 = 0;
        while (i5 < size) {
            vmc vmcVar = arrayList2.get(i5);
            i5++;
            vmc vmcVar2 = vmcVar;
            if (!z) {
                yy8Var2 = null;
                if (vmcVar2.months == 1) {
                    if (z21.b()) {
                    }
                    d4 = vmcVar2.amount;
                    i3 = vmcVar2.months;
                    d5 = d4 / i3;
                    z2 = true;
                }
            } else if (vmcVar2.current) {
                yy8Var2 = null;
                if (Objects.equals(vmcVar2.transaction.replaceAll("^(.*?)(?:\\.\\.\\d*|)$", "$1"), ck0.h().e)) {
                    if (!z21.b() || (zy8Var2 = ck0.l) == null) {
                        d4 = vmcVar2.amount;
                        i3 = vmcVar2.months;
                    } else {
                        ArrayList arrayList3 = zy8Var2.h;
                        int size2 = arrayList3.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size2) {
                                yy8Var3 = yy8Var2;
                                break;
                            }
                            Object obj = arrayList3.get(i6);
                            i6++;
                            yy8Var3 = (yy8) obj;
                            String str = ((xy8) yy8Var3.b.a.get(0)).d;
                            int i7 = vmcVar2.months;
                            if (i7 != 12) {
                                Locale locale = Locale.ROOT;
                                if (str.equals("P" + i7 + "M")) {
                                    break;
                                }
                            } else if (str.equals("P1Y")) {
                                break;
                            }
                        }
                        if (yy8Var3 == null) {
                            d4 = vmcVar2.amount;
                            i3 = vmcVar2.months;
                        } else {
                            d4 = ((xy8) yy8Var3.b.a.get(0)).b;
                            i3 = vmcVar2.months;
                        }
                    }
                    d5 = d4 / i3;
                    z2 = true;
                }
            }
        }
        ArrayList<vmc> arrayList4 = this.H.period_options;
        int size3 = arrayList4.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size3) {
            vmc vmcVar3 = arrayList4.get(i9);
            i9++;
            vmc vmcVar4 = vmcVar3;
            if (z2 && vmcVar4.months == 12) {
                if (z21.b() || (zy8Var = ck0.l) == null) {
                    arrayList = arrayList4;
                    d = vmcVar4.amount;
                    i = vmcVar4.months;
                } else {
                    ArrayList arrayList5 = zy8Var.h;
                    int size4 = arrayList5.size();
                    int i10 = i4;
                    while (true) {
                        if (i10 >= size4) {
                            arrayList = arrayList4;
                            yy8Var = null;
                            break;
                        }
                        Object obj2 = arrayList5.get(i10);
                        i10++;
                        yy8Var = (yy8) obj2;
                        String str2 = ((xy8) yy8Var.b.a.get(i4)).d;
                        int i11 = vmcVar4.months;
                        arrayList = arrayList4;
                        if (i11 != 12) {
                            Locale locale2 = Locale.ROOT;
                            if (str2.equals("P" + i11 + "M")) {
                                break;
                            }
                            arrayList4 = arrayList;
                            i4 = 0;
                        } else {
                            if (str2.equals("P1Y")) {
                                break;
                            }
                            arrayList4 = arrayList;
                            i4 = 0;
                        }
                    }
                    if (yy8Var == null) {
                        d3 = vmcVar4.amount / vmcVar4.months;
                        i4 = 0;
                        i8 = (int) ((1.0d - (d3 / d5)) * 100.0d);
                    } else {
                        i4 = 0;
                        d = ((xy8) yy8Var.b.a.get(0)).b;
                        i = vmcVar4.months;
                    }
                }
                d3 = d / i;
                i8 = (int) ((1.0d - (d3 / d5)) * 100.0d);
            } else {
                arrayList = arrayList4;
            }
            arrayList4 = arrayList;
        }
        if (!z2 || i8 <= 0) {
            return null;
        }
        return Integer.valueOf(i8);
    }

    public final void j1(long j, boolean z) {
        this.O.remove(Long.valueOf(j));
        ArrayList arrayList = this.P;
        if (z && !arrayList.contains(Long.valueOf(j))) {
            arrayList.add(Long.valueOf(j));
        }
        if (z) {
            return;
        }
        arrayList.remove(Long.valueOf(j));
    }

    public final void j2(Context context, TLObject tLObject, int i, e eVar, boolean z, boolean z2) {
        k2(context, tLObject, null, i, eVar, null, z, z2, null, true);
    }

    public final ArrayList k0(int i, boolean z) {
        ArrayList[] arrayListArr = this.j0;
        ArrayList arrayList = arrayListArr[i];
        if (i == 7) {
            return new ArrayList(arrayListArr[i]);
        }
        ArrayList arrayList2 = new ArrayList(arrayList.subList(0, Math.min(arrayList.size(), 20)));
        if (z && !arrayList2.isEmpty()) {
            arrayList2.add(0, new TLRPC.TL_documentEmpty());
        }
        return arrayList2;
    }

    public final void k1(long j, boolean z, boolean z2) {
        int i = z ? 5 : z2 ? 1 : 0;
        ArrayList u0 = u0(i);
        if (u0 != null) {
            for (int i3 = 0; i3 < u0.size(); i3++) {
                if (((TLRPC.TL_messages_stickerSet) u0.get(i3)).set.id == j) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i3);
                    u0.remove(i3);
                    u0.add(0, tL_messages_stickerSet);
                    getNotificationCenter().k(ex7.z0, Integer.valueOf(i), Boolean.FALSE);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k2(final Context context, final TLObject tLObject, final TLRPC.Document document, final int i, final e eVar, final FrameLayout frameLayout, final boolean z, boolean z2, final Runnable runnable, boolean z3) {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
        int i3;
        int i4;
        ArrayList[] arrayListArr;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3;
        int i5;
        boolean z4 = tLObject instanceof TLRPC.TL_messages_stickerSet;
        sp6 sp6Var = this.M;
        if (z4) {
            tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject;
            stickerSet = tL_messages_stickerSet2.set;
        } else {
            if (!(tLObject instanceof juc)) {
                ay1.b(tLObject.getClass(), "Invalid type of the given stickerSetObject: ");
                return;
            }
            stickerSet = ((juc) tLObject).set;
            if (i == 2) {
                stickerSet2 = stickerSet;
                tL_messages_stickerSet = null;
                i3 = !stickerSet2.masks ? 1 : stickerSet2.emojis ? 5 : 0;
                stickerSet2.archived = i != 1;
                i4 = 0;
                while (true) {
                    arrayListArr = this.K;
                    if (i4 < arrayListArr[i3].size()) {
                        tL_messages_stickerSet3 = tL_messages_stickerSet;
                        i5 = 0;
                        break;
                    }
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayListArr[i3].get(i4);
                    tL_messages_stickerSet3 = tL_messages_stickerSet;
                    if (tL_messages_stickerSet4.set.id == stickerSet2.id) {
                        arrayListArr[i3].remove(i4);
                        if (i == 2) {
                            tL_messages_stickerSet4.set.title = stickerSet2.title;
                            arrayListArr[i3].add(0, tL_messages_stickerSet4);
                        } else if (z3) {
                            sp6Var.l(tL_messages_stickerSet4.set.id);
                            this.N.l(tL_messages_stickerSet4.set.id);
                            this.R.remove(tL_messages_stickerSet4.set.short_name);
                        }
                        i5 = i4;
                    } else {
                        i4++;
                        tL_messages_stickerSet = tL_messages_stickerSet3;
                    }
                }
                long t = t(arrayListArr[i3]);
                this.b0[i3] = t;
                int i6 = i3;
                O1(i6, this.c0[i3], t, arrayListArr[i3]);
                final int i7 = i6;
                sp6 sp6Var2 = this.X;
                if (i != 2) {
                    Runnable runnable2 = (Runnable) sp6Var2.f(stickerSet2.id);
                    if (runnable2 != null) {
                        runnable2.run();
                    } else {
                        l2(context, i, eVar, frameLayout, z, tLObject, stickerSet2, document, i7, z2);
                    }
                } else if (!z2 || eVar == null) {
                    l2(context, i, eVar, frameLayout, z, tLObject, stickerSet2, document, i7, false);
                } else {
                    gdb gdbVar = new gdb(context, tLObject, 1, i, document, eVar.getResourceProvider());
                    final boolean[] zArr = new boolean[1];
                    j1(stickerSet2.id, true);
                    m41 m41Var = new m41(null, context, false);
                    final int i8 = i5;
                    final TLRPC.StickerSet stickerSet3 = stickerSet2;
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet5 = tL_messages_stickerSet3;
                    m41Var.b = new Runnable() { // from class: kx6
                        @Override // java.lang.Runnable
                        public final void run() {
                            zz6 zz6Var = zz6.this;
                            long[] jArr = zz6Var.b0;
                            ArrayList[] arrayListArr2 = zz6Var.K;
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            zArr2[0] = true;
                            TLRPC.StickerSet stickerSet4 = stickerSet3;
                            zz6Var.j1(stickerSet4.id, false);
                            stickerSet4.archived = false;
                            byte b = i7;
                            ArrayList arrayList = arrayListArr2[b];
                            int i9 = i8;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                            arrayList.add(i9, tL_messages_stickerSet6);
                            zz6Var.M.k(stickerSet4.id, tL_messages_stickerSet6);
                            zz6Var.N.k(stickerSet4.id, tL_messages_stickerSet6);
                            String str = stickerSet4.short_name;
                            if (str != null) {
                                zz6Var.R.put(str.toLowerCase(), tL_messages_stickerSet6);
                            }
                            zz6Var.X.l(stickerSet4.id);
                            long t2 = zz6.t(arrayListArr2[b]);
                            jArr[b] = t2;
                            zz6Var.O1(b, zz6Var.c0[b], t2, arrayListArr2[b]);
                            Runnable runnable3 = runnable;
                            if (runnable3 != null) {
                                runnable3.run();
                            }
                            zz6Var.getNotificationCenter().k(ex7.z0, Integer.valueOf(b), Boolean.TRUE);
                        }
                    };
                    Runnable runnable3 = new Runnable() { // from class: lx6
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            zArr2[0] = true;
                            zz6.this.l2(context, i, eVar, frameLayout, z, tLObject, stickerSet3, document, i7, false);
                        }
                    };
                    i7 = i7;
                    m41Var.c = runnable3;
                    gdbVar.setButton(m41Var);
                    sp6Var2.k(stickerSet3.id, new yv6(m41Var, (byte) 3));
                    if (frameLayout != null) {
                        o41.f(frameLayout, gdbVar, 2750).j();
                    } else {
                        o41.g(eVar, gdbVar, 2750).j();
                    }
                }
                getNotificationCenter().k(ex7.z0, Integer.valueOf(i7), Boolean.TRUE);
            }
            tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) sp6Var.f(stickerSet.id);
            if (tL_messages_stickerSet2 == null) {
                return;
            }
        }
        tL_messages_stickerSet = tL_messages_stickerSet2;
        stickerSet2 = stickerSet;
        if (!stickerSet2.masks) {
        }
        stickerSet2.archived = i != 1;
        i4 = 0;
        while (true) {
            arrayListArr = this.K;
            if (i4 < arrayListArr[i3].size()) {
            }
            i4++;
            tL_messages_stickerSet = tL_messages_stickerSet3;
        }
        long t2 = t(arrayListArr[i3]);
        this.b0[i3] = t2;
        int i62 = i3;
        O1(i62, this.c0[i3], t2, arrayListArr[i3]);
        final int i72 = i62;
        sp6 sp6Var22 = this.X;
        if (i != 2) {
        }
        getNotificationCenter().k(ex7.z0, Integer.valueOf(i72), Boolean.TRUE);
    }

    public final SharedPreferences l() {
        if (this.v1 == null) {
            SharedPreferences l = oq1.l(new StringBuilder("ai_chat_styles"), this.currentAccount, a.b, 0);
            this.v1 = l;
            for (Map.Entry<String, ?> entry : l.getAll().entrySet()) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.w((String) entry.getValue()));
                    h4c a = h4c.a(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                    if (a != null) {
                        this.u1.k(Utilities.B(entry.getKey()).longValue(), a);
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        }
        return this.v1;
    }

    public final int l0() {
        ArrayList arrayList = this.d1;
        boolean isEmpty = arrayList.isEmpty();
        int[] iArr = this.a1;
        return isEmpty ? Math.max(Math.max(iArr[0] + iArr[1], this.Z0), arrayList.size()) : Math.max(iArr[0] + iArr[1], arrayList.size());
    }

    public final void l1(String str, TLRPC.Document document, boolean z) {
        this.d0.remove(str);
        ow9 ow9Var = this.D0;
        ArrayList arrayList = ow9Var.e;
        boolean z2 = true;
        if (z) {
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    z2 = false;
                    break;
                } else {
                    if (((nw9) arrayList.get(i)).d && str.equals(((nw9) arrayList.get(i)).b)) {
                        arrayList.remove(i);
                        break;
                    }
                    i++;
                }
            }
        } else {
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    z2 = false;
                    break;
                } else {
                    if (((nw9) arrayList.get(i3)).d && str.equals(((nw9) arrayList.get(i3)).b)) {
                        ((nw9) arrayList.get(i3)).d = false;
                        ((nw9) arrayList.get(i3)).a = document;
                        break;
                    }
                    i3++;
                }
            }
            if (z2) {
                ow9Var.h();
            }
        }
        if (z2) {
            ex7.f(ow9Var.c).k(ex7.n5, new Object[0]);
        }
    }

    public final void l2(final Context context, int i, final e eVar, final FrameLayout frameLayout, final boolean z, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final int i3, final boolean z2) {
        wac wacVar = new wac();
        wacVar.access_hash = stickerSet.access_hash;
        long j = stickerSet.id;
        wacVar.id = j;
        if (i == 0) {
            j1(j, true);
            a7e a7eVar = new a7e();
            a7eVar.stickerset = wacVar;
            getConnectionsManager().sendRequest(a7eVar, new RequestDelegate() { // from class: ey6
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                    nm.h3(new lg4(zz6.this, stickerSet, i3, (byte) 8));
                }
            });
            return;
        }
        u3e u3eVar = new u3e();
        u3eVar.stickerset = wacVar;
        u3eVar.archived = i == 1;
        i1(stickerSet.id, true);
        getConnectionsManager().sendRequest(u3eVar, new RequestDelegate() { // from class: dy6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                final zz6 zz6Var = zz6.this;
                final TLRPC.StickerSet stickerSet2 = stickerSet;
                final e eVar2 = eVar;
                final boolean z3 = z;
                final byte b = i3;
                final boolean z4 = z2;
                final FrameLayout frameLayout2 = frameLayout;
                final Context context2 = context;
                final TLObject tLObject3 = tLObject;
                final TLRPC.Document document2 = document;
                nm.h3(new Runnable() { // from class: ly6
                    @Override // java.lang.Runnable
                    public final void run() {
                        zz6 zz6Var2 = zz6.this;
                        sp6 sp6Var = zz6Var2.X;
                        TLRPC.StickerSet stickerSet3 = stickerSet2;
                        sp6Var.l(stickerSet3.id);
                        TLObject tLObject4 = tLObject2;
                        boolean z5 = tLObject4 instanceof vgd;
                        e eVar3 = eVar2;
                        byte b3 = b;
                        if (z5) {
                            zz6Var2.E1(eVar3, z3, b3, (vgd) tLObject4);
                        }
                        zz6Var2.e1(b3, false, false, true, new vy6(zz6Var2, stickerSet3, (byte) 0));
                        if (tL_error == null && z4) {
                            FrameLayout frameLayout3 = frameLayout2;
                            Context context3 = context2;
                            TLObject tLObject5 = tLObject3;
                            TLRPC.Document document3 = document2;
                            if (frameLayout3 != null) {
                                o41.f(frameLayout3, new gdb(context3, tLObject5, 1, 2, document3, eVar3.getResourceProvider()), 1500).j();
                            } else if (eVar3 != null) {
                                o41.g(eVar3, new gdb(context3, tLObject5, 1, 2, document3, eVar3.getResourceProvider()), 1500).j();
                            }
                        }
                    }
                });
            }
        });
    }

    public final boolean m(long j) {
        for (int i = 0; i < this.b.bots.size(); i++) {
            if (this.b.bots.get(i).bot_id == j) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d1 A[Catch: Exception -> 0x00f9, TryCatch #0 {Exception -> 0x00f9, blocks: (B:3:0x0006, B:5:0x000c, B:7:0x0013, B:8:0x0031, B:10:0x0035, B:11:0x0044, B:13:0x004d, B:17:0x005f, B:19:0x0066, B:21:0x007b, B:26:0x00b8, B:28:0x00d1, B:29:0x00da, B:31:0x00d6, B:34:0x00bd, B:35:0x00c6, B:37:0x00ca, B:40:0x008a, B:42:0x0090, B:43:0x00a0, B:45:0x00a6), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d6 A[Catch: Exception -> 0x00f9, TryCatch #0 {Exception -> 0x00f9, blocks: (B:3:0x0006, B:5:0x000c, B:7:0x0013, B:8:0x0031, B:10:0x0035, B:11:0x0044, B:13:0x004d, B:17:0x005f, B:19:0x0066, B:21:0x007b, B:26:0x00b8, B:28:0x00d1, B:29:0x00da, B:31:0x00d6, B:34:0x00bd, B:35:0x00c6, B:37:0x00ca, B:40:0x008a, B:42:0x0090, B:43:0x00a0, B:45:0x00a6), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2(int i, long j) {
        bxb O0;
        k2d b22;
        String m;
        try {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 26) {
                ArrayList arrayList = new ArrayList();
                if (i == 0) {
                    arrayList.add("sdid_" + j);
                    arrayList.add("ndid_" + j);
                }
                if (i == i2) {
                    arrayList.add("bdid_" + j);
                }
                tta.p(a.b, arrayList);
                if (i3 >= 30) {
                    xha.e(a.b.getSystemService(xha.l())).removeLongLivedShortcuts(arrayList);
                    return;
                }
                return;
            }
            k2d k2dVar = null;
            if (gj3.B(j)) {
                TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (4294967295L & j)));
                if (c1 == null) {
                    return;
                } else {
                    b22 = getMessagesController().b2(Long.valueOf(c1.user_id));
                }
            } else {
                if (!gj3.D(j)) {
                    if (gj3.y(j)) {
                        O0 = getMessagesController().O0(Long.valueOf(-j));
                        if (k2dVar == null) {
                            m = i == 0 ? jx2.m(0, k2dVar.first_name, k2dVar.last_name) : i == i2 ? k2dVar.first_name : "";
                        } else if (O0 == null) {
                            return;
                        } else {
                            m = O0.title;
                        }
                        Intent L = i != 0 ? L(j) : K(j);
                        Intent intent = new Intent();
                        intent.putExtra("android.intent.extra.shortcut.INTENT", L);
                        intent.putExtra("android.intent.extra.shortcut.NAME", m);
                        intent.putExtra("duplicate", false);
                        intent.setAction("com.android.launcher.action.UNINSTALL_SHORTCUT");
                        a.b.sendBroadcast(intent);
                    }
                    return;
                }
                b22 = getMessagesController().b2(Long.valueOf(j));
            }
            k2dVar = b22;
            O0 = null;
            if (k2dVar == null) {
            }
            if (i != 0) {
            }
            Intent intent2 = new Intent();
            intent2.putExtra("android.intent.extra.shortcut.INTENT", L);
            intent2.putExtra("android.intent.extra.shortcut.NAME", m);
            intent2.putExtra("duplicate", false);
            intent2.setAction("com.android.launcher.action.UNINSTALL_SHORTCUT");
            a.b.sendBroadcast(intent2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final ArrayList n(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z, boolean z2) {
        if (arrayList.isEmpty()) {
            return null;
        }
        sp6 sp6Var = new sp6();
        for (int i = 0; i < arrayList2.size(); i++) {
            k2d k2dVar = (k2d) arrayList2.get(i);
            sp6Var.k(k2dVar.id, k2dVar);
        }
        sp6 sp6Var2 = new sp6();
        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
            bxb bxbVar = (bxb) arrayList3.get(i3);
            sp6Var2.k(bxbVar.id, bxbVar);
        }
        ArrayList arrayList4 = new ArrayList();
        if (!z2) {
            nm.h3(new ay6((Object) this, (Serializable) arrayList2, z, (Object) arrayList3, (Object) arrayList, (Serializable) arrayList4, (Object) sp6Var, (Object) sp6Var2, (byte) 0));
            return null;
        }
        nm.h3(new di((Object) this, (Object) arrayList2, z, (Object) arrayList3, (byte) 24));
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i5);
            if ((dc7.s1(message) instanceof TLRPC.TL_messageMediaDocument) || (dc7.s1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                i4++;
            }
            sp6 sp6Var3 = sp6Var2;
            int i6 = i4;
            arrayList4.add(new dc7(this.currentAccount, message, sp6Var, sp6Var3, false, i6 < 30));
            i5++;
            sp6Var2 = sp6Var3;
            i4 = i6;
        }
        return arrayList4;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TLRPC.TL_messages_stickerSet n0(final oac oacVar, final Integer num, final boolean z, boolean z2, final ubf ubfVar) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        String str;
        if (oacVar != null) {
            boolean z3 = oacVar instanceof wac;
            if (z3) {
                long j = oacVar.id;
                sp6 sp6Var = this.M;
                if (sp6Var.d(j)) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) sp6Var.f(oacVar.id);
                    if (tL_messages_stickerSet != null) {
                        if (!z2 && ubfVar != null) {
                            ubfVar.a(tL_messages_stickerSet);
                        }
                        return tL_messages_stickerSet;
                    }
                    final String z0 = z0(oacVar);
                    HashSet hashSet = this.M0;
                    if (ubfVar != null || !hashSet.contains(z0)) {
                        hashSet.add(z0);
                        if (z3) {
                            final byte b = 0;
                            getMessagesStorage().a.b(new Runnable(this) { // from class: dz6
                                public final /* synthetic */ zz6 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:40:0x007d, code lost:
                                
                                    if (r5 != null) goto L29;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:95:0x0110, code lost:
                                
                                    if (r5 != null) goto L75;
                                 */
                                @Override // java.lang.Runnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void run() {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                                    SQLiteCursor sQLiteCursor;
                                    SQLiteCursor sQLiteCursor2;
                                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet3;
                                    int intValue;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4;
                                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet5;
                                    int intValue2;
                                    byte b3 = b;
                                    NativeByteBuffer nativeByteBuffer = null;
                                    Integer num2 = num;
                                    switch (b3) {
                                        case 0:
                                            final zz6 zz6Var = this.b;
                                            final oac oacVar2 = oacVar;
                                            try {
                                                sQLiteCursor = zz6Var.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE id = ? LIMIT 1", Long.valueOf(oacVar2.id));
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    tL_messages_stickerSet2 = null;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                tL_messages_stickerSet2 = null;
                                                sQLiteCursor = null;
                                            }
                                            if (!sQLiteCursor.next() || sQLiteCursor.isNull(0)) {
                                                tL_messages_stickerSet2 = null;
                                            } else {
                                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                                if (byteBufferValue != null) {
                                                    try {
                                                        tL_messages_stickerSet2 = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        tL_messages_stickerSet2 = null;
                                                    }
                                                    try {
                                                        intValue = sQLiteCursor.intValue(1);
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        nativeByteBuffer = byteBufferValue;
                                                        try {
                                                            ug4.g(th, true);
                                                            if (nativeByteBuffer != null) {
                                                                nativeByteBuffer.reuse();
                                                                break;
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    if (num2 != null && num2.intValue() != 0) {
                                                        if (num2.intValue() != intValue) {
                                                            byteBufferValue.reuse();
                                                            sQLiteCursor.dispose();
                                                            tL_messages_stickerSet3 = null;
                                                            final byte b4 = 0;
                                                            final String str2 = z0;
                                                            final ubf ubfVar2 = ubfVar;
                                                            final boolean z4 = z;
                                                            nm.h3(new Runnable() { // from class: iz6
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b5 = b4;
                                                                    oac oacVar3 = oacVar2;
                                                                    boolean z5 = z4;
                                                                    final ubf ubfVar3 = ubfVar2;
                                                                    final String str3 = str2;
                                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet3;
                                                                    final zz6 zz6Var2 = zz6Var;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b5) {
                                                                        case 0:
                                                                            HashSet hashSet2 = zz6Var2.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z5) {
                                                                                    zz6Var2.Q(oacVar3, new nbf() { // from class: yw6
                                                                                        @Override // nbf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet;
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            byte b8 = b6;
                                                                                            ubf ubfVar4 = ubfVar3;
                                                                                            String str4 = str3;
                                                                                            zz6 zz6Var3 = zz6Var2;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    zz6Var3.M0.remove(str4);
                                                                                                    if (ubfVar4 != null) {
                                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet = tL_messages_stickerSet7.set) != null) {
                                                                                                        zz6Var3.M.k(stickerSet.id, tL_messages_stickerSet7);
                                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    zz6Var3.M0.remove(str4);
                                                                                                    if (ubfVar4 != null) {
                                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        zz6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet2.remove(str3);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet2.remove(str3);
                                                                                if (ubfVar3 != null) {
                                                                                    ubfVar3.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                                if (stickerSet != null) {
                                                                                    zz6Var2.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                                    zz6Var2.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                zz6Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = zz6Var2.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z5) {
                                                                                    zz6Var2.Q(oacVar3, new nbf() { // from class: yw6
                                                                                        @Override // nbf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b7;
                                                                                            ubf ubfVar4 = ubfVar3;
                                                                                            String str4 = str3;
                                                                                            zz6 zz6Var3 = zz6Var2;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    zz6Var3.M0.remove(str4);
                                                                                                    if (ubfVar4 != null) {
                                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        zz6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    zz6Var3.M0.remove(str4);
                                                                                                    if (ubfVar4 != null) {
                                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        zz6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet3.remove(str3);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet3.remove(str3);
                                                                                if (ubfVar3 != null) {
                                                                                    ubfVar3.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                                if (stickerSet2 != null) {
                                                                                    zz6Var2.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                                    zz6Var2.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                zz6Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    tL_messages_stickerSet2 = null;
                                                }
                                                nativeByteBuffer = byteBufferValue;
                                            }
                                            if (nativeByteBuffer != null) {
                                                nativeByteBuffer.reuse();
                                            }
                                            sQLiteCursor.dispose();
                                            tL_messages_stickerSet3 = tL_messages_stickerSet2;
                                            final byte b42 = 0;
                                            final String str22 = z0;
                                            final ubf ubfVar22 = ubfVar;
                                            final boolean z42 = z;
                                            nm.h3(new Runnable() { // from class: iz6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b5 = b42;
                                                    oac oacVar3 = oacVar2;
                                                    boolean z5 = z42;
                                                    final ubf ubfVar3 = ubfVar22;
                                                    final String str3 = str22;
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet3;
                                                    final zz6 zz6Var2 = zz6Var;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b5) {
                                                        case 0:
                                                            HashSet hashSet2 = zz6Var2.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z5) {
                                                                    zz6Var2.Q(oacVar3, new nbf() { // from class: yw6
                                                                        @Override // nbf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b6;
                                                                            ubf ubfVar4 = ubfVar3;
                                                                            String str4 = str3;
                                                                            zz6 zz6Var3 = zz6Var2;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    zz6Var3.M0.remove(str4);
                                                                                    if (ubfVar4 != null) {
                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        zz6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    zz6Var3.M0.remove(str4);
                                                                                    if (ubfVar4 != null) {
                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        zz6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet2.remove(str3);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet2.remove(str3);
                                                                if (ubfVar3 != null) {
                                                                    ubfVar3.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                if (stickerSet != null) {
                                                                    zz6Var2.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                    zz6Var2.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                zz6Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = zz6Var2.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z5) {
                                                                    zz6Var2.Q(oacVar3, new nbf() { // from class: yw6
                                                                        @Override // nbf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b7;
                                                                            ubf ubfVar4 = ubfVar3;
                                                                            String str4 = str3;
                                                                            zz6 zz6Var3 = zz6Var2;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    zz6Var3.M0.remove(str4);
                                                                                    if (ubfVar4 != null) {
                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        zz6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    zz6Var3.M0.remove(str4);
                                                                                    if (ubfVar4 != null) {
                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        zz6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet3.remove(str3);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet3.remove(str3);
                                                                if (ubfVar3 != null) {
                                                                    ubfVar3.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                if (stickerSet2 != null) {
                                                                    zz6Var2.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                    zz6Var2.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                zz6Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                    }
                                                }
                                            });
                                            return;
                                        default:
                                            final zz6 zz6Var2 = this.b;
                                            final oac oacVar3 = oacVar;
                                            try {
                                                sQLiteCursor2 = zz6Var2.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE short_name = ? LIMIT 1", oacVar3.short_name.toLowerCase());
                                                try {
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    tL_messages_stickerSet4 = null;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                tL_messages_stickerSet4 = null;
                                                sQLiteCursor2 = null;
                                            }
                                            if (!sQLiteCursor2.next() || sQLiteCursor2.isNull(0)) {
                                                tL_messages_stickerSet4 = null;
                                            } else {
                                                NativeByteBuffer byteBufferValue2 = sQLiteCursor2.byteBufferValue(0);
                                                if (byteBufferValue2 != null) {
                                                    try {
                                                        tL_messages_stickerSet4 = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                                        try {
                                                            intValue2 = sQLiteCursor2.intValue(1);
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            nativeByteBuffer = byteBufferValue2;
                                                            try {
                                                                ug4.g(th, true);
                                                                if (nativeByteBuffer != null) {
                                                                    nativeByteBuffer.reuse();
                                                                    break;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        tL_messages_stickerSet4 = null;
                                                    }
                                                    if (num2 != null && num2.intValue() != 0) {
                                                        if (num2.intValue() != intValue2) {
                                                            byteBufferValue2.reuse();
                                                            sQLiteCursor2.dispose();
                                                            tL_messages_stickerSet5 = null;
                                                            final byte b5 = 1;
                                                            final String str3 = z0;
                                                            final ubf ubfVar3 = ubfVar;
                                                            final boolean z5 = z;
                                                            nm.h3(new Runnable() { // from class: iz6
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b52 = b5;
                                                                    oac oacVar32 = oacVar3;
                                                                    boolean z52 = z5;
                                                                    final ubf ubfVar32 = ubfVar3;
                                                                    final String str32 = str3;
                                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                                                                    final zz6 zz6Var22 = zz6Var2;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b52) {
                                                                        case 0:
                                                                            HashSet hashSet2 = zz6Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z52) {
                                                                                    zz6Var22.Q(oacVar32, new nbf() { // from class: yw6
                                                                                        @Override // nbf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b6;
                                                                                            ubf ubfVar4 = ubfVar32;
                                                                                            String str4 = str32;
                                                                                            zz6 zz6Var3 = zz6Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    zz6Var3.M0.remove(str4);
                                                                                                    if (ubfVar4 != null) {
                                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        zz6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    zz6Var3.M0.remove(str4);
                                                                                                    if (ubfVar4 != null) {
                                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        zz6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet2.remove(str32);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet2.remove(str32);
                                                                                if (ubfVar32 != null) {
                                                                                    ubfVar32.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                                if (stickerSet != null) {
                                                                                    zz6Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                                    zz6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                zz6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = zz6Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z52) {
                                                                                    zz6Var22.Q(oacVar32, new nbf() { // from class: yw6
                                                                                        @Override // nbf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b7;
                                                                                            ubf ubfVar4 = ubfVar32;
                                                                                            String str4 = str32;
                                                                                            zz6 zz6Var3 = zz6Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    zz6Var3.M0.remove(str4);
                                                                                                    if (ubfVar4 != null) {
                                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        zz6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    zz6Var3.M0.remove(str4);
                                                                                                    if (ubfVar4 != null) {
                                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        zz6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet3.remove(str32);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet3.remove(str32);
                                                                                if (ubfVar32 != null) {
                                                                                    ubfVar32.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                                if (stickerSet2 != null) {
                                                                                    zz6Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                                    zz6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                zz6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    tL_messages_stickerSet4 = null;
                                                }
                                                nativeByteBuffer = byteBufferValue2;
                                            }
                                            if (nativeByteBuffer != null) {
                                                nativeByteBuffer.reuse();
                                            }
                                            sQLiteCursor2.dispose();
                                            tL_messages_stickerSet5 = tL_messages_stickerSet4;
                                            final byte b52 = 1;
                                            final String str32 = z0;
                                            final ubf ubfVar32 = ubfVar;
                                            final boolean z52 = z;
                                            nm.h3(new Runnable() { // from class: iz6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b522 = b52;
                                                    oac oacVar32 = oacVar3;
                                                    boolean z522 = z52;
                                                    final ubf ubfVar322 = ubfVar32;
                                                    final String str322 = str32;
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                                                    final zz6 zz6Var22 = zz6Var2;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b522) {
                                                        case 0:
                                                            HashSet hashSet2 = zz6Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z522) {
                                                                    zz6Var22.Q(oacVar32, new nbf() { // from class: yw6
                                                                        @Override // nbf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b6;
                                                                            ubf ubfVar4 = ubfVar322;
                                                                            String str4 = str322;
                                                                            zz6 zz6Var3 = zz6Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    zz6Var3.M0.remove(str4);
                                                                                    if (ubfVar4 != null) {
                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        zz6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    zz6Var3.M0.remove(str4);
                                                                                    if (ubfVar4 != null) {
                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        zz6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet2.remove(str322);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet2.remove(str322);
                                                                if (ubfVar322 != null) {
                                                                    ubfVar322.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                if (stickerSet != null) {
                                                                    zz6Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                    zz6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                zz6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = zz6Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z522) {
                                                                    zz6Var22.Q(oacVar32, new nbf() { // from class: yw6
                                                                        @Override // nbf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b7;
                                                                            ubf ubfVar4 = ubfVar322;
                                                                            String str4 = str322;
                                                                            zz6 zz6Var3 = zz6Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    zz6Var3.M0.remove(str4);
                                                                                    if (ubfVar4 != null) {
                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        zz6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    zz6Var3.M0.remove(str4);
                                                                                    if (ubfVar4 != null) {
                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        zz6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet3.remove(str322);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet3.remove(str322);
                                                                if (ubfVar322 != null) {
                                                                    ubfVar322.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                if (stickerSet2 != null) {
                                                                    zz6Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                    zz6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                zz6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                    }
                                                }
                                            });
                                            return;
                                    }
                                }
                            });
                            return null;
                        }
                        if (oacVar instanceof yac) {
                            final byte b3 = 1;
                            getMessagesStorage().a.b(new Runnable(this) { // from class: dz6
                                public final /* synthetic */ zz6 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:40:0x007d, code lost:
                                
                                    if (r5 != null) goto L29;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:95:0x0110, code lost:
                                
                                    if (r5 != null) goto L75;
                                 */
                                @Override // java.lang.Runnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void run() {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                                    SQLiteCursor sQLiteCursor;
                                    SQLiteCursor sQLiteCursor2;
                                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet3;
                                    int intValue;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4;
                                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet5;
                                    int intValue2;
                                    byte b32 = b3;
                                    NativeByteBuffer nativeByteBuffer = null;
                                    Integer num2 = num;
                                    switch (b32) {
                                        case 0:
                                            final zz6 zz6Var = this.b;
                                            final oac oacVar2 = oacVar;
                                            try {
                                                sQLiteCursor = zz6Var.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE id = ? LIMIT 1", Long.valueOf(oacVar2.id));
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    tL_messages_stickerSet2 = null;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                tL_messages_stickerSet2 = null;
                                                sQLiteCursor = null;
                                            }
                                            if (!sQLiteCursor.next() || sQLiteCursor.isNull(0)) {
                                                tL_messages_stickerSet2 = null;
                                            } else {
                                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                                if (byteBufferValue != null) {
                                                    try {
                                                        tL_messages_stickerSet2 = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        tL_messages_stickerSet2 = null;
                                                    }
                                                    try {
                                                        intValue = sQLiteCursor.intValue(1);
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        nativeByteBuffer = byteBufferValue;
                                                        try {
                                                            ug4.g(th, true);
                                                            if (nativeByteBuffer != null) {
                                                                nativeByteBuffer.reuse();
                                                                break;
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    if (num2 != null && num2.intValue() != 0) {
                                                        if (num2.intValue() != intValue) {
                                                            byteBufferValue.reuse();
                                                            sQLiteCursor.dispose();
                                                            tL_messages_stickerSet3 = null;
                                                            final byte b42 = 0;
                                                            final String str22 = z0;
                                                            final ubf ubfVar22 = ubfVar;
                                                            final boolean z42 = z;
                                                            nm.h3(new Runnable() { // from class: iz6
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b522 = b42;
                                                                    oac oacVar32 = oacVar2;
                                                                    boolean z522 = z42;
                                                                    final ubf ubfVar322 = ubfVar22;
                                                                    final String str322 = str22;
                                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet3;
                                                                    final zz6 zz6Var22 = zz6Var;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b522) {
                                                                        case 0:
                                                                            HashSet hashSet2 = zz6Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z522) {
                                                                                    zz6Var22.Q(oacVar32, new nbf() { // from class: yw6
                                                                                        @Override // nbf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b6;
                                                                                            ubf ubfVar4 = ubfVar322;
                                                                                            String str4 = str322;
                                                                                            zz6 zz6Var3 = zz6Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    zz6Var3.M0.remove(str4);
                                                                                                    if (ubfVar4 != null) {
                                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        zz6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    zz6Var3.M0.remove(str4);
                                                                                                    if (ubfVar4 != null) {
                                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        zz6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet2.remove(str322);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet2.remove(str322);
                                                                                if (ubfVar322 != null) {
                                                                                    ubfVar322.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                                if (stickerSet != null) {
                                                                                    zz6Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                                    zz6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                zz6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = zz6Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z522) {
                                                                                    zz6Var22.Q(oacVar32, new nbf() { // from class: yw6
                                                                                        @Override // nbf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b7;
                                                                                            ubf ubfVar4 = ubfVar322;
                                                                                            String str4 = str322;
                                                                                            zz6 zz6Var3 = zz6Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    zz6Var3.M0.remove(str4);
                                                                                                    if (ubfVar4 != null) {
                                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        zz6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    zz6Var3.M0.remove(str4);
                                                                                                    if (ubfVar4 != null) {
                                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        zz6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet3.remove(str322);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet3.remove(str322);
                                                                                if (ubfVar322 != null) {
                                                                                    ubfVar322.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                                if (stickerSet2 != null) {
                                                                                    zz6Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                                    zz6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                zz6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    tL_messages_stickerSet2 = null;
                                                }
                                                nativeByteBuffer = byteBufferValue;
                                            }
                                            if (nativeByteBuffer != null) {
                                                nativeByteBuffer.reuse();
                                            }
                                            sQLiteCursor.dispose();
                                            tL_messages_stickerSet3 = tL_messages_stickerSet2;
                                            final byte b422 = 0;
                                            final String str222 = z0;
                                            final ubf ubfVar222 = ubfVar;
                                            final boolean z422 = z;
                                            nm.h3(new Runnable() { // from class: iz6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b522 = b422;
                                                    oac oacVar32 = oacVar2;
                                                    boolean z522 = z422;
                                                    final ubf ubfVar322 = ubfVar222;
                                                    final String str322 = str222;
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet3;
                                                    final zz6 zz6Var22 = zz6Var;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b522) {
                                                        case 0:
                                                            HashSet hashSet2 = zz6Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z522) {
                                                                    zz6Var22.Q(oacVar32, new nbf() { // from class: yw6
                                                                        @Override // nbf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b6;
                                                                            ubf ubfVar4 = ubfVar322;
                                                                            String str4 = str322;
                                                                            zz6 zz6Var3 = zz6Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    zz6Var3.M0.remove(str4);
                                                                                    if (ubfVar4 != null) {
                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        zz6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    zz6Var3.M0.remove(str4);
                                                                                    if (ubfVar4 != null) {
                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        zz6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet2.remove(str322);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet2.remove(str322);
                                                                if (ubfVar322 != null) {
                                                                    ubfVar322.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                if (stickerSet != null) {
                                                                    zz6Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                    zz6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                zz6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = zz6Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z522) {
                                                                    zz6Var22.Q(oacVar32, new nbf() { // from class: yw6
                                                                        @Override // nbf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b7;
                                                                            ubf ubfVar4 = ubfVar322;
                                                                            String str4 = str322;
                                                                            zz6 zz6Var3 = zz6Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    zz6Var3.M0.remove(str4);
                                                                                    if (ubfVar4 != null) {
                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        zz6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    zz6Var3.M0.remove(str4);
                                                                                    if (ubfVar4 != null) {
                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        zz6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet3.remove(str322);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet3.remove(str322);
                                                                if (ubfVar322 != null) {
                                                                    ubfVar322.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                if (stickerSet2 != null) {
                                                                    zz6Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                    zz6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                zz6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                    }
                                                }
                                            });
                                            return;
                                        default:
                                            final zz6 zz6Var2 = this.b;
                                            final oac oacVar3 = oacVar;
                                            try {
                                                sQLiteCursor2 = zz6Var2.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE short_name = ? LIMIT 1", oacVar3.short_name.toLowerCase());
                                                try {
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    tL_messages_stickerSet4 = null;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                tL_messages_stickerSet4 = null;
                                                sQLiteCursor2 = null;
                                            }
                                            if (!sQLiteCursor2.next() || sQLiteCursor2.isNull(0)) {
                                                tL_messages_stickerSet4 = null;
                                            } else {
                                                NativeByteBuffer byteBufferValue2 = sQLiteCursor2.byteBufferValue(0);
                                                if (byteBufferValue2 != null) {
                                                    try {
                                                        tL_messages_stickerSet4 = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                                        try {
                                                            intValue2 = sQLiteCursor2.intValue(1);
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            nativeByteBuffer = byteBufferValue2;
                                                            try {
                                                                ug4.g(th, true);
                                                                if (nativeByteBuffer != null) {
                                                                    nativeByteBuffer.reuse();
                                                                    break;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        tL_messages_stickerSet4 = null;
                                                    }
                                                    if (num2 != null && num2.intValue() != 0) {
                                                        if (num2.intValue() != intValue2) {
                                                            byteBufferValue2.reuse();
                                                            sQLiteCursor2.dispose();
                                                            tL_messages_stickerSet5 = null;
                                                            final byte b52 = 1;
                                                            final String str32 = z0;
                                                            final ubf ubfVar32 = ubfVar;
                                                            final boolean z52 = z;
                                                            nm.h3(new Runnable() { // from class: iz6
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b522 = b52;
                                                                    oac oacVar32 = oacVar3;
                                                                    boolean z522 = z52;
                                                                    final ubf ubfVar322 = ubfVar32;
                                                                    final String str322 = str32;
                                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                                                                    final zz6 zz6Var22 = zz6Var2;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b522) {
                                                                        case 0:
                                                                            HashSet hashSet2 = zz6Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z522) {
                                                                                    zz6Var22.Q(oacVar32, new nbf() { // from class: yw6
                                                                                        @Override // nbf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b6;
                                                                                            ubf ubfVar4 = ubfVar322;
                                                                                            String str4 = str322;
                                                                                            zz6 zz6Var3 = zz6Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    zz6Var3.M0.remove(str4);
                                                                                                    if (ubfVar4 != null) {
                                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        zz6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    zz6Var3.M0.remove(str4);
                                                                                                    if (ubfVar4 != null) {
                                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        zz6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet2.remove(str322);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet2.remove(str322);
                                                                                if (ubfVar322 != null) {
                                                                                    ubfVar322.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                                if (stickerSet != null) {
                                                                                    zz6Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                                    zz6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                zz6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = zz6Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z522) {
                                                                                    zz6Var22.Q(oacVar32, new nbf() { // from class: yw6
                                                                                        @Override // nbf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b7;
                                                                                            ubf ubfVar4 = ubfVar322;
                                                                                            String str4 = str322;
                                                                                            zz6 zz6Var3 = zz6Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    zz6Var3.M0.remove(str4);
                                                                                                    if (ubfVar4 != null) {
                                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        zz6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    zz6Var3.M0.remove(str4);
                                                                                                    if (ubfVar4 != null) {
                                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        zz6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet3.remove(str322);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet3.remove(str322);
                                                                                if (ubfVar322 != null) {
                                                                                    ubfVar322.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                                if (stickerSet2 != null) {
                                                                                    zz6Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                                    zz6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                zz6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    tL_messages_stickerSet4 = null;
                                                }
                                                nativeByteBuffer = byteBufferValue2;
                                            }
                                            if (nativeByteBuffer != null) {
                                                nativeByteBuffer.reuse();
                                            }
                                            sQLiteCursor2.dispose();
                                            tL_messages_stickerSet5 = tL_messages_stickerSet4;
                                            final byte b522 = 1;
                                            final String str322 = z0;
                                            final ubf ubfVar322 = ubfVar;
                                            final boolean z522 = z;
                                            nm.h3(new Runnable() { // from class: iz6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b5222 = b522;
                                                    oac oacVar32 = oacVar3;
                                                    boolean z5222 = z522;
                                                    final ubf ubfVar3222 = ubfVar322;
                                                    final String str3222 = str322;
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                                                    final zz6 zz6Var22 = zz6Var2;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b5222) {
                                                        case 0:
                                                            HashSet hashSet2 = zz6Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z5222) {
                                                                    zz6Var22.Q(oacVar32, new nbf() { // from class: yw6
                                                                        @Override // nbf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b6;
                                                                            ubf ubfVar4 = ubfVar3222;
                                                                            String str4 = str3222;
                                                                            zz6 zz6Var3 = zz6Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    zz6Var3.M0.remove(str4);
                                                                                    if (ubfVar4 != null) {
                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        zz6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    zz6Var3.M0.remove(str4);
                                                                                    if (ubfVar4 != null) {
                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        zz6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet2.remove(str3222);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet2.remove(str3222);
                                                                if (ubfVar3222 != null) {
                                                                    ubfVar3222.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                if (stickerSet != null) {
                                                                    zz6Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                    zz6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                zz6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = zz6Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z5222) {
                                                                    zz6Var22.Q(oacVar32, new nbf() { // from class: yw6
                                                                        @Override // nbf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b7;
                                                                            ubf ubfVar4 = ubfVar3222;
                                                                            String str4 = str3222;
                                                                            zz6 zz6Var3 = zz6Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    zz6Var3.M0.remove(str4);
                                                                                    if (ubfVar4 != null) {
                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        zz6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    zz6Var3.M0.remove(str4);
                                                                                    if (ubfVar4 != null) {
                                                                                        ubfVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        zz6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        zz6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        zz6Var3.Z1(tL_messages_stickerSet7);
                                                                                        zz6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet3.remove(str3222);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet3.remove(str3222);
                                                                if (ubfVar3222 != null) {
                                                                    ubfVar3222.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                if (stickerSet2 != null) {
                                                                    zz6Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                    zz6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                zz6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                    }
                                                }
                                            });
                                            return;
                                    }
                                }
                            });
                            return null;
                        }
                        if (z) {
                            hashSet.remove(z0);
                            return null;
                        }
                        Q(oacVar, new ew0((Object) this, z0, (Object) ubfVar, (Object) oacVar, (byte) 12));
                        return null;
                    }
                }
            }
            if ((oacVar instanceof yac) && (str = oacVar.short_name) != null) {
                String lowerCase = str.toLowerCase();
                ConcurrentHashMap concurrentHashMap = this.R;
                if (concurrentHashMap.containsKey(lowerCase)) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) concurrentHashMap.get(oacVar.short_name.toLowerCase());
                    if (tL_messages_stickerSet != null) {
                    }
                }
            }
            if ((!(oacVar instanceof sac) || (tL_messages_stickerSet = this.S) == null) && (!(oacVar instanceof rac) || (tL_messages_stickerSet = this.T) == null)) {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null) {
            }
        }
        return null;
    }

    public final void n1() {
        ArrayList arrayList = this.h;
        if (arrayList == null || this.y || !tuh.e(8200) || this.currentAccount != t9f.w0) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int min = Math.min(arrayList2.size(), 10);
        for (int i = 0; i < min; i++) {
            lsb lsbVar = (lsb) arrayList2.get(i);
            o1(au5.b(lsbVar.activate_animation), 0);
            o1(au5.b(lsbVar.appear_animation), 0);
        }
        for (int i3 = 0; i3 < min; i3++) {
            o1(au5.b(((lsb) arrayList2.get(i3)).effect_animation), 0);
        }
    }

    public final void n2(long j, vvc vvcVar) {
        wsb wsbVar = (wsb) this.B1.get(vvcVar.bot_id + "_" + j);
        if (wsbVar != null) {
            wsbVar.commands = vvcVar.commands;
            getNotificationCenter().k(ex7.F0, wsbVar, 0);
        }
        getMessagesStorage().a.b(new oj6((Object) this, (Object) vvcVar, j, (byte) 3));
    }

    public final void o(ArrayList arrayList, sp6 sp6Var, ArrayList arrayList2, ArrayList arrayList3, long j, boolean z) {
        sp6 sp6Var2 = new sp6();
        for (int i = 0; i < arrayList2.size(); i++) {
            k2d k2dVar = (k2d) arrayList2.get(i);
            sp6Var2.k(k2dVar.id, k2dVar);
        }
        sp6 sp6Var3 = new sp6();
        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
            bxb bxbVar = (bxb) arrayList3.get(i3);
            sp6Var3.k(bxbVar.id, bxbVar);
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList4.add(new dc7(this.currentAccount, (TLRPC.Message) arrayList.get(i4), sp6Var2, sp6Var3, false, false));
        }
        nm.h3(new ku0(this, arrayList2, z, arrayList3, arrayList4, sp6Var, j));
    }

    public final TLRPC.TL_messages_stickerSet o0(oac oacVar, boolean z) {
        return n0(oacVar, null, z, false, null);
    }

    public final void o1(au5 au5Var, int i) {
        getFileLoader().Y(au5Var, null, null, i, 11);
    }

    public final void o2() {
        dc7 dc7Var;
        ArrayList arrayList = this.c1;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.d1;
            dc7 dc7Var2 = null;
            if (i >= arrayList3.size()) {
                break;
            }
            dc7 dc7Var3 = (dc7) arrayList3.get(i);
            if ((!dc7Var3.L2() || dc7Var3.W2) && !hashSet.contains(Integer.valueOf(dc7Var3.j1()))) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList2.size()) {
                        break;
                    }
                    if (((dc7) arrayList2.get(i3)).j1() == dc7Var3.j1()) {
                        dc7Var2 = (dc7) arrayList2.get(i3);
                        break;
                    }
                    i3++;
                }
                if (dc7Var2 != null) {
                    dc7Var3.O(dc7Var2);
                    dc7Var3.z0 = dc7Var2.z0;
                    dc7Var3.y0 = dc7Var2.y0;
                }
                dc7Var3.p2 = true;
                arrayList.add(dc7Var3);
                hashSet.add(Integer.valueOf(dc7Var3.j1()));
            }
            i++;
        }
        for (int i4 = 0; i4 < this.e1.size(); i4++) {
            dc7 dc7Var4 = (dc7) this.e1.get(i4);
            if (!hashSet.contains(Integer.valueOf(dc7Var4.j1()))) {
                int i5 = 0;
                while (true) {
                    if (i5 >= arrayList2.size()) {
                        dc7Var = null;
                        break;
                    } else {
                        if (((dc7) arrayList2.get(i5)).j1() == dc7Var4.j1()) {
                            dc7Var = (dc7) arrayList2.get(i5);
                            break;
                        }
                        i5++;
                    }
                }
                if (dc7Var != null) {
                    dc7Var4.O(dc7Var);
                    dc7Var4.z0 = dc7Var.z0;
                    dc7Var4.y0 = dc7Var.y0;
                }
                dc7Var4.p2 = true;
                arrayList.add(dc7Var4);
                hashSet.add(Integer.valueOf(dc7Var4.j1()));
            }
        }
    }

    public final void p() {
        int h = tta.h(a.b) - 2;
        if (h <= 0) {
            h = 5;
        }
        ArrayList arrayList = new ArrayList();
        if (apa.q.length() <= 0) {
            for (int i = 0; i < this.m1.size(); i++) {
                arrayList.add((mvc) this.m1.get(i));
                if (arrayList.size() == h - 2) {
                    break;
                }
            }
        }
        Utilities.e.b(new kz6((Object) this, Build.VERSION.SDK_INT >= 30, (Object) arrayList, (byte) 1));
    }

    public final TLRPC.TL_messages_stickerSet p0(String str) {
        return (TLRPC.TL_messages_stickerSet) this.U.get(str);
    }

    public final void p2(String str) {
        HashMap hashMap = this.d0;
        if (hashMap.containsKey(str)) {
            return;
        }
        hashMap.put(str, new pw9(str, this.currentAccount));
        ow9 ow9Var = this.D0;
        ow9Var.getClass();
        nw9 nw9Var = new nw9();
        nw9Var.b = str;
        int i = ow9Var.d;
        ow9Var.d = i + 1;
        nw9Var.c = i;
        nw9Var.d = true;
        ow9Var.e.add(nw9Var);
    }

    public final TLRPC.TL_messages_stickerSet q0(long j) {
        return (TLRPC.TL_messages_stickerSet) this.M.f(j);
    }

    public final void q1() {
        ArrayList[] arrayListArr = this.j0;
        if (arrayListArr[3].isEmpty()) {
            return;
        }
        ArrayList arrayList = arrayListArr[3];
        this.C0 = (TLRPC.Document) arrayList.get(Utilities.b.nextInt(arrayList.size()));
        getFileLoader().Y(au5.b(this.C0), this.C0, null, 0, 1);
    }

    public final void q2(TLRPC.Message message) {
        r2(message, false);
    }

    public final long r(ArrayList arrayList, boolean z) {
        long j = 0;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.StickerSet stickerSet = ((juc) arrayList.get(i)).set;
                if (!stickerSet.archived) {
                    j = s(j, stickerSet.id);
                    if (this.y0[z ? 1 : 0].contains(Long.valueOf(stickerSet.id))) {
                        j = s(j, 1L);
                    }
                }
            }
        }
        return j;
    }

    public final TLRPC.TL_messages_stickerSet r0(String str) {
        if (str == null) {
            return null;
        }
        return (TLRPC.TL_messages_stickerSet) this.R.get(str.toLowerCase());
    }

    public final void r1() {
        boolean z = this.G0;
        byte b = 3;
        ArrayList arrayList = this.F0;
        if (!z && arrayList.isEmpty()) {
            f3e f3eVar = new f3e();
            f3eVar.emoticon = oz3.c("⭐").concat(oz3.c("⭐"));
            f3eVar.hash = 0L;
            this.G0 = true;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(f3eVar, new vw6(this, b));
            return;
        }
        int i = 0;
        while (i < Math.min(arrayList.size(), 3)) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i == 2 ? arrayList.size() - 1 : i);
            if (dc7.k4(document)) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.C1 = false;
                imageReceiver.b0(au5.b(document), null, null, "webp", null, 1);
                zt5.z().J(imageReceiver, null);
                ImageReceiver imageReceiver2 = new ImageReceiver(null);
                imageReceiver2.C1 = false;
                imageReceiver2.Z(au5.d(dc7.K1(document), document), null, null, null, "tgs", null, 1);
                zt5.z().J(imageReceiver2, null);
            }
            i++;
        }
    }

    public final void r2(TLRPC.Message message, boolean z) {
        if (message != null) {
            TLRPC.Document J0 = dc7.J0(message);
            String str = null;
            if (J0 != null) {
                int i = 0;
                while (true) {
                    if (i >= J0.attributes.size()) {
                        break;
                    }
                    u0c u0cVar = J0.attributes.get(i);
                    if (u0cVar instanceof a1c) {
                        oac oacVar = u0cVar.stickerset;
                        if (!(oacVar instanceof vac)) {
                            str = oacVar.short_name;
                        }
                    } else {
                        i++;
                    }
                }
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.R.get(str);
            if (tL_messages_stickerSet == null) {
                if (z) {
                    nm.h3(new un6(this, message, str, (byte) 10));
                    return;
                } else {
                    s2(message, str);
                    return;
                }
            }
            int size = tL_messages_stickerSet.documents.size();
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                if (document.id == J0.id && document.dc_id == J0.dc_id) {
                    message.stickerVerified = 1;
                    return;
                }
            }
        }
    }

    public final void s1(juc jucVar) {
        TLRPC.StickerSet stickerSet;
        TLRPC.PhotoSize y;
        if (jucVar == null || (stickerSet = jucVar.set) == null || (y = pg4.y(stickerSet.thumbs, 90, false, null, false)) == null) {
            return;
        }
        TLRPC.Document document = jucVar.cover;
        if (document == null) {
            if (jucVar.covers.isEmpty()) {
                return;
            } else {
                document = jucVar.covers.get(0);
            }
        }
        au5 k = au5.k(y, document, jucVar.set.thumb_version);
        if (k != null) {
            getFileLoader().Y(k, jucVar, k.p == 1 ? "tgs" : "webp", 3, 1);
        }
    }

    public final void s2(TLRPC.Message message, String str) {
        HashMap hashMap = this.e0;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(message);
        e3e e3eVar = new e3e();
        e3eVar.stickerset = dc7.o1(message);
        getConnectionsManager().sendRequest(e3eVar, new qx6(this, str, (byte) 0));
    }

    public final String t0(long j) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.M.f(j);
        if (tL_messages_stickerSet != null) {
            return tL_messages_stickerSet.set.short_name;
        }
        sp6[] sp6VarArr = this.x0;
        juc jucVar = (juc) sp6VarArr[0].f(j);
        if (jucVar != null) {
            return jucVar.set.short_name;
        }
        juc jucVar2 = (juc) sp6VarArr[1].f(j);
        if (jucVar2 != null) {
            return jucVar2.set.short_name;
        }
        return null;
    }

    public final void t1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.StickerSet stickerSet;
        TLRPC.PhotoSize y;
        ArrayList<TLRPC.Document> arrayList;
        au5 k;
        if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || (y = pg4.y(stickerSet.thumbs, 90, false, null, false)) == null || (arrayList = tL_messages_stickerSet.documents) == null || arrayList.isEmpty() || (k = au5.k(y, arrayList.get(0), tL_messages_stickerSet.set.thumb_version)) == null) {
            return;
        }
        getFileLoader().Y(k, tL_messages_stickerSet, k.p == 1 ? "tgs" : "webp", 3, 1);
    }

    public final ArrayList u0(int i) {
        ArrayList[] arrayListArr = this.K;
        return i == 3 ? arrayListArr[2] : arrayListArr[i];
    }

    public final void u1(int i, tcd tcdVar, Runnable runnable) {
        final sp6 sp6Var;
        final tcd tcdVar2;
        final int i3;
        final ArrayList arrayList = new ArrayList();
        if (tcdVar.sets.isEmpty()) {
            C1(i, arrayList, false, (int) (System.currentTimeMillis() / 1000), tcdVar.hash2, runnable);
            return;
        }
        zz6 zz6Var = this;
        int i4 = i;
        sp6 sp6Var2 = new sp6();
        int i5 = 0;
        while (i5 < tcdVar.sets.size()) {
            final TLRPC.StickerSet stickerSet = tcdVar.sets.get(i5);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) zz6Var.M.f(stickerSet.id);
            if (tL_messages_stickerSet != null) {
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
                if (stickerSet2.hash == stickerSet.hash) {
                    stickerSet2.archived = stickerSet.archived;
                    stickerSet2.installed = stickerSet.installed;
                    stickerSet2.official = stickerSet.official;
                    sp6Var2.k(stickerSet2.id, tL_messages_stickerSet);
                    arrayList.add(tL_messages_stickerSet);
                    if (sp6Var2.m() == tcdVar.sets.size()) {
                        zz6Var.C1(i4, arrayList, false, (int) (System.currentTimeMillis() / 1000), tcdVar.hash2, null);
                    }
                    sp6Var = sp6Var2;
                    tcdVar2 = tcdVar;
                    i3 = i5;
                    i5 = i3 + 1;
                    sp6Var2 = sp6Var;
                    tcdVar = tcdVar2;
                }
            }
            arrayList.add(null);
            e3e e3eVar = new e3e();
            wac wacVar = new wac();
            e3eVar.stickerset = wacVar;
            wacVar.id = stickerSet.id;
            wacVar.access_hash = stickerSet.access_hash;
            ConnectionsManager connectionsManager = zz6Var.getConnectionsManager();
            final int i6 = i4;
            final zz6 zz6Var2 = zz6Var;
            sp6Var = sp6Var2;
            tcdVar2 = tcdVar;
            i3 = i5;
            RequestDelegate requestDelegate = new RequestDelegate() { // from class: fz6
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    nm.h3(new oo3(zz6.this, tLObject, arrayList, i3, sp6Var, stickerSet, tcdVar2, i6));
                }
            };
            zz6Var = zz6Var2;
            i4 = i6;
            connectionsManager.sendRequest(e3eVar, requestDelegate);
            i5 = i3 + 1;
            sp6Var2 = sp6Var;
            tcdVar = tcdVar2;
        }
        runnable.run();
    }

    public final boolean v() {
        return (this.a0[0] && this.K[0].size() < 5 && this.j0[2].isEmpty()) ? false : true;
    }

    public final void v1(String str, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z2, int i) {
        nm.h3(new px6(this, str, (byte) 5));
        Utilities.d.b(new zy6(this, z2, tL_messages_stickerSet, i, str, z));
    }

    public final void w0(long j) {
        x0(j, true);
    }

    public final void w1(final boolean z, final ArrayList arrayList, final ArrayList arrayList2, final boolean z2, final boolean z3, final int i, final long j) {
        nm.h3(new zw6(this, z, (byte) 1));
        Utilities.d.b(new Runnable() { // from class: yy6
            /* JADX WARN: Code restructure failed: missing block: B:44:0x0033, code lost:
            
                if (r4 == 0) goto L9;
             */
            /* JADX WARN: Code restructure failed: missing block: B:5:0x0025, code lost:
            
                if (java.lang.Math.abs((java.lang.System.currentTimeMillis() / 1000) - r8) < 3600) goto L23;
             */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                long j3;
                boolean z4;
                zz6 zz6Var;
                boolean z5;
                boolean z6;
                long j4;
                int i3;
                zz6 zz6Var2 = zz6.this;
                boolean z7 = z3;
                ArrayList arrayList3 = arrayList;
                int i4 = i;
                long j5 = j;
                boolean z8 = z;
                if (z7) {
                    j3 = arrayList3 != null ? 0L : 0L;
                    z4 = z8;
                    zz6Var = zz6Var2;
                    nm.i3(new c81(zz6Var, arrayList3, j5, z4), (arrayList3 != null || z7) ? j3 : 1000L);
                    if (arrayList3 == null) {
                        return;
                    }
                } else {
                    j3 = 0;
                    if (arrayList3 == null) {
                    }
                    z4 = z8;
                    zz6Var = zz6Var2;
                }
                Object[] objArr = 0;
                boolean z9 = z2;
                if (arrayList3 == null) {
                    zz6 zz6Var3 = zz6Var;
                    nm.h3(new ox6(zz6Var3, z4, i4, objArr == true ? 1 : 0));
                    zz6Var3.L1(z4, null, null, i4, 0L, z9);
                    return;
                }
                zz6 zz6Var4 = zz6Var;
                try {
                    final ArrayList arrayList4 = new ArrayList();
                    final sp6 sp6Var = new sp6();
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        juc jucVar = (juc) arrayList3.get(i5);
                        arrayList4.add(jucVar);
                        sp6Var.k(jucVar.set.id, jucVar);
                    }
                    final ArrayList arrayList5 = arrayList2;
                    if (z7) {
                        z5 = z4;
                        z6 = z9;
                        j4 = j5;
                        i3 = i4;
                    } else {
                        z5 = z4;
                        z6 = z9;
                        j4 = j5;
                        i3 = i4;
                        zz6Var4.L1(z5, arrayList4, arrayList5, i3, j4, z6);
                        zz6Var4 = zz6Var4;
                    }
                    final int i6 = i3;
                    final boolean z10 = z6;
                    final long j6 = j4;
                    final boolean z11 = z5;
                    final zz6 zz6Var5 = zz6Var4;
                    nm.h3(new Runnable() { // from class: nx6
                        @Override // java.lang.Runnable
                        public final void run() {
                            zz6 zz6Var6 = zz6.this;
                            ArrayList[] arrayListArr = zz6Var6.y0;
                            boolean z12 = z11;
                            arrayListArr[z12 ? 1 : 0] = arrayList5;
                            zz6Var6.x0[z12 ? 1 : 0] = sp6Var;
                            zz6Var6.w0[z12 ? 1 : 0] = arrayList4;
                            zz6Var6.t0[z12 ? 1 : 0] = j6;
                            zz6Var6.u0[z12 ? 1 : 0] = i6;
                            zz6Var6.v0 = z10;
                            zz6Var6.d1(z12 ? 6 : 3, true, false);
                            zz6Var6.getNotificationCenter().k(z12 ? ex7.C0 : ex7.B0, new Object[0]);
                        }
                    });
                } catch (Throwable th) {
                    ug4.g(th, true);
                }
            }
        });
    }

    public final void x(boolean z) {
        byte b = 0;
        if (z) {
            this.x = 0;
            int[] iArr = this.u0;
            iArr[0] = 0;
            iArr[1] = 0;
        }
        Z0(false, true, false, 2);
        Z0(false, true, false, 3);
        Z0(false, false, true, 7);
        A();
        z();
        D();
        if (!this.c && (!this.d || Math.abs((System.currentTimeMillis() / 1000) - this.e) >= 3600)) {
            I0(true, false, null);
        }
        if (!this.I && (this.H == null || Math.abs((System.currentTimeMillis() / 1000) - this.J) >= 3600)) {
            V0(true);
        }
        C();
        F();
        if (getUserConfig().h0 != null) {
            String str = getUserConfig().h0;
            TLRPC.TL_messages_stickerSet r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (!this.r0 && System.currentTimeMillis() - getUserConfig().l0 >= 86400000) {
            this.r0 = true;
            e3e e3eVar = new e3e();
            e3eVar.stickerset = new uac();
            getConnectionsManager().sendRequest(e3eVar, new vw6(this, b));
        }
        getMessagesController().G0();
    }

    public final void x0(long j, boolean z) {
        mvc mvcVar;
        if (getUserConfig().Z) {
            t9f userConfig = getUserConfig();
            int i = z ? userConfig.J : userConfig.I;
            int max = i != 0 ? Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - i) : 60;
            ArrayList arrayList = z ? this.o1 : this.n1;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    mvcVar = null;
                    break;
                }
                mvcVar = (mvc) arrayList.get(i3);
                if (mvcVar.peer.user_id == j) {
                    break;
                } else {
                    i3++;
                }
            }
            if (mvcVar == null) {
                mvcVar = new mvc();
                llc llcVar = new llc();
                mvcVar.peer = llcVar;
                llcVar.user_id = j;
                arrayList.add(mvcVar);
            }
            mvcVar.rating = Math.exp(max / getMessagesController().X2) + mvcVar.rating;
            Collections.sort(arrayList, new wf6((byte) 10));
            if (arrayList.size() > 20) {
                sh4.v(1, arrayList);
            }
            getMessagesStorage().a.b(new py6(this, j, z ? 3 : 1, mvcVar.rating));
            getNotificationCenter().k(z ? ex7.W0 : ex7.V0, new Object[0]);
        }
    }

    public final void x1(final ifd ifdVar, final long j, int i, int i3, final int i4, final int i5, long j3, final int i6, final int i7, final boolean z, final int i8) {
        long j4;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        ArrayList<TLRPC.Message> arrayList;
        if (z21.a) {
            ArrayList<TLRPC.Message> arrayList2 = ifdVar.messages;
            int size = arrayList2 != null ? arrayList2.size() : 0;
            StringBuilder sb = new StringBuilder("process load media messagesCount ");
            sb.append(size);
            sb.append(" did ");
            j4 = j;
            sb.append(j4);
            sb.append(" topicId ");
            sb.append(j3);
            sb.append(" count = ");
            i9 = i;
            i10 = i3;
            eu2.w(sb, i9, " max_id=", i10, " min_id=");
            i11 = i5;
            eu2.w(sb, i4, " type = ", i11, " cache = ");
            i12 = i7;
            eu2.w(sb, i6, " classGuid = ", i12, " topReached=");
            z2 = z;
            sb.append(z2);
            ug4.b(sb.toString());
        } else {
            j4 = j;
            i9 = i;
            i10 = i3;
            i11 = i5;
            i12 = i7;
            z2 = z;
        }
        if (i6 != 0 && (arrayList = ifdVar.messages) != null && (((arrayList.isEmpty() && i4 == 0) || (ifdVar.messages.size() <= 1 && i4 != 0)) && !gj3.B(j4))) {
            if (i6 == 2) {
                return;
            }
            R0(j, i9, i10, i4, i11, j3, 0, i12, i8, null, null);
        } else {
            if (i6 == 0) {
                zt5.T(ifdVar.messages);
                getMessagesStorage().s1(ifdVar.users, ifdVar.chats, true, true);
                getMessagesStorage().a.b(new ky6(this, i4, ifdVar.messages, z2, j, i3, i5, j3));
            }
            Utilities.g.b(new Runnable() { // from class: nz6
                @Override // java.lang.Runnable
                public final void run() {
                    ifd ifdVar2;
                    zz6 zz6Var;
                    sp6 sp6Var = new sp6();
                    int i13 = 0;
                    while (true) {
                        ifdVar2 = ifdVar;
                        if (i13 >= ifdVar2.users.size()) {
                            break;
                        }
                        k2d k2dVar = ifdVar2.users.get(i13);
                        sp6Var.k(k2dVar.id, k2dVar);
                        i13++;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int i14 = 0;
                    while (true) {
                        int size2 = ifdVar2.messages.size();
                        zz6Var = zz6.this;
                        if (i14 >= size2) {
                            break;
                        }
                        dc7 dc7Var = new dc7(zz6Var.currentAccount, ifdVar2.messages.get(i14), sp6Var, (sp6) null, true, false);
                        dc7Var.R();
                        arrayList3.add(dc7Var);
                        i14++;
                    }
                    zz6Var.getFileLoader().m(arrayList3);
                    boolean z3 = i6;
                    long j5 = j;
                    hy6 hy6Var = new hy6(zz6Var, ifdVar2, z3 ? 1 : 0, j5, arrayList3, i7, i5, z, i4, i8, (byte) 0);
                    if (zz6Var.getMessagesController().o4.z(j5)) {
                        zz6Var.getMessagesStorage().a.b(new un6(zz6Var, arrayList3, hy6Var, (byte) 11));
                    } else {
                        hy6Var.run();
                    }
                }
            });
        }
    }

    public final void y() {
        if (getUserConfig().i0 != null) {
            String str = getUserConfig().i0;
            TLRPC.TL_messages_stickerSet r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (this.s0 || System.currentTimeMillis() - getUserConfig().m0 < 86400000) {
            return;
        }
        this.s0 = true;
        e3e e3eVar = new e3e();
        e3eVar.stickerset = new tac();
        getConnectionsManager().sendRequest(e3eVar, new vw6(this, (byte) 6));
    }

    public final void y0(long j) {
        k2d b22;
        if (!getUserConfig().Z || !gj3.D(j) || (b22 = getMessagesController().b2(Long.valueOf(j))) == null || b22.bot || b22.self) {
            return;
        }
        getMessagesStorage().a.b(new xx6(this, j, (byte) 2));
    }

    public final void y1(esb esbVar, long j, int i, boolean z) {
        boolean z2;
        if (esbVar != null && i != 0) {
            this.b = esbVar;
            this.a = j;
        }
        SharedPreferences.Editor edit = getMessagesController().d4.edit();
        this.e = i;
        edit.putInt("menuBotsUpdateDate", i).commit();
        this.d = true;
        byte b = 0;
        if (esbVar != null) {
            if (!z) {
                getMessagesStorage().s1(esbVar.users, null, true, true);
            }
            getMessagesController().o4(esbVar.users, z);
            nm.h3(new mz6(this, b));
            z2 = false;
            for (int i3 = 0; i3 < esbVar.bots.size(); i3++) {
                if (esbVar.bots.get(i3) instanceof TLRPC.TL_attachMenuBot_layer162) {
                    esbVar.bots.get(i3).show_in_attach_menu = true;
                    z2 = true;
                }
            }
        } else {
            z2 = false;
        }
        if (!z) {
            getMessagesStorage().a.b(new ef7((Object) this, (Object) esbVar, j, i, (byte) 8));
        } else if (z2 || Math.abs((System.currentTimeMillis() / 1000) - i) >= 3600) {
            I0(false, true, null);
        }
    }

    public final void z() {
        if (this.A0[1]) {
            return;
        }
        if (!this.B0[1] || Math.abs((System.currentTimeMillis() / 1000) - this.u0[1]) >= 3600) {
            O0(true, true);
        }
    }

    public final void z1(TLRPC.TL_help_premiumPromo tL_help_premiumPromo, int i, boolean z) {
        if (tL_help_premiumPromo != null) {
            this.H = tL_help_premiumPromo;
            this.J = i;
            getMessagesController().o4(tL_help_premiumPromo.users, z);
            nm.h3(new mz6(this, (byte) 3));
        }
        if (!z) {
            if (tL_help_premiumPromo != null) {
                getMessagesStorage().a.b(new nb5((Object) this, (Object) tL_help_premiumPromo, i, (byte) 9));
            }
            this.I = false;
        } else if (tL_help_premiumPromo == null || Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
            V0(false);
        } else {
            this.I = false;
        }
    }
}
