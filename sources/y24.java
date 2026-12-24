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
import org.telegram.tlgen.TLMethod_messages_getStickerSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class y24 implements f38 {
    public static final HashSet P = new HashSet();
    public static final HashSet Q;
    public j24 H;
    public f25 I;
    public final FrameLayout K;
    public final vt1 L;
    public final long M;
    public final long N;
    public HashMap O;
    public final yx1 a;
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
    public final ArrayList J = new ArrayList();

    static {
        HashSet hashSet = new HashSet();
        Q = hashSet;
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

    public y24(yx1 yx1Var, FrameLayout frameLayout, vt1 vt1Var, int i, long j, long j2) {
        this.a = yx1Var;
        this.K = frameLayout;
        this.L = vt1Var;
        this.b = i;
        this.M = j;
        this.N = j2;
    }

    public static boolean a(eg2 eg2Var, float f, int i) {
        float r = eg2Var.getPhotoImage().r() + eg2Var.getY();
        return r > f && r < ((float) i);
    }

    public static int f() {
        float min;
        float f;
        if (cn.S1()) {
            min = cn.S0();
            f = 0.4f;
        } else {
            Point point = cn.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        return (int) ((((int) (min * f)) * 2.0f) / cn.p);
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
        TLRPC.TL_messages_stickerSet r0 = x57.e0(this.b).r0("EmojiAnimations");
        this.c = r0;
        if (r0 == null) {
            r0 = x57.e0(this.b).p0("EmojiAnimations");
            this.c = r0;
        }
        if (r0 == null) {
            x57.e0(this.b).f1("EmojiAnimations", false, true);
        }
        if (this.c != null) {
            HashMap hashMap = new HashMap();
            for (int i = 0; i < this.c.documents.size(); i++) {
                hashMap.put(Long.valueOf(this.c.documents.get(i).id), this.c.documents.get(i));
            }
            for (int i2 = 0; i2 < this.c.packs.size(); i2++) {
                TLRPC.TL_stickerPack tL_stickerPack = this.c.packs.get(i2);
                if (!Q.contains(tL_stickerPack.emoticon) && tL_stickerPack.documents.size() > 0) {
                    String str = tL_stickerPack.emoticon;
                    HashSet hashSet = P;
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
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            }
            ((x24) arrayList.get(i)).r.J();
            if (((x24) arrayList.get(i)).j != null) {
                ((x24) arrayList.get(i)).j.d(this.K);
            }
            i++;
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, fi7 fi7Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
        Random random;
        long j;
        TLRPC.Document document2;
        int abs;
        TLRPC.VideoSize J1;
        boolean z4;
        j24 j24Var;
        int i3 = i2;
        boolean z5 = fi7Var != null && fi7Var.h4();
        boolean z6 = (fi7Var == null || fi7Var.Q0() == null) ? false : true;
        if (z6 || z5 || P.contains(str)) {
            ArrayList arrayList = (ArrayList) this.e.get(str);
            if (z6 || ((arrayList != null && !arrayList.isEmpty()) || z5)) {
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    ArrayList arrayList2 = this.J;
                    if (i4 >= arrayList2.size()) {
                        if (z && z5 && i5 > 0) {
                            w51 w51Var = w51.x;
                            if (w51Var != null && w51Var.b == fi7Var.i1()) {
                                return false;
                            }
                            TLRPC.InputStickerSet n1 = fi7.n1(fi7Var.k);
                            TLRPC.TL_messages_stickerSet r0 = n1.short_name != null ? x57.e0(this.b).r0(n1.short_name) : null;
                            if (r0 == null) {
                                r0 = x57.e0(this.b).q0(n1.id);
                            }
                            if (r0 != null) {
                                o(r0, fi7Var);
                                return false;
                            }
                            TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
                            tLMethod_messages_getStickerSet.stickerset = n1;
                            ConnectionsManager.getInstance(this.b).sendRequest(tLMethod_messages_getStickerSet, new ln(this, fi7Var, (byte) 29));
                            return false;
                        }
                        if (i5 >= 4) {
                            return false;
                        }
                        Random random2 = this.h;
                        if (z6) {
                            TLRPC.TL_availableEffect Q0 = fi7Var.Q0();
                            TLRPC.messages_AvailableEffects F0 = pq7.v1(this.b).F0();
                            if (F0 == null) {
                                return false;
                            }
                            j = 0;
                            long j2 = Q0.effect_animation_id;
                            if (j2 == 0) {
                                j2 = Q0.effect_sticker_id;
                            }
                            random = random2;
                            int i7 = 0;
                            while (true) {
                                if (i7 >= F0.documents.size()) {
                                    document2 = null;
                                    break;
                                }
                                document2 = F0.documents.get(i7);
                                long j3 = j2;
                                if (document2 != null && document2.id == j3) {
                                    break;
                                }
                                i7++;
                                j2 = j3;
                            }
                            if (document2 == null) {
                                return false;
                            }
                            if (Q0.effect_sticker_id != 0) {
                                J1 = fi7.J1(document2);
                                z5 = J1 != null;
                            }
                            J1 = null;
                        } else {
                            random = random2;
                            j = 0;
                            if (z5) {
                                document2 = fi7Var.I0();
                                J1 = fi7.J1(fi7Var.I0());
                            } else {
                                if (fi7Var == null || !fi7Var.P2()) {
                                    if (i3 < 0 || i3 > arrayList.size() - 1) {
                                        i3 = Math.abs(random.nextInt()) % arrayList.size();
                                    }
                                    document2 = (TLRPC.Document) arrayList.get(i3);
                                } else {
                                    if (i3 < 0 || i3 > arrayList.size() - 1) {
                                        ArrayList arrayList3 = new ArrayList();
                                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                            TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i8);
                                            if (document3 != null) {
                                                HashMap hashMap = this.O;
                                                Boolean bool = hashMap != null ? (Boolean) hashMap.get(Long.valueOf(document3.id)) : null;
                                                if (bool != null && bool.booleanValue()) {
                                                    arrayList3.add(Integer.valueOf(i8));
                                                }
                                            }
                                        }
                                        abs = arrayList3.isEmpty() ? Math.abs(random.nextInt()) % arrayList.size() : ((Integer) arrayList3.get(Math.abs(random.nextInt()) % arrayList3.size())).intValue();
                                    } else {
                                        abs = i3;
                                    }
                                    document2 = (TLRPC.Document) arrayList.get(abs);
                                    i3 = abs;
                                }
                                J1 = null;
                            }
                        }
                        if (document2 == null && J1 == null) {
                            return false;
                        }
                        x24 x24Var = new x24();
                        x24Var.h = z5;
                        x24Var.i = z6;
                        if (!z6) {
                            x24Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            x24Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        x24Var.p = i;
                        x24Var.q = document2;
                        x24Var.m = z3;
                        ImageReceiver imageReceiver = x24Var.r;
                        imageReceiver.x0 = true;
                        imageReceiver.w0 = z;
                        if (yxa.o() > 1) {
                            boolean z7 = g41.a;
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        int i9 = i3;
                        HashMap hashMap2 = this.f;
                        boolean z8 = z5;
                        if (J1 == null) {
                            int f3 = f();
                            boolean z9 = z4;
                            Integer num = (Integer) hashMap2.get(Long.valueOf(document2.id));
                            int intValue = (num == null ? 0 : num.intValue()) + 1;
                            hashMap2.put(Long.valueOf(document2.id), Integer.valueOf(intValue));
                            xz5 b = xz5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(intValue);
                            sb.append("_");
                            imageReceiver.y1 = xyb.i(sb, x24Var.p, "_");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(f3);
                            sb2.append("_");
                            sb2.append(f3);
                            sb2.append(z9 ? "_pcache" : "");
                            x24Var.r.c0(b, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.k1 = new w24(this, x24Var, z, fi7Var);
                            if (imageReceiver.x() != null) {
                                imageReceiver.x().J(0, false, true);
                            }
                        } else {
                            boolean z10 = z4;
                            int f4 = f();
                            if (i6 > 0) {
                                Integer num2 = (Integer) hashMap2.get(Long.valueOf(document2.id));
                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                hashMap2.put(Long.valueOf(document2.id), Integer.valueOf((intValue2 + 1) % 4));
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(intValue2);
                                sb3.append("_");
                                imageReceiver.y1 = xyb.i(sb3, x24Var.p, "_");
                            }
                            x24Var.q = document2;
                            xz5 d = xz5.d(J1, document2);
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(f4);
                            sb4.append("_");
                            sb4.append(f4);
                            sb4.append(z10 ? "_pcache" : "");
                            x24Var.r.c0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.l0(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        imageReceiver.L(0);
                        if (imageReceiver.x() != null) {
                            if (x24Var.h) {
                                imageReceiver.x().J(0, false, true);
                            }
                            imageReceiver.x().start();
                        }
                        arrayList2.add(x24Var);
                        imageReceiver.H();
                        FrameLayout frameLayout = this.K;
                        imageReceiver.o0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z8 && hwc.h(this.b).n != this.M) {
                            int i10 = this.r;
                            if (i10 != 0 && i10 != i && (j24Var = this.H) != null) {
                                cn.r(j24Var);
                                this.H.run();
                            }
                            this.r = i;
                            this.w = str;
                            long j4 = this.s;
                            ArrayList arrayList4 = this.y;
                            ArrayList arrayList5 = this.x;
                            if (j4 == j) {
                                this.s = System.currentTimeMillis();
                                arrayList5.clear();
                                arrayList4.clear();
                                arrayList5.add(Long.valueOf(j));
                                arrayList4.add(Integer.valueOf(i9));
                            } else {
                                arrayList5.add(Long.valueOf(System.currentTimeMillis() - this.s));
                                arrayList4.add(Integer.valueOf(i9));
                            }
                            j24 j24Var2 = this.H;
                            if (j24Var2 != null) {
                                cn.r(j24Var2);
                                this.H = null;
                            }
                            j24 j24Var3 = new j24((Object) this, (byte) 2);
                            this.H = j24Var3;
                            cn.h3(j24Var3, 500L);
                        }
                        if (!z2) {
                            return true;
                        }
                        pq7.v1(this.b).U4(11, 0, this.M, this.N, str);
                        return true;
                    }
                    if (((x24) arrayList2.get(i4)).p == i) {
                        i5++;
                        if (!z6 && (((x24) arrayList2.get(i4)).r.x() == null || ((x24) arrayList2.get(i4)).r.x().u())) {
                            return false;
                        }
                    }
                    if (((x24) arrayList2.get(i4)).q != null && document != null && ((x24) arrayList2.get(i4)).q.id == document.id) {
                        i6++;
                    }
                    i4++;
                }
            }
        }
        return false;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Integer G1;
        if (i == j38.A0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = j38.c5;
        long j = this.M;
        if (i != i3) {
            if (i == 2 && (G1 = pq7.v1(this.b).G1(j, this.N)) != null && G1.intValue() == 5) {
                f25 f25Var = this.I;
                if (f25Var != null) {
                    cn.r(f25Var);
                }
                this.I = null;
                return;
            }
            return;
        }
        if (this.a != null) {
            long longValue = ((Long) objArr[0]).longValue();
            TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = (TLRPC.TL_sendMessageEmojiInteraction) objArr[1];
            if (longValue == j && P.contains(tL_sendMessageEmojiInteraction.emoticon)) {
                int i4 = tL_sendMessageEmojiInteraction.msg_id;
                if (tL_sendMessageEmojiInteraction.interaction.data != null) {
                    try {
                        JSONArray jSONArray = new JSONObject(tL_sendMessageEmojiInteraction.interaction.data).getJSONArray("a");
                        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i5);
                            cn.h3(new v24(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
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
        fi7 fi7Var;
        ImageReceiver imageReceiver;
        if (this.J.isEmpty()) {
            return;
        }
        int i = 0;
        while (true) {
            int size = this.J.size();
            arrayList = this.J;
            if (i >= size) {
                break;
            }
            x24 x24Var = (x24) arrayList.get(i);
            if (this.a != null) {
                x24Var.c = false;
                int i2 = 0;
                while (true) {
                    if (i2 >= this.L.getChildCount()) {
                        f = 3.0f;
                        f2 = 0.0f;
                        break;
                    }
                    View childAt = this.L.getChildAt(i2);
                    if (childAt instanceof eg2) {
                        eg2 eg2Var = (eg2) childAt;
                        fi7Var = eg2Var.getMessageObject();
                        imageReceiver = eg2Var.getPhotoImage();
                    } else if (childAt instanceof fo1) {
                        fo1 fo1Var = (fo1) childAt;
                        fi7Var = fo1Var.getMessageObject();
                        imageReceiver = fo1Var.getPhotoImage();
                    } else {
                        fi7Var = null;
                        imageReceiver = null;
                    }
                    if (fi7Var == null || fi7Var.i1() != x24Var.p) {
                        i2++;
                    } else {
                        x24Var.c = true;
                        float x = childAt.getX() + this.L.getX();
                        float y = childAt.getY() + this.L.getY();
                        f2 = childAt.getY();
                        float f3 = imageReceiver.Q0;
                        x24Var.d = f3;
                        f = 3.0f;
                        x24Var.e = imageReceiver.R0;
                        if (x24Var.i && (childAt instanceof eg2)) {
                            eg2 eg2Var2 = (eg2) childAt;
                            float f4 = (f() * cn.p) / 1.3f;
                            float f5 = f4 / 3.0f;
                            x24Var.d = f5;
                            x24Var.e = f5;
                            float timeX = eg2Var2.getTimeX() + x;
                            float f6 = f4 / 2.0f;
                            x24Var.a = Utilities.i(timeX - f6, cn.q.x - f4, 0.0f);
                            x24Var.b = (eg2Var2.getTimeY() + y) - f6;
                        } else {
                            boolean z = x24Var.h;
                            float f7 = x + imageReceiver.O0;
                            if (z) {
                                x24Var.a = f7;
                                x24Var.b = y + imageReceiver.P0;
                            } else {
                                float f8 = y + imageReceiver.P0;
                                float M = x24Var.m ? ((-f3) * 2.0f) + cn.M(24.0f) + f7 : (-cn.M(24.0f)) + f7;
                                float f9 = f8 - imageReceiver.Q0;
                                x24Var.a = M;
                                x24Var.b = f9;
                            }
                        }
                    }
                }
                if (!x24Var.c || x24Var.e + f2 < this.a.X9 || f2 > this.L.getMeasuredHeight() - this.a.jb) {
                    x24Var.n = true;
                }
                if (x24Var.h) {
                    float f10 = x24Var.e / 2.0f;
                    boolean z2 = ((float) this.L.getMeasuredHeight()) - f2 <= f10;
                    boolean z3 = (f2 - this.a.X9) + f10 <= 0.0f;
                    if (z2 || z3) {
                        x24Var.n = true;
                    }
                }
                if (x24Var.n) {
                    float f11 = x24Var.o;
                    if (f11 != 1.0f) {
                        float i3 = Utilities.i(f11 + 0.10666667f, 1.0f, 0.0f);
                        x24Var.o = i3;
                        x24Var.r.setAlpha(1.0f - i3);
                        this.a.q1.invalidate();
                    }
                }
            } else {
                f = 3.0f;
                g(x24Var);
            }
            boolean z4 = !x24Var.l && x24Var.n;
            if (!z4) {
                if (!x24Var.h || x24Var.i) {
                    tn tnVar = x24Var.j;
                    if (tnVar != null) {
                        float f12 = x24Var.a + x24Var.f;
                        float f13 = x24Var.b + x24Var.g;
                        float f14 = x24Var.d * f;
                        tnVar.e((int) f12, (int) f13, (int) (f12 + f14), (int) (f13 + f14));
                        x24Var.j.b(canvas);
                    } else {
                        ImageReceiver imageReceiver2 = x24Var.r;
                        float f15 = x24Var.a + x24Var.f;
                        float f16 = x24Var.b + x24Var.g;
                        float f17 = x24Var.d * f;
                        imageReceiver2.h0(f15, f16, f17, f17);
                        if (x24Var.m) {
                            x24Var.r.g(canvas);
                        } else {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, x24Var.r.q(), x24Var.r.r());
                            x24Var.r.g(canvas);
                            canvas.restore();
                        }
                    }
                } else {
                    float f18 = x24Var.e;
                    float f19 = 1.49926f * f18;
                    float f20 = 0.0546875f * f19;
                    float f21 = (((f18 / 2.0f) + x24Var.b) - (f19 / 2.0f)) - (0.00279f * f19);
                    boolean z5 = x24Var.m;
                    ImageReceiver imageReceiver3 = x24Var.r;
                    float f22 = x24Var.a;
                    if (z5) {
                        imageReceiver3.h0(((f22 + x24Var.d) - f19) + f20, f21, f19, f19);
                    } else {
                        imageReceiver3.h0(f22 - f20, f21, f19, f19);
                    }
                    if (x24Var.m) {
                        x24Var.r.g(canvas);
                    } else {
                        canvas.save();
                        canvas.scale(-1.0f, 1.0f, x24Var.r.q(), x24Var.r.r());
                        x24Var.r.g(canvas);
                        canvas.restore();
                    }
                }
            }
            tn tnVar2 = x24Var.j;
            boolean c = tnVar2 != null ? tnVar2.c() : x24Var.l && x24Var.r.x() != null && x24Var.r.x().e0 >= x24Var.r.x().e[0] + (-2);
            if (x24Var.o == 1.0f || c || z4) {
                x24 x24Var2 = (x24) this.J.remove(i);
                if (x24Var.h && x24Var.r.x() != null) {
                    x24Var2.r.x().J(0, true, true);
                }
                x24Var2.r.J();
                tn tnVar3 = x24Var2.j;
                if (tnVar3 != null) {
                    tnVar3.d(this.K);
                }
                i--;
            } else if (x24Var.r.x() != null && x24Var.r.x().m0) {
                x24Var.l = true;
            } else if (x24Var.r.x() != null && !x24Var.r.x().m0) {
                x24Var.r.x().J(0, true, false);
                x24Var.r.x().start();
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            h();
        }
        this.K.invalidate();
    }

    public final void i() {
        this.n = true;
        b();
        j38.f(this.b).b(this, j38.A0);
        j38.f(this.b).b(this, j38.c5);
        j38.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                return;
            }
            ((x24) arrayList.get(i)).r.H();
            if (((x24) arrayList.get(i)).j != null) {
                ((x24) arrayList.get(i)).j.f(this.K);
            }
            i++;
        }
    }

    public final void j() {
        int i = 0;
        this.n = false;
        j38.f(this.b).n(this, j38.A0);
        j38.f(this.b).n(this, j38.c5);
        j38.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            }
            ((x24) arrayList.get(i)).r.J();
            if (((x24) arrayList.get(i)).j != null) {
                ((x24) arrayList.get(i)).j.d(this.K);
            }
            i++;
        }
    }

    public final void k(eg2 eg2Var, yx1 yx1Var, boolean z) {
        if (yx1Var.B() || eg2Var.getMessageObject() == null || eg2Var.getMessageObject().i1() < 0) {
            return;
        }
        if (eg2Var.getMessageObject().h4() || yx1Var.f != null) {
            boolean z2 = false;
            boolean n = n(eg2Var, -1, z, false);
            if (z && n) {
                String c2 = eg2Var.getMessageObject().c2();
                if (!n44.a(c2) && !"🍑".equals(c2) && !"⚰".equals(c2) && !eg2Var.getMessageObject().h4() && !eg2Var.getMessageObject().P2()) {
                    try {
                        eg2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            if (eg2Var.getMessageObject().h4() || eg2Var.getEffect() != null || (!z && eg2Var.getMessageObject().o != null)) {
                eg2Var.getMessageObject().R = false;
                eg2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                yx1Var.getMessagesStorage().c2(this.M, eg2Var.getMessageObject().k);
                return;
            }
            Integer G1 = pq7.v1(this.b).G1(this.M, this.N);
            if ((G1 == null || G1.intValue() != 5) && this.I == null && n) {
                w51 w51Var = w51.x;
                if ((w51Var == null || !w51Var.m) && yxa.Z0 > 0 && hwc.h(this.b).e() != yx1Var.f.id) {
                    yxa.Z0--;
                    a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", yxa.Z0).apply();
                    cnb cnbVar = new cnb(yx1Var.getParentActivity(), null, 1, -1, eg2Var.getMessageObject().P2() ? eg2Var.getMessageObject().I0() : x57.e0(this.b).W(eg2Var.getMessageObject().c2()), yx1Var.getResourceProvider());
                    cnbVar.c.setVisibility(8);
                    cnbVar.b.setText(u24.m(cn.W2(xo6.a0("EmojiInteractionTapHint", null, 2131751100, yx1Var.f.first_name)), cnbVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                    cnbVar.b.setTypeface(null);
                    cnbVar.b.setMaxLines(3);
                    cnbVar.b.setSingleLine(false);
                    f25 f25Var = new f25((Object) this, (Object) w51.g(yx1Var, cnbVar, 2750), z2, (byte) 7);
                    this.I = f25Var;
                    cn.h3(f25Var, 1500L);
                }
            }
        }
    }

    public final void l(eg2 eg2Var) {
        ArrayList arrayList;
        fi7 messageObject = eg2Var.getMessageObject();
        if (messageObject.h4()) {
            return;
        }
        String c2 = messageObject.c2();
        if (c2 == null) {
            c2 = messageObject.k.message;
        }
        String p = p(c2);
        if (!P.contains(p) || (arrayList = (ArrayList) this.e.get(p)) == null || arrayList.isEmpty()) {
            return;
        }
        int min = Math.min(1, arrayList.size());
        for (int i = 0; i < min; i++) {
            m((TLRPC.Document) arrayList.get(i));
        }
    }

    public final void m(TLRPC.Document document) {
        if (document != null) {
            HashMap hashMap = this.O;
            if (hashMap == null || !hashMap.containsKey(Long.valueOf(document.id))) {
                HashMap hashMap2 = this.O;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    this.O = hashMap2;
                }
                hashMap2.put(Long.valueOf(document.id), Boolean.TRUE);
                x57.e0(this.b).o1(xz5.b(document), 2);
            }
        }
    }

    public final boolean n(eg2 eg2Var, int i, boolean z, boolean z2) {
        if (eg2Var == null || this.J.size() > 12) {
            return false;
        }
        fi7 messageObject = eg2Var.getMessageObject();
        if (eg2Var.getEffect() == null && !eg2Var.getPhotoImage().D()) {
            return false;
        }
        String c2 = messageObject.c2();
        if (c2 == null) {
            c2 = messageObject.k.message;
        }
        if (eg2Var.getEffect() == null && c2 == null) {
            return false;
        }
        float f = eg2Var.getPhotoImage().R0;
        float f2 = eg2Var.getPhotoImage().Q0;
        if (eg2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
            return d(p(c2), eg2Var.getMessageObject().i1(), eg2Var.getMessageObject().I0(), messageObject, i, z, z2, f2, f, eg2Var.getMessageObject().a4());
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, fi7 fi7Var) {
        yx1 yx1Var = this.a;
        if (yx1Var == null || pq7.v1(this.b).R3() || yx1Var.getParentActivity() == null) {
            return;
        }
        cnb cnbVar = new cnb(this.K.getContext(), null, 1, -1, fi7Var.I0(), yx1Var.getResourceProvider());
        cnbVar.b.setText(tL_messages_stickerSet.set.title);
        cnbVar.c.setText(xo6.M0(2131746511, null));
        u51 u51Var = new u51(yx1Var.getResourceProvider(), yx1Var.getParentActivity(), true);
        cnbVar.setButton(u51Var);
        u51Var.b = new dk3(this, fi7Var, (byte) 29);
        u51Var.e(xo6.M0(2131743006, null));
        w51 g = w51.g(yx1Var, cnbVar, 2750);
        g.b = fi7Var.i1();
        g.j();
    }

    public void h() {
    }

    public void g(x24 x24Var) {
    }

    public y24(int i, FrameLayout frameLayout) {
        this.K = frameLayout;
        this.b = i;
    }
}
