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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Stories.recorder.StoryUploadingService;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class vbb implements zr7 {
    public long E;
    public s87 F;
    public okc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public s87 L;
    public TL_bots.botPreviewMedia M;
    public final /* synthetic */ wbb N;
    public final boolean b;
    public final vdb c;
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

    public vbb(wbb wbbVar, vdb vdbVar) {
        this.N = wbbVar;
        this.c = vdbVar;
        this.b = vdbVar.g;
        File file = vdbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = vdbVar.w;
        this.I = z;
        this.J = z;
        long j = vdbVar.J0;
        if (j != 0) {
            this.K = j;
            return;
        }
        if (vdbVar.g) {
            this.K = vdbVar.e;
            return;
        }
        TLRPC.InputPeer inputPeer = vdbVar.v0;
        if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
            this.K = xgc.h(wbbVar.a).n;
        } else {
            this.K = uh3.m(inputPeer);
        }
    }

    public final void a() {
        wbb wbbVar = this.N;
        int i = wbbVar.a;
        boolean z = this.J;
        vdb vdbVar = this.c;
        if (z) {
            wbbVar.w.b(vdbVar);
            ((ArrayList) wbbVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (vdbVar.D()) {
            MediaController.y().d(this.F);
        }
        pe4.H(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        hs0 hs0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        hs0 hs0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        wbb wbbVar = this.N;
        int i = wbbVar.a;
        ds7.f(i).n(this, ds7.U1);
        ds7.f(i).n(this, ds7.V1);
        ds7.f(i).n(this, ds7.W1);
        ds7.f(i).n(this, ds7.c2);
        ds7.f(i).n(this, ds7.a2);
        ds7.f(i).n(this, ds7.b2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) wbbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) wbbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                wbbVar.d = 0;
            } else {
                wbbVar.d++;
            }
        }
        boolean z2 = this.b;
        vdb vdbVar = this.c;
        if (z2 && (hashMap = (HashMap) wbbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(vdbVar.f));
        }
        if (this.M != null) {
            pbb z3 = wbbVar.z(4, -1, this.K, false);
            if (vdbVar == null || !vdbVar.g) {
                if (z3 instanceof jbb) {
                    ((jbb) z3).I(this.M);
                }
                String str = vdbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = hs0.G;
                if (longSparseArray5 != null && (longSparseArray2 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    jbb jbbVar = (jbb) longSparseArray2.get(j);
                    int i2 = jbbVar.c;
                    ArrayList arrayList3 = jbbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(jbbVar.E, str)) {
                            jbbVar.I(botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            mbb mbbVar = jbbVar.q;
                            ol.r(mbbVar);
                            ol.d3(mbbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = hs0.F;
                if (longSparseArray6 != null && (longSparseArray = (LongSparseArray) longSparseArray6.get(i)) != null && (hs0Var = (hs0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList4 = hs0Var.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        jbb jbbVar2 = (jbb) arrayList4.get(i3);
                        if (jbbVar2.c == i && TextUtils.equals(jbbVar2.E, str)) {
                            jbbVar2.I(botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof jbb) {
                    ((jbb) z3).G(vdbVar.L0, this.M);
                }
                String str2 = vdbVar.K0;
                TLRPC.InputMedia inputMedia = vdbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = hs0.G;
                if (longSparseArray7 != null && (longSparseArray4 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    jbb jbbVar3 = (jbb) longSparseArray4.get(j);
                    int i4 = jbbVar3.c;
                    ArrayList arrayList5 = jbbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(jbbVar3.E, str2)) {
                            jbbVar3.G(inputMedia, botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            mbb mbbVar2 = jbbVar3.q;
                            ol.r(mbbVar2);
                            ol.d3(mbbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = hs0.F;
                if (longSparseArray8 != null && (longSparseArray3 = (LongSparseArray) longSparseArray8.get(i)) != null && (hs0Var2 = (hs0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList6 = hs0Var2.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        jbb jbbVar4 = (jbb) arrayList6.get(i5);
                        if (jbbVar4.c == i && TextUtils.equals(jbbVar4.E, str2)) {
                            jbbVar4.G(inputMedia, botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        ds7.f(i).k(ds7.y5, new Object[0]);
        if (vdbVar != null && !vdbVar.h && !this.d) {
            vdbVar.i(false);
            this.d = true;
        }
        ds7.e().k(ds7.E5, this.e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0164, code lost:
    
        if (r1.isEmpty() == false) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TLRPC.InputFile inputFile) {
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto;
        boolean z;
        TL_stories.TL_stories_sendStory tL_stories_sendStory;
        TL_stories.TL_stories_sendStory tL_stories_sendStory2;
        CharSequence charSequence;
        ArrayList arrayList;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto2;
        int i = this.N.a;
        if (this.w) {
            return;
        }
        vdb vdbVar = this.c;
        vdbVar.getClass();
        ArrayList arrayList2 = vdbVar.F0;
        byte b = 0;
        if (vdbVar.n && !vdbVar.j && (messageMedia = vdbVar.t) != null) {
            if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                TLRPC.MessageMedia messageMedia2 = vdbVar.t;
                TLRPC.Document document = messageMedia2.document;
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputMediaDocument.id = tL_inputDocument;
                tL_inputMediaDocument.spoiler = messageMedia2.spoiler;
                tL_inputMediaPhoto2 = tL_inputMediaDocument;
            } else if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto3 = new TLRPC.TL_inputMediaPhoto();
                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                TLRPC.Photo photo = vdbVar.t.photo;
                tL_inputPhoto.id = photo.id;
                tL_inputPhoto.access_hash = photo.access_hash;
                tL_inputPhoto.file_reference = photo.file_reference;
                tL_inputMediaPhoto3.id = tL_inputPhoto;
                tL_inputMediaPhoto2 = tL_inputMediaPhoto3;
            }
            z = true;
            tL_inputMediaPhoto = tL_inputMediaPhoto2;
            TLRPC.InputMedia inputMedia = tL_inputMediaPhoto;
            inputMedia = tL_inputMediaPhoto;
            if (tL_inputMediaPhoto == null && inputFile != null) {
                if (vdbVar.D()) {
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = inputFile;
                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                    int lastIndexOf = this.e.lastIndexOf(46);
                    tL_inputMediaUploadedPhoto.mime_type = singleton.getMimeTypeFromExtension(lastIndexOf != -1 ? this.e.substring(lastIndexOf + 1).toLowerCase() : "txt");
                    ArrayList arrayList3 = vdbVar.U0;
                    inputMedia = tL_inputMediaUploadedPhoto;
                    if (arrayList3 != null) {
                        if (arrayList3.isEmpty()) {
                            ArrayList arrayList4 = vdbVar.V0;
                            inputMedia = tL_inputMediaUploadedPhoto;
                            if (arrayList4 != null) {
                                inputMedia = tL_inputMediaUploadedPhoto;
                            }
                        }
                        tL_inputMediaUploadedPhoto.flags |= 1;
                        ArrayList arrayList5 = vdbVar.V0;
                        if (arrayList5 != null) {
                            tL_inputMediaUploadedPhoto.stickers.addAll(arrayList5);
                        }
                        tL_inputMediaUploadedPhoto.stickers = new ArrayList<>(vdbVar.U0);
                        inputMedia = tL_inputMediaUploadedPhoto;
                    }
                } else {
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_inputMediaUploadedDocument.file = inputFile;
                    TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                    if (vdbVar.c0 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= vdbVar.c0.attributes.size()) {
                                break;
                            }
                            if (vdbVar.c0.attributes.get(i2) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) vdbVar.c0.attributes.get(i2);
                                break;
                            }
                            i2++;
                        }
                    } else {
                        cda.w(this.e, tL_documentAttributeVideo, null);
                    }
                    tL_inputMediaUploadedDocument.attributes.add(tL_documentAttributeVideo);
                    tL_documentAttributeVideo.supports_streaming = true;
                    int i3 = tL_documentAttributeVideo.flags;
                    tL_documentAttributeVideo.flags = i3 | 4;
                    tL_documentAttributeVideo.preload_prefix_size = (int) this.y;
                    if (vdbVar.e0 >= 0) {
                        tL_documentAttributeVideo.flags = i3 | 20;
                        tL_documentAttributeVideo.video_start_ts = (r13 - (vdbVar.Z * vdbVar.h0)) / 1000.0d;
                    }
                    ArrayList arrayList6 = vdbVar.U0;
                    if (arrayList6 != null && (!arrayList6.isEmpty() || ((arrayList = vdbVar.V0) != null && !arrayList.isEmpty()))) {
                        tL_inputMediaUploadedDocument.flags |= 1;
                        ArrayList<TLRPC.InputDocument> arrayList7 = new ArrayList<>(vdbVar.U0);
                        tL_inputMediaUploadedDocument.stickers = arrayList7;
                        ArrayList arrayList8 = vdbVar.V0;
                        if (arrayList8 != null) {
                            arrayList7.addAll(arrayList8);
                        }
                        tL_inputMediaUploadedDocument.attributes.add(new TLRPC.TL_documentAttributeHasStickers());
                    }
                    tL_inputMediaUploadedDocument.nosound_video = vdbVar.y == null && (vdbVar.Y || !vdbVar.K);
                    tL_inputMediaUploadedDocument.mime_type = "video/mp4";
                    inputMedia = tL_inputMediaUploadedDocument;
                }
            }
            int f = (!xgc.h(i).p() ? yg7.s1(i).l4.t1 : yg7.s1(i).l4.s1).f();
            long j = vdbVar.J0;
            long j2 = this.K;
            if (this.b) {
                if (j != 0) {
                    TL_bots.addPreviewMedia addpreviewmedia = new TL_bots.addPreviewMedia();
                    addpreviewmedia.bot = yg7.s1(i).o1(vdbVar.J0);
                    addpreviewmedia.media = inputMedia;
                    addpreviewmedia.lang_code = vdbVar.K0;
                    tL_stories_sendStory2 = addpreviewmedia;
                } else {
                    TL_stories.TL_stories_sendStory tL_stories_sendStory3 = new TL_stories.TL_stories_sendStory();
                    tL_stories_sendStory3.random_id = this.a;
                    tL_stories_sendStory3.peer = yg7.s1(i).j1(j2);
                    tL_stories_sendStory3.media = inputMedia;
                    tL_stories_sendStory3.privacy_rules.addAll(arrayList2);
                    tL_stories_sendStory3.pinned = vdbVar.G0;
                    tL_stories_sendStory3.noforwards = !vdbVar.H0;
                    tL_stories_sendStory3.albums = vdbVar.w0 != null ? new ArrayList<>(vdbVar.w0) : null;
                    TLRPC.InputDocument inputDocument = vdbVar.z;
                    if (inputDocument != null) {
                        tL_stories_sendStory3.flags |= 512;
                        tL_stories_sendStory3.music = inputDocument;
                    }
                    CharSequence charSequence2 = vdbVar.C0;
                    if (charSequence2 != null) {
                        tL_stories_sendStory3.flags |= 3;
                        CharSequence[] charSequenceArr = {charSequence2};
                        if (charSequence2.length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        if (yg7.s1(i).k5()) {
                            tL_stories_sendStory3.entities = gw6.d0(i).Y(charSequenceArr, true, true);
                        } else {
                            tL_stories_sendStory3.entities.clear();
                        }
                        if (charSequenceArr[0].length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        tL_stories_sendStory3.caption = charSequenceArr[0].toString();
                    }
                    if (vdbVar.n) {
                        tL_stories_sendStory3.flags |= 64;
                        tL_stories_sendStory3.fwd_from_id = yg7.s1(i).m1(vdbVar.q);
                        tL_stories_sendStory3.fwd_from_story = vdbVar.r;
                        tL_stories_sendStory3.fwd_modified = !z;
                    }
                    int i4 = vdbVar.I0;
                    if (i4 == Integer.MAX_VALUE) {
                        tL_stories_sendStory3.pinned = true;
                    } else {
                        tL_stories_sendStory3.flags |= 8;
                        tL_stories_sendStory3.period = i4;
                    }
                    tL_stories_sendStory = tL_stories_sendStory3;
                    if (vdbVar.T0 != null) {
                        for (int i5 = 0; i5 < vdbVar.T0.size(); i5++) {
                            TL_stories.MediaArea mediaArea = ((mkc) vdbVar.T0.get(i5)).N;
                            if (mediaArea != null) {
                                tL_stories_sendStory3.media_areas.add(mediaArea);
                            }
                        }
                        boolean isEmpty = tL_stories_sendStory3.media_areas.isEmpty();
                        tL_stories_sendStory = tL_stories_sendStory3;
                        if (!isEmpty) {
                            tL_stories_sendStory3.flags |= 32;
                            tL_stories_sendStory = tL_stories_sendStory3;
                        }
                    }
                    tL_stories_sendStory2 = tL_stories_sendStory;
                }
            } else if (j != 0) {
                TL_bots.editPreviewMedia editpreviewmedia = new TL_bots.editPreviewMedia();
                editpreviewmedia.bot = yg7.s1(i).o1(vdbVar.J0);
                editpreviewmedia.media = vdbVar.L0;
                editpreviewmedia.new_media = inputMedia;
                editpreviewmedia.lang_code = vdbVar.K0;
                tL_stories_sendStory2 = editpreviewmedia;
            } else {
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.id = vdbVar.f;
                tL_stories_editStory.peer = yg7.s1(i).j1(j2);
                tL_stories_editStory.flags |= 16;
                TLRPC.InputDocument inputDocument2 = vdbVar.z;
                if (inputDocument2 != null) {
                    tL_stories_editStory.music = inputDocument2;
                } else {
                    tL_stories_editStory.music = new TLRPC.TL_inputDocumentEmpty();
                }
                if (inputMedia != null && vdbVar.j) {
                    tL_stories_editStory.flags |= 1;
                    tL_stories_editStory.media = inputMedia;
                }
                if (vdbVar.k && (charSequence = vdbVar.C0) != null) {
                    tL_stories_editStory.flags |= 2;
                    CharSequence[] charSequenceArr2 = {charSequence};
                    if (charSequence.length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    if (yg7.s1(i).k5()) {
                        tL_stories_editStory.entities = gw6.d0(i).Y(charSequenceArr2, true, true);
                    } else {
                        tL_stories_editStory.entities.clear();
                    }
                    if (charSequenceArr2[0].length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    tL_stories_editStory.caption = charSequenceArr2[0].toString();
                }
                if (vdbVar.l) {
                    tL_stories_editStory.flags |= 4;
                    tL_stories_editStory.privacy_rules.addAll(arrayList2);
                }
                ArrayList arrayList9 = vdbVar.m;
                if (arrayList9 != null) {
                    tL_stories_editStory.media_areas.addAll(arrayList9);
                }
                if (vdbVar.T0 != null) {
                    for (int i6 = 0; i6 < vdbVar.T0.size(); i6++) {
                        TL_stories.MediaArea mediaArea2 = ((mkc) vdbVar.T0.get(i6)).N;
                        if (mediaArea2 != null) {
                            tL_stories_editStory.media_areas.add(mediaArea2);
                        }
                    }
                }
                boolean isEmpty2 = tL_stories_editStory.media_areas.isEmpty();
                tL_stories_sendStory = tL_stories_editStory;
                if (!isEmpty2) {
                    tL_stories_editStory.flags |= 8;
                    tL_stories_sendStory = tL_stories_editStory;
                }
                tL_stories_sendStory2 = tL_stories_sendStory;
            }
            sbb sbbVar = new sbb(this, b);
            boolean z2 = d21.a;
            this.x = ConnectionsManager.getInstance(i).sendRequest(tL_stories_sendStory2, sbbVar, 64);
        }
        tL_inputMediaPhoto = null;
        z = false;
        TLRPC.InputMedia inputMedia2 = tL_inputMediaPhoto;
        inputMedia2 = tL_inputMediaPhoto;
        if (tL_inputMediaPhoto == null) {
            if (vdbVar.D()) {
            }
        }
        int f2 = (!xgc.h(i).p() ? yg7.s1(i).l4.t1 : yg7.s1(i).l4.s1).f();
        long j3 = vdbVar.J0;
        long j22 = this.K;
        if (this.b) {
        }
        sbb sbbVar2 = new sbb(this, b);
        boolean z22 = d21.a;
        this.x = ConnectionsManager.getInstance(i).sendRequest(tL_stories_sendStory2, sbbVar2, 64);
    }

    public final void d() {
        vdb vdbVar = this.c;
        if (vdbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = yg7.s5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((vdbVar.g || (vdbVar.n && vdbVar.t != null)) && !vdbVar.j && vdbVar.o0 == null) {
            c(null);
            return;
        }
        pfb pfbVar = this.c.E0;
        byte b = 1;
        this.H = pfbVar != null && pfbVar.a == 1;
        ds7.f(this.N.a).a(this, ds7.U1);
        ds7.f(this.N.a).a(this, ds7.V1);
        ds7.f(this.N.a).a(this, ds7.W1);
        ds7.f(this.N.a).a(this, ds7.c2);
        ds7.f(this.N.a).a(this, ds7.a2);
        ds7.f(this.N.a).a(this, ds7.b2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = vdb.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new s87(this.N.a, tL_message, null, false, false);
            this.c.s(new ubb(this, b));
        } else {
            File w = vdb.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.c(new o2b((Object) this, (Object) w, (byte) 16));
        }
        Intent intent = new Intent(a.b, (Class<?>) StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            ue4.g(th, true);
        }
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wbb wbbVar = this.N;
        int i3 = wbbVar.a;
        if (i == ds7.a2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = ds7.b2;
        int i5 = ds7.D5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                ds7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * this.E >= 1000.0f) {
                    this.y = longValue;
                }
                pe4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 <= 0 || this.y >= 0) {
                    return;
                }
                this.y = longValue2;
                return;
            }
            return;
        }
        if (i == ds7.c2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    vdb vdbVar = this.c;
                    vdbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    vdbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    wbbVar.w.d(vdbVar);
                }
                b();
                return;
            }
            return;
        }
        if (i == ds7.U1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 == null || !str2.equals(str3)) {
                return;
            }
            c((TLRPC.InputFile) objArr[1]);
            return;
        }
        if (i == ds7.V1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 == null || !str4.equals(str5)) {
                return;
            }
            ds7.e().k(ds7.S4, 1, of6.M0(2131744092, null));
            b();
            return;
        }
        if (i == ds7.W1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            ds7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        vdb vdbVar = this.c;
        vdbVar.getClass();
        pe4 H = pe4.H(this.N.a);
        String str = this.e;
        boolean z = !vdbVar.K;
        if (this.s) {
            okc okcVar = this.G;
            r6 = Math.max(1, (int) (okcVar != null ? okcVar.q : 0L));
        }
        H.i0(str, false, z, r6, vdbVar.K ? 33554432 : 16777216, true);
    }
}
