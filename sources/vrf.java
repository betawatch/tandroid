// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.Log;
import android.view.View;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import j$.util.DesugarCollections;
import java.io.InputStreamReader;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.xml.sax.Attributes;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vrf implements j23, Continuation, xnc, prd, a22, r95, wua, i60, kc3, h07, xf2, me9, cf8, fo2 {
    public static vrf b;
    public final /* synthetic */ byte a;
    public static final vrf c = new vrf(1);
    public static final vrf d = new vrf(2);
    public static final vrf e = new vrf(3);
    public static final /* synthetic */ vrf f = new vrf(4);
    public static final vrf h = new vrf(5);
    public static final vrf n = new vrf(6);
    public static final vrf r = new vrf(7);
    public static final vrf s = new vrf(8);
    public static final vrf w = new vrf(9);
    public static final vrf x = new vrf(10);
    public static final /* synthetic */ vrf y = new vrf(11);
    public static final vrf H = new vrf(12);
    public static final /* synthetic */ vrf I = new vrf(13);

    public /* synthetic */ vrf(byte b2) {
        this.a = b2;
    }

    public static synchronized void A4() {
        synchronized (vrf.class) {
            if (b == null) {
                b = new vrf((byte) 0);
            }
        }
    }

    public static eua K1(sye syeVar) {
        return new eua(System.currentTimeMillis() + 3600000, new z50(8), new c30(true, false, false), 10.0d, 1.2d, 60);
    }

    public static e23 i4(Editable editable, int i) {
        e23[] e23VarArr = (e23[]) editable.getSpans(0, editable.length(), e23.class);
        if (e23VarArr.length == 0) {
            return null;
        }
        for (int length = e23VarArr.length; length > 0; length--) {
            int i2 = length - 1;
            if (editable.getSpanFlags(e23VarArr[i2]) == 17) {
                e23 e23Var = e23VarArr[i2];
                if (e23Var.a == i) {
                    return e23Var;
                }
            }
        }
        return null;
    }

    public static boolean j4(boolean z, String str, Editable editable, Attributes attributes) {
        byte b2;
        Object obj = null;
        boolean z2 = false;
        if (str.startsWith("animated-emoji")) {
            if (z) {
                String a = d23.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new co(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), co.class);
                if (spans.length != 0) {
                    int length = spans.length;
                    while (true) {
                        if (length <= 0) {
                            break;
                        }
                        int i = length - 1;
                        if (editable.getSpanFlags(spans[i]) == 17) {
                            obj = spans[i];
                            break;
                        }
                        length--;
                    }
                }
                Object obj2 = (co) obj;
                if (obj2 != null) {
                    int spanStart = editable.getSpanStart(obj2);
                    editable.removeSpan(obj2);
                    if (spanStart != editable.length()) {
                        editable.setSpan(obj2, spanStart, editable.length(), 33);
                        return true;
                    }
                    return true;
                }
            }
            return false;
        }
        if (str.equals("spoiler")) {
            if (z) {
                editable.setSpan(new e23(0), editable.length(), editable.length(), 17);
                return true;
            }
            Object i4 = i4(editable, 0);
            if (i4 != null) {
                int spanStart2 = editable.getSpanStart(i4);
                editable.removeSpan(i4);
                if (spanStart2 != editable.length()) {
                    editable.setSpan(i4, spanStart2, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        }
        if (str.equals("pre")) {
            if (z) {
                String a2 = d23.a("language", attributes);
                if (a2 == null) {
                    a2 = d23.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = d23.a("lng", attributes);
                }
                editable.setSpan(new e23(a2), editable.length(), editable.length(), 17);
                return true;
            }
            Object i42 = i4(editable, 1);
            if (i42 != null) {
                int spanStart3 = editable.getSpanStart(i42);
                editable.removeSpan(i42);
                if (spanStart3 != editable.length()) {
                    editable.setSpan(i42, spanStart3, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        }
        if (!str.equals("blockquote")) {
            if (str.equals("details")) {
                if (z) {
                    editable.setSpan(new e23(3), editable.length(), editable.length(), 17);
                    return true;
                }
                Object i43 = i4(editable, 3);
                if (i43 != null) {
                    int spanStart4 = editable.getSpanStart(i43);
                    editable.removeSpan(i43);
                    if (spanStart4 != editable.length()) {
                        editable.setSpan(i43, spanStart4, editable.length(), 33);
                    }
                    return true;
                }
            }
            return false;
        }
        if (z) {
            String a3 = d23.a("class", attributes);
            if (d23.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                z2 = true;
            }
            editable.setSpan(new e23(z2 ? 3 : 2), editable.length(), editable.length(), 17);
            return true;
        }
        e23[] e23VarArr = (e23[]) editable.getSpans(0, editable.length(), e23.class);
        for (int length2 = e23VarArr.length - 1; length2 >= 0; length2--) {
            e23 e23Var = e23VarArr[length2];
            if (editable.getSpanFlags(e23Var) == 17 && ((b2 = e23Var.a) == 2 || b2 == 3)) {
                obj = e23Var;
                break;
            }
        }
        if (obj != null) {
            int spanStart5 = editable.getSpanStart(obj);
            editable.removeSpan(obj);
            if (spanStart5 != editable.length()) {
                editable.setSpan(obj, spanStart5, editable.length(), 33);
                return true;
            }
            return true;
        }
        return false;
    }

    public static void s4(JsonReader jsonReader, z06 z06Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                xlb xlbVar = null;
                while (jsonReader.hasNext()) {
                    String nextName = jsonReader.nextName();
                    if (nextName.equals("BASE-ID") && jsonReader.peek().equals(JsonToken.STRING)) {
                        str = jsonReader.nextString();
                    } else if (nextName.equals("ID") && jsonReader.peek().equals(JsonToken.STRING)) {
                        str2 = jsonReader.nextString();
                    } else if (nextName.equals("URI-REPLACEMENT") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                        jsonReader.beginObject();
                        HashMap hashMap = new HashMap();
                        HashMap hashMap2 = new HashMap();
                        HashMap hashMap3 = new HashMap();
                        String str3 = null;
                        while (jsonReader.hasNext()) {
                            String nextName2 = jsonReader.nextName();
                            if (nextName2.equals("HOST") && jsonReader.peek().equals(JsonToken.STRING)) {
                                str3 = jsonReader.nextString();
                                if (str3.isEmpty()) {
                                    throw bf8.c("The HOST string is present but empty");
                                }
                            } else if (nextName2.equals("PARAMS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName3 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        hashMap.put(nextName3, jsonReader.nextString());
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else if (nextName2.equals("PER-VARIANT-URIS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName4 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        hashMap2.put(nextName4, Uri.parse(jsonReader.nextString()));
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else if (nextName2.equals("PER-RENDITION-URIS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName5 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        hashMap3.put(nextName5, Uri.parse(jsonReader.nextString()));
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        xlbVar = new xlb(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str == null) {
                    throw bf8.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
                if (str2 == null) {
                    throw bf8.c("ID field is missing in a PATHWAY-CLONE object");
                }
                if (xlbVar == null) {
                    throw bf8.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                }
                z06Var.c(new wlb(str, str2, xlbVar));
                z = true;
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!z) {
            throw bf8.c("The PATHWAY-CLONES array is present but empty");
        }
    }

    public static void t4(JsonReader jsonReader, z06 z06Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (!hashSet.add(nextString)) {
                    throw bf8.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
                z06Var.c(nextString);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (hashSet.isEmpty()) {
            throw bf8.c("The PATHWAY-PRIORITY array is present but empty");
        }
    }

    @Override // xf2
    public final boolean A(eg2 eg2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override // xf2
    public final void A0(eg2 eg2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // h07
    public final long B() {
        throw new NoSuchElementException();
    }

    @Override // a22
    public final boolean B0() {
        return false;
    }

    @Override // xf2
    public final void C0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void C1(eg2 eg2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void D(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    public final boolean D1(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    @Override // xf2
    public final void E(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void E1(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void F(eg2 eg2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // a22
    public final boolean F0() {
        return false;
    }

    public final void F1(String str) {
        if (D1(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override // xf2
    public final boolean G() {
        byte b2 = this.a;
        return false;
    }

    @Override // xf2
    public final boolean G0(eg2 eg2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // xf2
    public final void G1(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void H(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final cv8 H1() {
        byte b2 = this.a;
        return null;
    }

    @Override // xf2
    public final boolean I() {
        byte b2 = this.a;
        return false;
    }

    @Override // xf2
    public final void I0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void I1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final boolean J1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // a22
    public final nx1 K() {
        return null;
    }

    @Override // i60
    public final void L(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            wo6.j("Illegal use of DownsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            wo6.j(dg9.m(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
            return;
        }
        int remaining = shortBuffer.remaining() / i3;
        int ceil = (int) Math.ceil((i2 / i) * remaining);
        int i4 = remaining - ceil;
        float f2 = ceil;
        float f3 = f2 / f2;
        float f4 = i4;
        float f5 = f4 / f4;
        while (ceil > 0 && i4 > 0) {
            if (f3 >= f5) {
                shortBuffer2.put(shortBuffer.get());
                if (i3 == 2) {
                    shortBuffer2.put(shortBuffer.get());
                }
                ceil--;
                f3 = ceil / f2;
            } else {
                shortBuffer.position(shortBuffer.position() + i3);
                i4--;
                f5 = i4 / f4;
            }
        }
    }

    @Override // xf2
    public final void L0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void M0(eg2 eg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void M1(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override // xf2
    public final void O(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final String O0(eg2 eg2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // xf2
    public final int P(eg2 eg2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // xf2
    public final void P0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void Q(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final boolean Q0(eg2 eg2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // xf2
    public final boolean Q1(fi7 fi7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // xf2
    public final iy1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override // xf2
    public final void R0() {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void R1(eg2 eg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void S(fi7 fi7Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void S0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void S1(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void T(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void T0(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final boolean T1(eg2 eg2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // xf2
    public final void U(eg2 eg2Var, ad8 ad8Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void V(eg2 eg2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void V0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final boolean V1(eg2 eg2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // xf2
    public final void W(int i) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final boolean X() {
        byte b2 = this.a;
        return false;
    }

    @Override // xf2
    public final void X0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final CharacterStyle Y(eg2 eg2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // a22
    public final boolean Y0() {
        return false;
    }

    @Override // xf2
    public final void Z0(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void Z1(eg2 eg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // a22
    public final boolean a0() {
        return true;
    }

    @Override // xf2
    public final void a2() {
        byte b2 = this.a;
    }

    @Override // xnc
    public final Object apply(Object obj) {
        switch (this.a) {
        }
        return (byte[]) obj;
    }

    @Override // xf2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // xf2
    public final boolean b0() {
        byte b2 = this.a;
        return false;
    }

    @Override // cf8
    public final Object b1(Uri uri, qc3 qc3Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(qc3Var));
        try {
            if (!jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                throw bf8.c("Steering manifest JSON should be an object at root");
            }
            z06 z06Var = new z06(4);
            z06 z06Var2 = new z06(4);
            jsonReader.beginObject();
            Uri uri2 = null;
            int i = 1;
            long j = -9223372036854775807L;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                if (nextName.equals("VERSION") && jsonReader.peek().equals(JsonToken.NUMBER)) {
                    i = jsonReader.nextInt();
                } else if (nextName.equals("TTL") && jsonReader.peek().equals(JsonToken.NUMBER)) {
                    j = jsonReader.nextInt() * 1000;
                } else if (nextName.equals("RELOAD-URI") && jsonReader.peek().equals(JsonToken.STRING)) {
                    uri2 = Uri.parse(jsonReader.nextString());
                } else if (nextName.equals("PATHWAY-PRIORITY") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                    t4(jsonReader, z06Var);
                } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                    s4(jsonReader, z06Var2);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            zq9 g = z06Var.g();
            if (g.isEmpty()) {
                throw bf8.c("PATHWAY-PRIORITY field is missing");
            }
            ylb ylbVar = new ylb(i, j, uri2, g, z06Var2.g());
            jsonReader.close();
            return ylbVar;
        } catch (Throwable th) {
            try {
                jsonReader.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // xf2
    public final void b2(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void c0(fi7 fi7Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void c1(eg2 eg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // kc3
    public final mc3 createDataSource() {
        return new nj4(false);
    }

    @Override // a22
    public final boolean d() {
        return false;
    }

    @Override // xf2
    public final void d0(String str) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void d1(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void d2(eg2 eg2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // a22
    public final int e() {
        return 0;
    }

    @Override // xf2
    public final void e0(eg2 eg2Var, int i) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final boolean e1() {
        byte b2 = this.a;
        return false;
    }

    @Override // xf2
    public final boolean e2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // xf2
    public final boolean f() {
        byte b2 = this.a;
        return true;
    }

    @Override // xf2
    public final /* synthetic */ boolean f1(fi7 fi7Var) {
        byte b2 = this.a;
        return ds1.a(fi7Var);
    }

    @Override // xf2
    public final boolean f2(eg2 eg2Var, fi7 fi7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // a22
    public final TLRPC.Peer g() {
        return null;
    }

    @Override // xf2
    public final void g0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final boolean g1(eg2 eg2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // xf2
    public final void g2() {
        byte b2 = this.a;
    }

    @Override // me9
    public final Object get() {
        dcd dcdVar = new dcd();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            uod.j("Null flags");
            return null;
        }
        hashMap.put(v39.a, new gd0(30000L, 86400000L, set));
        if (set == null) {
            uod.j("Null flags");
            return null;
        }
        hashMap.put(v39.c, new gd0(1000L, 86400000L, set));
        if (set == null) {
            uod.j("Null flags");
            return null;
        }
        Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(ica.b)));
        if (unmodifiableSet == null) {
            uod.j("Null flags");
            return null;
        }
        hashMap.put(v39.b, new gd0(86400000L, 86400000L, unmodifiableSet));
        if (hashMap.keySet().size() >= v39.values().length) {
            return new fd0(dcdVar, hashMap);
        }
        w5c.h("Not all priorities have been configured");
        return null;
    }

    @Override // xf2
    public final void h1(eg2 eg2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final n6c h2() {
        byte b2 = this.a;
        return null;
    }

    @Override // xf2
    public final boolean i0(eg2 eg2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // xf2
    public final void i2(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void j() {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void j0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void j1(ci7 ci7Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void k(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override // wua
    public final eua k1(sye syeVar, JSONObject jSONObject) {
        return K1(syeVar);
    }

    @Override // xf2
    public final void l0(eg2 eg2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final boolean m0(eg2 eg2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // xf2
    public final void n0(eg2 eg2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // h07
    public final boolean next() {
        return false;
    }

    @Override // xf2
    public final void o(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void o0() {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void o1(eg2 eg2Var, int i) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final boolean p0(eg2 eg2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // xf2
    public final void p1(eg2 eg2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void q() {
        byte b2 = this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0451 A[ADDED_TO_REGION, LOOP:13: B:217:0x0451->B:231:0x0488, LOOP_START, PHI: r7
      0x0451: PHI (r7v19 int) = (r7v10 int), (r7v20 int) binds: [B:216:0x044f, B:231:0x0488] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x036e  */
    @Override // prd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mm0 q0(String str, wh0 wh0Var, EnumMap enumMap) {
        int i;
        int i2;
        int i3;
        int i4;
        lm0 lm0Var;
        int i5;
        int i6;
        int i7;
        lm0 b2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int length;
        q5b q5bVar;
        byte b3 = this.a;
        int i14 = 1;
        int i15 = 2;
        ja4 ja4Var = ja4.a;
        byte b4 = 0;
        switch (b3) {
            case 14:
                ja4 ja4Var2 = ja4.b;
                Charset forName = enumMap.containsKey(ja4Var2) ? Charset.forName(enumMap.get(ja4Var2).toString()) : null;
                int parseInt = enumMap.containsKey(ja4Var) ? Integer.parseInt(enumMap.get(ja4Var).toString()) : 33;
                ja4 ja4Var3 = ja4.n;
                int parseInt2 = enumMap.containsKey(ja4Var3) ? Integer.parseInt(enumMap.get(ja4Var3).toString()) : 0;
                if (wh0Var == wh0.a) {
                    byte[] bytes = str.getBytes(forName != null ? forName : StandardCharsets.ISO_8859_1);
                    xjb xjbVar = xjb.f;
                    byte b5 = 46;
                    int i16 = 3;
                    if (forName != null) {
                        pn1 a = pn1.a(forName);
                        if (a != null) {
                            int i17 = a.a[0];
                            xec xecVar = xjbVar.e(4, 0).b;
                            if (i17 < 0) {
                                xecVar.getClass();
                                q5bVar = new q5b(xecVar, 0, 3);
                                length = 3;
                            } else if (i17 <= 999999) {
                                byte[] bytes2 = Integer.toString(i17).getBytes(StandardCharsets.ISO_8859_1);
                                int length2 = bytes2.length;
                                xecVar.getClass();
                                q5b q5bVar2 = new q5b(xecVar, length2, 3);
                                int length3 = bytes2.length;
                                int i18 = 0;
                                while (i18 < length3) {
                                    q5b q5bVar3 = new q5b(q5bVar2, bytes2[i18] - 46, 4);
                                    i18++;
                                    q5bVar2 = q5bVar3;
                                }
                                length = (bytes2.length << 2) + 3;
                                q5bVar = q5bVar2;
                            } else {
                                wo6.j("ECI code must be between 0 and 999999");
                            }
                            xjbVar = new xjb(q5bVar, xjbVar.a, 0, xjbVar.d + length);
                        } else {
                            wo6.i(forName, "No ECI code for character set ");
                        }
                    }
                    List<xjb> singletonList = Collections.singletonList(xjbVar);
                    int i19 = 0;
                    while (true) {
                        if (i19 < bytes.length) {
                            int i20 = i19 + 1;
                            byte b6 = i20 < bytes.length ? bytes[i20] : b4;
                            byte b7 = bytes[i19];
                            if (b7 == 13) {
                                if (b6 == 10) {
                                    i12 = i15;
                                }
                                i12 = 0;
                            } else if (b7 == 44) {
                                if (b6 == 32) {
                                    i12 = r7;
                                }
                                i12 = 0;
                            } else if (b7 != b5) {
                                if (b7 == 58 && b6 == 32) {
                                    i12 = 5;
                                }
                                i12 = 0;
                            } else {
                                if (b6 == 32) {
                                    i12 = 3;
                                }
                                i12 = 0;
                            }
                            if (i12 > 0) {
                                LinkedList linkedList = new LinkedList();
                                for (xjb xjbVar2 : singletonList) {
                                    xjb b8 = xjbVar2.b(i19);
                                    linkedList.add(b8.d(r7, i12));
                                    if (xjbVar2.a != r7) {
                                        linkedList.add(b8.e(r7, i12));
                                    }
                                    if (i12 == 3 || i12 == r7) {
                                        linkedList.add(b8.d(i15, 16 - i12).d(i15, i14));
                                    }
                                    if (xjbVar2.c > 0) {
                                        linkedList.add(xjbVar2.a(i19).a(i20));
                                    }
                                }
                                singletonList = ms5.a(linkedList);
                                i13 = i14;
                                i19 = i20;
                            } else {
                                LinkedList linkedList2 = new LinkedList();
                                for (xjb xjbVar3 : singletonList) {
                                    char c2 = (char) (bytes[i19] & 255);
                                    int[][] iArr = ms5.c;
                                    int i21 = xjbVar3.a;
                                    int i22 = iArr[i21][c2] > 0 ? i14 : 0;
                                    int i23 = i14;
                                    int i24 = 0;
                                    xjb xjbVar4 = null;
                                    while (i24 <= r7) {
                                        int i25 = iArr[i24][c2];
                                        if (i25 > 0) {
                                            if (xjbVar4 == null) {
                                                xjbVar4 = xjbVar3.b(i19);
                                            }
                                            xjb xjbVar5 = xjbVar4;
                                            if (i22 == 0 || i24 == i21 || i24 == i15) {
                                                linkedList2.add(xjbVar5.d(i24, i25));
                                            }
                                            if (i22 == 0 && ms5.d[i21][i24] >= 0) {
                                                linkedList2.add(xjbVar5.e(i24, i25));
                                            }
                                            xjbVar4 = xjbVar5;
                                        }
                                        i24++;
                                        i15 = 2;
                                        r7 = 4;
                                    }
                                    if (xjbVar3.c > 0 || iArr[i21][c2] == 0) {
                                        linkedList2.add(xjbVar3.a(i19));
                                    }
                                    i14 = i23;
                                    i15 = 2;
                                    r7 = 4;
                                }
                                i13 = i14;
                                singletonList = ms5.a(linkedList2);
                            }
                            i19++;
                            i14 = i13;
                            i15 = 2;
                            r7 = 4;
                            b4 = 0;
                            b5 = 46;
                        } else {
                            int i26 = i14;
                            xjb xjbVar6 = (xjb) Collections.min(singletonList, new y77((byte) 8));
                            xjbVar6.getClass();
                            ArrayList arrayList = new ArrayList();
                            for (xec xecVar2 = xjbVar6.b(bytes.length).b; xecVar2 != null; xecVar2 = xecVar2.a) {
                                arrayList.add(xecVar2);
                            }
                            lm0 lm0Var2 = new lm0();
                            for (int size = arrayList.size() - 1; size >= 0; size--) {
                                ((xec) arrayList.get(size)).a(lm0Var2, bytes);
                            }
                            int i27 = lm0Var2.b;
                            int i28 = 11;
                            int z = yz6.z(i27, parseInt, 100, 11);
                            int i29 = i27 + z;
                            int[] iArr2 = n1e.a;
                            if (parseInt2 != 0) {
                                i5 = parseInt2 < 0 ? i26 : 0;
                                i6 = Math.abs(parseInt2);
                                if (i6 <= (i5 != 0 ? 4 : 32)) {
                                    i7 = ((i5 != 0 ? 88 : j38.w1) + (i6 << 4)) * i6;
                                    i4 = iArr2[i6];
                                    int i30 = i7 - (i7 % i4);
                                    lm0Var = n1e.c(lm0Var2, i4);
                                    int i31 = lm0Var.b;
                                    if (z + i31 <= i30) {
                                        if (i5 != 0 && i31 > (i4 << 6)) {
                                            wo6.j("Data to large for user specified layer");
                                        }
                                        lm0 b9 = n1e.b(lm0Var, i7, i4);
                                        int i32 = lm0Var.b / i4;
                                        lm0 lm0Var3 = new lm0();
                                        if (i5 == 0) {
                                            lm0Var3.b(i6 - 1, 2);
                                            lm0Var3.b(i32 - 1, 6);
                                            b2 = n1e.b(lm0Var3, 28, 4);
                                        } else {
                                            lm0Var3.b(i6 - 1, 5);
                                            lm0Var3.b(i32 - 1, 11);
                                            b2 = n1e.b(lm0Var3, 40, 4);
                                            i28 = 14;
                                        }
                                        int i33 = i28 + (i6 << 2);
                                        int[] iArr3 = new int[i33];
                                        if (i5 == 0) {
                                            for (int i34 = 0; i34 < i33; i34++) {
                                                iArr3[i34] = i34;
                                            }
                                            i8 = i33;
                                        } else {
                                            int i35 = i33 / 2;
                                            i8 = i33 + 1 + (((i35 - 1) / 15) << 1);
                                            int i36 = i8 / 2;
                                            for (int i37 = 0; i37 < i35; i37++) {
                                                iArr3[(i35 - i37) - 1] = (i36 - r10) - 1;
                                                iArr3[i35 + i37] = (i37 / 15) + i37 + i36 + 1;
                                            }
                                        }
                                        mm0 mm0Var = new mm0(i8, i8);
                                        int i38 = 0;
                                        for (i9 = 0; i9 < i6; i9++) {
                                            int i39 = ((i6 - i9) << 2) + (i5 != 0 ? 9 : 12);
                                            for (int i40 = 0; i40 < i39; i40++) {
                                                int i41 = i40 << 1;
                                                for (int i42 = 0; i42 < 2; i42++) {
                                                    if (b9.d(i38 + i41 + i42)) {
                                                        int i43 = i9 << 1;
                                                        mm0Var.c(iArr3[i43 + i42], iArr3[i43 + i40]);
                                                    }
                                                    if (b9.d((i39 << 1) + i38 + i41 + i42)) {
                                                        int i44 = i9 << 1;
                                                        mm0Var.c(iArr3[i44 + i40], iArr3[((i33 - 1) - i44) - i42]);
                                                    }
                                                    if (b9.d((i39 << 2) + i38 + i41 + i42)) {
                                                        int i45 = (i33 - 1) - (i9 << 1);
                                                        mm0Var.c(iArr3[i45 - i42], iArr3[i45 - i40]);
                                                    }
                                                    if (b9.d((i39 * 6) + i38 + i41 + i42)) {
                                                        int i46 = i9 << 1;
                                                        mm0Var.c(iArr3[((i33 - 1) - i46) - i40], iArr3[i46 + i42]);
                                                    }
                                                }
                                            }
                                            i38 += i39 << 3;
                                        }
                                        int i47 = i8 / 2;
                                        int i48 = 0;
                                        if (i5 == 0) {
                                            while (i48 < 7) {
                                                int i49 = (i47 - 3) + i48;
                                                if (b2.d(i48)) {
                                                    mm0Var.c(i49, i47 - 5);
                                                }
                                                if (b2.d(i48 + 7)) {
                                                    mm0Var.c(i47 + 5, i49);
                                                }
                                                if (b2.d(20 - i48)) {
                                                    mm0Var.c(i49, i47 + 5);
                                                }
                                                if (b2.d(27 - i48)) {
                                                    mm0Var.c(i47 - 5, i49);
                                                }
                                                i48++;
                                            }
                                        } else {
                                            while (i48 < 10) {
                                                int i50 = (i48 / 5) + (i47 - 5) + i48;
                                                if (b2.d(i48)) {
                                                    mm0Var.c(i50, i47 - 7);
                                                }
                                                if (b2.d(i48 + 10)) {
                                                    mm0Var.c(i47 + 7, i50);
                                                }
                                                if (b2.d(29 - i48)) {
                                                    mm0Var.c(i50, i47 + 7);
                                                }
                                                if (b2.d(39 - i48)) {
                                                    mm0Var.c(i47 - 7, i50);
                                                }
                                                i48++;
                                            }
                                        }
                                        if (i5 == 0) {
                                            n1e.a(mm0Var, i47, 5);
                                        } else {
                                            n1e.a(mm0Var, i47, 7);
                                            int i51 = 0;
                                            int i52 = 0;
                                            while (i51 < (i33 / 2) - 1) {
                                                for (int i53 = i47 & 1; i53 < i8; i53 += 2) {
                                                    int i54 = i47 - i52;
                                                    mm0Var.c(i54, i53);
                                                    int i55 = i47 + i52;
                                                    mm0Var.c(i55, i53);
                                                    mm0Var.c(i53, i54);
                                                    mm0Var.c(i53, i55);
                                                }
                                                i51 += 15;
                                                i52 += 16;
                                            }
                                        }
                                        int i56 = mm0Var.a;
                                        i10 = mm0Var.b;
                                        int max = Math.max(0, i56);
                                        int max2 = Math.max(0, i10);
                                        int min = Math.min(max / i56, max2 / i10);
                                        int i57 = (max - (i56 * min)) / 2;
                                        int i58 = (max2 - (i10 * min)) / 2;
                                        mm0 mm0Var2 = new mm0(max, max2);
                                        i11 = 0;
                                        while (i11 < i10) {
                                            int i59 = i57;
                                            int i60 = 0;
                                            while (i60 < i56) {
                                                if (mm0Var.b(i60, i11)) {
                                                    mm0Var2.d(i59, i58, min, min);
                                                }
                                                i60++;
                                                i59 += min;
                                            }
                                            i11++;
                                            i58 += min;
                                        }
                                        return mm0Var2;
                                    }
                                    wo6.j("Data to large for user specified layer");
                                } else {
                                    wo6.j(rl4.p(parseInt2, "Illegal value ", " for layers"));
                                }
                            } else {
                                int i61 = 0;
                                lm0 lm0Var4 = null;
                                int i62 = 0;
                                while (i61 <= 32) {
                                    int i63 = i61 <= i16 ? i26 : 0;
                                    if (i63 != 0) {
                                        i = i61 + 1;
                                        i2 = 88;
                                    } else {
                                        i = i61;
                                        i2 = j38.w1;
                                    }
                                    int i64 = (i2 + (i << 4)) * i;
                                    if (i29 > i64) {
                                        i3 = i62;
                                    } else {
                                        if (lm0Var4 == null || i62 != iArr2[i]) {
                                            i3 = iArr2[i];
                                            lm0Var4 = n1e.c(lm0Var2, i3);
                                        } else {
                                            i3 = i62;
                                        }
                                        int i65 = i64 - (i64 % i3);
                                        if ((i63 == 0 || lm0Var4.b <= (i3 << 6)) && lm0Var4.b + z <= i65) {
                                            i4 = i3;
                                            lm0Var = lm0Var4;
                                            i5 = i63;
                                            i6 = i;
                                            i7 = i64;
                                            lm0 b92 = n1e.b(lm0Var, i7, i4);
                                            int i322 = lm0Var.b / i4;
                                            lm0 lm0Var32 = new lm0();
                                            if (i5 == 0) {
                                            }
                                            int i332 = i28 + (i6 << 2);
                                            int[] iArr32 = new int[i332];
                                            if (i5 == 0) {
                                            }
                                            mm0 mm0Var3 = new mm0(i8, i8);
                                            int i382 = 0;
                                            while (i9 < i6) {
                                            }
                                            int i472 = i8 / 2;
                                            int i482 = 0;
                                            if (i5 == 0) {
                                            }
                                            if (i5 == 0) {
                                            }
                                            int i562 = mm0Var3.a;
                                            i10 = mm0Var3.b;
                                            int max3 = Math.max(0, i562);
                                            int max22 = Math.max(0, i10);
                                            int min2 = Math.min(max3 / i562, max22 / i10);
                                            int i572 = (max3 - (i562 * min2)) / 2;
                                            int i582 = (max22 - (i10 * min2)) / 2;
                                            mm0 mm0Var22 = new mm0(max3, max22);
                                            i11 = 0;
                                            while (i11 < i10) {
                                            }
                                            return mm0Var22;
                                        }
                                    }
                                    i61++;
                                    i16 = 3;
                                    i62 = i3;
                                }
                                wo6.j("Data too large for an Aztec code");
                            }
                        }
                    }
                } else {
                    wo6.i(wh0Var, "Can only encode AZTEC, but got ");
                }
                return null;
            default:
                if (str.isEmpty()) {
                    wo6.j("Found empty contents");
                } else if (wh0Var == wh0.d) {
                    tb4 valueOf = enumMap.containsKey(ja4Var) ? tb4.valueOf(enumMap.get(ja4Var).toString()) : tb4.b;
                    ja4 ja4Var4 = ja4.c;
                    r7 = enumMap.containsKey(ja4Var4) ? Integer.parseInt(enumMap.get(ja4Var4).toString()) : 4;
                    t11 t11Var = (t11) ma4.b(str, valueOf, enumMap).f;
                    if (t11Var != null) {
                        int i66 = t11Var.b;
                        int i67 = t11Var.c;
                        int i68 = r7 << 1;
                        int i69 = i66 + i68;
                        int i70 = i68 + i67;
                        int max4 = Math.max(0, i69);
                        int max5 = Math.max(0, i70);
                        int min3 = Math.min(max4 / i69, max5 / i70);
                        int i71 = (max4 - (i66 * min3)) / 2;
                        int i72 = (max5 - (i67 * min3)) / 2;
                        mm0 mm0Var4 = new mm0(max4, max5);
                        int i73 = 0;
                        while (i73 < i67) {
                            int i74 = i71;
                            int i75 = 0;
                            while (i75 < i66) {
                                if (t11Var.d(i75, i73) == 1) {
                                    mm0Var4.d(i74, i72, min3, min3);
                                }
                                i75++;
                                i74 += min3;
                            }
                            i73++;
                            i72 += min3;
                        }
                        return mm0Var4;
                    }
                    w5c.e();
                } else {
                    wo6.i(wh0Var, "Can only encode QR_CODE, but got ");
                }
                return null;
        }
    }

    @Override // xf2
    public final void q1(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // a22
    public final TLRPC.TL_channels_sendAsPeers r() {
        return null;
    }

    @Override // xf2
    public final void r0(eg2 eg2Var, long j) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void r1(eg2 eg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        m31.u(eg2Var.getContext(), str);
    }

    @Override // xf2
    public final String s(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // xf2
    public final boolean s0(eg2 eg2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // xf2
    public final void s1(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final int t0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // xf2
    public final boolean t1() {
        byte b2 = this.a;
        return false;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        bq bqVar = hj4.r;
        return null;
    }

    @Override // fo2
    public final long u() {
        return SystemClock.elapsedRealtime();
    }

    @Override // h07
    public final long u0() {
        throw new NoSuchElementException();
    }

    @Override // xf2
    public final void u1(eg2 eg2Var, ht0 ht0Var) {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void v(eg2 eg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // a22
    public final int w0() {
        return 0;
    }

    public final void w4(String str) {
        if (D1(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    @Override // xf2
    public final boolean x0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // xf2
    public final void x1() {
        byte b2 = this.a;
    }

    @Override // xf2
    public final void y(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // a22
    public final TL_stories.StoryItem y0() {
        return null;
    }

    @Override // xf2
    public final boolean y1(co coVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // xf2
    public final void z(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override // a22
    public final boolean z0(long j) {
        return false;
    }

    public final void z4(String str, Exception exc) {
        if (D1(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    private final void U1() {
    }

    private final void W1() {
    }

    private final void Y2() {
    }

    private final void Z2() {
    }

    private final void k2() {
    }

    private final void l2() {
    }

    private final void m4() {
    }

    private final void n4() {
    }

    private final void q4() {
    }

    private final void r4() {
    }

    private final void x4() {
    }

    private final void y3() {
    }

    private final void y4() {
    }

    private final void z3() {
    }

    @Override // a22
    public final void A1() {
    }

    @Override // a22
    public final void B1() {
    }

    @Override // a22
    public final void C() {
    }

    @Override // a22
    public final void E0() {
    }

    @Override // a22
    public final void H0() {
    }

    @Override // r95
    public final void J() {
    }

    @Override // a22
    public final void J0() {
    }

    @Override // a22
    public final void K0() {
    }

    @Override // a22
    public final void M() {
    }

    @Override // r95
    public final void U0() {
    }

    @Override // a22
    public final void a() {
    }

    @Override // a22
    public final void a1() {
    }

    @Override // a22
    public final void c() {
    }

    @Override // a22
    public final void f0() {
    }

    @Override // a22
    public final void h() {
    }

    @Override // a22
    public final void h0() {
    }

    @Override // a22
    public final void i1() {
    }

    @Override // a22
    public final void k0() {
    }

    @Override // a22
    public final void l1() {
    }

    @Override // a22
    public final void m() {
    }

    @Override // a22
    public final void n() {
    }

    @Override // a22
    public final void n1() {
    }

    @Override // a22
    public final void w() {
    }

    @Override // a22
    public final void z1() {
    }

    private final void A2(eg2 eg2Var) {
    }

    private final void B2(eg2 eg2Var) {
    }

    private final void E2(eg2 eg2Var) {
    }

    private final void F2(eg2 eg2Var) {
    }

    private final void G3(String str) {
    }

    private final void H3(String str) {
    }

    private final void I2(eg2 eg2Var) {
    }

    private final void J2(eg2 eg2Var) {
    }

    private final void M3(eg2 eg2Var) {
    }

    private final void N3(eg2 eg2Var) {
    }

    private final void Q2(eg2 eg2Var) {
    }

    private final void Q3(eg2 eg2Var) {
    }

    private final void R2(eg2 eg2Var) {
    }

    private final void R3(eg2 eg2Var) {
    }

    private final void S2(eg2 eg2Var) {
    }

    private final void S3(fi7 fi7Var) {
    }

    private final void T2(eg2 eg2Var) {
    }

    private final void T3(fi7 fi7Var) {
    }

    private final void U3(eg2 eg2Var) {
    }

    private final void V3(eg2 eg2Var) {
    }

    private final void X1(eg2 eg2Var) {
    }

    private final void Y1(eg2 eg2Var) {
    }

    private final void Y3(eg2 eg2Var) {
    }

    private final void Z3(eg2 eg2Var) {
    }

    private final void c2(eg2 eg2Var) {
    }

    private final void i3(eg2 eg2Var) {
    }

    private final void j2(eg2 eg2Var) {
    }

    private final void j3(eg2 eg2Var) {
    }

    private final void m2(eg2 eg2Var) {
    }

    private final void n2(eg2 eg2Var) {
    }

    private final void o3(eg2 eg2Var) {
    }

    private final void o4(int i) {
    }

    private final void p3(eg2 eg2Var) {
    }

    private final void p4(int i) {
    }

    private final void q2(eg2 eg2Var) {
    }

    private final void q3(eg2 eg2Var) {
    }

    private final void r2(eg2 eg2Var) {
    }

    private final void r3(eg2 eg2Var) {
    }

    private final void s3(eg2 eg2Var) {
    }

    private final void t3(eg2 eg2Var) {
    }

    private final void u4(fi7 fi7Var) {
    }

    private final void v4(fi7 fi7Var) {
    }

    private final void w2(eg2 eg2Var) {
    }

    private final void w3(eg2 eg2Var) {
    }

    private final void x2(eg2 eg2Var) {
    }

    private final void x3(eg2 eg2Var) {
    }

    private final void y2(ci7 ci7Var) {
    }

    private final void z2(ci7 ci7Var) {
    }

    @Override // a22
    public final void W0(CharSequence charSequence) {
    }

    @Override // r95
    public final void Z(u95 u95Var) {
    }

    @Override // a22
    public final void i(float f2) {
    }

    @Override // a22
    public final void l(boolean z) {
    }

    @Override // a22
    public final void m1(int i) {
    }

    @Override // a22
    public final void v0(int i) {
    }

    @Override // a22
    public final void v1(boolean z) {
    }

    @Override // a22
    public final void x(boolean z) {
    }

    private final void C2(eg2 eg2Var, ht0 ht0Var) {
    }

    private final void D2(eg2 eg2Var, ht0 ht0Var) {
    }

    private final void G2(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void H2(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void I3(eg2 eg2Var, long j) {
    }

    private final void J3(eg2 eg2Var, long j) {
    }

    private final void M2(eg2 eg2Var, int i) {
    }

    private final void N2(eg2 eg2Var, int i) {
    }

    private final void O1(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O2(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void P1(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void P2(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void W2(eg2 eg2Var, int i) {
    }

    private final void W3(eg2 eg2Var, ad8 ad8Var) {
    }

    private final void X2(eg2 eg2Var, int i) {
    }

    private final void X3(eg2 eg2Var, ad8 ad8Var) {
    }

    private final void a4(eg2 eg2Var, boolean z) {
    }

    private final void c4(eg2 eg2Var, boolean z) {
    }

    private final void e4(eg2 eg2Var, boolean z) {
    }

    private final void g4(eg2 eg2Var, boolean z) {
    }

    private final void k3(String str, String str2) {
    }

    private final void l3(String str, String str2) {
    }

    private final void o2(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void p2(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // a22
    public final void t(float f2, int i) {
    }

    private final void A3(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void B3(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void K2(eg2 eg2Var, int i, int i2) {
    }

    private final void L1(eg2 eg2Var, float f2, float f3) {
    }

    private final void L2(eg2 eg2Var, int i, int i2) {
    }

    private final void N1(eg2 eg2Var, float f2, float f3) {
    }

    private final void O3(eg2 eg2Var, float f2, float f3) {
    }

    private final void P3(eg2 eg2Var, float f2, float f3) {
    }

    private final void a3(eg2 eg2Var, float f2, float f3) {
    }

    private final void b3(eg2 eg2Var, float f2, float f3) {
    }

    private final void b4(eg2 eg2Var, boolean z, boolean z2) {
    }

    private final void d4(eg2 eg2Var, boolean z, boolean z2) {
    }

    private final void f4(eg2 eg2Var, boolean z, boolean z2) {
    }

    private final void h4(eg2 eg2Var, boolean z, boolean z2) {
    }

    private final void m3(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void n3(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void u2(eg2 eg2Var, TLObject tLObject, boolean z) {
    }

    private final void u3(eg2 eg2Var, float f2, float f3) {
    }

    private final void v2(eg2 eg2Var, TLObject tLObject, boolean z) {
    }

    private final void v3(eg2 eg2Var, float f2, float f3) {
    }

    @Override // a22
    public final void D0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // a22
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }

    private final void C3(eg2 eg2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void D3(eg2 eg2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void E3(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void F3(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void U2(eg2 eg2Var, float f2, float f3, boolean z) {
    }

    private final void V2(eg2 eg2Var, float f2, float f3, boolean z) {
    }

    private final void c3(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void d3(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void K3(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void L3(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void e3(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void f3(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void g3(eg2 eg2Var, int i, float f2, float f3, boolean z) {
    }

    private final void h3(eg2 eg2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // a22
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    private final void s2(eg2 eg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void t2(eg2 eg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // a22
    public final void w1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    private final void k4(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void l4(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
