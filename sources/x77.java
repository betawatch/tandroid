// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.util.List;
import j$.util.Map;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class x77 extends jf9 implements uv7 {
    public qzc A0;
    public boolean B0;
    public q77 C0;
    public Location D0;
    public ArrayList E0;
    public HashMap F0;
    public xo6 H;
    public String H0;
    public t77 I;
    public int I0;
    public String J;
    public sx6 J0;
    public v77 K;
    public yv1 K0;
    public v77 L;
    public final wie L0;
    public ArrayList M;
    public ArrayList N;
    public final fha N0;
    public ArrayList O;
    public Object[] O0;
    public String P;
    public ArrayList Q;
    public ArrayList R;
    public String[] S;
    public ArrayList T;
    public ArrayList U;
    public ArrayList V;
    public long W;
    public n1c X;
    public o1c Y;
    public final jf4 Z;
    public xo6 a0;
    public int b0;
    public int c0;
    public String d0;
    public boolean e0;
    public boolean f0;
    public int g0;
    public final Context h;
    public ArrayList h0;
    public int k0;
    public int m0;
    public long n;
    public int n0;
    public boolean o0;
    public tub p0;
    public final long r;
    public s34 r0;
    public final boolean s;
    public boolean s0;
    public in6 t0;
    public String u0;
    public String v0;
    public vub w;
    public String w0;
    public final v3a x;
    public int x0;
    public ArrayList y;
    public int y0;
    public boolean z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = b6f.w0;
    public boolean i0 = true;
    public boolean j0 = true;
    public boolean l0 = true;
    public boolean q0 = false;
    public final ArrayList G0 = new ArrayList();
    public final o77 M0 = new o77(this, new bf3((Object) this, (byte) 23));
    public boolean P0 = false;
    public int Q0 = -1;

    public x77(Context context, long j, long j2, jf4 jf4Var, wie wieVar, boolean z) {
        this.L0 = wieVar;
        this.h = context;
        this.Z = jf4Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        v3a v3aVar = new v3a(true);
        this.x = v3aVar;
        v3aVar.a = new p77((Object) this, (byte) 0);
        fha fhaVar = (fha) new fw0(yv7.f(this.f), this).b;
        fhaVar.b(yv7.Z0);
        fhaVar.b(yv7.z0);
        this.N0 = fhaVar;
        fhaVar.b(yv7.a2);
        fhaVar.b(yv7.b2);
    }

    public static boolean O(TLRPC.Document document, String str) {
        int size = document.attributes.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                String str2 = documentAttribute.alt;
                if (str2 == null || !str2.contains(str)) {
                    break;
                }
                return true;
            }
            i++;
        }
        return false;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return (this.A0 == null || this.l0) && this.E0 == null;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.F0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (b6f.h(this.f).p() || !xa7.j4(document)) {
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new w77(str, document));
                this.F0.put(str2, document);
                s34 s34Var = this.r0;
                if (s34Var != null) {
                    s34Var.a();
                }
            }
        }
    }

    public final void F(String str, ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        Object obj = str;
        while (i < size) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i);
            String str2 = document.dc_id + "_" + document.id;
            HashMap hashMap = this.F0;
            if ((hashMap == null || !hashMap.containsKey(str2)) && (b6f.h(this.f).p() || !xa7.j4(document))) {
                int size2 = document.attributes.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i2);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                        obj = documentAttribute.stickerset;
                        break;
                    }
                    i2++;
                }
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new w77(obj, document));
                this.F0.put(str2, document);
            }
            i++;
            obj = obj;
        }
    }

    public final void G() {
        yv1 yv1Var = this.K0;
        if (yv1Var == null || yv1Var.getParentActivity() == null) {
            return;
        }
        if (this.K0.getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            this.K0.getParentActivity().requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            return;
        }
        qzc qzcVar = this.A0;
        if (qzcVar == null || !qzcVar.bot_inline_geo) {
            return;
        }
        this.M0.p();
    }

    public final void H() {
        if (this.E0 == null) {
            return;
        }
        ArrayList arrayList = this.G0;
        arrayList.clear();
        int min = Math.min(6, this.E0.size());
        for (int i = 0; i < min; i++) {
            w77 w77Var = (w77) this.E0.get(i);
            TLRPC.PhotoSize y = og4.y(w77Var.a.thumbs, 90, false, null, false);
            if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive)) {
                og4.I(this.f);
                if (!og4.M(y, "webp", true, true).exists()) {
                    arrayList.add(og4.t("webp", y));
                    og4.I(this.f).Y(yt5.c(y, w77Var.a), w77Var.b, "webp", 1, 1);
                }
            }
        }
        arrayList.isEmpty();
    }

    public final n1c I() {
        qzc qzcVar = this.A0;
        if (qzcVar == null || qzcVar.id == this.W) {
            return this.X;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0083, code lost:
    
        if (r6.N != null) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object J(int i) {
        String str;
        qzc qzcVar = null;
        if (this.J != null) {
            if (i >= 2) {
                i -= 2;
            }
            return null;
        }
        ArrayList arrayList = this.E0;
        if (arrayList == null) {
            ArrayList arrayList2 = this.V;
            if (arrayList2 != null) {
                o1c o1cVar = this.Y;
                if (o1cVar == null) {
                    n1c n1cVar = this.X;
                    if (n1cVar != null) {
                        if (i == 0) {
                            return n1cVar;
                        }
                    }
                    if (i >= 0 && i < arrayList2.size()) {
                        return this.V.get(i);
                    }
                } else if (i == 0) {
                    return o1cVar;
                }
                i--;
                if (i >= 0) {
                    return this.V.get(i);
                }
            } else {
                ArrayList arrayList3 = this.y;
                if (arrayList3 == null) {
                    ArrayList arrayList4 = this.M;
                    if (arrayList4 == null) {
                        ArrayList arrayList5 = this.R;
                        if (arrayList5 == null) {
                            ArrayList arrayList6 = this.Q;
                            if (arrayList6 != null) {
                                if (i >= 0 && i < arrayList6.size()) {
                                    return this.Q.get(i);
                                }
                                ArrayList arrayList7 = this.Q;
                                if (arrayList7 != null) {
                                    i -= arrayList7.size();
                                }
                            }
                            ArrayList arrayList8 = this.N;
                            if (arrayList8 != null && i >= 0 && i < arrayList8.size()) {
                                ArrayList arrayList9 = this.T;
                                if (arrayList9 == null || (this.k0 == 1 && !(this.w instanceof wub))) {
                                    str = (String) this.N.get(i);
                                } else if (arrayList9.get(i) != null) {
                                    qzcVar = (qzc) this.T.get(i);
                                    str = String.format("%s@%s", this.N.get(i), qzcVar != null ? n6f.p(qzcVar) : "");
                                } else {
                                    str = String.format("%s", this.N.get(i));
                                }
                                ArrayList arrayList10 = this.U;
                                if (arrayList10 == null || !((Boolean) arrayList10.get(i)).booleanValue()) {
                                    return str;
                                }
                                return new u77(str, qzcVar != null ? qzcVar.id : 0L);
                            }
                        } else if (i >= 0 && i < arrayList5.size()) {
                            return this.R.get(i);
                        }
                    } else if (i >= 0 && i < arrayList4.size()) {
                        return this.M.get(i);
                    }
                } else if (i >= 0 && i < arrayList3.size()) {
                    return this.y.get(i);
                }
            }
        } else if (i >= 0 && i < arrayList.size()) {
            return ((w77) this.E0.get(i)).a;
        }
        return null;
    }

    public final int K() {
        int size;
        int i = 1;
        if (this.A0 != null && !this.l0) {
            return 1;
        }
        int i2 = this.J != null ? 2 : 0;
        ArrayList arrayList = this.E0;
        if (arrayList != null) {
            size = arrayList.size();
        } else {
            ArrayList arrayList2 = this.V;
            if (arrayList2 != null) {
                int size2 = arrayList2.size();
                if (this.X == null && this.Y == null) {
                    i = 0;
                }
                return size2 + i + i2;
            }
            ArrayList arrayList3 = this.y;
            if (arrayList3 != null) {
                size = arrayList3.size();
            } else {
                ArrayList arrayList4 = this.M;
                if (arrayList4 != null) {
                    size = arrayList4.size();
                } else {
                    if (this.N != null || this.Q != null) {
                        ArrayList arrayList5 = this.Q;
                        int size3 = arrayList5 == null ? 0 : arrayList5.size();
                        ArrayList arrayList6 = this.N;
                        return size3 + (arrayList6 != null ? arrayList6.size() : 0) + i2;
                    }
                    ArrayList arrayList7 = this.R;
                    if (arrayList7 == null) {
                        return i2;
                    }
                    size = arrayList7.size();
                }
            }
        }
        return size + i2;
    }

    public final Object L(int i) {
        if (this.J != null) {
            if (i < 2) {
                return null;
            }
            i -= 2;
        }
        ArrayList arrayList = this.E0;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return null;
        }
        return ((w77) this.E0.get(i)).b;
    }

    public final int M(int i) {
        if (this.J != null) {
            if (i < 2) {
                return 0;
            }
            i -= 2;
        }
        return this.V != null ? (this.X == null && this.Y == null) ? i : i - 1 : i;
    }

    public final boolean N() {
        return this.E0 != null;
    }

    public final void P() {
        o77 o77Var = this.M0;
        if (o77Var != null) {
            o77Var.q();
        }
        q77 q77Var = this.C0;
        if (q77Var != null) {
            nm.r(q77Var);
            this.C0 = null;
        }
        if (this.x0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.x0, true);
            this.x0 = 0;
        }
        if (this.y0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
            this.y0 = 0;
        }
        this.A0 = null;
        this.X = null;
        this.l0 = true;
        this.u0 = null;
        this.v0 = null;
        this.z0 = false;
        this.N0.a();
    }

    public final void Q() {
        qzc qzcVar = this.A0;
        if (qzcVar == null || !qzcVar.bot_inline_geo) {
            return;
        }
        Location location = new Location("network");
        this.D0 = location;
        location.setLatitude(-1000.0d);
        this.D0.setLongitude(-1000.0d);
        T(true, this.A0, this.v0, "");
    }

    public final void R(qzc qzcVar) {
        x77 x77Var;
        yv1 yv1Var;
        tub tubVar;
        this.x0 = 0;
        this.M0.q();
        jf4 jf4Var = this.Z;
        if (qzcVar == null || !qzcVar.bot || qzcVar.bot_inline_placeholder == null) {
            x77Var = this;
            x77Var.A0 = null;
            x77Var.X = null;
            x77Var.l0 = true;
        } else {
            this.A0 = qzcVar;
            long j = qzcVar.id;
            if (j != this.W) {
                this.X = null;
                this.W = j;
            }
            yv1 yv1Var2 = this.K0;
            if (yv1Var2 != null && (tubVar = yv1Var2.e) != null) {
                boolean t = pe2.t(tubVar);
                this.l0 = t;
                if (!t) {
                    f();
                    jf4Var.O(true);
                    return;
                }
            }
            if (this.A0.bot_inline_geo) {
                if (gj7.w1(this.f).c4.getBoolean("inlinegeo_" + this.A0.id, false) || (yv1Var = this.K0) == null || yv1Var.getParentActivity() == null) {
                    x77Var = this;
                    x77Var.G();
                } else {
                    qzc qzcVar2 = this.A0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.K0.getParentActivity());
                    String M0 = ki6.M0(2131744979, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = ki6.M0(2131744980, null);
                    boolean[] zArr = new boolean[1];
                    x77Var = this;
                    alertDialog$Builder.j(ki6.M0(2131747396, null), new ew2(x77Var, zArr, qzcVar2, false, (byte) 19));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), new ln6(x77Var, zArr, (byte) 12));
                    x77Var.K0.showDialog(zeVar, new yg(x77Var, zArr, (byte) 11));
                }
            } else {
                x77Var = this;
            }
        }
        if (x77Var.A0 == null) {
            x77Var.z0 = true;
            x77Var.X = null;
        } else {
            if (jf4Var != null) {
                jf4Var.P(true);
            }
            x77Var.T(true, x77Var.A0, x77Var.v0, "");
        }
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        qzc qzcVar = this.A0;
        if (qzcVar == null || (str4 = qzcVar.username) == null || !str4.equals(str) || (str5 = this.v0) == null || !str5.equals(str2)) {
            qzc qzcVar2 = this.A0;
            jf4 jf4Var = this.Z;
            if (qzcVar2 != null) {
                if (!this.l0 && str != null && str2 != null) {
                    return;
                } else {
                    jf4Var.O(false);
                }
            }
            q77 q77Var = this.C0;
            if (q77Var != null) {
                nm.r(q77Var);
                this.C0 = null;
            }
            if (TextUtils.isEmpty(str) || ((str3 = this.u0) != null && !str3.equals(str))) {
                if (this.x0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.x0, true);
                    this.x0 = 0;
                }
                if (this.y0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
                    this.y0 = 0;
                }
                this.A0 = null;
                this.X = null;
                this.l0 = true;
                this.u0 = null;
                this.v0 = null;
                this.M0.q();
                this.z0 = false;
                if (jf4Var != null) {
                    jf4Var.P(false);
                }
                if (str == null || str.length() == 0) {
                    return;
                }
            }
            if (str2 == null) {
                if (this.y0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
                    this.y0 = 0;
                }
                this.v0 = null;
                if (jf4Var != null) {
                    jf4Var.P(false);
                    return;
                }
                return;
            }
            if (jf4Var != null) {
                if (this.A0 != null) {
                    jf4Var.P(true);
                } else if (str.equals("gif")) {
                    this.u0 = "gif";
                    jf4Var.P(false);
                }
            }
            gj7 w1 = gj7.w1(this.f);
            xl7 b0 = xl7.b0(this.f);
            this.v0 = str2;
            q77 q77Var2 = new q77(this, str2, str, w1, b0);
            this.C0 = q77Var2;
            nm.i3(q77Var2, 400L);
        }
    }

    public final void T(boolean z, qzc qzcVar, String str, String str2) {
        Location location;
        if (this.y0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
            this.y0 = 0;
        }
        if (!this.l0 || !this.d) {
            jf4 jf4Var = this.Z;
            if (jf4Var != null) {
                jf4Var.P(false);
                return;
            }
            return;
        }
        if (str == null || qzcVar == null) {
            this.v0 = null;
            return;
        }
        if (qzcVar.bot_inline_geo && this.D0 == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.n);
        sb.append("_");
        sb.append(str);
        vs8.A("_", str2, "_", sb);
        sb.append(this.n);
        sb.append("_");
        sb.append(qzcVar.id);
        sb.append("_");
        sb.append((!qzcVar.bot_inline_geo || this.D0.getLatitude() == -1000.0d) ? "" : Double.valueOf(this.D0.getLongitude() + this.D0.getLatitude()));
        String sb2 = sb.toString();
        xl7 b0 = xl7.b0(this.f);
        jn6 jn6Var = new jn6(this, str, z, qzcVar, str2, b0, sb2);
        long j = qzcVar.id;
        if (j != this.W) {
            this.X = null;
            this.W = j;
        }
        if (z) {
            b0.O(sb2, jn6Var);
            return;
        }
        wyd wydVar = new wyd();
        wydVar.bot = gj7.w1(this.f).u1(qzcVar);
        wydVar.query = str;
        wydVar.offset = str2;
        if (qzcVar.bot_inline_geo && (location = this.D0) != null && location.getLatitude() != -1000.0d) {
            g4c g4cVar = new g4c((byte) 0);
            wydVar.geo_point = g4cVar;
            g4cVar.lat = nm.c0(this.D0.getLatitude());
            wydVar.geo_point._long = nm.c0(this.D0.getLongitude());
        }
        if (fj3.B(this.n)) {
            wydVar.peer = new x5c();
        } else {
            wydVar.peer = gj7.w1(this.f).n1(this.n);
        }
        this.y0 = ConnectionsManager.getInstance(this.f).sendRequest(wydVar, jn6Var, 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:224:0x06f7, code lost:
    
        if (r17.toLowerCase().startsWith(r3) == false) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x070a, code lost:
    
        if (r14.toLowerCase().startsWith(r3) != false) goto L400;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x071a, code lost:
    
        if (r15.toLowerCase().startsWith(r3) != false) goto L400;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x06ac, code lost:
    
        if (r13.user_id == r11.id) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x03d4, code lost:
    
        if (r6 != ':') goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:508:0x03ec, code lost:
    
        if (r28.w != null) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x03ee, code lost:
    
        if (r12 == 0) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x03f0, code lost:
    
        r28.d0 = r7;
        r28.g0 = r3;
        r28.h0 = r4;
        r28.Z.O(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:511:0x03fc, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:512:0x03fd, code lost:
    
        r28.b0 = r12;
        r28.c0 = r13.length() + 1;
        r0 = 0;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:532:0x04a4, code lost:
    
        r28.b0 = r12;
        r28.c0 = r13.length() + r11;
        r0 = 3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:223:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0712  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0733 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x04d7  */
    /* JADX WARN: Type inference failed for: r0v59, types: [jf4] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v39, types: [qzc] */
    /* JADX WARN: Type inference failed for: r11v58, types: [qzc] */
    /* JADX WARN: Type inference failed for: r11v59 */
    /* JADX WARN: Type inference failed for: r11v90 */
    /* JADX WARN: Type inference failed for: r28v0, types: [java.lang.Object, of9, x77] */
    /* JADX WARN: Type inference failed for: r5v16, types: [v77] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26, types: [java.util.ArrayList, xo6] */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r9v39, types: [java.lang.Object, qzc] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U(CharSequence charSequence, int i, ArrayList arrayList, boolean z, boolean z2) {
        boolean z3;
        String str;
        int i2;
        ArrayList arrayList2;
        String str2;
        yv1 yv1Var;
        char c;
        int i3;
        String str3;
        String str4;
        int i4;
        boolean z4;
        int i5;
        ?? r5;
        v77 v77Var;
        ?? r6;
        ArrayList arrayList3;
        String str5;
        String str6;
        long j;
        tub O0;
        vub vubVar;
        int i6;
        long j2;
        boolean z5;
        String str7;
        String p;
        String str8;
        tub tubVar;
        long j3;
        tub tubVar2;
        boolean z6;
        String str9 = "";
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        tub tubVar3 = this.p0;
        yv1 yv1Var2 = this.K0;
        if (yv1Var2 != null) {
            tubVar3 = yv1Var2.e;
            yv1Var2.i();
        }
        tub tubVar4 = tubVar3;
        in6 in6Var = this.t0;
        if (in6Var != null) {
            nm.r(in6Var);
            this.t0 = null;
        }
        if (this.n0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.n0, true);
            this.n0 = 0;
        }
        t77 t77Var = this.I;
        if (t77Var != null) {
            nm.r(t77Var);
            this.I = null;
        }
        sx6 sx6Var = this.J0;
        if (sx6Var != null) {
            nm.r(sx6Var);
            this.J0 = null;
        }
        if (TextUtils.isEmpty(charSequence2) || charSequence2.length() > gj7.w1(this.f).x1()) {
            S(null, null);
            this.Z.O(false);
            this.d0 = null;
            this.H0 = null;
            this.E0 = null;
            this.F0 = null;
            f();
            this.s0 = false;
            if (this.I0 != 0) {
                ConnectionsManager.getInstance(this.f).cancelRequest(this.I0, true);
                this.I0 = 0;
            }
            s34 s34Var = this.r0;
            if (s34Var != null) {
                s34Var.a();
                return;
            }
            return;
        }
        int i7 = charSequence2.length() > 0 ? i - 1 : i;
        this.d0 = null;
        this.f0 = z;
        this.e0 = z2;
        StringBuilder sb = new StringBuilder();
        boolean z7 = !z && charSequence2.length() > 0 && charSequence2.length() <= 14;
        if (z7) {
            int length = charSequence2.length();
            z3 = true;
            int i8 = 0;
            CharSequence charSequence3 = charSequence2;
            while (i8 < length) {
                char charAt = charSequence3.charAt(i8);
                int i9 = length - 1;
                char charAt2 = i8 < i9 ? charSequence3.charAt(i8 + 1) : (char) 0;
                if (i8 < i9 && charAt == 55356 && charAt2 >= 57339 && charAt2 <= 57343) {
                    charSequence3 = TextUtils.concat(charSequence3.subSequence(0, i8), charSequence3.subSequence(i8 + 2, charSequence3.length()));
                    length -= 2;
                } else if (charAt == 65039) {
                    charSequence3 = TextUtils.concat(charSequence3.subSequence(0, i8), charSequence3.subSequence(i8 + 1, charSequence3.length()));
                    length--;
                } else {
                    i8++;
                }
                i8--;
                i8++;
            }
            this.H0 = charSequence3.toString().trim();
            str = charSequence2;
        } else {
            z3 = true;
            str = "";
        }
        boolean z8 = (z7 && (nz3.h(str) || nz3.h(this.H0))) ? z3 : false;
        if (z8 && (charSequence instanceof Spanned)) {
            nn[] nnVarArr = (nn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), nn.class);
            z8 = (nnVarArr == null || nnVarArr.length == 0) ? z3 : false;
        }
        int i10 = i7;
        if (this.c && z8 && (tubVar4 == null || pe2.t(tubVar4))) {
            this.G0.clear();
            int i11 = fna.C;
            if (i11 == 2 || !z8) {
                if (this.s0 && i11 == 2) {
                    this.s0 = false;
                    this.Z.O(false);
                    f();
                    return;
                }
                return;
            }
            this.E0 = null;
            this.F0 = null;
            if (this.I0 != 0) {
                ConnectionsManager.getInstance(this.f).cancelRequest(this.I0, z3);
                this.I0 = 0;
            }
            boolean z9 = gj7.w1(this.f).r4.g1.f;
            if (z9) {
                i2 = i;
                arrayList2 = arrayList;
                z6 = z9;
            } else {
                arrayList2 = arrayList;
                z6 = z9;
                i2 = i;
                this.J0 = new sx6((x77) this, charSequence, i2, arrayList2, z, z2);
                sy6.e0(this.f).Z0(false, true, false, 0);
                sy6.e0(this.f).Z0(false, true, false, 2);
                ArrayList arrayList4 = sy6.e0(this.f).j0[0];
                ArrayList arrayList5 = sy6.e0(this.f).j0[2];
                int min = Math.min(20, arrayList4.size());
                int i12 = 0;
                for (int i13 = 0; i13 < min; i13++) {
                    TLRPC.Document document = (TLRPC.Document) arrayList4.get(i13);
                    if (O(document, this.H0)) {
                        E(document, "recent");
                        int i14 = i12 + 1;
                        if (i14 >= 5) {
                            break;
                        } else {
                            i12 = i14;
                        }
                    }
                }
                int size = arrayList5.size();
                for (int i15 = 0; i15 < size; i15++) {
                    TLRPC.Document document2 = (TLRPC.Document) arrayList5.get(i15);
                    if (O(document2, this.H0)) {
                        E(document2, "fav");
                    }
                }
                sy6.e0(this.f).E(0);
                HashMap hashMap = sy6.e0(this.f).h0;
                ArrayList arrayList6 = hashMap != null ? (ArrayList) hashMap.get(this.H0) : null;
                if (arrayList6 != null && !arrayList6.isEmpty()) {
                    F(null, arrayList6);
                }
                ArrayList arrayList7 = this.E0;
                if (arrayList7 != null) {
                    Collections.sort(arrayList7, new r77(arrayList5, arrayList4));
                }
            }
            if (fna.C == 0 || z6) {
                String str10 = this.H0;
                i0e i0eVar = new i0e();
                i0eVar.emoticon = str;
                i0eVar.hash = 0L;
                this.I0 = ConnectionsManager.getInstance(this.f).sendRequest(i0eVar, new i04(this, str10, (byte) 28));
            }
            ArrayList arrayList8 = this.E0;
            if (arrayList8 != null && !arrayList8.isEmpty()) {
                if (fna.C != 0 || this.E0.size() >= 5) {
                    H();
                    this.Z.O(this.G0.isEmpty());
                    this.s0 = true;
                } else {
                    this.Z.O(false);
                    this.s0 = false;
                }
                f();
            } else if (this.s0) {
                this.Z.O(false);
                this.s0 = false;
            }
            c = 4;
            str2 = null;
        } else {
            i2 = i;
            arrayList2 = arrayList;
            if (!z && this.j0 && charSequence2.charAt(0) == '@') {
                int indexOf = charSequence2.indexOf(32);
                int length2 = charSequence2.length();
                if (indexOf > 0) {
                    String substring = charSequence2.substring(1, indexOf);
                    str4 = charSequence2.substring(indexOf + 1);
                    str3 = substring;
                    i3 = 1;
                } else if (charSequence2.charAt(length2 - 1) == 't' && charSequence2.charAt(length2 - 2) == 'o' && charSequence2.charAt(length2 - 3) == 'b') {
                    i3 = 1;
                    str3 = charSequence2.substring(1);
                    str4 = "";
                } else {
                    i3 = 1;
                    S(null, null);
                    str3 = null;
                    str4 = null;
                }
                if (str3 != null && str3.length() >= i3) {
                    int i16 = 1;
                    while (true) {
                        if (i16 >= str3.length()) {
                            str9 = str3;
                            break;
                        }
                        char charAt3 = str3.charAt(i16);
                        if ((charAt3 < '0' || charAt3 > '9') && ((charAt3 < 'a' || charAt3 > 'z') && ((charAt3 < 'A' || charAt3 > 'Z') && charAt3 != '_'))) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                }
                S(str9, str4);
                str2 = null;
            } else if (!this.c || (yv1Var = this.K0) == null || yv1Var.h != null || (!(tubVar4 == null || pe2.t(tubVar4)) || charSequence2.trim().length() < 2 || charSequence2.trim().indexOf(32) >= 0)) {
                str2 = null;
                S(null, null);
            } else {
                str2 = null;
                S(null, null);
            }
            c = 65535;
        }
        if (this.A0 == null) {
            gj7 w1 = gj7.w1(this.f);
            String str11 = this.J;
            this.J = str2;
            if (z) {
                sb.append(charSequence2.substring(1));
                this.b0 = 0;
                this.c0 = sb.length();
                c = 0;
            } else {
                i4 = i10;
                while (true) {
                    if (i4 < 0) {
                        break;
                    }
                    if (i4 < charSequence2.length()) {
                        char charAt4 = charSequence2.charAt(i4);
                        if (i4 != 0) {
                            int i17 = i4 - 1;
                            if (charSequence2.charAt(i17) != ' ') {
                                if (charSequence2.charAt(i17) != '\n') {
                                }
                            }
                        }
                        if (charAt4 == '@') {
                            boolean z10 = this.q0;
                            if (z10 || this.i0 || (this.j0 && i4 == 0)) {
                                break;
                            }
                        } else if (charAt4 == '#') {
                            if (pe2.V(tubVar4) && !TextUtils.isEmpty(pe2.K(tubVar4, false))) {
                                String substring2 = charSequence2.substring(i4);
                                this.J = substring2;
                                if (substring2.length() < 4 || !this.J.matches("^[#$][\\p{L}_-]+$")) {
                                    this.J = null;
                                }
                            }
                            v3a v3aVar = this.x;
                            if (!v3aVar.s) {
                                xl7.b0(v3aVar.m).a.b(new s3a(v3aVar, (byte) 0));
                                this.d0 = charSequence2;
                                this.g0 = i2;
                                this.h0 = arrayList2;
                                return;
                            }
                            this.b0 = i4;
                            this.c0 = sb.length() + 1;
                            z4 = false;
                            sb.insert(0, charAt4);
                            c = 1;
                        } else if (i4 != 0 || this.a0 == null || charAt4 != '/') {
                            if (charAt4 == ':' && sb.length() > 0) {
                                if (" !\"#$%&'()*+,-./:;<=>?@[\\]^_`{|}~\n".indexOf(sb.charAt(0)) >= 0) {
                                    i5 = 1;
                                    if (sb.length() > 1) {
                                        break;
                                    }
                                } else {
                                    i5 = 1;
                                    break;
                                }
                            }
                        } else {
                            this.b0 = i4;
                            this.c0 = sb.length() + 1;
                            c = 2;
                            break;
                        }
                        sb.insert(0, charAt4);
                    }
                    i4--;
                }
            }
            z4 = false;
            i4 = -1;
            ?? r11 = z4;
            String str12 = this.J;
            if (str11 == null) {
                if (str12 != null) {
                    p(r11, 2);
                }
                r5 = this.K;
                if (r5 != 0) {
                    r5.a(r11, str12, tubVar4);
                }
                v77Var = this.L;
                if (v77Var != null) {
                    v77Var.a(1, this.J, tubVar4);
                }
            } else {
                if (str12 == null) {
                    q(r11, 2);
                }
                r5 = this.K;
                if (r5 != 0) {
                }
                v77Var = this.L;
                if (v77Var != null) {
                }
            }
            if (c == 65535) {
                this.B0 = r11;
                this.V = null;
                this.Z.O(r11);
                return;
            }
            if (c != 0) {
                if (c == 1) {
                    ArrayList arrayList9 = new ArrayList();
                    String lowerCase = sb.toString().toLowerCase();
                    ArrayList arrayList10 = this.x.q;
                    for (int i18 = 0; i18 < arrayList10.size(); i18++) {
                        t3a t3aVar = (t3a) arrayList10.get(i18);
                        if (t3aVar != null && (str6 = t3aVar.a) != null && str6.startsWith(lowerCase)) {
                            arrayList9.add(t3aVar.a);
                        }
                    }
                    this.M = arrayList9;
                    this.E0 = null;
                    this.y = null;
                    this.H = null;
                    this.Q = null;
                    this.N = null;
                    this.U = null;
                    this.O = null;
                    this.T = null;
                    this.R = null;
                    this.B0 = false;
                    this.V = null;
                    f();
                    this.Z.O((this.M.isEmpty() && this.J == null) ? false : true);
                    return;
                }
                if (c != 2) {
                    if (c == 3) {
                        String[] H0 = nm.H0();
                        if (!Arrays.equals(H0, this.S)) {
                            sy6.e0(this.f).P(H0, false);
                        }
                        this.S = H0;
                        sy6.e0(this.f).X(this.S, sb.toString(), false, new n77(this), fna.D && b6f.h(this.f).p());
                        return;
                    }
                    if (c == 4) {
                        this.M = null;
                        this.y = null;
                        this.H = null;
                        this.R = null;
                        this.N = null;
                        this.U = null;
                        this.Q = null;
                        this.O = null;
                        this.T = null;
                        return;
                    }
                    return;
                }
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = new ArrayList();
                ArrayList arrayList13 = new ArrayList();
                ArrayList arrayList14 = new ArrayList();
                String lowerCase2 = sb.toString().toLowerCase();
                for (int i19 = 0; i19 < this.a0.m(); i19++) {
                    oqb oqbVar = (oqb) this.a0.n(i19);
                    for (int i20 = 0; i20 < oqbVar.commands.size(); i20++) {
                        lqb lqbVar = oqbVar.commands.get(i20);
                        if (lqbVar != null && (str5 = lqbVar.command) != null && str5.startsWith(lowerCase2)) {
                            arrayList11.add("/" + lqbVar.command);
                            arrayList12.add(lqbVar.description);
                            arrayList13.add(w1.b2(Long.valueOf(oqbVar.user_id)));
                            arrayList14.add(Boolean.valueOf(lqbVar.ephemeral));
                        }
                    }
                }
                if (this.K0 != null && !fj3.B(this.n)) {
                    yv1 yv1Var3 = this.K0;
                    if (yv1Var3.k4 == 0 && yv1Var3.i() != null && !this.K0.i().bot && !n6f.B(this.K0.i()) && !n6f.C(this.K0.i().id)) {
                        q99 f = q99.f(this.f);
                        f.h();
                        this.P = lowerCase2;
                        this.Q = new ArrayList();
                        for (int i21 = 0; i21 < f.b.size(); i21++) {
                            p99 p99Var = (p99) f.b.get(i21);
                            if (!q99.g(p99Var.b)) {
                                String lowerCase3 = p99Var.b.toLowerCase();
                                if (lowerCase3.startsWith(lowerCase2) || nm.N3(lowerCase3).startsWith(lowerCase2)) {
                                    this.Q.add(p99Var);
                                }
                            }
                        }
                        r6 = 0;
                        this.M = r6;
                        this.E0 = r6;
                        this.y = r6;
                        this.H = r6;
                        this.R = r6;
                        this.N = arrayList11;
                        this.O = arrayList12;
                        this.T = arrayList13;
                        this.U = arrayList14;
                        this.B0 = false;
                        this.V = r6;
                        f();
                        this.Z.O(arrayList11.isEmpty() || !((arrayList3 = this.Q) == null || arrayList3.isEmpty()));
                        return;
                    }
                }
                r6 = 0;
                this.P = null;
                this.Q = null;
                this.M = r6;
                this.E0 = r6;
                this.y = r6;
                this.H = r6;
                this.R = r6;
                this.N = arrayList11;
                this.O = arrayList12;
                this.T = arrayList13;
                this.U = arrayList14;
                this.B0 = false;
                this.V = r6;
                f();
                this.Z.O(arrayList11.isEmpty() || !((arrayList3 = this.Q) == null || arrayList3.isEmpty()));
                return;
            }
            this.B0 = r11;
            this.V = null;
            ArrayList arrayList15 = new ArrayList();
            if (arrayList2 != null) {
                for (int i22 = 0; i22 < Math.min(100, arrayList2.size()); i22++) {
                    long d1 = ((xa7) arrayList2.get(i22)).d1();
                    if (d1 > 0 && !arrayList15.contains(Long.valueOf(d1))) {
                        arrayList15.add(Long.valueOf(d1));
                    }
                }
            }
            String lowerCase4 = sb.toString().toLowerCase();
            boolean z11 = lowerCase4.indexOf(32) >= 0;
            ArrayList arrayList16 = new ArrayList();
            xo6 xo6Var = new xo6();
            xo6 xo6Var2 = new xo6();
            ArrayList arrayList17 = new ArrayList();
            arrayList17.addAll(sy6.e0(this.f).n1);
            if (tubVar4 == null || (!pe2.p0(tubVar4) && !pe2.V(tubVar4))) {
                arrayList17.addAll(sy6.e0(this.f).o1);
            }
            List.-EL.sort(arrayList17, new uf6((byte) 12));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size2 = arrayList17.size();
            int i23 = 0;
            while (i23 < size2) {
                Object obj = arrayList17.get(i23);
                i23++;
                tsc tscVar = (tsc) obj;
                Map.-EL.putIfAbsent(linkedHashMap, Long.valueOf(fj3.n(tscVar.peer)), tscVar);
            }
            ArrayList arrayList18 = new ArrayList(linkedHashMap.values());
            if (!z && this.j0 && i4 == 0 && !arrayList18.isEmpty()) {
                int i24 = 0;
                for (int i25 = 0; i25 < arrayList18.size(); i25++) {
                    qzc b2 = w1.b2(Long.valueOf(((tsc) arrayList18.get(i25)).peer.user_id));
                    if (b2 != null) {
                        String p2 = n6f.p(b2);
                        if (!TextUtils.isEmpty(p2) && (lowerCase4.length() == 0 || p2.toLowerCase().startsWith(lowerCase4))) {
                            arrayList16.add(b2);
                            xo6Var.k(b2.id, b2);
                            xo6Var2.k(b2.id, b2);
                            i24++;
                        }
                        if (i24 == 5) {
                            break;
                        }
                    }
                }
            }
            yv1 yv1Var4 = this.K0;
            if (yv1Var4 != null) {
                tubVar4 = yv1Var4.e;
                j = yv1Var4.w4;
            } else {
                vub vubVar2 = this.w;
                if (vubVar2 != null) {
                    tubVar4 = w1.O0(Long.valueOf(vubVar2.id));
                }
                j = 0;
            }
            ?? f2 = b6f.h(this.f).f();
            if (tubVar4 != null && (vubVar = this.w) != null && vubVar.participants != null && (!pe2.T(tubVar4) || tubVar4.megagroup)) {
                int i26 = -2;
                int i27 = -2;
                while (i27 < this.w.participants.participants.size()) {
                    if (i27 != i26) {
                        i6 = i27;
                        if (i6 == -1) {
                            if (z2) {
                                if (lowerCase4.length() == 0) {
                                    arrayList16.add(tubVar4);
                                } else {
                                    String str13 = tubVar4.title;
                                    p = pe2.K(tubVar4, false);
                                    j2 = j;
                                    tubVar2 = tubVar4;
                                    tubVar = f2;
                                    j3 = -tubVar4.id;
                                    str7 = str13;
                                    str8 = null;
                                    if (TextUtils.isEmpty(p)) {
                                    }
                                    if (!TextUtils.isEmpty(str7)) {
                                    }
                                    if (!TextUtils.isEmpty(str8)) {
                                    }
                                    if (!z5) {
                                    }
                                }
                            }
                            z5 = z11;
                            j2 = j;
                            tubVar = f2;
                        } else {
                            TLRPC.ChatParticipant chatParticipant = this.w.participants.participants.get(i6);
                            if (f2 != null) {
                                j2 = j;
                            } else {
                                j2 = j;
                            }
                            ?? b22 = w1.b2(Long.valueOf(chatParticipant.user_id));
                            if (b22 != 0 && !n6f.D(b22) && xo6Var.h(b22.id) < 0) {
                                if (lowerCase4.length() != 0 || b22.deleted) {
                                    str7 = b22.first_name;
                                    String str14 = b22.last_name;
                                    p = n6f.p(b22);
                                    str8 = str14;
                                    tubVar = f2;
                                    j3 = b22.id;
                                    tubVar2 = b22;
                                    if (TextUtils.isEmpty(p)) {
                                    }
                                    if (!TextUtils.isEmpty(str7)) {
                                    }
                                    if (!TextUtils.isEmpty(str8)) {
                                    }
                                    if (!z5) {
                                    }
                                } else {
                                    arrayList16.add(b22);
                                }
                            }
                            z5 = z11;
                            tubVar = f2;
                        }
                    } else if (f2 == null || !z) {
                        z5 = z11;
                        j2 = j;
                        i6 = i27;
                        tubVar = f2;
                    } else {
                        str7 = f2.first_name;
                        str8 = f2.last_name;
                        p = n6f.p(f2);
                        j2 = j;
                        tub tubVar5 = f2;
                        j3 = f2.id;
                        i6 = i27;
                        tubVar = tubVar5;
                        tubVar2 = tubVar5;
                        if (TextUtils.isEmpty(p)) {
                            z5 = z11;
                        } else {
                            z5 = z11;
                        }
                        if (!TextUtils.isEmpty(str7)) {
                        }
                        if (!TextUtils.isEmpty(str8)) {
                        }
                        if (!z5) {
                            if (hx2.m(0, str7, str8).toLowerCase().startsWith(lowerCase4)) {
                            }
                            arrayList16.add(tubVar2);
                            xo6Var2.k(j3, tubVar2);
                        }
                    }
                    int i28 = i6 + 1;
                    j = j2;
                    f2 = tubVar;
                    i26 = -2;
                    i27 = i28;
                    z11 = z5;
                }
            }
            boolean z12 = z11;
            long j4 = j;
            if (this.q0) {
                ArrayList arrayList19 = gj7.w1(this.f).y;
                for (int i29 = 0; i29 < arrayList19.size(); i29++) {
                    if (((yxb) arrayList19.get(i29)).id > 0) {
                        qzc b23 = w1.b2(Long.valueOf(((yxb) arrayList19.get(i29)).id));
                        if (b23 != null && !n6f.D(b23) && xo6Var.h(b23.id) < 0) {
                            if (lowerCase4.length() != 0 || b23.deleted) {
                                String str15 = b23.first_name;
                                String str16 = b23.last_name;
                                String p3 = n6f.p(b23);
                                long j5 = b23.id;
                                if ((!TextUtils.isEmpty(p3) && p3.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str15) && str15.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str16) && str16.toLowerCase().startsWith(lowerCase4)) || (z12 && hx2.m(0, str15, str16).toLowerCase().startsWith(lowerCase4))))) {
                                    arrayList16.add(b23);
                                    xo6Var2.k(j5, b23);
                                }
                            } else {
                                arrayList16.add(b23);
                            }
                        }
                    } else if (!TextUtils.isEmpty(lowerCase4) && (O0 = w1.O0(Long.valueOf(-((yxb) arrayList19.get(i29)).id))) != null && O0.username != null && xo6Var.h(O0.id) < 0) {
                        if (lowerCase4.length() == 0) {
                            arrayList16.add(O0);
                        } else {
                            String str17 = O0.title;
                            String str18 = O0.username;
                            long j6 = O0.id;
                            if ((!TextUtils.isEmpty(str18) && str18.toLowerCase().startsWith(lowerCase4)) || (!TextUtils.isEmpty(str17) && str17.toLowerCase().startsWith(lowerCase4))) {
                                arrayList16.add(O0);
                                xo6Var2.k(j6, O0);
                            }
                        }
                    }
                }
            }
            Collections.sort(arrayList16, new s77(xo6Var2, arrayList15));
            this.M = null;
            this.E0 = null;
            this.Q = null;
            this.N = null;
            this.U = null;
            this.O = null;
            this.T = null;
            this.R = null;
            if (((tubVar4 == null || !tubVar4.megagroup) && !this.q0) || lowerCase4.length() <= 0) {
                W(xo6Var2, arrayList16, true);
                return;
            }
            if (arrayList16.size() < 5) {
                in6 in6Var2 = new in6((Object) this, (Object) arrayList16, (Object) xo6Var2, (byte) 21);
                this.t0 = in6Var2;
                nm.i3(in6Var2, 1000L);
            } else {
                W(xo6Var2, arrayList16, true);
            }
            t77 t77Var2 = new t77(this, tubVar4, lowerCase4, j4, arrayList16, xo6Var2, w1);
            this.I = t77Var2;
            nm.i3(t77Var2, 200L);
        }
    }

    public final void V(vub vubVar) {
        yv1 yv1Var;
        tub tubVar;
        this.f = b6f.w0;
        this.w = vubVar;
        if (!this.l0 && this.A0 != null && (yv1Var = this.K0) != null && (tubVar = yv1Var.e) != null) {
            boolean t = pe2.t(tubVar);
            this.l0 = t;
            if (t) {
                this.y = null;
                f();
                this.Z.O(false);
                R(this.A0);
            }
        }
        String str = this.d0;
        if (str != null) {
            U(str, this.g0, this.h0, this.f0, this.e0);
        }
    }

    public final void W(xo6 xo6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof tub) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof qzc) {
                    qzc qzcVar = (qzc) tLObject;
                    if (qzcVar.bot || n6f.C(qzcVar.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.H = xo6Var;
        in6 in6Var = this.t0;
        if (in6Var != null) {
            nm.r(in6Var);
            this.t0 = null;
        }
        this.V = null;
        this.E0 = null;
        if (z) {
            f();
            this.Z.O(!this.y.isEmpty());
        }
    }

    @Override // of9
    public final int b() {
        int K = K();
        this.Q0 = K;
        return K;
    }

    @Override // of9
    public final int d(int i) {
        if (this.J != null) {
            if (i < 2) {
                return 6;
            }
            i -= 2;
        }
        if (this.E0 != null) {
            return 4;
        }
        if (this.A0 != null && !this.l0) {
            return 3;
        }
        if (this.V == null) {
            ArrayList arrayList = this.Q;
            return (arrayList == null || i < 0 || i >= arrayList.size()) ? 0 : 5;
        }
        if (i == 0) {
            return (this.X == null && this.Y == null) ? 1 : 2;
        }
        return 1;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        sx6 sx6Var;
        if (i == yv7.a2 || i == yv7.b2) {
            ArrayList arrayList = this.E0;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = this.G0;
            if (arrayList2.isEmpty() || !this.s0) {
                return;
            }
            arrayList2.remove((String) objArr[0]);
            if (arrayList2.isEmpty()) {
                this.Z.O(K() > 0);
                return;
            }
            return;
        }
        if (i == yv7.Z0) {
            sx6 sx6Var2 = this.J0;
            if (sx6Var2 != null) {
                nm.h3(sx6Var2);
                this.J0 = null;
                return;
            }
            return;
        }
        if (i == yv7.z0 && ((Integer) objArr[0]).intValue() == 0 && (sx6Var = this.J0) != null) {
            nm.h3(sx6Var);
            this.J0 = null;
        }
    }

    @Override // of9
    public final void f() {
        oy6 oy6Var;
        String str;
        String str2;
        int i = this.Q0;
        jf4 jf4Var = this.Z;
        int i2 = 0;
        if (i != -1 && this.O0 != null) {
            int K = K();
            this.Q0 = K;
            boolean z = i != K;
            int min = Math.min(i, K);
            Object[] objArr = new Object[K];
            for (int i3 = 0; i3 < K; i3++) {
                objArr[i3] = J(i3);
            }
            while (i2 < min) {
                if (i2 >= 0) {
                    Object[] objArr2 = this.O0;
                    if (i2 < objArr2.length && i2 < K) {
                        Object obj = objArr2[i2];
                        Object obj2 = objArr[i2];
                        if (!(obj instanceof p99)) {
                            if (obj != obj2 && ((!(obj instanceof w77) || !(obj2 instanceof w77) || ((w77) obj).a != ((w77) obj2).a) && ((!(obj instanceof qzc) || !(obj2 instanceof qzc) || ((qzc) obj).id != ((qzc) obj2).id) && ((!(obj instanceof tub) || !(obj2 instanceof tub) || ((tub) obj).id != ((tub) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof oy6) && (obj2 instanceof oy6) && (str = (oy6Var = (oy6) obj).b) != null) {
                                    oy6 oy6Var2 = (oy6) obj2;
                                    if (str.equals(oy6Var2.b) && (str2 = oy6Var.a) != null && str2.equals(oy6Var2.a)) {
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                }
                g(i2);
                z = true;
                i2++;
            }
            q(min, i - min);
            p(min, K - min);
            if (z && jf4Var != null) {
                jf4Var.R();
            }
            this.O0 = objArr;
            return;
        }
        if (jf4Var != null) {
            this.Q0 = K();
            jf4Var.R();
        }
        super.f();
        int K2 = K();
        this.Q0 = K2;
        this.O0 = new Object[K2];
        while (true) {
            Object[] objArr3 = this.O0;
            if (i2 >= objArr3.length) {
                return;
            }
            objArr3[i2] = J(i2);
            i2++;
        }
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        yv1 yv1Var;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        float f;
        String str = this.J;
        int i2 = str != null ? i - 2 : i;
        int i3 = kg9Var.f;
        View view = kg9Var.a;
        if (i3 == 4) {
            uab uabVar = (uab) view;
            if (i2 < 0 || i2 >= this.E0.size()) {
                return;
            }
            w77 w77Var = (w77) this.E0.get(i2);
            TLRPC.Document document = w77Var.a;
            Object obj = w77Var.b;
            qt8 qt8Var = uabVar.n;
            cg0 cg0Var = uabVar.a;
            uabVar.c = obj;
            boolean j4 = xa7.j4(document);
            uabVar.s = j4;
            if (j4) {
                qt8Var.setColor(aje.v0(null, aje.X5, false));
                qt8Var.L = true;
                qt8Var.M = false;
                qt8Var.invalidate();
            }
            TLRPC.PhotoSize y = og4.y(document.thumbs, 90, false, null, false);
            lob f2 = at3.f(document, aje.U6, 1.0f, uabVar.w);
            if (!xa7.p(document)) {
                f = 1.0f;
                if (f2 == null) {
                    cg0Var.o(yt5.c(y, document), null, "webp", null, uabVar.c);
                } else if (y != null) {
                    cg0Var.o(yt5.c(y, document), null, "webp", f2, uabVar.c);
                } else {
                    cg0Var.o(yt5.b(document), null, "webp", f2, uabVar.c);
                }
            } else if (f2 != null) {
                cg0Var.o(yt5.b(document), "80_80", null, f2, uabVar.c);
                f = 1.0f;
            } else if (y != null) {
                f = 1.0f;
                cg0Var.i(yt5.b(document), "80_80", yt5.c(y, document), null, 0, uabVar.c);
            } else {
                f = 1.0f;
                cg0Var.o(yt5.b(document), "80_80", null, null, uabVar.c);
            }
            uabVar.b = document;
            Drawable background = uabVar.getBackground();
            if (background != null) {
                background.setAlpha(yv7.G3);
                cke.x(uabVar, background, aje.nf, null, PorterDuff.Mode.MULTIPLY);
            }
            if (uabVar.s) {
                uabVar.r = true;
            } else {
                uabVar.r = false;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qt8Var.getLayoutParams();
            if (b6f.h(b6f.w0).p()) {
                int M = nm.M(16.0f);
                layoutParams.width = M;
                layoutParams.height = M;
                layoutParams.gravity = 85;
                layoutParams.bottomMargin = nm.M(8.0f);
                layoutParams.rightMargin = nm.M(8.0f);
                qt8Var.setPadding(nm.M(f), nm.M(f), nm.M(f), nm.M(f));
            } else {
                int M2 = nm.M(24.0f);
                layoutParams.width = M2;
                layoutParams.height = M2;
                layoutParams.gravity = 81;
                layoutParams.rightMargin = 0;
                layoutParams.bottomMargin = 0;
                qt8Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
            }
            qt8Var.setLocked(!b6f.h(b6f.w0).p());
            nm.Y3(qt8Var, uabVar.r, 0.9f, true, false);
            uabVar.invalidate();
            uabVar.setClearsInputField(true);
            return;
        }
        if (i3 == 3) {
            TextView textView = (TextView) view;
            tub tubVar = this.K0.e;
            if (tubVar != null) {
                if (!pe2.N(tubVar) && (tL_chatBannedRights = tubVar.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(ki6.M0(2131749203, null));
                    return;
                } else if (nm.F1(tubVar.banned_rights)) {
                    textView.setText(ki6.M0(2131753920, null));
                    return;
                } else {
                    textView.setText(ki6.a0("AttachInlineRestricted", null, 2131753921, ki6.v(tubVar.banned_rights.until_date)));
                    return;
                }
            }
            return;
        }
        if (i3 == 5) {
            l99 l99Var = (l99) view;
            ArrayList arrayList = this.Q;
            if (arrayList == null || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            l99Var.a((p99) this.Q.get(i2), this.P, false);
            return;
        }
        ArrayList arrayList2 = this.V;
        if (arrayList2 != null) {
            n1c n1cVar = this.X;
            boolean z = (n1cVar == null && this.Y == null) ? false : true;
            if (i3 == 2) {
                if (z) {
                    ((gv0) view).setText(n1cVar != null ? n1cVar.text : this.Y.text);
                    return;
                }
                return;
            } else {
                if (z) {
                    i2--;
                }
                if (i2 < 0 || i2 >= arrayList2.size()) {
                    return;
                }
                ((qy2) view).e((frb) this.V.get(i2), this.A0, this.B0, i2 != this.V.size() - 1, z && i2 == 0, "gif".equals(this.u0));
                return;
            }
        }
        if (i3 == 6) {
            v77 v77Var = (v77) view;
            int i4 = i2 + 2;
            if (i4 == 0) {
                this.K = v77Var;
            } else {
                this.L = v77Var;
            }
            tub tubVar2 = this.p0;
            if (tubVar2 == null && (yv1Var = this.K0) != null) {
                tubVar2 = yv1Var.e;
            }
            v77Var.a(i4, str, tubVar2);
            return;
        }
        if (i3 == 7) {
            return;
        }
        m77 m77Var = (m77) view;
        ArrayList arrayList3 = this.y;
        if (arrayList3 != null) {
            TLObject tLObject = (TLObject) arrayList3.get(i2);
            if (tLObject instanceof qzc) {
                m77Var.setUser((qzc) tLObject);
            } else if (tLObject instanceof tub) {
                m77Var.setChat((tub) tLObject);
            }
        } else {
            ArrayList arrayList4 = this.M;
            if (arrayList4 == null || i2 < 0 || i2 >= arrayList4.size()) {
                ArrayList arrayList5 = this.R;
                if (arrayList5 == null || i2 < 0 || i2 >= arrayList5.size()) {
                    ArrayList arrayList6 = this.N;
                    if (arrayList6 != null && i2 >= 0 && i2 < arrayList6.size()) {
                        ArrayList arrayList7 = this.O;
                        String str2 = (arrayList7 == null || i2 < 0 || i2 >= arrayList7.size()) ? null : (String) this.O.get(i2);
                        ArrayList arrayList8 = this.T;
                        qzc qzcVar = (arrayList8 == null || i2 < 0 || i2 >= arrayList8.size()) ? null : (qzc) this.T.get(i2);
                        ArrayList arrayList9 = this.U;
                        boolean booleanValue = ((arrayList9 == null || i2 < 0 || i2 >= arrayList9.size()) ? null : (Boolean) this.U.get(i2)).booleanValue();
                        String str3 = (String) this.N.get(i2);
                        l77 l77Var = m77Var.b;
                        TextView textView2 = m77Var.c;
                        sd0 sd0Var = m77Var.d;
                        m77Var.a();
                        cg0 cg0Var2 = m77Var.a;
                        if (qzcVar != null) {
                            cg0Var2.setVisibility(0);
                            sd0Var.p(qzcVar);
                            TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
                            if (userProfilePhoto == null || userProfilePhoto.photo_small == null) {
                                cg0Var2.setImageDrawable(sd0Var);
                            } else {
                                cg0Var2.g(qzcVar, sd0Var);
                            }
                        } else {
                            cg0Var2.setVisibility(4);
                        }
                        textView2.setVisibility(0);
                        if (booleanValue) {
                            so2 so2Var = new so2(R.drawable.mini_ephemeral_hidden_14, 0);
                            so2Var.a(aje.u6);
                            so2Var.n = 1;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
                            spannableStringBuilder.append((CharSequence) " *");
                            spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            l77Var.setText(spannableStringBuilder);
                        } else {
                            l77Var.setText(str3);
                        }
                        textView2.setText(nz3.m(str2, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                } else {
                    m77Var.setEmojiSuggestion((oy6) this.R.get(i2));
                }
            } else {
                m77Var.setText((String) this.M.get(i2));
            }
        }
        m77Var.setDivider(false);
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        wie wieVar = this.L0;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    gv0 gv0Var = new gv0(context);
                    TextView textView = new TextView(context);
                    gv0Var.a = textView;
                    textView.setTextSize(1, 15.0f);
                    cke.X(textView, aje.of, null);
                    textView.setTypeface(nm.o());
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setMaxLines(1);
                    textView.setGravity(ki6.a0 ? 5 : 3);
                    gv0Var.addView(textView, nqh.d(-2, -2.0f, (ki6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    view = gv0Var;
                } else if (i == 3) {
                    TextView textView2 = new TextView(context);
                    textView2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                    textView2.setTextSize(1, 14.0f);
                    cke.X(textView2, aje.t6, wieVar);
                    view = textView2;
                } else if (i != 5) {
                    boolean z = this.s;
                    if (i == 6) {
                        view2 = new v77(wieVar, context, z);
                    } else if (i != 7) {
                        uab uabVar = new uab(context);
                        uabVar.w = wieVar;
                        cg0 cg0Var = new cg0(context);
                        uabVar.a = cg0Var;
                        cg0Var.setAspectFit(true);
                        cg0Var.setLayerNum(1);
                        uabVar.addView(cg0Var, nqh.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                        uabVar.setFocusable(true);
                        qt8 qt8Var = new qt8(1, null, context);
                        uabVar.n = qt8Var;
                        qt8Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
                        qt8Var.setImageReceiver(cg0Var.getImageReceiver());
                        uabVar.addView(qt8Var, nqh.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                        view = uabVar;
                    } else {
                        View g82Var = new g82(context, (byte) 14);
                        ColorDrawable colorDrawable = new ColorDrawable(z ? aje.q1(0.15f, -1) : aje.u0(aje.U6, wieVar));
                        if (!z) {
                            cke.x(g82Var, colorDrawable, aje.U6, wieVar, PorterDuff.Mode.SRC_IN);
                        }
                        vo2 vo2Var = new vo2(colorDrawable, aje.X0(context, R.drawable.greydivider, aje.u0(aje.V6, wieVar)), 0, 0);
                        vo2Var.x = true;
                        g82Var.setBackground(vo2Var);
                        view = g82Var;
                    }
                } else {
                    view = new l99(wieVar, context, false);
                }
            } else {
                qy2 qy2Var = new qy2(context);
                qy2Var.setDelegate(new n77(this));
                view2 = qy2Var;
            }
            view = view2;
        } else {
            m77 m77Var = new m77(context, wieVar);
            m77Var.setIsDarkTheme(false);
            view = m77Var;
        }
        return new ue9(view);
    }
}
