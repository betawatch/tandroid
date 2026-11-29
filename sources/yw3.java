// default package

import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class yw3 implements kp7 {
    public static final HashSet M = new HashSet();
    public static final HashSet N;
    public ke3 E;
    public zt4 F;
    public final FrameLayout H;
    public final wr1 I;
    public final long J;
    public final long K;
    public HashMap L;
    public final zv1 a;
    public int b;
    public TLRPC.TL_messages_stickerSet c;
    public boolean n;
    public String w;
    public boolean d = false;
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final Random h = new Random();
    public int r = -1;
    public long s = 0;
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList G = new ArrayList();

    static {
        HashSet hashSet = new HashSet();
        N = hashSet;
        hashSet.add("0⃣");
        hashSet.add("1⃣");
        hashSet.add("2⃣");
        hashSet.add("3⃣");
        hashSet.add("4⃣");
        hashSet.add("5⃣");
        hashSet.add("6⃣");
        hashSet.add("7⃣");
        hashSet.add("8⃣");
        hashSet.add("9⃣");
    }

    public yw3(zv1 zv1Var, FrameLayout frameLayout, wr1 wr1Var, int i, long j, long j2) {
        this.a = zv1Var;
        this.H = frameLayout;
        this.I = wr1Var;
        this.b = i;
        this.J = j;
        this.K = j2;
    }

    public static boolean a(bd2 bd2Var, float f, int i) {
        float s = bd2Var.getPhotoImage().s() + bd2Var.getY();
        return s > f && s < ((float) i);
    }

    public static int f() {
        float min;
        float f;
        if (hm.O1()) {
            min = hm.P0();
            f = 0.4f;
        } else {
            Point point = hm.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        return (int) ((((int) (min * f)) * 2.0f) / hm.p);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        if (r8.charAt(r3) <= 57343) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0047, code lost:
    
        if (r8.charAt(r3) != 9794) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.CharSequence] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String p(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        int i = 0;
        String str2 = str;
        while (i < length) {
            if (i < length - 1) {
                if (str2.charAt(i) == 55356) {
                    int i2 = i + 1;
                    if (str2.charAt(i2) >= 57339) {
                    }
                }
                if (str2.charAt(i) == 8205) {
                    int i3 = i + 1;
                    if (str2.charAt(i3) != 9792) {
                    }
                    length -= 2;
                    str2 = TextUtils.concat(str2.subSequence(0, i), str2.subSequence(i + 2, str2.length()));
                    i--;
                    i++;
                    str2 = str2;
                }
            }
            if (str2.charAt(i) == 65039) {
                length--;
                str2 = TextUtils.concat(str2.subSequence(0, i), str2.subSequence(i + 1, str2.length()));
                i--;
                i++;
                str2 = str2;
            } else {
                i++;
                str2 = str2;
            }
        }
        return str2.toString();
    }

    public final void b() {
        if (this.d) {
            return;
        }
        TLRPC.TL_messages_stickerSet q0 = iu6.d0(this.b).q0("EmojiAnimations");
        this.c = q0;
        if (q0 == null) {
            q0 = iu6.d0(this.b).o0("EmojiAnimations");
            this.c = q0;
        }
        if (q0 == null) {
            iu6.d0(this.b).e1("EmojiAnimations", false, true);
        }
        if (this.c != null) {
            HashMap hashMap = new HashMap();
            for (int i = 0; i < this.c.documents.size(); i++) {
                hashMap.put(Long.valueOf(this.c.documents.get(i).id), this.c.documents.get(i));
            }
            for (int i2 = 0; i2 < this.c.packs.size(); i2++) {
                TLRPC.TL_stickerPack tL_stickerPack = this.c.packs.get(i2);
                if (!N.contains(tL_stickerPack.emoticon) && tL_stickerPack.documents.size() > 0) {
                    String str = tL_stickerPack.emoticon;
                    HashSet hashSet = M;
                    hashSet.add(str);
                    ArrayList arrayList = new ArrayList();
                    String str2 = tL_stickerPack.emoticon;
                    HashMap hashMap2 = this.e;
                    hashMap2.put(str2, arrayList);
                    for (int i3 = 0; i3 < tL_stickerPack.documents.size(); i3++) {
                        arrayList.add((TLRPC.Document) hashMap.get(tL_stickerPack.documents.get(i3)));
                    }
                    if (tL_stickerPack.emoticon.equals("❤")) {
                        String[] strArr = {"🧡", "💛", "💚", "💙", "💜", "🖤", "🤍", "🤎"};
                        for (int i4 = 0; i4 < 8; i4++) {
                            String str3 = strArr[i4];
                            hashSet.add(str3);
                            hashMap2.put(str3, arrayList);
                        }
                    }
                }
            }
            this.d = true;
        }
    }

    public final void c() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            }
            ((xw3) arrayList.get(i)).r.K();
            if (((xw3) arrayList.get(i)).j != null) {
                ((xw3) arrayList.get(i)).j.d(this.H);
            }
            i++;
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, s67 s67Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
        Random random;
        TLRPC.Document document2;
        boolean z4;
        TLRPC.VideoSize videoSize;
        int abs;
        Random random2;
        boolean z5;
        ke3 ke3Var;
        boolean z6;
        int i3 = i2;
        boolean z7 = s67Var != null && s67Var.V3();
        boolean z8 = (s67Var == null || s67Var.M0() == null) ? false : true;
        if (z8 || z7 || M.contains(str)) {
            ArrayList arrayList = (ArrayList) this.e.get(str);
            if (z8 || ((arrayList != null && !arrayList.isEmpty()) || z7)) {
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    ArrayList arrayList2 = this.G;
                    if (i4 >= arrayList2.size()) {
                        byte b = 29;
                        if (z && z7 && i5 > 0) {
                            v31 v31Var = v31.x;
                            if (v31Var != null && v31Var.b == s67Var.e1()) {
                                return false;
                            }
                            TLRPC.InputStickerSet j1 = s67.j1(s67Var.k);
                            TLRPC.TL_messages_stickerSet q0 = j1.short_name != null ? iu6.d0(this.b).q0(j1.short_name) : null;
                            if (q0 == null) {
                                q0 = iu6.d0(this.b).p0(j1.id);
                            }
                            if (q0 != null) {
                                o(q0, s67Var);
                                return false;
                            }
                            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                            tL_messages_getStickerSet.stickerset = j1;
                            ConnectionsManager.getInstance(this.b).sendRequest(tL_messages_getStickerSet, new qm(this, s67Var, b));
                            return false;
                        }
                        if (i5 >= 4) {
                            return false;
                        }
                        Random random3 = this.h;
                        if (z8) {
                            TLRPC.TL_availableEffect M0 = s67Var.M0();
                            TLRPC.messages_AvailableEffects F0 = ye7.t1(this.b).F0();
                            if (F0 == null) {
                                return false;
                            }
                            boolean z9 = z7;
                            long j = M0.effect_animation_id;
                            if (j == 0) {
                                j = M0.effect_sticker_id;
                            }
                            int i7 = 0;
                            while (true) {
                                if (i7 >= F0.documents.size()) {
                                    document2 = null;
                                    break;
                                }
                                document2 = F0.documents.get(i7);
                                long j2 = j;
                                if (document2 != null && document2.id == j2) {
                                    break;
                                }
                                i7++;
                                j = j2;
                            }
                            if (document2 == null) {
                                return false;
                            }
                            if (M0.effect_sticker_id != 0) {
                                videoSize = s67.F1(document2);
                                z6 = videoSize != null;
                            } else {
                                z6 = z9;
                                videoSize = null;
                            }
                            z4 = z6;
                            random = random3;
                        } else {
                            boolean z10 = z7;
                            if (z10) {
                                document2 = s67Var.F0();
                                videoSize = s67.F1(s67Var.F0());
                                random = random3;
                                z4 = z10;
                            } else {
                                if (s67Var == null || !s67Var.F2()) {
                                    random = random3;
                                    if (i3 < 0 || i3 > arrayList.size() - 1) {
                                        i3 = Math.abs(random.nextInt()) % arrayList.size();
                                    }
                                    document2 = (TLRPC.Document) arrayList.get(i3);
                                } else {
                                    if (i3 < 0 || i3 > arrayList.size() - 1) {
                                        ArrayList arrayList3 = new ArrayList();
                                        int i8 = 0;
                                        while (i8 < arrayList.size()) {
                                            TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i8);
                                            if (document3 == null) {
                                                random2 = random3;
                                            } else {
                                                HashMap hashMap = this.L;
                                                random2 = random3;
                                                Boolean bool = hashMap != null ? (Boolean) hashMap.get(Long.valueOf(document3.id)) : null;
                                                if (bool != null && bool.booleanValue()) {
                                                    arrayList3.add(Integer.valueOf(i8));
                                                }
                                            }
                                            i8++;
                                            random3 = random2;
                                        }
                                        random = random3;
                                        abs = arrayList3.isEmpty() ? Math.abs(random.nextInt()) % arrayList.size() : ((Integer) arrayList3.get(Math.abs(random.nextInt()) % arrayList3.size())).intValue();
                                    } else {
                                        abs = i3;
                                        random = random3;
                                    }
                                    document2 = (TLRPC.Document) arrayList.get(abs);
                                    i3 = abs;
                                }
                                z4 = z10;
                                videoSize = null;
                            }
                        }
                        if (document2 == null && videoSize == null) {
                            return false;
                        }
                        xw3 xw3Var = new xw3();
                        xw3Var.h = z4;
                        xw3Var.i = z8;
                        if (!z8) {
                            xw3Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            xw3Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        xw3Var.p = i;
                        xw3Var.q = document2;
                        xw3Var.m = z3;
                        ImageReceiver imageReceiver = xw3Var.r;
                        imageReceiver.u0 = true;
                        imageReceiver.t0 = z;
                        if (rha.o() > 1) {
                            boolean z11 = f21.a;
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        int i9 = i3;
                        HashMap hashMap2 = this.f;
                        boolean z12 = z4;
                        if (videoSize == null) {
                            int f3 = f();
                            Integer num = (Integer) hashMap2.get(Long.valueOf(document2.id));
                            int intValue = (num == null ? 0 : num.intValue()) + 1;
                            hashMap2.put(Long.valueOf(document2.id), Integer.valueOf(intValue));
                            ep5 b2 = ep5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(intValue);
                            sb.append("_");
                            imageReceiver.w1 = mk9.l(sb, xw3Var.p, "_");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(f3);
                            sb2.append("_");
                            sb2.append(f3);
                            sb2.append(z5 ? "_pcache" : "");
                            xw3Var.r.d0(b2, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.h1 = new ww3(this, xw3Var, z, s67Var);
                            if (imageReceiver.y() != null) {
                                imageReceiver.y().I(0, false, true);
                            }
                        } else {
                            int f4 = f();
                            if (i6 > 0) {
                                Integer num2 = (Integer) hashMap2.get(Long.valueOf(document2.id));
                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                hashMap2.put(Long.valueOf(document2.id), Integer.valueOf((intValue2 + 1) % 4));
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(intValue2);
                                sb3.append("_");
                                imageReceiver.w1 = mk9.l(sb3, xw3Var.p, "_");
                            }
                            xw3Var.q = document2;
                            ep5 d = ep5.d(videoSize, document2);
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(f4);
                            sb4.append("_");
                            sb4.append(f4);
                            sb4.append(z5 ? "_pcache" : "");
                            xw3Var.r.d0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.m0(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        imageReceiver.M(0);
                        if (imageReceiver.y() != null) {
                            if (xw3Var.h) {
                                imageReceiver.y().I(0, false, true);
                            }
                            imageReceiver.y().start();
                        }
                        arrayList2.add(xw3Var);
                        imageReceiver.I();
                        FrameLayout frameLayout = this.H;
                        imageReceiver.p0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z12 && aec.h(this.b).n != this.J) {
                            int i10 = this.r;
                            if (i10 != 0 && i10 != i && (ke3Var = this.E) != null) {
                                hm.r(ke3Var);
                                this.E.run();
                            }
                            this.r = i;
                            this.w = str;
                            long j3 = this.s;
                            ArrayList arrayList4 = this.y;
                            ArrayList arrayList5 = this.x;
                            if (j3 == 0) {
                                this.s = System.currentTimeMillis();
                                arrayList5.clear();
                                arrayList4.clear();
                                arrayList5.add(0L);
                                arrayList4.add(Integer.valueOf(i9));
                            } else {
                                arrayList5.add(Long.valueOf(System.currentTimeMillis() - this.s));
                                arrayList4.add(Integer.valueOf(i9));
                            }
                            ke3 ke3Var2 = this.E;
                            if (ke3Var2 != null) {
                                hm.r(ke3Var2);
                                this.E = null;
                            }
                            ke3 ke3Var3 = new ke3(this, (byte) 29);
                            this.E = ke3Var3;
                            hm.d3(ke3Var3, 500L);
                        }
                        if (!z2) {
                            return true;
                        }
                        ye7.t1(this.b).Q4(11, 0, this.J, this.K, str);
                        return true;
                    }
                    if (((xw3) arrayList2.get(i4)).p == i) {
                        i5++;
                        if (!z8 && (((xw3) arrayList2.get(i4)).r.y() == null || ((xw3) arrayList2.get(i4)).r.y().t())) {
                            return false;
                        }
                    }
                    if (((xw3) arrayList2.get(i4)).q != null && document != null && ((xw3) arrayList2.get(i4)).q.id == document.id) {
                        i6++;
                    }
                    i4++;
                }
            }
        }
        return false;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Integer E1;
        if (i == op7.y0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = op7.W4;
        long j = this.J;
        if (i != i3) {
            if (i == 2 && (E1 = ye7.t1(this.b).E1(j, this.K)) != null && E1.intValue() == 5) {
                zt4 zt4Var = this.F;
                if (zt4Var != null) {
                    hm.r(zt4Var);
                }
                this.F = null;
                return;
            }
            return;
        }
        if (this.a != null) {
            long longValue = ((Long) objArr[0]).longValue();
            TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = (TLRPC.TL_sendMessageEmojiInteraction) objArr[1];
            if (longValue == j && M.contains(tL_sendMessageEmojiInteraction.emoticon)) {
                int i4 = tL_sendMessageEmojiInteraction.msg_id;
                if (tL_sendMessageEmojiInteraction.interaction.data != null) {
                    try {
                        JSONArray jSONArray = new JSONObject(tL_sendMessageEmojiInteraction.interaction.data).getJSONArray("a");
                        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i5);
                            hm.d3(new vw3(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public final void e(Canvas canvas) {
        ArrayList arrayList;
        float f;
        float f2;
        float f3;
        ImageReceiver imageReceiver;
        s67 s67Var;
        if (this.G.isEmpty()) {
            return;
        }
        int i = 0;
        while (true) {
            int size = this.G.size();
            arrayList = this.G;
            if (i >= size) {
                break;
            }
            xw3 xw3Var = (xw3) arrayList.get(i);
            if (this.a != null) {
                xw3Var.c = false;
                int i2 = 0;
                while (true) {
                    if (i2 >= this.I.getChildCount()) {
                        f = 3.0f;
                        f2 = 2.0f;
                        f3 = 0.0f;
                        break;
                    }
                    View childAt = this.I.getChildAt(i2);
                    if (childAt instanceof bd2) {
                        bd2 bd2Var = (bd2) childAt;
                        s67Var = bd2Var.getMessageObject();
                        imageReceiver = bd2Var.getPhotoImage();
                    } else if (childAt instanceof dm1) {
                        dm1 dm1Var = (dm1) childAt;
                        s67Var = dm1Var.getMessageObject();
                        imageReceiver = dm1Var.getPhotoImage();
                    } else {
                        imageReceiver = null;
                        s67Var = null;
                    }
                    if (s67Var == null || s67Var.e1() != xw3Var.p) {
                        i2++;
                    } else {
                        xw3Var.c = true;
                        float x = childAt.getX() + this.I.getX();
                        float y = childAt.getY() + this.I.getY();
                        f3 = childAt.getY();
                        f = 3.0f;
                        float f4 = imageReceiver.N0;
                        xw3Var.d = f4;
                        f2 = 2.0f;
                        xw3Var.e = imageReceiver.O0;
                        if (xw3Var.i && (childAt instanceof bd2)) {
                            bd2 bd2Var2 = (bd2) childAt;
                            float f5 = (f() * hm.p) / 1.3f;
                            float f6 = f5 / 3.0f;
                            xw3Var.d = f6;
                            xw3Var.e = f6;
                            float f7 = f5 / 2.0f;
                            xw3Var.a = Utilities.i((bd2Var2.getTimeX() + x) - f7, hm.q.x - f5, 0.0f);
                            xw3Var.b = (bd2Var2.getTimeY() + y) - f7;
                        } else {
                            boolean z = xw3Var.h;
                            float f8 = x + imageReceiver.L0;
                            if (z) {
                                xw3Var.a = f8;
                                xw3Var.b = y + imageReceiver.M0;
                            } else {
                                float f9 = y + imageReceiver.M0;
                                float L = xw3Var.m ? ((-f4) * 2.0f) + hm.L(24.0f) + f8 : (-hm.L(24.0f)) + f8;
                                float f10 = f9 - imageReceiver.N0;
                                xw3Var.a = L;
                                xw3Var.b = f10;
                            }
                        }
                    }
                }
                if (!xw3Var.c || xw3Var.e + f3 < this.a.Q9 || f3 > this.I.getMeasuredHeight() - this.a.Za) {
                    xw3Var.n = true;
                }
                if (xw3Var.h) {
                    float f11 = xw3Var.e / f2;
                    boolean z2 = ((float) this.I.getMeasuredHeight()) - f3 <= f11;
                    boolean z3 = (f3 - this.a.Q9) + f11 <= 0.0f;
                    if (z2 || z3) {
                        xw3Var.n = true;
                    }
                }
                if (xw3Var.n) {
                    float f12 = xw3Var.o;
                    if (f12 != 1.0f) {
                        float i3 = Utilities.i(f12 + 0.10666667f, 1.0f, 0.0f);
                        xw3Var.o = i3;
                        xw3Var.r.setAlpha(1.0f - i3);
                        this.a.m1.invalidate();
                    }
                }
            } else {
                f = 3.0f;
                f2 = 2.0f;
                g(xw3Var);
            }
            boolean z4 = !xw3Var.l && xw3Var.n;
            if (!z4) {
                if (!xw3Var.h || xw3Var.i) {
                    ym ymVar = xw3Var.j;
                    if (ymVar != null) {
                        float f13 = xw3Var.a + xw3Var.f;
                        float f14 = xw3Var.b + xw3Var.g;
                        float f15 = xw3Var.d * f;
                        ymVar.e((int) f13, (int) f14, (int) (f13 + f15), (int) (f14 + f15));
                        xw3Var.j.b(canvas);
                    } else {
                        ImageReceiver imageReceiver2 = xw3Var.r;
                        float f16 = xw3Var.a + xw3Var.f;
                        float f17 = xw3Var.b + xw3Var.g;
                        float f18 = xw3Var.d * f;
                        imageReceiver2.i0(f16, f17, f18, f18);
                        if (xw3Var.m) {
                            xw3Var.r.h(canvas, null);
                        } else {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, xw3Var.r.r(), xw3Var.r.s());
                            xw3Var.r.h(canvas, null);
                            canvas.restore();
                        }
                    }
                } else {
                    float f19 = xw3Var.e;
                    float f20 = 1.49926f * f19;
                    float f21 = 0.0546875f * f20;
                    float f22 = (((f19 / f2) + xw3Var.b) - (f20 / f2)) - (0.00279f * f20);
                    boolean z5 = xw3Var.m;
                    ImageReceiver imageReceiver3 = xw3Var.r;
                    float f23 = xw3Var.a;
                    if (z5) {
                        imageReceiver3.i0(((f23 + xw3Var.d) - f20) + f21, f22, f20, f20);
                    } else {
                        imageReceiver3.i0(f23 - f21, f22, f20, f20);
                    }
                    if (xw3Var.m) {
                        xw3Var.r.h(canvas, null);
                    } else {
                        canvas.save();
                        canvas.scale(-1.0f, 1.0f, xw3Var.r.r(), xw3Var.r.s());
                        xw3Var.r.h(canvas, null);
                        canvas.restore();
                    }
                }
            }
            ym ymVar2 = xw3Var.j;
            boolean c = ymVar2 != null ? ymVar2.c() : xw3Var.l && xw3Var.r.y() != null && xw3Var.r.y().b0 >= xw3Var.r.y().e[0] + (-2);
            if (xw3Var.o == 1.0f || c || z4) {
                xw3 xw3Var2 = (xw3) this.G.remove(i);
                if (xw3Var.h && xw3Var.r.y() != null) {
                    xw3Var2.r.y().I(0, true, true);
                }
                xw3Var2.r.K();
                ym ymVar3 = xw3Var2.j;
                if (ymVar3 != null) {
                    ymVar3.d(this.H);
                }
                i--;
            } else if (xw3Var.r.y() != null && xw3Var.r.y().l0) {
                xw3Var.l = true;
            } else if (xw3Var.r.y() != null && !xw3Var.r.y().l0) {
                xw3Var.r.y().I(0, true, false);
                xw3Var.r.y().start();
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            h();
        }
        this.H.invalidate();
    }

    public final void i() {
        this.n = true;
        b();
        op7.f(this.b).b(this, op7.y0);
        op7.f(this.b).b(this, op7.W4);
        op7.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G;
            if (i >= arrayList.size()) {
                return;
            }
            ((xw3) arrayList.get(i)).r.I();
            if (((xw3) arrayList.get(i)).j != null) {
                ((xw3) arrayList.get(i)).j.f(this.H);
            }
            i++;
        }
    }

    public final void j() {
        int i = 0;
        this.n = false;
        op7.f(this.b).n(this, op7.y0);
        op7.f(this.b).n(this, op7.W4);
        op7.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.G;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            }
            ((xw3) arrayList.get(i)).r.K();
            if (((xw3) arrayList.get(i)).j != null) {
                ((xw3) arrayList.get(i)).j.d(this.H);
            }
            i++;
        }
    }

    public final void k(bd2 bd2Var, zv1 zv1Var, boolean z) {
        if (zv1Var.x() || bd2Var.getMessageObject() == null || bd2Var.getMessageObject().e1() < 0) {
            return;
        }
        if (bd2Var.getMessageObject().V3() || zv1Var.f != null) {
            boolean z2 = false;
            boolean n = n(bd2Var, -1, z, false);
            if (z && n) {
                String V1 = bd2Var.getMessageObject().V1();
                if (!py3.a(V1) && !"🍑".equals(V1) && !"⚰".equals(V1) && !bd2Var.getMessageObject().V3() && !bd2Var.getMessageObject().F2()) {
                    try {
                        bd2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            if (bd2Var.getMessageObject().V3() || bd2Var.getEffect() != null || (!z && bd2Var.getMessageObject().o != null)) {
                bd2Var.getMessageObject().R = false;
                bd2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                zv1Var.getMessagesStorage().Z1(this.J, bd2Var.getMessageObject().k);
                return;
            }
            Integer E1 = ye7.t1(this.b).E1(this.J, this.K);
            if ((E1 == null || E1.intValue() != 5) && this.F == null && n) {
                v31 v31Var = v31.x;
                if ((v31Var == null || !v31Var.m) && rha.Z0 > 0 && aec.h(this.b).e() != zv1Var.f.id) {
                    rha.Z0--;
                    a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", rha.Z0).apply();
                    i6b i6bVar = new i6b(zv1Var.getParentActivity(), null, 1, -1, bd2Var.getMessageObject().F2() ? bd2Var.getMessageObject().F0() : iu6.d0(this.b).V(bd2Var.getMessageObject().V1()), zv1Var.getResourceProvider());
                    i6bVar.c.setVisibility(8);
                    i6bVar.b.setText(uw3.m(hm.S2(nd6.a0("EmojiInteractionTapHint", null, 2131751110, zv1Var.f.first_name)), i6bVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                    i6bVar.b.setTypeface(null);
                    i6bVar.b.setMaxLines(3);
                    i6bVar.b.setSingleLine(false);
                    zt4 zt4Var = new zt4(this, v31.g(zv1Var, i6bVar, 2750), z2, (byte) 7);
                    this.F = zt4Var;
                    hm.d3(zt4Var, 1500L);
                }
            }
        }
    }

    public final void l(bd2 bd2Var) {
        ArrayList arrayList;
        s67 messageObject = bd2Var.getMessageObject();
        if (messageObject.V3()) {
            return;
        }
        String V1 = messageObject.V1();
        if (V1 == null) {
            V1 = messageObject.k.message;
        }
        String p = p(V1);
        if (!M.contains(p) || (arrayList = (ArrayList) this.e.get(p)) == null || arrayList.isEmpty()) {
            return;
        }
        int min = Math.min(1, arrayList.size());
        for (int i = 0; i < min; i++) {
            m((TLRPC.Document) arrayList.get(i));
        }
    }

    public final void m(TLRPC.Document document) {
        if (document != null) {
            HashMap hashMap = this.L;
            if (hashMap == null || !hashMap.containsKey(Long.valueOf(document.id))) {
                HashMap hashMap2 = this.L;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    this.L = hashMap2;
                }
                hashMap2.put(Long.valueOf(document.id), Boolean.TRUE);
                iu6.d0(this.b).n1(ep5.b(document), 2);
            }
        }
    }

    public final boolean n(bd2 bd2Var, int i, boolean z, boolean z2) {
        if (bd2Var == null || this.G.size() > 12) {
            return false;
        }
        s67 messageObject = bd2Var.getMessageObject();
        if (bd2Var.getEffect() == null && !bd2Var.getPhotoImage().E()) {
            return false;
        }
        String V1 = messageObject.V1();
        if (V1 == null) {
            V1 = messageObject.k.message;
        }
        if (bd2Var.getEffect() == null && V1 == null) {
            return false;
        }
        float f = bd2Var.getPhotoImage().O0;
        float f2 = bd2Var.getPhotoImage().N0;
        if (bd2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
            return d(p(V1), bd2Var.getMessageObject().e1(), bd2Var.getMessageObject().F0(), messageObject, i, z, z2, f2, f, bd2Var.getMessageObject().O3());
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, s67 s67Var) {
        zv1 zv1Var = this.a;
        if (zv1Var == null || ye7.t1(this.b).N3() || zv1Var.getParentActivity() == null) {
            return;
        }
        i6b i6bVar = new i6b(this.H.getContext(), null, 1, -1, s67Var.F0(), zv1Var.getResourceProvider());
        i6bVar.b.setText(tL_messages_stickerSet.set.title);
        i6bVar.c.setText(nd6.M0(2131746645, null));
        t31 t31Var = new t31(zv1Var.getResourceProvider(), zv1Var.getParentActivity(), true);
        i6bVar.setButton(t31Var);
        t31Var.b = new ye3(this, s67Var, (byte) 29);
        t31Var.e(nd6.M0(2131743183, null));
        v31 g = v31.g(zv1Var, i6bVar, 2750);
        g.b = s67Var.e1();
        g.j();
    }

    public void h() {
    }

    public void g(xw3 xw3Var) {
    }

    public yw3(int i, FrameLayout frameLayout) {
        this.H = frameLayout;
        this.b = i;
    }
}
