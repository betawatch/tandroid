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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class xq6 extends FrameLayout implements h0c {
    public TLRPC.FileLocation E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public final byte K;
    public int L;
    public wq6 M;
    public final int N;
    public final lib O;
    public boolean P;
    public final vq6 a;
    public final xxa b;
    public final xxa c;
    public final k0c d;
    public final ad0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public TL_stories.StoryItem r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public xq6(int i, int i2, k0c k0cVar, Context context, boolean z) {
        super(context);
        this.L = -1;
        this.N = znc.t0;
        this.O = new lib(null, false);
        this.d = k0cVar;
        this.I = p0c.u0(p0c.s6, k0cVar);
        this.J = p0c.u0(p0c.h6, k0cVar);
        this.K = i2;
        this.e = new ad0((k0c) null);
        vq6 vq6Var = new vq6(this, context, k0cVar);
        this.a = vq6Var;
        vq6Var.setRoundRadius(bm.M(23.0f));
        boolean z2 = wi6.a0;
        addView(vq6Var, n6f.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        xxa xxaVar = new xxa(context);
        this.b = xxaVar;
        r1c.W(xxaVar, p0c.A6, k0cVar);
        xxaVar.setTextSize(17);
        xxaVar.setTypeface(bm.o());
        xxaVar.setGravity((wi6.a0 ? 5 : 3) | 48);
        boolean z3 = wi6.a0;
        addView(xxaVar, n6f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        xw7.i(xxaVar);
        xxa xxaVar2 = new xxa(context);
        this.c = xxaVar2;
        xxaVar2.setTextSize(14);
        xxaVar2.setGravity((wi6.a0 ? 5 : 3) | 48);
        boolean z4 = wi6.a0;
        addView(xxaVar2, n6f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = p0c.Ei;
            tx9 d0 = p0c.d0(p0c.u0(i3, k0cVar), 1, -1);
            n1c M = r1c.M(i3);
            imageView.setBackground(d0);
            r1c.j(imageView, d0, null, M, k0cVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            r1c.s(imageView, p0c.Di, k0cVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, n6f.e(60, 64, (wi6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new uf5(this, (byte) 28));
            imageView.setContentDescription(wi6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.P) {
            return;
        }
        int i = p0c.s6;
        k0c k0cVar = this.d;
        int u0 = p0c.u0(i, k0cVar);
        int u02 = p0c.u0(p0c.h6, k0cVar);
        if (u0 == this.I && u02 == this.J) {
            return;
        }
        xxa xxaVar = this.c;
        if (xxaVar != null) {
            int textColor = xxaVar.getTextColor();
            if (textColor == this.I) {
                xxaVar.setTextColor(u0);
            } else if (textColor == this.J) {
                xxaVar.setTextColor(u02);
            }
        }
        this.I = u0;
        this.J = u02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        xxa xxaVar = this.c;
        xxa xxaVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            xxaVar2.l("", false);
            xxaVar.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.w = charSequence2;
        this.s = charSequence;
        this.n = tLObject;
        ImageView imageView = this.f;
        byte b = this.K;
        if (imageView != null) {
            boolean c = this.M.c(this, false);
            imageView.setVisibility(c ? 0 : 4);
            boolean z2 = wi6.a0;
            xxaVar2.setLayoutParams(n6f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? c ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, wi6.a0 ? b + 68 : c ? 46 : 28, 0.0f));
            boolean z3 = wi6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? c ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = c ? 46 : 28;
            }
            xxaVar.setLayoutParams(n6f.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = wi6.a0;
                xxaVar2.setLayoutParams(n6f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, wi6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = wi6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                xxaVar.setLayoutParams(n6f.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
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
            vq6 vq6Var = this.a;
            xxa xxaVar = this.b;
            ad0 ad0Var = this.e;
            boolean z2 = true;
            xxa xxaVar2 = this.c;
            if (!z) {
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.ChatPhoto chatPhoto = chat.photo;
                    TLRPC.FileLocation fileLocation3 = chatPhoto != null ? chatPhoto.photo_small : null;
                    if (i != 0) {
                        int i2 = pk7.w5;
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
                    ad0Var.p(chat);
                    CharSequence charSequence = this.s;
                    if (charSequence != null) {
                        this.x = null;
                        xxaVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = chat.title;
                        }
                        this.x = str;
                        xxaVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.I;
                    if (charSequence2 != null) {
                        xxaVar2.setTextColor(i3);
                        xxaVar2.l(this.w, false);
                    } else {
                        xxaVar2.setTextColor(i3);
                        if (chat.participants_count != 0) {
                            if (!bf2.T(chat) || chat.megagroup) {
                                xxaVar2.l(wi6.G(chat.participants_count, "Members", new Object[0]), false);
                            } else {
                                xxaVar2.l(wi6.G(chat.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (chat.has_geo) {
                            xxaVar2.l(wi6.M0(2131748311, null), false);
                        } else if (bf2.t0(chat)) {
                            xxaVar2.l(wi6.M0(2131748307, null), false);
                        } else {
                            xxaVar2.l(wi6.M0(2131748310, null), false);
                        }
                    }
                    this.E = fileLocation3;
                    vq6Var.g(chat, ad0Var);
                    return;
                }
                return;
            }
            TLRPC.User user = (TLRPC.User) tLObject;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation4 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i4 = pk7.w5;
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
                    str2 = moc.r(user);
                }
                z2 = z4;
                if (!z2) {
                    return;
                }
            } else {
                str2 = null;
            }
            ad0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            if (userStatus3 != null) {
                this.y = userStatus3.expires;
            } else {
                this.y = 0;
            }
            CharSequence charSequence3 = this.s;
            if (charSequence3 != null) {
                this.x = null;
                xxaVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = moc.r(user);
                }
                this.x = str2;
                xxaVar.l(o40.f(xxaVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                xxaVar2.setTextColor(this.I);
                xxaVar2.l(this.w, false);
            } else {
                String q = qi3.q(user);
                if (user.bot) {
                    xxaVar2.setTextColor(this.I);
                    if (this.H && !TextUtils.isEmpty(q)) {
                        xxaVar2.l(q, false);
                    } else if (user.bot_chat_history || this.F) {
                        xxaVar2.l(wi6.M0(2131752921, null), false);
                    } else {
                        xxaVar2.l(wi6.M0(2131752922, null), false);
                    }
                } else if (!this.H || TextUtils.isEmpty(q)) {
                    long j = user.id;
                    int i5 = this.N;
                    if (j == znc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || pk7.u1(i5).c0.containsKey(Long.valueOf(user.id)))) {
                        xxaVar2.setTextColor(this.J);
                        xxaVar2.l(wi6.M0(2131747419, null), false);
                    } else {
                        xxaVar2.setTextColor(this.I);
                        xxaVar2.l(wi6.d0(i5, user, null, null), false);
                    }
                } else {
                    xxaVar2.l(q, false);
                    xxaVar2.setTextColor(this.I);
                }
            }
            this.E = fileLocation4;
            vq6Var.g(user, ad0Var);
        }
    }

    public mf0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public lib getStoryAvatarParams() {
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
                p0c.i0.setColor(p0c.u0(i, this.d));
            }
            canvas.drawLine(wi6.a0 ? 0.0f : bm.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (wi6.a0 ? bm.M(68.0f) : 0), getMeasuredHeight() - 1, this.L >= 0 ? p0c.i0 : p0c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(64.0f) + (this.G ? 1 : 0), TLObject.FLAG_30));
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
        r1c.s(this.h, p0c.Vg, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, n6f.e(52, 64, (wi6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(wq6 wq6Var) {
        this.M = wq6Var;
    }

    public void setDividerColor(int i) {
        this.L = i;
    }

    public void setIsAdmin(boolean z) {
        this.F = z;
    }

    public void setNameColor(int i) {
        xxa xxaVar = this.b;
        r1c.q(xxaVar);
        xxaVar.setTextColor(i);
    }

    @Override // h0c
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
