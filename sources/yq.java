// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.LruCache;
import android.util.SparseArray;
import android.util.Xml;
import android.widget.ImageView;
import java.io.IOException;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class yq implements fk0, pt4, cda, l13, gb2 {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;

    public yq(int i, byte b) {
        this.a = b;
        switch (b) {
            case 22:
                this.c = new LruCache(100);
                this.d = new HashMap();
                this.b = i;
                break;
            case 23:
                this.c = new HashMap();
                this.d = new HashMap();
                this.b = i;
                break;
            default:
                this.c = new Object[i << 1];
                this.b = 0;
                break;
        }
    }

    public static lgc i(a9c a9cVar) {
        lgc lgcVar = new lgc();
        lgcVar.id = a9cVar.id;
        lgcVar.from_id = a9cVar.from_id;
        lgcVar.from_boosts_applied = a9cVar.from_boosts_applied;
        lgcVar.peer_id = a9cVar.peer_id;
        lgcVar.saved_peer_id = a9cVar.saved_peer_id;
        lgcVar.date = a9cVar.date;
        lgcVar.expire_date = a9cVar.expire_date;
        lgcVar.action = a9cVar.action;
        lgcVar.message = a9cVar.message;
        lgcVar.flags = a9cVar.flags;
        lgcVar.flags2 = a9cVar.flags2;
        lgcVar.mentioned = a9cVar.mentioned;
        lgcVar.media_unread = a9cVar.media_unread;
        lgcVar.out = a9cVar.out;
        lgcVar.unread = a9cVar.unread;
        lgcVar.entities = a9cVar.entities;
        lgcVar.via_bot_name = a9cVar.via_bot_name;
        lgcVar.reply_markup = a9cVar.reply_markup;
        lgcVar.views = a9cVar.views;
        lgcVar.forwards = a9cVar.forwards;
        lgcVar.replies = a9cVar.replies;
        lgcVar.edit_date = a9cVar.edit_date;
        lgcVar.silent = a9cVar.silent;
        lgcVar.post = a9cVar.post;
        lgcVar.from_scheduled = a9cVar.from_scheduled;
        lgcVar.legacy = a9cVar.legacy;
        lgcVar.edit_hide = a9cVar.edit_hide;
        lgcVar.pinned = a9cVar.pinned;
        lgcVar.fwd_from = a9cVar.fwd_from;
        lgcVar.via_bot_id = a9cVar.via_bot_id;
        lgcVar.via_business_bot_id = a9cVar.via_business_bot_id;
        lgcVar.reply_to = a9cVar.reply_to;
        lgcVar.post_author = a9cVar.post_author;
        lgcVar.grouped_id = a9cVar.grouped_id;
        lgcVar.reactions = a9cVar.reactions;
        lgcVar.restriction_reason = a9cVar.restriction_reason;
        lgcVar.ttl_period = a9cVar.ttl_period;
        lgcVar.quick_reply_shortcut_id = a9cVar.quick_reply_shortcut_id;
        lgcVar.effect = a9cVar.effect;
        lgcVar.noforwards = a9cVar.noforwards;
        lgcVar.invert_media = a9cVar.invert_media;
        lgcVar.offline = a9cVar.offline;
        lgcVar.factcheck = a9cVar.factcheck;
        lgcVar.send_state = a9cVar.send_state;
        lgcVar.fwd_msg_id = a9cVar.fwd_msg_id;
        lgcVar.params = a9cVar.params;
        lgcVar.random_id = a9cVar.random_id;
        lgcVar.local_id = a9cVar.local_id;
        lgcVar.dialog_id = a9cVar.dialog_id;
        lgcVar.ttl = a9cVar.ttl;
        lgcVar.destroyTime = a9cVar.destroyTime;
        lgcVar.destroyTimeMillis = a9cVar.destroyTimeMillis;
        lgcVar.layer = a9cVar.layer;
        lgcVar.seq_in = a9cVar.seq_in;
        lgcVar.seq_out = a9cVar.seq_out;
        lgcVar.with_my_score = a9cVar.with_my_score;
        lgcVar.replyMessage = a9cVar.replyMessage;
        lgcVar.reqId = a9cVar.reqId;
        lgcVar.realId = a9cVar.realId;
        lgcVar.stickerVerified = a9cVar.stickerVerified;
        lgcVar.isThreadMessage = a9cVar.isThreadMessage;
        lgcVar.voiceTranscription = a9cVar.voiceTranscription;
        lgcVar.voiceTranscriptionOpen = a9cVar.voiceTranscriptionOpen;
        lgcVar.voiceTranscriptionRated = a9cVar.voiceTranscriptionRated;
        lgcVar.voiceTranscriptionFinal = a9cVar.voiceTranscriptionFinal;
        lgcVar.voiceTranscriptionForce = a9cVar.voiceTranscriptionForce;
        lgcVar.voiceTranscriptionId = a9cVar.voiceTranscriptionId;
        lgcVar.premiumEffectWasPlayed = a9cVar.premiumEffectWasPlayed;
        lgcVar.originalLanguage = a9cVar.originalLanguage;
        lgcVar.translatedToLanguage = a9cVar.translatedToLanguage;
        lgcVar.translatedText = a9cVar.translatedText;
        lgcVar.replyStory = a9cVar.replyStory;
        lgcVar.quick_reply_shortcut = a9cVar.quick_reply_shortcut;
        return lgcVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e9, code lost:
    
        r0 = new sc(r6, r11, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ef, code lost:
    
        r0 = new sc(r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01e2, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01da, code lost:
    
        if (r9.size() <= 0) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01dc, code lost:
    
        r0 = new sc(r9, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01e3, code lost:
    
        if (r0 == null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01f5, code lost:
    
        if (r10 == 1) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01f8, code lost:
    
        if (r10 == 2) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01fa, code lost:
    
        r1 = r0.a;
        r0 = r0.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0200, code lost:
    
        if (r13 == 1) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0202, code lost:
    
        if (r13 == 2) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0204, code lost:
    
        r2 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0219, code lost:
    
        r12 = new android.graphics.LinearGradient(r21, r24, r25, r16, r1, r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x025c, code lost:
    
        return new yq(r12, (java.lang.Object) null, 0, (byte) 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0213, code lost:
    
        r2 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0216, code lost:
    
        r2 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x021d, code lost:
    
        r12 = new android.graphics.SweepGradient(r8, r12, r0.a, r0.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x022c, code lost:
    
        if (r23 <= 0.0f) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x022e, code lost:
    
        r1 = r0.a;
        r0 = r0.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0236, code lost:
    
        if (r13 == 1) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0238, code lost:
    
        if (r13 == 2) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x023a, code lost:
    
        r2 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x024f, code lost:
    
        r12 = new android.graphics.RadialGradient(r8, r12, r23, r1, r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0249, code lost:
    
        r2 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x024c, code lost:
    
        r2 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0264, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01e7, code lost:
    
        if (r19 == false) goto L98;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static yq j(Resources resources, int i, Resources.Theme theme) {
        int next;
        float f;
        int i2;
        float f2;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                String name = xml.getName();
                name.getClass();
                byte b = 3;
                Object obj = null;
                if (!name.equals("gradient")) {
                    if (name.equals("selector")) {
                        ColorStateList b2 = hm2.b(resources, xml, asAttributeSet, theme);
                        return new yq(obj, b2, b2.getDefaultColor(), b);
                    }
                    throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
                }
                String name2 = xml.getName();
                if (!name2.equals("gradient")) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
                }
                TypedArray d = qei.d(resources, theme, asAttributeSet, f39.d);
                float f3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? d.getFloat(8, 0.0f) : 0.0f;
                float f4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? d.getFloat(9, 0.0f) : 0.0f;
                float f5 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? d.getFloat(10, 0.0f) : 0.0f;
                float f6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? d.getFloat(11, 0.0f) : 0.0f;
                float f7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? d.getFloat(3, 0.0f) : 0.0f;
                float f8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? d.getFloat(4, 0.0f) : 0.0f;
                int i3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", TeXSymbolParser.TYPE_ATTR) != null ? d.getInt(2, 0) : 0;
                int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? d.getColor(0, 0) : 0;
                boolean z = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
                int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? d.getColor(7, 0) : 0;
                int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? d.getColor(1, 0) : 0;
                if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null) {
                    f = f3;
                    i2 = d.getInt(6, 0);
                } else {
                    f = f3;
                    i2 = 0;
                }
                float f9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? d.getFloat(5, 0.0f) : 0.0f;
                d.recycle();
                int depth = xml.getDepth() + 1;
                ArrayList arrayList = new ArrayList(20);
                float f10 = f9;
                ArrayList arrayList2 = new ArrayList(20);
                while (true) {
                    int next2 = xml.next();
                    float f11 = f4;
                    if (next2 == 1) {
                        f2 = f5;
                        break;
                    }
                    int depth2 = xml.getDepth();
                    f2 = f5;
                    if (depth2 < depth && next2 == 3) {
                        break;
                    }
                    if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                        TypedArray d2 = qei.d(resources, theme, asAttributeSet, f39.e);
                        boolean hasValue = d2.hasValue(0);
                        boolean hasValue2 = d2.hasValue(1);
                        if (!hasValue || !hasValue2) {
                            break;
                        }
                        int color4 = d2.getColor(0, 0);
                        float f12 = d2.getFloat(1, 0.0f);
                        d2.recycle();
                        arrayList2.add(Integer.valueOf(color4));
                        arrayList.add(Float.valueOf(f12));
                    }
                    f4 = f11;
                    f5 = f2;
                }
                throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
            }
        } while (next != 1);
        throw new XmlPullParserException("No start tag found");
    }

    public static void o(Canvas canvas, en enVar, ww3 ww3Var, float f) {
        if (enVar != null) {
            enVar.setAlpha((int) (f * 255.0f));
            enVar.draw(canvas);
        } else if (ww3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = ww3Var.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), ww3Var.f.w());
            ww3Var.f.setAlpha(f);
            ww3Var.f.g(canvas);
            canvas.restore();
        }
    }

    @Override // gb2
    public final boolean A0() {
        return true;
    }

    @Override // l13
    public final void B(Object obj) {
        hw4 hw4Var = (hw4) obj;
        ij6 ij6Var = (ij6) this.c;
        if (hw4Var instanceof mp7) {
            ij6Var.a(0L, null, "EMPTY");
            return;
        }
        if (hw4Var instanceof ew4) {
            ij6Var.a(0L, null, "CANCELLED");
        } else if (hw4Var instanceof iw4) {
            ij6Var.a(0L, null, "CANCELLED");
        } else if (hw4Var != null) {
            ij6Var.a(0L, null, hw4Var.getMessage());
        }
    }

    @Override // gb2
    public final boolean B2(long j) {
        return false;
    }

    public final void C(sb6 sb6Var, int i) {
        E(sb6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // gb2
    public final String D(long j) {
        return null;
    }

    public final void E(sb6 sb6Var, int i, int i2, wo4 wo4Var, int i3, Object obj, long j, long j2) {
        m(new e17(this, sb6Var, new tu6(i, i2, wo4Var, i3, obj, ojf.n0(j), ojf.n0(j2)), (byte) 0));
    }

    @Override // gb2
    public final void F1(nb2 nb2Var, ArrayList arrayList, int i, int i2, int i3) {
        u6a.B(this.b).v0(nb2Var.getMessageObject(), arrayList, null);
    }

    public final void G(sb6 sb6Var, int i, int i2, wo4 wo4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        m(new nh(this, sb6Var, new tu6(i, i2, wo4Var, i3, obj, ojf.n0(j), ojf.n0(j2)), iOException, z));
    }

    public final void H(sb6 sb6Var, int i, IOException iOException, boolean z) {
        G(sb6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    @Override // gb2
    public final boolean I0(nb2 nb2Var, boolean z) {
        return false;
    }

    @Override // gb2
    public final boolean I2(n57 n57Var) {
        return true;
    }

    public final void J(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = i39.f;
        lu6 J0 = lu6.J0(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) J0.c;
        eqf.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) J0.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = a1h.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                tr3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(J0.C0(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(tr3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            J0.O0();
        }
    }

    public final void K(sb6 sb6Var, int i, int i2, wo4 wo4Var, int i3, Object obj, long j, long j2, int i4) {
        m(new po((Object) this, (Object) sb6Var, (Object) new tu6(i, i2, wo4Var, i3, obj, ojf.n0(j), ojf.n0(j2)), i4, (byte) 5));
    }

    @Override // gb2
    public final boolean K2(nb2 nb2Var) {
        return false;
    }

    public yq N(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, sp5.b(objArr.length, i));
        }
        inh.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public yq O(Set set) {
        if (qm8.B(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, sp5.b(objArr.length, size));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            N(entry.getKey(), entry.getValue());
        }
        return this;
    }

    @Override // gb2
    public final boolean O1(nb2 nb2Var, t1d t1dVar, boolean z) {
        return false;
    }

    @Override // gb2
    public final boolean P1() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final m0f Q(String str, String str2, xjf xjfVar) {
        s5e s5eVar;
        gif gifVar;
        HashMap hashMap = (HashMap) this.d;
        LruCache lruCache = (LruCache) this.c;
        if (TextUtils.isEmpty(str2) && (gifVar = (gif) lruCache.get(str)) != null) {
            long j = gifVar.a;
            if (System.currentTimeMillis() - gifVar.b < 3600000) {
                xjfVar.a(Long.valueOf(j));
                xc4.b("resolve username from cache " + str + " " + j);
                return null;
            }
            lruCache.remove(str);
        }
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList != null) {
            arrayList.add(xjfVar);
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(xjfVar);
        hashMap.put(str, arrayList2);
        Typeface typeface = pm.a;
        try {
            Double.parseDouble(str);
            r5e r5eVar = new r5e();
            r5eVar.phone = str;
            s5eVar = r5eVar;
        } catch (NumberFormatException unused) {
            s5e s5eVar2 = new s5e();
            s5eVar2.username = str;
            if (!TextUtils.isEmpty(str2)) {
                s5eVar2.referer = str2;
            }
            s5eVar = s5eVar2;
        }
        return new m0f((Object) this, (Object) str, ConnectionsManager.getInstance(this.b).sendRequest(s5eVar, new fja(this, str, (byte) 26)), (byte) 3);
    }

    @Override // gb2
    public final /* synthetic */ boolean Q1(n57 n57Var) {
        return op1.a(n57Var);
    }

    public final void R(int i) {
        S(i, 200L, q33.f);
    }

    @Override // gb2
    public final boolean R1(nb2 nb2Var, int i) {
        return false;
    }

    public final void S(int i, long j, q33 q33Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new tl(this, iArr, (byte) 27));
        ((ValueAnimator) this.c).addListener(new ma4(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(q33Var);
        ((ValueAnimator) this.c).start();
    }

    @Override // gb2
    public final boolean S0(nb2 nb2Var, oic oicVar) {
        return false;
    }

    public final void T(w8d w8dVar, w8d w8dVar2) {
        String str;
        LruCache lruCache = (LruCache) this.c;
        if (w8dVar == null || w8dVar2 == null || (str = w8dVar.username) == null || TextUtils.equals(str, w8dVar2.username)) {
            return;
        }
        lruCache.remove(w8dVar.username);
        String str2 = w8dVar2.username;
        if (str2 != null) {
            lruCache.put(str2, new gif(w8dVar2.id));
        }
    }

    public final void U(long j, int i, long j2) {
        tu6 tu6Var = new tu6(1, i, null, 3, null, ojf.n0(j), ojf.n0(j2));
        c17 c17Var = (c17) this.c;
        c17Var.getClass();
        m(new st2((Object) this, (Object) c17Var, (Object) tu6Var, (byte) 18));
    }

    @Override // cda
    public final boolean W() {
        eo7 eo7Var = (eo7) this.d;
        eo7Var.O1(eo7Var.M0(this.b, (n57) this.c, "forward", "copy_link"));
        return false;
    }

    @Override // gb2
    public final boolean W2(int i) {
        return false;
    }

    public final void X(String str, a94 a94Var) {
        int i = this.b + 1;
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i2 = i << 1;
        if (i2 > length) {
            if (i2 < 0) {
                ig7.j("cannot store more than MAX_VALUE elements");
                return;
            }
            int i3 = length + (length >> 1) + 1;
            if (i3 < i2) {
                i3 = Integer.highestOneBit(i2 - 1) << 1;
            }
            if (i3 < 0) {
                i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            objArr = Arrays.copyOf(objArr, i3);
            this.c = objArr;
        }
        int i4 = this.b;
        int i5 = i4 << 1;
        objArr[i5] = str;
        objArr[i5 + 1] = a94Var;
        this.b = i4 + 1;
    }

    @Override // gb2
    public final boolean X2(nb2 nb2Var, n57 n57Var) {
        return false;
    }

    @Override // gb2
    public final boolean Y0(nb2 nb2Var) {
        return false;
    }

    @Override // gb2
    public final int Z0() {
        return 0;
    }

    @Override // gb2
    public final jt1 Z2() {
        return null;
    }

    @Override // fk0
    public final ek0 a(ab3 ab3Var, long j) {
        long j2;
        switch (this.a) {
            case 5:
                long j3 = ab3Var.d;
                long t = t(ab3Var);
                long k = ab3Var.k();
                ab3Var.a(Math.max(6, ((tk4) this.c).c), false);
                long t2 = t(ab3Var);
                return (t > j || t2 <= j) ? t2 <= j ? new ek0(t2, -2, ab3Var.k()) : new ek0(t, -1, j3) : new ek0(-9223372036854775807L, 0, k);
            default:
                long j4 = ab3Var.d;
                int min = (int) Math.min(112800L, ab3Var.c - j4);
                r18 r18Var = (r18) this.d;
                r18Var.K(min);
                ab3Var.j(r18Var.a, 0, min, false);
                int i = r18Var.c;
                long j5 = -1;
                long j6 = -1;
                long j7 = -9223372036854775807L;
                while (true) {
                    if (r18Var.a() >= 188) {
                        byte[] bArr = r18Var.a;
                        int i2 = r18Var.b;
                        while (true) {
                            if (i2 < i) {
                                j2 = -9223372036854775807L;
                                if (bArr[i2] != 71) {
                                    i2++;
                                }
                            } else {
                                j2 = -9223372036854775807L;
                            }
                        }
                        int i3 = i2 + jq7.R2;
                        if (i3 <= i) {
                            long a = oei.a(r18Var, i2, this.b);
                            if (a != j2) {
                                long b = ((c0f) this.c).b(a);
                                if (b > j) {
                                    return j7 == j2 ? new ek0(b, -1, j4) : new ek0(-9223372036854775807L, 0, j4 + j6);
                                }
                                j7 = b;
                                if (100000 + j7 > j) {
                                    return new ek0(-9223372036854775807L, 0, j4 + i2);
                                }
                                j6 = i2;
                            }
                            r18Var.N(i3);
                            j5 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                return j7 != j2 ? new ek0(j7, -2, j4 + j5) : ek0.d;
        }
    }

    @Override // gb2
    public final void a2(nb2 nb2Var, int i) {
        if (i == 80) {
            e eVar = ((kga) this.d).s.k1;
            n57 messageObject = nb2Var.getMessageObject();
            eo eoVar = el8.K1;
            if (eVar == null || eVar.getParentActivity() == null) {
                return;
            }
            eVar.showDialog(new el8(eVar.getContext(), eVar.getCurrentAccount(), messageObject, eVar.getResourceProvider()));
        }
    }

    public final void b(int i, int i2) {
        Bitmap bitmap;
        int i3 = (i2 << 16) + i;
        byte b = 0;
        boolean z = this.b != i3;
        this.b = i3;
        for (int i4 = 0; i4 < wl0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.b(new sl0(bitmap2, b));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            qp5[] qp5VarArr = (qp5[]) this.c;
            if (qp5VarArr[i4] == null) {
                qp5VarArr[i4] = new qp5((i2 * i) << 1);
            }
        }
    }

    @Override // gb2
    public final boolean c() {
        return true;
    }

    @Override // gb2
    public final boolean c0() {
        return false;
    }

    @Override // gb2
    public final void c2(nb2 nb2Var, xcd xcdVar, String str, boolean z) {
        i4h.u(nb2Var.getContext(), str);
    }

    @Override // fk0
    public final void d() {
        switch (this.a) {
            case 5:
                break;
            default:
                r18 r18Var = (r18) this.d;
                byte[] bArr = ojf.b;
                r18Var.L(bArr.length, bArr);
                break;
        }
    }

    @Override // gb2
    public final boolean d2(nb2 nb2Var, jlb jlbVar) {
        return false;
    }

    public final void e(String str, bxb bxbVar) {
        zic w;
        int i = this.b;
        ni9 ni9Var = (ni9) this.d;
        if (TextUtils.isEmpty(str) || !zi9.c(bxbVar) || (w = w()) == null) {
            return;
        }
        boolean z = i >= 0 && i < w.buttons.size();
        if (z || w.buttons.size() < 8) {
            gh9 gh9Var = ni9Var.U3;
            if (gh9Var != null) {
                gh9Var.d();
            }
            qkc qkcVar = z ? w.buttons.get(i) : new qkc();
            qkcVar.text = gqg.f(str);
            qkcVar.type = bxbVar;
            if (qkcVar.style == null) {
                qkcVar.style = new orc();
            }
            if (!z) {
                w.buttons.add(qkcVar);
            }
            ni9Var.j3.O(false);
            gh9 gh9Var2 = ni9Var.U3;
            if (gh9Var2 != null) {
                gh9Var2.h();
            }
            ni9Var.s3.onContentChanged();
        }
    }

    @Override // gb2
    public final boolean e0() {
        return false;
    }

    public final void f() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            tr3.a(drawable);
            s24 s24Var = (s24) this.d;
            if (s24Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = tq.b;
                he9.n(drawable, s24Var, drawableState);
            }
        }
    }

    @Override // gb2
    public final boolean f1(long j) {
        return false;
    }

    public final ia9 g(boolean z) {
        aq5 aq5Var;
        aq5 aq5Var2;
        if (z && (aq5Var2 = (aq5) this.d) != null) {
            throw aq5Var2.a();
        }
        ia9 j = ia9.j(this.b, (Object[]) this.c, this);
        if (!z || (aq5Var = (aq5) this.d) == null) {
            return j;
        }
        throw aq5Var.a();
    }

    @Override // gb2
    public final int g0() {
        return 0;
    }

    public bq5 h() {
        return g(false);
    }

    @Override // gb2
    public final int i0(nb2 nb2Var) {
        return 0;
    }

    @Override // gb2
    public final boolean i2() {
        return false;
    }

    public final void k() {
        int i = this.b;
        ni9 ni9Var = (ni9) this.d;
        zic w = w();
        if (w == null || i < 0 || i >= w.buttons.size()) {
            return;
        }
        gh9 gh9Var = ni9Var.U3;
        if (gh9Var != null) {
            gh9Var.d();
        }
        w.buttons.remove(i);
        ni9Var.j3.O(false);
        gh9 gh9Var2 = ni9Var.U3;
        if (gh9Var2 != null) {
            gh9Var2.h();
        }
        ni9Var.s3.onContentChanged();
    }

    @Override // gb2
    public final tu1 k0() {
        return null;
    }

    @Override // gb2
    public final boolean l() {
        return true;
    }

    public final void m(ct2 ct2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            f17 f17Var = (f17) it.next();
            ojf.c0(f17Var.a, new tz6(ct2Var, f17Var.b, (byte) 1));
        }
    }

    public final void n(int i, wo4 wo4Var, int i2, Object obj, long j) {
        m(new fi6(this, new tu6(1, i, wo4Var, i2, obj, ojf.n0(j), -9223372036854775807L), (byte) 11));
    }

    @Override // l13
    public final void onResult(Object obj) {
        final ij6 ij6Var = (ij6) this.c;
        int i = this.b;
        i13 i13Var = ((kw4) obj).a;
        r0e r0eVar = new r0e();
        r0eVar.credential = new j2c();
        try {
            JSONObject jSONObject = new JSONObject(((Bundle) i13Var.a).getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON"));
            r0eVar.credential.id = jSONObject.getString("id");
            r0eVar.credential.raw_id = jSONObject.getString("rawId");
            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
            l2c l2cVar = new l2c();
            vpb vpbVar = new vpb();
            l2cVar.client_data = vpbVar;
            vpbVar.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
            l2cVar.authenticator_data = Base64.decode(jSONObject2.getString("authenticatorData"), 8);
            l2cVar.signature = Base64.decode(jSONObject2.getString("signature"), 8);
            String str = new String(Base64.decode(jSONObject2.getString("userHandle"), 8));
            l2cVar.user_handle = str;
            String[] split = str.split(":");
            byte b = 0;
            int parseInt = Integer.parseInt(split[0]);
            final long parseLong = Long.parseLong(l2cVar.user_handle.split(":")[1]);
            r0eVar.credential.response = l2cVar;
            bf bfVar = new bf(3, null, (Context) this.d);
            bfVar.r(500L);
            if (parseInt != ConnectionsManager.getInstance(i).getCurrentDatacenterId()) {
                int currentDatacenterId = ConnectionsManager.getInstance(i).getCurrentDatacenterId();
                long currentAuthKeyId = ConnectionsManager.getInstance(i).getCurrentAuthKeyId();
                ConnectionsManager.getInstance(i).setDefaultDatacenterId(parseInt);
                r0eVar.flags |= 1;
                r0eVar.from_dc_id = currentDatacenterId;
                r0eVar.from_auth_key_id = currentAuthKeyId;
            }
            final int sendRequestTyped = ConnectionsManager.getInstance(i).sendRequestTyped(r0eVar, new mc(b), new rw4((Object) bfVar, (Object) ij6Var, parseLong, (byte) 4), parseInt, 72);
            final int i2 = this.b;
            bfVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: y28
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    ConnectionsManager.getInstance(i2).cancelRequest(sendRequestTyped, true);
                    ij6Var.a(Long.valueOf(parseLong), null, "CANCELLED");
                }
            });
        } catch (Exception e) {
            xc4.g(e, true);
            ij6Var.a(0L, null, e.getMessage());
        }
    }

    @Override // pt4
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        yz6 yz6Var = (yz6) this.d;
        gz6 gz6Var = yz6Var.j;
        ey6 ey6Var = (ey6) this.c;
        int i = this.b;
        gz6Var.getClass();
        gz6 gz6Var2 = yz6Var.j;
        if (i == -1) {
            gz6Var2.t();
            gz6Var2.t.w0(list);
        } else {
            gz6Var2.t();
            gz6Var2.t.Z(i, list);
        }
        oi8 oi8Var = new oi8();
        oi8Var.a.c(20);
        oi8Var.b();
        gz6Var2.n(ey6Var);
    }

    @Override // gb2
    public final boolean p0(nb2 nb2Var, boc bocVar) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    @Override // gb2
    public final void q1(nb2 nb2Var, boc bocVar, fec fecVar, int i) {
        boolean z;
        ArrayList arrayList;
        int i2;
        ArrayList<boc> arrayList2;
        dsb dsbVar;
        ioc iocVar;
        fec fecVar2;
        dsb dsbVar2;
        dsb dsbVar3;
        h1d h1dVar;
        ave aveVar = (ave) this.c;
        int i3 = this.b;
        yga ygaVar = ((kga) this.d).s;
        n57 messageObject = nb2Var.getMessageObject();
        fec r1 = n57.r1(messageObject);
        if (fecVar == null || messageObject == null || !(r1 instanceof bfc)) {
            return;
        }
        bfc bfcVar = (bfc) r1;
        int i4 = -1;
        if (fecVar.geo != null) {
            if (pm.L1(ygaVar.k1)) {
                vs8 vs8Var = new vs8(3, (byte) 1);
                vs8Var.setResourceProvider(aveVar);
                lgc lgcVar = new lgc();
                lgcVar.local_id = -1;
                lgcVar.peer_id = rd7.w1(i3).C1(ygaVar.c1);
                pec pecVar = new pec();
                pecVar.geo = fecVar.geo;
                String str = fecVar.address;
                if (str == null) {
                    str = (bocVar == null || (h1dVar = bocVar.text) == null) ? "" : h1dVar.text;
                }
                pecVar.address = str;
                lgcVar.media = pecVar;
                vs8Var.Y0 = false;
                vs8Var.O0(new n57(yhf.w0, lgcVar, false, false));
                ygaVar.k1.presentFragment(vs8Var);
                return;
            }
            return;
        }
        if (n57.Z2(fecVar.document)) {
            aw2.e().m(ygaVar.k1.getParentActivity());
            aw2.e().l(new m7g(this, bfcVar, bocVar, nb2Var, false, (byte) 18));
            aw2 e = aw2.e();
            dsb dsbVar4 = fecVar.document;
            e.j(dsbVar4, null, "", null, null, n57.T2(dsbVar4) ? 2 : 0, false, nb2Var.getMessageObject(), (ave) this.c, jq7.d3);
            return;
        }
        a9c a9cVar = messageObject.k;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        fec fecVar3 = bfcVar.attached_media;
        boolean z2 = true;
        if (fecVar3 != null && fecVar3.geo == null && ((dsbVar3 = fecVar3.document) == null || n57.Y4(dsbVar3))) {
            i2 = fecVar3 == fecVar ? arrayList4.size() : -1;
            lgc i5 = i(a9cVar);
            i5.media = fecVar3;
            z = false;
            arrayList = arrayList4;
            arrayList.add(new ms0(i3, (a9c) i5, z, z2, (byte) 6));
            arrayList3.add(-2);
        } else {
            z = false;
            arrayList = arrayList4;
            i2 = -1;
        }
        if (messageObject.L0 && (iocVar = bfcVar.results) != null && (fecVar2 = iocVar.solution_media) != null && fecVar2.geo == null && ((dsbVar2 = fecVar2.document) == null || n57.Y4(dsbVar2))) {
            if (fecVar2 == fecVar) {
                i2 = arrayList.size();
            }
            lgc i6 = i(a9cVar);
            i6.media = fecVar2;
            ioc iocVar2 = bfcVar.results;
            i6.message = iocVar2.solution;
            i6.entities = iocVar2.solution_entities;
            arrayList.add(new ms0(i3, (a9c) i6, z, z2, (byte) 7));
            arrayList3.add(-3);
        }
        dj0.c(bfcVar.poll, yhf.h(i3).e());
        aoc aocVar = bfcVar.poll;
        ArrayList<boc> arrayList5 = aocVar.shuffled_answers;
        if (arrayList5 == null) {
            arrayList5 = aocVar.answers;
        }
        ArrayList<boc> arrayList6 = arrayList5;
        int i7 = i2;
        for (?? r13 = z; r13 < arrayList6.size(); r13++) {
            boc bocVar2 = arrayList6.get(r13);
            fec fecVar4 = bocVar2.media;
            if (fecVar4 != null && fecVar4.geo == null && ((dsbVar = fecVar4.document) == null || n57.Y4(dsbVar))) {
                if (bocVar2.unshuffled_index == i) {
                    i7 = arrayList.size();
                }
                int i8 = i7;
                lgc i9 = i(a9cVar);
                i9.media = fecVar4;
                h1d h1dVar2 = bocVar2.text;
                i9.message = h1dVar2.text;
                i9.entities = h1dVar2.entities;
                arrayList2 = arrayList6;
                arrayList.add(new ms0(i3, (a9c) i9, false, z2, (byte) 8));
                arrayList3.add(Integer.valueOf(bocVar2.unshuffled_index));
                i7 = i8;
            } else {
                arrayList2 = arrayList6;
            }
            arrayList6 = arrayList2;
            i4 = -1;
        }
        if (i7 <= i4 || arrayList.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList3;
        PhotoViewer.s0().U1(null, ygaVar.k1, aveVar);
        PhotoViewer.s0().o1(arrayList, i7, ygaVar.c1, 0L, 0L, new jga(this));
    }

    @Override // gb2
    public final boolean q2(pn pnVar) {
        return false;
    }

    public final boolean r() {
        int i;
        zic w = w();
        return w != null && (i = this.b) >= 0 && i < w.buttons.size();
    }

    public final long t(ab3 ab3Var) {
        long j;
        boolean a;
        int d;
        long j2 = ab3Var.c;
        y21 y21Var = (y21) this.d;
        tk4 tk4Var = (tk4) this.c;
        while (true) {
            if (ab3Var.k() >= j2 - 6) {
                j = 6;
                break;
            }
            int i = this.b;
            long k = ab3Var.k();
            r18 r18Var = new r18(17);
            ab3Var.j(r18Var.a, 0, 2, false);
            if (r18Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                ab3Var.f = 0;
                ab3Var.a((int) (k - ab3Var.d), false);
                a = false;
                j = 6;
            } else {
                byte[] bArr = r18Var.a;
                int i2 = 0;
                j = 6;
                while (i2 < 15 && (d = ab3Var.d(2 + i2, 15 - i2, bArr)) != -1) {
                    i2 += d;
                }
                r18Var.M(i2 + 2);
                ab3Var.f = 0;
                ab3Var.a((int) (k - ab3Var.d), false);
                a = cxh.a(r18Var, tk4Var, i, y21Var);
            }
            if (a) {
                break;
            }
            ab3Var.a(1, false);
        }
        if (ab3Var.k() < j2 - j) {
            return y21Var.a;
        }
        ab3Var.a((int) (j2 - ab3Var.k()), false);
        return tk4Var.j;
    }

    @Override // gb2
    public final boolean t1(nb2 nb2Var, t1d t1dVar) {
        return false;
    }

    @Override // gb2
    public final boolean t2(nb2 nb2Var, w8d w8dVar) {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return v();
            default:
                return super.toString();
        }
    }

    public final Object u(int i) {
        SparseArray sparseArray = (SparseArray) this.c;
        if (this.b == -1) {
            this.b = 0;
        }
        while (true) {
            int i2 = this.b;
            if (i2 <= 0 || i >= sparseArray.keyAt(i2)) {
                break;
            }
            this.b--;
        }
        while (this.b < sparseArray.size() - 1 && i >= sparseArray.keyAt(this.b + 1)) {
            this.b++;
        }
        return sparseArray.valueAt(this.b);
    }

    @Override // gb2
    public final String u1(nb2 nb2Var) {
        return null;
    }

    public final String v() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.b + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.c)[i2];
            if (obj instanceof u7a) {
                u7a u7aVar = (u7a) obj;
                boolean a = mt5.a(u7aVar.e(), hbb.c);
                int[] iArr = (int[]) this.d;
                if (!a) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(u7aVar.g(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.d)[i2]);
                    sb.append("]");
                }
            } else if (obj != hjh.c) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    @Override // gb2
    public final boolean v0() {
        return false;
    }

    public final zic w() {
        em0 em0Var = (em0) this.c;
        if (em0Var == null) {
            return null;
        }
        oic oicVar = em0Var.b;
        if (oicVar instanceof zic) {
            return (zic) oicVar;
        }
        return null;
    }

    @Override // gb2
    public final CharacterStyle w0(nb2 nb2Var) {
        return null;
    }

    public final boolean x() {
        ColorStateList colorStateList;
        return ((Shader) this.c) == null && (colorStateList = (ColorStateList) this.d) != null && colorStateList.isStateful();
    }

    public final void y(sb6 sb6Var, int i, int i2, wo4 wo4Var, int i3, Object obj, long j, long j2) {
        m(new e17(this, sb6Var, new tu6(i, i2, wo4Var, i3, obj, ojf.n0(j), ojf.n0(j2)), (byte) 1));
    }

    @Override // gb2
    public final sg8 z2() {
        return null;
    }

    private final void M() {
    }

    @Override // cda
    public final void F() {
    }

    @Override // gb2
    public final void T2() {
    }

    @Override // gb2
    public final void U0() {
    }

    @Override // gb2
    public final void Y2() {
    }

    @Override // gb2
    public final void p() {
    }

    @Override // gb2
    public final void p2() {
    }

    @Override // gb2
    public final void y1() {
    }

    @Override // gb2
    public final void z() {
    }

    @Override // gb2
    public final void A1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void C0(n57 n57Var) {
    }

    @Override // gb2
    public final void C1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void D2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void E0(String str) {
    }

    @Override // gb2
    public final void H0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void M1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void P(nb2 nb2Var) {
    }

    @Override // gb2
    public final void U2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void V(nb2 nb2Var) {
    }

    @Override // gb2
    public final void V1(k57 k57Var) {
    }

    @Override // gb2
    public final void a3(nb2 nb2Var) {
    }

    @Override // gb2
    public final void g2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void h0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void j0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void j1(nb2 nb2Var) {
    }

    @Override // pt4
    public final void m0(Throwable th) {
    }

    @Override // gb2
    public final void n0(n57 n57Var) {
    }

    @Override // gb2
    public final void r1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void s(nb2 nb2Var) {
    }

    @Override // gb2
    public final void u0(int i) {
    }

    @Override // gb2
    public final void v1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void w2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void x2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void z1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void A(nb2 nb2Var, zdc zdcVar) {
    }

    @Override // gb2
    public final void A2(String str, String str2) {
    }

    @Override // gb2
    public final void E2(nb2 nb2Var, v7c v7cVar) {
    }

    @Override // gb2
    public final void F0(nb2 nb2Var, int i) {
    }

    @Override // gb2
    public final void K0(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // gb2
    public final void U1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void W0(nb2 nb2Var, hu7 hu7Var) {
    }

    @Override // gb2
    public final void X0(nb2 nb2Var, long j) {
    }

    @Override // gb2
    public final void h1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void j2(nb2 nb2Var, tr0 tr0Var) {
    }

    @Override // gb2
    public final void p1(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    public yq(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 25;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public /* synthetic */ yq(a89 a89Var, byte b) {
        this.a = b;
        this.d = a89Var;
    }

    public /* synthetic */ yq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public /* synthetic */ yq(Object obj, int i, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = i;
    }

    public /* synthetic */ yq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public yq(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public yq(bl9 bl9Var) {
        this.a = (byte) 18;
        this.c = new SparseArray();
        this.d = bl9Var;
        this.b = -1;
    }

    public yq(tk4 tk4Var, int i) {
        this.a = (byte) 5;
        this.c = tk4Var;
        this.b = i;
        this.d = new y21();
    }

    public yq(int i, c0f c0fVar) {
        this.a = (byte) 21;
        this.b = i;
        this.c = c0fVar;
        this.d = new r18();
    }

    @Override // gb2
    public final void I(nb2 nb2Var, dsb dsbVar, RectF rectF) {
    }

    @Override // gb2
    public final void K1(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void L(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void L0(nb2 nb2Var, int i, int i2) {
    }

    @Override // gb2
    public final void Q2(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void V2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void b2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void d0(nb2 nb2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // gb2
    public final void s1(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void v2(nb2 nb2Var, TLObject tLObject, boolean z) {
    }

    public yq(int i, b5b b5bVar, qg2 qg2Var) {
        this.a = (byte) 19;
        this.b = i;
        this.c = b5bVar;
        this.d = qg2Var;
    }

    public /* synthetic */ yq(byte b, boolean z) {
        this.a = b;
    }

    public yq(byte b) {
        this.a = b;
        switch (b) {
            case 24:
                this.c = new Object[8];
                this.b = 0;
                break;
            default:
                int i = wl0.y;
                this.c = new qp5[i];
                this.d = new Bitmap[i];
                break;
        }
    }

    public yq(wo4 wo4Var, int i, String str) {
        this.a = (byte) 8;
        this.c = wo4Var;
        this.b = i;
        this.d = str;
    }

    @Override // gb2
    public final void F2(nb2 nb2Var, w8d w8dVar, float f, float f2) {
    }

    @Override // gb2
    public final void O2(nb2 nb2Var, w8d w8dVar, dsb dsbVar, String str) {
    }

    @Override // gb2
    public final void T0(nb2 nb2Var, float f, float f2, boolean z) {
    }

    @Override // gb2
    public final void Z(nb2 nb2Var, int i, float f, float f2, boolean z) {
    }

    @Override // gb2
    public final void q(nb2 nb2Var, aqc aqcVar, boolean z, float f, float f2) {
    }

    @Override // gb2
    public final void B0(nb2 nb2Var, jlb jlbVar, int i, float f, float f2, boolean z) {
    }

    @Override // gb2
    public final void e2(n57 n57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
