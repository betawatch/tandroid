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
import org.telegram.tlgen.TLMethod_bots_addPreviewMedia;
import org.telegram.tlgen.TLMethod_bots_editPreviewMedia;
import org.telegram.tlgen.TLMethod_stories_editStory;
import org.telegram.tlgen.TLMethod_stories_sendStory;
import org.telegram.ui.Stories.recorder.StoryUploadingService;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class xhb implements tw7 {
    public long E;
    public fc7 F;
    public fsc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public fc7 L;
    public TL_bots.botPreviewMedia M;
    public final /* synthetic */ yhb N;
    public final boolean b;
    public final hkb c;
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

    public xhb(yhb yhbVar, hkb hkbVar) {
        this.N = yhbVar;
        this.c = hkbVar;
        this.b = hkbVar.g;
        File file = hkbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = hkbVar.w;
        this.I = z;
        this.J = z;
        long j = hkbVar.J0;
        if (j != 0) {
            this.K = j;
            return;
        }
        if (hkbVar.g) {
            this.K = hkbVar.e;
            return;
        }
        TLRPC.InputPeer inputPeer = hkbVar.v0;
        if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
            this.K = znc.h(yhbVar.a).n;
        } else {
            this.K = qi3.m(inputPeer);
        }
    }

    public final void a() {
        yhb yhbVar = this.N;
        int i = yhbVar.a;
        boolean z = this.J;
        hkb hkbVar = this.c;
        if (z) {
            yhbVar.w.b(hkbVar);
            ((ArrayList) yhbVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (hkbVar.D()) {
            MediaController.y().c(this.F);
        }
        uf4.I(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        ps0 ps0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        ps0 ps0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        yhb yhbVar = this.N;
        int i = yhbVar.a;
        xw7.f(i).n(this, xw7.W1);
        xw7.f(i).n(this, xw7.X1);
        xw7.f(i).n(this, xw7.Y1);
        xw7.f(i).n(this, xw7.e2);
        xw7.f(i).n(this, xw7.c2);
        xw7.f(i).n(this, xw7.d2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) yhbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) yhbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                yhbVar.d = 0;
            } else {
                yhbVar.d++;
            }
        }
        boolean z2 = this.b;
        hkb hkbVar = this.c;
        if (z2 && (hashMap = (HashMap) yhbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(hkbVar.f));
        }
        if (this.M != null) {
            rhb z3 = yhbVar.z(4, -1, this.K, false);
            if (hkbVar == null || !hkbVar.g) {
                if (z3 instanceof lhb) {
                    ((lhb) z3).I(this.M);
                }
                String str = hkbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = ps0.G;
                if (longSparseArray5 != null && (longSparseArray2 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    lhb lhbVar = (lhb) longSparseArray2.get(j);
                    int i2 = lhbVar.c;
                    ArrayList arrayList3 = lhbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(lhbVar.E, str)) {
                            lhbVar.I(botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            ohb ohbVar = lhbVar.q;
                            bm.r(ohbVar);
                            bm.g3(ohbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = ps0.F;
                if (longSparseArray6 != null && (longSparseArray = (LongSparseArray) longSparseArray6.get(i)) != null && (ps0Var = (ps0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList4 = ps0Var.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        lhb lhbVar2 = (lhb) arrayList4.get(i3);
                        if (lhbVar2.c == i && TextUtils.equals(lhbVar2.E, str)) {
                            lhbVar2.I(botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof lhb) {
                    ((lhb) z3).G(hkbVar.L0, this.M);
                }
                String str2 = hkbVar.K0;
                TLRPC.InputMedia inputMedia = hkbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = ps0.G;
                if (longSparseArray7 != null && (longSparseArray4 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    lhb lhbVar3 = (lhb) longSparseArray4.get(j);
                    int i4 = lhbVar3.c;
                    ArrayList arrayList5 = lhbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(lhbVar3.E, str2)) {
                            lhbVar3.G(inputMedia, botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            ohb ohbVar2 = lhbVar3.q;
                            bm.r(ohbVar2);
                            bm.g3(ohbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = ps0.F;
                if (longSparseArray8 != null && (longSparseArray3 = (LongSparseArray) longSparseArray8.get(i)) != null && (ps0Var2 = (ps0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList6 = ps0Var2.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        lhb lhbVar4 = (lhb) arrayList6.get(i5);
                        if (lhbVar4.c == i && TextUtils.equals(lhbVar4.E, str2)) {
                            lhbVar4.G(inputMedia, botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        xw7.f(i).k(xw7.D5, new Object[0]);
        if (hkbVar != null && !hkbVar.h && !this.d) {
            hkbVar.i(false);
            this.d = true;
        }
        xw7.e().k(xw7.J5, this.e);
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
    public final void c(TLRPC.InputFile inputFile) {
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto;
        boolean z;
        TLMethod_stories_sendStory tLMethod_stories_sendStory;
        TLMethod_stories_sendStory tLMethod_stories_sendStory2;
        CharSequence charSequence;
        ArrayList arrayList;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto2;
        int i = this.N.a;
        if (this.w) {
            return;
        }
        hkb hkbVar = this.c;
        hkbVar.getClass();
        ArrayList arrayList2 = hkbVar.F0;
        byte b = 0;
        if (hkbVar.n && !hkbVar.j && (messageMedia = hkbVar.t) != null) {
            if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                TLRPC.MessageMedia messageMedia2 = hkbVar.t;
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
                TLRPC.Photo photo = hkbVar.t.photo;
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
                if (hkbVar.D()) {
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = inputFile;
                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                    int lastIndexOf = this.e.lastIndexOf(46);
                    tL_inputMediaUploadedPhoto.mime_type = singleton.getMimeTypeFromExtension(lastIndexOf != -1 ? this.e.substring(lastIndexOf + 1).toLowerCase() : "txt");
                    ArrayList arrayList3 = hkbVar.U0;
                    inputMedia = tL_inputMediaUploadedPhoto;
                    if (arrayList3 != null) {
                        if (arrayList3.isEmpty()) {
                            ArrayList arrayList4 = hkbVar.V0;
                            inputMedia = tL_inputMediaUploadedPhoto;
                            if (arrayList4 != null) {
                                inputMedia = tL_inputMediaUploadedPhoto;
                            }
                        }
                        tL_inputMediaUploadedPhoto.flags |= 1;
                        ArrayList arrayList5 = hkbVar.V0;
                        if (arrayList5 != null) {
                            tL_inputMediaUploadedPhoto.stickers.addAll(arrayList5);
                        }
                        tL_inputMediaUploadedPhoto.stickers = new ArrayList<>(hkbVar.U0);
                        inputMedia = tL_inputMediaUploadedPhoto;
                    }
                } else {
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_inputMediaUploadedDocument.file = inputFile;
                    TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                    if (hkbVar.c0 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= hkbVar.c0.attributes.size()) {
                                break;
                            }
                            if (hkbVar.c0.attributes.get(i2) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) hkbVar.c0.attributes.get(i2);
                                break;
                            }
                            i2++;
                        }
                    } else {
                        pia.w(this.e, tL_documentAttributeVideo, null);
                    }
                    tL_inputMediaUploadedDocument.attributes.add(tL_documentAttributeVideo);
                    tL_documentAttributeVideo.supports_streaming = true;
                    int i3 = tL_documentAttributeVideo.flags;
                    tL_documentAttributeVideo.flags = i3 | 4;
                    tL_documentAttributeVideo.preload_prefix_size = (int) this.y;
                    if (hkbVar.e0 >= 0) {
                        tL_documentAttributeVideo.flags = i3 | 20;
                        tL_documentAttributeVideo.video_start_ts = (r13 - (hkbVar.Z * hkbVar.h0)) / 1000.0d;
                    }
                    ArrayList arrayList6 = hkbVar.U0;
                    if (arrayList6 != null && (!arrayList6.isEmpty() || ((arrayList = hkbVar.V0) != null && !arrayList.isEmpty()))) {
                        tL_inputMediaUploadedDocument.flags |= 1;
                        ArrayList<TLRPC.InputDocument> arrayList7 = new ArrayList<>(hkbVar.U0);
                        tL_inputMediaUploadedDocument.stickers = arrayList7;
                        ArrayList arrayList8 = hkbVar.V0;
                        if (arrayList8 != null) {
                            arrayList7.addAll(arrayList8);
                        }
                        tL_inputMediaUploadedDocument.attributes.add(new TLRPC.TL_documentAttributeHasStickers());
                    }
                    tL_inputMediaUploadedDocument.nosound_video = hkbVar.y == null && (hkbVar.Y || !hkbVar.K);
                    tL_inputMediaUploadedDocument.mime_type = "video/mp4";
                    inputMedia = tL_inputMediaUploadedDocument;
                }
            }
            int f = (!znc.h(i).p() ? pk7.u1(i).n4.y1 : pk7.u1(i).n4.x1).f();
            long j = hkbVar.J0;
            long j2 = this.K;
            if (this.b) {
                if (j != 0) {
                    TLMethod_bots_addPreviewMedia tLMethod_bots_addPreviewMedia = new TLMethod_bots_addPreviewMedia();
                    tLMethod_bots_addPreviewMedia.bot = pk7.u1(i).q1(hkbVar.J0);
                    tLMethod_bots_addPreviewMedia.media = inputMedia;
                    tLMethod_bots_addPreviewMedia.lang_code = hkbVar.K0;
                    tLMethod_stories_sendStory2 = tLMethod_bots_addPreviewMedia;
                } else {
                    TLMethod_stories_sendStory tLMethod_stories_sendStory3 = new TLMethod_stories_sendStory();
                    tLMethod_stories_sendStory3.random_id = this.a;
                    tLMethod_stories_sendStory3.peer = pk7.u1(i).l1(j2);
                    tLMethod_stories_sendStory3.media = inputMedia;
                    tLMethod_stories_sendStory3.privacy_rules.addAll(arrayList2);
                    tLMethod_stories_sendStory3.pinned = hkbVar.G0;
                    tLMethod_stories_sendStory3.noforwards = !hkbVar.H0;
                    tLMethod_stories_sendStory3.albums = hkbVar.w0 != null ? new ArrayList<>(hkbVar.w0) : null;
                    TLRPC.InputDocument inputDocument = hkbVar.z;
                    if (inputDocument != null) {
                        tLMethod_stories_sendStory3.music = inputDocument;
                    }
                    CharSequence charSequence2 = hkbVar.C0;
                    if (charSequence2 != null) {
                        tLMethod_stories_sendStory3.flags |= 2;
                        CharSequence[] charSequenceArr = {charSequence2};
                        if (charSequence2.length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        if (pk7.u1(i).o5()) {
                            tLMethod_stories_sendStory3.entities = uz6.e0(i).Z(charSequenceArr, true, true);
                        } else {
                            tLMethod_stories_sendStory3.entities.clear();
                        }
                        if (charSequenceArr[0].length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        tLMethod_stories_sendStory3.caption = charSequenceArr[0].toString();
                    }
                    if (hkbVar.n) {
                        tLMethod_stories_sendStory3.flags |= 64;
                        tLMethod_stories_sendStory3.fwd_from_id = pk7.u1(i).o1(hkbVar.q);
                        tLMethod_stories_sendStory3.fwd_from_story = hkbVar.r;
                        tLMethod_stories_sendStory3.fwd_modified = !z;
                    }
                    int i4 = hkbVar.I0;
                    if (i4 == Integer.MAX_VALUE) {
                        tLMethod_stories_sendStory3.pinned = true;
                    } else {
                        tLMethod_stories_sendStory3.flags |= 8;
                        tLMethod_stories_sendStory3.period = i4;
                    }
                    tLMethod_stories_sendStory = tLMethod_stories_sendStory3;
                    if (hkbVar.T0 != null) {
                        for (int i5 = 0; i5 < hkbVar.T0.size(); i5++) {
                            TL_stories.MediaArea mediaArea = ((dsc) hkbVar.T0.get(i5)).N;
                            if (mediaArea != null) {
                                tLMethod_stories_sendStory3.media_areas.add(mediaArea);
                            }
                        }
                        boolean isEmpty = tLMethod_stories_sendStory3.media_areas.isEmpty();
                        tLMethod_stories_sendStory = tLMethod_stories_sendStory3;
                        if (!isEmpty) {
                            tLMethod_stories_sendStory3.flags |= 32;
                            tLMethod_stories_sendStory = tLMethod_stories_sendStory3;
                        }
                    }
                    tLMethod_stories_sendStory2 = tLMethod_stories_sendStory;
                }
            } else if (j != 0) {
                TLMethod_bots_editPreviewMedia tLMethod_bots_editPreviewMedia = new TLMethod_bots_editPreviewMedia();
                tLMethod_bots_editPreviewMedia.bot = pk7.u1(i).q1(hkbVar.J0);
                tLMethod_bots_editPreviewMedia.media = hkbVar.L0;
                tLMethod_bots_editPreviewMedia.new_media = inputMedia;
                tLMethod_bots_editPreviewMedia.lang_code = hkbVar.K0;
                tLMethod_stories_sendStory2 = tLMethod_bots_editPreviewMedia;
            } else {
                TLMethod_stories_editStory tLMethod_stories_editStory = new TLMethod_stories_editStory();
                tLMethod_stories_editStory.id = hkbVar.f;
                tLMethod_stories_editStory.peer = pk7.u1(i).l1(j2);
                TLRPC.InputDocument inputDocument2 = hkbVar.z;
                if (inputDocument2 != null) {
                    tLMethod_stories_editStory.music = inputDocument2;
                } else {
                    tLMethod_stories_editStory.music = new TLRPC.TL_inputDocumentEmpty();
                }
                if (inputMedia != null && hkbVar.j) {
                    tLMethod_stories_editStory.media = inputMedia;
                }
                if (hkbVar.k && (charSequence = hkbVar.C0) != null) {
                    tLMethod_stories_editStory.flags |= 2;
                    CharSequence[] charSequenceArr2 = {charSequence};
                    if (charSequence.length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    if (pk7.u1(i).o5()) {
                        tLMethod_stories_editStory.entities = uz6.e0(i).Z(charSequenceArr2, true, true);
                    } else {
                        tLMethod_stories_editStory.entities.clear();
                    }
                    if (charSequenceArr2[0].length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    tLMethod_stories_editStory.caption = charSequenceArr2[0].toString();
                }
                if (hkbVar.l) {
                    tLMethod_stories_editStory.flags |= 4;
                    tLMethod_stories_editStory.privacy_rules.addAll(arrayList2);
                }
                ArrayList arrayList9 = hkbVar.m;
                if (arrayList9 != null) {
                    tLMethod_stories_editStory.media_areas.addAll(arrayList9);
                }
                if (hkbVar.T0 != null) {
                    for (int i6 = 0; i6 < hkbVar.T0.size(); i6++) {
                        TL_stories.MediaArea mediaArea2 = ((dsc) hkbVar.T0.get(i6)).N;
                        if (mediaArea2 != null) {
                            tLMethod_stories_editStory.media_areas.add(mediaArea2);
                        }
                    }
                }
                boolean isEmpty2 = tLMethod_stories_editStory.media_areas.isEmpty();
                tLMethod_stories_sendStory = tLMethod_stories_editStory;
                if (!isEmpty2) {
                    tLMethod_stories_editStory.flags |= 8;
                    tLMethod_stories_sendStory = tLMethod_stories_editStory;
                }
                tLMethod_stories_sendStory2 = tLMethod_stories_sendStory;
            }
            uhb uhbVar = new uhb(this, b);
            boolean z2 = l21.a;
            this.x = ConnectionsManager.getInstance(i).sendRequest(tLMethod_stories_sendStory2, uhbVar, 64);
        }
        tL_inputMediaPhoto = null;
        z = false;
        TLRPC.InputMedia inputMedia2 = tL_inputMediaPhoto;
        inputMedia2 = tL_inputMediaPhoto;
        if (tL_inputMediaPhoto == null) {
            if (hkbVar.D()) {
            }
        }
        int f2 = (!znc.h(i).p() ? pk7.u1(i).n4.y1 : pk7.u1(i).n4.x1).f();
        long j3 = hkbVar.J0;
        long j22 = this.K;
        if (this.b) {
        }
        uhb uhbVar2 = new uhb(this, b);
        boolean z22 = l21.a;
        this.x = ConnectionsManager.getInstance(i).sendRequest(tLMethod_stories_sendStory2, uhbVar2, 64);
    }

    public final void d() {
        hkb hkbVar = this.c;
        if (hkbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = pk7.w5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((hkbVar.g || (hkbVar.n && hkbVar.t != null)) && !hkbVar.j && hkbVar.o0 == null) {
            c(null);
            return;
        }
        zlb zlbVar = this.c.E0;
        byte b = 1;
        this.H = zlbVar != null && zlbVar.a == 1;
        xw7.f(this.N.a).a(this, xw7.W1);
        xw7.f(this.N.a).a(this, xw7.X1);
        xw7.f(this.N.a).a(this, xw7.Y1);
        xw7.f(this.N.a).a(this, xw7.e2);
        xw7.f(this.N.a).a(this, xw7.c2);
        xw7.f(this.N.a).a(this, xw7.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = hkb.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new fc7(this.N.a, tL_message, null, false, false);
            this.c.s(new whb(this, b));
        } else {
            File w = hkb.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new c7b((Object) this, (Object) w, (byte) 18));
        }
        Intent intent = new Intent(a.b, (Class<?>) StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yhb yhbVar = this.N;
        int i3 = yhbVar.a;
        if (i == xw7.c2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = xw7.d2;
        int i5 = xw7.I5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                xw7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * this.E >= 1000.0f) {
                    this.y = longValue;
                }
                uf4.I(i3).p(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 <= 0 || this.y >= 0) {
                    return;
                }
                this.y = longValue2;
                return;
            }
            return;
        }
        if (i == xw7.e2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    hkb hkbVar = this.c;
                    hkbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    hkbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    yhbVar.w.d(hkbVar);
                }
                b();
                return;
            }
            return;
        }
        if (i == xw7.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 == null || !str2.equals(str3)) {
                return;
            }
            c((TLRPC.InputFile) objArr[1]);
            return;
        }
        if (i == xw7.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 == null || !str4.equals(str5)) {
                return;
            }
            xw7.e().k(xw7.X4, 1, wi6.M0(2131743930, null));
            b();
            return;
        }
        if (i == xw7.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            xw7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        hkb hkbVar = this.c;
        hkbVar.getClass();
        uf4 I = uf4.I(this.N.a);
        String str = this.e;
        boolean z = !hkbVar.K;
        if (this.s) {
            fsc fscVar = this.G;
            r6 = Math.max(1, (int) (fscVar != null ? fscVar.q : 0L));
        }
        I.j0(str, false, z, r6, hkbVar.K ? 33554432 : 16777216, true);
    }
}
