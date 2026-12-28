// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class we8 extends g9 {
    public boolean c;
    public final /* synthetic */ x73 d;
    public final /* synthetic */ qkb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ ze8 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ bf8 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we8(bf8 bf8Var, Context context, x73 x73Var, x73 x73Var2, qkb qkbVar, boolean z, boolean z2, boolean z3, Context context2, ze8 ze8Var, boolean[] zArr) {
        super(context, x73Var, true);
        this.x = bf8Var;
        this.d = x73Var2;
        this.e = qkbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = ze8Var;
        this.w = zArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:262:0x0148, code lost:
    
        if (r1.stories_hidden != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0134, code lost:
    
        if (r8.stories_hidden != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x014a, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x0903, code lost:
    
        if (r2.bot_can_edit != false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x092e, code lost:
    
        if (r2.delete_stories != false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:429:0x0938, code lost:
    
        if (r0.delete_stories != false) goto L341;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0b37  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0b00  */
    /* JADX WARN: Type inference failed for: r1v140, types: [qzc] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r21v4 */
    @Override // g9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        TL_stories.StoryItem storyItem;
        x73 x73Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        TL_stories.StoryItem storyItem4;
        x73 x73Var2;
        x73 x73Var3;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        final we8 we8Var;
        x73 x73Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        x73 x73Var5;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        byte b;
        sg6 sg6Var;
        a1c a1cVar;
        sg6 sg6Var2;
        String str2;
        String M02;
        int i2;
        String str3;
        int i3;
        ?? r21;
        x73 x73Var6;
        ArrayList arrayList2;
        TLObject tLObject;
        kgb kgbVar;
        nn[] nnVarArr;
        uac uacVar;
        x7c n1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        x73 x73Var7;
        x7c n12;
        TL_stories.StoryItem storyItem5;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        tub O0;
        tub tubVar;
        qzc qzcVar;
        byte b2;
        x73 x73Var8;
        x73 x73Var9;
        int i4;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8;
        String str4;
        int i5;
        tub tubVar2;
        long j;
        boolean z;
        qzc qzcVar2;
        boolean z2;
        boolean z3;
        bf8 bf8Var = this.x;
        x73 x73Var10 = bf8Var.f0;
        af8 af8Var = bf8Var.s1;
        boolean z4 = this.h;
        Context context = this.r;
        final qkb qkbVar = this.e;
        final x73 x73Var11 = this.d;
        if (z4 || af8Var.b != null) {
            TL_stories.StoryItem storyItem6 = af8Var.a;
            if (af8Var.b != null) {
                storyItem = storyItem6;
                x73Var = x73Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, ki6.M0(2131752532, null), false, x73Var11).setOnClickListener(new re8(this, (byte) 0));
            } else {
                storyItem = storyItem6;
                x73Var = x73Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (storyItem == null) {
                return;
            }
            if (!(bf8Var.g1 || bf8Var.w1.g(bf8Var.f1)) || af8Var.f || (storyItem2 = af8Var.a) == null) {
                storyItem3 = storyItem;
            } else {
                HashSet hashSet = storyItem2.albums != null ? new HashSet(storyItem2.albums) : new HashSet();
                g16 g16Var = new g16(actionBarPopupWindow$ActionBarPopupWindowLayout2, x73Var);
                g16Var.b(R.drawable.ic_ab_back, ki6.M0(2131753710, null), new by2(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                g16Var.k();
                storyItem3 = storyItem;
                sdb A = bf8Var.getStoriesController().A(bf8Var.f1, true);
                sdb A2 = bf8Var.w1.A(bf8Var.f1, false);
                boolean z5 = A2 != null && A2.a();
                o28 o28Var = new o28((Object) this, (Object) x73Var, (Object) storyItem2, (byte) 11);
                x73 x73Var12 = x73Var;
                x73Var = x73Var12;
                g16.e(g16Var, A, hashSet, z5, o28Var, new bw0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) x73Var12, (byte) 16));
                int b3 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(g16Var.I);
                a8 a8Var = new a8(0, x73Var, bf8Var.getContext(), false, false);
                bf8Var.i3 = a8Var;
                a8Var.k(ki6.M0(2131744258, null), R.drawable.menu_album_add, null);
                a8 a8Var2 = bf8Var.i3;
                a8Var2.T = new qe8(actionBarPopupWindow$ActionBarPopupWindowLayout2, b3, (byte) 1);
                a8Var2.setOnClickListener(new re8(this, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(bf8Var.i3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                j8 j8Var = new j8(aje.B8, x73Var, bf8Var.getContext());
                j8Var.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(j8Var, nqh.o(-1, 8));
            }
            byte b4 = 13;
            if (bf8Var.g1) {
                storyItem4 = storyItem3;
                boolean isEmpty = storyItem4.privacy.isEmpty();
                int i6 = bf8Var.g2;
                aib aibVar = isEmpty ? new aib(3, i6, new ArrayList()) : new aib(i6, storyItem4.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                x73Var2 = x73Var;
                a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, ki6.M0(2131742224, null), false, x73Var2);
                c.setSubtext(aibVar.toString());
                c.setOnClickListener(new k35(this, aibVar, storyItem4, b4));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                storyItem4 = storyItem3;
                x73Var2 = x73Var;
            }
            t(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (bf8Var.g1 || this.f) {
                j8 j8Var2 = new j8(aje.B8, x73Var2, bf8Var.getContext());
                j8Var2.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(j8Var2, nqh.o(-1, 8));
            }
            if (!bf8Var.G2 && !af8Var.f && ((bf8Var.u0() || gj7.w1(bf8Var.g2).r5()) && this.n)) {
                a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, ki6.M0(bf8Var.u0() ? 2131751211 : 2131751143, null), false, x73Var2);
                bf8Var.W0 = c2;
                x73 x73Var13 = x73Var2;
                x73Var2 = x73Var13;
                c2.setOnClickListener(new yi(this, x73Var13, this.r, qkbVar, this.s, (byte) 12));
                if (bf8Var.w1.L(bf8Var.f1) && af8Var.e && !fna.b()) {
                    bf8Var.W0.setAlpha(0.5f);
                }
            }
            TL_stories.StoryItem storyItem7 = af8Var.a;
            if (storyItem7 == null || !af8Var.e || af8Var.f || !(storyItem7.pinned || bf8Var.v0())) {
                x73Var3 = x73Var2;
            } else {
                x73Var3 = x73Var2;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, ki6.M0(2131744124, null), false, x73Var2).setOnClickListener(new yi(this, this.r, storyItem4, qkbVar, this.s, (byte) 13));
            }
            if ((bf8Var.g1 || (bf8Var.h1 && gj7.w1(bf8Var.g2).S1().g(storyItem4.dialogId))) && !af8Var.f) {
                boolean z6 = storyItem4.pinned;
                boolean z7 = !z6;
                if (bf8Var.g1) {
                    if (z6) {
                        str = null;
                        i = 2131754090;
                    } else {
                        i = 2131745471;
                        str = null;
                    }
                    M0 = ki6.M0(i, str);
                } else {
                    M0 = ki6.M0(!z6 ? 2131745472 : 2131745876, null);
                }
                x73 x73Var14 = x73Var3;
                a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z6 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, x73Var14);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                e93 e93Var = new e93(this, storyItem4, z7, x73Var14, (byte) 5);
                we8Var = this;
                x73Var4 = x73Var14;
                c3.setOnClickListener(e93Var);
            } else {
                we8Var = this;
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                x73Var4 = x73Var3;
            }
            we8Var.u(actionBarPopupWindow$ActionBarPopupWindowLayout4, storyItem4);
            if (bf8Var.G2 || af8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                x73Var5 = x73Var4;
            } else {
                if (af8Var.e) {
                    i3 = 2131745470;
                    str3 = null;
                } else {
                    str3 = null;
                    i3 = 2131745501;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                x73Var5 = x73Var4;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, ki6.M0(i3, str3), false, x73Var5).setOnClickListener(new re8(we8Var, (byte) 11));
            }
            if (!gj7.w1(bf8Var.g2).T3() && !af8Var.f && !bf8Var.h1) {
                bf8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (bf8Var.h1 && bf8Var.y2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, ki6.M0(2131751685, null), false, x73Var5).setOnClickListener(new re8(we8Var, (byte) 12));
            }
            if (bf8Var.y2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, ki6.M0(2131752925, null), false, x73Var5).setOnClickListener(new re8(we8Var, b4));
            }
            TL_stories.StoryItem storyItem8 = af8Var.a;
            if (storyItem8 != null) {
                TLRPC.MessageMedia messageMedia2 = storyItem8.media;
                if ((messageMedia2 instanceof TLRPC.TL_messageMediaVideoStream) && (sg6Var2 = sg6.Q) != null && sg6Var2.i(((TLRPC.TL_messageMediaVideoStream) messageMedia2).call)) {
                    sg6 sg6Var3 = sg6.Q;
                    boolean z8 = sg6Var3 != null && sg6Var3.r();
                    if (z8) {
                        str2 = null;
                        M02 = ki6.M0(2131743298, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str2 = null;
                        M02 = ki6.M0(2131747948, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, x73Var5).setOnClickListener(new w6(we8Var, z8, (byte) 6));
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, ki6.M0(2131754747, str2), false, x73Var5).setOnClickListener(new re8(we8Var, (byte) 14));
                }
            }
            if (af8Var.f) {
                final byte b5 = 0;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, ki6.M0(2131746786, null), false, x73Var5).setOnClickListener(new View.OnClickListener(we8Var) { // from class: se8
                    public final /* synthetic */ we8 b;

                    {
                        this.b = we8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b5;
                        qkb qkbVar2 = qkbVar;
                        we8 we8Var2 = this.b;
                        switch (b6) {
                            case 0:
                                we8 we8Var3 = we8Var2.x.X0;
                                if (we8Var3 != null) {
                                    we8Var3.a();
                                }
                                qkbVar2.S();
                                break;
                            default:
                                we8 we8Var4 = we8Var2.x.X0;
                                if (we8Var4 != null) {
                                    we8Var4.a();
                                }
                                qkbVar2.S();
                                break;
                        }
                    }
                });
            }
            if (af8Var.f && (bf8Var.f1 == b6f.h(bf8Var.g2).e() || pe2.w(14, gj7.w1(bf8Var.g2).O0(Long.valueOf(-bf8Var.f1))) || ((sg6Var = qkbVar.E0) != null && af8Var.i(sg6Var.j()) && (a1cVar = qkbVar.E0.s) != null && a1cVar.creator))) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, ki6.M0(2131748429, null), false, x73Var5).setOnClickListener(new te8(we8Var, x73Var5, qkbVar, (byte) 0));
            }
            if (af8Var.f) {
                a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, ki6.M0(2131748459, null), false, x73Var5);
                int i7 = aje.k7;
                c4.i(0.12f, i7);
                c4.d(x73Var5.h(i7), x73Var5.h(i7));
                c4.setOnClickListener(new te8(we8Var, x73Var5, qkbVar, (byte) 1));
            }
            if (!af8Var.f) {
                if (!bf8Var.g1) {
                    deb S1 = gj7.w1(bf8Var.g2).S1();
                    TL_stories.StoryItem storyItem9 = af8Var.a;
                    int i8 = S1.a;
                    if (storyItem9 != null) {
                        if (storyItem9.dialogId != b6f.h(i8).e()) {
                            if (storyItem9.dialogId > 0) {
                                qzc b22 = gj7.w1(i8).b2(Long.valueOf(storyItem9.dialogId));
                                if (b22 != null) {
                                    if (b22.bot) {
                                    }
                                }
                            }
                            if (storyItem9.dialogId < 0) {
                                tub O02 = gj7.w1(i8).O0(Long.valueOf(-storyItem9.dialogId));
                                if (O02 != null) {
                                    if (!O02.creator) {
                                        boolean z9 = storyItem9.out;
                                        if (z9) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights = O02.admin_rights;
                                            if (tL_chatAdminRights != null) {
                                                if (!tL_chatAdminRights.post_stories) {
                                                }
                                            }
                                        }
                                        if (!z9) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = O02.admin_rights;
                                            if (tL_chatAdminRights2 != null) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList = null;
                actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, ki6.M0(2131751521, null), false, x73Var5);
                int i9 = aje.k7;
                c5.i(0.12f, i9);
                c5.d(x73Var5.h(i9), x73Var5.h(i9));
                b = 1;
                c5.setOnClickListener(new re8(we8Var, b));
                r21 = (af8Var != null || (storyItem5 = af8Var.a) == null || (messageMedia = storyItem5.media) == null || (!xa7.i3(messageMedia.document) && ((photo = af8Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b;
                if (af8Var == null) {
                    HashSet hashSet2 = new HashSet();
                    arrayList2 = new ArrayList();
                    TL_stories.StoryItem storyItem10 = af8Var.a;
                    if (storyItem10 != null && storyItem10.media_areas != null) {
                        for (int i10 = 0; i10 < af8Var.a.media_areas.size(); i10++) {
                            uac uacVar2 = af8Var.a.media_areas.get(i10);
                            if (uacVar2 instanceof ebc) {
                                TLRPC.Reaction reaction = uacVar2.reaction;
                                if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                    TLRPC.Document e = cn.e(bf8Var.g2, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                                    if (e != null && (n12 = xa7.n1(e)) != null && !hashSet2.contains(Long.valueOf(n12.id))) {
                                        hashSet2.add(Long.valueOf(n12.id));
                                        arrayList2.add(n12);
                                    }
                                }
                            }
                        }
                    }
                    TL_stories.StoryItem storyItem11 = af8Var.a;
                    if (storyItem11 == null || (arrayList3 = storyItem11.entities) == null || arrayList3.isEmpty()) {
                        x73Var6 = x73Var5;
                        ceb cebVar = af8Var.b;
                        if (cebVar != null && (kgbVar = cebVar.c) != null) {
                            if (kgbVar.T0 != null) {
                                for (int i11 = 0; i11 < af8Var.b.c.T0.size(); i11++) {
                                    baf bafVar = (baf) af8Var.b.c.T0.get(i11);
                                    if (bafVar.a == 4 && (uacVar = bafVar.N) != null) {
                                        TLRPC.Reaction reaction2 = uacVar.reaction;
                                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                            TLRPC.Document e2 = cn.e(bf8Var.g2, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id);
                                            if (e2 != null && (n1 = xa7.n1(e2)) != null && !hashSet2.contains(Long.valueOf(n1.id))) {
                                                hashSet2.add(Long.valueOf(n1.id));
                                                arrayList2.add(n1);
                                            }
                                        }
                                    }
                                }
                            }
                            CharSequence charSequence = af8Var.b.c.C0;
                            if ((charSequence instanceof Spanned) && (nnVarArr = (nn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), nn.class)) != null) {
                                for (nn nnVar : nnVarArr) {
                                    TLRPC.Document document = nnVar.document;
                                    if (document == null) {
                                        document = cn.e(bf8Var.g2, nnVar.documentId);
                                    }
                                    if (document != null) {
                                        x7c n13 = xa7.n1(document);
                                        if (!hashSet2.contains(Long.valueOf(n13.id))) {
                                            hashSet2.add(Long.valueOf(n13.id));
                                            arrayList2.add(n13);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        int i12 = 0;
                        while (i12 < af8Var.a.entities.size()) {
                            TLRPC.MessageEntity messageEntity = af8Var.a.entities.get(i12);
                            if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                TLRPC.Document document2 = tL_messageEntityCustomEmoji.document;
                                if (document2 == null) {
                                    x73Var7 = x73Var5;
                                    document2 = cn.e(bf8Var.g2, tL_messageEntityCustomEmoji.document_id);
                                } else {
                                    x73Var7 = x73Var5;
                                }
                                if (document2 != null) {
                                    x7c n14 = xa7.n1(document2);
                                    if (!hashSet2.contains(Long.valueOf(n14.id))) {
                                        hashSet2.add(Long.valueOf(n14.id));
                                        arrayList2.add(n14);
                                    }
                                }
                            } else {
                                x73Var7 = x73Var5;
                            }
                            i12++;
                            x73Var5 = x73Var7;
                        }
                        x73Var6 = x73Var5;
                    }
                } else {
                    x73Var6 = x73Var5;
                    arrayList2 = arrayList;
                }
                boolean z10 = arrayList2 == null && !arrayList2.isEmpty();
                if (r21 == 0 || z10) {
                    x73 x73Var15 = x73Var6;
                    j8 j8Var3 = new j8(aje.B8, x73Var15, context);
                    j8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(j8Var3, nqh.o(-1, 8));
                    TLRPC.MessageMedia messageMedia3 = af8Var.a.media;
                    tLObject = messageMedia3.document;
                    if (tLObject == null) {
                        tLObject = messageMedia3.photo;
                    }
                    cgb cgbVar = new cgb(we8Var.r, bf8Var.g2, tLObject, af8Var.a, r21, arrayList2, x73Var15);
                    cgbVar.setOnClickListener(new vy5(we8Var, cgbVar, (byte) 22));
                    cgbVar.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(cgbVar, nqh.o(-1, -2));
                }
                return;
            }
        } else {
            t(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String p = xx7.p(bf8Var.f1, 0L, false);
            boolean l0 = NotificationsCustomSettingsActivity.l0(bf8Var.g2, bf8Var.f1);
            long j2 = bf8Var.f1;
            int i13 = bf8Var.g2;
            if (j2 > 0) {
                ?? b23 = gj7.w1(i13).b2(Long.valueOf(bf8Var.f1));
                tubVar = b23;
                O0 = null;
                qzcVar = b23;
            } else {
                O0 = gj7.w1(i13).O0(Long.valueOf(-bf8Var.f1));
                tubVar = O0;
                qzcVar = null;
            }
            String trim = qzcVar == null ? O0 == null ? "" : O0.title : n6f.k(qzcVar, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str5 = trim;
            if (n6f.C(bf8Var.f1) || bf8Var.u0()) {
                b2 = 5;
                x73Var8 = x73Var11;
                we8Var = this;
            } else {
                if (l0) {
                    tubVar2 = O0;
                    j = 0;
                    a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, ki6.M0(2131747428, null), false, x73Var11);
                    final byte b6 = 0;
                    qzcVar2 = qzcVar;
                    z = false;
                    final tub tubVar3 = tubVar;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: ue8
                        public final /* synthetic */ we8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b7 = b6;
                            String str6 = str5;
                            TLObject tLObject2 = tubVar3;
                            x73 x73Var16 = x73Var11;
                            String str7 = p;
                            we8 we8Var2 = this.b;
                            switch (b7) {
                                case 0:
                                    bf8 bf8Var2 = we8Var2.x;
                                    gj7.w1(bf8Var2.g2).c4.edit().putBoolean("stories_" + str7, false).apply();
                                    xx7.n(bf8Var2.g2).c0(bf8Var2.f1, 0L, true);
                                    n41 V = new u41(bf8Var2.G0, x73Var16).V(Arrays.asList(tLObject2), nm.X2(ki6.a0("NotificationsStoryMutedHint", null, 2131747427, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    we8 we8Var3 = bf8Var2.X0;
                                    if (we8Var3 != null) {
                                        we8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    bf8 bf8Var3 = we8Var2.x;
                                    gj7.w1(bf8Var3.g2).c4.edit().putBoolean("stories_" + str7, true).apply();
                                    xx7.n(bf8Var3.g2).c0(bf8Var3.f1, 0L, true);
                                    n41 V2 = new u41(bf8Var3.G0, x73Var16).V(Arrays.asList(tLObject2), nm.X2(ki6.a0("NotificationsStoryUnmutedHint", null, 2131747424, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    we8 we8Var4 = bf8Var3.X0;
                                    if (we8Var4 != null) {
                                        we8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    x73Var8 = x73Var11;
                    c6.setOnClickListener(onClickListener);
                    c6.setMultiline(false);
                } else {
                    tubVar2 = O0;
                    j = 0;
                    final tub tubVar4 = tubVar;
                    z = false;
                    qzcVar2 = qzcVar;
                    a8 c7 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, ki6.M0(2131747425, null), false, x73Var11);
                    final byte b7 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: ue8
                        public final /* synthetic */ we8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b72 = b7;
                            String str6 = str5;
                            TLObject tLObject2 = tubVar4;
                            x73 x73Var16 = x73Var11;
                            String str7 = p;
                            we8 we8Var2 = this.b;
                            switch (b72) {
                                case 0:
                                    bf8 bf8Var2 = we8Var2.x;
                                    gj7.w1(bf8Var2.g2).c4.edit().putBoolean("stories_" + str7, false).apply();
                                    xx7.n(bf8Var2.g2).c0(bf8Var2.f1, 0L, true);
                                    n41 V = new u41(bf8Var2.G0, x73Var16).V(Arrays.asList(tLObject2), nm.X2(ki6.a0("NotificationsStoryMutedHint", null, 2131747427, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    we8 we8Var3 = bf8Var2.X0;
                                    if (we8Var3 != null) {
                                        we8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    bf8 bf8Var3 = we8Var2.x;
                                    gj7.w1(bf8Var3.g2).c4.edit().putBoolean("stories_" + str7, true).apply();
                                    xx7.n(bf8Var3.g2).c0(bf8Var3.f1, 0L, true);
                                    n41 V2 = new u41(bf8Var3.G0, x73Var16).V(Arrays.asList(tLObject2), nm.X2(ki6.a0("NotificationsStoryUnmutedHint", null, 2131747424, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    we8 we8Var4 = bf8Var3.X0;
                                    if (we8Var4 != null) {
                                        we8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    x73Var8 = x73Var11;
                    c7.setOnClickListener(onClickListener2);
                    c7.setMultiline(false);
                }
                sy6.e0(bf8Var.g2).Q0(true);
                boolean z11 = (qzcVar2 == null || qzcVar2.contact || !sy6.e0(bf8Var.g2).J(bf8Var.f1)) ? z : true;
                if (bf8Var.f1 > j) {
                    z2 = (qzcVar2 == null || !qzcVar2.contact) ? z : true;
                    if (qzcVar2 != null) {
                    }
                    z3 = z;
                } else {
                    tub tubVar5 = tubVar2;
                    z2 = (tubVar5 == null || pe2.r0(tubVar5)) ? z : true;
                    if (tubVar5 != null) {
                    }
                    z3 = z;
                }
                if (z11) {
                    we8Var = this;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, ki6.M0(2131744201, null), false, x73Var8).setOnClickListener(new re8(we8Var, (byte) 3));
                } else {
                    we8Var = this;
                    if (z2) {
                        if (z3) {
                            b2 = 5;
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, ki6.M0(2131743363, null), false, x73Var8).setOnClickListener(new re8(we8Var, b2));
                        } else {
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, ki6.M0(2131754106, null), false, x73Var8).setOnClickListener(new re8(we8Var, (byte) 4));
                        }
                    }
                }
                b2 = 5;
            }
            if (af8Var.f) {
                x73Var9 = x73Var8;
                final byte b8 = 1;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, ki6.M0(2131746786, null), false, x73Var8).setOnClickListener(new View.OnClickListener(we8Var) { // from class: se8
                    public final /* synthetic */ we8 b;

                    {
                        this.b = we8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b8;
                        qkb qkbVar2 = qkbVar;
                        we8 we8Var2 = this.b;
                        switch (b62) {
                            case 0:
                                we8 we8Var3 = we8Var2.x.X0;
                                if (we8Var3 != null) {
                                    we8Var3.a();
                                }
                                qkbVar2.S();
                                break;
                            default:
                                we8 we8Var4 = we8Var2.x.X0;
                                if (we8Var4 != null) {
                                    we8Var4.a();
                                }
                                qkbVar2.S();
                                break;
                        }
                    }
                });
            } else {
                x73Var9 = x73Var8;
            }
            if (gj7.w1(bf8Var.g2).T3() || !af8Var.e) {
                i4 = R.drawable.msg_gallery_locked2;
            } else {
                boolean z12 = gj7.w1(bf8Var.g2).W3;
                int i14 = 2131743959;
                if (b6f.h(bf8Var.g2).p()) {
                    if (z12) {
                        i5 = R.drawable.menu_quality_sd;
                        i14 = 2131743962;
                    } else {
                        i5 = R.drawable.menu_quality_hd;
                    }
                    String M03 = ki6.M0(i14, null);
                    i4 = R.drawable.msg_gallery_locked2;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, M03, false, x73Var10).setOnClickListener(new w6(bf8Var, z12, b2));
                } else {
                    i4 = R.drawable.msg_gallery_locked2;
                    Drawable drawable = bf8Var.getContext().getDrawable(i4);
                    drawable.setColorFilter(new PorterDuffColorFilter(ro2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                    rd8 rd8Var = new rd8(bf8Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                    int M = nm.M(24.0f);
                    int M2 = nm.M(24.0f);
                    rd8Var.e = M;
                    rd8Var.f = M2;
                    int M3 = nm.M(1.0f);
                    int i15 = -nm.M(2.0f);
                    rd8Var.s = M3;
                    rd8Var.w = i15;
                    a8 c8 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, ki6.M0(2131743959, null), false, x73Var10);
                    c8.setOnClickListener(new jd8(bf8Var, (byte) 11));
                    c8.setIcon(rd8Var);
                }
            }
            if (bf8Var.G2 || !bf8Var.w2 || af8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                x73Var5 = x73Var9;
            } else {
                if (b6f.h(bf8Var.g2).p()) {
                    x73Var5 = x73Var9;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, ki6.M0(2131745491, null), false, x73Var5).setOnClickListener(new re8(we8Var, (byte) 6));
                } else {
                    x73Var5 = x73Var9;
                    if (!gj7.w1(bf8Var.g2).T3()) {
                        Drawable drawable2 = context.getDrawable(i4);
                        drawable2.setColorFilter(new PorterDuffColorFilter(ro2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        rd8 rd8Var2 = new rd8(context.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        a8 c9 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, ki6.M0(2131745491, null), false, x73Var5);
                        c9.setIcon(rd8Var2);
                        c9.setOnClickListener(new k35(we8Var, c9, qkbVar, (byte) 14));
                    }
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (!gj7.w1(bf8Var.g2).T3() && !bf8Var.h1) {
                bf8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
            }
            if (bf8Var.y2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, ki6.M0(2131751685, null), false, x73Var5).setOnClickListener(new re8(we8Var, (byte) 7));
            }
            if (bf8Var.y2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, ki6.M0(2131752925, null), false, x73Var5).setOnClickListener(new re8(we8Var, (byte) 8));
            }
            TL_stories.StoryItem storyItem12 = af8Var.a;
            if (storyItem12 != null) {
                if (storyItem12.translated && TextUtils.equals(storyItem12.translatedLng, yye.D0())) {
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, ki6.M0(2131748946, null), false, x73Var5).setOnClickListener(new re8(we8Var, (byte) 9));
                } else {
                    i0f i0fVar = gj7.w1(bf8Var.g2).o4;
                    TL_stories.StoryItem storyItem13 = af8Var.a;
                    i0fVar.getClass();
                    if (storyItem13 != null && !TextUtils.isEmpty(storyItem13.caption) && !nz3.d(storyItem13.caption) && ((storyItem13.detectedLng == null && storyItem13.translatedText != null && TextUtils.equals(storyItem13.translatedLng, yye.D0())) || ((str4 = storyItem13.detectedLng) != null && !i0fVar.x(str4)))) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, ki6.M0(2131743405, null), false, x73Var5).setOnClickListener(new re8(we8Var, (byte) 10));
                        we8Var.u(actionBarPopupWindow$ActionBarPopupWindowLayout8, af8Var.a);
                        if (!bf8Var.G2 && !n6f.C(bf8Var.f1) && !bf8Var.u0()) {
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, ki6.M0(2131745792, null), false, x73Var5).setOnClickListener(new te8(we8Var, qkbVar, x73Var5));
                        }
                    }
                }
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            we8Var.u(actionBarPopupWindow$ActionBarPopupWindowLayout8, af8Var.a);
            if (!bf8Var.G2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, ki6.M0(2131745792, null), false, x73Var5).setOnClickListener(new te8(we8Var, qkbVar, x73Var5));
            }
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        b = 1;
        arrayList = null;
        if (af8Var != null) {
        }
        if (af8Var == null) {
        }
        if (arrayList2 == null) {
        }
        if (r21 == 0) {
        }
        x73 x73Var152 = x73Var6;
        j8 j8Var32 = new j8(aje.B8, x73Var152, context);
        j8Var32.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(j8Var32, nqh.o(-1, 8));
        TLRPC.MessageMedia messageMedia32 = af8Var.a.media;
        tLObject = messageMedia32.document;
        if (tLObject == null) {
        }
        cgb cgbVar2 = new cgb(we8Var.r, bf8Var.g2, tLObject, af8Var.a, r21, arrayList2, x73Var152);
        cgbVar2.setOnClickListener(new vy5(we8Var, cgbVar2, (byte) 22));
        cgbVar2.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(cgbVar2, nqh.o(-1, -2));
    }

    @Override // g9
    public final void l() {
        if (!this.c && !this.w[0]) {
            nm.h3(new ne8(this, (byte) 3));
        }
        bf8 bf8Var = this.x;
        bf8Var.X0 = null;
        bf8Var.W0 = null;
    }

    public final void t(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        af8 af8Var;
        boolean z2 = this.f;
        bf8 bf8Var = this.x;
        if (!z2 || ((af8Var = bf8Var.s1) != null && af8Var.b != null)) {
            bf8Var.g3 = null;
            bf8Var.h3 = null;
            return;
        }
        Context context = bf8Var.getContext();
        tr8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final byte b = 0;
        final dy3 dy3Var = new dy3(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 24);
        w37 w37Var = new w37((byte) 28);
        a8[] a8VarArr = new a8[5];
        w37Var.d = a8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        w37Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, ki6.M0(2131753710, null), false, null);
        c.setOnClickListener(new z80(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View a6Var = new a6(context, (byte) 10);
        a6Var.setMinimumWidth(nm.M(196.0f));
        a6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(a6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a6Var.getLayoutParams();
        if (ki6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = nm.M(8.0f);
        a6Var.setLayoutParams(layoutParams);
        v7 v7Var = new v7(context, null);
        w37Var.c = v7Var;
        v7Var.setMinimumWidth(nm.M(196.0f));
        v7Var.setDrawShadow(false);
        v7Var.setBackgroundColor(-14540254);
        v7Var.setTextColor(-1);
        v7Var.setOnValueChange(new fa2(dy3Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(v7Var, nqh.o(-1, 44));
        View a6Var2 = new a6(context, (byte) 11);
        a6Var2.setMinimumWidth(nm.M(196.0f));
        a6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(a6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) a6Var2.getLayoutParams();
        if (ki6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = nm.M(8.0f);
        a6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, ki6.M0(2131744716, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: zi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                dy3 dy3Var2 = dy3Var;
                switch (b3) {
                    case 0:
                        dy3Var2.y(true, true, 0.2f);
                        break;
                    case 1:
                        dy3Var2.y(true, true, 0.5f);
                        break;
                    case 2:
                        dy3Var2.y(true, true, 1.0f);
                        break;
                    case 3:
                        dy3Var2.y(true, true, 1.5f);
                        break;
                    default:
                        dy3Var2.y(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        a8VarArr[0] = c2;
        a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, ki6.M0(2131744719, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: zi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                dy3 dy3Var2 = dy3Var;
                switch (b32) {
                    case 0:
                        dy3Var2.y(true, true, 0.2f);
                        break;
                    case 1:
                        dy3Var2.y(true, true, 0.5f);
                        break;
                    case 2:
                        dy3Var2.y(true, true, 1.0f);
                        break;
                    case 3:
                        dy3Var2.y(true, true, 1.5f);
                        break;
                    default:
                        dy3Var2.y(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        a8VarArr[1] = c3;
        a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, ki6.M0(2131744720, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: zi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                dy3 dy3Var2 = dy3Var;
                switch (b32) {
                    case 0:
                        dy3Var2.y(true, true, 0.2f);
                        break;
                    case 1:
                        dy3Var2.y(true, true, 0.5f);
                        break;
                    case 2:
                        dy3Var2.y(true, true, 1.0f);
                        break;
                    case 3:
                        dy3Var2.y(true, true, 1.5f);
                        break;
                    default:
                        dy3Var2.y(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        a8VarArr[2] = c4;
        a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, ki6.M0(2131744723, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: zi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                dy3 dy3Var2 = dy3Var;
                switch (b32) {
                    case 0:
                        dy3Var2.y(true, true, 0.2f);
                        break;
                    case 1:
                        dy3Var2.y(true, true, 0.5f);
                        break;
                    case 2:
                        dy3Var2.y(true, true, 1.0f);
                        break;
                    case 3:
                        dy3Var2.y(true, true, 1.5f);
                        break;
                    default:
                        dy3Var2.y(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        a8VarArr[3] = c5;
        a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, ki6.M0(2131744717, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: zi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                dy3 dy3Var2 = dy3Var;
                switch (b32) {
                    case 0:
                        dy3Var2.y(true, true, 0.2f);
                        break;
                    case 1:
                        dy3Var2.y(true, true, 0.5f);
                        break;
                    case 2:
                        dy3Var2.y(true, true, 1.0f);
                        break;
                    case 3:
                        dy3Var2.y(true, true, 1.5f);
                        break;
                    default:
                        dy3Var2.y(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        a8VarArr[4] = c6;
        bf8Var.g3 = w37Var;
        w37Var.u0(true, qkb.E1);
        Context context2 = bf8Var.getContext();
        x73 x73Var = this.d;
        a8 a8Var = new a8(0, x73Var, context2, false, false);
        bf8Var.h3 = a8Var;
        a8Var.k(ki6.M0(2131744724, null), R.drawable.msg_speed, null);
        bf8Var.a1(true);
        bf8Var.h3.setMinimumWidth(nm.M(196.0f));
        bf8Var.h3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(bf8Var.h3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) bf8Var.h3.getLayoutParams();
        if (ki6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = nm.M(48.0f);
        bf8Var.h3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) bf8Var.g3.b);
        a8 a8Var2 = bf8Var.h3;
        a8Var2.T = new qe8(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        a8Var2.setOnClickListener(new re8(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            j8 j8Var = new j8(aje.B8, x73Var, bf8Var.getContext());
            j8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, nqh.o(-1, 8));
        }
    }

    public final void u(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        tub O0;
        bf8 bf8Var = this.x;
        if (!bf8Var.h1 || storyItem == null || (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) || (O0 = gj7.w1(bf8Var.g2).O0(Long.valueOf(-bf8Var.f1))) == null) {
            return;
        }
        vub P0 = gj7.w1(bf8Var.g2).P0(O0.id);
        if (P0 == null) {
            P0 = xl7.b0(bf8Var.g2).I0(O0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (P0 == null || !P0.can_view_stats) {
            return;
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, ki6.M0(2131742988, null), false, this.d).setOnClickListener(new th((Object) this, (Object) storyItem, (Object) this.e, (Object) O0, (byte) 14));
    }
}
