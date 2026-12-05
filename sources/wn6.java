// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wn6 extends FrameLayout implements evb {
    public TLRPC.FileLocation E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public final byte K;
    public int L;
    public vn6 M;
    public final int N;
    public final aeb O;
    public boolean P;
    public final un6 a;
    public final gta b;
    public final gta c;
    public final hvb d;
    public final pc0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public TL_stories.StoryItem r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public wn6(Context context, int i, int i2, boolean z, hvb hvbVar) {
        super(context);
        this.L = -1;
        this.N = nic.t0;
        this.O = new aeb(null, false);
        this.d = hvbVar;
        this.I = lvb.v0(lvb.y6, hvbVar);
        this.J = lvb.v0(lvb.n6, hvbVar);
        this.K = i2;
        this.e = new pc0((hvb) null);
        un6 un6Var = new un6(this, context, hvbVar);
        this.a = un6Var;
        un6Var.setRoundRadius(pl.M(23.0f));
        boolean z2 = ag6.a0;
        addView(un6Var, j0f.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        gta gtaVar = new gta(context);
        this.b = gtaVar;
        jwb.W(gtaVar, lvb.G6, hvbVar);
        gtaVar.setTextSize(17);
        gtaVar.setTypeface(pl.o());
        gtaVar.setGravity((ag6.a0 ? 5 : 3) | 48);
        boolean z3 = ag6.a0;
        addView(gtaVar, j0f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        rt7.i(gtaVar);
        gta gtaVar2 = new gta(context);
        this.c = gtaVar2;
        gtaVar2.setTextSize(14);
        gtaVar2.setGravity((ag6.a0 ? 5 : 3) | 48);
        boolean z4 = ag6.a0;
        addView(gtaVar2, j0f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = lvb.Mi;
            fg0 f0 = lvb.f0(lvb.v0(i3, hvbVar), 1, -1);
            fwb M = jwb.M(i3);
            imageView.setBackground(f0);
            jwb.j(imageView, f0, null, M, hvbVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            jwb.s(imageView, lvb.Li, hvbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, j0f.e(60, 64, (ag6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new ve5(this, (byte) 24));
            imageView.setContentDescription(ag6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.P) {
            return;
        }
        int i = lvb.y6;
        hvb hvbVar = this.d;
        int v0 = lvb.v0(i, hvbVar);
        int v02 = lvb.v0(lvb.n6, hvbVar);
        if (v0 == this.I && v02 == this.J) {
            return;
        }
        gta gtaVar = this.c;
        if (gtaVar != null) {
            int textColor = gtaVar.getTextColor();
            if (textColor == this.I) {
                gtaVar.setTextColor(v0);
            } else if (textColor == this.J) {
                gtaVar.setTextColor(v02);
            }
        }
        this.I = v0;
        this.J = v02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        gta gtaVar = this.c;
        gta gtaVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            gtaVar2.l("", false);
            gtaVar.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.w = charSequence2;
        this.s = charSequence;
        this.n = tLObject;
        ImageView imageView = this.f;
        byte b = this.K;
        if (imageView != null) {
            boolean d = this.M.d(this, false);
            imageView.setVisibility(d ? 0 : 4);
            boolean z2 = ag6.a0;
            gtaVar2.setLayoutParams(j0f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? d ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, ag6.a0 ? b + 68 : d ? 46 : 28, 0.0f));
            boolean z3 = ag6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? d ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = d ? 46 : 28;
            }
            gtaVar.setLayoutParams(j0f.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = ag6.a0;
                gtaVar2.setLayoutParams(j0f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, ag6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = ag6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                gtaVar.setLayoutParams(j0f.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
            }
        }
        this.G = z;
        setWillNotDraw(true ^ z);
        d(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x018f, code lost:
    
        if (r15.equals(r10) != false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0069, code lost:
    
        if (r15.equals(r14.x) != false) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i) {
        String str;
        TLRPC.FileLocation fileLocation;
        String str2;
        TLRPC.UserStatus userStatus;
        TLRPC.FileLocation fileLocation2;
        TLObject tLObject = this.n;
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.User;
            un6 un6Var = this.a;
            gta gtaVar = this.b;
            pc0 pc0Var = this.e;
            boolean z2 = true;
            gta gtaVar2 = this.c;
            if (!z) {
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.ChatPhoto chatPhoto = chat.photo;
                    TLRPC.FileLocation fileLocation3 = chatPhoto != null ? chatPhoto.photo_small : null;
                    if (i != 0) {
                        int i2 = kh7.u5;
                        boolean z3 = (i & 2) != 0 && ((fileLocation = this.E) == null ? fileLocation3 != null : !(fileLocation3 != null && fileLocation.volume_id == fileLocation3.volume_id && fileLocation.local_id == fileLocation3.local_id));
                        if (z3 || this.s != null || (r10 = this.x) == null || (i & 1) == 0) {
                            str = null;
                        } else {
                            str = chat.title;
                        }
                        z2 = z3;
                        if (!z2) {
                            return;
                        }
                    } else {
                        str = null;
                    }
                    pc0Var.p(chat);
                    CharSequence charSequence = this.s;
                    if (charSequence != null) {
                        this.x = null;
                        gtaVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = chat.title;
                        }
                        this.x = str;
                        gtaVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.I;
                    if (charSequence2 != null) {
                        gtaVar2.setTextColor(i3);
                        gtaVar2.l(this.w, false);
                    } else {
                        gtaVar2.setTextColor(i3);
                        if (chat.participants_count != 0) {
                            if (!ne2.T(chat) || chat.megagroup) {
                                gtaVar2.l(ag6.G(chat.participants_count, "Members", new Object[0]), false);
                            } else {
                                gtaVar2.l(ag6.G(chat.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (chat.has_geo) {
                            gtaVar2.l(ag6.M0(2131748385, null), false);
                        } else if (ne2.t0(chat)) {
                            gtaVar2.l(ag6.M0(2131748381, null), false);
                        } else {
                            gtaVar2.l(ag6.M0(2131748384, null), false);
                        }
                    }
                    this.E = fileLocation3;
                    un6Var.g(chat, pc0Var);
                    return;
                }
                return;
            }
            TLRPC.User user = (TLRPC.User) tLObject;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation4 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i4 = kh7.u5;
                boolean z4 = (i & 2) != 0 && ((fileLocation2 = this.E) == null ? fileLocation4 != null : !(fileLocation4 != null && fileLocation2.volume_id == fileLocation4.volume_id && fileLocation2.local_id == fileLocation4.local_id));
                if (!z4 && (i & 4) != 0) {
                    TLRPC.UserStatus userStatus2 = user.status;
                    if ((userStatus2 != null ? userStatus2.expires : 0) != this.y) {
                        z4 = true;
                    }
                }
                if (z4 || this.s != null || this.x == null || (i & 1) == 0) {
                    str2 = null;
                } else {
                    str2 = bjc.r(user);
                }
                z2 = z4;
                if (!z2) {
                    return;
                }
            } else {
                str2 = null;
            }
            pc0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            if (userStatus3 != null) {
                this.y = userStatus3.expires;
            } else {
                this.y = 0;
            }
            CharSequence charSequence3 = this.s;
            if (charSequence3 != null) {
                this.x = null;
                gtaVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = bjc.r(user);
                }
                this.x = str2;
                gtaVar.l(a10.f(gtaVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                gtaVar2.setTextColor(this.I);
                gtaVar2.l(this.w, false);
            } else {
                String q = uh3.q(user);
                if (user.bot) {
                    gtaVar2.setTextColor(this.I);
                    if (this.H && !TextUtils.isEmpty(q)) {
                        gtaVar2.l(q, false);
                    } else if (user.bot_chat_history || this.F) {
                        gtaVar2.l(ag6.M0(2131752919, null), false);
                    } else {
                        gtaVar2.l(ag6.M0(2131752920, null), false);
                    }
                } else if (!this.H || TextUtils.isEmpty(q)) {
                    long j = user.id;
                    int i5 = this.N;
                    if (j == nic.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || kh7.s1(i5).c0.containsKey(Long.valueOf(user.id)))) {
                        gtaVar2.setTextColor(this.J);
                        gtaVar2.l(ag6.M0(2131747500, null), false);
                    } else {
                        gtaVar2.setTextColor(this.I);
                        gtaVar2.l(ag6.d0(i5, user, null, null), false);
                    }
                } else {
                    gtaVar2.l(q, false);
                    gtaVar2.setTextColor(this.I);
                }
            }
            this.E = fileLocation4;
            un6Var.g(user, pc0Var);
        }
    }

    public bf0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public aeb getStoryAvatarParams() {
        return this.O;
    }

    public TL_stories.StoryItem getStoryItem() {
        return this.r;
    }

    public long getUserId() {
        TLObject tLObject = this.n;
        if (tLObject instanceof TLRPC.User) {
            return ((TLRPC.User) tLObject).id;
        }
        return 0L;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.G) {
            int i = this.L;
            if (i >= 0) {
                lvb.k0.setColor(lvb.v0(i, this.d));
            }
            canvas.drawLine(ag6.a0 ? 0.0f : pl.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(68.0f) : 0), getMeasuredHeight() - 1, this.L >= 0 ? lvb.k0 : lvb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(64.0f) + (this.G ? 1 : 0), TLObject.FLAG_30));
    }

    public void setCustomImageVisible(boolean z) {
        ImageView imageView = this.h;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(z ? 0 : 8);
    }

    public void setCustomRightImage(int i) {
        ImageView imageView = new ImageView(getContext());
        this.h = imageView;
        imageView.setImageResource(i);
        this.h.setScaleType(ImageView.ScaleType.CENTER);
        jwb.s(this.h, lvb.dh, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, j0f.e(52, 64, (ag6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(vn6 vn6Var) {
        this.M = vn6Var;
    }

    public void setDividerColor(int i) {
        this.L = i;
    }

    public void setIsAdmin(boolean z) {
        this.F = z;
    }

    public void setNameColor(int i) {
        gta gtaVar = this.b;
        jwb.q(gtaVar);
        gtaVar.setTextColor(i);
    }

    @Override // evb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
