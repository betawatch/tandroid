// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_channels_updateColor;
import org.telegram.tlgen.TLMethod_channels_updateEmojiStatus;
import org.telegram.tlgen.TLMethod_messages_setChatWallPaper;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class yk1 extends e implements r28 {
    public final Drawable A0;
    public final Drawable B0;
    public final Paint C0;
    public TLRPC.EmojiStatus H;
    public TLRPC.WallPaper I;
    public TLRPC.WallPaper J;
    public TLRPC.WallPaper K;
    public Drawable L;
    public SpannableStringBuilder M;
    public boolean N;
    public vi9 O;
    public t7 P;
    public un9 Q;
    public lk1 R;
    public FrameLayout S;
    public d81 T;
    public hk1 U;
    public int V;
    public int W;
    public boolean X;
    public int Y;
    public int Z;
    public final long a;
    public int a0;
    public int b;
    public int b0;
    public TL_stories.TL_premium_boostsStatus c;
    public int c0;
    public boolean d;
    public int d0;
    public int e;
    public boolean e0;
    public int f;
    public int f0;
    public int g0;
    public long h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public long n;
    public int n0;
    public int o0;
    public e p0;
    public ik1 q0;
    public int r;
    public float r0;
    public int s;
    public ValueAnimator s0;
    public boolean t0;
    public z6c u0;
    public final SparseIntArray v0;
    public long w;
    public final qg7 w0;
    public long x;
    public final qg7 x0;
    public TLRPC.EmojiStatus y;
    public final qg7 y0;
    public final qg7 z0;

    public yk1(long j) {
        super(null);
        boolean o = d7c.I.o();
        this.N = o;
        this.V = 0;
        this.t0 = o;
        this.v0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.C0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(d7c.u0(d7c.X6, this.resourceProvider));
        this.A0 = a.b.getDrawable(R.drawable.msg_check_s).mutate();
        this.B0 = a.b.getDrawable(R.drawable.msg_halfcheck).mutate();
        this.a = j;
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            this.b = O0.level;
        }
        cq7.w1(this.currentAccount).I0().a(j, new x0(this, O0, (byte) 16));
        this.resourceProvider = new xk1(this);
        this.w0 = new qg7(0, false, false, this.resourceProvider);
        this.x0 = new qg7(0, false, true, this.resourceProvider);
        this.y0 = new qg7(0, true, false, this.resourceProvider);
        this.z0 = new qg7(0, true, true, this.resourceProvider);
    }

    public static void n1(View view) {
        if (view instanceof mk1) {
            ((mk1) view).updateColors();
            return;
        }
        if (view instanceof w3c) {
            ((w3c) view).updateColors();
        } else if (view instanceof pk1) {
            ((pk1) view).updateColors();
        } else if (view instanceof wk1) {
            ((wk1) view).updateColors();
        }
    }

    public final void G0() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null) {
            return;
        }
        aVar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(d7c.u8) : -1);
        this.actionBar.M((!this.d || this.s == -1) ? getThemedColor(d7c.p8) : -1, false);
    }

    public void H0() {
        G0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(d7c.m8));
        }
        un9 un9Var = this.Q;
        if (un9Var != null && this.d) {
            un9Var.setBackgroundColor(getThemedColor(d7c.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(d7c.U6));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013b  */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0() {
        byte b;
        byte b2;
        byte b3;
        boolean z;
        TLRPC.PeerColor peerColor;
        int i;
        int i2;
        long j;
        ?? r13;
        if (this.c == null || this.T.U) {
            return;
        }
        int i3 = this.b;
        int h1 = h1();
        long j2 = this.a;
        byte b4 = 1;
        if (i3 < h1) {
            this.T.setLoading(true);
            getMessagesController().I0().b(j2, this.c, new ck1(this, b4));
            return;
        }
        int[] iArr = {0};
        final fx0 fx0Var = new fx0((Object) this, (Object) new boolean[]{false}, (Object) new int[]{0}, (Object) iArr, (byte) 2);
        long j3 = -j2;
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j3));
        if (O0 == null) {
            rk4.d("channel is null in ChannelColorAcitivity");
            yw2.v(null, 2131743328, b61.b0(this), R.raw.error, 36);
            return;
        }
        this.T.setLoading(true);
        if (this.e == this.f) {
            b = 3;
            if (this.h == this.n) {
                b2 = 3;
                z = true;
                b3 = 0;
                if (this.r == this.s || this.w != this.x) {
                    TLMethod_channels_updateColor tLMethod_channels_updateColor = new TLMethod_channels_updateColor();
                    tLMethod_channels_updateColor.channel = getMessagesController().j1(j3);
                    tLMethod_channels_updateColor.for_profile = z;
                    peerColor = O0.profile_color;
                    if (peerColor == null) {
                        peerColor = new TLRPC.TL_peerColor();
                        O0.profile_color = peerColor;
                        O0.flags2 |= 256;
                    }
                    i = this.s;
                    if (i < 0) {
                        tLMethod_channels_updateColor.flags |= 4;
                        tLMethod_channels_updateColor.color = i;
                        i2 = peerColor.flags | 1;
                        peerColor.flags = i2;
                        peerColor.color = i;
                    } else {
                        i2 = peerColor.flags & (-2);
                        peerColor.flags = i2;
                    }
                    j = this.x;
                    if (j == 0) {
                        tLMethod_channels_updateColor.flags |= 1;
                        tLMethod_channels_updateColor.background_emoji_id = j;
                        peerColor.flags = i2 | 2;
                        peerColor.background_emoji_id = j;
                    } else {
                        peerColor.flags = i2 & (-3);
                        peerColor.background_emoji_id = 0L;
                    }
                    iArr[b3] = iArr[b3] + 1;
                    final byte b5 = b2;
                    getConnectionsManager().sendRequest(tLMethod_channels_updateColor, new RequestDelegate(this) { // from class: ak1
                        public final /* synthetic */ yk1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b6 = b5;
                            fx0 fx0Var2 = fx0Var;
                            yk1 yk1Var = this.b;
                            switch (b6) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yk1Var.getClass();
                                    }
                                    fx0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yk1Var.getClass();
                                    }
                                    fx0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yk1Var.getClass();
                                    }
                                    fx0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yk1Var.getClass();
                                    }
                                    fx0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                }
                if (!mj2.t(this.I, this.J)) {
                    TLMethod_messages_setChatWallPaper tLMethod_messages_setChatWallPaper = new TLMethod_messages_setChatWallPaper();
                    tLMethod_messages_setChatWallPaper.peer = getMessagesController().n1(j2);
                    TLRPC.WallPaper wallPaper = this.J;
                    if (wallPaper != null) {
                        boolean isEmpty = TextUtils.isEmpty(mj2.h(wallPaper));
                        int i4 = tLMethod_messages_setChatWallPaper.flags | 1;
                        if (isEmpty) {
                            tLMethod_messages_setChatWallPaper.flags = i4;
                            TLRPC.WallPaper wallPaper2 = this.J;
                            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
                                TLRPC.WallPaper wallPaper3 = this.J;
                                tL_inputWallPaper.id = wallPaper3.id;
                                tL_inputWallPaper.access_hash = wallPaper3.access_hash;
                                tLMethod_messages_setChatWallPaper.wallpaper = tL_inputWallPaper;
                            } else if (wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) {
                                TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                                tL_inputWallPaperNoFile.id = this.J.id;
                                tLMethod_messages_setChatWallPaper.wallpaper = tL_inputWallPaperNoFile;
                            }
                        } else {
                            tLMethod_messages_setChatWallPaper.flags = i4;
                            TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile2 = new TLRPC.TL_inputWallPaperNoFile();
                            tLMethod_messages_setChatWallPaper.wallpaper = tL_inputWallPaperNoFile2;
                            tL_inputWallPaperNoFile2.id = 0L;
                            tLMethod_messages_setChatWallPaper.flags |= 4;
                            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                            tLMethod_messages_setChatWallPaper.settings = tL_wallPaperSettings;
                            tL_wallPaperSettings.flags |= 128;
                            tL_wallPaperSettings.emoticon = mj2.h(this.J);
                        }
                    }
                    iArr[b3] = iArr[b3] + 1;
                    final byte b6 = b3;
                    getConnectionsManager().sendRequest(tLMethod_messages_setChatWallPaper, new RequestDelegate(this) { // from class: ak1
                        public final /* synthetic */ yk1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b62 = b6;
                            fx0 fx0Var2 = fx0Var;
                            yk1 yk1Var = this.b;
                            switch (b62) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yk1Var.getClass();
                                    }
                                    fx0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yk1Var.getClass();
                                    }
                                    fx0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yk1Var.getClass();
                                    }
                                    fx0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yk1Var.getClass();
                                    }
                                    fx0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                    TLRPC.ChatFull P0 = getMessagesController().P0(j3);
                    mj2.e(this.currentAccount).p(j2, this.J);
                    if (P0 != null) {
                        TLRPC.WallPaper wallPaper4 = this.J;
                        int i5 = P0.flags2;
                        if (wallPaper4 == null) {
                            P0.flags2 = i5 & (-129);
                            P0.wallpaper = null;
                        } else {
                            P0.flags2 = i5 | 128;
                            P0.wallpaper = wallPaper4;
                        }
                        getMessagesController().h4(P0);
                        v28 notificationCenter = getNotificationCenter();
                        Boolean bool = Boolean.FALSE;
                        notificationCenter.k(v28.V, P0, 0, bool, bool);
                    }
                }
                if (im3.a(this.y, this.H)) {
                    TLMethod_channels_updateEmojiStatus tLMethod_channels_updateEmojiStatus = new TLMethod_channels_updateEmojiStatus();
                    tLMethod_channels_updateEmojiStatus.channel = getMessagesController().j1(j3);
                    TLRPC.EmojiStatus emojiStatus = this.H;
                    if (emojiStatus == null || (emojiStatus instanceof TLRPC.TL_emojiStatusEmpty)) {
                        tLMethod_channels_updateEmojiStatus.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        O0.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        O0.flags2 &= -513;
                    } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                        TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
                        tL_inputEmojiStatusCollectible.collectible_id = tL_emojiStatusCollectible.collectible_id;
                        tL_inputEmojiStatusCollectible.flags = tL_emojiStatusCollectible.flags;
                        tL_inputEmojiStatusCollectible.until = tL_emojiStatusCollectible.until;
                        tLMethod_channels_updateEmojiStatus.emoji_status = tL_inputEmojiStatusCollectible;
                        O0.emoji_status = this.H;
                        O0.flags |= 512;
                    } else {
                        tLMethod_channels_updateEmojiStatus.emoji_status = emojiStatus;
                        O0.emoji_status = emojiStatus;
                        O0.flags |= 512;
                    }
                    getMessagesController().D5(j2, this.H);
                    r13 = 0;
                    final byte b7 = 1;
                    iArr[0] = iArr[0] + 1;
                    getConnectionsManager().sendRequest(tLMethod_channels_updateEmojiStatus, new RequestDelegate(this) { // from class: ak1
                        public final /* synthetic */ yk1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b62 = b7;
                            fx0 fx0Var2 = fx0Var;
                            yk1 yk1Var = this.b;
                            switch (b62) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yk1Var.getClass();
                                    }
                                    fx0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yk1Var.getClass();
                                    }
                                    fx0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yk1Var.getClass();
                                    }
                                    fx0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yk1Var.getClass();
                                    }
                                    fx0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                } else {
                    r13 = 0;
                }
                if (iArr[r13] != 0) {
                    finishFragment();
                    this.T.setLoading(r13);
                    return;
                }
                getMessagesController().g4(O0, r13);
                v28 notificationCenter2 = getNotificationCenter();
                int i6 = cq7.A5;
                Object[] objArr = new Object[1];
                objArr[r13] = Integer.valueOf(TLObject.FLAG_19);
                notificationCenter2.k(2, objArr);
                return;
            }
        } else {
            b = 3;
        }
        TLMethod_channels_updateColor tLMethod_channels_updateColor2 = new TLMethod_channels_updateColor();
        tLMethod_channels_updateColor2.channel = getMessagesController().j1(j3);
        tLMethod_channels_updateColor2.for_profile = false;
        TLRPC.PeerColor peerColor2 = O0.color;
        if (peerColor2 == null) {
            peerColor2 = new TLRPC.TL_peerColor();
            O0.color = peerColor2;
            O0.flags2 |= 128;
        }
        int i7 = tLMethod_channels_updateColor2.flags;
        b2 = b;
        tLMethod_channels_updateColor2.flags = i7 | 4;
        int i8 = this.f;
        tLMethod_channels_updateColor2.color = i8;
        int i9 = peerColor2.flags;
        b3 = 0;
        int i10 = i9 | 1;
        peerColor2.flags = i10;
        peerColor2.color = i8;
        z = true;
        long j4 = this.n;
        if (j4 != 0) {
            tLMethod_channels_updateColor2.flags = i7 | 5;
            tLMethod_channels_updateColor2.background_emoji_id = j4;
            peerColor2.flags = i9 | 3;
            peerColor2.background_emoji_id = j4;
        } else {
            peerColor2.flags = i10 & (-3);
            peerColor2.background_emoji_id = 0L;
        }
        iArr[0] = iArr[0] + 1;
        final byte b8 = 2;
        getConnectionsManager().sendRequest(tLMethod_channels_updateColor2, new RequestDelegate(this) { // from class: ak1
            public final /* synthetic */ yk1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b62 = b8;
                fx0 fx0Var2 = fx0Var;
                yk1 yk1Var = this.b;
                switch (b62) {
                    case 0:
                        if (tLObject instanceof TLRPC.Updates) {
                            yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                        } else {
                            yk1Var.getClass();
                        }
                        fx0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof TLRPC.Updates) {
                            yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                        } else {
                            yk1Var.getClass();
                        }
                        fx0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof TLRPC.Updates) {
                            yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                        } else {
                            yk1Var.getClass();
                        }
                        fx0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof TLRPC.Updates) {
                            yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                        } else {
                            yk1Var.getClass();
                        }
                        fx0Var2.a(tL_error);
                        break;
                }
            }
        });
        if (this.r == this.s) {
        }
        TLMethod_channels_updateColor tLMethod_channels_updateColor3 = new TLMethod_channels_updateColor();
        tLMethod_channels_updateColor3.channel = getMessagesController().j1(j3);
        tLMethod_channels_updateColor3.for_profile = z;
        peerColor = O0.profile_color;
        if (peerColor == null) {
        }
        i = this.s;
        if (i < 0) {
        }
        j = this.x;
        if (j == 0) {
        }
        iArr[b3] = iArr[b3] + 1;
        final byte b52 = b2;
        getConnectionsManager().sendRequest(tLMethod_channels_updateColor3, new RequestDelegate(this) { // from class: ak1
            public final /* synthetic */ yk1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b62 = b52;
                fx0 fx0Var2 = fx0Var;
                yk1 yk1Var = this.b;
                switch (b62) {
                    case 0:
                        if (tLObject instanceof TLRPC.Updates) {
                            yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                        } else {
                            yk1Var.getClass();
                        }
                        fx0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof TLRPC.Updates) {
                            yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                        } else {
                            yk1Var.getClass();
                        }
                        fx0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof TLRPC.Updates) {
                            yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                        } else {
                            yk1Var.getClass();
                        }
                        fx0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof TLRPC.Updates) {
                            yk1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                        } else {
                            yk1Var.getClass();
                        }
                        fx0Var2.a(tL_error);
                        break;
                }
            }
        });
        if (!mj2.t(this.I, this.J)) {
        }
        if (im3.a(this.y, this.H)) {
        }
        if (iArr[r13] != 0) {
        }
    }

    public void J0() {
        un9 un9Var = new un9(getParentActivity(), this.resourceProvider);
        this.Q = un9Var;
        un9Var.setSections(false);
    }

    public final View K0(int i) {
        for (int i2 = 0; i2 < this.Q.getChildCount(); i2++) {
            View childAt = this.Q.getChildAt(i2);
            this.Q.getClass();
            if (RecyclerView.U(childAt) == i) {
                return childAt;
            }
        }
        return null;
    }

    public int L0() {
        return getMessagesController().r4.v2.f();
    }

    public int M0() {
        return 0;
    }

    public int N0() {
        return 0;
    }

    public final TLRPC.Document O0(TLRPC.StickerSet stickerSet) {
        if (stickerSet != null && stickerSet.thumb_document_id == 0) {
            TLRPC.TL_messages_stickerSet b0 = getMediaDataController().b0(stickerSet);
            if (!b0.documents.isEmpty()) {
                return b0.documents.get(0);
            }
        }
        return null;
    }

    public final long P0(TLRPC.StickerSet stickerSet) {
        if (stickerSet == null) {
            return 0L;
        }
        long j = stickerSet.thumb_document_id;
        if (j == 0) {
            TLRPC.TL_messages_stickerSet b0 = getMediaDataController().b0(stickerSet);
            if (!b0.documents.isEmpty()) {
                return b0.documents.get(0).id;
            }
        }
        return j;
    }

    public int Q0() {
        return 2131752343;
    }

    public int R0() {
        return getMessagesController().r4.m2.f();
    }

    public int S0() {
        return 2131752344;
    }

    public int T0() {
        return 0;
    }

    public int U0() {
        return 3;
    }

    public int V0() {
        return getMessagesController().r4.l2.f();
    }

    public int W0() {
        return 2131752249;
    }

    public int X0() {
        return 0;
    }

    public int Y0() {
        return 0;
    }

    public int Z0() {
        return 2131752187;
    }

    public int a1() {
        return getMessagesController().r4.u2.f();
    }

    public int b1() {
        return 2131752188;
    }

    public final boolean c1() {
        return (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && im3.a(this.y, this.H) && mj2.t(this.I, this.J)) ? false : true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        t7 c;
        cq7 messagesController = getMessagesController();
        long j = -this.a;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        if (O0 != null) {
            int F = fh2.F(O0);
            this.f = F;
            this.e = F;
            long G = fh2.G(O0);
            this.n = G;
            this.h = G;
            int I = fh2.I(O0);
            this.s = I;
            this.r = I;
            long J = fh2.J(O0);
            this.x = J;
            this.w = J;
            TLRPC.EmojiStatus emojiStatus = O0.emoji_status;
            this.H = emojiStatus;
            this.y = emojiStatus;
        }
        TLRPC.ChatFull P0 = getMessagesController().P0(j);
        if (P0 != null) {
            TLRPC.WallPaper wallPaper = P0.wallpaper;
            this.J = wallPaper;
            this.I = wallPaper;
            String h = mj2.h(wallPaper);
            if (h != null && h.length() == 0) {
                this.K = this.I;
            }
        }
        u8 u8Var = new u8(this, (byte) 22);
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null) {
            v3bVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setTitle(uo6.M0(2131752360, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(u8Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setTitle(uo6.M0(2131752360, null));
            this.actionBar.setActionBarMenuOnItemClick(u8Var);
        }
        vi9 vi9Var = new vi9(R.raw.sun_outline, cn.M(28.0f), cn.M(28.0f), true, null);
        this.O = vi9Var;
        vi9Var.h = true;
        if (this.N) {
            vi9Var.I(35);
            this.O.L(36);
        } else {
            vi9Var.L(0);
            this.O.I(0);
        }
        this.O.d0 = true;
        int u0 = d7c.u0(d7c.D9, this.resourceProvider);
        this.O.M(u0, "Sunny");
        this.O.M(u0, "Path 6");
        this.O.M(u0, "Path");
        this.O.M(u0, "Path 5");
        v3b v3bVar2 = this.simpleActionBar;
        if (v3bVar2 != null) {
            b4b F2 = v3bVar2.F();
            vi9 vi9Var2 = this.O;
            F2.getClass();
            c = F2.b(1, 0, null, vi9Var2, cn.M(48.0f), null);
        } else {
            c = this.actionBar.z().c(1, this.O);
        }
        this.P = c;
        FrameLayout frameLayout = new FrameLayout(context);
        r1();
        J0();
        if (this.d) {
            this.Q.setBackgroundColor(getThemedColor(d7c.U6));
        } else {
            setHasOwnBackground(true);
            this.Q.setSectionsDrawBackground(true);
        }
        un9 un9Var = this.Q;
        lk1 lk1Var = new lk1(this);
        this.R = lk1Var;
        un9Var.setAdapter(lk1Var);
        new wh5(3);
        this.Q.setLayoutManager(new bi6());
        frameLayout.addView(this.Q, eff.d(-1, -1.0f, v28.D1, 0.0f, 0.0f, 0.0f, this.d ? 68.0f : 0.0f));
        this.Q.setOnItemClickListener(new k0(this, P0, (byte) 5));
        rh3 rh3Var = new rh3();
        rh3Var.n(350L);
        rh3Var.o(k93.h);
        rh3Var.C = false;
        rh3Var.m = false;
        this.Q.setItemAnimator(rh3Var);
        d81 d81Var = new d81(this.resourceProvider, context, true);
        d81Var.setRoundRadius(24);
        this.T = d81Var;
        d81Var.i(uo6.M0(2131754171, null), false, true);
        this.T.setOnClickListener(new x91(this, (byte) 9));
        m1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        if (this.d) {
            f8c.h(d7c.U6, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.S));
        }
        this.S.addView(this.T, eff.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.S, eff.e(-1, 68, 80));
        setBulletinDelegate(new k00(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public boolean d1() {
        return false;
    }

    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.v3;
        byte b = 2;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                l1((TL_stories.TL_premium_boostsStatus) objArr[0]);
            }
        } else if (i == v28.Y2) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return;
            }
            getMessagesController().I0().a(j, new ck1(this, b));
        } else if (i == v28.A1 && j == ((Long) objArr[0]).longValue()) {
            dx5 dx5Var = this.parentLayout;
            if (dx5Var == null || dx5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e1(TLRPC.ChatFull chatFull, View view, int i) {
        long j;
        long f;
        byte b = 0;
        if (!(view instanceof mk1)) {
            if (i == this.i0) {
                this.s = -1;
                this.x = 0L;
                if (this.H instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.H = null;
                }
                q1();
                m1(true);
                r1();
                o1(true);
                return;
            }
            if (i == this.b0) {
                Activity parentActivity = getParentActivity();
                z6c z6cVar = this.resourceProvider;
                ck1 ck1Var = new ck1(this, b);
                ob5 ob5Var = new ob5(this);
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
                int i2 = aj2.e2;
                y42 y42Var = new y42(parentActivity, this, false, false, false, z6cVar);
                y42Var.Y0(uo6.M0(2131752062, null));
                y42Var.g3 = new qi2(y42Var, tL_premium_boostsStatus, z6cVar, ob5Var, this.a, ck1Var, this);
                y42Var.X0(1, false);
                y42Var.v0();
                y42Var.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                y42Var.show();
                return;
            }
            return;
        }
        int i3 = this.n0;
        long j2 = this.a;
        if (i == i3) {
            if (chatFull != null) {
                up5 up5Var = new up5(-j2);
                up5Var.q0(chatFull);
                presentFragment(up5Var);
                return;
            }
            return;
        }
        if (i == this.Y) {
            f = this.n;
        } else if (i == this.g0) {
            f = this.x;
        } else {
            if (i != this.j0) {
                j = 0;
                if (i != this.l0) {
                    int T0 = T0();
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.c;
                    if (tL_premium_boostsStatus2 != null && tL_premium_boostsStatus2.level < T0) {
                        i1(29);
                        return;
                    }
                    up5 up5Var2 = new up5(-j2, 0);
                    up5Var2.q0(chatFull);
                    presentFragment(up5Var2);
                    return;
                }
                mk1 mk1Var = (mk1) view;
                boolean z = i == this.j0;
                bk1 bk1Var = new bk1(this, i, view);
                int u0 = this.H instanceof TLRPC.TL_emojiStatusCollectible ? d7c.u0(d7c.p6, this.resourceProvider) : mk1Var.f;
                if (this.U == null) {
                    pn pnVar = mk1Var.c;
                    oia[] oiaVarArr = new oia[1];
                    boolean z2 = ((float) (mk1Var.getHeight() + mk1Var.getTop())) > ((float) this.Q.getMeasuredHeight()) / 2.0f;
                    float M = cn.M(330.0f);
                    Point point = cn.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(cn.M(324.0f), point.x * 0.95f);
                    Drawable[] drawableArr = pnVar.f;
                    Drawable drawable = drawableArr[1];
                    if (drawable != null) {
                        if (drawable instanceof rn) {
                            ((rn) drawable).n(pnVar);
                        }
                        drawableArr[1] = null;
                    }
                    pnVar.f();
                    mk1Var.f();
                    Rect rect = cn.Q;
                    rect.set(pnVar.getBounds());
                    int M2 = z2 ? (cn.M(12.0f) + (-rect.centerY())) - min : (-(mk1Var.getHeight() - rect.centerY())) - cn.M(16.0f);
                    gk1 gk1Var = new gk1(this, this, getParentActivity(), Integer.valueOf(rect.centerX() - (point.x - min2)), z ? z2 ? 10 : 9 : z2 ? 5 : 7, getResourceProvider(), z2 ? 24 : 16, u0, bk1Var, oiaVarArr);
                    gk1Var.k1 = true;
                    gk1Var.setSelected(j == 0 ? null : Long.valueOf(j));
                    gk1Var.setSaveState(3);
                    gk1Var.x(pnVar, mk1Var);
                    hk1 hk1Var = new hk1(this, gk1Var);
                    this.U = hk1Var;
                    oiaVarArr[0] = hk1Var;
                    hk1Var.showAsDropDown(mk1Var, 0, M2, 53);
                    oiaVarArr[0].a();
                    return;
                }
                return;
            }
            TLRPC.EmojiStatus emojiStatus = this.H;
            f = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id : im3.f(emojiStatus);
        }
        j = f;
        if (i != this.l0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f1(yj1 yj1Var) {
        int i;
        int i2;
        if (this.e != this.f) {
            tp7 tp7Var = getMessagesController().K3;
            sp7 d = tp7Var == null ? null : tp7Var.d(this.f);
            if (d != null && d.l(this.d) > this.b) {
                i = d.l(this.d);
                if (this.r != this.s) {
                    tp7 tp7Var2 = getMessagesController().L3;
                    sp7 d2 = tp7Var2 != null ? tp7Var2.d(this.s) : null;
                    if (d2 != null && d2.l(this.d) > this.b) {
                        i = d2.l(this.d);
                        i2 = 24;
                        int i3 = i;
                        if (this.h != this.n && getMessagesController().r4.k2.f() > this.b) {
                            i2 = 27;
                        }
                        if (this.w != this.x && V0() > this.b) {
                            i2 = 28;
                        }
                        byte b = 26;
                        if (!im3.a(this.y, this.H) && R0() > this.b) {
                            i2 = !(this.H instanceof TLRPC.TL_emojiStatusCollectible) ? 26 : 25;
                        }
                        if (!mj2.t(this.I, this.J)) {
                            i2 = !TextUtils.isEmpty(mj2.h(this.J)) ? 22 : 23;
                        }
                        int i4 = i2;
                        if (getParentActivity() == null || getParentActivity() == null) {
                            return;
                        }
                        fk1 fk1Var = new fk1(this, getParentActivity(), i4, this.currentAccount, getResourceProvider(), i3);
                        fk1Var.n1(yj1Var);
                        fk1Var.m1(this.c, true);
                        long j = this.a;
                        fk1Var.o1(j);
                        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
                        if (O0 != null) {
                            fk1Var.K2 = new f31(this, O0, b);
                        }
                        showDialog(fk1Var);
                        this.T.setLoading(false);
                        return;
                    }
                }
                i2 = 20;
                int i32 = i;
                if (this.h != this.n) {
                    i2 = 27;
                }
                if (this.w != this.x) {
                    i2 = 28;
                }
                byte b2 = 26;
                if (!im3.a(this.y, this.H)) {
                    if (!(this.H instanceof TLRPC.TL_emojiStatusCollectible)) {
                    }
                }
                if (!mj2.t(this.I, this.J)) {
                }
                int i42 = i2;
                if (getParentActivity() == null) {
                    return;
                } else {
                    return;
                }
            }
        }
        i = 0;
        if (this.r != this.s) {
        }
        i2 = 20;
        int i322 = i;
        if (this.h != this.n) {
        }
        if (this.w != this.x) {
        }
        byte b22 = 26;
        if (!im3.a(this.y, this.H)) {
        }
        if (!mj2.t(this.I, this.J)) {
        }
        int i422 = i2;
        if (getParentActivity() == null) {
        }
    }

    public final void g1() {
        z6c z6cVar = this.resourceProvider;
        if (z6cVar instanceof xk1) {
            yk1 yk1Var = ((xk1) z6cVar).a;
            yk1Var.N = !yk1Var.N;
            yk1Var.s1();
            yk1Var.o1(false);
        } else {
            this.N = !this.N;
            s1();
        }
        j1(this.N, true);
        o1(false);
        d7c.wm++;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        if (this.d) {
            return null;
        }
        return this.Q;
    }

    public final int h1() {
        int i = 0;
        if (this.e != this.f) {
            tp7 tp7Var = getMessagesController().K3;
            sp7 d = tp7Var == null ? null : tp7Var.d(this.f);
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().r4.k2.f());
        }
        if (this.r != this.s) {
            tp7 tp7Var2 = getMessagesController().L3;
            sp7 d2 = tp7Var2 != null ? tp7Var2.d(this.s) : null;
            if (d2 != null) {
                i = Math.max(i, d2.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, V0());
        }
        if (!im3.a(this.y, this.H)) {
            i = Math.max(i, R0());
        }
        return !mj2.t(this.I, this.J) ? Math.max(i, a1()) : i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return !this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !c1() || this.b < h1();
    }

    public final void j1(boolean z, boolean z2) {
        if (this.t0 != z) {
            this.t0 = z;
            if (z2) {
                vi9 vi9Var = this.O;
                vi9Var.L(z ? vi9Var.e[0] : 0);
                vi9 vi9Var2 = this.O;
                if (vi9Var2 != null) {
                    vi9Var2.start();
                    return;
                }
                return;
            }
            int i = z ? this.O.e[0] - 1 : 0;
            this.O.J(i, false, true);
            this.O.L(i);
            t7 t7Var = this.P;
            if (t7Var != null) {
                t7Var.invalidate();
            }
        }
    }

    public final void k1() {
        if (getVisibleDialog() != null) {
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = uo6.M0(2131752359, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131752358, null);
        alertDialog$Builder.g(uo6.M0(2131751292, null), new we(this) { // from class: ek1
            public final /* synthetic */ yk1 b;

            {
                this.b = this;
            }

            @Override // we
            public final void y(ef efVar2, int i) {
                byte b2 = b;
                yk1 yk1Var = this.b;
                switch (b2) {
                    case 0:
                        yk1Var.finishFragment();
                        break;
                    default:
                        yk1Var.I0();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.j(uo6.M0(2131754169, null), new we(this) { // from class: ek1
            public final /* synthetic */ yk1 b;

            {
                this.b = this;
            }

            @Override // we
            public final void y(ef efVar2, int i) {
                byte b22 = b2;
                yk1 yk1Var = this.b;
                switch (b22) {
                    case 0:
                        yk1Var.finishFragment();
                        break;
                    default:
                        yk1Var.I0();
                        break;
                }
            }
        });
        showDialog(efVar);
        f8c.X((TextView) efVar.d(-2), d7c.k7, getResourceProvider());
    }

    public final void l1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus) {
        if (tL_premium_boostsStatus != null) {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-this.a));
            this.c = tL_premium_boostsStatus;
            int i = tL_premium_boostsStatus.level;
            this.b = i;
            if (O0 != null) {
                O0.level = i;
            }
            lk1 lk1Var = this.R;
            if (lk1Var != null) {
                lk1Var.f();
            }
            m1(true);
        }
    }

    public void m1(boolean z) {
        if (this.T == null || this.c == null) {
            return;
        }
        int h1 = h1();
        if (this.b >= h1) {
            this.T.g(null, z);
            return;
        }
        if (this.M == null) {
            this.M = new SpannableStringBuilder("l");
            nr2 nr2Var = new nr2(R.drawable.mini_switch_lock, 0);
            nr2Var.n = 1;
            this.M.setSpan(nr2Var, 0, 1, 33);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.M).append((CharSequence) uo6.G(h1, "BoostLevelRequired", new Object[0]));
        this.T.g(spannableStringBuilder, z);
    }

    public void o1(boolean z) {
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null) {
            v3bVar.updateColors();
        } else {
            this.actionBar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(d7c.u8) : -1);
            this.actionBar.M((!this.d || this.s == -1) ? getThemedColor(d7c.p8) : -1, false);
            this.actionBar.L(getThemedColor(d7c.n8), false);
        }
        if (z) {
            return;
        }
        this.R.f();
        cn.e0(this.Q, new zo0(this));
        if (this.d) {
            this.S.setBackgroundColor(getThemedColor(d7c.U6));
        }
        this.T.updateColors();
        setNavigationBarColor(getNavigationBarColor());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.b < h1() || !c1()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        k1();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean onFragmentCreate() {
        getMediaDataController().b1();
        getNotificationCenter().b(this, v28.Y2);
        getNotificationCenter().b(this, v28.v3);
        getNotificationCenter().b(this, v28.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v28.Y2);
        getNotificationCenter().n(this, v28.v3);
        getNotificationCenter().n(this, v28.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.d || this.S == null) {
            return;
        }
        int M = cn.M(68.0f) + i4;
        ViewGroup.LayoutParams layoutParams = this.S.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.S.setLayoutParams(layoutParams);
        }
        if (this.S.getPaddingLeft() != i || this.S.getPaddingRight() != i3 || this.S.getPaddingBottom() != i4) {
            this.S.setPadding(i, 0, i3, i4);
        }
        zi0.i(this.Q, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), cn.M(68.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            H0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        x26 x26Var = this.mSystemInsets;
        onInsets(x26Var.a, x26Var.b, x26Var.c, x26Var.d);
    }

    public final void p1(boolean z) {
        qh7 messageObject;
        View K0 = K0(this.W);
        View K02 = K0(this.X ? 1 : 0);
        View K03 = K0(this.Y);
        View K04 = K0(this.a0);
        if (K0 instanceof dac) {
            dac dacVar = (dac) K0;
            dg2[] cells = dacVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                dg2 dg2Var = cells[i];
                if (dg2Var != null && (messageObject = dg2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = s29.e(this.L, this.currentAccount, this.J, this.N);
            this.L = e;
            dacVar.setOverrideBackground(e);
        }
        if (K02 instanceof yj8) {
            ((yj8) K02).a(this.f, z);
        } else if (K02 instanceof pk1) {
            ((pk1) K02).a(this.f, z);
        }
        if (K03 instanceof mk1) {
            mk1 mk1Var = (mk1) K03;
            mk1Var.a(this.currentAccount, this.f, true);
            mk1Var.c(this.n, false, z);
        }
        if (K04 instanceof wk1) {
            wk1 wk1Var = (wk1) K04;
            String h = mj2.h(this.J);
            if (h == null && this.J == null && this.K != null) {
                h = "❌";
            }
            wk1Var.a(h, z);
            wk1Var.setGalleryWallpaper(this.K);
        }
    }

    public final void q1() {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        View K0 = K0(this.d0);
        View K02 = K0(this.f0);
        View K03 = K0(this.g0);
        View K04 = K0(this.j0);
        View K05 = K0(this.l0);
        View K06 = K0(this.n0);
        if (K0 instanceof rk1) {
            TLRPC.EmojiStatus emojiStatus = this.H;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                rk1 rk1Var = (rk1) K0;
                qk1 qk1Var = rk1Var.b;
                sp7 a = sp7.a(emojiStatus);
                qk1Var.c(a, true);
                rk1Var.a.c(a, true);
                qk1Var.d(((TLRPC.TL_emojiStatusCollectible) this.H).pattern_document_id, true, true);
            } else {
                rk1 rk1Var2 = (rk1) K0;
                qk1 qk1Var2 = rk1Var2.b;
                int i = this.s;
                qk1Var2.b(i, true);
                rk1Var2.a.b(rk1Var2.h.currentAccount, i, true);
                qk1Var2.d(this.x, false, true);
            }
            rk1 rk1Var3 = (rk1) K0;
            qk1 qk1Var3 = rk1Var3.b;
            qk1Var3.e(im3.f(this.H), false, true);
            qk1Var3.a(this.f);
            rk1Var3.updateColors();
        }
        if (K02 instanceof yj8) {
            ((yj8) K02).a(this.s, true);
        } else if (K02 instanceof pk1) {
            ((pk1) K02).a(this.f, true);
        }
        if (K03 instanceof mk1) {
            mk1 mk1Var = (mk1) K03;
            mk1Var.a(this.currentAccount, this.s, false);
            mk1Var.c(this.x, false, true);
        }
        if (K04 instanceof mk1) {
            TLRPC.EmojiStatus emojiStatus2 = this.H;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((mk1) K04).b(sp7.a(emojiStatus2));
            } else {
                ((mk1) K04).a(this.currentAccount, this.s, false);
            }
            ((mk1) K04).c(im3.f(this.H), im3.A(this.H), true);
        }
        boolean z = K05 instanceof mk1;
        long j = this.a;
        if (z) {
            mk1 mk1Var2 = (mk1) K05;
            mk1Var2.a(this.currentAccount, this.s, false);
            TLRPC.ChatFull P0 = getMessagesController().P0(-j);
            if (P0 == null || (stickerSet2 = P0.emojiset) == null) {
                mk1Var2.c(0L, false, false);
            } else {
                mk1Var2.c(P0(stickerSet2), false, false);
            }
        }
        if (K06 instanceof mk1) {
            TLRPC.ChatFull P02 = getMessagesController().P0(-j);
            if (P02 == null || (stickerSet = P02.stickerset) == null) {
                ((mk1) K06).c(0L, false, false);
            } else {
                ((mk1) K06).d(O0(stickerSet));
            }
        }
        r1();
    }

    public void r1() {
        lk1 lk1Var;
        lk1 lk1Var2;
        this.W = 0;
        this.X = true;
        this.Y = 2;
        this.Z = 3;
        this.a0 = 4;
        this.b0 = 5;
        this.c0 = 6;
        this.d0 = 7;
        this.f0 = 8;
        this.V = 10;
        this.g0 = 9;
        if (this.x != 0 || this.s >= 0 || (this.H instanceof TLRPC.TL_emojiStatusCollectible)) {
            boolean z = this.i0 >= 0;
            this.V = 11;
            this.i0 = 10;
            if (!z && (lk1Var = this.R) != null) {
                lk1Var.i(10);
                this.R.g(this.g0);
            }
        } else {
            int i = this.i0;
            this.i0 = -1;
            if (i >= 0 && (lk1Var2 = this.R) != null) {
                lk1Var2.s(i);
                this.R.g(this.g0);
            }
        }
        int i2 = this.V;
        this.h0 = i2;
        this.j0 = i2 + 1;
        this.V = i2 + 3;
        this.k0 = i2 + 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0 A[LOOP:1: B:32:0x009a->B:34:0x00a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s1() {
        SparseIntArray T0;
        int[] iArr;
        int i;
        b7c i2;
        View K0;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (d7c.Q0(string) == null || d7c.Q0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (d7c.Q0(string2) == null || !d7c.Q0(string2).o()) {
            string2 = "Dark Blue";
        }
        c7c c7cVar = d7c.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (c7cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            c7c Q0 = !this.N ? d7c.Q0(str2) : d7c.Q0(str);
            this.v0.clear();
            String[] strArr = new String[1];
            String str3 = Q0.d;
            T0 = str3 == null ? d7c.T0(null, str3, strArr) : d7c.T0(new File(Q0.b), null, strArr);
            iArr = d7c.Zl;
            if (iArr != null) {
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    this.v0.put(i3, iArr[i3]);
                }
            }
            for (i = 0; i < T0.size(); i++) {
                this.v0.put(T0.keyAt(i), T0.valueAt(i));
            }
            i2 = Q0.i(false);
            if (i2 != null) {
                i2.d(T0, this.v0);
            }
            this.C0.setColor(d7c.u0(d7c.X6, this.resourceProvider));
            this.L = s29.e(this.L, this.currentAccount, this.J, this.N);
            K0 = K0(this.W);
            if (K0 instanceof dac) {
                return;
            }
            ((dac) K0).setOverrideBackground(this.L);
            return;
        }
        str = string;
        if (!this.N) {
        }
        this.v0.clear();
        String[] strArr2 = new String[1];
        String str32 = Q0.d;
        if (str32 == null) {
        }
        iArr = d7c.Zl;
        if (iArr != null) {
        }
        while (i < T0.size()) {
        }
        i2 = Q0.i(false);
        if (i2 != null) {
        }
        this.C0.setColor(d7c.u0(d7c.X6, this.resourceProvider));
        this.L = s29.e(this.L, this.currentAccount, this.J, this.N);
        K0 = K0(this.W);
        if (K0 instanceof dac) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(z6c z6cVar) {
        this.u0 = z6cVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public void i1(int i) {
    }
}
