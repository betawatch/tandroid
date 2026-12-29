// default package

import android.content.Intent;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Stories.recorder.StoryUploadingService;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class wfb implements ax7 {
    public long H;
    public dc7 I;
    public ydf J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final long N;
    public dc7 O;
    public utb P;
    public final /* synthetic */ xfb Q;
    public final boolean b;
    public final fib c;
    public boolean d;
    public String e;
    public final String f;
    public float h;
    public float n;
    public float r;
    public boolean s;
    public boolean w;
    public int x;
    public long y = -1;
    public final long a = Utilities.b.nextLong();

    public wfb(xfb xfbVar, fib fibVar) {
        this.Q = xfbVar;
        this.c = fibVar;
        this.b = fibVar.g;
        File file = fibVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = fibVar.w;
        this.L = z;
        this.M = z;
        long j = fibVar.J0;
        if (j != 0) {
            this.N = j;
            return;
        }
        if (fibVar.g) {
            this.N = fibVar.e;
            return;
        }
        g8c g8cVar = fibVar.v0;
        if (g8cVar == null || (g8cVar instanceof p8c)) {
            this.N = t9f.h(xfbVar.a).n;
        } else {
            this.N = gj3.m(g8cVar);
        }
    }

    public final void a() {
        xfb xfbVar = this.Q;
        int i = xfbVar.a;
        boolean z = this.M;
        fib fibVar = this.c;
        if (z) {
            xfbVar.w.b(fibVar);
            ((ArrayList) xfbVar.b.f(this.N)).remove(this);
        }
        this.w = true;
        if (fibVar.D()) {
            MediaController.x().c(this.I);
        }
        pg4.I(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        ft0 ft0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        ft0 ft0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        xfb xfbVar = this.Q;
        int i = xfbVar.a;
        ex7.f(i).n(this, ex7.W1);
        ex7.f(i).n(this, ex7.X1);
        ex7.f(i).n(this, ex7.Y1);
        ex7.f(i).n(this, ex7.e2);
        ex7.f(i).n(this, ex7.c2);
        ex7.f(i).n(this, ex7.d2);
        boolean z = this.M;
        long j = this.N;
        if (!z && (arrayList = (ArrayList) xfbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) xfbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                xfbVar.d = 0;
            } else {
                xfbVar.d++;
            }
        }
        boolean z2 = this.b;
        fib fibVar = this.c;
        if (z2 && (hashMap = (HashMap) xfbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(fibVar.f));
        }
        if (this.P != null) {
            pfb z3 = xfbVar.z(4, -1, this.N, false);
            if (fibVar == null || !fibVar.g) {
                if (z3 instanceof jfb) {
                    ((jfb) z3).I(this.P);
                }
                String str = fibVar.K0;
                utb utbVar = this.P;
                LongSparseArray longSparseArray5 = ft0.J;
                if (longSparseArray5 != null && (longSparseArray2 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    jfb jfbVar = (jfb) longSparseArray2.get(j);
                    int i2 = jfbVar.c;
                    ArrayList arrayList3 = jfbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(jfbVar.E, str)) {
                            jfbVar.I(utbVar);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            mfb mfbVar = jfbVar.q;
                            nm.r(mfbVar);
                            nm.h3(mfbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = ft0.I;
                if (longSparseArray6 != null && (longSparseArray = (LongSparseArray) longSparseArray6.get(i)) != null && (ft0Var = (ft0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList4 = ft0Var.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        jfb jfbVar2 = (jfb) arrayList4.get(i3);
                        if (jfbVar2.c == i && TextUtils.equals(jfbVar2.E, str)) {
                            jfbVar2.I(utbVar);
                        }
                    }
                }
            } else {
                if (z3 instanceof jfb) {
                    ((jfb) z3).G(fibVar.L0, this.P);
                }
                String str2 = fibVar.K0;
                TLRPC.InputMedia inputMedia = fibVar.L0;
                utb utbVar2 = this.P;
                LongSparseArray longSparseArray7 = ft0.J;
                if (longSparseArray7 != null && (longSparseArray4 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    jfb jfbVar3 = (jfb) longSparseArray4.get(j);
                    int i4 = jfbVar3.c;
                    ArrayList arrayList5 = jfbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(jfbVar3.E, str2)) {
                            jfbVar3.G(inputMedia, utbVar2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            mfb mfbVar2 = jfbVar3.q;
                            nm.r(mfbVar2);
                            nm.h3(mfbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = ft0.I;
                if (longSparseArray8 != null && (longSparseArray3 = (LongSparseArray) longSparseArray8.get(i)) != null && (ft0Var2 = (ft0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList6 = ft0Var2.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        jfb jfbVar4 = (jfb) arrayList6.get(i5);
                        if (jfbVar4.c == i && TextUtils.equals(jfbVar4.E, str2)) {
                            jfbVar4.G(inputMedia, utbVar2);
                        }
                    }
                }
            }
            this.P = null;
        }
        ex7.f(i).k(ex7.E5, new Object[0]);
        if (fibVar != null && !fibVar.h && !this.d) {
            fibVar.i(false);
            this.d = true;
        }
        ex7.e().k(ex7.K5, this.e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0164, code lost:
    
        if (r1.isEmpty() == false) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(g6c g6cVar) {
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto;
        boolean z;
        ude udeVar;
        ude udeVar2;
        CharSequence charSequence;
        ArrayList arrayList;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto2;
        int i = this.Q.a;
        if (this.w) {
            return;
        }
        fib fibVar = this.c;
        fibVar.getClass();
        ArrayList arrayList2 = fibVar.F0;
        byte b = 0;
        if (fibVar.n && !fibVar.j && (messageMedia = fibVar.t) != null) {
            if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                z5c z5cVar = new z5c((byte) 0);
                TLRPC.MessageMedia messageMedia2 = fibVar.t;
                TLRPC.Document document = messageMedia2.document;
                z5cVar.id = document.id;
                z5cVar.access_hash = document.access_hash;
                z5cVar.file_reference = document.file_reference;
                tL_inputMediaDocument.id = z5cVar;
                tL_inputMediaDocument.spoiler = messageMedia2.spoiler;
                tL_inputMediaPhoto2 = tL_inputMediaDocument;
            } else if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto3 = new TLRPC.TL_inputMediaPhoto();
                w8c w8cVar = new w8c((byte) 0);
                TLRPC.Photo photo = fibVar.t.photo;
                w8cVar.id = photo.id;
                w8cVar.access_hash = photo.access_hash;
                w8cVar.file_reference = photo.file_reference;
                tL_inputMediaPhoto3.id = w8cVar;
                tL_inputMediaPhoto2 = tL_inputMediaPhoto3;
            }
            z = true;
            tL_inputMediaPhoto = tL_inputMediaPhoto2;
            TLRPC.InputMedia inputMedia = tL_inputMediaPhoto;
            inputMedia = tL_inputMediaPhoto;
            if (tL_inputMediaPhoto == null && g6cVar != null) {
                if (fibVar.D()) {
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = g6cVar;
                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                    int lastIndexOf = this.e.lastIndexOf(46);
                    tL_inputMediaUploadedPhoto.mime_type = singleton.getMimeTypeFromExtension(lastIndexOf != -1 ? this.e.substring(lastIndexOf + 1).toLowerCase() : "txt");
                    ArrayList arrayList3 = fibVar.U0;
                    inputMedia = tL_inputMediaUploadedPhoto;
                    if (arrayList3 != null) {
                        if (arrayList3.isEmpty()) {
                            ArrayList arrayList4 = fibVar.V0;
                            inputMedia = tL_inputMediaUploadedPhoto;
                            if (arrayList4 != null) {
                                inputMedia = tL_inputMediaUploadedPhoto;
                            }
                        }
                        tL_inputMediaUploadedPhoto.flags |= 1;
                        ArrayList arrayList5 = fibVar.V0;
                        if (arrayList5 != null) {
                            tL_inputMediaUploadedPhoto.stickers.addAll(arrayList5);
                        }
                        tL_inputMediaUploadedPhoto.stickers = new ArrayList<>(fibVar.U0);
                        inputMedia = tL_inputMediaUploadedPhoto;
                    }
                } else {
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_inputMediaUploadedDocument.file = g6cVar;
                    b1c b1cVar = new b1c();
                    if (fibVar.c0 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= fibVar.c0.attributes.size()) {
                                break;
                            }
                            if (fibVar.c0.attributes.get(i2) instanceof b1c) {
                                b1cVar = (b1c) fibVar.c0.attributes.get(i2);
                                break;
                            }
                            i2++;
                        }
                    } else {
                        oha.w(this.e, b1cVar, null);
                    }
                    tL_inputMediaUploadedDocument.attributes.add(b1cVar);
                    b1cVar.supports_streaming = true;
                    int i3 = b1cVar.flags;
                    b1cVar.flags = i3 | 4;
                    b1cVar.preload_prefix_size = (int) this.y;
                    if (fibVar.e0 >= 0) {
                        b1cVar.flags = i3 | 20;
                        b1cVar.video_start_ts = (r13 - (fibVar.Z * fibVar.h0)) / 1000.0d;
                    }
                    ArrayList arrayList6 = fibVar.U0;
                    if (arrayList6 != null && (!arrayList6.isEmpty() || ((arrayList = fibVar.V0) != null && !arrayList.isEmpty()))) {
                        tL_inputMediaUploadedDocument.flags |= 1;
                        ArrayList<y5c> arrayList7 = new ArrayList<>(fibVar.U0);
                        tL_inputMediaUploadedDocument.stickers = arrayList7;
                        ArrayList arrayList8 = fibVar.V0;
                        if (arrayList8 != null) {
                            arrayList7.addAll(arrayList8);
                        }
                        tL_inputMediaUploadedDocument.attributes.add(new y0c());
                    }
                    tL_inputMediaUploadedDocument.nosound_video = fibVar.y == null && (fibVar.Y || !fibVar.K);
                    tL_inputMediaUploadedDocument.mime_type = "video/mp4";
                    inputMedia = tL_inputMediaUploadedDocument;
                }
            }
            int f = (!t9f.h(i).p() ? mk7.w1(i).r4.B1 : mk7.w1(i).r4.A1).f();
            long j = fibVar.J0;
            long j2 = this.N;
            if (this.b) {
                if (j != 0) {
                    xrd xrdVar = new xrd();
                    xrdVar.bot = mk7.w1(i).s1(fibVar.J0);
                    xrdVar.media = inputMedia;
                    xrdVar.lang_code = fibVar.K0;
                    udeVar2 = xrdVar;
                } else {
                    ude udeVar3 = new ude();
                    udeVar3.media_areas = new ArrayList<>();
                    udeVar3.entities = new ArrayList<>();
                    udeVar3.privacy_rules = new ArrayList<>();
                    udeVar3.random_id = this.a;
                    udeVar3.peer = mk7.w1(i).n1(j2);
                    udeVar3.media = inputMedia;
                    udeVar3.privacy_rules.addAll(arrayList2);
                    udeVar3.pinned = fibVar.G0;
                    udeVar3.noforwards = !fibVar.H0;
                    udeVar3.albums = fibVar.w0 != null ? new ArrayList<>(fibVar.w0) : null;
                    y5c y5cVar = fibVar.z;
                    if (y5cVar != null) {
                        udeVar3.music = y5cVar;
                    }
                    CharSequence charSequence2 = fibVar.C0;
                    if (charSequence2 != null) {
                        udeVar3.flags |= 2;
                        CharSequence[] charSequenceArr = {charSequence2};
                        if (charSequence2.length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        if (mk7.w1(i).q5()) {
                            udeVar3.entities = zz6.e0(i).Z(charSequenceArr, true, true);
                        } else {
                            udeVar3.entities.clear();
                        }
                        if (charSequenceArr[0].length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        udeVar3.caption = charSequenceArr[0].toString();
                    }
                    if (fibVar.n) {
                        udeVar3.flags |= 64;
                        udeVar3.fwd_from_id = mk7.w1(i).p1(fibVar.q);
                        udeVar3.fwd_from_story = fibVar.r;
                        udeVar3.fwd_modified = !z;
                    }
                    int i4 = fibVar.I0;
                    if (i4 == Integer.MAX_VALUE) {
                        udeVar3.pinned = true;
                    } else {
                        udeVar3.flags |= 8;
                        udeVar3.period = i4;
                    }
                    udeVar = udeVar3;
                    if (fibVar.T0 != null) {
                        for (int i5 = 0; i5 < fibVar.T0.size(); i5++) {
                            mdc mdcVar = ((wdf) fibVar.T0.get(i5)).N;
                            if (mdcVar != null) {
                                udeVar3.media_areas.add(mdcVar);
                            }
                        }
                        boolean isEmpty = udeVar3.media_areas.isEmpty();
                        udeVar = udeVar3;
                        if (!isEmpty) {
                            udeVar3.flags |= 32;
                            udeVar = udeVar3;
                        }
                    }
                    udeVar2 = udeVar;
                }
            } else if (j != 0) {
                esd esdVar = new esd();
                esdVar.bot = mk7.w1(i).s1(fibVar.J0);
                esdVar.media = fibVar.L0;
                esdVar.new_media = inputMedia;
                esdVar.lang_code = fibVar.K0;
                udeVar2 = esdVar;
            } else {
                bde bdeVar = new bde();
                bdeVar.id = fibVar.f;
                bdeVar.peer = mk7.w1(i).n1(j2);
                y5c y5cVar2 = fibVar.z;
                if (y5cVar2 != null) {
                    bdeVar.music = y5cVar2;
                } else {
                    bdeVar.music = new z5c((byte) 1);
                }
                if (inputMedia != null && fibVar.j) {
                    bdeVar.media = inputMedia;
                }
                if (fibVar.k && (charSequence = fibVar.C0) != null) {
                    bdeVar.flags |= 2;
                    CharSequence[] charSequenceArr2 = {charSequence};
                    if (charSequence.length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    if (mk7.w1(i).q5()) {
                        bdeVar.entities = zz6.e0(i).Z(charSequenceArr2, true, true);
                    } else {
                        bdeVar.entities.clear();
                    }
                    if (charSequenceArr2[0].length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    bdeVar.caption = charSequenceArr2[0].toString();
                }
                if (fibVar.l) {
                    bdeVar.flags |= 4;
                    bdeVar.privacy_rules.addAll(arrayList2);
                }
                ArrayList arrayList9 = fibVar.m;
                if (arrayList9 != null) {
                    bdeVar.media_areas.addAll(arrayList9);
                }
                if (fibVar.T0 != null) {
                    for (int i6 = 0; i6 < fibVar.T0.size(); i6++) {
                        mdc mdcVar2 = ((wdf) fibVar.T0.get(i6)).N;
                        if (mdcVar2 != null) {
                            bdeVar.media_areas.add(mdcVar2);
                        }
                    }
                }
                boolean isEmpty2 = bdeVar.media_areas.isEmpty();
                udeVar = bdeVar;
                if (!isEmpty2) {
                    bdeVar.flags |= 8;
                    udeVar = bdeVar;
                }
                udeVar2 = udeVar;
            }
            sfb sfbVar = new sfb(this, b);
            boolean z2 = z21.a;
            this.x = ConnectionsManager.getInstance(i).sendRequest(udeVar2, sfbVar, 64);
        }
        tL_inputMediaPhoto = null;
        z = false;
        TLRPC.InputMedia inputMedia2 = tL_inputMediaPhoto;
        inputMedia2 = tL_inputMediaPhoto;
        if (tL_inputMediaPhoto == null) {
            if (fibVar.D()) {
            }
        }
        int f2 = (!t9f.h(i).p() ? mk7.w1(i).r4.B1 : mk7.w1(i).r4.A1).f();
        long j3 = fibVar.J0;
        long j22 = this.N;
        if (this.b) {
        }
        sfb sfbVar2 = new sfb(this, b);
        boolean z22 = z21.a;
        this.x = ConnectionsManager.getInstance(i).sendRequest(udeVar2, sfbVar2, 64);
    }

    public final void d() {
        fib fibVar = this.c;
        boolean z = false;
        if (fibVar.b0) {
            r6c r6cVar = new r6c();
            TLRPC.Document document = this.c.c0;
            int i = mk7.A5;
            z5c z5cVar = new z5c((byte) 0);
            z5cVar.id = document.id;
            z5cVar.access_hash = document.access_hash;
            z5cVar.file_reference = document.file_reference;
            r6cVar.doc = z5cVar;
            c(r6cVar);
        } else if ((fibVar.g || (fibVar.n && fibVar.t != null)) && !fibVar.j && fibVar.o0 == null) {
            c(null);
            return;
        }
        vjb vjbVar = this.c.E0;
        byte b = 1;
        if (vjbVar != null && vjbVar.a == 1) {
            z = true;
        }
        this.K = z;
        ex7.f(this.Q.a).a(this, ex7.W1);
        ex7.f(this.Q.a).a(this, ex7.X1);
        ex7.f(this.Q.a).a(this, ex7.Y1);
        ex7.f(this.Q.a).a(this, ex7.e2);
        ex7.f(this.Q.a).a(this, ex7.c2);
        ex7.f(this.Q.a).a(this, ex7.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = fib.w(this.Q.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.I = new dc7(this.Q.a, tL_message, null, false, false);
            this.c.s(new vfb(this, b));
        } else {
            File w = fib.w(this.Q.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new ufb(this, w, (byte) 2));
        }
        Intent intent = new Intent(a.b, (Class<?>) StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.Q.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xfb xfbVar = this.Q;
        int i3 = xfbVar.a;
        if (i == ex7.c2) {
            if (objArr[0] == this.I) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = ex7.d2;
        int i5 = ex7.J5;
        if (i == i4) {
            if (objArr[0] == this.I) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                ex7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * this.H >= 1000.0f) {
                    this.y = longValue;
                }
                pg4.I(i3).p(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 <= 0 || this.y >= 0) {
                    return;
                }
                this.y = longValue2;
                return;
            }
            return;
        }
        if (i == ex7.e2) {
            if (objArr[0] == this.I) {
                if (!this.b) {
                    fib fibVar = this.c;
                    fibVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    fibVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.M = true;
                    this.L = true;
                    xfbVar.w.d(fibVar);
                }
                b();
                return;
            }
            return;
        }
        if (i == ex7.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 == null || !str2.equals(str3)) {
                return;
            }
            c((g6c) objArr[1]);
            return;
        }
        if (i == ex7.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 == null || !str4.equals(str5)) {
                return;
            }
            ex7.e().k(ex7.Y4, 1, fj6.M0(2131743868, null));
            b();
            return;
        }
        if (i == ex7.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            ex7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        fib fibVar = this.c;
        fibVar.getClass();
        pg4 I = pg4.I(this.Q.a);
        String str = this.e;
        boolean z = !fibVar.K;
        if (this.s) {
            ydf ydfVar = this.J;
            r6 = Math.max(1, (int) (ydfVar != null ? ydfVar.q : 0L));
        }
        I.j0(str, false, z, r6, fibVar.K ? 33554432 : 16777216, true);
    }
}
