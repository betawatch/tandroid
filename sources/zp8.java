// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zp8 extends t99 {
    public final Context c;
    public final /* synthetic */ PrivacyControlActivity d;

    public zp8(PrivacyControlActivity privacyControlActivity, Context context) {
        this.d = privacyControlActivity;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int b = xa9Var.b();
        PrivacyControlActivity privacyControlActivity = this.d;
        if (b == privacyControlActivity.d0) {
            i7 = ((e) privacyControlActivity).currentAccount;
            if (!rw2.r(i7).t(3)) {
                return true;
            }
        }
        i = privacyControlActivity.currentPhotoForRestRow;
        if (b == i || b == privacyControlActivity.b0) {
            return true;
        }
        i2 = privacyControlActivity.photoForRestRow;
        if (b == i2) {
            return true;
        }
        i3 = privacyControlActivity.readRow;
        if (b == i3) {
            return true;
        }
        i4 = privacyControlActivity.showGiftIconRow;
        if (b == i4 || b == privacyControlActivity.g0 || b == privacyControlActivity.p0 || b == privacyControlActivity.q0 || b == privacyControlActivity.r0 || b == privacyControlActivity.o0 || b == privacyControlActivity.n0) {
            return true;
        }
        if (privacyControlActivity.E == 12 && privacyControlActivity.y0()) {
            return false;
        }
        i5 = privacyControlActivity.nobodyRow;
        if (b == i5 || b == privacyControlActivity.Q || b == privacyControlActivity.i0) {
            return true;
        }
        i6 = privacyControlActivity.everybodyRow;
        return b == i6 || b == privacyControlActivity.V || b == privacyControlActivity.U;
    }

    public final int E(ArrayList arrayList) {
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            long longValue = ((Long) arrayList.get(i2)).longValue();
            if (longValue > 0) {
                i++;
            } else {
                TLRPC.Chat N0 = this.d.getMessagesController().N0(Long.valueOf(-longValue));
                if (N0 != null) {
                    i += N0.participants_count;
                }
            }
        }
        return i;
    }

    @Override // aa9
    public final int b() {
        return this.d.t0;
    }

    @Override // aa9
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        PrivacyControlActivity privacyControlActivity = this.d;
        if (i == privacyControlActivity.U || i == privacyControlActivity.V || i == privacyControlActivity.d0 || i == privacyControlActivity.g0) {
            return 0;
        }
        if (i == privacyControlActivity.W || i == privacyControlActivity.R || i == privacyControlActivity.S || i == privacyControlActivity.l0 || i == privacyControlActivity.e0 || i == privacyControlActivity.b0 || i == privacyControlActivity.f0 || i == privacyControlActivity.h0) {
            return 1;
        }
        i2 = privacyControlActivity.setBirthdayRow;
        if (i == i2 || i == privacyControlActivity.m0 || i == privacyControlActivity.s0) {
            return 1;
        }
        if (i == privacyControlActivity.P || i == privacyControlActivity.j0 || i == privacyControlActivity.T || i == privacyControlActivity.c0 || i == privacyControlActivity.X) {
            return 2;
        }
        i3 = privacyControlActivity.giftTypesHeaderRow;
        if (i == i3) {
            return 2;
        }
        i4 = privacyControlActivity.everybodyRow;
        if (i == i4 || i == privacyControlActivity.Q) {
            return 3;
        }
        i5 = privacyControlActivity.nobodyRow;
        if (i == i5 || i == privacyControlActivity.i0 || i == privacyControlActivity.Y || i == privacyControlActivity.Z) {
            return 3;
        }
        if (i == privacyControlActivity.O) {
            return 4;
        }
        if (i == privacyControlActivity.a0) {
            return 5;
        }
        i6 = privacyControlActivity.photoForRestRow;
        if (i == i6) {
            return 6;
        }
        i7 = privacyControlActivity.currentPhotoForRestRow;
        if (i == i7) {
            return 7;
        }
        i8 = privacyControlActivity.readRow;
        if (i == i8) {
            return 8;
        }
        i9 = privacyControlActivity.showGiftIconRow;
        if (i == i9 || i == privacyControlActivity.p0 || i == privacyControlActivity.q0 || i == privacyControlActivity.r0 || i == privacyControlActivity.n0 || i == privacyControlActivity.o0) {
            return 8;
        }
        i10 = privacyControlActivity.priceRow;
        if (i == i10) {
            return 9;
        }
        return i == privacyControlActivity.k0 ? 10 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x0237, code lost:
    
        if (r16.d.getUserConfig().p() == false) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x031d, code lost:
    
        if (r16.d.getUserConfig().p() == false) goto L166;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = xa9Var.f;
        final byte b = 1;
        r14 = 0;
        int i16 = 0;
        r14 = 0;
        int i17 = 0;
        r14 = 0;
        int i18 = 0;
        r14 = 0;
        int i19 = 0;
        r14 = 0;
        int i20 = 0;
        if (i15 == 0) {
            rpb rpbVar = (rpb) xa9Var.a;
            asb.X(rpbVar.getTextView(), brb.G6, this.d.getResourceProvider());
            PrivacyControlActivity privacyControlActivity = this.d;
            if (i == privacyControlActivity.U) {
                String G = privacyControlActivity.I.size() != 0 ? nd6.G(E(this.d.I), "Users", new Object[0]) : nd6.M0(2131751094, null);
                PrivacyControlActivity privacyControlActivity2 = this.d;
                if (privacyControlActivity2.F[privacyControlActivity2.K == 2 ? (char) 0 : (char) 1]) {
                    ArrayList arrayList = privacyControlActivity2.I;
                    G = (arrayList == null || arrayList.isEmpty()) ? nd6.a0(null, null, 2131746477, new Object[0]) : nd6.a0(null, null, 2131746476, G);
                }
                PrivacyControlActivity privacyControlActivity3 = this.d;
                if (privacyControlActivity3.E != 10) {
                    boolean[] zArr = privacyControlActivity3.G;
                    byte b2 = privacyControlActivity3.K;
                    if (zArr[b2] && b2 != 0) {
                        ArrayList arrayList2 = privacyControlActivity3.I;
                        G = (arrayList2 == null || arrayList2.isEmpty()) ? nd6.a0(null, null, 2131746464, new Object[0]) : nd6.a0(null, null, 2131746463, G);
                    }
                }
                int i21 = this.d.E;
                if (i21 == 10) {
                    rpbVar.c(nd6.M0(2131746446, null), G, false, false);
                } else if (i21 == 0 || i21 == 4 || i21 == 9 || i21 == 14) {
                    rpbVar.c(nd6.M0(2131754229, null), G, false, this.d.V != -1);
                } else {
                    rpbVar.c(nd6.M0(2131754230, null), G, false, this.d.V != -1);
                }
                if (this.d.E == 12) {
                    rpbVar.setEnabled(!r0.y0());
                    return;
                }
                return;
            }
            if (i != privacyControlActivity.V) {
                if (i == privacyControlActivity.d0) {
                    i2 = ((e) privacyControlActivity).currentAccount;
                    rpbVar.c(nd6.M0(2131746496, null), rw2.r(i2).t(3) ? nd6.M0(2131748501, null) : PrivacySettingsActivity.A0(this.d.getAccountInstance(), 3), false, false);
                    return;
                } else {
                    if (i == privacyControlActivity.g0) {
                        rpbVar.b(nd6.M0(privacyControlActivity.getUserConfig().p() ? 2131746510 : 2131746511, null), false);
                        asb.X(rpbVar.getTextView(), brb.n6, this.d.getResourceProvider());
                        return;
                    }
                    return;
                }
            }
            String G2 = privacyControlActivity.J.size() != 0 ? nd6.G(E(this.d.J), "Users", new Object[0]) : nd6.M0(2131751094, null);
            PrivacyControlActivity privacyControlActivity4 = this.d;
            boolean[] zArr2 = privacyControlActivity4.G;
            byte b3 = privacyControlActivity4.K;
            if (zArr2[b3] && b3 == 0) {
                ArrayList arrayList3 = privacyControlActivity4.J;
                G2 = (arrayList3 == null || arrayList3.isEmpty()) ? nd6.a0(null, null, 2131746464, new Object[0]) : nd6.a0(null, null, 2131746463, G2);
            }
            int i22 = this.d.E;
            if (i22 == 0 || i22 == 4 || i22 == 9 || i22 == 14) {
                rpbVar.c(nd6.M0(2131748013, null), G2, false, false);
            } else {
                rpbVar.c(nd6.M0(2131748014, null), G2, false, false);
            }
            if (this.d.E == 12) {
                rpbVar.setEnabled(!r0.y0());
                return;
            }
            return;
        }
        if (i15 == 1) {
            job jobVar = (job) xa9Var.a;
            PrivacyControlActivity privacyControlActivity5 = this.d;
            if (i == privacyControlActivity5.S) {
                jobVar.setText(nd6.M0(2131746447, null));
            } else {
                if (i == privacyControlActivity5.R) {
                    int i23 = privacyControlActivity5.E;
                    if (i23 == 10) {
                        String M0 = nd6.M0(2131746505, null);
                        final byte b4 = r14 ? (byte) 1 : (byte) 0;
                        jobVar.setText(hm.N2(M0, -1, 0, new Runnable(this) { // from class: xp8
                            public final /* synthetic */ zp8 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                zp8 zp8Var = this.b;
                                switch (b5) {
                                    case 0:
                                        zp8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                        break;
                                    default:
                                        PrivacyControlActivity privacyControlActivity6 = zp8Var.d;
                                        privacyControlActivity6.showDialog((my0) jk.l(privacyControlActivity6.getParentActivity(), nd6.M0(2131751171, null), nd6.M0(2131751176, null), null, new yp8(zp8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).b);
                                        break;
                                }
                            }
                        }, null));
                    } else if (i23 == 8) {
                        jobVar.setText(nd6.M0(2131746454, null));
                    }
                }
                i3 = privacyControlActivity5.setBirthdayRow;
                if (i == i3) {
                    jobVar.setText(hm.D2(hm.N2(nd6.M0(2131746554, null), -1, 0, new Runnable(this) { // from class: xp8
                        public final /* synthetic */ zp8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b;
                            zp8 zp8Var = this.b;
                            switch (b5) {
                                case 0:
                                    zp8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                    break;
                                default:
                                    PrivacyControlActivity privacyControlActivity6 = zp8Var.d;
                                    privacyControlActivity6.showDialog((my0) jk.l(privacyControlActivity6.getParentActivity(), nd6.M0(2131751171, null), nd6.M0(2131751176, null), null, new yp8(zp8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).b);
                                    break;
                            }
                        }
                    }, null), true));
                } else {
                    PrivacyControlActivity privacyControlActivity6 = this.d;
                    if (i == privacyControlActivity6.R) {
                        int i24 = privacyControlActivity6.E;
                        if (i24 == 6) {
                            if (privacyControlActivity6.K == 1 && privacyControlActivity6.L == 1) {
                                jobVar.setText(nd6.M0(2131746484, null));
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                Locale locale = Locale.ENGLISH;
                                String concat = "https://t.me/+".concat(this.d.getUserConfig().d());
                                SpannableString spannableString = new SpannableString(concat);
                                spannableString.setSpan(new r1(this, concat, (byte) 7), 0, concat.length(), 33);
                                spannableStringBuilder.append((CharSequence) nd6.M0(2131746486, null)).append((CharSequence) "\n\n").append((CharSequence) nd6.M0(2131746483, null)).append((CharSequence) "\n").append((CharSequence) spannableString);
                                jobVar.setText(spannableStringBuilder);
                            }
                        } else if (i24 == 5) {
                            jobVar.setText(nd6.M0(2131746531, null));
                        } else if (i24 == 4) {
                            jobVar.setText(nd6.M0(2131746473, null));
                        } else if (i24 == 9) {
                            jobVar.setText(nd6.M0(2131746562, null));
                        } else if (i24 == 14) {
                            jobVar.setText(nd6.M0(2131746499, null));
                        } else if (i24 == 11) {
                            jobVar.setText(nd6.M0(2131746556, null));
                        } else if (i24 == 12) {
                            jobVar.setText(nd6.M0(2131746525, null));
                        } else if (i24 == 3) {
                            jobVar.setText(nd6.M0(2131746545, null));
                        } else if (i24 == 2) {
                            jobVar.setText(nd6.M0(2131742478, null));
                        } else if (i24 == 1) {
                            jobVar.setText(nd6.M0(2131742480, null));
                        } else {
                            jobVar.setText(nd6.M0(2131751618, null));
                        }
                    } else if (i == privacyControlActivity6.W) {
                        int i25 = privacyControlActivity6.E;
                        if (i25 == 6) {
                            jobVar.setText(nd6.M0(2131746485, null));
                        } else if (i25 == 5) {
                            jobVar.setText(nd6.M0(2131746530, null));
                        } else if (i25 == 4) {
                            byte b5 = privacyControlActivity6.K;
                            if (b5 == 2) {
                                jobVar.setText(hm.S2(nd6.M0(2131746470, null)));
                            } else if (b5 == 0) {
                                jobVar.setText(hm.S2(nd6.M0(2131746472, null)));
                            } else {
                                jobVar.setText(nd6.M0(2131746471, null));
                            }
                        } else if (i25 == 3) {
                            jobVar.setText(nd6.M0(2131751616, null));
                        } else if (i25 == 9) {
                            jobVar.setText(nd6.M0(2131746563, null));
                        } else if (i25 == 14) {
                            jobVar.setText(nd6.M0(2131746500, null));
                        } else if (i25 == 11) {
                            jobVar.setText(nd6.M0(2131746555, null));
                        } else if (i25 == 2) {
                            jobVar.setText(nd6.M0(2131751619, null));
                        } else if (i25 == 1) {
                            jobVar.setText(nd6.M0(2131751614, null));
                        } else if (i25 == 12) {
                            jobVar.setText(nd6.M0(2131751615, null));
                        } else if (i25 == 8) {
                            jobVar.setText(nd6.M0(2131746453, null));
                        } else if (i25 == 10) {
                            jobVar.setText(nd6.M0(2131746444, null));
                        } else {
                            jobVar.setText(nd6.M0(2131751613, null));
                        }
                    } else if (i == privacyControlActivity6.b0) {
                        jobVar.setText(nd6.M0(2131746961, null));
                    } else if (i == privacyControlActivity6.f0) {
                        jobVar.setText(nd6.M0(2131749034, null));
                    } else if (i == privacyControlActivity6.h0) {
                        jobVar.setText(nd6.M0(privacyControlActivity6.getUserConfig().p() ? 2131746508 : 2131746509, null));
                    } else if (i == privacyControlActivity6.l0) {
                        float f = privacyControlActivity6.getMessagesController().m4.Q1.f() / 1000.0f;
                        PrivacyControlActivity privacyControlActivity7 = this.d;
                        jobVar.setText(nd6.a0(null, null, 2131746442, cc.J0(this.d.getMessagesController().m4.Q1.f()), String.valueOf(((int) (((privacyControlActivity7.N * f) / 1000.0d) * privacyControlActivity7.getMessagesController().m4.A3.i)) / 100.0d)));
                    } else if (i == privacyControlActivity6.m0) {
                        SpannableString spannableString2 = new SpannableString("g");
                        do2 do2Var = new do2(R.drawable.msg_input_gift, 0);
                        do2Var.I = 0.583f;
                        do2Var.J = 0.583f;
                        spannableString2.setSpan(do2Var, 0, 1, 33);
                        jobVar.setText(nd6.V(null, null, 2131746523, spannableString2));
                    } else if (i == privacyControlActivity6.s0) {
                        jobVar.setText(nd6.M0(2131746519, null));
                    }
                }
            }
            asb.h(brb.a7, null, jobVar);
            return;
        }
        if (i15 == 2) {
            fh5 fh5Var = (fh5) xa9Var.a;
            PrivacyControlActivity privacyControlActivity8 = this.d;
            if (i != privacyControlActivity8.P) {
                if (i == privacyControlActivity8.T) {
                    if (privacyControlActivity8.E == 10) {
                        fh5Var.setText(nd6.M0(2131746445, null));
                        return;
                    } else {
                        fh5Var.setText(nd6.M0(2131754424, null));
                        return;
                    }
                }
                if (i == privacyControlActivity8.c0) {
                    fh5Var.setText(nd6.M0(2131746495, null));
                    return;
                }
                if (i == privacyControlActivity8.X) {
                    fh5Var.setText(nd6.M0(2131746481, null));
                    return;
                }
                if (i == privacyControlActivity8.j0) {
                    fh5Var.setText(nd6.M0(2131746443, null));
                    return;
                }
                i4 = privacyControlActivity8.giftTypesHeaderRow;
                if (i == i4) {
                    fh5Var.setText(nd6.M0(2131746520, null));
                    return;
                }
                return;
            }
            int i26 = privacyControlActivity8.E;
            if (i26 == 6) {
                fh5Var.setText(nd6.M0(2131746482, null));
                return;
            }
            if (i26 == 5) {
                fh5Var.setText(nd6.M0(2131746527, null));
                return;
            }
            if (i26 == 4) {
                fh5Var.setText(nd6.M0(2131746469, null));
                return;
            }
            if (i26 == 9) {
                fh5Var.setText(nd6.M0(2131746561, null));
                return;
            }
            if (i26 == 14) {
                fh5Var.setText(nd6.M0(2131746498, null));
                return;
            }
            if (i26 == 3) {
                fh5Var.setText(nd6.M0(2131747449, null));
                return;
            }
            if (i26 == 2) {
                fh5Var.setText(nd6.M0(2131742479, null));
                return;
            }
            if (i26 == 1) {
                fh5Var.setText(nd6.M0(2131742481, null));
                return;
            }
            if (i26 == 8) {
                fh5Var.setText(nd6.M0(2131746451, null));
                return;
            }
            if (i26 == 10) {
                fh5Var.setText(nd6.M0(2131746504, null));
                return;
            }
            if (i26 == 11) {
                fh5Var.setText(nd6.M0(2131746551, null));
                return;
            } else if (i26 == 12) {
                fh5Var.setText(nd6.M0(2131746522, null));
                return;
            } else {
                fh5Var.setText(nd6.M0(2131748734, null));
                return;
            }
        }
        if (i15 != 3) {
            if (i15 != 8) {
                if (i15 == 9) {
                    xpa xpaVar = (xpa) xa9Var.a;
                    i14 = this.d.priceRow;
                    if (i == i14) {
                        int[] a = xpa.a(new int[]{1, 10, 50, 100, op7.d3, op7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) this.d.getMessagesController().m4.P1.f());
                        ez7 ez7Var = new ez7(this, (byte) 18);
                        wpa wpaVar = new wpa();
                        wpaVar.c = a;
                        wpaVar.d = (byte) 20;
                        wpaVar.e = ez7Var;
                        PrivacyControlActivity privacyControlActivity9 = this.d;
                        xpaVar.d((int) Utilities.k(privacyControlActivity9.N, privacyControlActivity9.getMessagesController().m4.P1.f(), 1L), wpaVar, new yp8(this, r14 ? (byte) 1 : (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            xnb xnbVar = (xnb) xa9Var.a;
            xnbVar.setCheckBoxIcon(0);
            i12 = this.d.readRow;
            if (i == i12) {
                xnbVar.f(nd6.M0(2131749035, null), this.d.D0, false);
                return;
            }
            i13 = this.d.showGiftIconRow;
            if (i == i13) {
                xnbVar.f(nd6.M0(2131746524, null), this.d.F0, false);
                return;
            }
            PrivacyControlActivity privacyControlActivity10 = this.d;
            if (i == privacyControlActivity10.n0) {
                xnbVar.f(nd6.M0(2131746515, null), this.d.H0, true);
                if (!this.d.getUserConfig().p() && this.d.H0) {
                    i16 = R.drawable.permission_locked;
                }
                xnbVar.setCheckBoxIcon(i16);
                return;
            }
            if (i == privacyControlActivity10.o0) {
                xnbVar.f(nd6.M0(2131746518, null), this.d.J0, true);
                if (!this.d.getUserConfig().p() && this.d.J0) {
                    i17 = R.drawable.permission_locked;
                }
                xnbVar.setCheckBoxIcon(i17);
                return;
            }
            if (i == privacyControlActivity10.p0) {
                xnbVar.f(nd6.M0(2131746516, null), this.d.L0, true);
                if (!this.d.getUserConfig().p() && this.d.L0) {
                    i18 = R.drawable.permission_locked;
                }
                xnbVar.setCheckBoxIcon(i18);
                return;
            }
            if (i == privacyControlActivity10.q0) {
                xnbVar.f(nd6.M0(2131746521, null), this.d.N0, true);
                if (!this.d.getUserConfig().p() && this.d.N0) {
                    i19 = R.drawable.permission_locked;
                }
                xnbVar.setCheckBoxIcon(i19);
                return;
            }
            if (i == privacyControlActivity10.r0) {
                xnbVar.f(nd6.M0(2131746517, null), this.d.P0, false);
                if (!this.d.getUserConfig().p() && this.d.P0) {
                    i20 = R.drawable.permission_locked;
                }
                xnbVar.setCheckBoxIcon(i20);
                return;
            }
            return;
        }
        x49 x49Var = (x49) xa9Var.a;
        x49Var.setRadioIcon(null);
        i5 = this.d.everybodyRow;
        if (i != i5) {
            PrivacyControlActivity privacyControlActivity11 = this.d;
            if (i != privacyControlActivity11.Q) {
                i11 = privacyControlActivity11.nobodyRow;
                if (i != i11) {
                    PrivacyControlActivity privacyControlActivity12 = this.d;
                    if (i != privacyControlActivity12.i0) {
                        if (i == privacyControlActivity12.Z) {
                            x49Var.c(nd6.M0(2131748751, null), this.d.L == 1, false);
                        } else if (i == privacyControlActivity12.Y) {
                            x49Var.c(nd6.M0(2131748741, null), this.d.L == 0, true);
                        }
                        if (this.d.E != 12) {
                            x49Var.b(null, !r0.y0());
                            return;
                        }
                        return;
                    }
                }
            }
        }
        i6 = this.d.everybodyRow;
        PrivacyControlActivity privacyControlActivity13 = this.d;
        if (i == i6) {
            if (privacyControlActivity13.E == 3) {
                x49Var.c(nd6.M0(2131747448, null), this.d.K == 0, true);
            } else {
                x49Var.c(nd6.M0(2131748741, null), this.d.K == 0, true);
            }
        } else if (i == privacyControlActivity13.Q) {
            if (privacyControlActivity13.E != 8 || privacyControlActivity13.getUserConfig().p()) {
                PrivacyControlActivity privacyControlActivity14 = this.d;
                if (privacyControlActivity14.E == 10) {
                    if (!privacyControlActivity14.getMessagesController().m4.v2.f) {
                    }
                }
                i7 = this.d.E;
                if (i7 != 3) {
                    String M02 = nd6.M0(2131747453, null);
                    PrivacyControlActivity privacyControlActivity15 = this.d;
                    boolean z = privacyControlActivity15.K == 2;
                    i10 = privacyControlActivity15.nobodyRow;
                    x49Var.c(M02, z, (i10 == -1 && this.d.i0 == -1) ? false : true);
                } else if (i7 == 10) {
                    String M03 = nd6.M0(2131746506, null);
                    PrivacyControlActivity privacyControlActivity16 = this.d;
                    boolean z2 = privacyControlActivity16.K == 2;
                    i9 = privacyControlActivity16.nobodyRow;
                    x49Var.c(M03, z2, (i9 == -1 && this.d.i0 == -1) ? false : true);
                } else {
                    String M04 = nd6.M0(2131748751, null);
                    PrivacyControlActivity privacyControlActivity17 = this.d;
                    boolean z3 = privacyControlActivity17.K == 2;
                    i8 = privacyControlActivity17.nobodyRow;
                    x49Var.c(M04, z3, (i8 == -1 && this.d.i0 == -1) ? false : true);
                }
            }
            x49Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
            i7 = this.d.E;
            if (i7 != 3) {
            }
        } else {
            int i27 = privacyControlActivity13.i0;
            int i28 = privacyControlActivity13.E;
            if (i == i27) {
                if (i28 == 10 && !privacyControlActivity13.getUserConfig().p()) {
                    x49Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                }
                x49Var.c(nd6.M0(2131746448, null), this.d.K == 3, false);
            } else {
                if (i28 != 8 || privacyControlActivity13.getUserConfig().p()) {
                    PrivacyControlActivity privacyControlActivity18 = this.d;
                    if (privacyControlActivity18.E == 10) {
                        if (!privacyControlActivity18.getMessagesController().m4.v2.f) {
                        }
                    }
                    if (this.d.E != 3) {
                        x49Var.c(nd6.M0(2131747446, null), this.d.K == 1, false);
                    } else {
                        x49Var.c(nd6.M0(2131748738, null), this.d.K == 1, false);
                    }
                }
                x49Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                if (this.d.E != 3) {
                }
            }
        }
        if (this.d.E != 12) {
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        int i2;
        int i3;
        wqb wqbVar;
        wqb wqbVar2;
        wqb wqbVar3;
        View view;
        byte b = 1;
        Context context = this.c;
        PrivacyControlActivity privacyControlActivity = this.d;
        switch (i) {
            case 0:
                rpb rpbVar = new rpb(context);
                rpbVar.setCanDisable(true);
                view = rpbVar;
                break;
            case 1:
                view = new job(context);
                break;
            case 2:
                view = new fh5(context);
                break;
            case 3:
                view = new x49(context, null);
                break;
            case 4:
                view = privacyControlActivity.d;
                break;
            case 5:
            default:
                view = new kfa(context, (mk9) null);
                break;
            case 6:
                tnb tnbVar = new tnb(privacyControlActivity.getParentActivity());
                privacyControlActivity.w0 = tnbVar;
                if (privacyControlActivity.z0 == null) {
                    tnbVar.o(R.drawable.msg_addphoto, nd6.a0(null, null, 2131745213, new Object[0]), false);
                } else {
                    tnbVar.o(R.drawable.msg_addphoto, nd6.a0("UpdatePhotoForRest", null, 2131743440, new Object[0]), true);
                }
                privacyControlActivity.w0.setBackgroundDrawable(brb.L0(false));
                privacyControlActivity.w0.g(brb.v6, brb.u6);
                privacyControlActivity.v0 = new q49(R.raw.camera_outline, hm.L(50.0f), hm.L(50.0f), false, null);
                privacyControlActivity.w0.e.setTranslationX(-hm.L(8.0f));
                privacyControlActivity.w0.e.setAnimation(privacyControlActivity.v0);
                view = privacyControlActivity.w0;
                break;
            case 7:
                privacyControlActivity.x0 = new df0(privacyControlActivity.getParentActivity());
                privacyControlActivity.y0 = new fv2(this, privacyControlActivity.getParentActivity());
                TLRPC.PhotoSize photoSize = privacyControlActivity.z0;
                if (photoSize != null) {
                    TLRPC.Photo photo = privacyControlActivity.A0;
                    df0 df0Var = privacyControlActivity.x0;
                    if (photo != null) {
                        ep5 i4 = ep5.i(photoSize, photo);
                        i3 = ((e) privacyControlActivity).currentAccount;
                        df0Var.n(i4, "50_50", null, aec.h(i3).f());
                    } else {
                        ep5 e = ep5.e(photoSize.location);
                        i2 = ((e) privacyControlActivity).currentAccount;
                        df0Var.n(e, "50_50", null, aec.h(i2).f());
                    }
                }
                privacyControlActivity.y0.addView(privacyControlActivity.x0, dve.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
                privacyControlActivity.y0.k(nd6.M0(2131745984, null), false);
                privacyControlActivity.y0.getImageView().setVisibility(0);
                privacyControlActivity.y0.setBackgroundDrawable(brb.L0(false));
                fv2 fv2Var = privacyControlActivity.y0;
                int i5 = brb.p7;
                fv2Var.g(i5, i5);
                view = privacyControlActivity.y0;
                break;
            case 8:
                wqbVar = ((e) privacyControlActivity).resourceProvider;
                view = new xnb(context, wqbVar);
                break;
            case 9:
                wqbVar2 = ((e) privacyControlActivity).resourceProvider;
                view = new xpa(context, wqbVar2);
                break;
            case 10:
                FrameLayout frameLayout = new FrameLayout(context);
                wqbVar3 = ((e) privacyControlActivity).resourceProvider;
                c61 c61Var = new c61(wqbVar3, context, true);
                c61Var.setRoundRadius(24);
                do2 do2Var = new do2(R.drawable.msg_mini_lock3, 0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131746449, null));
                spannableStringBuilder.append((CharSequence) " l");
                spannableStringBuilder.setSpan(do2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                c61Var.i(spannableStringBuilder, false, true);
                c61Var.setOnClickListener(new uo8(this, b));
                frameLayout.addView(c61Var, dve.d(-1, 48.0f, op7.D1, 18.0f, 0.0f, 18.0f, 16.0f));
                view = frameLayout;
                break;
        }
        return new e99(view);
    }
}
