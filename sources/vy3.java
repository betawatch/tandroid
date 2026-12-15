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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class vy3 implements ov7 {
    public static final HashSet M = new HashSet();
    public static final HashSet N;
    public xf3 E;
    public ww4 F;
    public final FrameLayout H;
    public final es1 I;
    public final long J;
    public final long K;
    public HashMap L;
    public final gw1 a;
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

    public vy3(gw1 gw1Var, FrameLayout frameLayout, es1 es1Var, int i, long j, long j2) {
        this.a = gw1Var;
        this.H = frameLayout;
        this.I = es1Var;
        this.b = i;
        this.J = j;
        this.K = j2;
    }

    public static boolean a(yd2 yd2Var, float f, int i) {
        float s = yd2Var.getPhotoImage().s() + yd2Var.getY();
        return s > f && s < ((float) i);
    }

    public static int f() {
        float min;
        float f;
        if (bm.R1()) {
            min = bm.R0();
            f = 0.4f;
        } else {
            Point point = bm.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        return (int) ((((int) (min * f)) * 2.0f) / bm.p);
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
        TLRPC.TL_messages_stickerSet q0 = qy6.d0(this.b).q0("EmojiAnimations");
        this.c = q0;
        if (q0 == null) {
            q0 = qy6.d0(this.b).o0("EmojiAnimations");
            this.c = q0;
        }
        if (q0 == null) {
            qy6.d0(this.b).e1("EmojiAnimations", false, true);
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
            ((uy3) arrayList.get(i)).r.K();
            if (((uy3) arrayList.get(i)).j != null) {
                ((uy3) arrayList.get(i)).j.d(this.H);
            }
            i++;
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, bb7 bb7Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
        Random random;
        TLRPC.Document document2;
        boolean z4;
        TLRPC.VideoSize videoSize;
        int abs;
        Random random2;
        boolean z5;
        xf3 xf3Var;
        boolean z6;
        int i3 = i2;
        boolean z7 = bb7Var != null && bb7Var.X3();
        boolean z8 = (bb7Var == null || bb7Var.N0() == null) ? false : true;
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
                            e41 e41Var = e41.x;
                            if (e41Var != null && e41Var.b == bb7Var.f1()) {
                                return false;
                            }
                            TLRPC.InputStickerSet k1 = bb7.k1(bb7Var.k);
                            TLRPC.TL_messages_stickerSet q0 = k1.short_name != null ? qy6.d0(this.b).q0(k1.short_name) : null;
                            if (q0 == null) {
                                q0 = qy6.d0(this.b).p0(k1.id);
                            }
                            if (q0 != null) {
                                o(q0, bb7Var);
                                return false;
                            }
                            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                            tL_messages_getStickerSet.stickerset = k1;
                            ConnectionsManager.getInstance(this.b).sendRequest(tL_messages_getStickerSet, new km(this, bb7Var, b));
                            return false;
                        }
                        if (i5 >= 4) {
                            return false;
                        }
                        Random random3 = this.h;
                        if (z8) {
                            TLRPC.TL_availableEffect N0 = bb7Var.N0();
                            TLRPC.messages_AvailableEffects E0 = mj7.s1(this.b).E0();
                            if (E0 == null) {
                                return false;
                            }
                            boolean z9 = z7;
                            long j = N0.effect_animation_id;
                            if (j == 0) {
                                j = N0.effect_sticker_id;
                            }
                            int i7 = 0;
                            while (true) {
                                if (i7 >= E0.documents.size()) {
                                    document2 = null;
                                    break;
                                }
                                document2 = E0.documents.get(i7);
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
                            if (N0.effect_sticker_id != 0) {
                                videoSize = bb7.G1(document2);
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
                                document2 = bb7Var.F0();
                                videoSize = bb7.G1(bb7Var.F0());
                                random = random3;
                                z4 = z10;
                            } else {
                                if (bb7Var == null || !bb7Var.H2()) {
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
                        uy3 uy3Var = new uy3();
                        uy3Var.h = z4;
                        uy3Var.i = z8;
                        if (!z8) {
                            uy3Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            uy3Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        uy3Var.p = i;
                        uy3Var.q = document2;
                        uy3Var.m = z3;
                        ImageReceiver imageReceiver = uy3Var.r;
                        imageReceiver.u0 = true;
                        imageReceiver.t0 = z;
                        if (hoa.o() > 1) {
                            boolean z11 = o21.a;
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
                            tt5 b2 = tt5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(intValue);
                            sb.append("_");
                            imageReceiver.w1 = qs9.k(sb, uy3Var.p, "_");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(f3);
                            sb2.append("_");
                            sb2.append(f3);
                            sb2.append(z5 ? "_pcache" : "");
                            uy3Var.r.d0(b2, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.h1 = new ty3(this, uy3Var, z, bb7Var);
                            if (imageReceiver.y() != null) {
                                imageReceiver.y().J(0, false, true);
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
                                imageReceiver.w1 = qs9.k(sb3, uy3Var.p, "_");
                            }
                            uy3Var.q = document2;
                            tt5 d = tt5.d(videoSize, document2);
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(f4);
                            sb4.append("_");
                            sb4.append(f4);
                            sb4.append(z5 ? "_pcache" : "");
                            uy3Var.r.d0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.m0(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        imageReceiver.M(0);
                        if (imageReceiver.y() != null) {
                            if (uy3Var.h) {
                                imageReceiver.y().J(0, false, true);
                            }
                            imageReceiver.y().start();
                        }
                        arrayList2.add(uy3Var);
                        imageReceiver.I();
                        FrameLayout frameLayout = this.H;
                        imageReceiver.p0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z12 && glc.h(this.b).n != this.J) {
                            int i10 = this.r;
                            if (i10 != 0 && i10 != i && (xf3Var = this.E) != null) {
                                bm.r(xf3Var);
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
                            xf3 xf3Var2 = this.E;
                            if (xf3Var2 != null) {
                                bm.r(xf3Var2);
                                this.E = null;
                            }
                            xf3 xf3Var3 = new xf3(this, (byte) 29);
                            this.E = xf3Var3;
                            bm.g3(xf3Var3, 500L);
                        }
                        if (!z2) {
                            return true;
                        }
                        mj7.s1(this.b).Q4(11, 0, this.J, this.K, str);
                        return true;
                    }
                    if (((uy3) arrayList2.get(i4)).p == i) {
                        i5++;
                        if (!z8 && (((uy3) arrayList2.get(i4)).r.y() == null || ((uy3) arrayList2.get(i4)).r.y().u())) {
                            return false;
                        }
                    }
                    if (((uy3) arrayList2.get(i4)).q != null && document != null && ((uy3) arrayList2.get(i4)).q.id == document.id) {
                        i6++;
                    }
                    i4++;
                }
            }
        }
        return false;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Integer D1;
        if (i == sv7.A0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = sv7.Y4;
        long j = this.J;
        if (i != i3) {
            if (i == 2 && (D1 = mj7.s1(this.b).D1(j, this.K)) != null && D1.intValue() == 5) {
                ww4 ww4Var = this.F;
                if (ww4Var != null) {
                    bm.r(ww4Var);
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
                            bm.g3(new sy3(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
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
        bb7 bb7Var;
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
            uy3 uy3Var = (uy3) arrayList.get(i);
            if (this.a != null) {
                uy3Var.c = false;
                int i2 = 0;
                while (true) {
                    if (i2 >= this.I.getChildCount()) {
                        f = 3.0f;
                        f2 = 2.0f;
                        f3 = 0.0f;
                        break;
                    }
                    View childAt = this.I.getChildAt(i2);
                    if (childAt instanceof yd2) {
                        yd2 yd2Var = (yd2) childAt;
                        bb7Var = yd2Var.getMessageObject();
                        imageReceiver = yd2Var.getPhotoImage();
                    } else if (childAt instanceof lm1) {
                        lm1 lm1Var = (lm1) childAt;
                        bb7Var = lm1Var.getMessageObject();
                        imageReceiver = lm1Var.getPhotoImage();
                    } else {
                        imageReceiver = null;
                        bb7Var = null;
                    }
                    if (bb7Var == null || bb7Var.f1() != uy3Var.p) {
                        i2++;
                    } else {
                        uy3Var.c = true;
                        float x = childAt.getX() + this.I.getX();
                        float y = childAt.getY() + this.I.getY();
                        f3 = childAt.getY();
                        f = 3.0f;
                        float f4 = imageReceiver.N0;
                        uy3Var.d = f4;
                        f2 = 2.0f;
                        uy3Var.e = imageReceiver.O0;
                        if (uy3Var.i && (childAt instanceof yd2)) {
                            yd2 yd2Var2 = (yd2) childAt;
                            float f5 = (f() * bm.p) / 1.3f;
                            float f6 = f5 / 3.0f;
                            uy3Var.d = f6;
                            uy3Var.e = f6;
                            float f7 = f5 / 2.0f;
                            uy3Var.a = Utilities.i((yd2Var2.getTimeX() + x) - f7, bm.q.x - f5, 0.0f);
                            uy3Var.b = (yd2Var2.getTimeY() + y) - f7;
                        } else {
                            boolean z = uy3Var.h;
                            float f8 = x + imageReceiver.L0;
                            if (z) {
                                uy3Var.a = f8;
                                uy3Var.b = y + imageReceiver.M0;
                            } else {
                                float f9 = y + imageReceiver.M0;
                                float M2 = uy3Var.m ? ((-f4) * 2.0f) + bm.M(24.0f) + f8 : (-bm.M(24.0f)) + f8;
                                float f10 = f9 - imageReceiver.N0;
                                uy3Var.a = M2;
                                uy3Var.b = f10;
                            }
                        }
                    }
                }
                if (!uy3Var.c || uy3Var.e + f3 < this.a.R9 || f3 > this.I.getMeasuredHeight() - this.a.db) {
                    uy3Var.n = true;
                }
                if (uy3Var.h) {
                    float f11 = uy3Var.e / f2;
                    boolean z2 = ((float) this.I.getMeasuredHeight()) - f3 <= f11;
                    boolean z3 = (f3 - this.a.R9) + f11 <= 0.0f;
                    if (z2 || z3) {
                        uy3Var.n = true;
                    }
                }
                if (uy3Var.n) {
                    float f12 = uy3Var.o;
                    if (f12 != 1.0f) {
                        float i3 = Utilities.i(f12 + 0.10666667f, 1.0f, 0.0f);
                        uy3Var.o = i3;
                        uy3Var.r.setAlpha(1.0f - i3);
                        this.a.m1.invalidate();
                    }
                }
            } else {
                f = 3.0f;
                f2 = 2.0f;
                g(uy3Var);
            }
            boolean z4 = !uy3Var.l && uy3Var.n;
            if (!z4) {
                if (!uy3Var.h || uy3Var.i) {
                    sm smVar = uy3Var.j;
                    if (smVar != null) {
                        float f13 = uy3Var.a + uy3Var.f;
                        float f14 = uy3Var.b + uy3Var.g;
                        float f15 = uy3Var.d * f;
                        smVar.e((int) f13, (int) f14, (int) (f13 + f15), (int) (f14 + f15));
                        uy3Var.j.b(canvas);
                    } else {
                        ImageReceiver imageReceiver2 = uy3Var.r;
                        float f16 = uy3Var.a + uy3Var.f;
                        float f17 = uy3Var.b + uy3Var.g;
                        float f18 = uy3Var.d * f;
                        imageReceiver2.i0(f16, f17, f18, f18);
                        if (uy3Var.m) {
                            uy3Var.r.h(canvas, null);
                        } else {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, uy3Var.r.r(), uy3Var.r.s());
                            uy3Var.r.h(canvas, null);
                            canvas.restore();
                        }
                    }
                } else {
                    float f19 = uy3Var.e;
                    float f20 = 1.49926f * f19;
                    float f21 = 0.0546875f * f20;
                    float f22 = (((f19 / f2) + uy3Var.b) - (f20 / f2)) - (0.00279f * f20);
                    boolean z5 = uy3Var.m;
                    ImageReceiver imageReceiver3 = uy3Var.r;
                    float f23 = uy3Var.a;
                    if (z5) {
                        imageReceiver3.i0(((f23 + uy3Var.d) - f20) + f21, f22, f20, f20);
                    } else {
                        imageReceiver3.i0(f23 - f21, f22, f20, f20);
                    }
                    if (uy3Var.m) {
                        uy3Var.r.h(canvas, null);
                    } else {
                        canvas.save();
                        canvas.scale(-1.0f, 1.0f, uy3Var.r.r(), uy3Var.r.s());
                        uy3Var.r.h(canvas, null);
                        canvas.restore();
                    }
                }
            }
            sm smVar2 = uy3Var.j;
            boolean c = smVar2 != null ? smVar2.c() : uy3Var.l && uy3Var.r.y() != null && uy3Var.r.y().b0 >= uy3Var.r.y().e[0] + (-2);
            if (uy3Var.o == 1.0f || c || z4) {
                uy3 uy3Var2 = (uy3) this.G.remove(i);
                if (uy3Var.h && uy3Var.r.y() != null) {
                    uy3Var2.r.y().J(0, true, true);
                }
                uy3Var2.r.K();
                sm smVar3 = uy3Var2.j;
                if (smVar3 != null) {
                    smVar3.d(this.H);
                }
                i--;
            } else if (uy3Var.r.y() != null && uy3Var.r.y().l0) {
                uy3Var.l = true;
            } else if (uy3Var.r.y() != null && !uy3Var.r.y().l0) {
                uy3Var.r.y().J(0, true, false);
                uy3Var.r.y().start();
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
        sv7.f(this.b).b(this, sv7.A0);
        sv7.f(this.b).b(this, sv7.Y4);
        sv7.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G;
            if (i >= arrayList.size()) {
                return;
            }
            ((uy3) arrayList.get(i)).r.I();
            if (((uy3) arrayList.get(i)).j != null) {
                ((uy3) arrayList.get(i)).j.f(this.H);
            }
            i++;
        }
    }

    public final void j() {
        int i = 0;
        this.n = false;
        sv7.f(this.b).n(this, sv7.A0);
        sv7.f(this.b).n(this, sv7.Y4);
        sv7.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.G;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            }
            ((uy3) arrayList.get(i)).r.K();
            if (((uy3) arrayList.get(i)).j != null) {
                ((uy3) arrayList.get(i)).j.d(this.H);
            }
            i++;
        }
    }

    public final void k(yd2 yd2Var, gw1 gw1Var, boolean z) {
        if (gw1Var.z() || yd2Var.getMessageObject() == null || yd2Var.getMessageObject().f1() < 0) {
            return;
        }
        if (yd2Var.getMessageObject().X3() || gw1Var.f != null) {
            boolean z2 = false;
            boolean n = n(yd2Var, -1, z, false);
            if (z && n) {
                String W1 = yd2Var.getMessageObject().W1();
                if (!l04.a(W1) && !"🍑".equals(W1) && !"⚰".equals(W1) && !yd2Var.getMessageObject().X3() && !yd2Var.getMessageObject().H2()) {
                    try {
                        yd2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            if (yd2Var.getMessageObject().X3() || yd2Var.getEffect() != null || (!z && yd2Var.getMessageObject().o != null)) {
                yd2Var.getMessageObject().R = false;
                yd2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                gw1Var.getMessagesStorage().c2(this.J, yd2Var.getMessageObject().k);
                return;
            }
            Integer D1 = mj7.s1(this.b).D1(this.J, this.K);
            if ((D1 == null || D1.intValue() != 5) && this.F == null && n) {
                e41 e41Var = e41.x;
                if ((e41Var == null || !e41Var.m) && hoa.Z0 > 0 && glc.h(this.b).e() != gw1Var.f.id) {
                    hoa.Z0--;
                    a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", hoa.Z0).apply();
                    kdb kdbVar = new kdb(gw1Var.getParentActivity(), null, 1, -1, yd2Var.getMessageObject().H2() ? yd2Var.getMessageObject().F0() : qy6.d0(this.b).V(yd2Var.getMessageObject().W1()), gw1Var.getResourceProvider());
                    kdbVar.c.setVisibility(8);
                    kdbVar.b.setText(ry3.m(bm.V2(ii6.a0("EmojiInteractionTapHint", null, 2131751136, gw1Var.f.first_name)), kdbVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                    kdbVar.b.setTypeface(null);
                    kdbVar.b.setMaxLines(3);
                    kdbVar.b.setSingleLine(false);
                    ww4 ww4Var = new ww4(this, e41.g(gw1Var, kdbVar, 2750), z2, (byte) 7);
                    this.F = ww4Var;
                    bm.g3(ww4Var, 1500L);
                }
            }
        }
    }

    public final void l(yd2 yd2Var) {
        ArrayList arrayList;
        bb7 messageObject = yd2Var.getMessageObject();
        if (messageObject.X3()) {
            return;
        }
        String W1 = messageObject.W1();
        if (W1 == null) {
            W1 = messageObject.k.message;
        }
        String p = p(W1);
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
                qy6.d0(this.b).n1(tt5.b(document), 2);
            }
        }
    }

    public final boolean n(yd2 yd2Var, int i, boolean z, boolean z2) {
        if (yd2Var == null || this.G.size() > 12) {
            return false;
        }
        bb7 messageObject = yd2Var.getMessageObject();
        if (yd2Var.getEffect() == null && !yd2Var.getPhotoImage().E()) {
            return false;
        }
        String W1 = messageObject.W1();
        if (W1 == null) {
            W1 = messageObject.k.message;
        }
        if (yd2Var.getEffect() == null && W1 == null) {
            return false;
        }
        float f = yd2Var.getPhotoImage().O0;
        float f2 = yd2Var.getPhotoImage().N0;
        if (yd2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
            return d(p(W1), yd2Var.getMessageObject().f1(), yd2Var.getMessageObject().F0(), messageObject, i, z, z2, f2, f, yd2Var.getMessageObject().Q3());
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, bb7 bb7Var) {
        gw1 gw1Var = this.a;
        if (gw1Var == null || mj7.s1(this.b).N3() || gw1Var.getParentActivity() == null) {
            return;
        }
        kdb kdbVar = new kdb(this.H.getContext(), null, 1, -1, bb7Var.F0(), gw1Var.getResourceProvider());
        kdbVar.b.setText(tL_messages_stickerSet.set.title);
        kdbVar.c.setText(ii6.M0(2131746592, null));
        c41 c41Var = new c41(gw1Var.getResourceProvider(), gw1Var.getParentActivity(), true);
        kdbVar.setButton(c41Var);
        c41Var.b = new vj3(this, bb7Var, (byte) 26);
        c41Var.e(ii6.M0(2131743118, null));
        e41 g = e41.g(gw1Var, kdbVar, 2750);
        g.b = bb7Var.f1();
        g.j();
    }

    public void g(uy3 uy3Var) {
    }

    public void h() {
    }

    public vy3(int i, FrameLayout frameLayout) {
        this.H = frameLayout;
        this.b = i;
    }
}
